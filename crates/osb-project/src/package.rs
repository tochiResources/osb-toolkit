//! Project folders: pack into an archive, unpack from one, open in place.

use std::path::{Path, PathBuf};

use serde::{Deserialize, Serialize};
use utoipa::ToSchema;

use crate::container::{self, ArchiveEntry};
use crate::manifest::{ProjectManifest, MANIFEST_FILE};
use crate::{ProjectError, ProjectResult};

/// An opened project folder.
#[derive(Debug, Clone, PartialEq, Serialize, Deserialize, ToSchema)]
#[serde(rename_all = "camelCase")]
pub struct ProjectInfo {
    /// The manifest.
    pub manifest: ProjectManifest,
    /// The asset files, relative to the project root, sorted.
    pub assets: Vec<String>,
    /// Whether the project database exists.
    pub has_database: bool,
}

fn manifest_path(root: &Path, manifest_file: Option<&str>) -> PathBuf {
    root.join(manifest_file.unwrap_or(MANIFEST_FILE))
}

/// Read a project folder's manifest.
pub fn read_manifest(root: &Path, manifest_file: Option<&str>) -> ProjectResult<ProjectManifest> {
    let text = std::fs::read_to_string(manifest_path(root, manifest_file))?;
    ProjectManifest::parse(&text)
}

/// Write a project folder's manifest, creating the folder.
pub fn write_manifest(
    root: &Path,
    manifest_file: Option<&str>,
    manifest: &ProjectManifest,
) -> ProjectResult<()> {
    std::fs::create_dir_all(root)?;
    std::fs::write(manifest_path(root, manifest_file), manifest.to_yaml()?)?;
    Ok(())
}

fn walk(root: &Path, directory: &Path, out: &mut Vec<PathBuf>) -> ProjectResult<()> {
    let Ok(entries) = std::fs::read_dir(directory) else {
        return Ok(());
    };
    let mut entries: Vec<_> = entries.filter_map(Result::ok).collect();
    entries.sort_by_key(|entry| entry.file_name());
    for entry in entries {
        let path = entry.path();
        if path.is_dir() {
            walk(root, &path, out)?;
        } else if path.is_file() {
            out.push(path);
        }
    }
    Ok(())
}

fn relative(root: &Path, path: &Path) -> String {
    path.strip_prefix(root)
        .unwrap_or(path)
        .to_string_lossy()
        .replace('\\', "/")
}

/// Open a project folder: its manifest, asset files and database presence.
pub fn open(root: &Path, manifest_file: Option<&str>) -> ProjectResult<ProjectInfo> {
    let manifest = read_manifest(root, manifest_file)?;
    let mut files = Vec::new();
    walk(root, &root.join(&manifest.asset_root), &mut files)?;
    let assets = files.iter().map(|path| relative(root, path)).collect();
    let has_database = root.join(&manifest.db_file).is_file();
    Ok(ProjectInfo {
        manifest,
        assets,
        has_database,
    })
}

/// Pack a project folder (manifest, database and assets) plus `extra` entries,
/// which replace collected entries with the same path.
pub fn pack(
    root: &Path,
    manifest_file: Option<&str>,
    level: Option<u32>,
    extra: Vec<ArchiveEntry>,
) -> ProjectResult<Vec<u8>> {
    let manifest_name = manifest_file.unwrap_or(MANIFEST_FILE);
    let manifest = read_manifest(root, Some(manifest_name))?;
    let database = root.join(&manifest.db_file);
    crate::database::checkpoint(&database);

    let mut entries = vec![ArchiveEntry {
        path: manifest_name.to_string(),
        bytes: std::fs::read(root.join(manifest_name))?,
    }];
    if database.is_file() {
        entries.push(ArchiveEntry {
            path: manifest.db_file.clone(),
            bytes: std::fs::read(&database)?,
        });
    }
    let mut files = Vec::new();
    walk(root, &root.join(&manifest.asset_root), &mut files)?;
    for path in files {
        entries.push(ArchiveEntry {
            path: relative(root, &path),
            bytes: std::fs::read(&path)?,
        });
    }
    for entry in extra {
        let path = container::normalize_path(&entry.path);
        entries.retain(|existing| existing.path != path);
        entries.push(ArchiveEntry {
            path,
            bytes: entry.bytes,
        });
    }
    container::pack(&entries, level)
}

/// Extract an archive into `target` and return its manifest.
pub fn unpack(
    bytes: &[u8],
    target: &Path,
    manifest_file: Option<&str>,
) -> ProjectResult<ProjectManifest> {
    for entry in container::unpack(bytes)? {
        let path = target.join(&entry.path);
        if let Some(parent) = path.parent() {
            std::fs::create_dir_all(parent)?;
        }
        std::fs::write(&path, &entry.bytes)?;
    }
    read_manifest(target, manifest_file).map_err(|error| match error {
        ProjectError::Io(message) => {
            ProjectError::InvalidArchive(format!("the archive has no manifest ({message})"))
        }
        other => other,
    })
}

#[cfg(test)]
mod tests {
    use super::*;

    #[test]
    fn packs_opens_and_unpacks_a_folder() {
        let base = std::env::temp_dir().join(format!("osbtk-project-{}", std::process::id()));
        let root = base.join("project");
        std::fs::create_dir_all(root.join("assets/sub")).unwrap();
        std::fs::write(
            root.join("aeosb.project.yaml"),
            "project_name: Demo\nslug: demo\ndb_file: aeosb.project.db\n",
        )
        .unwrap();
        std::fs::write(root.join("assets/sub/a.png"), b"a").unwrap();
        std::fs::write(root.join("assets/b.wav"), b"b").unwrap();

        let info = open(&root, Some("aeosb.project.yaml")).unwrap();
        assert_eq!(info.assets, ["assets/b.wav", "assets/sub/a.png"]);
        assert!(!info.has_database);

        let extra = vec![ArchiveEntry {
            path: "project.aep".into(),
            bytes: b"aep".to_vec(),
        }];
        let bytes = pack(&root, Some("aeosb.project.yaml"), None, extra).unwrap();
        let listed: Vec<String> = container::list(&bytes)
            .unwrap()
            .into_iter()
            .map(|entry| entry.path)
            .collect();
        assert_eq!(
            listed,
            [
                "aeosb.project.yaml",
                "assets/b.wav",
                "assets/sub/a.png",
                "project.aep"
            ]
        );

        let target = base.join("unpacked");
        let manifest = unpack(&bytes, &target, Some("aeosb.project.yaml")).unwrap();
        assert_eq!(manifest.project_name, "Demo");
        assert_eq!(
            std::fs::read(target.join("assets/sub/a.png")).unwrap(),
            b"a"
        );
        std::fs::remove_dir_all(base).unwrap();
    }
}
