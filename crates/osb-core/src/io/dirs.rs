#[allow(unused_imports)]
use super::*;

// ------------------------------------------------------------------ queries

/// Whether a path exists (file or directory).
pub fn exists(path: impl AsRef<Path>) -> bool {
    let path = path.as_ref();
    if let Some(host) = host() {
        return host.exists(&display(path));
    }
    if use_memory() {
        return memory_lock().exists(path);
    }
    #[cfg(not(target_arch = "wasm32"))]
    {
        path.exists()
    }
    #[cfg(target_arch = "wasm32")]
    {
        false
    }
}

/// Whether a path is an existing regular file.
pub fn is_file(path: impl AsRef<Path>) -> bool {
    let path = path.as_ref();
    if let Some(host) = host() {
        return host.is_file(&display(path));
    }
    if use_memory() {
        return memory_lock().is_file(path);
    }
    #[cfg(not(target_arch = "wasm32"))]
    {
        path.is_file()
    }
    #[cfg(target_arch = "wasm32")]
    {
        false
    }
}

/// Whether a path is an existing directory.
pub fn is_dir(path: impl AsRef<Path>) -> bool {
    let path = path.as_ref();
    if let Some(host) = host() {
        return host.is_dir(&display(path));
    }
    if use_memory() {
        return memory_lock().is_dir(path);
    }
    #[cfg(not(target_arch = "wasm32"))]
    {
        path.is_dir()
    }
    #[cfg(target_arch = "wasm32")]
    {
        false
    }
}

/// Metadata for a path.
pub fn metadata(path: impl AsRef<Path>) -> Result<Metadata> {
    let path = path.as_ref();
    std::fs::metadata(path).map_err(|source| Error::new(path, source))
}

/// The size of a file in bytes.
pub fn file_size(path: impl AsRef<Path>) -> Result<u64> {
    let path = path.as_ref();
    if let Some(host) = host() {
        return host
            .file_size(&display(path))
            .map_err(|error| host_error(path, error));
    }
    if use_memory() {
        return memory_lock().file_size(path);
    }
    #[cfg(not(target_arch = "wasm32"))]
    {
        Ok(metadata(path)?.len())
    }
    #[cfg(target_arch = "wasm32")]
    {
        unsupported(path)
    }
}

/// Resolve a path to an absolute, canonical form.
pub fn canonicalize(path: impl AsRef<Path>) -> Result<PathBuf> {
    let path = path.as_ref();
    std::fs::canonicalize(path).map_err(|source| Error::new(path, source))
}

/// List a directory's entries, sorted by name.
pub fn read_dir(path: impl AsRef<Path>) -> Result<Vec<Entry>> {
    let path = path.as_ref();
    if let Some(host) = host() {
        let names = host
            .list(&display(path))
            .map_err(|error| host_error(path, error))?;
        let mut entries: Vec<Entry> = names
            .into_iter()
            .map(|name| {
                let entry_path = path.join(&name);
                let entry_text = display(&entry_path);
                Entry {
                    is_dir: host.is_dir(&entry_text),
                    is_file: host.is_file(&entry_text),
                    name,
                    path: entry_path,
                }
            })
            .collect();
        entries.sort_by(|a, b| a.name.cmp(&b.name));
        return Ok(entries);
    }
    if use_memory() {
        let names = memory_lock().list(path)?;
        let mut entries: Vec<Entry> = names
            .into_iter()
            .map(|name| {
                let entry_path = path.join(&name);
                let memory = memory_lock();
                let (is_dir, is_file) = (memory.is_dir(&entry_path), memory.is_file(&entry_path));
                Entry {
                    is_dir,
                    is_file,
                    name,
                    path: entry_path,
                }
            })
            .collect();
        entries.sort_by(|a, b| a.name.cmp(&b.name));
        return Ok(entries);
    }
    #[cfg(not(target_arch = "wasm32"))]
    {
        let reader = std::fs::read_dir(path).map_err(|source| Error::new(path, source))?;
        let mut entries = Vec::new();
        for entry in reader {
            let entry = entry.map_err(|source| Error::new(path, source))?;
            let entry_path = entry.path();
            let file_type = entry
                .file_type()
                .map_err(|source| Error::new(path, source))?;
            entries.push(Entry {
                name: entry.file_name().to_string_lossy().into_owned(),
                path: entry_path,
                is_dir: file_type.is_dir(),
                is_file: file_type.is_file(),
            });
        }
        entries.sort_by(|a, b| a.name.cmp(&b.name));
        Ok(entries)
    }
    #[cfg(target_arch = "wasm32")]
    {
        unsupported(path)
    }
}

