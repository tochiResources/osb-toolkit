//! Chunked stream sessions over the shared filesystem host.
//!
//! These back the JSON-bridge `IO.openReadStream` / `IO.readStreamChunk` /
//! `IO.closeReadStream` and `IO.openWriteStream` / `IO.writeStreamChunk` /
//! `IO.closeWriteStream` operations. Each session is a stateless-bridge handle
//! identified by an opaque id, so clients can move bytes in events/chunks over
//! any request/response transport (including HTTP-like JSON transports) instead
//! of awaiting a streaming body inside one call.

#[allow(unused_imports)]
use super::*;

/// The default chunk size for [`read_stream_chunk`] when no maximum is given.
pub const DEFAULT_CHUNK_SIZE: usize = 64 * 1024;

/// The id of an open stream session.
#[derive(Debug, Clone, PartialEq, Eq)]
pub struct StreamHandle {
    /// The opaque stream id passed back to read/write/close operations.
    pub id: String,
}

/// One chunk read from a stream session.
#[derive(Debug, Clone, PartialEq, Eq)]
pub struct StreamChunk {
    /// The bytes in this chunk.
    pub content: Vec<u8>,
    /// Whether the end of the stream was reached.
    pub done: bool,
}

enum SessionKind {
    Read { content: Vec<u8>, offset: usize },
    Write { path: PathBuf, content: Vec<u8> },
}

struct Session {
    kind: SessionKind,
}

static STREAMS: LazyLock<Mutex<HashMap<String, Session>>> =
    LazyLock::new(|| Mutex::new(HashMap::new()));

fn stream_lock() -> std::sync::MutexGuard<'static, HashMap<String, Session>> {
    STREAMS.lock().unwrap_or_else(|error| error.into_inner())
}

/// The number of open read/write stream sessions.
pub fn open_stream_count() -> usize {
    stream_lock().len()
}

fn stream_error(id: &str, message: &str) -> Error {
    Error::new(
        PathBuf::from(id),
        std::io::Error::new(std::io::ErrorKind::NotFound, message),
    )
}

fn next_stream_id(kind: &str) -> String {
    use std::sync::atomic::{AtomicU64, Ordering};
    static COUNTER: AtomicU64 = AtomicU64::new(0);
    let seq = COUNTER.fetch_add(1, Ordering::Relaxed);
    format!("{kind}-{seq}")
}

/// Open a read stream over a file's bytes and return its session id.
pub fn open_read_stream(path: impl AsRef<Path>) -> Result<StreamHandle> {
    let content = read(path)?;
    let id = next_stream_id("read");
    stream_lock().insert(
        id.clone(),
        Session {
            kind: SessionKind::Read { content, offset: 0 },
        },
    );
    Ok(StreamHandle { id })
}

/// Read the next chunk of an open read stream. `max_bytes` defaults to
/// [`DEFAULT_CHUNK_SIZE`]; `done` is true once the stream reaches its end.
pub fn read_stream_chunk(id: &str, max_bytes: Option<usize>) -> Result<StreamChunk> {
    let mut sessions = stream_lock();
    let session = sessions
        .get_mut(id)
        .ok_or_else(|| stream_error(id, "stream session not found"))?;
    match &mut session.kind {
        SessionKind::Read { content, offset } => {
            let limit = max_bytes
                .filter(|value| *value > 0)
                .unwrap_or(DEFAULT_CHUNK_SIZE);
            let start = (*offset).min(content.len());
            let end = start.saturating_add(limit).min(content.len());
            let chunk = content[start..end].to_vec();
            *offset = end;
            Ok(StreamChunk {
                content: chunk,
                done: end >= content.len(),
            })
        }
        SessionKind::Write { .. } => Err(stream_error(id, "stream session is not a read stream")),
    }
}

/// Close and forget an open read stream.
pub fn close_read_stream(id: &str) -> Result<()> {
    let mut sessions = stream_lock();
    match sessions.get(id) {
        Some(Session {
            kind: SessionKind::Read { .. },
        }) => {
            sessions.remove(id);
            Ok(())
        }
        Some(_) => Err(stream_error(id, "stream session is not a read stream")),
        None => Err(stream_error(id, "stream session not found")),
    }
}

/// Open a write stream targeting a file and return its session id.
pub fn open_write_stream(path: impl AsRef<Path>) -> Result<StreamHandle> {
    let path = path.as_ref().to_path_buf();
    let id = next_stream_id("write");
    stream_lock().insert(
        id.clone(),
        Session {
            kind: SessionKind::Write {
                path,
                content: Vec::new(),
            },
        },
    );
    Ok(StreamHandle { id })
}

/// Append a chunk to an open write stream.
pub fn write_stream_chunk(id: &str, bytes: impl AsRef<[u8]>) -> Result<()> {
    let mut sessions = stream_lock();
    let session = sessions
        .get_mut(id)
        .ok_or_else(|| stream_error(id, "stream session not found"))?;
    match &mut session.kind {
        SessionKind::Write { content, .. } => {
            content.extend_from_slice(bytes.as_ref());
            Ok(())
        }
        SessionKind::Read { .. } => Err(stream_error(id, "stream session is not a write stream")),
    }
}

/// Close an open write stream, persisting its buffered bytes and returning the
/// write result.
pub fn close_write_stream(id: &str) -> Result<WriteResult> {
    let session = stream_lock()
        .remove(id)
        .ok_or_else(|| stream_error(id, "stream session not found"))?;
    match session.kind {
        SessionKind::Write { path, content } => write(path, content),
        SessionKind::Read { .. } => Err(stream_error(id, "stream session is not a write stream")),
    }
}

/// Forget any open stream session without persisting a write stream's bytes.
pub fn cancel_stream(id: &str) -> Result<()> {
    stream_lock()
        .remove(id)
        .map(|_| ())
        .ok_or_else(|| stream_error(id, "stream session not found"))
}
