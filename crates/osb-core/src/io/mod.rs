//! File-operations API shared by every `osb-*` crate.
//!
//! This is the **single** place the toolkit talks to the filesystem. Crates must
//! go through these functions instead of calling `std::fs` directly, so path
//! handling, temp files, atomic writes and error context stay consistent and are
//! only implemented once.
//!
//! ```
//! # fn main() -> Result<(), osb_core::io::Error> {
//! let path = osb_core::io::temp_path("demo");
//! osb_core::io::write_string(&path, "hello")?;
//! assert_eq!(osb_core::io::read_string(&path)?, "hello");
//! osb_core::io::remove_file(&path)?;
//! # Ok(())
//! # }
//! ```
//!
//! Every fallible function returns [`Result`], carrying the offending path for
//! context. The error converts into [`std::io::Error`], so it composes with APIs
//! that already use `std::io::Result`.

pub mod path;

use std::cell::{Cell, RefCell};
use std::collections::{HashMap, HashSet};
#[cfg(not(target_arch = "wasm32"))]
use std::fs::OpenOptions;
use std::fs::{File, Metadata};
use std::io::Read;
#[cfg(not(target_arch = "wasm32"))]
use std::io::Write;
use std::path::{Path, PathBuf};
use std::rc::Rc;
use std::sync::{LazyLock, Mutex};

use thiserror::Error;

/// A global filesystem host. When installed, every `osb_core::io` operation
/// (and therefore every runtime/library class that uses it) routes through the
/// host instead of the native filesystem. This is how the WASM/JS SDK shares
/// one host across `IO`, `Parsing`, `Image`, `ImageGen`, `Media`, `Optimize`,
/// the runtime context and gameplay asset lookups.
pub trait Host {
    fn read(&self, path: &str) -> std::result::Result<Vec<u8>, String>;
    fn write(&self, path: &str, bytes: &[u8]) -> std::result::Result<(), String>;
    fn exists(&self, path: &str) -> bool;
    fn is_file(&self, path: &str) -> bool;
    fn is_dir(&self, path: &str) -> bool;
    fn file_size(&self, path: &str) -> std::result::Result<u64, String>;
    fn list(&self, path: &str) -> std::result::Result<Vec<String>, String>;
    fn create_dir_all(&self, path: &str) -> std::result::Result<(), String>;
    fn remove_file(&self, path: &str) -> std::result::Result<(), String>;
    fn remove_dir_all(&self, path: &str) -> std::result::Result<(), String>;
    fn copy(&self, from: &str, to: &str) -> std::result::Result<(), String>;
    fn rename(&self, from: &str, to: &str) -> std::result::Result<(), String>;
}

thread_local! {
    static HOST: RefCell<Option<Rc<dyn Host>>> = const { RefCell::new(None) };
    static FILESYSTEM: Cell<FilesystemContext> = const { Cell::new(FilesystemContext::Native) };
}

static MEMORY: LazyLock<Mutex<MemoryFs>> = LazyLock::new(|| Mutex::new(MemoryFs::new()));

/// The filesystem backend selected for `osb_core::io` operations.
#[derive(Debug, Clone, Copy, PartialEq, Eq, Default)]
pub enum FilesystemContext {
    /// The native filesystem (or the installed host on WASM). Writes are persisted.
    #[default]
    Native,
    /// An in-memory filesystem (or the installed JS host on WASM). Writes are not
    /// reported as persisted to the native filesystem.
    Memory,
}

impl FilesystemContext {
    /// Parses the SDK option value (`native` or `memory`).
    pub fn from_name(name: &str) -> Option<Self> {
        match name.to_ascii_lowercase().as_str() {
            "native" => Some(Self::Native),
            "memory" => Some(Self::Memory),
            _ => None,
        }
    }

    /// The lowercase wire name of the context.
    pub fn as_str(self) -> &'static str {
        match self {
            Self::Native => "native",
            Self::Memory => "memory",
        }
    }

    /// Whether writes in this context are persisted to a native filesystem.
    pub fn writes_are_written(self) -> bool {
        matches!(self, Self::Native)
    }
}

/// The active filesystem context. Defaults to the native filesystem.
pub fn filesystem() -> FilesystemContext {
    FILESYSTEM.with(Cell::get)
}

