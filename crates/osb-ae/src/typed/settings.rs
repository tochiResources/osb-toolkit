//! Project settings, working space and After Effects versions.

use std::fmt;

use super::bytes::be_u32;
use super::footage::{base64_decode, icc_description, json_string};
use super::node::Root;

/// The time display style.
#[derive(Debug, Clone, Copy, PartialEq, Eq)]
pub enum TimeDisplay {
    Timecode,
    Frames,
    FeetFrames { frames_per_foot: u8 },
}

/// The working colour space.
#[derive(Debug, Clone, PartialEq, Eq)]
pub enum WorkingSpace {
    None,
    Profile(String),
}

/// Decoded project settings.
#[derive(Debug, Clone, PartialEq, Eq)]
pub struct ProjectSettings {
    pub bits_per_channel: Option<u8>,
    pub working_space: Option<WorkingSpace>,
    pub working_gamma_24: Option<bool>,
    pub linearize: bool,
    pub blend_linear: bool,
    pub scene_compensation: Option<bool>,
    pub time_display: Option<TimeDisplay>,
    pub frame_start: Option<u8>,
    pub expression_engine: Option<String>,
}

impl ProjectSettings {
    pub fn read(file: &crate::AepFile) -> ProjectSettings {
        Self::of(Root::of_file(file))
    }

    pub fn read_index(index: &crate::TreeIndex<'_>) -> ProjectSettings {
        Self::of(Root::of_index(index))
    }

    pub fn of<'f, 'a: 'f>(file: Root<'f, 'a>) -> ProjectSettings {
        let nhed = file.chunk(b"nhed").and_then(|node| node.bytes());
        let byte = |index: usize| nhed.and_then(|bytes| bytes.get(index).copied());
        let bits_per_channel = byte(15).and_then(|value| match value {
            0 => Some(8),
            1 => Some(16),
            2 => Some(32),
            _ => None,
        });
        let time_display = match (byte(8), byte(11), byte(13)) {
            (Some(0), _, _) => Some(TimeDisplay::Timecode),
            (Some(1), Some(0), _) => Some(TimeDisplay::Frames),
            (Some(1), Some(1), Some(frames)) => Some(TimeDisplay::FeetFrames {
                frames_per_foot: frames,
            }),
            _ => None,
        };
        let frame_start = byte(14).and_then(|value| match value {
            2 => Some(0),
            1 => Some(1),
            _ => None,
        });
        let flag = |id: &[u8; 4]| {
            file.chunk(id)
                .and_then(|node| node.bytes())
                .and_then(|bytes| bytes.first().copied())
                == Some(1)
        };
        let working_gamma_24 = file
            .chunk(b"dwga")
            .and_then(|node| node.bytes())
            .and_then(|bytes| bytes.get(..4))
            .map(|bytes| bytes != [0, 0, 0, 0]);
        let scene_compensation = file
            .chunk(b"acer")
            .and_then(|node| node.bytes())
            .and_then(|bytes| bytes.first().copied())
            .map(|value| value != 0);
        let expression_engine = file
            .list(b"ExEn")
            .and_then(|list| list.children().next())
            .map(|node| node.text());
        ProjectSettings {
            bits_per_channel,
            working_space: working_space(file),
            working_gamma_24,
            linearize: flag(b"lnrp"),
            blend_linear: flag(b"lnrb"),
            scene_compensation,
            time_display,
            frame_start,
            expression_engine,
        }
    }
}

fn working_space<'f, 'a: 'f>(file: Root<'f, 'a>) -> Option<WorkingSpace> {
    let mut chunks = file.chunks();
    while let Some(chunk) = chunks.next() {
        if !chunk.is(b"PwCs") {
            continue;
        }
        let json = chunks.next().filter(|node| node.is(b"Utf8"))?.bytes()?;
        let trimmed: Vec<u8> = json
            .iter()
            .copied()
            .filter(|byte| !byte.is_ascii_whitespace() && *byte != 0)
            .collect();
        if trimmed == b"{}" {
            return Some(WorkingSpace::None);
        }
        let name = json_string(json, "colorProfileName").or_else(|| {
            json_string(json, "colorProfileData")
                .and_then(|data| base64_decode(&data))
                .and_then(|icc| icc_description(&icc))
        });
        return name.map(WorkingSpace::Profile);
    }
    None
}

/// An After Effects version packed in `head` / `svap`.
#[derive(Debug, Clone, Copy, PartialEq, Eq)]
pub struct AeVersion {
    pub major: u8,
    pub minor: u8,
    pub bugfix: u8,
    pub stage: u8,
    pub build: u8,
    pub raw: u32,
}

impl AeVersion {
    pub fn from_word(raw: u32) -> Option<Self> {
        if raw == 0 || raw == u32::MAX {
            return None;
        }
        let [b0, b1, b2, b3] = raw.to_be_bytes();
        let major = ((b0 & 0x03) << 3) | ((b1 >> 3) & 0x07);
        if major == 0 {
            return None;
        }
        Some(AeVersion {
            major,
            minor: ((b1 & 0x07) << 1) | (b2 >> 7),
            bugfix: (b2 >> 3) & 0x0f,
            stage: b2 & 0x07,
            build: b3,
            raw,
        })
    }

    pub fn text(&self) -> String {
        self.to_string()
    }
}

impl fmt::Display for AeVersion {
    fn fmt(&self, formatter: &mut fmt::Formatter<'_>) -> fmt::Result {
        write!(
            formatter,
            "{}.{}.{}x{}",
            self.major, self.minor, self.bugfix, self.build
        )
    }
}

impl crate::AepFile {
    /// The version the file is written for (`head` bytes 4..8).
    pub fn file_version(&self) -> Option<AeVersion> {
        Root::of_file(self).file_version()
    }

    /// The version of After Effects that wrote the file (`svap` bytes 0..4).
    pub fn saved_by_version(&self) -> Option<AeVersion> {
        Root::of_file(self).saved_by_version()
    }
}

impl crate::TreeIndex<'_> {
    pub fn file_version(&self) -> Option<AeVersion> {
        Root::of_index(self).file_version()
    }

    pub fn saved_by_version(&self) -> Option<AeVersion> {
        Root::of_index(self).saved_by_version()
    }
}

impl<'f, 'a: 'f> Root<'f, 'a> {
    pub fn file_version(self) -> Option<AeVersion> {
        AeVersion::from_word(be_u32(self.chunk(b"head")?.bytes()?, 4)?)
    }

    pub fn saved_by_version(self) -> Option<AeVersion> {
        AeVersion::from_word(be_u32(self.chunk(b"svap")?.bytes()?, 0)?)
    }
}
