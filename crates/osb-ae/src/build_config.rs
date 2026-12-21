//! Project configuration, rational timebase snapping and ICC v4 profiles.

use crate::error::{AeError, AeResult};
use crate::tree::Chunk;
use crate::typed::AeVersion;

use crate::build_text_effects::EffectDefinition;

use crate::build_chunks::*;

#[derive(Debug, Clone, Copy, PartialEq, Eq)]
pub struct Timebase {
    pub timescale: u32,
    pub frame_duration: u32,
}

impl Timebase {
    /// Snap a frame rate to After Effects' common NTSC/whole rates or a
    /// bounded-denominator rational.
    pub fn from_frame_rate(fps: f64) -> AeResult<Self> {
        if !fps.is_finite() || fps <= 0.0 || fps > 1000.0 {
            return Err(AeError::Malformed(format!("invalid frame rate {fps}")));
        }
        for whole in [24u32, 30, 48, 60, 120] {
            let ntsc = f64::from(whole) * 1000.0 / 1001.0;
            if (fps - ntsc).abs() < 0.005 {
                return Ok(Timebase {
                    timescale: whole * 1000,
                    frame_duration: 1001,
                });
            }
            if (fps - f64::from(whole)).abs() < 1e-6 {
                return Ok(Timebase {
                    timescale: whole,
                    frame_duration: 1,
                });
            }
        }
        // Continued-fraction approximation with a bounded denominator.
        let mut best = (1u32, 1u32);
        let mut best_error = f64::INFINITY;
        for den in 1..=10_000u32 {
            let num = (fps * f64::from(den)).round() as u32;
            if num == 0 {
                continue;
            }
            let error = (fps - f64::from(num) / f64::from(den)).abs();
            if error < best_error {
                best = (num, den);
                best_error = error;
                if error < 1e-9 {
                    break;
                }
            }
        }
        Ok(Timebase {
            timescale: best.0,
            frame_duration: best.1,
        })
    }

    /// The frame rate as a floating-point number.
    pub fn frame_rate(&self) -> f64 {
        if self.frame_duration == 0 {
            0.0
        } else {
            f64::from(self.timescale) / f64::from(self.frame_duration)
        }
    }

    /// Snap a time in milliseconds to the nearest timebase unit.
    pub fn units(&self, ms: f64) -> i32 {
        (ms / 1000.0 * f64::from(self.timescale))
            .round()
            .clamp(f64::from(i32::MIN), f64::from(i32::MAX)) as i32
    }

    /// Snap a time in milliseconds to whole frames on this timebase.
    pub fn snap_ms(&self, ms: f64) -> f64 {
        let frames = (ms / 1000.0 * self.frame_rate()).round();
        if self.frame_rate() == 0.0 {
            ms
        } else {
            frames / self.frame_rate() * 1000.0
        }
    }

    pub(crate) fn paired_rational(&self, ms: f64) -> (i32, u32) {
        let units = self.units(ms);
        (units, self.timescale.max(1))
    }
}

/// The working colour space written into `PwCs`.
#[derive(Debug, Clone, Copy, PartialEq, Eq, Default)]
pub enum IccProfile {
    /// No explicit working profile (`{}`).
    None,
    /// Authored sRGB IEC61966-2.1 profile.
    #[default]
    Srgb,
    /// Authored Rec.709 profile.
    Rec709,
}

impl IccProfile {
    /// The profile description encoded in the `desc` tag.
    pub fn description(self) -> Option<&'static str> {
        match self {
            Self::None => None,
            Self::Srgb => Some("sRGB IEC61966-2.1"),
            Self::Rec709 => Some("Rec.709"),
        }
    }

    /// Authored ICC v4 profile bytes, for [`Self::Srgb`] and [`Self::Rec709`].
    pub fn bytes(self) -> Option<Vec<u8>> {
        self.description().map(icc_profile_v4)
    }

    /// The two chunks (`PwCs` + `Utf8`) describing this working space.
    pub fn chunks(self) -> Vec<Chunk> {
        let json = match (self.description(), self.bytes()) {
            (Some(name), Some(bytes)) => format!(
                "{{\"colorProfileName\":\"{name}\",\"colorProfileData\":\"{}\"}}",
                base64_encode(&bytes)
            ),
            _ => "{}".to_string(),
        };
        vec![data(b"PwCs", Vec::new()), data(b"Utf8", json.into_bytes())]
    }
}

