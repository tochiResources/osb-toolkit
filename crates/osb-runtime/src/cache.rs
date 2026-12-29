//! Disk-backed artifact cache with a shared in-memory fallback.

use std::collections::{HashMap, HashSet, VecDeque};
use std::sync::{LazyLock, Mutex};

/// The most bytes the shared memory cache keeps (`osb_core::memory` limits,
/// configurable per process). The least recently used artifacts are dropped
/// first, so a long-lived process (a WASM instance, an editor extension) stays
/// bounded; disk-backed artifacts stay readable from disk.
fn memory_budget() -> usize {
    usize::try_from(osb_core::memory::limits().cache_bytes).unwrap_or(usize::MAX)
}

#[derive(Default)]
struct SharedState {
    memory: HashMap<String, Vec<u8>>,
    /// Memory keys from least to most recently used.
    order: VecDeque<String>,
    memory_bytes: usize,
    directories: HashSet<String>,
    files: HashSet<String>,
}

impl SharedState {
    fn get(&mut self, key: &str) -> Option<Vec<u8>> {
        let bytes = self.memory.get(key)?.clone();
        self.touch(key);
        Some(bytes)
    }

    fn touch(&mut self, key: &str) {
        if let Some(position) = self.order.iter().position(|entry| entry == key) {
            if let Some(entry) = self.order.remove(position) {
                self.order.push_back(entry);
            }
        }
    }

    fn insert(&mut self, key: String, bytes: Vec<u8>) {
        self.insert_within(key, bytes, memory_budget());
    }

    fn insert_within(&mut self, key: String, bytes: Vec<u8>, budget: usize) {
        self.remove(&key);
        if bytes.len() > budget {
            return;
        }
        self.memory_bytes += bytes.len();
        self.order.push_back(key.clone());
        self.memory.insert(key, bytes);
        self.evict_to(budget);
    }

    fn evict_to(&mut self, budget: usize) {
        while self.memory_bytes > budget {
            let Some(oldest) = self.order.pop_front() else {
                break;
            };
            if let Some(evicted) = self.memory.remove(&oldest) {
                self.memory_bytes -= evicted.len();
            }
        }
    }

    fn remove(&mut self, key: &str) {
        if let Some(bytes) = self.memory.remove(key) {
            self.memory_bytes -= bytes.len();
            if let Some(position) = self.order.iter().position(|entry| entry == key) {
                self.order.remove(position);
            }
        }
    }

    fn clear_memory(&mut self) {
        self.memory.clear();
        self.order.clear();
        self.memory_bytes = 0;
    }
}

static SHARED: LazyLock<Mutex<SharedState>> = LazyLock::new(|| Mutex::new(SharedState::default()));

fn normalize_directories(directories: &[String]) -> Vec<String> {
    directories
        .iter()
        .map(|directory| directory.trim().trim_end_matches(['/', '\\']).to_string())
        .filter(|directory| !directory.is_empty())
        .collect()
}

fn ensure_directories(directories: &[String]) -> Result<(), String> {
    for directory in directories {
        osb_core::io::create_dir_all(directory)
            .map_err(|error| format!("cannot create cache directory `{directory}`: {error}"))?;
    }
    if !directories.is_empty() {
        if let Ok(mut shared) = SHARED.lock() {
            for directory in directories {
                shared.directories.insert(directory.clone());
            }
        }
    }
    Ok(())
}

fn memory_key(directories: &[String], key: &str) -> String {
    match directories.first() {
        Some(directory) => format!("{directory}\0{key}"),
        None => key.to_string(),
    }
}

fn write_disk(directories: &[String], key: &str, bytes: &[u8]) -> Result<Option<String>, String> {
    let Some(directory) = directories.first() else {
        return Ok(None);
    };
    ensure_directories(std::slice::from_ref(directory))?;
    let path = format!("{directory}/{key}");
    if !osb_core::io::exists(&path) {
        osb_core::io::write(&path, bytes)
            .map_err(|error| format!("cannot write cache artifact `{path}`: {error}"))?;
    }
    if let Ok(mut shared) = SHARED.lock() {
        shared.files.insert(path.clone());
    }
    Ok(Some(path))
}

