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
use std::sync::{Arc, LazyLock, Mutex};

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

    /// The type, size and timestamps of a path. The default builds it from
    /// [`Host::is_file`], [`Host::is_dir`] and [`Host::file_size`], with no times.
    fn stat(&self, path: &str) -> std::result::Result<Stat, String> {
        basic_stat(self, path)
    }

    /// Set when a file was last modified, in milliseconds since the Unix epoch.
    fn set_modified(&self, path: &str, _ms: f64) -> std::result::Result<(), String> {
        Err(format!(
            "this filesystem host cannot set modification times: {path}"
        ))
    }

    /// The host's temporary directory, when it has a real one (Node's
    /// `os.tmpdir()`, for example). Without it, `osb_core::io::temp_dir` falls
    /// back to the memory filesystem's `/tmp`.
    fn temp_dir(&self) -> Option<String> {
        None
    }
}

thread_local! {
    static HOST: RefCell<Option<Rc<dyn Host>>> = const { RefCell::new(None) };
    static FILESYSTEM: Cell<FilesystemContext> = const { Cell::new(FilesystemContext::Native) };
}

static MEMORY: LazyLock<Mutex<MemoryFs>> = LazyLock::new(|| Mutex::new(MemoryFs::new()));

/// A process-wide host, shared by every thread (a mounted SQLite database, say).
/// It takes precedence over the thread's own host, so FFI callers that hop
/// between OS threads (Go goroutines, Java thread pools) all see it.
static SHARED_HOST: Mutex<Option<Arc<dyn Host + Send + Sync>>> = Mutex::new(None);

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
    shared_host().is_some() || HOST.with(|slot| slot.borrow().is_some())
}

/// Whether operations reach the native file system directly: no host is
/// installed and the memory context is not selected.
pub fn uses_native_filesystem() -> bool {
    !has_host() && filesystem() == FilesystemContext::Native
}

/// Installs a process-wide host that every thread uses ahead of its own host.
pub fn install_shared_host(host: Arc<dyn Host + Send + Sync>) {
    *shared_slot() = Some(host);
}

/// Removes the process-wide host and returns it.
pub fn take_shared_host() -> Option<Arc<dyn Host + Send + Sync>> {
    shared_slot().take()
}

fn shared_slot() -> std::sync::MutexGuard<'static, Option<Arc<dyn Host + Send + Sync>>> {
    SHARED_HOST
        .lock()
        .unwrap_or_else(|error| error.into_inner())
}

fn shared_host() -> Option<Arc<dyn Host + Send + Sync>> {
    shared_slot().clone()
}

/// Lends a shared host to code that takes an `Rc<dyn Host>`.
struct SharedHost(Arc<dyn Host + Send + Sync>);

impl Host for SharedHost {
    fn read(&self, path: &str) -> std::result::Result<Vec<u8>, String> {
        self.0.read(path)
    }
    fn write(&self, path: &str, bytes: &[u8]) -> std::result::Result<(), String> {
        self.0.write(path, bytes)
    }
    fn exists(&self, path: &str) -> bool {
        self.0.exists(path)
    }
    fn is_file(&self, path: &str) -> bool {
        self.0.is_file(path)
    }
    fn is_dir(&self, path: &str) -> bool {
        self.0.is_dir(path)
    }
    fn file_size(&self, path: &str) -> std::result::Result<u64, String> {
        self.0.file_size(path)
    }
    fn list(&self, path: &str) -> std::result::Result<Vec<String>, String> {
        self.0.list(path)
    }
    fn create_dir_all(&self, path: &str) -> std::result::Result<(), String> {
        self.0.create_dir_all(path)
    }
    fn remove_file(&self, path: &str) -> std::result::Result<(), String> {
        self.0.remove_file(path)
    }
    fn remove_dir_all(&self, path: &str) -> std::result::Result<(), String> {
        self.0.remove_dir_all(path)
    }
    fn copy(&self, from: &str, to: &str) -> std::result::Result<(), String> {
        self.0.copy(from, to)
    }
    fn rename(&self, from: &str, to: &str) -> std::result::Result<(), String> {
        self.0.rename(from, to)
    }
    fn stat(&self, path: &str) -> std::result::Result<Stat, String> {
        self.0.stat(path)
    }
    fn set_modified(&self, path: &str, ms: f64) -> std::result::Result<(), String> {
        self.0.set_modified(path, ms)
    }
    fn temp_dir(&self) -> Option<String> {
        self.0.temp_dir()
    }
}

fn use_memory() -> bool {
    filesystem() == FilesystemContext::Memory && !has_host()
}

fn memory_lock() -> std::sync::MutexGuard<'static, MemoryFs> {
    MEMORY.lock().unwrap_or_else(|error| error.into_inner())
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

/// A [`Stat`] built from a host's type and size queries, with no times: the
/// default [`Host::stat`].
pub fn basic_stat<H: Host + ?Sized>(host: &H, path: &str) -> std::result::Result<Stat, String> {
    if host.is_file(path) {
        Ok(Stat {
            is_file: true,
            size: host.file_size(path)?,
            ..Stat::default()
        })
    } else if host.is_dir(path) {
        Ok(Stat {
            is_dir: true,
            ..Stat::default()
        })
    } else {
        Err(format!("path not found: {path}"))
    }
}

fn host() -> Option<Rc<dyn Host>> {
    if let Some(shared) = shared_host() {
        return Some(Rc::new(SharedHost(shared)));
    }
    HOST.with(|slot| slot.borrow().clone())
}

fn display(path: &Path) -> String {
    path.to_string_lossy().into_owned()
}

fn host_error(path: &Path, message: String) -> Error {
    Error::new(path, std::io::Error::other(message))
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

#[cfg(test)]
mod tests;

mod memory;
pub use memory::*;
mod files;
pub use files::*;
mod dirs;
pub use dirs::*;
mod stat;
pub use stat::*;
mod streams;
pub use streams::*;
pub mod picker;
pub use picker::*;
