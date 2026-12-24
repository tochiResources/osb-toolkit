//! File-operations wire types for the `IO` class.

use serde::{Deserialize, Serialize};
use utoipa::ToSchema;

/// A request to write raw bytes to a file.
#[derive(Debug, Clone, PartialEq, Eq, Serialize, Deserialize, ToSchema)]
pub struct IoWriteRequest {
    /// The destination file path.
    pub path: String,
    /// The bytes to write.
    #[serde(with = "crate::binary")]
    pub content: Vec<u8>,
}

/// A request to write UTF-8 text to a file.
#[derive(Debug, Clone, PartialEq, Eq, Serialize, Deserialize, ToSchema)]
pub struct IoWriteTextRequest {
    /// The destination file path.
    pub path: String,
    /// The UTF-8 text to write.
    pub content: String,
}

/// A request to copy or rename a path.
#[derive(Debug, Clone, PartialEq, Eq, Serialize, Deserialize, ToSchema)]
pub struct IoTransferRequest {
    /// The source path.
    pub from: String,
    /// The destination path.
    pub to: String,
}

/// The bytes read from a file.
#[derive(Debug, Clone, PartialEq, Eq, Serialize, Deserialize, ToSchema)]
pub struct IoReadResult {
    /// The file's bytes.
    #[serde(with = "crate::binary")]
    pub content: Vec<u8>,
}

/// An owned byte buffer read from or written to a file.
#[derive(Debug, Clone, PartialEq, Eq, Serialize, Deserialize, ToSchema)]
pub struct IoBuffer {
    /// The buffer's bytes.
    #[serde(with = "crate::binary")]
    pub content: Vec<u8>,
}

/// A request to write or append a byte buffer to a file.
#[derive(Debug, Clone, PartialEq, Eq, Serialize, Deserialize, ToSchema)]
pub struct IoWriteBufferRequest {
    /// The destination file path.
    pub path: String,
    /// The buffer to write.
    pub buffer: IoBuffer,
}

/// A binary payload with its media type, as `IO.readBlob` / `IO.writeBlob` use it.
#[derive(Debug, Clone, PartialEq, Eq, Serialize, Deserialize, ToSchema)]
#[serde(rename_all = "camelCase")]
pub struct IoBlob {
    /// The blob's bytes.
    #[serde(with = "crate::binary")]
    pub content: Vec<u8>,
    /// The blob's media type (`application/octet-stream` when omitted).
    #[serde(default, skip_serializing_if = "Option::is_none")]
    pub mime_type: Option<String>,
}

/// A request to write or append a blob to a file.
#[derive(Debug, Clone, PartialEq, Eq, Serialize, Deserialize, ToSchema)]
pub struct IoWriteBlobRequest {
    /// The destination file path.
    pub path: String,
    /// The blob to write.
    pub blob: IoBlob,
}

/// An opaque handle to an open stream session.
#[derive(Debug, Clone, PartialEq, Eq, Serialize, Deserialize, ToSchema)]
pub struct IoStreamHandle {
    /// The stream session id.
    pub id: String,
}

/// A request to read the next chunk of an open read stream.
#[derive(Debug, Clone, PartialEq, Serialize, Deserialize, ToSchema)]
#[serde(rename_all = "camelCase")]
pub struct IoReadStreamChunkRequest {
    /// The stream session id returned by `IO.openReadStream`.
    pub id: String,
    /// The maximum number of bytes to return (default 65536).
    #[serde(default, skip_serializing_if = "Option::is_none")]
    pub max_bytes: Option<f64>,
}

/// A chunk read from a stream session.
#[derive(Debug, Clone, PartialEq, Eq, Serialize, Deserialize, ToSchema)]
pub struct IoStreamChunk {
    /// The bytes in this chunk.
    #[serde(with = "crate::binary")]
    pub content: Vec<u8>,
    /// Whether the end of the stream was reached.
    pub done: bool,
}

/// A request to append a chunk to an open write stream.
#[derive(Debug, Clone, PartialEq, Eq, Serialize, Deserialize, ToSchema)]
pub struct IoWriteStreamChunkRequest {
    /// The stream session id returned by `IO.openWriteStream`.
    pub id: String,
    /// The bytes to append to the stream.
    #[serde(with = "crate::binary")]
    pub content: Vec<u8>,
}

/// A request naming an open stream session.
#[derive(Debug, Clone, PartialEq, Eq, Serialize, Deserialize, ToSchema)]
pub struct IoStreamIdRequest {
    /// The stream session id.
    pub id: String,
}

/// A request for a unique path inside the temporary directory.
#[derive(Debug, Clone, PartialEq, Eq, Serialize, Deserialize, ToSchema)]
pub struct IoTempPathRequest {
    /// The file-name prefix (default `osbtk`).
    #[serde(default, skip_serializing_if = "Option::is_none")]
    pub prefix: Option<String>,
}

/// A request to create a unique temporary directory.
#[derive(Debug, Clone, PartialEq, Eq, Serialize, Deserialize, ToSchema)]
pub struct IoCreateTempDirRequest {
    /// The directory-name prefix (default `osbtk`).
    #[serde(default, skip_serializing_if = "Option::is_none")]
    pub prefix: Option<String>,
}