/// Selects the active filesystem context.
pub fn set_filesystem(context: FilesystemContext) {
    FILESYSTEM.with(|slot| slot.set(context));
}

/// Restores the active filesystem context when dropped.
pub struct FilesystemGuard {
    previous: FilesystemContext,
}

impl Drop for FilesystemGuard {
    fn drop(&mut self) {
        set_filesystem(self.previous);
    }
}

/// Selects the filesystem context for the current scope and restores it on drop.
pub fn with_filesystem(context: FilesystemContext) -> FilesystemGuard {
    let previous = filesystem();
    set_filesystem(context);
    FilesystemGuard { previous }
}

/// Whether an installed filesystem host is available.
pub fn has_host() -> bool {
    HOST.with(|slot| slot.borrow().is_some())
}

fn use_memory() -> bool {
    filesystem() == FilesystemContext::Memory && !has_host()
}

fn memory_lock() -> std::sync::MutexGuard<'static, MemoryFs> {
    MEMORY.lock().unwrap_or_else(|error| error.into_inner())
}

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
struct MemoryFs {
    files: HashMap<String, Vec<u8>>,
    dirs: HashSet<String>,
}

impl MemoryFs {
    fn new() -> Self {
        let mut dirs = HashSet::new();
        dirs.insert("/".to_string());
        Self {
            files: HashMap::new(),
            dirs,
        }
    }

    fn key(path: &Path) -> String {
        memory_normalize(&display(path))
    }

