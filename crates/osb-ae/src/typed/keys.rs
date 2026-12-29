//! Keyframe records, property flags and expressions in the typed view.

use super::bytes::{be_f64, be_u16, be_u32, doubles, text};
use super::node::Node;
use super::project::Property;

/// A keyframe interpolation type (a byte of the record header).
#[derive(Debug, Clone, Copy, PartialEq, Eq)]
pub enum Interpolation {
    /// `1`
    Linear,
    /// `2`
    Bezier,
    /// `3`
    Hold,
    /// Any other value.
    Other(u8),
}

impl Interpolation {
    fn from_byte(byte: u8) -> Self {
        match byte {
            1 => Self::Linear,
            2 => Self::Bezier,
            3 => Self::Hold,
            other => Self::Other(other),
        }
    }
}

/// What a keyframe record is, judged by the property header and record size.
#[derive(Debug, Clone, Copy, PartialEq, Eq)]
pub enum KeyframeKind {
    /// The plain template (`8 + 40 n` bytes).
    Plain { components: usize },
    /// The spatial template (`56 + 24 n` bytes).
    Spatial { components: usize },
    /// A 64-byte mask path key.
    MaskPath,
    /// A 16-byte marker key.
    Marker,
    /// Any other record size.
    Other(usize),
}

/// The temporal ease of a key side.
#[derive(Debug, Clone, Copy, PartialEq)]
pub struct KeyEase {
    pub in_speed: f64,
    pub in_influence: f64,
    pub out_speed: f64,
    pub out_influence: f64,
}

/// The decoded fields of a spatial keyframe record.
#[derive(Debug, Clone, PartialEq)]
pub struct SpatialKey {
    pub auto_bezier_flag: u32,
    pub segment_length: f64,
    pub ease: [f64; 4],
    pub value: Vec<f64>,
    pub in_tangent: Vec<f64>,
    pub out_tangent: Vec<f64>,
}

fn ease_at(data: &[u8], at: usize) -> Option<KeyEase> {
    Some(KeyEase {
        in_speed: be_f64(data, at)?,
        in_influence: be_f64(data, at.checked_add(8)?)?,
        out_speed: be_f64(data, at.checked_add(16)?)?,
        out_influence: be_f64(data, at.checked_add(24)?)?,
    })
}

/// One keyframe record.
#[derive(Debug, Clone, Copy)]
pub struct Keyframe<'f> {
    pub(crate) record: &'f [u8],
    pub(crate) layout: Option<KeyLayout>,
}

impl<'f> Keyframe<'f> {
    /// The whole record.
    pub fn raw(&self) -> &'f [u8] {
        self.record
    }

    /// The time in layer time units.
    pub fn time_units(&self) -> Option<i32> {
        be_u32(self.record, 0).map(|u| i32::from_be_bytes(u.to_be_bytes()))
    }

    /// The time in seconds for this property time scale.
    pub fn seconds(&self, time_scale: u32) -> Option<f64> {
        if time_scale == 0 {
            return None;
        }
        Some(f64::from(self.time_units()?) / f64::from(time_scale))
    }

    /// The record kind.
    pub fn kind(&self) -> KeyframeKind {
        let len = self.record.len();
        if let Some(layout) = self.layout {
            let n = usize::from(layout.components);
            if n > 0 {
                if layout.spatial && len == 56 + 24 * n {
                    return KeyframeKind::Spatial { components: n };
                }
                if !layout.spatial && len == 8 + 40 * n {
                    return KeyframeKind::Plain { components: n };
                }
            }
        }
        match (len, self.layout) {
            (64, _) => KeyframeKind::MaskPath,
            (16, _) => KeyframeKind::Marker,
            (48, None) => KeyframeKind::Plain { components: 1 },
            (128, None) => KeyframeKind::Spatial { components: 3 },
            (other, _) => KeyframeKind::Other(other),
        }
    }

    pub fn interpolation_in(&self) -> Option<Interpolation> {
        self.record.get(4).copied().map(Interpolation::from_byte)
    }

    pub fn interpolation_out(&self) -> Option<Interpolation> {
        self.record.get(5).copied().map(Interpolation::from_byte)
    }

    pub fn flags(&self) -> Option<u16> {
        be_u16(self.record, 6)
    }

    pub fn label(&self) -> Option<u8> {
        u8::try_from((self.flags()? >> 6) & 0x0f).ok()
    }

    pub fn is_roving(&self) -> Option<bool> {
        Some(self.flags()? & 0x0020 != 0)
    }

    pub fn components(&self) -> Option<usize> {
        match self.kind() {
            KeyframeKind::Plain { components } | KeyframeKind::Spatial { components } => {
                Some(components)
            }
            _ => None,
        }
    }

    pub fn value(&self) -> Option<Vec<f64>> {
        match self.kind() {
            KeyframeKind::Plain { components } => doubles(self.record, 8, components),
            KeyframeKind::Spatial { components } => doubles(self.record, 56, components),
            _ => None,
        }
    }

    pub fn scalar_value(&self) -> Option<f64> {
        match self.kind() {
            KeyframeKind::Plain { components: 1 } => be_f64(self.record, 8),
            _ => None,
        }
    }

    /// The ease of a one-component or spatial record.
    pub fn ease(&self) -> Option<KeyEase> {
        match self.kind() {
            KeyframeKind::Plain { components: 1 } => ease_at(self.record, 16),
            KeyframeKind::Spatial { .. } | KeyframeKind::MaskPath => ease_at(self.record, 24),
            _ => None,
        }
    }

    /// The ease of component `component` (type-major blocks for plain records).
    pub fn ease_component(&self, component: usize) -> Option<KeyEase> {
        match self.kind() {
            KeyframeKind::Plain { components } if component < components => {
                let block = components.checked_mul(8)?;
                let first = block.checked_add(8)?;
                let at = |k: usize| {
                    first
                        .checked_add(block.checked_mul(k)?)?
                        .checked_add(component.checked_mul(8)?)
                };
                Some(KeyEase {
                    in_speed: be_f64(self.record, at(0)?)?,
                    in_influence: be_f64(self.record, at(1)?)?,
                    out_speed: be_f64(self.record, at(2)?)?,
                    out_influence: be_f64(self.record, at(3)?)?,
                })
            }
            KeyframeKind::Spatial { .. } if component == 0 => ease_at(self.record, 24),
            _ => None,
        }
    }

    pub fn ease_components(&self) -> Option<Vec<KeyEase>> {
        let n = match self.kind() {
            KeyframeKind::Plain { components } => components,
            KeyframeKind::Spatial { .. } => 1,
            _ => return None,
        };
        (0..n).map(|index| self.ease_component(index)).collect()
    }

    pub fn spatial(&self) -> Option<SpatialKey> {
        let KeyframeKind::Spatial { components } = self.kind() else {
            return None;
        };
        let span = components.checked_mul(8)?;
        let ease = ease_at(self.record, 24)?;
        Some(SpatialKey {
            auto_bezier_flag: be_u32(self.record, 8)?,
            segment_length: be_f64(self.record, 16)?,
            ease: [
                ease.in_speed,
                ease.in_influence,
                ease.out_speed,
                ease.out_influence,
            ],
            value: doubles(self.record, 56, components)?,
            in_tangent: doubles(self.record, 56 + span, components)?,
            out_tangent: doubles(self.record, 56 + span * 2, components)?,
        })
    }
}