fn shared_load(key: &str, directories: &[String]) -> Option<Vec<u8>> {
    let memory = memory_key(directories, key);
    if let Ok(mut shared) = SHARED.lock() {
        if let Some(bytes) = shared.get(&memory) {
            return Some(bytes);
        }
    }
    for directory in directories {
        let path = format!("{directory}/{key}");
        if let Ok(bytes) = osb_core::io::read(&path) {
            if let Ok(mut shared) = SHARED.lock() {
                shared.insert(memory.clone(), bytes.clone());
                shared.files.insert(path);
            }
            return Some(bytes);
        }
    }
    None
}

fn shared_store(key: &str, bytes: &[u8], directories: &[String]) -> Result<(), String> {
    let memory = memory_key(directories, key);
    let path = write_disk(directories, key, bytes)?;
    if let Ok(mut shared) = SHARED.lock() {
        shared.insert(memory, bytes.to_vec());
        if let Some(path) = path {
            shared.files.insert(path);
        }
    }
    Ok(())
}

fn shared_remove(key: &str, directories: &[String]) -> Result<(), String> {
    let memory = memory_key(directories, key);
    if let Ok(mut shared) = SHARED.lock() {
        shared.remove(&memory);
        for directory in directories {
            shared.files.remove(&format!("{directory}/{key}"));
        }
    }
    for directory in directories {
        let path = format!("{directory}/{key}");
        if osb_core::io::exists(&path) {
            osb_core::io::remove_file(&path)
                .map_err(|error| format!("cannot remove cache artifact `{path}`: {error}"))?;
        }
    }
    Ok(())
}

/// The bytes and entries the shared memory cache holds.
pub fn memory_usage() -> (u64, u64) {
    let shared = SHARED.lock().unwrap_or_else(|error| error.into_inner());
    (shared.memory_bytes as u64, shared.memory.len() as u64)
}

/// Shrink the shared memory cache to the current budget (after the limits
/// changed). Returns the bytes released.
pub fn enforce_memory_budget() -> u64 {
    let mut shared = SHARED.lock().unwrap_or_else(|error| error.into_inner());
    let before = shared.memory_bytes;
    shared.evict_to(memory_budget());
    (before - shared.memory_bytes) as u64
}

/// Drop the shared memory cache, keeping disk artifacts. Returns the bytes
/// released.
pub fn release_memory() -> u64 {
    let mut shared = SHARED.lock().unwrap_or_else(|error| error.into_inner());
    let released = shared.memory_bytes as u64;
    shared.clear_memory();
    shared.memory.shrink_to_fit();
    shared.order.shrink_to_fit();
    released
}

/// Clear the process-wide shared memory cache and every disk cache artifact
/// written or read through it. Returns the number of removed artifacts.
pub fn clear_shared() -> Result<u32, String> {
    let (files, directories) = {
        let mut shared = SHARED
            .lock()
            .map_err(|_| "cache lock poisoned".to_string())?;
        shared.clear_memory();
        let files: Vec<String> = shared.files.drain().collect();
        let directories = shared.directories.clone();
        (files, directories)
    };
    let mut removed = 0u32;
    for path in files {
        if osb_core::io::exists(&path) {
            let _ = osb_core::io::remove_file(&path);
            removed = removed.saturating_add(1);
        }
    }
    // Also remove artifacts left in registered cache folders by an earlier run.
    for directory in directories {
        if let Ok(entries) = osb_core::io::read_dir(&directory) {
            for entry in entries {
                let name = entry.name;
                if name.starts_with("apply-generate-") || name.contains(".cache.") {
                    let path = format!("{directory}/{name}");
                    if osb_core::io::exists(&path) {
                        let _ = osb_core::io::remove_file(&path);
                        removed = removed.saturating_add(1);
                    }
                }
            }
        }
    }
    Ok(removed)
}

/// Cache configuration shared by AE baking and generator options.
#[derive(Debug, Clone, PartialEq)]
pub struct CacheStore {
    disk: bool,
    directories: Vec<String>,
    enabled: bool,
    hits: u32,
    misses: u32,
    writes: u32,
}

