//! The WASM global allocator: `dlmalloc` growing linear memory in large steps.
//!
//! The standard library's allocator grows memory by exactly what `dlmalloc`
//! asks for (64 KiB at a time for most requests). Every `memory.grow` is slow
//! in V8, so parsing a large `.aep`, which allocates gigabytes, spent over 90%
//! of its time growing memory. This grows by at least [`MIN_GROW`] or an
//! eighth of the current memory, falling back to the exact size near the
//! 4 GiB limit.

use core::alloc::{GlobalAlloc, Layout};
use core::arch::wasm32;
use core::cell::UnsafeCell;
use core::ptr;

const PAGE: usize = 64 * 1024;
/// The smallest memory growth.
const MIN_GROW: usize = 16 << 20;

/// The `dlmalloc` system hook that grows memory in large steps.
struct StepGrowth;

/// How many bytes to grow for a `size`-byte request with `current` bytes of
/// memory: the request, at least [`MIN_GROW`] or an eighth of `current`,
/// rounded up to whole pages.
fn grow_bytes(size: usize, current: usize) -> usize {
    size.max(MIN_GROW).max(current / 8).div_ceil(PAGE) * PAGE
}

fn grow(bytes: usize) -> Option<(*mut u8, usize)> {
    let pages = bytes.div_ceil(PAGE);
    let previous = wasm32::memory_grow(0, pages);
    if previous == usize::MAX {
        return None;
    }
    let base = previous * PAGE;
    let size = pages * PAGE;
    // A region ending at the very top of the address space would let a
    // pointer wrap to 0: keep its last bytes unused, as `dlmalloc` does.
    let size = if base.wrapping_add(size) == 0 {
        size - 16
    } else {
        size
    };
    Some((base as *mut u8, size))
}

unsafe impl dlmalloc::Allocator for StepGrowth {
    fn alloc(&self, size: usize) -> (*mut u8, usize, u32) {
        let current = wasm32::memory_size(0) * PAGE;
        match grow(grow_bytes(size, current)).or_else(|| grow(size)) {
            Some((base, size)) => (base, size, 0),
            None => (ptr::null_mut(), 0, 0),
        }
    }

    fn remap(&self, _ptr: *mut u8, _old: usize, _new: usize, _can_move: bool) -> *mut u8 {
        ptr::null_mut()
    }

    fn free_part(&self, _ptr: *mut u8, _old: usize, _new: usize) -> bool {
        false
    }

    fn free(&self, _ptr: *mut u8, _size: usize) -> bool {
        false
    }

    fn can_release_part(&self, _flags: u32) -> bool {
        false
    }

    fn allocates_zeros(&self) -> bool {
        true
    }

    fn page_size(&self) -> usize {
        PAGE
    }
}

/// The global allocator. The MVP WASM build is single-threaded (no atomics),
/// so the allocator state needs no lock.
struct Global(UnsafeCell<dlmalloc::Dlmalloc<StepGrowth>>);

// SAFETY: WebAssembly without the atomics feature runs on one thread.
unsafe impl Sync for Global {}

#[global_allocator]
static ALLOCATOR: Global = Global(UnsafeCell::new(dlmalloc::Dlmalloc::new_with_allocator(
    StepGrowth,
)));

unsafe impl GlobalAlloc for Global {
    unsafe fn alloc(&self, layout: Layout) -> *mut u8 {
        (*self.0.get()).malloc(layout.size(), layout.align())
    }

    unsafe fn alloc_zeroed(&self, layout: Layout) -> *mut u8 {
        (*self.0.get()).calloc(layout.size(), layout.align())
    }

    unsafe fn dealloc(&self, ptr: *mut u8, layout: Layout) {
        (*self.0.get()).free(ptr, layout.size(), layout.align())
    }

    unsafe fn realloc(&self, ptr: *mut u8, layout: Layout, new_size: usize) -> *mut u8 {
        (*self.0.get()).realloc(ptr, layout.size(), layout.align(), new_size)
    }
}

#[cfg(test)]
mod tests {
    use super::*;

    #[test]
    fn grows_in_large_page_aligned_steps() {
        assert_eq!(grow_bytes(100, 0), MIN_GROW);
        assert_eq!(grow_bytes(100, 1 << 30), (1 << 30) / 8);
        assert_eq!(grow_bytes(MIN_GROW + 1, 0), MIN_GROW + PAGE);
        assert_eq!(grow_bytes(MIN_GROW, 0) % PAGE, 0);
    }
}
