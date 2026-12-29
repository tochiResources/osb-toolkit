//! `Engine.memoryUsage` / `Engine.configureMemory` / `Engine.releaseMemory` and
//! the idle release policy every native binding shares.
//!
//! Each top-level call runs under an [`OpGuard`]. On native targets a watcher
//! thread releases the toolkit caches once no call has run for
//! `recycleIdleMs` and they hold at least `recycleBytes`. WASM linear memory
//! never shrinks, so the WASM bindings recycle the whole instance instead,
//! using `Engine.memoryUsage` (`reservedBytes`, `openHandles`).

use std::sync::atomic::{AtomicUsize, Ordering};

use osb_api::{EngineConfigureMemoryRequest, MemoryLimits, MemoryRelease, MemoryUsage};
use osb_core::memory;

static ACTIVE: AtomicUsize = AtomicUsize::new(0);

/// Marks a top-level toolkit call as running for the idle release policy.
pub(crate) struct OpGuard(());

impl OpGuard {
    pub(crate) fn begin() -> Self {
        ACTIVE.fetch_add(1, Ordering::SeqCst);
        Self(())
    }
}

impl Drop for OpGuard {
    fn drop(&mut self) {
        ACTIVE.fetch_sub(1, Ordering::SeqCst);
        #[cfg(not(target_arch = "wasm32"))]
        watcher::finished();
    }
}

fn to_api(limits: memory::Limits) -> MemoryLimits {
    MemoryLimits {
        cache_bytes: limits.cache_bytes,
        recycle_bytes: limits.recycle_bytes,
        recycle_idle_ms: limits.recycle_idle_ms,
    }
}

/// Stateful handles a WASM instance restart would lose.
pub(crate) fn open_handles() -> u64 {
    (osb_sqlite::open_count() + osb_core::io::open_stream_count() + crate::session::open_count())
        as u64
}

pub(crate) fn usage() -> MemoryUsage {
    let (cache_bytes, cache_entries) = osb_runtime::cache::memory_usage();
    MemoryUsage {
        cache_bytes,
        cache_entries,
        reserved_bytes: memory::reserved_bytes(),
        open_handles: open_handles(),
        limits: to_api(memory::limits()),
    }
}

pub(crate) fn configure(update: EngineConfigureMemoryRequest) -> MemoryLimits {
    let mut limits = memory::limits();
    if let Some(value) = update.cache_bytes {
        limits.cache_bytes = value;
    }
    if let Some(value) = update.recycle_bytes {
        limits.recycle_bytes = value;
    }
    if let Some(value) = update.recycle_idle_ms {
        limits.recycle_idle_ms = value;
    }
    memory::set_limits(limits);
    osb_runtime::cache::enforce_memory_budget();
    to_api(limits)
}

pub(crate) fn release() -> MemoryRelease {
    MemoryRelease {
        released_bytes: osb_runtime::cache::release_memory(),
    }
}

#[cfg(not(target_arch = "wasm32"))]
mod watcher {
    use std::sync::atomic::{AtomicBool, AtomicU64, Ordering};
    use std::sync::OnceLock;
    use std::time::{Duration, Instant};

    static STARTED: OnceLock<Instant> = OnceLock::new();
    static LAST_END_MS: AtomicU64 = AtomicU64::new(0);
    static RUNNING: AtomicBool = AtomicBool::new(false);

    fn now_ms() -> u64 {
        STARTED.get_or_init(Instant::now).elapsed().as_millis() as u64
    }

    pub(super) fn finished() {
        LAST_END_MS.store(now_ms(), Ordering::SeqCst);
        if RUNNING.swap(true, Ordering::SeqCst) {
            return;
        }
        let spawned = std::thread::Builder::new()
            .name("osbtk-memory".to_string())
            .spawn(run);
        if spawned.is_err() {
            RUNNING.store(false, Ordering::SeqCst);
        }
    }

    fn run() {
        loop {
            let limits = osb_core::memory::limits();
            let step = limits.recycle_idle_ms.clamp(100, 1_000);
            std::thread::sleep(Duration::from_millis(step));
            if limits.recycle_idle_ms == 0 || limits.recycle_bytes == 0 {
                continue;
            }
            if super::ACTIVE.load(Ordering::SeqCst) > 0 {
                continue;
            }
            if now_ms().saturating_sub(LAST_END_MS.load(Ordering::SeqCst)) < limits.recycle_idle_ms
            {
                continue;
            }
            let (cached, _) = osb_runtime::cache::memory_usage();
            if cached >= limits.recycle_bytes {
                osb_runtime::cache::release_memory();
            }
        }
    }
}
