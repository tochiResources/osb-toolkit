//! Storyboard asset manifests: where each project asset goes in the mapset.

use serde::{Deserialize, Serialize};
use utoipa::ToSchema;

/// What an asset is.
#[derive(Debug, Clone, Copy, PartialEq, Eq, Default, Serialize, Deserialize, ToSchema)]
#[serde(rename_all = "camelCase")]
pub enum AssetKind {
    /// A still image.
    #[default]
    Image,
    /// A sound.
    Audio,
    /// An image sequence.
    Sequence,
    /// Anything else.
    Other,
}

/// A project asset.
#[derive(Debug, Clone, PartialEq, Default, Serialize, Deserialize, ToSchema)]
#[serde(rename_all = "camelCase")]
pub struct AssetSource {
    /// The path relative to the project root (e.g. `assets/bg.png`).
    pub path: String,
    /// What the asset is.
    #[serde(default)]
    pub kind: AssetKind,
    /// The display name.
    #[serde(default)]
    pub name: String,
}

/// Where one asset goes.
#[derive(Debug, Clone, PartialEq, Default, Serialize, Deserialize, ToSchema)]
#[serde(rename_all = "camelCase")]
pub struct AssetManifestEntry {
    /// The path relative to the project root.
    pub source: String,
    /// The path relative to the mapset root (e.g. `sb/bg.png`).
    pub target: String,
    /// What the asset is.
    pub kind: AssetKind,
}

/// One file copy.
#[derive(Debug, Clone, PartialEq, Default, Serialize, Deserialize, ToSchema)]
#[serde(rename_all = "camelCase")]
pub struct AssetCopyEntry {
    /// The absolute source path.
    pub source: String,
    /// The absolute target path.
    pub target: String,
}

/// Normalize a relative path: forward slashes, no leading `./`, no repeated `/`.
pub fn normalize_relative_path(value: &str) -> String {
    let mut path = value.replace('\\', "/");
    if let Some(rest) = path.strip_prefix("./") {
        path = rest.to_string();
    }
    while path.contains("//") {
        path = path.replace("//", "/");
    }
    path
}

fn join(root: &str, relative: &str) -> String {
    format!(
        "{}/{}",
        root.trim_end_matches(['/', '\\']),
        relative.trim_start_matches(['/', '\\'])
    )
}

/// Map every project asset to its path inside the mapset's storyboard folder
/// (`sb_prefix`, `sb/` by default; a leading `assets/` is dropped), keeping the
/// first asset per target and sorting by target.
pub fn manifest(assets: &[AssetSource], sb_prefix: Option<&str>) -> Vec<AssetManifestEntry> {
    let prefix = sb_prefix.unwrap_or("sb/");
    let tracking = osb_core::progress::active();
    let total = assets.len();
    if tracking {
        osb_core::progress::report("manifest", 0.0, Some(total as f64));
    }
    let mut entries: Vec<AssetManifestEntry> = Vec::new();
    for (index, asset) in assets.iter().enumerate() {
        let source = normalize_relative_path(&asset.path);
        let relative = source.strip_prefix("assets/").unwrap_or(&source);
        let target = normalize_relative_path(&format!("{prefix}{relative}"));
        if tracking {
            osb_core::progress::report_with_message(
                "manifest",
                (index + 1) as f64,
                Some(total as f64),
                Some(format!(
                    "asset {} · {} \"{}\" -> \"{}\"",
                    if entries.iter().any(|entry| entry.target == target) {
                        "duplicate"
                    } else {
                        "map"
                    },
                    asset.kind_label(),
                    source,
                    target
                )),
            );
        }
        if entries.iter().any(|entry| entry.target == target) {
            continue;
        }
        entries.push(AssetManifestEntry {
            source,
            target,
            kind: asset.kind,
        });
    }
    entries.sort_by(|a, b| a.target.cmp(&b.target));
    entries
}

impl AssetKind {
    fn label(self) -> &'static str {
        match self {
            AssetKind::Image => "image",
            AssetKind::Audio => "audio",
            AssetKind::Sequence => "sequence",
            AssetKind::Other => "other",
        }
    }
}

