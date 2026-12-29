//! Arbitrary-data effect parameters (Hue/Saturation, Levels, Curves, Mesh Warp, EXtractoR, Cryptomatte).

use super::bytes::{be_f32, be_i32, be_u16, be_u32};
use super::effects::Effect;
use super::node::Node;

fn name_is(body: &[u8], name: &str) -> bool {
    let end = body
        .iter()
        .position(|byte| *byte == 0)
        .unwrap_or(body.len());
    body.get(..end) == Some(name.as_bytes())
}

impl<'f, 'a: 'f> Effect<'f, 'a> {
    /// The `aRbp` arbitrary data stored after a parameter value record.
    pub fn arbitrary_data(&self, match_name: &str) -> Option<&'f [u8]> {
        let values = self.chunk().child_list(b"tdgp")?;
        let mut children = values.children();
        children.find(|child| {
            child.is(b"tdmn")
                && child
                    .bytes()
                    .is_some_and(|bytes| name_is(bytes, match_name))
        })?;
        let mut next = children.take(3);
        let _record = next.next().filter(|child| child.is_list(b"tdbs"))?;
        next.find(|child| child.is_list(b"aRbs"))
            .and_then(|list| list.child(b"aRbp"))
            .and_then(Node::bytes)
    }
}

/// Hue/Saturation's data (180 bytes).
#[derive(Debug, Clone, Copy, PartialEq, Eq)]
pub struct HueSaturationData {
    pub master: [i32; 3],
    pub ranges: [([i32; 4], [i32; 3]); 6],
}

impl HueSaturationData {
    pub const DEFAULT_RANGES: [[i32; 4]; 6] = [
        [315, 345, 15, 45],
        [15, 45, 75, 105],
        [75, 105, 135, 165],
        [135, 165, 195, 225],
        [195, 225, 255, 285],
        [255, 285, 315, 345],
    ];

    pub fn parse(data: &[u8]) -> Option<Self> {
        if data.len() != 180 {
            return None;
        }
        let value = |at: usize| be_i32(data, at);
        let master = [value(0)?, value(4)?, value(8)?];
        let mut ranges = [([0; 4], [0; 3]); 6];
        for (index, range) in ranges.iter_mut().enumerate() {
            let base = 12usize.checked_add(index.checked_mul(28)?)?;
            range.0 = [
                value(base)?,
                value(base + 4)?,
                value(base + 8)?,
                value(base + 12)?,
            ];
            range.1 = [value(base + 16)?, value(base + 20)?, value(base + 24)?];
        }
        Some(HueSaturationData { master, ranges })
    }

    pub fn ranges_are_default(&self) -> bool {
        self.ranges
            .iter()
            .zip(Self::DEFAULT_RANGES)
            .all(|((points, hsl), default)| *points == default && *hsl == [0, 0, 0])
    }
}

/// Levels' data (108 bytes).
#[derive(Debug, Clone, Copy, PartialEq)]
pub struct LevelsData {
    pub header: [u32; 2],
    /// RGB, Red, Green, Blue, Alpha: input black, input white, gamma, output black, output white.
    pub channels: [[f32; 5]; 5],
}

impl LevelsData {
    pub const DEFAULT_CHANNEL: [f32; 5] = [0.0, 1.0, 1.0, 0.0, 1.0];

    pub fn parse(data: &[u8]) -> Option<Self> {
        if data.len() != 108 {
            return None;
        }
        let header = [be_u32(data, 0)?, be_u32(data, 4)?];
        let mut channels = [[0.0; 5]; 5];
        for (index, channel) in channels.iter_mut().enumerate() {
            let base = 8usize.checked_add(index.checked_mul(20)?)?;
            for (slot, value) in channel.iter_mut().enumerate() {
                *value = be_f32(data, base.checked_add(slot.checked_mul(4)?)?)?;
            }
        }
        Some(LevelsData { header, channels })
    }
}

/// The identity curve points.
pub const CURVE_IDENTITY: [(u8, u8); 2] = [(0, 0), (255, 255)];

/// Curves' data (1644 bytes).
#[derive(Debug, Clone, PartialEq, Eq)]
pub struct CurvesData {
    /// RGB, Red, Green, Blue, Alpha: the stored (input, output) points.
    pub curves: [Vec<(u8, u8)>; 5],
}

