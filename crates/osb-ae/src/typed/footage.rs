//! Footage items, Photoshop layers, sequences, aliases and JSON/ICC helpers.

use super::bytes::{be_f32, be_f64, be_i32, be_u32, cstr, le_u16, le_u32, text, until_nul};
use super::header::Rational;
use super::node::Node;
use super::project::{Item, ItemKind, Layer, Project};

/// Footage data of an item (`LIST Pin ` with `sspc`, `opti`, `Als2`/`Alas`).
#[derive(Debug, Clone, PartialEq)]
pub struct Footage {
    pub file_type: String,
    pub width: u32,
    pub height: u32,
    pub name: Option<String>,
    pub is_solid: bool,
    pub solid_argb: Option<[f32; 4]>,
    pub path: Option<String>,
    pub duration: Option<Rational>,
    pub native_frame_rate: u32,
    /// Fractional native frame-rate part (1/65536 units).
    pub native_frame_fraction: u16,
    pub bits_per_pixel: u32,
    pub file_size: u32,
    pub audio_sample_rate: Option<f64>,
    pub is_sequence: bool,
    pub psd_layer: Option<PsdLayer>,
}

impl Footage {
    pub fn solid_rgb(&self) -> Option<[f32; 3]> {
        let [_, r, g, b] = self.solid_argb?;
        Some([r, g, b])
    }

    /// Native frame rate including the fractional `sspc` part.
    pub fn frame_rate(&self) -> f64 {
        f64::from(self.native_frame_rate) + f64::from(self.native_frame_fraction) / 65536.0
    }
}

/// A Photoshop layer shown by a footage item.
#[derive(Debug, Clone, PartialEq, Eq)]
pub struct PsdLayer {
    pub index: u32,
    pub name: String,
    pub bounds: [i32; 4],
    pub document: [u32; 2],
}

const MAX_NAME: usize = 1024;

impl PsdLayer {
    pub(crate) fn read(opti: &[u8]) -> Option<Self> {
        if opti.get(..4) != Some(&b"8BPS"[..]) {
            return None;
        }
        let index = u32::try_from(be_i32(opti, 14)?).ok()?;
        let le_i32 =
            |at: usize| le_u32(opti, at).map(|value| i32::from_le_bytes(value.to_le_bytes()));
        let name = opti
            .get(344..)
            .map(|bytes| text(until_nul(bytes.get(..MAX_NAME).unwrap_or(bytes))))
            .unwrap_or_default();
        Some(PsdLayer {
            index,
            name,
            bounds: [le_i32(78)?, le_i32(82)?, le_i32(86)?, le_i32(90)?],
            document: [le_u32(opti, 32).unwrap_or(0), le_u32(opti, 36).unwrap_or(0)],
        })
    }

    pub fn size(&self) -> Option<(u32, u32)> {
        let [top, left, bottom, right] = self.bounds;
        let width = u32::try_from(i64::from(right) - i64::from(left))
            .ok()
            .filter(|w| *w > 0)?;
        let height = u32::try_from(i64::from(bottom) - i64::from(top))
            .ok()
            .filter(|h| *h > 0)?;
        Some((width, height))
    }

    pub fn document_is(&self, size: (u32, u32)) -> bool {
        let [a, b] = self.document;
        a > 0 && b > 0 && ((a, b) == size || (b, a) == size)
    }
}

pub(crate) fn json_bool(json: &[u8], key: &str) -> Option<bool> {
    let needle = format!("\"{key}\":");
    let at = json
        .windows(needle.len())
        .position(|window| window == needle.as_bytes())?;
    let rest = json.get(at + needle.len()..)?;
    if rest.starts_with(b"true") {
        Some(true)
    } else if rest.starts_with(b"false") {
        Some(false)
    } else {
        None
    }
}

pub(crate) fn json_string(json: &[u8], key: &str) -> Option<String> {
    let needle = format!("\"{key}\"");
    let needle = needle.as_bytes();
    let mut from = 0usize;
    loop {
        let at = from
            + json
                .get(from..)?
                .windows(needle.len())
                .position(|w| w == needle)?;
        let after = at + needle.len();
        if let Some(value) = json_string_at(json, after) {
            return Some(value);
        }
        from = at + 1;
    }
}

