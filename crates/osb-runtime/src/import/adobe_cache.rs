//! Adobe After Effects `.aecache` disk-cache reader.
//!
//! Verified layout of an `.aecache` file (AE 26.5): a 56-byte little-endian
//! header (`magic = 0x000431cb`, version 1, optional origin at 0x20/0x24,
//! width/height at 0x28/0x2c, format 8 = 8-bit ARGB at 0x30, row stride at
//! 0x34), followed by `stride * height` bytes of row-padded ARGB pixels. The
//! file is padded to a 32 KiB allocation boundary; trailing padding is ignored.
//!
//! Filenames encode the cache kind: `ADBE ICV` files are complete composition
//! frames and `ADBE LCV` files are layer fragments. Only complete composition
//! frames (`ICV`, origin 0,0) whose dimensions exactly equal the composition
//! are used, which rejects half/third/quarter/custom sample-factor caches.

use std::io::Read;
use std::path::{Path, PathBuf};

use image::{Rgba, RgbaImage};

use crate::after_effects::{AeAdobeCache, AeAdobeCacheFrame, AeItem, AeProject};

use super::AeStoryboardOptions;

const MAGIC: u32 = 0x0004_31cb;
const HEADER_LEN: usize = 56;
const FORMAT_ARGB8888: u32 = 8;

#[derive(Debug, Clone, Copy, PartialEq, Eq)]
pub(super) enum CacheKind {
    /// Complete composition frame (`ADBE ICV`).
    CompositionFrame,
    /// Layer fragment (`ADBE LCV`).
    LayerFrame,
}

#[derive(Debug, Clone, Copy, PartialEq, Eq)]
pub(super) struct CacheHeader {
    pub(super) version: u32,
    pub(super) origin_x: u32,
    pub(super) origin_y: u32,
    pub(super) width: u32,
    pub(super) height: u32,
    pub(super) format: u32,
    pub(super) stride: u32,
}

pub(super) fn cache_kind(name: &str) -> Option<CacheKind> {
    let upper = name.to_ascii_uppercase();
    if upper.contains(".ADBE ICV.") {
        Some(CacheKind::CompositionFrame)
    } else if upper.contains(".ADBE LCV.") {
        Some(CacheKind::LayerFrame)
    } else {
        None
    }
}

pub(super) fn parse_header(bytes: &[u8]) -> Option<CacheHeader> {
    if bytes.len() < HEADER_LEN {
        return None;
    }
    let u32_at = |offset: usize| -> u32 {
        u32::from_le_bytes([
            bytes[offset],
            bytes[offset + 1],
            bytes[offset + 2],
            bytes[offset + 3],
        ])
    };
    if u32_at(0) != MAGIC {
        return None;
    }
    let header = CacheHeader {
        version: u32_at(4),
        origin_x: u32_at(0x20),
        origin_y: u32_at(0x24),
        width: u32_at(0x28),
        height: u32_at(0x2c),
        format: u32_at(0x30),
        stride: u32_at(0x34),
    };
    if header.version != 1
        || header.width == 0
        || header.height == 0
        || header.format != FORMAT_ARGB8888
        || header.stride < header.width.saturating_mul(4)
    {
        return None;
    }
    Some(header)
}

/// Why a cache file is not usable as a full-resolution complete composition
/// frame for a composition of `comp_width x comp_height`.
pub(super) fn reject_reason(
    name: &str,
    header: &CacheHeader,
    comp_width: u32,
    comp_height: u32,
) -> Option<String> {
    match cache_kind(name) {
        None => return Some("unknown cache kind".to_string()),
        Some(CacheKind::LayerFrame) => {
            return Some("layer cache (LCV), not a complete composition frame".to_string())
        }
        Some(CacheKind::CompositionFrame) => {}
    }
    if header.origin_x != 0 || header.origin_y != 0 {
        return Some("partial origin (not a complete frame)".to_string());
    }
    if header.width != comp_width || header.height != comp_height {
        let factor = if header.width.saturating_mul(1) == comp_width / 2
            && header.height == comp_height / 2
        {
            "half"
        } else if header.width == comp_width / 3 && header.height == comp_height / 3 {
            "third"
        } else if header.width == comp_width / 4 && header.height == comp_height / 4 {
            "quarter"
        } else {
            "custom"
        };
        return Some(format!(
            "{factor}-resolution frame ({}x{}, composition is {comp_width}x{comp_height})",
            header.width, header.height
        ));
    }
    None
}

