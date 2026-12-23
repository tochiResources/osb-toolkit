//! `.osz` archive import and export.
//!
//! An `.osz` is a zip containing a `.osu` beatmap, an optional `.osb`
//! storyboard and the map's assets. Import extracts the archive (guarding
//! against path traversal) and returns the beatmap/storyboard text; export
//! packs a list of files at their base names.

use std::io::{Read, Write};
use std::path::{Path, PathBuf};

use serde::{Deserialize, Serialize};

/// The result of importing or exporting an `.osz`.
#[derive(Debug, Clone, Default, Serialize, Deserialize, utoipa::ToSchema)]
#[serde(rename_all = "camelCase")]
pub struct OszManifest {
    /// The extracted/imported beatmap text, when the archive has a `.osu`.
    pub osu_text: Option<String>,
    /// The extracted/imported storyboard text, when the archive has a `.osb`.
    pub osb_text: Option<String>,
    /// The archive entries (or exported files).
    pub files: Vec<String>,
}

/// Extracts `path` into `output_dir` and returns the beatmap/storyboard text.
pub fn import_osz(path: &str, output_dir: &str) -> Result<OszManifest, String> {
    let bytes = osb_core::io::read(path).map_err(|error| error.to_string())?;
    let mut archive =
        zip::ZipArchive::new(std::io::Cursor::new(bytes)).map_err(|error| error.to_string())?;
    osb_core::io::create_dir_all(output_dir).map_err(|error| error.to_string())?;
    let root = Path::new(output_dir);
    let mut manifest = OszManifest::default();
    let total = archive.len();
    let tracking = osb_core::progress::active();
    osb_core::progress::report("extract", 0.0, Some(total as f64));
    for index in 0..total {
        let mut entry = archive.by_index(index).map_err(|error| error.to_string())?;
        let Some(relative) = entry.enclosed_name() else {
            continue;
        };
        let relative_name = relative.to_string_lossy().to_string();
        let target = safe_join(root, &relative)?;
        if entry.is_dir() {
            osb_core::io::create_dir_all(&target).map_err(|error| error.to_string())?;
            continue;
        }
        if let Some(parent) = target.parent() {
            osb_core::io::create_dir_all(parent).map_err(|error| error.to_string())?;
        }
        let mut contents = Vec::new();
        entry
            .read_to_end(&mut contents)
            .map_err(|error| error.to_string())?;
        osb_core::io::write(&target, &contents).map_err(|error| error.to_string())?;
        let text = String::from_utf8(contents).ok();
        match relative
            .extension()
            .and_then(|extension| extension.to_str())
            .map(str::to_ascii_lowercase)
            .as_deref()
        {
            Some("osu") if manifest.osu_text.is_none() => manifest.osu_text = text,
            Some("osb") if manifest.osb_text.is_none() => manifest.osb_text = text,
            _ => {}
        }
        manifest.files.push(relative.to_string_lossy().to_string());
        if tracking {
            osb_core::progress::report_with_message(
                "extract",
                (index + 1) as f64,
                Some(total as f64),
                Some(format!("entry {relative_name}")),
            );
        }
    }
    Ok(manifest)
}

/// Packs `files` into an `.osz` at `output`, using each file's base name.
pub fn export_osz(output: &str, files: &[String]) -> Result<OszManifest, String> {
    if let Some(parent) = Path::new(output).parent() {
        if !parent.as_os_str().is_empty() {
            osb_core::io::create_dir_all(parent).map_err(|error| error.to_string())?;
        }
    }
    let mut writer = zip::ZipWriter::new(std::io::Cursor::new(Vec::new()));
    let options = zip::write::SimpleFileOptions::default()
        .compression_method(zip::CompressionMethod::Deflated);
    let mut manifest = OszManifest::default();
    let total = files.len();
    let tracking = osb_core::progress::active();
    osb_core::progress::report("pack", 0.0, Some(total as f64));
    for (index, path) in files.iter().enumerate() {
        let source = Path::new(path);
        let Some(name) = source.file_name().and_then(|name| name.to_str()) else {
            continue;
        };
        if tracking {
            osb_core::progress::report_with_message(
                "pack",
                (index + 1) as f64,
                Some(total as f64),
                Some(format!("file \"{}\" from {}", name, path)),
            );
        }
        let contents = osb_core::io::read(source).map_err(|error| error.to_string())?;
        writer
            .start_file(name, options)
            .map_err(|error| error.to_string())?;
        writer
            .write_all(&contents)
            .map_err(|error| error.to_string())?;
        if name.to_ascii_lowercase().ends_with(".osu") {
            manifest.osu_text = String::from_utf8(contents.clone()).ok();
        } else if name.to_ascii_lowercase().ends_with(".osb") {
            manifest.osb_text = String::from_utf8(contents).ok();
        }
        manifest.files.push(name.to_string());
    }
    let archive = writer.finish().map_err(|error| error.to_string())?;
    osb_core::io::write(output, archive.into_inner()).map_err(|error| error.to_string())?;
    Ok(manifest)
}

fn safe_join(root: &Path, relative: &Path) -> Result<PathBuf, String> {
    let mut target = root.to_path_buf();
    for component in relative.components() {
        match component {
            std::path::Component::Normal(part) => target.push(part),
            std::path::Component::CurDir => {}
            _ => return Err("an .osz entry escapes the output directory".to_string()),
        }
    }
    Ok(target)
}

#[cfg(test)]
mod tests {
    use super::*;

    fn work_dir() -> osb_core::io::TempDir {
        osb_core::io::temp_dir_guard("osbtk-osz-tests").unwrap()
    }

    #[test]
    fn exports_and_reimports_an_archive() {
        let directory = work_dir();
        let osu = directory.join("test.osu");
        std::fs::write(&osu, "osu file format v14\n").unwrap();
        let output = directory.join("map.osz");
        let manifest = export_osz(
            output.to_str().unwrap(),
            &[osu.to_str().unwrap().to_string()],
        )
        .unwrap();
        assert_eq!(manifest.files, vec!["test.osu".to_string()]);
        assert!(manifest.osu_text.is_some());

        let extract = directory.join("extract");
        let imported = import_osz(output.to_str().unwrap(), extract.to_str().unwrap()).unwrap();
        assert!(imported.osu_text.is_some());
        assert!(extract.join("test.osu").exists());
    }
}
