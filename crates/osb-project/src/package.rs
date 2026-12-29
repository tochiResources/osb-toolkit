//! Project folders: pack into an archive, unpack from one, open in place.
//!
//! Every file access goes through `osb_core::io`, so a project folder can live
//! on the native file system, behind the WASM SDK's file host (Node or the
//! browser), in the in-memory file system, or in a mounted SQLite database.

use std::path::{Path, PathBuf};

use osb_core::io;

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
    let text = io::read_string(manifest_path(root, manifest_file))?;
    ProjectManifest::parse(&text)
}

/// Write a project folder's manifest, creating the folder.
pub fn write_manifest(
    root: &Path,
    manifest_file: Option<&str>,
    manifest: &ProjectManifest,
) -> ProjectResult<()> {
    io::create_dir_all(root)?;
    io::write(manifest_path(root, manifest_file), manifest.to_yaml()?)?;
    Ok(())
}

/// The files below `directory`, sorted by path; none when it is missing.
fn walk(directory: &Path, out: &mut Vec<PathBuf>) -> ProjectResult<()> {
    if !io::is_dir(directory) {
        return Ok(());
    }
    let mut files: Vec<String> = io::list_entries(directory, true)?
        .into_iter()
        .filter(|entry| entry.stat.is_file)
        .map(|entry| entry.path)
        .collect();
    files.sort();
    out.extend(files.iter().map(|path| directory.join(path)));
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
    walk(&root.join(&manifest.asset_root), &mut files)?;
    let assets = files.iter().map(|path| relative(root, path)).collect();
    let has_database = io::is_file(root.join(&manifest.db_file));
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
        bytes: io::read(root.join(manifest_name))?,
    }];
    if io::is_file(&database) {
        entries.push(ArchiveEntry {
            path: manifest.db_file.clone(),
            bytes: io::read(&database)?,
        });
    }
    let mut files = Vec::new();
    walk(&root.join(&manifest.asset_root), &mut files)?;
    let total = files.len();
    let tracking = osb_core::progress::active();
    osb_core::progress::report("collect", 0.0, Some(total as f64));
    for (index, path) in files.into_iter().enumerate() {
        let relative_path = relative(root, &path);
        if tracking {
            osb_core::progress::report_with_message(
                "collect",
                (index + 1) as f64,
                Some(total as f64),
                Some(format!("asset {relative_path}")),
            );
        }
        entries.push(ArchiveEntry {
            path: relative_path,
            bytes: io::read(&path)?,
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
    let entries = container::unpack(bytes)?;
    let total = entries.len();
    let tracking = osb_core::progress::active();
    osb_core::progress::report("unpack", 0.0, Some(total as f64));
    for (index, entry) in entries.into_iter().enumerate() {
        let path = target.join(&entry.path);
        if let Some(parent) = path.parent() {
            io::create_dir_all(parent)?;
        }
        io::write(&path, &entry.bytes)?;
        if tracking {
            osb_core::progress::report_with_message(
                "unpack",
                (index + 1) as f64,
                Some(total as f64),
                Some(format!("entry {}", entry.path)),
            );
        }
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
        let base = osb_core::io::temp_dir_guard("osbtk-project").unwrap();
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

    #[test]
    fn works_on_a_project_folder_in_the_memory_file_system() {
        use osb_core::io::{with_filesystem, FilesystemContext};
        let _memory = with_filesystem(FilesystemContext::Memory);
        let root = Path::new("/memory-project");
        io::write(
            root.join("aeosb.project.yaml"),
            "project_name: Memory\nslug: memory\ndb_file: aeosb.project.db\n",
        )
        .unwrap();
        io::write(root.join("assets/sub/a.png"), b"a").unwrap();
        io::write(root.join("assets/b.wav"), b"b").unwrap();
        io::write(root.join("aeosb.project.db"), b"db").unwrap();

        let info = open(root, Some("aeosb.project.yaml")).unwrap();
        assert_eq!(info.assets, ["assets/b.wav", "assets/sub/a.png"]);
        assert!(info.has_database);

        let bytes = pack(root, Some("aeosb.project.yaml"), None, Vec::new()).unwrap();
        let target = Path::new("/memory-unpacked");
        let manifest = unpack(&bytes, target, Some("aeosb.project.yaml")).unwrap();
        assert_eq!(manifest.project_name, "Memory");
        assert_eq!(io::read(target.join("assets/sub/a.png")).unwrap(), b"a");
        assert_eq!(io::read(target.join("aeosb.project.db")).unwrap(), b"db");
        assert!(
            !std::path::Path::new("/memory-unpacked").exists(),
            "nothing reached the real disk"
        );
    }
}