impl CacheStore {
    /// Create a cache. When `disk_cache` is true (or at least one directory is
    /// supplied), every directory is created if missing and the cache reads from
    /// all of them and writes to the first one. Otherwise artifacts stay in the
    /// shared memory cache for the lifetime of the store.
    pub fn new(disk_cache: bool, directories: &[String]) -> Result<Self, String> {
        Self::new_with_enabled(disk_cache, directories, true)
    }

    /// Create a cache with caching enabled or disabled. Disabled caches never
    /// read shared memory/disk entries; when disk-backed they still write
    /// generated output files to the first folder.
    pub fn new_with_enabled(
        disk_cache: bool,
        directories: &[String],
        enabled: bool,
    ) -> Result<Self, String> {
        let mut dirs = normalize_directories(directories);
        let disk = disk_cache || !dirs.is_empty();
        if disk && dirs.is_empty() {
            dirs.push("osbtk-cache".to_string());
        }
        if disk {
            ensure_directories(&dirs)?;
        }
        Ok(CacheStore {
            disk,
            directories: dirs,
            enabled,
            hits: 0,
            misses: 0,
            writes: 0,
        })
    }

    pub fn set_enabled(&mut self, enabled: bool) {
        self.enabled = enabled;
    }

    pub fn is_enabled(&self) -> bool {
        self.enabled
    }

    pub fn is_disk(&self) -> bool {
        self.disk
    }

    pub fn directories(&self) -> &[String] {
        &self.directories
    }

    pub fn hits(&self) -> u32 {
        self.hits
    }

    pub fn misses(&self) -> u32 {
        self.misses
    }

    pub fn writes(&self) -> u32 {
        self.writes
    }

    pub fn hits_mut(&mut self) -> &mut u32 {
        &mut self.hits
    }

    pub fn misses_mut(&mut self) -> &mut u32 {
        &mut self.misses
    }

    pub fn writes_mut(&mut self) -> &mut u32 {
        &mut self.writes
    }

    /// Resolve the on-disk path for an artifact in the first cache directory.
    pub fn path_for(&self, key: &str) -> Option<String> {
        if !self.disk {
            return None;
        }
        let directory = self.directories.first()?;
        Some(format!("{directory}/{key}"))
    }

    /// Read an artifact from shared memory or the first cache directory that
    /// has it.
    pub fn load(&mut self, key: &str) -> Option<Vec<u8>> {
        if !self.enabled {
            self.misses = self.misses.saturating_add(1);
            return None;
        }
        if let Some(bytes) = shared_load(key, &self.directories) {
            self.hits = self.hits.saturating_add(1);
            Some(bytes)
        } else {
            self.misses = self.misses.saturating_add(1);
            None
        }
    }

    /// Store an artifact. Enabled caches write shared memory and the first
    /// cache directory; disabled caches only write generated output files to
    /// the first directory.
    pub fn store(&mut self, key: &str, bytes: &[u8]) -> Result<(), String> {
        self.writes = self.writes.saturating_add(1);
        if self.enabled {
            shared_store(key, bytes, &self.directories)?;
        } else if self.disk {
            let _ = write_disk(&self.directories, key, bytes)?;
        }
        Ok(())
    }
}

impl Default for CacheStore {
    fn default() -> Self {
        CacheStore {
            disk: false,
            directories: Vec::new(),
            enabled: true,
            hits: 0,
            misses: 0,
            writes: 0,
        }
    }
}

#[derive(Debug, Clone, PartialEq, Eq)]
struct StoredKey {
    key: String,
    directories: Vec<String>,
}

/// A runtime-owned view over the shared cache. It remembers the keys it
/// touched so `clearCache`/runtime release can remove them.
#[derive(Debug, Clone, Default)]
pub struct CacheSession {
    enabled: bool,
    disk_cache: bool,
    directories: Vec<String>,
    stored: Vec<StoredKey>,
    hits: u32,
    misses: u32,
    writes: u32,
}

impl CacheSession {
    pub fn new() -> Self {
        CacheSession {
            enabled: true,
            ..Self::default()
        }
    }

    pub fn configure(
        &mut self,
        enabled: bool,
        disk_cache: bool,
        directories: &[String],
    ) -> Result<(), String> {
        self.enabled = enabled;
        self.disk_cache = disk_cache;
        self.directories = normalize_directories(directories);
        if disk_cache && self.directories.is_empty() {
            self.directories.push("osbtk-cache".to_string());
        }
        if enabled && (disk_cache || !self.directories.is_empty()) {
            ensure_directories(&self.directories)?;
        }
        Ok(())
    }

