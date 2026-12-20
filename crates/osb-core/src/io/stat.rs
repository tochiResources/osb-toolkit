#[allow(unused_imports)]
use super::*;

/// What a path is and its size and timestamps, as [`stat`] returns it.
///
/// Times are milliseconds since the Unix epoch. A time the platform or the
/// installed host does not record is `None` (Linux file systems often have no
/// creation time; the in-memory file systems record only modification times).
#[derive(Debug, Clone, Copy, PartialEq, Default)]
pub struct Stat {
    /// Whether the path is a regular file.
    pub is_file: bool,
    /// Whether the path is a directory.
    pub is_dir: bool,
    /// Whether the path itself is a symbolic link (the other fields describe
    /// its target).
    pub is_symlink: bool,
    /// The size in bytes (`0` for directories).
    pub size: u64,
    /// When the content was last modified.
    pub modified_ms: Option<f64>,
    /// When the path was created.
    pub created_ms: Option<f64>,
    /// When the content was last read.
    pub accessed_ms: Option<f64>,
    /// Whether the path is read-only.
    pub readonly: bool,
}

/// The current time in milliseconds since the Unix epoch.
pub fn now_ms() -> f64 {
    #[cfg(not(target_arch = "wasm32"))]
    {
        system_time_ms(std::time::SystemTime::now()).unwrap_or(0.0)
    }
    #[cfg(target_arch = "wasm32")]
    {
        js_sys::Date::now()
    }
}

#[cfg(not(target_arch = "wasm32"))]
fn system_time_ms(time: std::time::SystemTime) -> Option<f64> {
    match time.duration_since(std::time::UNIX_EPOCH) {
        Ok(after) => Some(after.as_secs_f64() * 1000.0),
        Err(before) => Some(-before.duration().as_secs_f64() * 1000.0),
    }
}

#[cfg(not(target_arch = "wasm32"))]
fn ms_system_time(ms: f64) -> std::time::SystemTime {
    let offset = std::time::Duration::from_secs_f64(ms.abs() / 1000.0);
    if ms >= 0.0 {
        std::time::UNIX_EPOCH + offset
    } else {
        std::time::UNIX_EPOCH - offset
    }
}

fn not_found(path: &Path) -> Error {
    Error::new(
        path,
        std::io::Error::new(std::io::ErrorKind::NotFound, "path not found"),
    )
}

/// The type, size and timestamps of a file or directory (following symbolic links).
pub fn stat(path: impl AsRef<Path>) -> Result<Stat> {
    let path = path.as_ref();
    if let Some(host) = host() {
        return host
            .stat(&display(path))
            .map_err(|error| host_error(path, error));
    }
    if use_memory() {
        return memory_lock().stat(path);
    }
    #[cfg(not(target_arch = "wasm32"))]
    {
        let metadata = metadata(path)?;
        let is_symlink = std::fs::symlink_metadata(path)
            .map(|link| link.file_type().is_symlink())
            .unwrap_or(false);
        Ok(Stat {
            is_file: metadata.is_file(),
            is_dir: metadata.is_dir(),
            is_symlink,
            size: if metadata.is_dir() { 0 } else { metadata.len() },
            modified_ms: metadata.modified().ok().and_then(system_time_ms),
            created_ms: metadata.created().ok().and_then(system_time_ms),
            accessed_ms: metadata.accessed().ok().and_then(system_time_ms),
            readonly: metadata.permissions().readonly(),
        })
    }
    #[cfg(target_arch = "wasm32")]
    {
        unsupported(path)
    }
}

/// When a file or directory was last modified, in milliseconds since the Unix
/// epoch. Fails when the path is missing or its file system records no time.
pub fn modified_ms(path: impl AsRef<Path>) -> Result<f64> {
    let path = path.as_ref();
    stat(path)?.modified_ms.ok_or_else(|| {
        Error::new(
            path,
            std::io::Error::new(
                std::io::ErrorKind::Unsupported,
                "the file system records no modification time",
            ),
        )
    })
}