/// The header `lhd3` of a `LIST list`.
#[derive(Debug, Clone, Copy, PartialEq, Eq)]
pub struct ListHeader {
    pub magic: u32,
    pub count: u32,
    pub record_size: u32,
    pub words: [u32; 13],
}

impl ListHeader {
    pub fn parse(body: &[u8]) -> Option<Self> {
        if body.len() != 52 {
            return None;
        }
        let mut words = [0u32; 13];
        for (index, word) in words.iter_mut().enumerate() {
            *word = be_u32(body, index * 4)?;
        }
        Some(ListHeader {
            magic: words[0],
            count: words[2],
            record_size: words[4],
            words,
        })
    }
}

/// The property header's keyframe record layout.
#[derive(Debug, Clone, Copy, PartialEq, Eq)]
pub struct KeyLayout {
    pub components: u8,
    pub spatial: bool,
}

/// A `LIST list`: `lhd3` and `ldat`.
#[derive(Debug, Clone, Copy)]
pub struct KeyList<'f> {
    pub header: ListHeader,
    pub(crate) ldat: &'f [u8],
    pub(crate) layout: Option<KeyLayout>,
}

impl<'f> KeyList<'f> {
    pub fn from_chunk<'a: 'f>(chunk: Node<'f, 'a>) -> Option<Self> {
        if !chunk.is_list(b"list") {
            return None;
        }
        let header = ListHeader::parse(chunk.child(b"lhd3")?.bytes()?)?;
        let ldat = chunk.child(b"ldat").and_then(Node::bytes).unwrap_or(&[]);
        let expected = usize::try_from(header.count)
            .ok()?
            .checked_mul(usize::try_from(header.record_size).ok()?)?;
        (ldat.len() == expected).then_some(KeyList {
            header,
            ldat,
            layout: None,
        })
    }

    pub fn len(&self) -> usize {
        self.records().count()
    }

    pub fn is_empty(&self) -> bool {
        self.ldat.is_empty()
    }

    pub fn layout(&self) -> Option<KeyLayout> {
        self.layout
    }

    /// The raw records as byte slices.
    pub fn records(&self) -> impl Iterator<Item = &'f [u8]> {
        let size = usize::try_from(self.header.record_size).unwrap_or(0);
        self.ldat.chunks_exact(size.max(1))
    }

    /// The records as [`Keyframe`] values.
    pub fn keyframes(&self) -> impl Iterator<Item = Keyframe<'f>> {
        let layout = self.layout;
        self.records()
            .map(move |record| Keyframe { record, layout })
    }
}

/// The expression-related bytes of `tdb4`.
#[derive(Debug, Clone, Copy, PartialEq, Eq)]
pub struct ExpressionFlags {
    pub byte_76: u8,
    pub byte_77: u8,
    pub byte_119: u8,
    pub byte_120: u8,
}

impl ExpressionFlags {
    pub fn disabled(&self) -> bool {
        self.byte_119 == 1
    }
}

impl<'f, 'a: 'f> Property<'f, 'a> {
    pub fn time_scale(&self) -> Option<u32> {
        be_u32(self.header()?, 12)
    }

    pub fn flags(&self) -> Option<u32> {
        be_u32(self.chunk.child(b"tdsb")?.bytes()?, 0)
    }

    pub fn expression(&self) -> Option<String> {
        self.chunk.child(b"Utf8").and_then(Node::bytes).map(text)
    }

    pub fn expression_flags(&self) -> Option<ExpressionFlags> {
        let header = self.header()?;
        Some(ExpressionFlags {
            byte_76: *header.get(76)?,
            byte_77: *header.get(77)?,
            byte_119: *header.get(119)?,
            byte_120: *header.get(120)?,
        })
    }

    pub fn expression_enabled(&self) -> Option<bool> {
        let flags = self.expression_flags()?;
        if flags.byte_120 != 1 || self.expression().is_none() {
            return None;
        }
        Some(!flags.disabled())
    }

    pub fn first_key_value(&self) -> Option<Vec<f64>> {
        self.keys()?.keyframes().next()?.value()
    }
}
