#[allow(unused_imports)]
use super::*;

/// The outcome of a write operation: whether it was persisted, the resolved path
/// and the content that was written.
#[derive(Debug, Clone, PartialEq, Eq)]
pub struct WriteResult {
    /// Whether the content was persisted to a native filesystem.
    pub written: bool,
    /// The path that was written.
    pub filepath: String,
    /// The bytes that were written.
    pub content: Vec<u8>,
}

/// A text write outcome.
#[derive(Debug, Clone, PartialEq, Eq)]
pub struct WriteTextResult {
    /// Whether the content was persisted to a native filesystem.
    pub written: bool,
    /// The path that was written.
    pub filepath: String,
    /// The text that was written.
    pub content: String,
}

#[derive(Default)]
pub(super) struct MemoryFs {
    pub(super) files: HashMap<String, Vec<u8>>,
    pub(super) dirs: HashSet<String>,
    /// Modification times in milliseconds since the Unix epoch, by key.
    pub(super) modified: HashMap<String, f64>,
}

impl MemoryFs {
    pub(super) fn new() -> Self {
        let mut dirs = HashSet::new();
        dirs.insert("/".to_string());
        Self {
            files: HashMap::new(),
            dirs,
            modified: HashMap::new(),
        }
    }

    pub(super) fn key(path: &Path) -> String {
        memory_normalize(&display(path))
    }

    pub(super) fn parent(key: &str) -> Option<String> {
        if key == "/" || key == "." {
            return None;
        }
        let trimmed = key.trim_end_matches('/');
        let index = trimmed.rfind('/');
        match index {
            Some(0) => Some("/".to_string()),
            Some(index) => Some(trimmed[..index].to_string()),
            None => None,
        }
    }

    pub(super) fn ensure_dir(&mut self, key: &str) {
        if key.is_empty() || key == "." {
            return;
        }
        let absolute = key.starts_with('/');
        let mut current = String::new();
        for part in key.split('/').filter(|part| !part.is_empty()) {
            current.push('/');
            current.push_str(part);
            self.add_dir(if absolute {
                current.clone()
            } else {
                current.trim_start_matches('/').to_string()
            });
        }
        if absolute {
            self.add_dir("/".to_string());
        } else {
            self.add_dir(key.to_string());
        }
    }

    fn add_dir(&mut self, key: String) {
        if !self.dirs.contains(&key) {
            self.modified.insert(key.clone(), now_ms());
            self.dirs.insert(key);
        }
    }

    pub(super) fn read(&self, path: &Path) -> Result<Vec<u8>> {
        let key = Self::key(path);
        self.files.get(&key).cloned().ok_or_else(|| {
            Error::new(
                path,
                std::io::Error::new(std::io::ErrorKind::NotFound, "file not found"),
            )
        })
    }

    pub(super) fn write(&mut self, path: &Path, bytes: &[u8]) -> Result<()> {
        let key = Self::key(path);
        if self.dirs.contains(&key) {
            return Err(Error::new(
                path,
                std::io::Error::other("cannot write a directory"),
            ));
        }
        if let Some(parent) = Self::parent(&key) {
            self.ensure_dir(&parent);
        }
        self.modified.insert(key.clone(), now_ms());
        self.files.insert(key, bytes.to_vec());
        Ok(())
    }

    pub(super) fn stat(&self, path: &Path) -> Result<Stat> {
        let key = Self::key(path);
        let modified_ms = self.modified.get(&key).copied();
        if let Some(bytes) = self.files.get(&key) {
            return Ok(Stat {
                is_file: true,
                size: bytes.len() as u64,
                modified_ms,
                ..Stat::default()
            });
        }
        if self.dirs.contains(&key) {
            return Ok(Stat {
                is_dir: true,
                modified_ms,
                ..Stat::default()
            });
        }
        Err(Error::new(
            path,
            std::io::Error::new(std::io::ErrorKind::NotFound, "path not found"),
        ))
    }

    pub(super) fn set_modified(&mut self, path: &Path, ms: f64) -> Result<()> {
        let key = Self::key(path);
        if !self.files.contains_key(&key) && !self.dirs.contains(&key) {
            return Err(Error::new(
                path,
                std::io::Error::new(std::io::ErrorKind::NotFound, "path not found"),
            ));
        }
        self.modified.insert(key, ms);
        Ok(())
    }

    pub(super) fn exists(&self, path: &Path) -> bool {
        let key = Self::key(path);
        self.files.contains_key(&key) || self.dirs.contains(&key)
    }

    pub(super) fn is_file(&self, path: &Path) -> bool {
        self.files.contains_key(&Self::key(path))
    }

    pub(super) fn is_dir(&self, path: &Path) -> bool {
        self.dirs.contains(&Self::key(path))
    }

    pub(super) fn file_size(&self, path: &Path) -> Result<u64> {
        self.read(path).map(|bytes| bytes.len() as u64)
    }

