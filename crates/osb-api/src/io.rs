//! File-operations wire types for the `IO` class.

use serde::{Deserialize, Serialize};
use utoipa::ToSchema;

/// A request to write raw bytes to a file.
#[derive(Debug, Clone, PartialEq, Eq, Serialize, Deserialize, ToSchema)]
pub struct IoWriteRequest {
    /// The destination file path.
    pub path: String,
    /// The bytes to write.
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
    pub content: Vec<u8>,
}

/// The result of writing raw bytes: the written content and resolved path.
#[derive(Debug, Clone, PartialEq, Eq, Serialize, Deserialize, ToSchema)]
pub struct IoWriteResult {
    /// The bytes that were written.
    pub content: Vec<u8>,
    /// The resolved file path; in a browser this is reduced to its base name.
    pub filepath: String,
}

/// The result of writing text: the written content and resolved path.
#[derive(Debug, Clone, PartialEq, Eq, Serialize, Deserialize, ToSchema)]
pub struct IoWriteTextResult {
    /// The text that was written.
    pub content: String,
    /// The resolved file path; in a browser this is reduced to its base name.
    pub filepath: String,
}

/// The sorted entry names of a directory.
#[derive(Debug, Clone, PartialEq, Eq, Serialize, Deserialize, ToSchema)]
pub struct IoListResult {
    /// The sorted directory entry names.
    pub entries: Vec<String>,
}
