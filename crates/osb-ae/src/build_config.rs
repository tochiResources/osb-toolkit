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

    /// After Effects' internal composition timebase and timebase units per
    /// frame for this frame rate (see `frame_grid` in the format notes).
    pub fn frame_grid(&self) -> (u32, u32) {
        let fps = self.frame_rate();
        let p = (fps * 1000.0 + 0.5).floor().max(1.0) as i128;
        let mut q = 1000i128;
        let mut a = p;
        let mut b = q;
        while b != 0 {
            let r = a % b;
            a = b;
            b = r;
        }
        if a > 0 {
            q /= a;
            let p = p / a;
            return frame_grid_ratio(p, q);
        }
        frame_grid_ratio(p, q)
    }

    /// The composition's internal ticks per second.
    pub fn internal_timebase(&self) -> u32 {
        self.frame_grid().0
    }

    /// A time in milliseconds in the composition's internal ticks.
    pub fn tick_units(&self, ms: f64) -> i32 {
        (ms / 1000.0 * f64::from(self.internal_timebase()))
            .round()
            .clamp(f64::from(i32::MIN), f64::from(i32::MAX)) as i32
    }
}

fn frame_grid_ratio(p: i128, q: i128) -> (u32, u32) {
    if p <= 0 || q <= 0 {
        return (30_720, 1024);
    }
    let mut upf = q;
    while p * upf * 2 < 40_000 * q {
        upf *= 2;
    }
    while p * upf > 115_200 * q && upf > 1 {
        upf /= 2;
    }
    let internal = (p * upf) / q;
    (internal.max(1) as u32, upf.max(1) as u32)
}

/// The working colour space written into `PwCs`.
#[derive(Debug, Clone, Copy, PartialEq, Eq, Default)]
pub enum IccProfile {
    /// No explicit working profile (`{}`).
    None,
    /// Authored sRGB IEC61966-2.1 profile.
    Srgb,
    /// Authored Rec.709 profile.
    Rec709,
    /// Authored Rec.709 Gamma 2.4 profile, the Adobe color managed engine's
    /// working space (written as its `baseColorProfile`).
    #[default]
    Rec709Gamma24,
}

impl IccProfile {
    /// The profile description encoded in the `desc` tag.
    pub fn description(self) -> Option<&'static str> {
        match self {
            Self::None => None,
            Self::Srgb => Some("sRGB IEC61966-2.1"),
            Self::Rec709 => Some("Rec.709"),
            Self::Rec709Gamma24 => Some("Rec.709 Gamma 2.4"),
        }
    }

    /// The transfer curve gamma of the authored profile.
    fn gamma(self) -> f64 {
        match self {
            Self::Rec709Gamma24 => 2.4,
            _ => 2.2,
        }
    }

    /// Authored ICC v4 profile bytes, for [`Self::Srgb`] and [`Self::Rec709`].
    pub fn bytes(self) -> Option<Vec<u8>> {
        let gamma = self.gamma();
        self.description()
            .map(|description| icc_profile_v4(description, gamma))
    }

    /// The two chunks (`PwCs` + `Utf8`) describing this working space.
    pub fn chunks(self) -> Vec<Chunk> {
        let json = match (self.description(), self.bytes()) {
            // The Adobe color managed engine names its working space by the
            // profile itself, as After Effects writes it.
            (Some(_), Some(bytes)) if self == Self::Rec709Gamma24 => format!(
                "{{\"baseColorProfile\":{{\"colorProfileData\":\"{}\"}},\"baseProfileType\":2}}",
                base64_encode(&bytes)
            ),
            (Some(name), Some(bytes)) => format!(
                "{{\"colorProfileName\":\"{name}\",\"colorProfileData\":\"{}\"}}",
                base64_encode(&bytes)
            ),
            _ => "{}".to_string(),
        };
        vec![data(b"PwCs", vec![1]), data(b"Utf8", json.into_bytes())]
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
            working_space: IccProfile::Rec709Gamma24,
            time_display: crate::typed::TimeDisplay::Timecode,
            frame_start: 0,
            // Linearized working space, as After Effects saves it: `lnrp`
            // only (1.0-gamma blending follows from it, no `lnrb`).
            linearize: true,
            blend_linear: false,
            scene_compensation: true,
            working_gamma_24: true,
            effect_definitions: Vec::new(),
            xmp: None,
        }
    }
}

/// The file-format `(version, minor)` pair stamp for an AE major version.
fn format_version_pair(major: u8) -> (u8, u8) {
    match major {
        15 => (92, 14),
        16 => (93, 5),
        17 => (93, 22),
        18 => (93, 29),
        22 => (93, 43),
        23 => (94, 9),
        24 => (95, 6),
        25 => (96, 9),
        _ => (97, 2),
    }
}