fn json_string_at(json: &[u8], mut index: usize) -> Option<String> {
    let skip_ws = |index: &mut usize| {
        while json
            .get(*index)
            .is_some_and(|byte| byte.is_ascii_whitespace())
        {
            *index = index.saturating_add(1);
        }
    };
    skip_ws(&mut index);
    if json.get(index) != Some(&b':') {
        return None;
    }
    index += 1;
    skip_ws(&mut index);
    if json.get(index) != Some(&b'"') {
        return None;
    }
    index += 1;
    let mut out = Vec::new();
    loop {
        let ch = *json.get(index)?;
        index += 1;
        match ch {
            b'"' => return Some(text(&out)),
            b'\\' => {
                let escape = *json.get(index)?;
                index += 1;
                match escape {
                    b'n' => out.push(b'\n'),
                    b't' => out.push(b'\t'),
                    b'r' => out.push(b'\r'),
                    b'b' => out.push(8),
                    b'f' => out.push(12),
                    b'u' => {
                        let hex4 = |at: usize| {
                            json.get(at..at + 4)
                                .and_then(|h| std::str::from_utf8(h).ok())
                                .and_then(|h| u32::from_str_radix(h, 16).ok())
                        };
                        let mut code = hex4(index)?;
                        index += 4;
                        if (0xd800..0xdc00).contains(&code)
                            && json.get(index..index + 2) == Some(b"\\u")
                        {
                            if let Some(low) =
                                hex4(index + 2).filter(|low| (0xdc00..0xe000).contains(low))
                            {
                                code = 0x10000 + ((code - 0xd800) << 10) + (low - 0xdc00);
                                index += 6;
                            }
                        }
                        let ch = char::from_u32(code).unwrap_or('\u{fffd}');
                        let mut buffer = [0u8; 4];
                        out.extend_from_slice(ch.encode_utf8(&mut buffer).as_bytes());
                    }
                    other => out.push(other),
                }
            }
            other => out.push(other),
        }
    }
}

fn old_alias_path(alias: &[u8]) -> Option<String> {
    if alias.get(..4) != Some(&[0x01, 0x00, 0x00, 0x0d][..]) {
        return None;
    }
    let len = usize::from(le_u16(alias, 12)?);
    let path = alias.get(14..14 + len)?.strip_suffix(&[0])?;
    if path.contains(&0) {
        return None;
    }
    let path = text(path);
    let drive = |value: &str| matches!(value.as_bytes(), [d, b':', ..] if d.is_ascii_alphabetic());
    let path = match path.strip_prefix('\\') {
        Some(rest) if drive(rest) => rest.to_string(),
        _ => path,
    };
    (!path.is_empty()).then_some(path)
}

fn old_alias_is_sequence(alias: &[u8]) -> bool {
    alias.get(4..8) == Some(&[0xff, 0xff, 0xff, 0xfe])
}

/// The frame numbering of an image sequence item.
#[derive(Debug, Clone, PartialEq, Eq)]
pub struct SequenceInfo {
    pub prefix: String,
    pub suffix: String,
    pub start: u32,
    pub end: u32,
    pub digits: u32,
    pub files: Vec<String>,
}

impl SequenceInfo {
    pub fn file_name(&self, n: u32) -> String {
        let width = usize::try_from(self.digits.min(16)).unwrap_or(0);
        format!("{}{n:0width$}{}", self.prefix, self.suffix)
    }

    pub fn frame_count(&self) -> u32 {
        if self.files.is_empty() {
            self.end
                .checked_sub(self.start)
                .map_or(0, |d| d.saturating_add(1))
        } else {
            u32::try_from(self.files.len()).unwrap_or(u32::MAX)
        }
    }

    pub fn nth_file_name(&self, index: u32) -> Option<String> {
        if self.files.is_empty() {
            let n = self.start.checked_add(index).filter(|n| *n <= self.end)?;
            Some(self.file_name(n))
        } else {
            self.files.get(usize::try_from(index).ok()?).cloned()
        }
    }
}