/// Project-level settings for [`DocumentBuilder`].
#[derive(Debug, Clone)]
pub struct ProjectConfig {
    pub version: AeVersion,
    pub bit_depth: u8,
    pub expression_engine: String,
    pub working_space: IccProfile,
    pub time_display: crate::typed::TimeDisplay,
    pub frame_start: u8,
    pub linearize: bool,
    pub blend_linear: bool,
    pub scene_compensation: bool,
    pub working_gamma_24: bool,
    pub effect_definitions: Vec<EffectDefinition>,
    pub xmp: Option<Vec<u8>>,
}

impl Default for ProjectConfig {
    fn default() -> Self {
        ProjectConfig {
            version: AeVersion {
                major: 25,
                minor: 0,
                bugfix: 0,
                stage: 0,
                build: 0,
                raw: 0,
            },
            bit_depth: 8,
            expression_engine: "javascript-1.0".to_string(),
            working_space: IccProfile::Srgb,
            time_display: crate::typed::TimeDisplay::Timecode,
            frame_start: 0,
            linearize: false,
            blend_linear: false,
            scene_compensation: false,
            working_gamma_24: true,
            effect_definitions: Vec::new(),
            xmp: None,
        }
    }
}

pub(crate) fn version_word(version: AeVersion) -> u32 {
    let major = version.major & 0x1f;
    let minor = version.minor & 0x0f;
    let b0 = (major >> 3) & 0x03;
    let b1 = ((major & 0x07) << 3) | ((minor >> 1) & 0x07);
    let b2 = ((minor & 0x01) << 7) | ((version.bugfix & 0x0f) << 3) | (version.stage & 0x07);
    u32::from_be_bytes([b0, b1, b2, version.build])
}

pub(crate) fn nhed_bytes(config: &ProjectConfig) -> AeResult<Vec<u8>> {
    let mut nhed = vec![0u8; 16];
    nhed[15] = match config.bit_depth {
        8 => 0,
        16 => 1,
        32 => 2,
        other => {
            return Err(AeError::Malformed(format!(
                "unsupported bit depth {other} (expected 8, 16 or 32)"
            )))
        }
    };
    match config.time_display {
        crate::typed::TimeDisplay::Timecode => {
            nhed[8] = 0;
        }
        crate::typed::TimeDisplay::Frames => {
            nhed[8] = 1;
            nhed[11] = 0;
        }
        crate::typed::TimeDisplay::FeetFrames { frames_per_foot } => {
            nhed[8] = 1;
            nhed[11] = 1;
            nhed[13] = frames_per_foot;
        }
    }
    nhed[14] = if config.frame_start == 1 { 1 } else { 2 };
    Ok(nhed)
}

