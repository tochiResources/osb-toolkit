use thiserror::Error;

use crate::report::AeReport;

/// Errors produced while parsing or writing After Effects projects.
#[derive(Debug, Error)]
pub enum AeError {
    /// The file does not start with the `RIFX` magic.
    #[error("not an After Effects project file")]
    NotRifx,

    /// The RIFX form type is not `Egg!`.
    #[error("not an After Effects project: bad RIFX form type {0:?}")]
    BadFormType([u8; 4]),

    /// The declared container size is longer than the input or smaller than its header.
    #[error("truncated RIFX container: declared {declared} bytes, {available} available")]
    Truncated { declared: u64, available: u64 },

    /// The RIFX structure was present but the project tree was not.
    #[error("malformed After Effects project: {0}")]
    Malformed(String),

    /// A nested list or XML document exceeded the nesting limit.
    #[error("After Effects project is nested too deeply")]
    TooDeep,

    /// The file contains more chunks than the configured limit.
    #[error("After Effects project has too many chunks")]
    TooManyChunks,

    /// A size or allocation is too large to represent or reserve.
    #[error("After Effects project is too large")]
    TooLarge,

    /// The `.aepx` XML is not in the supported, well-formed subset.
    #[error("malformed .aepx XML at byte {offset}: {what}")]
    Xml { offset: usize, what: String },

    /// The write would lose data and `allowLosses` was not enabled.
    #[error("{0}")]
    Lossy(AeReport),

    /// Reading or writing the file failed.
    #[error("i/o error: {0}")]
    IO(#[from] std::io::Error),
}

impl AeError {
    /// Whether this is a structural damage error that nested-list recovery
    /// may keep as opaque bytes.
    pub(crate) fn is_structural(&self) -> bool {
        matches!(self, AeError::Malformed(_))
    }
}

/// Convenience alias for parser results.
pub type AeResult<T> = Result<T, AeError>;