impl<'f, 'a: 'f> Item<'f, 'a> {
    /// The footage data of a footage item.
    pub fn footage(&self) -> Option<Footage> {
        if self.kind()? != ItemKind::Footage {
            return None;
        }
        let pin = self.chunk.child_list(b"Pin ")?;
        let sspc = pin.child(b"sspc")?.bytes()?;
        let opti = pin.child(b"opti")?.bytes()?;
        let is_solid = opti.get(..4) == Some(&b"Soli"[..]);
        let (path, is_sequence) = if let Some(als2) = pin.child_list(b"Als2") {
            let alias = als2.child(b"alas").and_then(Node::bytes);
            (
                alias.and_then(|json| json_string(json, "fullpath")),
                alias
                    .and_then(|json| json_bool(json, "target_is_folder"))
                    .unwrap_or(false),
            )
        } else {
            let alias = pin
                .child_list(b"Alas")
                .and_then(|alas| alas.child(b"alas"))
                .and_then(Node::bytes);
            (
                alias.and_then(old_alias_path),
                alias.is_some_and(old_alias_is_sequence),
            )
        };
        let solid_argb = if is_solid {
            Some([
                be_f32(opti, 10)?,
                be_f32(opti, 14)?,
                be_f32(opti, 18)?,
                be_f32(opti, 22)?,
            ])
        } else {
            None
        };
        Some(Footage {
            file_type: cstr(sspc, 22, 4)?,
            width: be_u32(sspc, 30)?,
            height: be_u32(sspc, 34)?,
            name: cstr(opti, if is_solid { 26 } else { 58 }, 256).filter(|name| !name.is_empty()),
            is_solid,
            solid_argb,
            path,
            duration: be_u32(sspc, 38)
                .zip(be_u32(sspc, 42))
                .map(|(num, den)| Rational {
                    num: i64::from(num),
                    den: i64::from(den),
                }),
            native_frame_rate: be_u32(sspc, 56).unwrap_or(0),
            native_frame_fraction: super::bytes::be_u16(sspc, 60).unwrap_or(0),
            bits_per_pixel: super::bytes::be_u16(sspc, 62)
                .map(u32::from)
                .unwrap_or(0),
            file_size: be_u32(sspc, 208).unwrap_or(0),
            audio_sample_rate: be_f64(sspc, 160).filter(|rate| rate.is_finite() && *rate > 0.0),
            is_sequence,
            psd_layer: PsdLayer::read(opti),
        })
    }

    /// The name shown in the project panel.
    pub fn display_name(&self) -> Option<String> {
        self.name()
            .or_else(|| self.footage().and_then(|footage| footage.name))
    }

    /// The numbering of an image sequence item.
    pub fn sequence_info(&self) -> Option<SequenceInfo> {
        let footage = self.footage()?;
        if !footage.is_sequence {
            return None;
        }
        let pin = self.chunk.child_list(b"Pin ")?;
        let sspc = pin.child(b"sspc")?.bytes()?;
        let als2_index = pin.children().position(|node| node.is_list(b"Als2"));
        let alias_index =
            als2_index.or_else(|| pin.children().position(|node| node.is_list(b"Alas")))?;
        let naming = || {
            pin.children().skip(alias_index + 1).take_while(|node| {
                !node.is(b"opti") && !node.is_list(b"Als2") && !node.is_list(b"Alas")
            })
        };
        let start = be_u32(sspc, 172)?;
        let end = be_u32(sspc, 176)?;
        let digits = be_u32(sspc, 180)?;
        if let Some(list) = naming().find(|node| node.is_list(b"StVc")) {
            let count = list
                .child(b"StVS")
                .and_then(Node::bytes)
                .and_then(|bytes| le_u32(bytes, 0))
                .and_then(|value| usize::try_from(value).ok())?;
            let files: Vec<String> = list
                .children()
                .filter(|node| node.is(b"Utf8"))
                .filter_map(Node::bytes)
                .take(count)
                .map(text)
                .filter(|name| !name.is_empty())
                .collect();
            if files.is_empty()
                || files.iter().any(|name| {
                    name.contains(['/', '\\', ':'])
                        || name.chars().any(char::is_control)
                        || name == "."
                        || name == ".."
                })
            {
                return None;
            }
            return Some(SequenceInfo {
                prefix: String::new(),
                suffix: String::new(),
                start,
                end,
                digits,
                files,
            });
        }
        let affix = |id: &[u8; 4]| {
            (als2_index.is_none())
                .then(|| {
                    naming()
                        .find(|node| node.is(id))
                        .and_then(Node::bytes)
                        .map(|bytes| text(until_nul(bytes)))
                })
                .flatten()
        };
        let (prefix_old, suffix_old) = (affix(b"pfix"), affix(b"sfix"));
        if prefix_old.is_some() || suffix_old.is_some() {
            return Some(SequenceInfo {
                prefix: prefix_old.unwrap_or_default(),
                suffix: suffix_old.unwrap_or_default(),
                start,
                end,
                digits,
                files: Vec::new(),
            });
        }
        let names: Vec<String> = naming()
            .filter(|node| node.is(b"Utf8"))
            .filter_map(Node::bytes)
            .map(text)
            .take(2)
            .collect();
        let (prefix, suffix) = match names.as_slice() {
            [prefix, suffix] => (prefix.clone(), suffix.clone()),
            [one] => {
                let first = footage.name.as_deref();
                if first.is_some_and(|f| f.starts_with(one) && !f.ends_with(one)) {
                    (one.clone(), String::new())
                } else if first.is_some_and(|f| f.ends_with(one)) || one.starts_with('.') {
                    (String::new(), one.clone())
                } else {
                    return None;
                }
            }
            _ => return None,
        };
        Some(SequenceInfo {
            prefix,
            suffix,
            start,
            end,
            digits,
            files: Vec::new(),
        })
    }

    /// The conformed frame rate (`sspc` byte 146), when set.
    pub fn conform_frame_rate(&self) -> Option<u32> {
        let sspc = self.chunk.child_list(b"Pin ")?.child(b"sspc")?.bytes()?;
        be_u32(sspc, 146).filter(|rate| *rate > 0)
    }
}

