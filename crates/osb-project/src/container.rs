//! The project archive container.
//!
//! `MAGIC | u32 LE index length | index JSON | payload`, gzipped. The payload is
//! the concatenated file bytes; the index maps each entry to its offset and size.
//! `.aeosb` project archives use this format.

use std::io::{Read, Write};

use serde::{Deserialize, Serialize};
use utoipa::ToSchema;

use crate::{ProjectError, ProjectResult};

/// The archive magic: `AEOSB` and format version 1.
pub const MAGIC: [u8; 6] = [0x41, 0x45, 0x4f, 0x53, 0x42, 0x01];
const HEADER_LENGTH: usize = MAGIC.len() + 4;

/// A file inside an archive.
#[derive(Debug, Clone, PartialEq, Default, Serialize, Deserialize, ToSchema)]
#[serde(rename_all = "camelCase")]
pub struct ArchiveEntry {
    /// The relative path inside the archive (forward slashes).
    pub path: String,
    /// The file bytes.
    #[serde(with = "osb_core::binary")]
    pub bytes: Vec<u8>,
}

/// An archive entry's path and size.
#[derive(Debug, Clone, PartialEq, Default, Serialize, Deserialize, ToSchema)]
#[serde(rename_all = "camelCase")]
pub struct ArchiveEntryInfo {
    /// The relative path inside the archive.
    pub path: String,
    /// The size in bytes.
    pub size: usize,
}

#[derive(Debug, Serialize, Deserialize)]
struct IndexEntry {
    path: String,
    offset: usize,
    size: usize,
}

/// Normalize a relative path: forward slashes, no leading `./`, no repeated `/`.
pub fn normalize_path(value: &str) -> String {
    osb_runtime::assets::manifest::normalize_relative_path(value)
}

/// Whether a path is relative and stays inside its root (no `..`, no drive or
/// leading separator).
pub fn is_safe_relative_path(value: &str) -> bool {
    if value.is_empty() || value.starts_with(['/', '\\']) {
        return false;
    }
    let bytes = value.as_bytes();
    if bytes.len() >= 2 && bytes[1] == b':' && bytes[0].is_ascii_alphabetic() {
        return false;
    }
    !value.split(['/', '\\']).any(|segment| segment == "..")
}

/// The uncompressed container bytes of `entries`.
pub fn build(entries: &[ArchiveEntry]) -> Vec<u8> {
    let mut out = Vec::new();
    write_container(&mut out, entries).expect("writing to memory cannot fail");
    out
}

/// Write the container of `entries` (header, index, payload) to `out`.
fn write_container<W: Write>(out: &mut W, entries: &[ArchiveEntry]) -> std::io::Result<()> {
    let mut index = Vec::with_capacity(entries.len());
    let mut offset = 0;
    let total = entries.len();
    let tracking = osb_core::progress::active();
    osb_core::progress::report("pack", 0.0, Some(total as f64));
    for entry in entries {
        if tracking {
            osb_core::progress::report_with_message(
                "pack",
                (index.len() + 1) as f64,
                Some(total as f64),
                Some(format!("entry {}", normalize_path(&entry.path))),
            );
        }
        index.push(IndexEntry {
            path: normalize_path(&entry.path),
            offset,
            size: entry.bytes.len(),
        });
        offset += entry.bytes.len();
    }
    osb_core::progress::report("pack", total as f64, Some(total as f64));
    let index = serde_json::to_vec(&index).expect("the index serializes");
    out.write_all(&MAGIC)?;
    out.write_all(&(index.len() as u32).to_le_bytes())?;
    out.write_all(&index)?;
    for entry in entries {
        out.write_all(&entry.bytes)?;
    }
    Ok(())
}

fn read_index(container: &[u8]) -> ProjectResult<(Vec<IndexEntry>, usize)> {
    if container.len() < HEADER_LENGTH || container[..MAGIC.len()] != MAGIC {
        return Err(ProjectError::InvalidArchive("bad magic".into()));
    }
    let mut length = [0u8; 4];
    length.copy_from_slice(&container[MAGIC.len()..HEADER_LENGTH]);
    let payload_start = HEADER_LENGTH + u32::from_le_bytes(length) as usize;
    if payload_start > container.len() {
        return Err(ProjectError::InvalidArchive(
            "the index exceeds the container".into(),
        ));
    }
    let index = serde_json::from_slice(&container[HEADER_LENGTH..payload_start])
        .map_err(|error| ProjectError::InvalidArchive(error.to_string()))?;
    Ok((index, payload_start))
}