impl CurvesData {
    pub const SIZE: usize = 1644;
    const POINTS: usize = 1284;

    pub fn parse(data: &[u8]) -> Option<Self> {
        if data.len() != Self::SIZE {
            return None;
        }
        let mut curves: [Vec<(u8, u8)>; 5] = Default::default();
        for (curve, points) in curves.iter_mut().enumerate() {
            let base = Self::POINTS.checked_add(curve.checked_mul(72)?)?;
            let count = usize::try_from(be_u32(data, base.checked_add(64)?)?).ok()?;
            if count > 16 {
                return None;
            }
            for index in 0..count {
                let at = base.checked_add(index.checked_mul(4)?)?;
                let x = u8::try_from(be_u16(data, at)?).ok()?;
                let y = u8::try_from(be_u16(data, at.checked_add(2)?)?).ok()?;
                points.push((x, y));
            }
        }
        Some(CurvesData { curves })
    }

    pub fn is_default(&self) -> bool {
        self.curves
            .iter()
            .all(|curve| curve.as_slice() == CURVE_IDENTITY)
    }
}

/// Natural cubic spline lookup table of a curve.
pub fn curve_lut(points: &[(u8, u8)]) -> Option<[u8; 256]> {
    let n = points.len();
    if n < 2 || !points.windows(2).all(|pair| pair[0].0 < pair[1].0) {
        return None;
    }
    let xs: Vec<f64> = points.iter().map(|point| f64::from(point.0)).collect();
    let ys: Vec<f64> = points.iter().map(|point| f64::from(point.1)).collect();
    let x = |index: usize| xs.get(index).copied().unwrap_or(0.0);
    let y = |index: usize| ys.get(index).copied().unwrap_or(0.0);
    let h = |index: usize| (x(index + 1) - x(index)).max(1.0);
    let slope = |index: usize| (y(index + 1) - y(index)) / h(index);
    let mut m = vec![0.0f64; n];
    let k = n - 2;
    if k > 0 {
        let mut diag: Vec<f64> = (0..k).map(|i| 2.0 * (h(i) + h(i + 1))).collect();
        let upper: Vec<f64> = (0..k).map(|i| h(i + 1)).collect();
        let mut rhs: Vec<f64> = (0..k).map(|i| 6.0 * (slope(i + 1) - slope(i))).collect();
        for i in 1..k {
            let (Some(&dp), Some(&up), Some(&rp)) =
                (diag.get(i - 1), upper.get(i - 1), rhs.get(i - 1))
            else {
                return None;
            };
            let weight = h(i) / dp;
            if let (Some(d), Some(r)) = (diag.get_mut(i), rhs.get_mut(i)) {
                *d -= weight * up;
                *r -= weight * rp;
            }
        }
        for i in (0..k).rev() {
            let next = m.get(i + 2).copied().unwrap_or(0.0);
            let (Some(&r), Some(&u), Some(&d)) = (rhs.get(i), upper.get(i), diag.get(i)) else {
                return None;
            };
            if let Some(slot) = m.get_mut(i + 1) {
                *slot = (r - u * next) / d;
            }
        }
    }
    let mut lut = [0u8; 256];
    for (xi, slot) in lut.iter_mut().enumerate() {
        let xf = xi as f64;
        let value = if xf <= x(0) {
            y(0)
        } else if xf >= x(n - 1) {
            y(n - 1)
        } else {
            let i = (0..n - 1)
                .find(|&index| xf >= x(index) && xf <= x(index + 1))
                .unwrap_or(0);
            let hh = h(i);
            let (a, b) = ((x(i + 1) - xf) / hh, (xf - x(i)) / hh);
            let (mi, mj) = (
                m.get(i).copied().unwrap_or(0.0),
                m.get(i + 1).copied().unwrap_or(0.0),
            );
            a * y(i) + b * y(i + 1) + ((a * a * a - a) * mi + (b * b * b - b) * mj) * hh * hh / 6.0
        };
        *slot = (value + 0.5).floor().clamp(0.0, 255.0) as u8;
    }
    Some(lut)
}

