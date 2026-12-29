//! Process-wide memory limits, shared by every SDK binding.
//!
//! `cache_bytes` caps the toolkit's in-memory caches. `recycle_bytes` and
//! `recycle_idle_ms` say when an idle runtime gives retained memory back: native
//! bindings drop their caches, and the WASM bindings start a fresh instance
//! (WASM linear memory never shrinks).

use std::sync::atomic::{AtomicU64, Ordering};

/// The default cap on in-memory caches (256 MiB).
pub const DEFAULT_CACHE_BYTES: u64 = 256 * 1024 * 1024;
/// The default retained size that triggers a release when idle (1 GiB).
pub const DEFAULT_RECYCLE_BYTES: u64 = 1024 * 1024 * 1024;
/// The default idle time before a release (60 s).
pub const DEFAULT_RECYCLE_IDLE_MS: u64 = 60_000;

static CACHE_BYTES: AtomicU64 = AtomicU64::new(DEFAULT_CACHE_BYTES);
static RECYCLE_BYTES: AtomicU64 = AtomicU64::new(DEFAULT_RECYCLE_BYTES);
static RECYCLE_IDLE_MS: AtomicU64 = AtomicU64::new(DEFAULT_RECYCLE_IDLE_MS);

/// The effective memory limits.
#[derive(Debug, Clone, Copy, PartialEq, Eq)]
pub struct Limits {
    /// The most bytes the in-memory caches keep (`0` disables them).
    pub cache_bytes: u64,
    /// Release memory once at least this much is retained (`0` = never).
    pub recycle_bytes: u64,
    /// How long the runtime must be idle before a release (`0` = never).
    pub recycle_idle_ms: u64,
}

impl Default for Limits {
    fn default() -> Self {
        Self {
            cache_bytes: DEFAULT_CACHE_BYTES,
            recycle_bytes: DEFAULT_RECYCLE_BYTES,
            recycle_idle_ms: DEFAULT_RECYCLE_IDLE_MS,
        }
    }
}

/// The current limits.
pub fn limits() -> Limits {
    Limits {
        cache_bytes: CACHE_BYTES.load(Ordering::Relaxed),
        recycle_bytes: RECYCLE_BYTES.load(Ordering::Relaxed),
        recycle_idle_ms: RECYCLE_IDLE_MS.load(Ordering::Relaxed),
    }
}

/// Replace the limits.
pub fn set_limits(limits: Limits) {
    CACHE_BYTES.store(limits.cache_bytes, Ordering::Relaxed);
    RECYCLE_BYTES.store(limits.recycle_bytes, Ordering::Relaxed);
    RECYCLE_IDLE_MS.store(limits.recycle_idle_ms, Ordering::Relaxed);
}

/// The memory the process has reserved, where the platform reports it: the
/// size of the WASM linear memory. `None` on native targets.
pub fn reserved_bytes() -> Option<u64> {
    #[cfg(target_arch = "wasm32")]
    {
        Some(core::arch::wasm32::memory_size(0) as u64 * 65_536)
    }
    #[cfg(not(target_arch = "wasm32"))]
    {
        None
    }
}
