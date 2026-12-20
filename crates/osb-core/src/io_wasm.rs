//! WASM-aware view of the shared filesystem operations.
//!
//! All file operations in the toolkit route through [`crate::io`], whose global
//! [`Host`] can be installed from JavaScript (`globalThis.__osbtk_io`) on WASM.
//! This module keeps the environment probe and the JS host installer; the
//! operations themselves delegate to `osb_core::io` so every class in the SDK
//! shares the same host.

use std::io::Read;
use std::path::{Path, PathBuf};
use std::rc::Rc;

pub use crate::io::Host;
use thiserror::Error;

/// The environment a build is executing in.
#[derive(Debug, Clone, Copy, PartialEq, Eq)]
pub enum Environment {
    /// A native OS process (not WASM).
    Native,
    /// Node.js.
    Node,
    /// Bun.
    Bun,
    /// Deno.
    Deno,
    /// A browser (or web worker) with no filesystem.
    Browser,
    /// The selected in-memory filesystem context.
    Memory,
    /// A WASM host that could not be identified.
    Unknown,
}

impl Environment {
    /// The lowercase name of the environment (for the SDK).
    pub fn as_str(self) -> &'static str {
        match self {
            Environment::Native => "native",
            Environment::Node => "node",
            Environment::Bun => "bun",
            Environment::Deno => "deno",
            Environment::Browser => "browser",
            Environment::Memory => "memory",
            Environment::Unknown => "unknown",
        }
    }

    /// Whether real filesystem access is available here.
    pub fn has_filesystem(self) -> bool {
        matches!(
            self,
            Environment::Native | Environment::Node | Environment::Bun | Environment::Deno
        )
    }
}

/// Detects the environment the current build is running in (the OS).
#[cfg(not(target_arch = "wasm32"))]
pub fn environment() -> Environment {
    if crate::io::filesystem() == crate::io::FilesystemContext::Memory && !crate::io::has_host() {
        return Environment::Memory;
    }
    Environment::Native
}

/// Detects the environment the WASM module is running in by probing
/// `globalThis` for the host's globals.
#[cfg(target_arch = "wasm32")]
pub fn environment() -> Environment {
    use js_sys::{global, Reflect};
    use wasm_bindgen::JsValue;
    if crate::io::filesystem() == crate::io::FilesystemContext::Memory && !crate::io::has_host() {
        return Environment::Memory;
    }
    let global = global();
    let has = |name: &str| {
        Reflect::get(&global, &JsValue::from_str(name))
            .map(|value| !value.is_undefined() && !value.is_null())
            .unwrap_or(false)
    };
    if let Ok(installed) = Reflect::get(&global, &JsValue::from_str("__osbtk_io_environment")) {
        match installed.as_string().as_deref() {
            Some("node") => return Environment::Node,
            Some("bun") => return Environment::Bun,
            Some("deno") => return Environment::Deno,
            Some("browser") => return Environment::Browser,
            _ => {}
        }
    }
    if has("Deno") {
        return Environment::Deno;
    }
    if has("Bun") {
        return Environment::Bun;
    }
    if has("process") {
        return Environment::Node;
    }
    if has("window") || has("document") {
        return Environment::Browser;
    }
    Environment::Unknown
}

