#[allow(unused_imports)]
use super::*;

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
    if host().is_some() || use_memory() {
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