impl<'f, 'a: 'f> Project<'f, 'a> {
    pub fn item_by_id(&self, id: u32) -> Option<Item<'f, 'a>> {
        self.all_items()
            .into_iter()
            .find(|item| item.id() == Some(id))
    }

    pub fn layer_source(&self, layer: &Layer<'f, 'a>) -> Option<Item<'f, 'a>> {
        self.item_by_id(layer.header()?.source_id?)
    }

    pub fn layer_source_size(&self, layer: &Layer<'f, 'a>) -> Option<(u32, u32)> {
        let source = self.layer_source(layer)?;
        match source.kind()? {
            ItemKind::Footage => source
                .footage()
                .map(|footage| (footage.width, footage.height)),
            ItemKind::Composition => source
                .comp()?
                .header()
                .map(|header| (u32::from(header.width), u32::from(header.height))),
            ItemKind::Folder | ItemKind::Other(_) => None,
        }
    }

    pub fn layer_anchor_px(
        &self,
        layer: &Layer<'f, 'a>,
    ) -> Option<super::values::Tracked<[f64; 3]>> {
        let (width, height) = self.layer_source_size(layer)?;
        let Some(super::project::PropNode::Group(group)) =
            layer.properties()?.get("ADBE Transform Group")
        else {
            return None;
        };
        let fraction = super::values::read(&group, "ADBE Anchor Point", [0.5, 0.5, 0.0], 1.0);
        let [x, y, z] = fraction.value;
        Some(super::values::Tracked {
            value: [x * f64::from(width), y * f64::from(height), z],
            source: fraction.source,
        })
    }
}

pub(crate) fn base64_decode(text: &str) -> Option<Vec<u8>> {
    let mut out = Vec::with_capacity(text.len() / 4 * 3);
    let (mut acc, mut bits) = (0u32, 0u32);
    for ch in text.bytes().filter(|ch| *ch != b'=') {
        let value = match ch {
            b'A'..=b'Z' => ch - b'A',
            b'a'..=b'z' => ch - b'a' + 26,
            b'0'..=b'9' => ch - b'0' + 52,
            b'+' => 62,
            b'/' => 63,
            _ => return None,
        };
        acc = (acc << 6 | u32::from(value)) & 0x00ff_ffff;
        bits += 6;
        if bits >= 8 {
            bits -= 8;
            out.push(((acc >> bits) & 0xff) as u8);
        }
    }
    Some(out)
}

pub(crate) fn icc_description(icc: &[u8]) -> Option<String> {
    let be32 = |at: usize| be_u32(icc, at);
    let count = be32(128)?;
    let tag = (0..count.min(1024)).find_map(|index| {
        let at = 132usize.checked_add(usize::try_from(index).ok()?.checked_mul(12)?)?;
        (icc.get(at..at.checked_add(4)?)? == b"desc").then_some(at)
    })?;
    let offset = usize::try_from(be32(tag.checked_add(4)?)?).ok()?;
    let length = usize::try_from(be32(tag.checked_add(8)?)?).ok()?;
    let body = icc.get(offset..offset.checked_add(length)?)?;
    let text = match body.get(..4)? {
        b"desc" => {
            let n = usize::try_from(be_u32(body, 8)?).ok()?;
            let ascii = body.get(12..12usize.checked_add(n)?)?;
            String::from_utf8_lossy(ascii.split(|byte| *byte == 0).next().unwrap_or_default())
                .into_owned()
        }
        b"mluc" => {
            let n = usize::try_from(be_u32(body, 20)?).ok()?;
            let at = usize::try_from(be_u32(body, 24)?).ok()?;
            let units: Vec<u16> = body
                .get(at..at.checked_add(n)?)?
                .as_chunks::<2>()
                .0
                .iter()
                .map(|pair| u16::from_be_bytes(*pair))
                .collect();
            String::from_utf16_lossy(&units)
        }
        _ => return None,
    };
    let text = text.trim_end_matches('\0').trim().to_owned();
    (!text.is_empty()).then_some(text)
}