/// A file-operation error.
#[derive(Debug, Error)]
pub enum Error {
    /// File operations are unavailable (a browser, or no host bridge installed).
    #[error("file operations are not available in this environment")]
    Unsupported,
    /// The host bridge reported an error.
    #[error("host I/O error: {0}")]
    Host(String),
    /// A filesystem error (`osb-core::io`).
    #[error(transparent)]
    IO(#[from] crate::io::Error),
}

/// The result of a file operation.
pub type Result<T> = std::result::Result<T, Error>;

/// Installs the global host used by every `osb_core::io` operation.
pub fn install(host: Rc<dyn Host>) {
    crate::io::install_host(host);
}

/// Read a file into a byte vector.
pub fn read(path: impl AsRef<Path>) -> Result<Vec<u8>> {
    crate::io::read(path).map_err(Error::IO)
}

/// Read a file into an owned byte buffer.
pub fn read_buffer(path: impl AsRef<Path>) -> Result<crate::io::Buffer> {
    crate::io::read_buffer(path).map_err(Error::IO)
}

/// Write a byte buffer to a file, creating or truncating it.
pub fn write_buffer(
    path: impl AsRef<Path>,
    buffer: impl Into<crate::io::Buffer>,
) -> Result<crate::io::WriteResult> {
    crate::io::write_buffer(path, buffer).map_err(Error::IO)
}

/// Append a byte buffer to a file, creating it when missing.
pub fn append_buffer(path: impl AsRef<Path>, buffer: impl Into<crate::io::Buffer>) -> Result<()> {
    crate::io::append_buffer(path, buffer).map_err(Error::IO)
}

/// Read a file into a UTF-8 string.
pub fn read_string(path: impl AsRef<Path>) -> Result<String> {
    crate::io::read_string(path).map_err(Error::IO)
}

/// Read a file as a blob, inferring its media type from the file extension.
pub fn read_blob(path: impl AsRef<Path>) -> Result<crate::io::Blob> {
    crate::io::read_blob(path).map_err(Error::IO)
}

/// Write a blob's bytes to a file, creating or truncating it.
pub fn write_blob(
    path: impl AsRef<Path>,
    blob: impl Into<crate::io::Blob>,
) -> Result<crate::io::WriteResult> {
    crate::io::write_blob(path, blob).map_err(Error::IO)
}

/// Append a blob's bytes to a file, creating it when missing.
pub fn append_blob(path: impl AsRef<Path>, blob: impl Into<crate::io::Blob>) -> Result<()> {
    crate::io::append_blob(path, blob).map_err(Error::IO)
}

/// Write bytes to a file, creating or truncating it.
pub fn write(path: impl AsRef<Path>, bytes: impl AsRef<[u8]>) -> Result<crate::io::WriteResult> {
    crate::io::write(path, bytes).map_err(Error::IO)
}

/// Write a string to a file, creating or truncating it.
pub fn write_string(
    path: impl AsRef<Path>,
    contents: impl AsRef<str>,
) -> Result<crate::io::WriteTextResult> {
    crate::io::write_string(path, contents).map_err(Error::IO)
}

/// Whether a path exists (file or directory).
pub fn exists(path: impl AsRef<Path>) -> bool {
    crate::io::exists(path)
}

/// Whether a path is an existing regular file.
pub fn is_file(path: impl AsRef<Path>) -> bool {
    crate::io::is_file(path)
}

/// Whether a path is an existing directory.
pub fn is_dir(path: impl AsRef<Path>) -> bool {
    crate::io::is_dir(path)
}

/// The size of a file in bytes.
pub fn file_size(path: impl AsRef<Path>) -> Result<u64> {
    crate::io::file_size(path).map_err(Error::IO)
}

/// List a directory's entry names, sorted.
pub fn list(path: impl AsRef<Path>) -> Result<Vec<String>> {
    Ok(crate::io::read_dir(path)
        .map_err(Error::IO)?
        .into_iter()
        .map(|entry| entry.name)
        .collect())
}

/// The type, size and timestamps of a path.
pub fn stat(path: impl AsRef<Path>) -> Result<crate::io::Stat> {
    crate::io::stat(path).map_err(Error::IO)
}

/// When a path was last modified, in milliseconds since the Unix epoch.
pub fn modified_ms(path: impl AsRef<Path>) -> Result<f64> {
    crate::io::modified_ms(path).map_err(Error::IO)
}

/// Set when a file was last modified, in milliseconds since the Unix epoch.
pub fn set_modified_ms(path: impl AsRef<Path>, ms: f64) -> Result<()> {
    crate::io::set_modified_ms(path, ms).map_err(Error::IO)
}

/// Create a file when it is missing and set its modification time to now.
pub fn touch(path: impl AsRef<Path>) -> Result<()> {
    crate::io::touch(path).map_err(Error::IO)
}

/// A directory's entries with their stats, sorted by path; optionally recursive.
pub fn list_entries(path: impl AsRef<Path>, recursive: bool) -> Result<Vec<crate::io::StatEntry>> {
    crate::io::list_entries(path, recursive).map_err(Error::IO)
}

/// Append bytes to a file, creating it when missing.
pub fn append(path: impl AsRef<Path>, bytes: impl AsRef<[u8]>) -> Result<()> {
    crate::io::append(path, bytes).map_err(Error::IO)
}

/// Remove an empty directory.
pub fn remove_dir(path: impl AsRef<Path>) -> Result<()> {
    crate::io::remove_dir(path).map_err(Error::IO)
}

/// An absolute, normalized form of a path.
pub fn absolute(path: impl AsRef<Path>) -> Result<String> {
    crate::io::absolute(path).map_err(Error::IO)
}

/// Create a directory and any missing parents.
pub fn create_dir_all(path: impl AsRef<Path>) -> Result<()> {
    crate::io::create_dir_all(path).map_err(Error::IO)
}

/// Copy a file.
pub fn copy(from: impl AsRef<Path>, to: impl AsRef<Path>) -> Result<()> {
    crate::io::copy(from, to).map_err(Error::IO)?;
    Ok(())
}

/// Rename (or move) a file.
pub fn rename(from: impl AsRef<Path>, to: impl AsRef<Path>) -> Result<()> {
    crate::io::rename(from, to).map_err(Error::IO)
}

/// Remove a file.
pub fn remove_file(path: impl AsRef<Path>) -> Result<()> {
    crate::io::remove_file(path).map_err(Error::IO)
}

/// Remove a directory and everything inside it.
pub fn remove_dir_all(path: impl AsRef<Path>) -> Result<()> {
    crate::io::remove_dir_all(path).map_err(Error::IO)
}

/// The system temporary directory.
pub fn temp_dir() -> Result<PathBuf> {
    Ok(crate::io::temp_dir())
}

/// A unique path inside the temporary directory (not created).
pub fn temp_path(prefix: &str) -> Result<PathBuf> {
    Ok(crate::io::temp_path(prefix))
}

/// Create and return a unique temporary directory.
pub fn temp_dir_create(prefix: &str) -> Result<PathBuf> {
    crate::io::temp_dir_create(prefix).map_err(Error::IO)
}

/// Open a chunked read stream over a file.
pub fn open_read_stream(path: impl AsRef<Path>) -> Result<crate::io::StreamHandle> {
    crate::io::open_read_stream(path).map_err(Error::IO)
}

/// Read the next chunk from an open read stream.
pub fn read_stream_chunk(id: &str, max_bytes: Option<usize>) -> Result<crate::io::StreamChunk> {
    crate::io::read_stream_chunk(id, max_bytes).map_err(Error::IO)
}

/// Close an open read stream.
pub fn close_read_stream(id: &str) -> Result<()> {
    crate::io::close_read_stream(id).map_err(Error::IO)
}

/// Open a chunked write stream targeting a file.
pub fn open_write_stream(path: impl AsRef<Path>) -> Result<crate::io::StreamHandle> {
    crate::io::open_write_stream(path).map_err(Error::IO)
}

/// Append a chunk to an open write stream.
pub fn write_stream_chunk(id: &str, bytes: impl AsRef<[u8]>) -> Result<()> {
    crate::io::write_stream_chunk(id, bytes).map_err(Error::IO)
}

/// Close an open write stream, persisting its bytes.
pub fn close_write_stream(id: &str) -> Result<crate::io::WriteResult> {
    crate::io::close_write_stream(id).map_err(Error::IO)
}

/// Discard any open stream session without persisting a write stream's bytes.
pub fn cancel_stream(id: &str) -> Result<()> {
    crate::io::cancel_stream(id).map_err(Error::IO)
}

/// Open a file as a readable stream.
pub fn read_stream(path: impl AsRef<Path>) -> Result<crate::io::ReadStream> {
    crate::io::read_stream(path).map_err(Error::IO)
}

/// Write a readable stream's bytes to a file.
pub fn write_stream(path: impl AsRef<Path>, reader: impl Read) -> Result<crate::io::WriteResult> {
    crate::io::write_stream(path, reader).map_err(Error::IO)
}

/// Resolves the path returned for a written/exported file. In a browser the
/// virtual filesystem has no meaningful directory prefix for consumers, so only
/// the file's base name is returned; other environments return the path as-is.
pub fn output_path(path: impl AsRef<Path>) -> String {
    let path = path.as_ref();
    let display = path.to_string_lossy().into_owned();
    #[cfg(target_arch = "wasm32")]
    {
        if environment() == Environment::Browser {
            return crate::io::file_name(path).unwrap_or(display);
        }
    }
    display
}

/// Installs the host bridge from `globalThis.__osbtk_io` when the embedder
/// provides one, returning the detected environment.
#[cfg(not(target_arch = "wasm32"))]
pub fn install_from_global() -> Environment {
    Environment::Native
}

/// Installs the host bridge from `globalThis.__osbtk_io`, if present.
#[cfg(target_arch = "wasm32")]
pub use js_host::install_from_global;

#[cfg(target_arch = "wasm32")]
mod js_host {
    use super::{environment, install, Environment, Host};
    use crate::io::{basic_stat, Stat};
    use js_sys::{Array, Function, Reflect, Uint8Array};
    use std::rc::Rc;
    use wasm_bindgen::{JsCast, JsValue};