/// Decode a complete full-resolution composition frame from `.aecache` bytes.
pub(super) fn decode_composition_frame(
    bytes: &[u8],
    name: &str,
    comp_width: u32,
    comp_height: u32,
) -> Result<RgbaImage, String> {
    let header = parse_header(bytes).ok_or_else(|| "invalid .aecache header".to_string())?;
    if let Some(reason) = reject_reason(name, &header, comp_width, comp_height) {
        return Err(reason);
    }
    let expected = HEADER_LEN
        .checked_add((header.stride as usize).saturating_mul(header.height as usize))
        .ok_or_else(|| "frame size overflow".to_string())?;
    if bytes.len() < expected {
        return Err(format!(
            "truncated frame payload ({} bytes, expected at least {expected})",
            bytes.len()
        ));
    }
    let mut image = RgbaImage::new(comp_width, comp_height);
    for y in 0..header.height {
        let row = HEADER_LEN + y as usize * header.stride as usize;
        for x in 0..header.width {
            let at = row + x as usize * 4;
            let [a, r, g, b] = [bytes[at], bytes[at + 1], bytes[at + 2], bytes[at + 3]];
            image.put_pixel(x, y, Rgba([r, g, b, a]));
        }
    }
    Ok(image)
}

#[derive(Debug, Clone)]
pub(super) struct CacheEntry {
    path: String,
    name: String,
    header: CacheHeader,
}

/// Resolves complete composition frames from Adobe `.aecache` folders.
#[derive(Debug, Default)]
pub(super) struct AdobeCacheResolver {
    directories: Vec<String>,
    frames: Vec<AeAdobeCacheFrame>,
    entries: Option<Vec<CacheEntry>>,
    active: bool,
}

fn unique_directories(directories: &[String]) -> Vec<String> {
    let mut out: Vec<String> = Vec::new();
    for directory in directories {
        let trimmed = directory.trim().trim_end_matches(['/', '\\']).to_string();
        if !trimmed.is_empty() && !out.iter().any(|seen| seen == &trimmed) {
            out.push(trimmed);
        }
    }
    out
}

fn read_header(path: &Path) -> Option<CacheHeader> {
    let mut file = osb_core::io::open(path).ok()?;
    let mut header = [0u8; HEADER_LEN];
    file.read_exact(&mut header).ok()?;
    parse_header(&header)
}

fn scan_directory(
    directory: &Path,
    out: &mut Vec<CacheEntry>,
    budget: &mut usize,
    notes: &mut Vec<String>,
) {
    let Ok(entries) = osb_core::io::read_dir(directory) else {
        return;
    };
    for entry in entries {
        if *budget == 0 {
            notes.push("adobe-cache: scan limit reached".to_string());
            return;
        }
        if entry.is_dir {
            scan_directory(&entry.path, out, budget, notes);
        } else if entry.is_file && entry.name.to_ascii_lowercase().ends_with(".aecache") {
            *budget = budget.saturating_sub(1);
            if let Some(header) = read_header(&entry.path) {
                out.push(CacheEntry {
                    path: entry.path.to_string_lossy().into_owned(),
                    name: entry.name,
                    header,
                });
            }
        }
    }
}