fn icc_profile_v4(description: &str) -> Vec<u8> {
    fn tag(signature: &[u8; 4], offset: u32, length: u32) -> Vec<u8> {
        let mut out = signature.to_vec();
        out.extend_from_slice(&offset.to_be_bytes());
        out.extend_from_slice(&length.to_be_bytes());
        out
    }
    fn xyz(x: f64, y: f64, z: f64) -> Vec<u8> {
        let mut out = b"XYZ ".to_vec();
        out.extend_from_slice(&[0u8; 4]);
        for value in [x, y, z] {
            out.extend_from_slice(&((value * 65536.0).round() as i32).to_be_bytes());
        }
        out
    }
    fn curve() -> Vec<u8> {
        let mut out = b"curv".to_vec();
        out.extend_from_slice(&[0u8; 4]);
        out.extend_from_slice(&1u32.to_be_bytes());
        out.extend_from_slice(&0x0002_3333u32.to_be_bytes());
        out
    }
    let mut tags: Vec<(&[u8; 4], Vec<u8>)> = Vec::new();
    let mut desc = b"desc".to_vec();
    desc.extend_from_slice(&[0u8; 4]);
    let desc_bytes = description.as_bytes();
    let ascii_len = desc_bytes.len() + 1;
    desc.extend_from_slice(&(ascii_len as u32).to_be_bytes());
    desc.extend_from_slice(desc_bytes);
    desc.push(0);
    desc.extend_from_slice(&[0u8; 12]);
    tags.push((b"desc", desc));
    tags.push((b"cprt", {
        let mut copyright = b"text".to_vec();
        copyright.extend_from_slice(&[0u8; 4]);
        copyright.extend_from_slice(b"No copyright, use freely\0");
        copyright
    }));
    tags.push((b"wtpt", xyz(0.96420288, 1.0, 0.82490540)));
    tags.push((b"rXYZ", xyz(0.436066, 0.222488, 0.013916)));
    tags.push((b"gXYZ", xyz(0.385147, 0.716873, 0.097076)));
    tags.push((b"bXYZ", xyz(0.143066, 0.060608, 0.714096)));
    tags.push((b"rTRC", curve()));
    tags.push((b"gTRC", curve()));
    tags.push((b"bTRC", curve()));
    let table_size = 4 + 12 * tags.len();
    let data_offset = 128 + table_size;
    let mut offset = data_offset;
    let mut table = Vec::with_capacity(table_size);
    table.extend_from_slice(&(tags.len() as u32).to_be_bytes());
    for (signature, bytes) in &tags {
        table.extend_from_slice(&tag(signature, offset as u32, bytes.len() as u32));
        offset += bytes.len();
    }
    let mut out = vec![0u8; 128];
    out.extend_from_slice(&table);
    for (_, bytes) in tags {
        out.extend_from_slice(&bytes);
    }
    let size = out.len() as u32;
    out[0..4].copy_from_slice(&size.to_be_bytes());
    out[4..8].copy_from_slice(b"ADBE");
    out[8..12].copy_from_slice(&0x0430_0000u32.to_be_bytes());
    out[12..16].copy_from_slice(b"mntr");
    out[16..20].copy_from_slice(b"RGB ");
    out[20..24].copy_from_slice(b"XYZ ");
    out[24..36].copy_from_slice(&[0x07, 0xe9, 0, 12, 0, 20, 0, 12, 0, 20, 0, 12]);
    out[36..40].copy_from_slice(b"acsp");
    out[40..44].copy_from_slice(b"MSFT");
    out[68..80].copy_from_slice(&[0, 0, 0xf6, 0xd6, 0, 1, 0, 0, 0, 0, 0xd3, 0x2d]);
    out[80..84].copy_from_slice(b"ADBE");
    out
}

fn base64_encode(bytes: &[u8]) -> String {
    const TABLE: &[u8; 64] = b"ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz0123456789+/";
    let mut out = String::with_capacity(bytes.len().div_ceil(3) * 4);
    for chunk in bytes.chunks(3) {
        let b0 = u32::from(chunk[0]);
        let b1 = u32::from(chunk.get(1).copied().unwrap_or(0));
        let b2 = u32::from(chunk.get(2).copied().unwrap_or(0));
        let value = (b0 << 16) | (b1 << 8) | b2;
        out.push(TABLE[((value >> 18) & 63) as usize] as char);
        out.push(TABLE[((value >> 12) & 63) as usize] as char);
        out.push(if chunk.len() > 1 {
            TABLE[((value >> 6) & 63) as usize] as char
        } else {
            '='
        });
        out.push(if chunk.len() > 2 {
            TABLE[(value & 63) as usize] as char
        } else {
            '='
        });
    }
    out
}
