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

/// A growable, owned byte buffer. Looking a file up as a buffer gives callers
/// an owned, resizable value (as opposed to a borrowed byte view).
#[derive(Debug, Clone, PartialEq, Eq, Default)]
pub struct Buffer(Vec<u8>);

impl Buffer {
    /// An empty buffer.
    pub fn new() -> Self {
        Self(Vec::new())
    }

    /// A buffer initialized with `bytes`.
    pub fn from_bytes(bytes: impl AsRef<[u8]>) -> Self {
        Self(bytes.as_ref().to_vec())
    }

    /// The buffer's bytes.
    pub fn as_slice(&self) -> &[u8] {
        &self.0
    }

    /// A mutable view of the buffer's bytes.
    pub fn as_mut_slice(&mut self) -> &mut [u8] {
        &mut self.0
    }

    /// The number of bytes in the buffer.
    pub fn len(&self) -> usize {
        self.0.len()
    }

    /// Whether the buffer has no bytes.
    pub fn is_empty(&self) -> bool {
        self.0.is_empty()
    }

    /// Consume the buffer into a byte vector.
    pub fn into_vec(self) -> Vec<u8> {
        self.0
    }

    /// Borrow the underlying byte vector.
    pub fn as_vec(&self) -> &Vec<u8> {
        &self.0
    }
}

impl std::ops::Deref for Buffer {
    type Target = [u8];

    fn deref(&self) -> &Self::Target {
        &self.0
    }
}

impl AsRef<[u8]> for Buffer {
    fn as_ref(&self) -> &[u8] {
        &self.0
    }
}

impl From<Vec<u8>> for Buffer {
    fn from(bytes: Vec<u8>) -> Self {
        Self(bytes)
    }
}

impl From<&[u8]> for Buffer {
    fn from(bytes: &[u8]) -> Self {
        Self(bytes.to_vec())
    }
}

/// Read a file into an owned byte buffer.
pub fn read_buffer(path: impl AsRef<Path>) -> Result<Buffer> {
    Ok(Buffer::from(read(path)?))
}

/// Write a byte buffer to a file, creating or truncating it.
pub fn write_buffer(path: impl AsRef<Path>, buffer: impl Into<Buffer>) -> Result<WriteResult> {
    write(path, buffer.into().into_vec())
}

/// Append a byte buffer to a file, creating it when missing.
pub fn append_buffer(path: impl AsRef<Path>, buffer: impl Into<Buffer>) -> Result<()> {
    append(path, buffer.into().into_vec())
}

/// A binary payload with its media type. This is the toolkit's blob: a file's
/// bytes paired with the MIME type it should be associated with (inferred from
/// the extension on read when the caller did not provide one).
#[derive(Debug, Clone, PartialEq, Eq, Default)]
pub struct Blob {
    /// The blob's bytes.
    pub content: Vec<u8>,
    /// The blob's media type, when known (`application/octet-stream` otherwise).
    pub mime_type: Option<String>,
}

impl Blob {
    /// A blob containing `content` with no media type.
    pub fn new(content: impl Into<Vec<u8>>) -> Self {
        Self {
            content: content.into(),
            mime_type: None,
        }
    }

    /// A blob containing `content` with the given media type.
    pub fn with_mime_type(content: impl Into<Vec<u8>>, mime_type: impl Into<String>) -> Self {
        Self {
            content: content.into(),
            mime_type: Some(mime_type.into()),
        }
    }

    /// The blob's media type, defaulting to `application/octet-stream`.
    pub fn media_type(&self) -> &str {
        self.mime_type
            .as_deref()
            .filter(|value| !value.is_empty())
            .unwrap_or("application/octet-stream")
    }

    /// Consume the blob into its bytes.
    pub fn into_bytes(self) -> Vec<u8> {
        self.content
    }

    /// The number of bytes in the blob.
    pub fn len(&self) -> usize {
        self.content.len()
    }

    /// Whether the blob has no bytes.
    pub fn is_empty(&self) -> bool {
        self.content.is_empty()
    }
}

impl From<Vec<u8>> for Blob {
    fn from(content: Vec<u8>) -> Self {
        Self::new(content)
    }
}

impl From<&[u8]> for Blob {
    fn from(content: &[u8]) -> Self {
        Self::new(content.to_vec())
    }
}

/// The audio file extensions the toolkit decodes (lower case, no dot): WAV,
/// AIFF, FLAC, MPEG audio, Ogg (Vorbis/Opus), AAC/ALAC in MP4, raw AAC,
/// AC-3/E-AC-3, CAF and Matroska/WebM audio.
pub const AUDIO_EXTENSIONS: &[&str] = &[
    "wav", "wave", "bwf", "rf64", "aif", "aiff", "aifc", "flac", "mp3", "mp2", "mp1", "mpa", "ogg",
    "oga", "opus", "m4a", "m4b", "aac", "adts", "ac3", "eac3", "ec3", "caf", "mka", "weba",
];