fn parse_cache_manifest_file(
    directory: &Path,
    frames: &mut Vec<AeAdobeCacheFrame>,
    notes: &mut Vec<String>,
) {
    let path = directory.join("osbtk-adobe-cache.json");
    if !osb_core::io::is_file(&path) {
        return;
    }
    let Ok(text) = osb_core::io::read_string(&path) else {
        return;
    };
    let value: serde_json::Value = match serde_json::from_str(&text) {
        Ok(value) => value,
        Err(error) => {
            notes.push(format!(
                "adobe-cache: invalid manifest `{}`: {error}",
                path.display()
            ));
            return;
        }
    };
    let selected = value
        .get("adobeDiskCache")
        .or_else(|| value.get("diskCache"))
        .cloned()
        .unwrap_or(value);
    if let Ok(cache) = serde_json::from_value::<AeAdobeCache>(selected) {
        frames.extend(cache.frames);
    }
}

impl AdobeCacheResolver {
    pub(super) fn new(
        project: &AeProject,
        options: &AeStoryboardOptions,
        notes: &mut Vec<String>,
    ) -> Self {
        let mut directories: Vec<String> = Vec::new();
        let mut frames: Vec<AeAdobeCacheFrame> = Vec::new();
        let project_cache = project.adobe_cache.as_ref();
        if options.adobe_disk_cache {
            if let Some(cache) = project_cache {
                if let Some(directory) = &cache.directory {
                    directories.push(directory.clone());
                }
                frames.extend(cache.frames.iter().cloned());
            }
            if let Some(directory) = &options.adobe_disk_cache_directory {
                directories.push(directory.clone());
            }
            directories.extend(options.adobe_disk_cache_directories.iter().cloned());
        } else {
            notes.push("adobe-cache: disabled".to_string());
        }
        let directories = unique_directories(&directories);
        // Create explicitly configured Adobe cache directories when missing.
        if options.adobe_disk_cache {
            let mut explicit: Vec<String> = Vec::new();
            if let Some(directory) = &options.adobe_disk_cache_directory {
                explicit.push(directory.clone());
            }
            explicit.extend(options.adobe_disk_cache_directories.iter().cloned());
            for directory in unique_directories(&explicit) {
                if !osb_core::io::exists(&directory) {
                    if let Err(error) = osb_core::io::create_dir_all(&directory) {
                        notes.push(format!("adobe-cache: cannot create `{directory}`: {error}"));
                    }
                }
            }
        }
        for directory in &directories {
            parse_cache_manifest_file(Path::new(directory), &mut frames, notes);
        }
        let active = options.adobe_disk_cache
            && (project_cache.is_some() || !directories.is_empty() || !frames.is_empty());
        AdobeCacheResolver {
            directories,
            frames,
            entries: None,
            active,
        }
    }

    fn ensure_scanned(&mut self, notes: &mut Vec<String>) {
        if self.entries.is_some() {
            return;
        }
        let mut entries = Vec::new();
        let mut budget = 100_000usize;
        for directory in &self.directories {
            if !osb_core::io::is_dir(directory) {
                notes.push(format!(
                    "adobe-cache: directory `{directory}` does not exist"
                ));
                continue;
            }
            scan_directory(Path::new(directory), &mut entries, &mut budget, notes);
        }
        self.entries = Some(entries);
    }

    fn resolve_path(&self, file: &str) -> Option<PathBuf> {
        let direct = PathBuf::from(file);
        if direct.is_file() || direct.is_absolute() {
            return Some(direct);
        }
        for directory in &self.directories {
            let candidate = Path::new(directory).join(file);
            if candidate.is_file() {
                return Some(candidate);
            }
        }
        Some(direct)
    }

    fn matches_comp(frame: &AeAdobeCacheFrame, comp: &AeItem) -> bool {
        let Some(name) = &frame.composition else {
            return true;
        };
        name == &comp.name || name == &comp.id.to_string()
    }