// ---------------------------------------------------------------- mutating

/// Create a directory.
pub fn create_dir(path: impl AsRef<Path>) -> Result<()> {
    let path = path.as_ref();
    if let Some(host) = host() {
        return host
            .create_dir_all(&display(path))
            .map_err(|error| host_error(path, error));
    }
    if use_memory() {
        return memory_lock().create_dir_all(path);
    }
    #[cfg(not(target_arch = "wasm32"))]
    {
        std::fs::create_dir(path).map_err(|source| Error::new(path, source))
    }
    #[cfg(target_arch = "wasm32")]
    {
        unsupported(path)
    }
}

/// Create a directory and any missing parents.
pub fn create_dir_all(path: impl AsRef<Path>) -> Result<()> {
    let path = path.as_ref();
    if let Some(host) = host() {
        return host
            .create_dir_all(&display(path))
            .map_err(|error| host_error(path, error));
    }
    if use_memory() {
        return memory_lock().create_dir_all(path);
    }
    #[cfg(not(target_arch = "wasm32"))]
    {
        std::fs::create_dir_all(path).map_err(|source| Error::new(path, source))
    }
    #[cfg(target_arch = "wasm32")]
    {
        unsupported(path)
    }
}

/// Copy a file, returning the number of bytes copied.
pub fn copy(from: impl AsRef<Path>, to: impl AsRef<Path>) -> Result<u64> {
    let from = from.as_ref();
    let to = to.as_ref();
    if let Some(host) = host() {
        host.copy(&display(from), &display(to))
            .map_err(|error| host_error(from, error))?;
        return host
            .file_size(&display(to))
            .map_err(|error| host_error(to, error));
    }
    if use_memory() {
        memory_lock().copy(from, to)?;
        return memory_lock().file_size(to);
    }
    #[cfg(not(target_arch = "wasm32"))]
    {
        std::fs::copy(from, to).map_err(|source| Error::new(from, source))
    }
    #[cfg(target_arch = "wasm32")]
    {
        unsupported(from)
    }
}

/// Rename (or move) a file or directory.
pub fn rename(from: impl AsRef<Path>, to: impl AsRef<Path>) -> Result<()> {
    let from = from.as_ref();
    let to = to.as_ref();
    if let Some(host) = host() {
        return host
            .rename(&display(from), &display(to))
            .map_err(|error| host_error(from, error));
    }
    if use_memory() {
        return memory_lock().rename(from, to);
    }
    #[cfg(not(target_arch = "wasm32"))]
    {
        std::fs::rename(from, to).map_err(|source| Error::new(from, source))
    }
    #[cfg(target_arch = "wasm32")]
    {
        unsupported(from)
    }
}

/// Remove a file.
pub fn remove_file(path: impl AsRef<Path>) -> Result<()> {
    let path = path.as_ref();
    if let Some(host) = host() {
        return host
            .remove_file(&display(path))
            .map_err(|error| host_error(path, error));
    }
    if use_memory() {
        return memory_lock().remove_file(path);
    }
    #[cfg(not(target_arch = "wasm32"))]
    {
        std::fs::remove_file(path).map_err(|source| Error::new(path, source))
    }
    #[cfg(target_arch = "wasm32")]
    {
        unsupported(path)
    }
}

/// Remove an empty directory.
pub fn remove_dir(path: impl AsRef<Path>) -> Result<()> {
    let path = path.as_ref();
    if let Some(host) = host() {
        let text = display(path);
        let entries = host.list(&text).map_err(|error| host_error(path, error))?;
        if !entries.is_empty() {
            return Err(Error::new(
                path,
                std::io::Error::other("directory not empty"),
            ));
        }
        return host
            .remove_dir_all(&text)
            .map_err(|error| host_error(path, error));
    }
    if use_memory() {
        let key = MemoryFs::key(path);
        let mut memory = memory_lock();
        let prefix = format!("{key}/");
        if !memory.dirs.contains(&key)
            || memory.files.keys().any(|entry| entry.starts_with(&prefix))
            || memory.dirs.iter().any(|entry| entry.starts_with(&prefix))
        {
            return Err(Error::new(
                path,
                std::io::Error::new(
                    std::io::ErrorKind::NotFound,
                    "directory not found or not empty",
                ),
            ));
        }
        memory.dirs.remove(&key);
        memory.modified.remove(&key);
        return Ok(());
    }
    #[cfg(not(target_arch = "wasm32"))]
    {
        std::fs::remove_dir(path).map_err(|source| Error::new(path, source))
    }
    #[cfg(target_arch = "wasm32")]
    {
        unsupported(path)
    }
}