impl AssetSource {
    fn kind_label(&self) -> &'static str {
        self.kind.label()
    }
}

/// Resolve a manifest into absolute copies from the project to the mapset.
pub fn copy_plan(
    manifest: &[AssetManifestEntry],
    project_root: &str,
    mapset_root: &str,
) -> Vec<AssetCopyEntry> {
    let tracking = osb_core::progress::active();
    let total = manifest.len();
    if tracking {
        osb_core::progress::report("plan", 0.0, Some(total as f64));
    }
    let mut entries = Vec::with_capacity(total);
    for (index, entry) in manifest.iter().enumerate() {
        let source = join(project_root, &entry.source);
        let target = join(mapset_root, &entry.target);
        if tracking {
            osb_core::progress::report_with_message(
                "plan",
                (index + 1) as f64,
                Some(total as f64),
                Some(format!(
                    "asset {} · \"{}\" -> \"{}\"",
                    entry.kind.label(),
                    source,
                    target
                )),
            );
        }
        entries.push(AssetCopyEntry { source, target });
    }
    entries
}

/// Run a copy plan, creating target folders; returns the number of files copied.
pub fn copy(plan: &[AssetCopyEntry]) -> std::io::Result<usize> {
    let total = plan.len();
    let tracking = osb_core::progress::active();
    osb_core::progress::report("copy", 0.0, Some(total as f64));
    for (index, entry) in plan.iter().enumerate() {
        if let Some(parent) = std::path::Path::new(&entry.target).parent() {
            if !parent.as_os_str().is_empty() {
                osb_core::io::create_dir_all(parent).map_err(std::io::Error::other)?;
            }
        }
        let bytes = osb_core::io::read(&entry.source).map_err(std::io::Error::other)?;
        osb_core::io::write(&entry.target, bytes).map_err(std::io::Error::other)?;
        if tracking {
            osb_core::progress::report_with_message(
                "copy",
                (index + 1) as f64,
                Some(total as f64),
                Some(format!(
                    "asset \"{}\" -> \"{}\"",
                    entry.source, entry.target
                )),
            );
        }
    }
    Ok(plan.len())
}

#[cfg(test)]
mod tests {
    use super::*;

    fn source(path: &str, kind: AssetKind) -> AssetSource {
        AssetSource {
            path: path.into(),
            kind,
            name: String::new(),
        }
    }

    #[test]
    fn maps_assets_into_the_storyboard_folder() {
        let entries = manifest(
            &[
                source("assets/bg.png", AssetKind::Image),
                source("assets/seq/frame_.png", AssetKind::Sequence),
                source("assets/audio/hit.wav", AssetKind::Audio),
                source("assets\\bg.png", AssetKind::Image),
            ],
            None,
        );
        let targets: Vec<&str> = entries.iter().map(|entry| entry.target.as_str()).collect();
        assert_eq!(
            targets,
            ["sb/audio/hit.wav", "sb/bg.png", "sb/seq/frame_.png"]
        );
        assert_eq!(
            manifest(
                &[source("./assets//bg.png", AssetKind::Image)],
                Some("storyboard/")
            )[0]
            .target,
            "storyboard/bg.png"
        );
    }

    #[test]
    fn resolves_and_runs_copy_plans() {
        let entries = manifest(&[source("assets/bg.png", AssetKind::Image)], None);
        let plan = copy_plan(&entries, "C:/projects/demo/", "C:/osu/Songs/map");
        assert_eq!(plan[0].source, "C:/projects/demo/assets/bg.png");
        assert_eq!(plan[0].target, "C:/osu/Songs/map/sb/bg.png");

        let root = osb_core::io::temp_dir_guard("osbtk-assets").unwrap();
        let project = root.join("project");
        std::fs::create_dir_all(project.join("assets")).unwrap();
        std::fs::write(project.join("assets/bg.png"), b"png").unwrap();
        let plan = copy_plan(
            &entries,
            &project.to_string_lossy(),
            &root.join("map").to_string_lossy(),
        );
        assert_eq!(copy(&plan).unwrap(), 1);
        assert_eq!(std::fs::read(root.join("map/sb/bg.png")).unwrap(), b"png");
    }
}