    /// Load complete full-resolution frames for `comp`, as `(time_ms, image)`.
    pub(super) fn frames_for(
        &mut self,
        comp: &AeItem,
        notes: &mut Vec<String>,
    ) -> Vec<(f64, RgbaImage)> {
        if !self.active {
            return Vec::new();
        }
        let mut out: Vec<(f64, RgbaImage)> = Vec::new();
        let mapped: Vec<AeAdobeCacheFrame> = self
            .frames
            .iter()
            .filter(|frame| Self::matches_comp(frame, comp))
            .cloned()
            .collect();
        if !mapped.is_empty() {
            let mut mapped = mapped;
            mapped.sort_by(|a, b| a.time.unwrap_or(0.0).total_cmp(&b.time.unwrap_or(0.0)));
            for frame in mapped {
                if let Some(width) = frame.width {
                    if width != comp.width {
                        notes.push(format!(
                            "adobe-cache: skipped `{}` (width {width} != {})",
                            frame.file, comp.width
                        ));
                        continue;
                    }
                }
                if let Some(height) = frame.height {
                    if height != comp.height {
                        notes.push(format!(
                            "adobe-cache: skipped `{}` (height {height} != {})",
                            frame.file, comp.height
                        ));
                        continue;
                    }
                }
                let Some(path) = self.resolve_path(&frame.file) else {
                    continue;
                };
                let display = path.to_string_lossy().into_owned();
                let name = path
                    .file_name()
                    .map(|name| name.to_string_lossy().into_owned())
                    .unwrap_or_else(|| frame.file.clone());
                let bytes = match osb_core::io::read(&path) {
                    Ok(bytes) => bytes,
                    Err(error) => {
                        notes.push(format!("adobe-cache: cannot read `{display}`: {error}"));
                        continue;
                    }
                };
                match decode_composition_frame(&bytes, &name, comp.width, comp.height) {
                    Ok(image) => {
                        let time = frame.time.unwrap_or(0.0).max(0.0);
                        out.push((time, image));
                    }
                    Err(reason) => {
                        notes.push(format!("adobe-cache: skipped `{display}` ({reason})"))
                    }
                }
            }
            return out;
        }
        // No project/manifest mapping: a single unambiguous full-resolution
        // complete frame in the configured directory can stand in for the comp.
        self.ensure_scanned(notes);
        let mut candidates: Vec<CacheEntry> = self
            .entries
            .as_ref()
            .map(|entries| {
                entries
                    .iter()
                    .filter(|entry| {
                        reject_reason(&entry.name, &entry.header, comp.width, comp.height).is_none()
                    })
                    .cloned()
                    .collect()
            })
            .unwrap_or_default();
        candidates.sort_by(|a, b| a.name.cmp(&b.name));
        if candidates.len() == 1 {
            let entry = &candidates[0];
            let bytes = match osb_core::io::read(&entry.path) {
                Ok(bytes) => bytes,
                Err(error) => {
                    notes.push(format!(
                        "adobe-cache: cannot read `{}`: {error}",
                        entry.path
                    ));
                    return out;
                }
            };
            match decode_composition_frame(&bytes, &entry.name, comp.width, comp.height) {
                Ok(image) => out.push((0.0, image)),
                Err(reason) => {
                    notes.push(format!("adobe-cache: skipped `{}` ({reason})", entry.path))
                }
            }
        } else if candidates.len() > 1 {
            notes.push(format!(
                "adobe-cache: {} full-resolution frames for `{}` are ambiguous without a frame mapping",
                candidates.len(),
                comp.name
            ));
        }
        if !self
            .entries
            .as_ref()
            .is_some_and(|entries| entries.is_empty())
        {
            let rejected = self
                .entries
                .as_ref()
                .map(|entries| entries.len().saturating_sub(candidates.len()))
                .unwrap_or(0);
            if rejected > 0 && candidates.is_empty() {
                notes.push(format!(
                    "adobe-cache: ignored {rejected} non-full-resolution/layer cache entries for `{}`",
                    comp.name
                ));
            }
        }
        out
    }
}

#[cfg(test)]
mod tests {
    use super::*;