/// Set when a file was last modified, in milliseconds since the Unix epoch.
pub fn set_modified_ms(path: impl AsRef<Path>, ms: f64) -> Result<()> {
    let path = path.as_ref();
    if !ms.is_finite() {
        return Err(Error::new(
            path,
            std::io::Error::new(
                std::io::ErrorKind::InvalidInput,
                "the modification time must be a finite number",
            ),
        ));
    }
    if let Some(host) = host() {
        return host
            .set_modified(&display(path), ms)
            .map_err(|error| host_error(path, error));
    }
    if use_memory() {
        return memory_lock().set_modified(path, ms);
    }
    #[cfg(not(target_arch = "wasm32"))]
    {
        let file = OpenOptions::new()
            .write(true)
            .open(path)
            .map_err(|source| Error::new(path, source))?;
        file.set_modified(ms_system_time(ms))
            .map_err(|source| Error::new(path, source))
    }
    #[cfg(target_arch = "wasm32")]
    {
        unsupported(path)
    }
}

/// Create a file when it is missing, then set its modification time to now.
pub fn touch(path: impl AsRef<Path>) -> Result<()> {
    let path = path.as_ref();
    if !exists(path) {
        write(path, [])?;
    }
    set_modified_ms(path, now_ms())
}

/// One entry of [`list_entries`]: its path relative to the listed directory
/// (with `/` separators) and its [`Stat`].
#[derive(Debug, Clone, PartialEq)]
pub struct StatEntry {
    /// The entry path relative to the listed directory, with `/` separators.
    pub path: String,
    /// The entry's file name.
    pub name: String,
    /// The entry's type, size and timestamps.
    pub stat: Stat,
}

/// The entries of a directory with their stats, sorted by path. With
/// `recursive`, every file and directory below it, depth first.
pub fn list_entries(path: impl AsRef<Path>, recursive: bool) -> Result<Vec<StatEntry>> {
    let root = path.as_ref();
    if !is_dir(root) {
        return Err(not_found(root));
    }
    let mut entries = Vec::new();
    collect_entries(root, "", recursive, &mut entries)?;
    entries.sort_by(|a, b| a.path.cmp(&b.path));
    Ok(entries)
}

fn collect_entries(
    dir: &Path,
    prefix: &str,
    recursive: bool,
    entries: &mut Vec<StatEntry>,
) -> Result<()> {
    for entry in read_dir(dir)? {
        let relative = if prefix.is_empty() {
            entry.name.clone()
        } else {
            format!("{prefix}/{}", entry.name)
        };
        let stat = stat(&entry.path)?;
        let descend = recursive && stat.is_dir && !stat.is_symlink;
        entries.push(StatEntry {
            path: relative.clone(),
            name: entry.name,
            stat,
        });
        if descend {
            collect_entries(&entry.path, &relative, recursive, entries)?;
        }
    }
    Ok(())
}

/// An absolute, normalized form of a path. On the native file system the path
/// must exist and symbolic links are resolved; in a memory file system or an
/// installed host it is only normalized.
pub fn absolute(path: impl AsRef<Path>) -> Result<String> {
    let path = path.as_ref();
    if host().is_some() || use_memory() {
        return Ok(memory_normalize(&display(path)));
    }
    #[cfg(not(target_arch = "wasm32"))]
    {
        let resolved = canonicalize(path)?;
        let text = display(&resolved);
        // Windows `canonicalize` returns a verbatim `\\?\` path; drop the prefix
        // when the rest is an ordinary drive path.
        Ok(match text.strip_prefix(r"\\?\") {
            Some(rest) if !rest.starts_with("UNC\\") => rest.to_string(),
            _ => text,
        })
    }
    #[cfg(target_arch = "wasm32")]
    {
        unsupported(path)
    }
}