    fn parent(key: &str) -> Option<String> {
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

    fn ensure_dir(&mut self, key: &str) {
        if key.is_empty() || key == "." {
            return;
        }
        let absolute = key.starts_with('/');
        let mut current = String::new();
        for part in key.split('/').filter(|part| !part.is_empty()) {
            current.push('/');
            current.push_str(part);
            self.dirs.insert(if absolute {
                current.clone()
            } else {
                current.trim_start_matches('/').to_string()
            });
        }
        if absolute {
            self.dirs.insert("/".to_string());
        } else {
            self.dirs.insert(key.to_string());
        }
    }

    fn read(&self, path: &Path) -> Result<Vec<u8>> {
        let key = Self::key(path);
        self.files.get(&key).cloned().ok_or_else(|| {
            Error::new(
                path,
                std::io::Error::new(std::io::ErrorKind::NotFound, "file not found"),
            )
        })
    }

    fn write(&mut self, path: &Path, bytes: &[u8]) -> Result<()> {
        let key = Self::key(path);
        if self.dirs.contains(&key) {
            return Err(Error::new(
                path,
                std::io::Error::new(std::io::ErrorKind::Other, "cannot write a directory"),
            ));
        }
        if let Some(parent) = Self::parent(&key) {
            self.ensure_dir(&parent);
        }
        self.files.insert(key, bytes.to_vec());
        Ok(())
    }

    fn exists(&self, path: &Path) -> bool {
        let key = Self::key(path);
        self.files.contains_key(&key) || self.dirs.contains(&key)
    }

    fn is_file(&self, path: &Path) -> bool {
        self.files.contains_key(&Self::key(path))
    }

    fn is_dir(&self, path: &Path) -> bool {
        self.dirs.contains(&Self::key(path))
    }

    fn file_size(&self, path: &Path) -> Result<u64> {
        self.read(path).map(|bytes| bytes.len() as u64)
    }

    fn create_dir_all(&mut self, path: &Path) -> Result<()> {
        let key = Self::key(path);
        if self.files.contains_key(&key) {
            return Err(Error::new(
                path,
                std::io::Error::new(std::io::ErrorKind::Other, "path is a file"),
            ));
        }
        self.ensure_dir(&key);
        Ok(())
    }

    fn list(&self, path: &Path) -> Result<Vec<String>> {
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

    fn remove_file(&mut self, path: &Path) -> Result<()> {
        let key = Self::key(path);
        if self.files.remove(&key).is_some() {
            Ok(())
        } else {
            Err(Error::new(
                path,
                std::io::Error::new(std::io::ErrorKind::NotFound, "file not found"),
            ))
        }
    }

    fn remove_dir_all(&mut self, path: &Path) -> Result<()> {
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
        if key == "/" {
            self.dirs.insert("/".to_string());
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

    fn copy(&mut self, from: &Path, to: &Path) -> Result<()> {
        let bytes = self.read(from)?;
        self.write(to, &bytes)
    }

    fn rename(&mut self, from: &Path, to: &Path) -> Result<()> {
        let source = Self::key(from);
        let target = Self::key(to);
        if let Some(bytes) = self.files.remove(&source) {
            if let Some(parent) = Self::parent(&target) {
                self.ensure_dir(&parent);
            }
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
            self.ensure_dir(&target);
            for dir in dirs {
                self.ensure_dir(&dir);
            }
            for (entry, bytes) in files {
                if let Some(parent) = Self::parent(&entry) {
                    self.ensure_dir(&parent);
                }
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

fn memory_normalize(input: &str) -> String {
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

/// Installs the process/thread-global filesystem host used by every
/// `osb_core::io` operation.
pub fn install_host(host: Rc<dyn Host>) {
    HOST.with(|slot| *slot.borrow_mut() = Some(host));
}

/// Removes the installed global filesystem host, restoring native access.
pub fn clear_host() {
    HOST.with(|slot| *slot.borrow_mut() = None);
}

fn host() -> Option<Rc<dyn Host>> {
    HOST.with(|slot| slot.borrow().clone())
}

fn display(path: &Path) -> String {
    path.to_string_lossy().into_owned()
}

fn host_error(path: &Path, message: String) -> Error {
    Error::new(
        path,
        std::io::Error::new(std::io::ErrorKind::Other, message),
    )
}

#[cfg(target_arch = "wasm32")]
fn unsupported<T>(path: &Path) -> Result<T> {
    Err(Error::new(
        path,
        std::io::Error::new(
            std::io::ErrorKind::Unsupported,
            "file operations are not available in this environment",
        ),
    ))
}

pub use path::{
    extension, file_name, file_stem, is_absolute, join, normalize, normalize_separators, parent,
    relative_to, to_forward_slashes,
};

/// A file-operations error, annotated with the path it happened on.
#[derive(Debug, Error)]
#[error("{}: {source}", path.display())]
pub struct Error {
    path: PathBuf,
    #[source]
    source: std::io::Error,
}

impl Error {
    /// Wrap an I/O error with the path it happened on.
    pub fn new(path: impl Into<PathBuf>, source: std::io::Error) -> Self {
        Self {
            path: path.into(),
            source,
        }
    }

    /// The path the operation was acting on.
    pub fn path(&self) -> &Path {
        &self.path
    }

    /// The underlying I/O error kind.
    pub fn kind(&self) -> std::io::ErrorKind {
        self.source.kind()
    }

    /// The underlying I/O error.
    pub fn source_error(&self) -> &std::io::Error {
        &self.source
    }
}

/// The toolkit's file-operation result type.
pub type Result<T> = std::result::Result<T, Error>;

impl From<Error> for std::io::Error {
    fn from(error: Error) -> Self {
        std::io::Error::new(error.source.kind(), error.to_string())
    }
}

/// One directory entry, resolved to a plain, owned value.
#[derive(Debug, Clone)]
pub struct Entry {
    /// Full path of the entry.
    pub path: PathBuf,
    /// The entry's file name.
    pub name: String,
    /// Whether the entry is a directory.
    pub is_dir: bool,
    /// Whether the entry is a regular file.
    pub is_file: bool,
}

// ------------------------------------------------------------------ reading

/// Read a file into a byte vector.
pub fn read(path: impl AsRef<Path>) -> Result<Vec<u8>> {
    let path = path.as_ref();
    if let Some(host) = host() {
        return host
            .read(&display(path))
            .map_err(|error| host_error(path, error));
    }
    if use_memory() {
        return memory_lock().read(path);
    }
    #[cfg(not(target_arch = "wasm32"))]
    {
        std::fs::read(path).map_err(|source| Error::new(path, source))
    }
    #[cfg(target_arch = "wasm32")]
    {
        unsupported(path)
    }
}

/// Read a file into a UTF-8 string.
pub fn read_string(path: impl AsRef<Path>) -> Result<String> {
    let path = path.as_ref();
    let bytes = read(path)?;
    String::from_utf8(bytes).map_err(|error| {
        Error::new(
            path,
            std::io::Error::new(
                std::io::ErrorKind::InvalidData,
                format!("invalid UTF-8: {error}"),
            ),
        )
    })
}

/// Read a file's lines, without trailing line terminators.
pub fn read_lines(path: impl AsRef<Path>) -> Result<Vec<String>> {
    Ok(read_string(path)?
        .lines()
        .map(|line| line.trim_end_matches('\r').to_string())
        .collect())
}

/// Open a file for reading.
pub fn open(path: impl AsRef<Path>) -> Result<File> {
    let path = path.as_ref();
    File::open(path).map_err(|source| Error::new(path, source))
}

/// Read from a reader until EOF into a byte vector.
pub fn read_all<R: Read>(mut reader: R) -> Result<Vec<u8>> {
    let mut buffer = Vec::new();
    reader
        .read_to_end(&mut buffer)
        .map_err(|source| Error::new(PathBuf::from("<reader>"), source))?;
    Ok(buffer)
}

// ------------------------------------------------------------------ writing

/// Write bytes to a file, creating or truncating it.
pub fn write(path: impl AsRef<Path>, bytes: impl AsRef<[u8]>) -> Result<WriteResult> {
    let path = path.as_ref();
    let content = bytes.as_ref().to_vec();
    if let Some(host) = host() {
        host.write(&display(path), &content)
            .map_err(|error| host_error(path, error))?;
        return Ok(WriteResult {
            written: filesystem().writes_are_written(),
            filepath: display(path),
            content,
        });
    }
    if use_memory() {
        memory_lock().write(path, &content)?;
        return Ok(WriteResult {
            written: filesystem().writes_are_written(),
            filepath: display(path),
            content,
        });
    }
    #[cfg(not(target_arch = "wasm32"))]
    {
        std::fs::write(path, &content).map_err(|source| Error::new(path, source))?;
        Ok(WriteResult {
            written: filesystem().writes_are_written(),
            filepath: display(path),
            content,
        })
    }
    #[cfg(target_arch = "wasm32")]
    {
        unsupported(path)
    }
}

/// Write a string to a file, creating or truncating it.
pub fn write_string(path: impl AsRef<Path>, contents: impl AsRef<str>) -> Result<WriteTextResult> {
    let path = path.as_ref();
    let content = contents.as_ref().to_string();
    let result = write(path, content.as_bytes())?;
    Ok(WriteTextResult {
        written: result.written,
        filepath: result.filepath,
        content,
    })
}

/// Write bytes and return whether they were persisted, the path and the content.
pub fn write_result(path: impl AsRef<Path>, bytes: impl AsRef<[u8]>) -> Result<WriteResult> {
    write(path, bytes)
}

/// Write text and return whether it was persisted, the path and the content.
pub fn write_string_result(
    path: impl AsRef<Path>,
    contents: impl AsRef<str>,
) -> Result<WriteTextResult> {
    write_string(path, contents)
}

/// Create a file for writing, creating or truncating it.
pub fn create(path: impl AsRef<Path>) -> Result<File> {
    let path = path.as_ref();
    File::create(path).map_err(|source| Error::new(path, source))
}

/// Append bytes to a file, creating it when missing.
pub fn append(path: impl AsRef<Path>, bytes: impl AsRef<[u8]>) -> Result<()> {
    let path = path.as_ref();
    if host().is_some() {
        let mut existing = if exists(path) {
            read(path)?
        } else {
            Vec::new()
        };
        existing.extend_from_slice(bytes.as_ref());
        return write(path, existing).map(|_| ());
    }
    #[cfg(not(target_arch = "wasm32"))]
    {
        let mut file = OpenOptions::new()
            .create(true)
            .append(true)
            .open(path)
            .map_err(|source| Error::new(path, source))?;
        file.write_all(bytes.as_ref())
            .map_err(|source| Error::new(path, source))
    }
    #[cfg(target_arch = "wasm32")]
    {
        unsupported(path)
    }
}

/// Write bytes atomically: to a sibling temp file, then rename over the target.
pub fn write_atomic(path: impl AsRef<Path>, bytes: impl AsRef<[u8]>) -> Result<()> {
    let path = path.as_ref();
    let directory = path.parent().filter(|p| !p.as_os_str().is_empty());
    let name = file_name(path).unwrap_or_else(|| "osb".to_string());
    let temp = match directory {
        Some(directory) => directory.join(format!(".{name}.tmp{}", std::process::id())),
        None => PathBuf::from(format!(".{name}.tmp{}", std::process::id())),
    };
    write(&temp, bytes)?;
    if let Err(error) = rename(&temp, path) {
        let _ = remove_file(&temp);
        return Err(error);
    }
    Ok(())
}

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

/// The system temporary directory.
pub fn temp_dir() -> PathBuf {
    #[cfg(not(target_arch = "wasm32"))]
    {
        std::env::temp_dir()
    }
    #[cfg(target_arch = "wasm32")]
    {
        PathBuf::from("/tmp")
    }
}

/// A unique path inside the temp directory, prefixed with `prefix`.
///
/// The path is not created; it is only guaranteed to be unique for the process.
pub fn temp_path(prefix: &str) -> PathBuf {
    use std::sync::atomic::{AtomicU64, Ordering};
    static COUNTER: AtomicU64 = AtomicU64::new(0);
    let seq = COUNTER.fetch_add(1, Ordering::Relaxed);
    temp_dir().join(format!("{prefix}-{}-{seq}", std::process::id()))
}

/// Create (and return) a unique temporary directory prefixed with `prefix`.
pub fn temp_dir_create(prefix: &str) -> Result<PathBuf> {
    let path = temp_path(prefix);
    create_dir_all(&path)?;
    Ok(path)
}

#[cfg(test)]
mod tests {
    use super::*;

    #[test]
    fn round_trips_bytes_and_text() {
        let path = temp_path("osb-io-roundtrip");
        write(&path, b"hello").unwrap();
        assert_eq!(read(&path).unwrap(), b"hello");
        write_string(&path, "line1\nline2\n").unwrap();
        assert_eq!(read_lines(&path).unwrap(), vec!["line1", "line2"]);
        assert!(is_file(&path));
        assert_eq!(file_size(&path).unwrap(), 12);
        remove_file(&path).unwrap();
    }

    #[test]
    fn atomic_write_replaces_contents() {
        let path = temp_path("osb-io-atomic");
        write_atomic(&path, b"one").unwrap();
        write_atomic(&path, b"two").unwrap();
        assert_eq!(read(&path).unwrap(), b"two");
        remove_file(&path).unwrap();
    }

    #[test]
    fn lists_and_removes_a_tree() {
        let dir = temp_dir_create("osb-io-tree").unwrap();
        write(dir.join("a.txt"), b"a").unwrap();
        create_dir_all(dir.join("nested")).unwrap();
        write(dir.join("nested").join("b.txt"), b"b").unwrap();

        let names: Vec<_> = read_dir(&dir)
            .unwrap()
            .into_iter()
            .map(|e| e.name)
            .collect();
        assert_eq!(names, vec!["a.txt", "nested"]);
        assert!(read_dir(&dir).unwrap()[1].is_dir);

        remove_dir_all(&dir).unwrap();
        assert!(!exists(&dir));
    }

    #[test]
    fn errors_carry_the_path_and_convert_to_io() {
        let path = temp_path("osb-io-missing");
        let error = read(&path).unwrap_err();
        assert_eq!(error.kind(), std::io::ErrorKind::NotFound);
        assert_eq!(error.path(), path.as_path());
        let io: std::io::Error = error.into();
        assert_eq!(io.kind(), std::io::ErrorKind::NotFound);
    }

    #[test]
    fn writes_report_whether_they_persisted_in_memory_context() {
        let path = temp_path("osb-io-memory");
        let native = write_string(&path, "native").unwrap();
        assert!(native.written);
        assert_eq!(native.content, "native");
        assert_eq!(native.filepath, display(&path));
        remove_file(&path).unwrap();

        let _guard = with_filesystem(FilesystemContext::Memory);
        let written = write_string(&path, "memory").unwrap();
        assert!(!written.written);
        assert_eq!(written.content, "memory");
        assert_eq!(written.filepath, display(&path));
        assert!(exists(&path));
        assert_eq!(read_string(&path).unwrap(), "memory");
        let bytes = write(&path, b"bytes").unwrap();
        assert!(!bytes.written);
        assert_eq!(bytes.content, b"bytes");
        remove_file(&path).unwrap();
        assert!(!exists(&path));
    }
}