    fn header(
        kind: CacheKind,
        width: u32,
        height: u32,
        stride: u32,
        origin: (u32, u32),
    ) -> Vec<u8> {
        let mut bytes = vec![0u8; HEADER_LEN + stride as usize * height as usize];
        bytes[0..4].copy_from_slice(&MAGIC.to_le_bytes());
        bytes[4..8].copy_from_slice(&1u32.to_le_bytes());
        bytes[0x20..0x24].copy_from_slice(&origin.0.to_le_bytes());
        bytes[0x24..0x28].copy_from_slice(&origin.1.to_le_bytes());
        bytes[0x28..0x2c].copy_from_slice(&width.to_le_bytes());
        bytes[0x2c..0x30].copy_from_slice(&height.to_le_bytes());
        bytes[0x30..0x34].copy_from_slice(&FORMAT_ARGB8888.to_le_bytes());
        bytes[0x34..0x38].copy_from_slice(&stride.to_le_bytes());
        let name = match kind {
            CacheKind::CompositionFrame => "x.ADBE ICV.F128659.AAAAAOABVgMA.aecache",
            CacheKind::LayerFrame => "x.ADBE LCV.F128659.AAAAAOABVgMA.aecache",
        };
        assert_eq!(cache_kind(name), Some(kind));
        bytes
    }

    #[test]
    fn decodes_complete_full_resolution_argb_frame_and_rejects_partial_caches() {
        let mut bytes = header(CacheKind::CompositionFrame, 2, 2, 12, (0, 0));
        // Pixel (0,0) ARGB = 0x10,0x20,0x30,0x40; pixel (1,0) = alpha 255, R 1, G 2, B 3.
        bytes[HEADER_LEN..HEADER_LEN + 8]
            .copy_from_slice(&[0x40, 0x10, 0x20, 0x30, 0xFF, 0x01, 0x02, 0x03]);
        // Second row starts at stride 12 (4 bytes of padding).
        bytes[HEADER_LEN + 12..HEADER_LEN + 16].copy_from_slice(&[0x80, 0x09, 0x08, 0x07]);
        // Trailing allocation padding is ignored.
        bytes.extend_from_slice(&[0xAA; 64]);
        let name = "frame.ADBE ICV.F128659.AAAAAOABVgMA.aecache";
        let frame = decode_composition_frame(&bytes, name, 2, 2).unwrap();
        assert_eq!(frame.get_pixel(0, 0).0, [0x10, 0x20, 0x30, 0x40]);
        assert_eq!(frame.get_pixel(1, 0).0, [0x01, 0x02, 0x03, 0xFF]);
        assert_eq!(frame.get_pixel(0, 1).0, [0x09, 0x08, 0x07, 0x80]);

        assert!(decode_composition_frame(&bytes, name, 4, 4).is_err());
        let layer = "frame.ADBE LCV.F128659.AAAAAOABVgMA.aecache";
        assert!(decode_composition_frame(&bytes, layer, 2, 2).is_err());
        let part = "frame.ADBE ICV.F128659.AAAAAOABVgMA.aecache";
        let mut moved = header(CacheKind::CompositionFrame, 2, 2, 8, (1, 0));
        moved[HEADER_LEN..HEADER_LEN + 8].copy_from_slice(&bytes[HEADER_LEN..HEADER_LEN + 8]);
        assert!(decode_composition_frame(&moved, part, 2, 2).is_err());
        let half = header(CacheKind::CompositionFrame, 2, 2, 8, (0, 0));
        let reason = reject_reason(part, &parse_header(&half).unwrap(), 4, 4).unwrap();
        assert!(reason.contains("half"), "{reason}");
    }

    fn write_cache_file(
        directory: &Path,
        name: &str,
        kind: CacheKind,
        width: u32,
        height: u32,
        rgba: [u8; 4],
        origin: (u32, u32),
    ) -> String {
        let stride = width * 4;
        let mut bytes = header(kind, width, height, stride, origin);
        for y in 0..height {
            for x in 0..width {
                let at = HEADER_LEN + (y * stride + x * 4) as usize;
                bytes[at..at + 4].copy_from_slice(&[rgba[3], rgba[0], rgba[1], rgba[2]]);
            }
        }
        std::fs::write(directory.join(name), bytes).unwrap();
        name.to_string()
    }