    /// A [`Host`] backed by `globalThis.__osbtk_io`, an object of JS functions.
    struct JsHost {
        object: JsValue,
    }

    impl JsHost {
        fn has(&self, name: &str) -> bool {
            Reflect::get(&self.object, &JsValue::from_str(name))
                .map(|value| value.is_function())
                .unwrap_or(false)
        }

        fn invoke(&self, name: &str, args: &[JsValue]) -> std::result::Result<JsValue, String> {
            let function = Reflect::get(&self.object, &JsValue::from_str(name))
                .ok()
                .and_then(|value| value.dyn_into::<Function>().ok())
                .ok_or_else(|| format!("`{name}` is not a function on __osbtk_io"))?;
            let array = Array::new();
            for arg in args {
                array.push(arg);
            }
            function
                .apply(&self.object, &array)
                .map_err(|error| js_message(&error))
        }
    }

    fn js_message(value: &JsValue) -> String {
        Reflect::get(value, &JsValue::from_str("message"))
            .ok()
            .and_then(|message| message.as_string())
            .unwrap_or_else(|| format!("{value:?}"))
    }

    impl Host for JsHost {
        fn read(&self, path: &str) -> std::result::Result<Vec<u8>, String> {
            let value = self.invoke("read", &[JsValue::from_str(path)])?;
            let bytes: Uint8Array = value
                .dyn_into()
                .map_err(|_| "read() must return a Uint8Array".to_string())?;
            Ok(bytes.to_vec())
        }