pub(crate) fn version_word(version: AeVersion) -> u32 {
    let major = u32::from(version.major);
    let minor = u32::from(version.minor);
    let bugfix = u32::from(version.bugfix);
    let build = u32::from(version.build);
    // Bits 10 and 9 are reserved=1 and release (non-beta), which AE writes
    // for every saved project; `AeVersion::stage` reflects those bits when
    // parsed from an existing file, not a selector of the stamped version.
    ((major / 8) & 0x1f) << 26
        | (12 & 0x0f) << 22
        | ((major % 8) & 0x07) << 19
        | (minor & 0x0f) << 15
        | (bugfix & 0x0f) << 11
        | 0x0000_0600
        | (build & 0xff)
}

/// The 20-byte `head` chunk body.
pub(crate) fn head_bytes(config: &ProjectConfig, next_item_id: u32) -> Vec<u8> {
    let (file_format_version, minor) = format_version_pair(config.version.major);
    let mut head = vec![0u8; 20];
    head[1] = file_format_version;
    head[3] = minor;
    head[4..8].copy_from_slice(&version_word(config.version).to_be_bytes());
    head[8] = 0x80;
    head[12..16].copy_from_slice(&next_item_id.max(1).to_be_bytes());
    head[16..20].copy_from_slice(&1u32.to_be_bytes());
    head
}

/// The 4-byte `svap` save-application marker.
pub(crate) fn svap_bytes(config: &ProjectConfig) -> Vec<u8> {
    vec![0x0f, 0x10, 0x06, config.version.build]
}

/// The 32-byte `nhed` settings-snapshot body.
pub(crate) fn nhed_bytes(config: &ProjectConfig) -> AeResult<Vec<u8>> {
    let mut nhed = vec![0u8; 32];
    nhed[7] = 5;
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
    nhed[9] = 1;
    nhed[10] = 1;
    nhed[12] = 30;
    nhed[13] = 0x10;
    nhed[14] = if config.frame_start == 1 { 1 } else { 2 };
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
    Ok(nhed)
}

/// The 40-byte `nnhd` display-settings body.
pub(crate) fn nnhd_bytes(config: &ProjectConfig) -> AeResult<Vec<u8>> {
    let mut nnhd = vec![0u8; 40];
    nnhd[7] = 5;
    nnhd[9] = 1;
    nnhd[10] = 1;
    nnhd[14] = 0;
    nnhd[15] = 30;
    nnhd[16] = 0;
    nnhd[17] = 0;
    nnhd[18] = 0;
    nnhd[19] = 0x10;
    nnhd[20] = if config.frame_start == 1 { 1 } else { 2 };
    nnhd[24] = match config.bit_depth {
        8 => 0,
        16 => 1,
        32 => 2,
        other => {
            return Err(AeError::Malformed(format!(
                "unsupported bit depth {other} (expected 8, 16 or 32)"
            )))
        }
    };
    if config.version.major >= 26 {
        nnhd[26..28].copy_from_slice(&65001u16.to_be_bytes());
    } else {
        nnhd[26..28].copy_from_slice(&1252u16.to_be_bytes());
    }
    match config.time_display {
        crate::typed::TimeDisplay::Timecode => {
            nnhd[8] = 0;
        }
        crate::typed::TimeDisplay::Frames => {
            nnhd[8] = 1;
            nnhd[11] = 0;
        }
        crate::typed::TimeDisplay::FeetFrames { frames_per_foot } => {
            nnhd[8] = 1;
            nnhd[11] = 1;
            if frames_per_foot != 0 {
                nnhd[13] = frames_per_foot;
            }
        }
    }
    Ok(nnhd)
}

fn icc_profile_v4(description: &str, gamma: f64) -> Vec<u8> {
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
    // Gamma 2.2 keeps the authored `curv`; other gammas use a pure-power
    // `para` curve (function type 0, s15Fixed16 gamma) as Adobe's
    // Rec.709 Gamma 2.4 profile does.
    let curve = || {
        if (gamma - 2.2).abs() < f64::EPSILON {
            let mut out = b"curv".to_vec();
            out.extend_from_slice(&[0u8; 4]);
            out.extend_from_slice(&1u32.to_be_bytes());
            out.extend_from_slice(&0x0002_3333u32.to_be_bytes());
            return out;
        }
        let mut out = b"para".to_vec();
        out.extend_from_slice(&[0u8; 4]);
        out.extend_from_slice(&[0u8; 4]);
        out.extend_from_slice(&((gamma * 65536.0).round() as i32).to_be_bytes());
        out
    };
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