    pub(super) fn create_dir_all(&mut self, path: &Path) -> Result<()> {
        let key = Self::key(path);
        if self.files.contains_key(&key) {
            return Err(Error::new(path, std::io::Error::other("path is a file")));
        }
        self.ensure_dir(&key);
        Ok(())
    }

    pub(super) fn list(&self, path: &Path) -> Result<Vec<String>> {
        let key = Self::key(path);
        if !self.dirs.contains(&key) {
            return Err(Error::new(
                path,
                std::io::Error::new(std::io::ErrorKind::NotFound, "directory not found"),
            ));
        }
        let prefix = if key == "/" {
            "/".to_string()
        } else {
            format!("{key}/")
        };
        let mut entries = HashSet::new();
        for entry in self.files.keys().chain(self.dirs.iter()) {
            if entry == &key || !entry.starts_with(&prefix) {
                continue;
            }
            let remainder = &entry[prefix.len()..];
            if remainder.is_empty() {
                continue;
            }
            if let Some(name) = remainder.split('/').next() {
                if !name.is_empty() {
                    entries.insert(name.to_string());
                }
            }
        }
        let mut entries: Vec<String> = entries.into_iter().collect();
        entries.sort();
        Ok(entries)
    }

    pub(super) fn remove_file(&mut self, path: &Path) -> Result<()> {
        let key = Self::key(path);
        if self.files.remove(&key).is_some() {
            self.modified.remove(&key);
            Ok(())
        } else {
            Err(Error::new(
                path,
                std::io::Error::new(std::io::ErrorKind::NotFound, "file not found"),
            ))
        }
    }

    pub(super) fn remove_dir_all(&mut self, path: &Path) -> Result<()> {
        let key = Self::key(path);
        let prefix = if key == "/" {
            "/".to_string()
        } else {
            format!("{key}/")
        };
        let before = self.files.len() + self.dirs.len();
        self.files
            .retain(|entry, _| entry != &key && !entry.starts_with(&prefix));
        self.dirs
            .retain(|entry| entry != &key && !entry.starts_with(&prefix));
        self.modified
            .retain(|entry, _| entry != &key && !entry.starts_with(&prefix));
        if key == "/" {
            self.add_dir("/".to_string());
        }
        if before == self.files.len() + self.dirs.len() && key != "/" {
            Err(Error::new(
                path,
                std::io::Error::new(std::io::ErrorKind::NotFound, "directory not found"),
            ))
        } else {
            Ok(())
        }
    }

    pub(super) fn copy(&mut self, from: &Path, to: &Path) -> Result<()> {
        let bytes = self.read(from)?;
        self.write(to, &bytes)
    }

    pub(super) fn rename(&mut self, from: &Path, to: &Path) -> Result<()> {
        let source = Self::key(from);
        let target = Self::key(to);
        if let Some(bytes) = self.files.remove(&source) {
            if let Some(parent) = Self::parent(&target) {
                self.ensure_dir(&parent);
            }
            let modified = self.modified.remove(&source).unwrap_or_else(now_ms);
            self.modified.insert(target.clone(), modified);
            self.files.insert(target, bytes);
            return Ok(());
        }
        if self.dirs.contains(&source) {
            let prefix = format!("{source}/");
            let files: Vec<(String, Vec<u8>)> = self
                .files
                .iter()
                .filter(|(entry, _)| entry.starts_with(&prefix))
                .map(|(entry, bytes)| {
                    (format!("{target}{}", &entry[source.len()..]), bytes.clone())
                })
                .collect();
            let dirs: Vec<String> = self
                .dirs
                .iter()
                .filter(|entry| entry.starts_with(&prefix))
                .map(|entry| format!("{target}{}", &entry[source.len()..]))
                .collect();
            self.files.retain(|entry, _| !entry.starts_with(&prefix));
            self.dirs.retain(|entry| !entry.starts_with(&prefix));
            self.modified.retain(|entry, _| !entry.starts_with(&prefix));
            self.ensure_dir(&target);
            for dir in dirs {
                self.ensure_dir(&dir);
            }
            for (entry, bytes) in files {
                if let Some(parent) = Self::parent(&entry) {
                    self.ensure_dir(&parent);
                }
                self.modified.insert(entry.clone(), now_ms());
                self.files.insert(entry, bytes);
            }
            return Ok(());
        }
        Err(Error::new(
            from,
            std::io::Error::new(std::io::ErrorKind::NotFound, "path not found"),
        ))
    }
}

pub(super) fn memory_normalize(input: &str) -> String {
    let replaced = input.replace('\\', "/");
    let absolute = replaced.starts_with('/');
    let mut parts: Vec<&str> = Vec::new();
    for part in replaced.split('/') {
        match part {
            "" | "." => {}
            ".." => {
                if !parts.is_empty() && parts.last() != Some(&"..") {
                    parts.pop();
                } else if !absolute {
                    parts.push("..");
                }
            }
            other => parts.push(other),
        }
    }
    let joined = parts.join("/");
    if absolute {
        format!("/{joined}")
    } else if joined.is_empty() {
        ".".to_string()
    } else {
        joined
    }
}