        fn write(&self, path: &str, bytes: &[u8]) -> std::result::Result<(), String> {
            self.invoke(
                "write",
                &[JsValue::from_str(path), Uint8Array::from(bytes).into()],
            )?;
            Ok(())
        }

        fn exists(&self, path: &str) -> bool {
            self.invoke("exists", &[JsValue::from_str(path)])
                .map(|value| value.is_truthy())
                .unwrap_or(false)
        }

        fn is_file(&self, path: &str) -> bool {
            self.invoke("isFile", &[JsValue::from_str(path)])
                .map(|value| value.is_truthy())
                .unwrap_or(false)
        }

        fn is_dir(&self, path: &str) -> bool {
            self.invoke("isDir", &[JsValue::from_str(path)])
                .map(|value| value.is_truthy())
                .unwrap_or(false)
        }

        fn file_size(&self, path: &str) -> std::result::Result<u64, String> {
            let value = self.invoke("fileSize", &[JsValue::from_str(path)])?;
            Ok(value.as_f64().unwrap_or(0.0) as u64)
        }

        fn list(&self, path: &str) -> std::result::Result<Vec<String>, String> {
            let value = self.invoke("list", &[JsValue::from_str(path)])?;
            let array: Array = value
                .dyn_into()
                .map_err(|_| "list() must return an array".to_string())?;
            Ok(array.iter().filter_map(|item| item.as_string()).collect())
        }

        fn create_dir_all(&self, path: &str) -> std::result::Result<(), String> {
            self.invoke("createDirAll", &[JsValue::from_str(path)])?;
            Ok(())
        }

        fn remove_file(&self, path: &str) -> std::result::Result<(), String> {
            self.invoke("removeFile", &[JsValue::from_str(path)])?;
            Ok(())
        }