/// The extensions osu! tries, in order, for a sample named without one
/// (`Skin` adds `ogg` after the sample store's `wav` and `mp3`).
pub const SAMPLE_LOOKUP_EXTENSIONS: [&str; 3] = ["wav", "mp3", "ogg"];

/// Whether `path` has an audio file extension the toolkit decodes.
pub fn is_audio_path(path: impl AsRef<Path>) -> bool {
    extension(path.as_ref()).is_some_and(|extension| AUDIO_EXTENSIONS.contains(&extension.as_str()))
}

/// The MIME type inferred from a path's extension.
pub fn mime_type_for(path: impl AsRef<Path>) -> &'static str {
    match extension(path.as_ref()).as_deref() {
        Some("png") => "image/png",
        Some("jpg" | "jpeg") => "image/jpeg",
        Some("gif") => "image/gif",
        Some("webp") => "image/webp",
        Some("bmp") => "image/bmp",
        Some("svg") => "image/svg+xml",
        Some("ico") => "image/x-icon",
        Some("tif" | "tiff") => "image/tiff",
        Some("mp3" | "mp2" | "mp1" | "mpa") => "audio/mpeg",
        Some("wav" | "wave" | "bwf" | "rf64") => "audio/wav",
        Some("ogg" | "oga") => "audio/ogg",
        Some("opus") => "audio/opus",
        Some("flac") => "audio/flac",
        Some("m4a" | "m4b") => "audio/mp4",
        Some("aac" | "adts") => "audio/aac",
        Some("aif" | "aiff" | "aifc") => "audio/aiff",
        Some("ac3") => "audio/ac3",
        Some("eac3" | "ec3") => "audio/eac3",
        Some("caf") => "audio/x-caf",
        Some("mka") => "audio/x-matroska",
        Some("weba") => "audio/webm",
        Some("mp4") => "video/mp4",
        Some("webm") => "video/webm",
        Some("mov") => "video/quicktime",
        Some("mkv") => "video/x-matroska",
        Some("avi") => "video/x-msvideo",
        Some("osu" | "osb" | "txt" | "md" | "json" | "csv") => "text/plain",
        Some("html" | "htm") => "text/html",
        Some("css") => "text/css",
        Some("js" | "mjs") => "text/javascript",
        Some("xml") => "application/xml",
        Some("zip" | "osz" | "osbtk") => "application/zip",
        Some("pdf") => "application/pdf",
        _ => "application/octet-stream",
    }
}

/// Read a file as a blob, inferring its media type from the file extension.
pub fn read_blob(path: impl AsRef<Path>) -> Result<Blob> {
    let path = path.as_ref();
    let content = read(path)?;
    Ok(Blob::with_mime_type(content, mime_type_for(path)))
}

/// Write a blob's bytes to a file, creating or truncating it.
pub fn write_blob(path: impl AsRef<Path>, blob: impl Into<Blob>) -> Result<WriteResult> {
    write(path, blob.into().into_bytes())
}

/// Append a blob's bytes to a file, creating it when missing.
pub fn append_blob(path: impl AsRef<Path>, blob: impl Into<Blob>) -> Result<()> {
    append(path, blob.into().into_bytes())
}

/// A readable stream over a file (or, when a host or the memory filesystem is
/// active, over the file's buffered bytes).
pub struct ReadStream {
    inner: Box<dyn Read>,
}

impl Read for ReadStream {
    fn read(&mut self, buffer: &mut [u8]) -> std::io::Result<usize> {
        self.inner.read(buffer)
    }
}

/// Open a file as a readable stream. Native files stay on disk; host and
/// memory files are buffered through their filesystem host.
pub fn read_stream(path: impl AsRef<Path>) -> Result<ReadStream> {
    let path = path.as_ref();
    if host().is_some() || use_memory() {
        let bytes = read(path)?;
        return Ok(ReadStream {
            inner: Box::new(std::io::Cursor::new(bytes)),
        });
    }
    #[cfg(not(target_arch = "wasm32"))]
    {
        let file = File::open(path).map_err(|source| Error::new(path, source))?;
        Ok(ReadStream {
            inner: Box::new(file),
        })
    }
    #[cfg(target_arch = "wasm32")]
    {
        unsupported(path)
    }
}

/// Read a stream to EOF and write its bytes to a file.
pub fn write_stream(path: impl AsRef<Path>, reader: impl Read) -> Result<WriteResult> {
    let bytes = read_all(reader)?;
    write(path, bytes)
}

/// Read a stream to EOF and append its bytes to a file.
pub fn append_stream(path: impl AsRef<Path>, reader: impl Read) -> Result<()> {
    let bytes = read_all(reader)?;
    append(path, bytes)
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