/// The result of writing raw bytes: whether the content was persisted, the
/// resolved path and the bytes that were written.
#[derive(Debug, Clone, PartialEq, Eq, Serialize, Deserialize, ToSchema)]
pub struct IoWriteResult {
    /// The bytes that were written.
    #[serde(with = "crate::binary")]
    pub content: Vec<u8>,
    /// The resolved file path; in a browser this is reduced to its base name.
    pub filepath: String,
    /// Whether the content was persisted to a native filesystem (`false` in a
    /// memory filesystem context).
    pub written: bool,
}

/// The result of writing text: whether the content was persisted, the resolved
/// path and the text that was written.
#[derive(Debug, Clone, PartialEq, Eq, Serialize, Deserialize, ToSchema)]
pub struct IoWriteTextResult {
    /// The text that was written.
    pub content: String,
    /// The resolved file path; in a browser this is reduced to its base name.
    pub filepath: String,
    /// Whether the content was persisted to a native filesystem (`false` in a
    /// memory filesystem context).
    pub written: bool,
}

/// The sorted entry names of a directory.
#[derive(Debug, Clone, PartialEq, Eq, Serialize, Deserialize, ToSchema)]
pub struct IoListResult {
    /// The sorted directory entry names.
    pub entries: Vec<String>,
}

/// What a path is, its size and its timestamps. Times are milliseconds since
/// the Unix epoch; a time the file system or host does not record is omitted.
#[derive(Debug, Clone, PartialEq, Serialize, Deserialize, ToSchema)]
#[serde(rename_all = "camelCase")]
pub struct IoStat {
    /// Whether the path is a regular file.
    pub is_file: bool,
    /// Whether the path is a directory.
    pub is_dir: bool,
    /// Whether the path itself is a symbolic link (the other fields describe its target).
    pub is_symlink: bool,
    /// The size in bytes (`0` for directories).
    pub size: f64,
    /// When the content was last modified.
    #[serde(default, skip_serializing_if = "Option::is_none")]
    pub modified_ms: Option<f64>,
    /// When the path was created.
    #[serde(default, skip_serializing_if = "Option::is_none")]
    pub created_ms: Option<f64>,
    /// When the content was last read.
    #[serde(default, skip_serializing_if = "Option::is_none")]
    pub accessed_ms: Option<f64>,
    /// Whether the path is read-only.
    pub readonly: bool,
}

/// A request to set when a file was last modified.
#[derive(Debug, Clone, PartialEq, Serialize, Deserialize, ToSchema)]
#[serde(rename_all = "camelCase")]
pub struct IoSetModifiedRequest {
    /// The file path.
    pub path: String,
    /// The modification time in milliseconds since the Unix epoch (default: now).
    #[serde(default, skip_serializing_if = "Option::is_none")]
    pub modified_ms: Option<f64>,
}

/// A request to list a directory's entries with their stats.
#[derive(Debug, Clone, PartialEq, Eq, Serialize, Deserialize, ToSchema)]
#[serde(rename_all = "camelCase")]
pub struct IoListEntriesRequest {
    /// The directory path.
    pub path: String,
    /// Whether to include everything below the directory (default `false`).
    #[serde(default, skip_serializing_if = "Option::is_none")]
    pub recursive: Option<bool>,
}

/// One directory entry with its stat.
#[derive(Debug, Clone, PartialEq, Serialize, Deserialize, ToSchema)]
#[serde(rename_all = "camelCase")]
pub struct IoEntry {
    /// The entry path relative to the listed directory, with `/` separators.
    pub path: String,
    /// The entry's file name.
    pub name: String,
    /// The entry's type, size and timestamps.
    pub stat: IoStat,
}

/// A directory's entries with their stats, sorted by path.
#[derive(Debug, Clone, PartialEq, Serialize, Deserialize, ToSchema)]
pub struct IoListEntriesResult {
    /// The entries, sorted by path.
    pub entries: Vec<IoEntry>,
}

/// A file-type filter offered by a native file picker.
#[derive(Debug, Clone, PartialEq, Eq, Serialize, Deserialize, ToSchema)]
pub struct IoPickerFilter {
    /// The label shown in the picker's file-type menu.
    pub name: String,
    /// Extensions matched by the filter (for example `png`, `.jpg` or `*`);
    /// an empty list matches all files.
    #[serde(default)]
    pub extensions: Vec<String>,
}

/// A request for a native file, folder or save picker dialog.
#[derive(Debug, Clone, Default, PartialEq, Eq, Serialize, Deserialize, ToSchema)]
#[serde(rename_all = "camelCase")]
pub struct IoPickerRequest {
    /// The dialog title (the host default when omitted).
    #[serde(default, skip_serializing_if = "Option::is_none")]
    pub title: Option<String>,
    /// The directory shown initially when it exists.
    #[serde(default, skip_serializing_if = "Option::is_none")]
    pub initial_directory: Option<String>,
    /// File-type filters (ignored by folder pickers); macOS uses its native
    /// panel default and does not apply extension filters.
    #[serde(default)]
    pub filters: Vec<IoPickerFilter>,
    /// Suggested file name shown by save pickers (ignored by open pickers).
    #[serde(default, skip_serializing_if = "Option::is_none")]
    pub suggested_name: Option<String>,
}

/// The paths chosen in a native file or folder picker dialog.
#[derive(Debug, Clone, Default, PartialEq, Eq, Serialize, Deserialize, ToSchema)]
pub struct IoPickResult {
    /// The chosen paths in dialog order. Single pickers contain at most one
    /// path, and cancelling returns an empty list.
    pub paths: Vec<String>,
}