        fn remove_dir_all(&self, path: &str) -> std::result::Result<(), String> {
            self.invoke("removeDirAll", &[JsValue::from_str(path)])?;
            Ok(())
        }

        fn copy(&self, from: &str, to: &str) -> std::result::Result<(), String> {
            self.invoke("copy", &[JsValue::from_str(from), JsValue::from_str(to)])?;
            Ok(())
        }

        fn rename(&self, from: &str, to: &str) -> std::result::Result<(), String> {
            self.invoke("rename", &[JsValue::from_str(from), JsValue::from_str(to)])?;
            Ok(())
        }

        /// `stat(path)` returns `{ isFile, isDir, isSymlink?, size, mtimeMs?,
        /// birthtimeMs?, atimeMs?, readonly? }`; a host without it reports no times.
        fn stat(&self, path: &str) -> std::result::Result<Stat, String> {
            if !self.has("stat") {
                return basic_stat(self, path);
            }
            let value = self.invoke("stat", &[JsValue::from_str(path)])?;
            let field = |name: &str| Reflect::get(&value, &JsValue::from_str(name)).ok();
            let flag = |name: &str| field(name).map(|v| v.is_truthy()).unwrap_or(false);
            let time = |name: &str| field(name).and_then(|v| v.as_f64());
            Ok(Stat {
                is_file: flag("isFile"),
                is_dir: flag("isDir"),
                is_symlink: flag("isSymlink"),
                size: time("size").unwrap_or(0.0) as u64,
                modified_ms: time("mtimeMs"),
                created_ms: time("birthtimeMs"),
                accessed_ms: time("atimeMs"),
                readonly: flag("readonly"),
            })
        }

        fn set_modified(&self, path: &str, ms: f64) -> std::result::Result<(), String> {
            if !self.has("setModified") {
                return Err(format!(
                    "this filesystem host cannot set modification times: {path}"
                ));
            }
            self.invoke(
                "setModified",
                &[JsValue::from_str(path), JsValue::from_f64(ms)],
            )?;
            Ok(())
        }

        fn temp_dir(&self) -> Option<String> {
            if !self.has("tempDir") {
                return None;
            }
            self.invoke("tempDir", &[])
                .ok()
                .and_then(|value| value.as_string())
        }
    }

    /// Installs the host from `globalThis.__osbtk_io`, if present, and returns
    /// the detected environment.
    pub fn install_from_global() -> Environment {
        let global = js_sys::global();
        let object =
            Reflect::get(&global, &JsValue::from_str("__osbtk_io")).unwrap_or(JsValue::UNDEFINED);
        if !object.is_undefined() && !object.is_null() {
            install(Rc::new(JsHost { object }));
        }
        environment()
    }
}

#[cfg(test)]
mod tests {
    use super::*;

    #[test]
    fn native_environment_has_a_filesystem() {
        assert_eq!(environment(), Environment::Native);
        assert!(environment().has_filesystem());
        assert_eq!(environment().as_str(), "native");
    }

    #[test]
    fn native_output_path_is_unchanged() {
        assert_eq!(output_path("a/b/c.txt"), "a/b/c.txt");
    }

    #[test]
    fn native_io_round_trips() {
        let dir = crate::io::temp_dir_create("osb-io-wasm").unwrap();
        let file = dir.join("a.txt");
        let written = write_string(&file, "hello").unwrap();
        assert!(written.written);
        assert_eq!(written.content, "hello");
        assert!(exists(&file));
        assert!(is_file(&file));
        assert!(!is_dir(&file));
        assert_eq!(read_string(&file).unwrap(), "hello");
        assert_eq!(file_size(&file).unwrap(), 5);

        create_dir_all(dir.join("nested")).unwrap();
        assert_eq!(list(&dir).unwrap(), vec!["a.txt", "nested"]);

        copy(&file, dir.join("b.txt")).unwrap();
        rename(dir.join("b.txt"), dir.join("c.txt")).unwrap();
        assert!(exists(dir.join("c.txt")));

        remove_file(&file).unwrap();
        remove_dir_all(&dir).unwrap();
        assert!(!exists(&dir));
    }
}