/// Mesh Warp's data.
#[derive(Debug, Clone, PartialEq)]
pub struct MeshData {
    pub columns: u32,
    pub rows: u32,
    /// Bytes 8..20 as stored.
    pub tail: [u8; 12],
    /// Per vertex: position, top, right, bottom, left.
    pub vertices: Vec<[[f32; 2]; 5]>,
}

impl MeshData {
    pub fn parse(data: &[u8]) -> Option<Self> {
        let (r1, c1) = (be_u32(data, 0)?, be_u32(data, 4)?);
        if !(2..=32).contains(&c1) || !(2..=32).contains(&r1) {
            return None;
        }
        let count = usize::try_from(c1.checked_mul(r1)?).ok()?;
        if data.len() != 20usize.checked_add(count.checked_mul(40)?)? {
            return None;
        }
        let mut tail = [0u8; 12];
        tail.copy_from_slice(data.get(8..20)?);
        let mut vertices = Vec::with_capacity(count);
        for vertex in 0..count {
            let base = 20 + 40 * vertex;
            let mut record = [[0.0f32; 2]; 5];
            for (slot, point) in record.iter_mut().enumerate() {
                *point = [
                    be_f32(data, base + 8 * slot)?,
                    be_f32(data, base + 8 * slot + 4)?,
                ];
            }
            vertices.push(record);
        }
        Some(MeshData {
            columns: c1 - 1,
            rows: r1 - 1,
            tail,
            vertices,
        })
    }
}

/// EXtractoR's channel info.
#[derive(Debug, Clone, PartialEq, Eq)]
pub struct ExtractorChannels {
    pub channels: [(u32, String); 4],
}

impl ExtractorChannels {
    pub const LEN: usize = 688;
    const RECORD: usize = 164;

    pub fn parse(data: &[u8]) -> Option<Self> {
        if data.len() != Self::LEN || data.get(..4)? != 1u32.to_le_bytes() {
            return None;
        }
        let mut channels: [(u32, String); 4] = Default::default();
        for (index, slot) in channels.iter_mut().enumerate() {
            let at = 32usize.checked_add(index.checked_mul(Self::RECORD)?)?;
            let record = data.get(at..at.checked_add(Self::RECORD)?)?;
            let kind = u32::from(*record.first()?);
            let name = record.get(35..)?;
            let end = name.iter().position(|byte| *byte == 0)?;
            let name = std::str::from_utf8(name.get(..end)?).ok()?;
            *slot = (kind, name.to_string());
        }
        Some(ExtractorChannels { channels })
    }

    pub fn is_default(&self) -> bool {
        let want = [(1, "R"), (1, "G"), (1, "B"), (2, "(copy)")];
        self.channels
            .iter()
            .zip(want)
            .all(|((kind, name), (want_kind, want_name))| *kind == want_kind && name == want_name)
    }
}

/// IDentifier's channel name.
pub fn identifier_channel_type(data: &[u8]) -> Option<&str> {
    let rest = data.get(19..)?;
    let end = rest.iter().position(|byte| *byte == 0)?;
    std::str::from_utf8(rest.get(..end)?).ok()
}

/// Cryptomatte settings.
#[derive(Debug, Clone, PartialEq, Eq, Default)]
pub struct CryptomatteData {
    pub layer: String,
    pub selection: String,
}

impl CryptomatteData {
    pub fn parse(data: &[u8]) -> Option<Self> {
        if data.get(..4)? != b"cry1" {
            return None;
        }
        let text = |bytes: &[u8]| -> Option<String> {
            let end = bytes
                .iter()
                .position(|byte| *byte == 0)
                .unwrap_or(bytes.len());
            String::from_utf8(bytes.get(..end)?.to_vec()).ok()
        };
        let layer = text(data.get(32..96)?)?;
        let len = usize::try_from(u32::from_le_bytes(data.get(104..108)?.try_into().ok()?)).ok()?;
        if *data.get(112)? != 0 {
            return None;
        }
        let selection = if len == 0 {
            String::new()
        } else {
            let bytes = data.get(113..113usize.checked_add(len)?)?;
            let (last, text_bytes) = bytes.split_last()?;
            if *last != 0 || text_bytes.contains(&0) {
                return None;
            }
            text(bytes)?
        };
        Some(CryptomatteData { layer, selection })
    }
}