    pub fn is_enabled(&self) -> bool {
        self.enabled
    }

    pub fn hits(&self) -> u32 {
        self.hits
    }

    pub fn misses(&self) -> u32 {
        self.misses
    }

    pub fn writes(&self) -> u32 {
        self.writes
    }

    fn record(&mut self, key: &str) {
        if self
            .stored
            .iter()
            .any(|entry| entry.key == key && entry.directories == self.directories)
        {
            return;
        }
        self.stored.push(StoredKey {
            key: key.to_string(),
            directories: self.directories.clone(),
        });
    }

    pub fn load(&mut self, key: &str) -> Option<Vec<u8>> {
        if !self.enabled {
            return None;
        }
        if let Some(bytes) = shared_load(key, &self.directories) {
            self.hits = self.hits.saturating_add(1);
            self.record(key);
            Some(bytes)
        } else {
            self.misses = self.misses.saturating_add(1);
            None
        }
    }

    pub fn store(&mut self, key: &str, bytes: &[u8]) -> Result<(), String> {
        if !self.enabled {
            return Ok(());
        }
        shared_store(key, bytes, &self.directories)?;
        self.writes = self.writes.saturating_add(1);
        self.record(key);
        Ok(())
    }

    pub fn clear(&mut self) -> Result<(), String> {
        let entries = std::mem::take(&mut self.stored);
        for entry in entries {
            let _ = shared_remove(&entry.key, &entry.directories);
        }
        Ok(())
    }

    /// Drop the runtime's references to shared cache entries.
    pub fn release(&mut self) -> Result<(), String> {
        self.clear()
    }

    pub fn disk_cache(&self) -> bool {
        self.disk_cache
    }

    pub fn directories(&self) -> &[String] {
        &self.directories
    }
}

#[cfg(test)]
mod tests {
    use super::*;

    #[test]
    fn shared_store_and_clear_roundtrip() {
        let root = osb_core::io::temp_dir_guard("osbtk-shared-cache").unwrap();
        let directory = root.join("cache");
        let dirs = vec![directory.to_string_lossy().to_string()];
        let mut cache = CacheStore::new(true, &dirs).unwrap();
        cache.store("apply-generate-test.json", b"{}").unwrap();
        assert_eq!(
            shared_load("apply-generate-test.json", &dirs).as_deref(),
            Some(&b"{}"[..])
        );
        assert!(directory.join("apply-generate-test.json").exists());
        clear_shared().unwrap();
        assert!(!directory.join("apply-generate-test.json").exists());
        assert!(shared_load("apply-generate-test.json", &dirs).is_none());
    }

    #[test]
    fn shared_memory_evicts_least_recently_used_past_the_budget() {
        const MEMORY_BUDGET: usize = 4 * 1024;
        let mut state = SharedState::default();
        let chunk = MEMORY_BUDGET / 4;
        for key in ["a", "b", "c", "d"] {
            state.insert_within(key.to_string(), vec![0; chunk], MEMORY_BUDGET);
        }
        assert_eq!(state.memory_bytes, MEMORY_BUDGET);
        // Reading `a` makes `b` the least recently used entry.
        assert!(state.get("a").is_some());
        state.insert_within("e".to_string(), vec![0; chunk], MEMORY_BUDGET);
        assert!(state.memory.contains_key("a"));
        assert!(!state.memory.contains_key("b"));
        assert_eq!(state.memory_bytes, MEMORY_BUDGET);
        // Artifacts larger than the whole budget are not kept in memory.
        state.insert_within(
            "huge".to_string(),
            vec![0; MEMORY_BUDGET + 1],
            MEMORY_BUDGET,
        );
        assert!(!state.memory.contains_key("huge"));
        state.remove("a");
        assert_eq!(state.memory_bytes, MEMORY_BUDGET - chunk);
        state.clear_memory();
        assert_eq!(
            (state.memory.len(), state.order.len(), state.memory_bytes),
            (0, 0, 0)
        );
    }
}
