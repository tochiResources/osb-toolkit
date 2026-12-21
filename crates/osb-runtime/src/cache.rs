//! Disk-backed artifact cache with an in-memory fallback.

use std::collections::HashMap;

/// Cache configuration shared by AE baking and generator options.
#[derive(Debug, Clone, Default, PartialEq)]
pub struct CacheStore {
    disk: bool,
    directories: Vec<String>,
    memory: HashMap<String, Vec<u8>>,
    hits: u32,
    misses: u32,
    writes: u32,
}

impl CacheStore {
    /// Create a cache. When `disk_cache` is true (or at least one directory is
    /// supplied), every directory is created if missing and the cache reads from
    /// all of them and writes to the first one. Otherwise artifacts stay in
    /// memory for the lifetime of the store.
    pub fn new(disk_cache: bool, directories: &[String]) -> Result<Self, String> {
        let mut dirs: Vec<String> = directories
            .iter()
            .map(|directory| directory.trim().trim_end_matches(['/', '\\']).to_string())
            .filter(|directory| !directory.is_empty())
            .collect();
        let disk = disk_cache || !dirs.is_empty();
        if disk && dirs.is_empty() {
            dirs.push("osbtk-cache".to_string());
        }
        if disk {
            for directory in &dirs {
                osb_core::io::create_dir_all(directory).map_err(|error| {
                    format!("cannot create cache directory `{directory}`: {error}")
                })?;
            }
        }
        Ok(CacheStore {
            disk,
            directories: dirs,
            memory: HashMap::new(),
            hits: 0,
            misses: 0,
            writes: 0,
        })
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

    /// Resolve the on-disk path for an artifact in the first cache directory.
    pub fn path_for(&self, key: &str) -> Option<String> {
        if !self.disk {
            return None;
        }
        let directory = self.directories.first()?;
        Some(format!("{directory}/{key}"))
    }

    /// Read an artifact from memory or the first cache directory that has it.
    pub fn load(&mut self, key: &str) -> Option<Vec<u8>> {
        if let Some(bytes) = self.memory.get(key) {
            self.hits = self.hits.saturating_add(1);
            return Some(bytes.clone());
        }
        if self.disk {
            for directory in &self.directories {
                let path = format!("{directory}/{key}");
                if let Ok(bytes) = osb_core::io::read(&path) {
                    self.memory.insert(key.to_string(), bytes.clone());
                    self.hits = self.hits.saturating_add(1);
                    return Some(bytes);
                }
            }
        }
        self.misses = self.misses.saturating_add(1);
        None
    }

    /// Store an artifact. Disk writes go to the first cache directory (creating
    /// the folder again if it disappeared).
    pub fn store(&mut self, key: &str, bytes: &[u8]) -> Result<(), String> {
        self.memory.insert(key.to_string(), bytes.to_vec());
        self.writes = self.writes.saturating_add(1);
        if self.disk {
            if let Some(directory) = self.directories.first() {
                osb_core::io::create_dir_all(directory).map_err(|error| {
                    format!("cannot create cache directory `{directory}`: {error}")
                })?;
                let path = format!("{directory}/{key}");
                if !osb_core::io::exists(&path) {
                    osb_core::io::write(&path, bytes).map_err(|error| {
                        format!("cannot write cache artifact `{path}`: {error}")
                    })?;
                }
            }
        }
        Ok(())
    }
}
