//! Skin file discovery for folders and `.osk` archives. File contents are read
//! lazily when a texture is first resolved.

use std::collections::HashMap;
use std::io::Read;
use std::path::{Path, PathBuf};

const IMAGE_EXTENSIONS: [&str; 5] = ["png", "jpg", "jpeg", "bmp", "gif"];

pub(super) fn normalize_key(path: &str) -> String {
    path.replace('\\', "/")
        .trim_start_matches('/')
        .to_ascii_lowercase()
}

#[derive(Debug, Clone)]
enum Source {
    Folder(PathBuf),
    Archive(Vec<u8>),
    Embedded,
}

/// A skin's file index: normalized lowercase key -> real path / archive name.
#[derive(Debug, Clone)]
pub(super) struct SkinFiles {
    source: Source,
    names: HashMap<String, String>,
}

impl SkinFiles {
    /// Creates the bundled default skin index.
    pub(super) fn embedded() -> Self {
        let names = super::default_skin::FILES
            .iter()
            .map(|(name, _)| ((*name).to_string(), (*name).to_string()))
            .collect();
        SkinFiles {
            source: Source::Embedded,
            names,
        }
    }

    /// Indexes a skin folder or `.osk` archive.
    pub(super) fn load(path: &str) -> Result<Self, String> {
        let path = Path::new(path);
        if osb_core::io::is_file(path) {
            let bytes = osb_core::io::read(path).map_err(|error| error.to_string())?;
            let mut archive = zip::ZipArchive::new(std::io::Cursor::new(bytes.clone()))
                .map_err(|error| format!("invalid skin archive {path:?}: {error}"))?;
            let mut names = HashMap::new();
            for index in 0..archive.len() {
                let entry = archive.by_index(index).map_err(|error| error.to_string())?;
                if entry.is_dir() {
                    continue;
                }
                let Some(name) = entry.enclosed_name() else {
                    continue;
                };
                let actual = name.to_string_lossy().replace('\\', "/");
                let key = normalize_key(&actual);
                if wanted(&key) {
                    names.insert(key, actual);
                }
            }
            return Ok(SkinFiles {
                source: Source::Archive(bytes),
                names,
            });
        }
        if !osb_core::io::is_dir(path) {
            return Err(format!("skin not found: {}", path.display()));
        }
        let mut names = HashMap::new();
        index_dir(path, "", &mut names)?;
        Ok(SkinFiles {
            source: Source::Folder(path.to_path_buf()),
            names,
        })
    }

    pub(super) fn keys(&self) -> impl Iterator<Item = &String> {
        self.names.keys()
    }

    /// Whether this index is the bundled default skin rather than a user skin.
    pub(super) fn is_embedded(&self) -> bool {
        matches!(self.source, Source::Embedded)
    }

    pub(super) fn contains(&self, key: &str) -> bool {
        self.names.contains_key(key)
    }

    pub(super) fn read(&self, key: &str) -> Option<Vec<u8>> {
        let actual = self.names.get(key)?;
        match &self.source {
            Source::Folder(root) => osb_core::io::read(root.join(actual)).ok(),
            Source::Archive(bytes) => {
                let mut archive =
                    zip::ZipArchive::new(std::io::Cursor::new(bytes.as_slice())).ok()?;
                let mut entry = archive.by_name(actual).ok()?;
                let mut contents = Vec::new();
                entry.read_to_end(&mut contents).ok()?;
                Some(contents)
            }
            Source::Embedded => super::default_skin::FILES
                .iter()
                .find(|(name, _)| *name == key)
                .map(|(_, bytes)| bytes.to_vec()),
        }
    }

    /// Reads the first matching audio sample: a name with an extension as-is,
    /// otherwise osu!'s lookup order (`.wav`, `.mp3`, `.ogg`).
    pub(super) fn read_audio(&self, lookup_names: &[String]) -> Option<(String, Vec<u8>)> {
        let read_suffix = |suffix: &str| -> Option<(String, Vec<u8>)> {
            if self.contains(suffix) {
                return self.read(suffix).map(|bytes| (suffix.to_string(), bytes));
            }
            let marker = format!("/{suffix}");
            let key = self
                .names
                .keys()
                .find(|key| key.ends_with(&marker))?
                .clone();
            self.read(&key).map(|bytes| (key, bytes))
        };
        for name in lookup_names {
            let normalized = normalize_key(name);
            let basename = normalized.rsplit('/').next().unwrap_or(&normalized);
            for candidate in [normalized.as_str(), basename] {
                if candidate.contains('.') {
                    if let Some(found) = read_suffix(candidate) {
                        return Some(found);
                    }
                    continue;
                }
                for extension in osb_core::io::SAMPLE_LOOKUP_EXTENSIONS {
                    let key = format!("{candidate}.{extension}");
                    if let Some(found) = read_suffix(&key) {
                        return Some(found);
                    }
                }
            }
        }
        None
    }
}

fn index_dir(root: &Path, prefix: &str, names: &mut HashMap<String, String>) -> Result<(), String> {
    let entries = osb_core::io::read_dir(root).map_err(|error| error.to_string())?;
    for entry in entries {
        let relative = if prefix.is_empty() {
            entry.name.clone()
        } else {
            format!("{prefix}/{}", entry.name)
        };
        if entry.is_dir {
            index_dir(&entry.path, &relative, names)?;
        } else if entry.is_file {
            let key = normalize_key(&relative);
            if wanted(&key) {
                names.insert(key, relative);
            }
        }
    }
    Ok(())
}

fn wanted(key: &str) -> bool {
    if key == "skin.ini" || key.ends_with("/skin.ini") {
        return true;
    }
    key.rsplit_once('.')
        .map(|(_, extension)| {
            IMAGE_EXTENSIONS.contains(&extension)
                || osb_core::io::AUDIO_EXTENSIONS.contains(&extension)
        })
        .unwrap_or(false)
}

/// Finds a skin file key by lookup name, trying image extensions and basenames.
pub(super) fn find_key(files: &SkinFiles, name: &str) -> Option<String> {
    let name = normalize_key(name);
    if files.contains(&name) {
        return Some(name);
    }
    for extension in IMAGE_EXTENSIONS {
        let candidate = format!("{name}.{extension}");
        if files.contains(&candidate) {
            return Some(candidate);
        }
    }
    let basename = name.rsplit('/').next().unwrap_or(&name).to_string();
    if files.contains(&basename) {
        return Some(basename);
    }
    for extension in IMAGE_EXTENSIONS {
        let candidate = format!("{basename}.{extension}");
        if files.contains(&candidate) {
            return Some(candidate);
        }
    }
    None
}

/// Adds the `@2x` suffix before a filename's extension.
pub(super) fn at2x(name: &str) -> Option<String> {
    let upper = name.rfind('.');
    let base = match upper {
        Some(index) => format!("{}@2x{}", &name[..index], &name[index..]),
        None => format!("{name}@2x"),
    };
    Some(base)
}

pub(super) fn image_extension(key: &str) -> &'static str {
    match key.rsplit_once('.').map(|(_, extension)| extension) {
        Some("jpg" | "jpeg") => "jpg",
        Some("bmp") => "bmp",
        Some("gif") => "gif",
        _ => "png",
    }
}
