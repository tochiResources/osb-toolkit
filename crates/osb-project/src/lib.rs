//! Storyboard project packages.
//!
//! A project is a portable folder: a YAML manifest, a SQLite project database
//! and an asset folder, all with relative paths. It packs into one gzipped
//! archive:
//!
//! - [`container`] owns the archive byte format (`MAGIC | u32 index length |
//!   index JSON | payload`, gzipped);
//! - [`manifest`] is the manifest model, including the `extensions` area where
//!   each adapter keeps its own data, and keeps unknown fields verbatim;
//! - [`package`] packs and unpacks project folders;
//! - [`database`] reads the project database's extraction rows (native only);
//! - [`adapter`] is the registry of the adapters that connect projects to tools
//!   and formats.

pub mod adapter;
pub mod container;
pub mod database;
pub mod manifest;
pub mod package;

/// A project package error.
#[derive(Debug, thiserror::Error)]
pub enum ProjectError {
    /// The bytes are not a project archive.
    #[error("not a valid project archive: {0}")]
    InvalidArchive(String),
    /// The manifest could not be read or written.
    #[error("invalid project manifest: {0}")]
    Manifest(String),
    /// The project database could not be read.
    #[error("project database: {0}")]
    Database(String),
    /// A file could not be read or written.
    #[error("{0}")]
    Io(String),
    /// An adapter could not be registered or removed.
    #[error("adapter: {0}")]
    Adapter(String),
}

impl From<osb_core::io::Error> for ProjectError {
    fn from(error: osb_core::io::Error) -> Self {
        ProjectError::Io(error.to_string())
    }
}

impl From<std::io::Error> for ProjectError {
    fn from(error: std::io::Error) -> Self {
        ProjectError::Io(error.to_string())
    }
}

/// A project result.
pub type ProjectResult<T> = Result<T, ProjectError>;