/// Gzip `entries` into an archive at compression `level` (0-9, default 6).
pub fn pack(entries: &[ArchiveEntry], level: Option<u32>) -> ProjectResult<Vec<u8>> {
    let mut encoder = flate2::write::GzEncoder::new(
        Vec::new(),
        flate2::Compression::new(level.unwrap_or(6).min(9)),
    );
    // Stream the container into the encoder: no uncompressed copy of every
    // entry is held next to the entries and the archive.
    write_container(&mut encoder, entries)?;
    Ok(encoder.finish()?)
}

fn gunzip(bytes: &[u8]) -> ProjectResult<Vec<u8>> {
    let mut out = Vec::new();
    flate2::read::GzDecoder::new(bytes)
        .read_to_end(&mut out)
        .map_err(|error| ProjectError::InvalidArchive(error.to_string()))?;
    Ok(out)
}

/// Unpack a gzipped archive. Unsafe paths and out-of-range entries are errors.
pub fn unpack(bytes: &[u8]) -> ProjectResult<Vec<ArchiveEntry>> {
    let container = gunzip(bytes)?;
    let (index, payload_start) = read_index(&container)?;
    let total = index.len();
    let tracking = osb_core::progress::active();
    osb_core::progress::report("unpack", 0.0, Some(total as f64));
    let mut out = Vec::with_capacity(total);
    for (index_number, entry) in index.into_iter().enumerate() {
        if !is_safe_relative_path(&entry.path) {
            return Err(ProjectError::InvalidArchive(format!(
                "unsafe path `{}`",
                entry.path
            )));
        }
        let start = payload_start + entry.offset;
        let end = start + entry.size;
        if end > container.len() {
            return Err(ProjectError::InvalidArchive(format!(
                "entry `{}` exceeds the payload",
                entry.path
            )));
        }
        if tracking {
            osb_core::progress::report_with_message(
                "unpack",
                (index_number + 1) as f64,
                Some(total as f64),
                Some(format!("entry {}", entry.path)),
            );
        }
        out.push(ArchiveEntry {
            path: entry.path,
            bytes: container[start..end].to_vec(),
        });
    }
    Ok(out)
}

/// List a gzipped archive's entries.
pub fn list(bytes: &[u8]) -> ProjectResult<Vec<ArchiveEntryInfo>> {
    let (index, _) = read_index(&gunzip(bytes)?)?;
    Ok(index
        .into_iter()
        .map(|entry| ArchiveEntryInfo {
            path: entry.path,
            size: entry.size,
        })
        .collect())
}

#[cfg(test)]
mod tests {
    use super::*;

    fn entry(path: &str, bytes: &[u8]) -> ArchiveEntry {
        ArchiveEntry {
            path: path.into(),
            bytes: bytes.to_vec(),
        }
    }

    #[test]
    fn round_trips_entries() {
        let entries = vec![
            entry("osbp.yaml", b"project_name: x\n"),
            entry("assets\\a.png", &[1, 2, 3]),
        ];
        let packed = pack(&entries, None).unwrap();
        let unpacked = unpack(&packed).unwrap();
        assert_eq!(unpacked[0], entries[0]);
        assert_eq!(unpacked[1].path, "assets/a.png");
        assert_eq!(unpacked[1].bytes, [1, 2, 3]);
        let listed = list(&packed).unwrap();
        assert_eq!(
            listed[1],
            ArchiveEntryInfo {
                path: "assets/a.png".into(),
                size: 3
            }
        );
    }

    #[test]
    fn writes_the_archive_header() {
        let raw = build(&[entry("a", b"xy")]);
        assert_eq!(&raw[..6], b"AEOSB\x01");
        let index_length = u32::from_le_bytes([raw[6], raw[7], raw[8], raw[9]]) as usize;
        assert_eq!(
            &raw[10..10 + index_length],
            br#"[{"path":"a","offset":0,"size":2}]"#
        );
        assert_eq!(&raw[10 + index_length..], b"xy");
    }

    #[test]
    fn rejects_bad_archives_and_unsafe_paths() {
        assert!(unpack(b"nope").is_err());
        let unsafe_entries = [entry("../evil", b"x")];
        let packed = pack(&unsafe_entries, Some(1)).unwrap();
        assert!(unpack(&packed).is_err());
        assert!(!is_safe_relative_path("C:/x"));
        assert!(!is_safe_relative_path("/x"));
        assert!(is_safe_relative_path("assets/x.png"));
    }
}
