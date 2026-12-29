//! Storyboard project packages (`Project` tag).

use serde::{Deserialize, Serialize};
use utoipa::ToSchema;

pub use osb_project::container::{ArchiveEntry, ArchiveEntryInfo};
pub use osb_project::manifest::{ProjectComposition, ProjectManifest, ProjectTargets};
pub use osb_project::package::ProjectInfo;

/// `Project.pack`: archive entries.
#[derive(Debug, Clone, Default, Serialize, Deserialize, ToSchema)]
#[serde(rename_all = "camelCase")]
pub struct ProjectPackRequest {
    /// The files to archive.
    pub entries: Vec<ArchiveEntry>,
    /// The gzip level (0-9, default 6).
    #[serde(default, skip_serializing_if = "Option::is_none")]
    pub level: Option<u32>,
}

/// An archive's bytes, or the file it was written to.
#[derive(Debug, Clone, Default, Serialize, Deserialize, ToSchema)]
#[serde(rename_all = "camelCase")]
pub struct ProjectArchive {
    /// The archive bytes (empty when written to `path`).
    #[serde(default)]
    #[serde(with = "crate::binary")]
    pub bytes: Vec<u8>,
    /// The file the archive was written to.
    #[serde(default, skip_serializing_if = "Option::is_none")]
    pub path: Option<String>,
}

/// An archive's bytes.
#[derive(Debug, Clone, Default, Serialize, Deserialize, ToSchema)]
#[serde(rename_all = "camelCase")]
pub struct ProjectBytesRequest {
    /// The archive bytes.
    #[serde(with = "crate::binary")]
    pub bytes: Vec<u8>,
}

/// The files of an archive.
#[derive(Debug, Clone, Default, Serialize, Deserialize, ToSchema)]
#[serde(rename_all = "camelCase")]
pub struct ProjectArchiveEntries {
    /// The files.
    pub entries: Vec<ArchiveEntry>,
}

/// The listing of an archive.
#[derive(Debug, Clone, Default, Serialize, Deserialize, ToSchema)]
#[serde(rename_all = "camelCase")]
pub struct ProjectArchiveListing {
    /// The entries' paths and sizes.
    pub entries: Vec<ArchiveEntryInfo>,
}

/// `Project.packFolder`.
#[derive(Debug, Clone, Default, Serialize, Deserialize, ToSchema)]
#[serde(rename_all = "camelCase")]
pub struct ProjectPackFolderRequest {
    /// The project root.
    pub root: String,
    /// The manifest file name (`osbp.yaml` by default).
    #[serde(default, skip_serializing_if = "Option::is_none")]
    pub manifest_file: Option<String>,
    /// The gzip level (0-9, default 6).
    #[serde(default, skip_serializing_if = "Option::is_none")]
    pub level: Option<u32>,
    /// Extra files (e.g. the After Effects project), replacing collected files
    /// with the same path.
    #[serde(default)]
    pub extra_entries: Vec<ArchiveEntry>,
    /// Extra files read from disk (e.g. a large After Effects project), so
    /// their bytes are not sent with the request. They replace collected
    /// files and `extra_entries` with the same path.
    #[serde(default, skip_serializing_if = "Vec::is_empty")]
    pub extra_files: Vec<ArchiveFile>,
    /// Write the archive to this file instead of returning its bytes.
    #[serde(default, skip_serializing_if = "Option::is_none")]
    pub output: Option<String>,
}

/// A file added to an archive from disk.
#[derive(Debug, Clone, Default, Serialize, Deserialize, ToSchema)]
#[serde(rename_all = "camelCase")]
pub struct ArchiveFile {
    /// The relative path inside the archive (forward slashes).
    pub path: String,
    /// The file to read.
    pub source: String,
}

/// `Project.unpackFolder`.
#[derive(Debug, Clone, Default, Serialize, Deserialize, ToSchema)]
#[serde(rename_all = "camelCase")]
pub struct ProjectUnpackFolderRequest {
    /// The archive bytes (used when `path` is absent).
    #[serde(default)]
    #[serde(with = "crate::binary")]
    pub bytes: Vec<u8>,
    /// The archive file.
    #[serde(default, skip_serializing_if = "Option::is_none")]
    pub path: Option<String>,
    /// The folder to extract into.
    pub target: String,
    /// The manifest file name (`osbp.yaml` by default).
    #[serde(default, skip_serializing_if = "Option::is_none")]
    pub manifest_file: Option<String>,
}

/// A project folder.
#[derive(Debug, Clone, Default, Serialize, Deserialize, ToSchema)]
#[serde(rename_all = "camelCase")]
pub struct ProjectFolderRequest {
    /// The project root.
    pub root: String,
    /// The manifest file name (`osbp.yaml` by default).
    #[serde(default, skip_serializing_if = "Option::is_none")]
    pub manifest_file: Option<String>,
}

/// `Project.clearData`: a project folder and the tables whose rows stay.
#[derive(Debug, Clone, Default, Serialize, Deserialize, ToSchema)]
#[serde(rename_all = "camelCase")]
pub struct ProjectClearDataRequest {
    /// The project root.
    pub root: String,
    /// The manifest file name (`osbp.yaml` by default).
    #[serde(default, skip_serializing_if = "Option::is_none")]
    pub manifest_file: Option<String>,
    /// Tables to leave untouched (ignoring ASCII case), such as a settings table.
    #[serde(default)]
    pub keep: Vec<String>,
}

/// What `Project.clearData` removed.
#[derive(Debug, Clone, Default, Serialize, Deserialize, ToSchema)]
#[serde(rename_all = "camelCase")]
pub struct ProjectClearDataResult {
    /// The tables emptied, in schema order.
    pub tables: Vec<String>,
    /// The rows deleted across them.
    pub rows: u64,
}

/// A manifest.
#[derive(Debug, Clone, Serialize, Deserialize, ToSchema)]
#[serde(rename_all = "camelCase")]
pub struct ProjectManifestRequest {
    /// The manifest.
    pub manifest: ProjectManifest,
}

/// `Project.setExtension`.
#[derive(Debug, Clone, Serialize, Deserialize, ToSchema)]
#[serde(rename_all = "camelCase")]
pub struct ProjectSetExtensionRequest {
    /// The manifest.
    pub manifest: ProjectManifest,
    /// The adapter id.
    pub adapter_id: String,
    /// The adapter's data (`null` removes it).
    pub value: serde_json::Value,
}

pub use osb_project::adapter::{AdapterCapability, AdapterDescriptor, AdapterDirection};

/// `Adapter.get` / `Adapter.unregister`.
#[derive(Debug, Clone, Default, Serialize, Deserialize, ToSchema)]
#[serde(rename_all = "camelCase")]
pub struct AdapterIdRequest {
    /// The adapter id.
    pub id: String,
}

/// `Adapter.register`.
#[derive(Debug, Clone, Default, Serialize, Deserialize, ToSchema)]
#[serde(rename_all = "camelCase")]
pub struct AdapterRegisterRequest {
    /// The adapter to register.
    pub adapter: AdapterDescriptor,
}

/// The registered adapters.
#[derive(Debug, Clone, Default, Serialize, Deserialize, ToSchema)]
#[serde(rename_all = "camelCase")]
pub struct AdapterList {
    /// The adapters: the official ones first, then the registered ones.
    pub adapters: Vec<AdapterDescriptor>,
}