/// Remove a directory and everything inside it.
pub fn remove_dir_all(path: impl AsRef<Path>) -> Result<()> {
    let path = path.as_ref();
    if let Some(host) = host() {
        return host
            .remove_dir_all(&display(path))
            .map_err(|error| host_error(path, error));
    }
    if use_memory() {
        return memory_lock().remove_dir_all(path);
    }
    #[cfg(not(target_arch = "wasm32"))]
    {
        std::fs::remove_dir_all(path).map_err(|source| Error::new(path, source))
    }
    #[cfg(target_arch = "wasm32")]
    {
        unsupported(path)
    }
}

/// Set a file's Unix permission bits (no-op on other platforms).
#[cfg(unix)]
pub fn set_mode(path: impl AsRef<Path>, mode: u32) -> Result<()> {
    use std::os::unix::fs::PermissionsExt;
    let path = path.as_ref();
    std::fs::set_permissions(path, std::fs::Permissions::from_mode(mode))
        .map_err(|source| Error::new(path, source))
}

/// Set a file's Unix permission bits (no-op on other platforms).
#[cfg(not(unix))]
pub fn set_mode(_path: impl AsRef<Path>, _mode: u32) -> Result<()> {
    Ok(())
}

// ------------------------------------------------------------------- temp

/// The system temporary directory. An installed host that has a real temporary
/// directory (Node's `os.tmpdir()`) wins; memory and browser filesystems use
/// their virtual `/tmp`, and native contexts use the OS temp directory.
pub fn temp_dir() -> PathBuf {
    if let Some(host) = host() {
        if let Some(directory) = host.temp_dir() {
            return PathBuf::from(directory);
        }
        return PathBuf::from("/tmp");
    }
    if use_memory() {
        return PathBuf::from("/tmp");
    }
    #[cfg(not(target_arch = "wasm32"))]
    {
        std::env::temp_dir()
    }
    #[cfg(target_arch = "wasm32")]
    {
        PathBuf::from("/tmp")
    }
}

#[cfg(target_arch = "wasm32")]
fn process_id() -> u32 {
    0
}

#[cfg(not(target_arch = "wasm32"))]
fn process_id() -> u32 {
    std::process::id()
}

/// A unique path inside the temp directory, prefixed with `prefix`.
///
/// The path is not created; it is only guaranteed to be unique for the process.
pub fn temp_path(prefix: &str) -> PathBuf {
    use std::sync::atomic::{AtomicU64, Ordering};
    static COUNTER: AtomicU64 = AtomicU64::new(0);
    let seq = COUNTER.fetch_add(1, Ordering::Relaxed);
    let prefix = if prefix.is_empty() { "osbtk" } else { prefix };
    temp_dir().join(format!("{prefix}-{}-{seq}", process_id()))
}

/// Create (and return) a unique temporary directory prefixed with `prefix`.
pub fn temp_dir_create(prefix: &str) -> Result<PathBuf> {
    let path = temp_path(prefix);
    create_dir_all(&path)?;
    Ok(path)
}

/// A temporary directory that removes itself and everything inside it on drop.
///
/// Use this in tests and other scoped work so cache entries, generated sprites
/// and other files are cleaned up on success, assertion failure or panic. The
/// directory uses the active filesystem context, so it also removes files from
/// the memory filesystem.
#[derive(Debug)]
pub struct TempDir {
    path: PathBuf,
}

impl TempDir {
    /// Creates a unique temporary directory prefixed with `prefix`.
    pub fn new(prefix: &str) -> Result<Self> {
        Ok(Self {
            path: temp_dir_create(prefix)?,
        })
    }

    /// The directory path.
    pub fn path(&self) -> &Path {
        &self.path
    }

    /// Joins a relative path inside this temporary directory.
    pub fn join(&self, path: impl AsRef<Path>) -> PathBuf {
        self.path.join(path)
    }
}

impl std::ops::Deref for TempDir {
    type Target = Path;

    fn deref(&self) -> &Self::Target {
        &self.path
    }
}

impl AsRef<Path> for TempDir {
    fn as_ref(&self) -> &Path {
        &self.path
    }
}

impl Drop for TempDir {
    fn drop(&mut self) {
        let _ = remove_dir_all(&self.path);
    }
}

/// Creates a [`TempDir`] removed when the guard drops.
pub fn temp_dir_guard(prefix: &str) -> Result<TempDir> {
    TempDir::new(prefix)
}