    #[test]
    fn resolver_conditionally_uses_project_or_configured_full_resolution_frames() {
        let directory =
            std::env::temp_dir().join(format!("osbtk-adobe-cache-{}", std::process::id()));
        let _ = std::fs::remove_dir_all(&directory);
        std::fs::create_dir_all(&directory).unwrap();
        let frame_name = write_cache_file(
            &directory,
            "frame.ADBE ICV.F128659.AAAAAOABVgMA.aecache",
            CacheKind::CompositionFrame,
            2,
            2,
            [10, 20, 30, 255],
            (0, 0),
        );
        let comp = AeItem {
            id: 7,
            name: "Main".to_string(),
            width: 2,
            height: 2,
            ..Default::default()
        };
        let mut notes = Vec::new();
        // No project cache data and no configured directories: never scans a cache.
        let mut disabled = AdobeCacheResolver::new(
            &AeProject::default(),
            &AeStoryboardOptions::default(),
            &mut notes,
        );
        assert!(disabled.frames_for(&comp, &mut notes).is_empty());

        // Project-stored cache data selects the full-resolution complete frame.
        let project = AeProject {
            adobe_cache: Some(AeAdobeCache {
                directory: Some(directory.to_string_lossy().to_string()),
                frames: vec![AeAdobeCacheFrame {
                    composition: Some("Main".to_string()),
                    time: Some(250.0),
                    file: frame_name.clone(),
                    width: Some(2),
                    height: Some(2),
                }],
            }),
            ..Default::default()
        };
        let mut notes = Vec::new();
        let mut resolver =
            AdobeCacheResolver::new(&project, &AeStoryboardOptions::default(), &mut notes);
        let frames = resolver.frames_for(&comp, &mut notes);
        assert_eq!(frames.len(), 1);
        assert_eq!(frames[0].0, 250.0);
        assert_eq!(frames[0].1.get_pixel(0, 0).0, [10, 20, 30, 255]);

        // A configured Adobe cache directory works without project cache data.
        let options = AeStoryboardOptions {
            adobe_disk_cache_directory: Some(directory.to_string_lossy().to_string()),
            ..Default::default()
        };
        let mut notes = Vec::new();
        let mut resolver = AdobeCacheResolver::new(&AeProject::default(), &options, &mut notes);
        let frames = resolver.frames_for(&comp, &mut notes);
        assert_eq!(frames.len(), 1);
        assert_eq!(frames[0].0, 0.0);
        assert_eq!(frames[0].1.get_pixel(1, 1).0, [10, 20, 30, 255]);

        // Half-res ICV and LCV frames are rejected; a new configured directory is created.
        let invalid = directory.join("invalid");
        std::fs::create_dir_all(&invalid).unwrap();
        write_cache_file(
            &invalid,
            "half.ADBE ICV.F128659.AAAAAOABVgMA.aecache",
            CacheKind::CompositionFrame,
            1,
            1,
            [1, 2, 3, 255],
            (0, 0),
        );
        write_cache_file(
            &invalid,
            "layer.ADBE LCV.F128659.AAAAAOABVgMA.aecache",
            CacheKind::LayerFrame,
            2,
            2,
            [1, 2, 3, 255],
            (0, 0),
        );
        let options = AeStoryboardOptions {
            adobe_disk_cache_directory: Some(invalid.to_string_lossy().to_string()),
            ..Default::default()
        };
        let mut notes = Vec::new();
        let mut resolver = AdobeCacheResolver::new(&AeProject::default(), &options, &mut notes);
        assert!(resolver.frames_for(&comp, &mut notes).is_empty());
        assert!(notes
            .iter()
            .any(|note| note.contains("non-full-resolution")));
        let missing = directory.join("created/missing");
        let options = AeStoryboardOptions {
            adobe_disk_cache_directory: Some(missing.to_string_lossy().to_string()),
            ..Default::default()
        };
        let _ = AdobeCacheResolver::new(&AeProject::default(), &options, &mut notes);
        assert!(missing.is_dir());
        let _ = std::fs::remove_dir_all(&directory);
    }
}
