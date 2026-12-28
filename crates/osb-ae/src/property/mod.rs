//! Layer/composition property (parameter) parsing.
//!
//! Properties live in `tdgp`/`parT` groups and carry a match name, an optional
//! user label and a value type. Effects are the `ADBE Effect Parade` group, and
//! text layers carry an `ADBE Text Properties` group.

use std::collections::HashMap;

use crate::error::AeResult;
use crate::rifx::{trim_nul, Block, List};

/// A keyframe's interpolation type (the `AEGP_KeyInterp` values).
#[derive(Debug, Clone, Copy, PartialEq, Eq, Default)]
pub enum Interpolation {
    /// No interpolation recorded.
    #[default]
    Unknown,
    /// Linear interpolation.
    Linear,
    /// Bezier interpolation.
    Bezier,
    /// Hold (no interpolation).
    Hold,
}

impl Interpolation {
    fn from_u8(value: u8) -> Self {
        match value {
            1 => Self::Linear,
            2 => Self::Bezier,
            3 => Self::Hold,
            _ => Self::Unknown,
        }
    }

    /// The human-readable name.
    pub fn name(self) -> &'static str {
        match self {
            Self::Unknown => "Unknown",
            Self::Linear => "Linear",
            Self::Bezier => "Bezier",
            Self::Hold => "Hold",
        }
    }
}

/// A layer or composition marker parsed from an `ADBE Marker` property.
#[derive(Debug, Clone, PartialEq, Default)]
pub struct Marker {
    /// The marker time in composition seconds.
    pub time_seconds: f64,
    /// The marker comment.
    pub comment: String,
}

/// The basic fields of a text layer's `ADBE Text Document` value.
#[derive(Debug, Clone, PartialEq, Default)]
pub struct TextDocument {
    /// The text content.
    pub input: String,
    /// The applied font name, when present.
    pub font_name: Option<String>,
}

/// Per-dimension keyframe values. Streams have at most four dimensions (a
/// colour), so they stay inline: a project's million keyframes would otherwise
/// cost one heap allocation per field.
pub type Values = smallvec::SmallVec<[f64; 4]>;

/// One keyframe of an animated property stream.
///
/// The value and easing layout follows the py-aep `.aep` specification: numeric
/// streams carry per-dimension speeds and influences, spatial and colour streams
/// carry one temporal ease for the whole value plus spatial tangents.
#[derive(Debug, Clone, Default)]
pub struct Keyframe {
    /// The raw time in the stream's time units.
    pub time_units: i32,
    /// The time in seconds (`time_units / time_base`).
    pub time_seconds: f64,
    /// In-side interpolation.
    pub in_interpolation: Interpolation,
    /// Out-side interpolation.
    pub out_interpolation: Interpolation,
    /// The temporal-continuous flag.
    pub temporal_continuous: bool,
    /// The temporal auto-Bezier flag.
    pub temporal_auto_bezier: bool,
    /// The roving flag (spatial streams only).
    pub roving: bool,
    /// The keyframe label colour (0-16).
    pub label: u8,
    /// The spatial-continuous flag.
    pub spatial_continuous: bool,
    /// The spatial auto-Bezier flag.
    pub spatial_auto_bezier: bool,
    /// The value, one element per dimension.
    pub value: Values,
    /// In spatial tangent, as an offset from the value (spatial streams only).
    pub in_tangent: Values,
    /// Out spatial tangent, as an offset from the value (spatial streams only).
    pub out_tangent: Values,
    /// In temporal speed, per dimension (spatial streams: one value).
    pub in_speed: Values,
    /// In temporal influence, per dimension (a fraction).
    pub in_influence: Values,
    /// Out temporal speed, per dimension.
    pub out_speed: Values,
    /// Out temporal influence, per dimension.
    pub out_influence: Values,
    /// The arc length of the segment to the next keyframe.
    pub segment_length: f64,
}

/// The value data of a property stream: a static value or a keyframe list, plus
/// any expression.
#[derive(Debug, Clone, Default)]
pub struct Stream {
    /// Number of value dimensions (1-3, or 4 for a colour).
    pub dimensions: u16,
    /// Whether the stream is animated (holds keyframes rather than a `cdat`).
    pub animated: bool,
    /// A valueless stream (text, markers, paths, gradients, orientation).
    pub valueless: bool,
    /// The values form a spatial motion path (Position, Anchor Point, points).
    pub spatial: bool,
    /// Keyframe time units per second of the owning layer's time.
    pub time_base: u32,
    /// The static value, when the stream is not animated.
    pub static_value: Vec<f64>,
    /// The keyframes, when the stream is animated.
    pub keyframes: Vec<Keyframe>,
    /// The expression source, when the stream has one.
    pub expression: Option<String>,
    /// Whether the expression is enabled.
    pub expression_enabled: bool,
}

fn be_u16_at(data: &[u8], offset: usize) -> Option<u16> {
    let slice = data.get(offset..offset + 2)?;
    Some(u16::from_be_bytes([slice[0], slice[1]]))
}

fn be_u32_at(data: &[u8], offset: usize) -> Option<u32> {
    let slice = data.get(offset..offset + 4)?;
    Some(u32::from_be_bytes([slice[0], slice[1], slice[2], slice[3]]))
}

fn be_i32_at(data: &[u8], offset: usize) -> Option<i32> {
    Some(be_u32_at(data, offset)? as i32)
}

fn be_f64_at(data: &[u8], offset: usize) -> Option<f64> {
    let slice = data.get(offset..offset + 8)?;
    let mut bytes = [0u8; 8];
    bytes.copy_from_slice(slice);
    Some(f64::from_be_bytes(bytes))
}

fn le_f64_at(data: &[u8], offset: usize) -> Option<f64> {
    let slice = data.get(offset..offset + 8)?;
    let mut bytes = [0u8; 8];
    bytes.copy_from_slice(slice);
    Some(f64::from_le_bytes(bytes))
}

fn read_doubles<C: FromIterator<f64>>(data: &[u8], offset: usize, count: usize) -> C {
    (0..count)
        .filter_map(|i| be_f64_at(data, offset + i * 8))
        .collect()
}

/// A property's value type.
#[derive(Debug, Clone, Copy, PartialEq, Eq, Default)]
pub enum PropertyType {
    /// Single layer selection.
    LayerSelect,
    /// One-dimensional slider (also used for the `0x0a` shorthand).
    OneD,
    /// One-dimensional angle.
    Angle,
    /// Boolean checkbox.
    Boolean,
    /// Four-dimensional colour.
    Color,
    /// Two-dimensional point.
    TwoD,
    /// Single-valued selection.
    Select,
    /// A group/collection of properties.
    Group,
    /// Three-dimensional point.
    ThreeD,
    /// Unknown/custom type.
    #[default]
    Custom,
}

impl PropertyType {
    fn from_u16(value: u16) -> Self {
        match value {
            0x00 => Self::LayerSelect,
            0x02 | 0x0a => Self::OneD,
            0x03 => Self::Angle,
            0x04 => Self::Boolean,
            0x05 => Self::Color,
            0x06 => Self::TwoD,
            0x07 => Self::Select,
            0x0d => Self::Group,
            0x12 => Self::ThreeD,
            _ => Self::Custom,
        }
    }

    /// The human-readable type name.
    pub fn name(self) -> &'static str {
        match self {
            Self::LayerSelect => "LayerSelect",
            Self::OneD => "OneD",
            Self::Angle => "Angle",
            Self::Boolean => "Boolean",
            Self::Color => "Color",
            Self::TwoD => "TwoD",
            Self::Select => "Select",
            Self::Group => "Group",
            Self::ThreeD => "ThreeD",
            Self::Custom => "Custom",
        }
    }
}

/// A property object on a layer or nested inside another property.
#[derive(Debug, Clone, Default)]
pub struct Property {
    /// The After Effects match name (e.g. `ADBE Effect Parade`).
    pub match_name: String,
    /// The display name.
    pub name: String,
    /// A user-defined label, when one was set.
    pub label: String,
    /// The property's 1-based index within its parent.
    pub index: u32,
    /// The value type.
    pub property_type: PropertyType,
    /// Nested child properties.
    pub properties: Vec<Property>,
    /// Options for a `Select` property.
    pub select_options: Vec<String>,
    /// The property's value stream, for leaf properties.
    pub stream: Option<Stream>,
    /// Markers, for an `ADBE Marker` property.
    pub markers: Vec<Marker>,
    /// Text document details, for an `ADBE Text Document` property.
    pub text_document: Option<TextDocument>,
    /// The stream's `tdsb` flags: bit `0x0001` enabled, `0x0800` position
    /// dimensions separated (on `ADBE Position`), `0x2000` Scale proportions
    /// unconstrained.
    pub flags: u32,
}

impl Property {
    /// `tdsb` bit set on `ADBE Position` when its dimensions are separated
    /// into `ADBE Position_0`/`_1`/`_2`.
    pub const FLAG_DIMENSIONS_SEPARATED: u32 = 0x0800;
    /// `tdsb` bit set on `ADBE Scale` when its proportions are not constrained.
    pub const FLAG_UNCONSTRAINED: u32 = 0x2000;

    /// Whether this `ADBE Position` has separated dimensions.
    pub fn dimensions_separated(&self) -> bool {
        self.flags & Self::FLAG_DIMENSIONS_SEPARATED != 0
    }
}

/// Either a list of blocks (`tdgp`) or a loose block sequence (`parT`).
pub(crate) enum PropInput<'a> {
    List(&'a List<'a>),
    Nodes(&'a [Node<'a>]),
}

/// A member of a grouped block sequence: a nested list or a plain block.
pub(crate) enum Node<'a> {
    List(&'a List<'a>),
    Block(&'a Block<'a>),
}

/// Group a `tdmn`-headed block sequence into match-name buckets.
///
/// Each `tdmn` block starts a group; following blocks belong to it until the
/// next `tdmn`. `ADBE Group End`/`ADBE Effect Built In Params` markers skip the
/// blocks that follow them.
fn pair_match_names<'a>(head: &'a List) -> (Vec<String>, Vec<Vec<Node<'a>>>) {
    let mut match_names: Vec<String> = Vec::new();
    let mut datum: Vec<Vec<Node<'a>>> = Vec::new();
    let mut group_idx: isize = -1;
    let mut skip = false;

    for block in &head.blocks {
        if block.id == "tdmn" {
            let match_name = block.text();
            if match_name == "ADBE Group End" || match_name == "ADBE Effect Built In Params" {
                skip = true;
                continue;
            }
            match_names.push(match_name);
            skip = false;
            group_idx += 1;
        } else if group_idx >= 0 && !skip {
            let idx = group_idx as usize;
            if idx >= datum.len() {
                datum.push(Vec::new());
            }
            match block.data {
                crate::rifx::Data::List(ref list) => datum[idx].push(Node::List(list)),
                crate::rifx::Data::Bytes(_) => datum[idx].push(Node::Block(block)),
            }
        }
    }

    (match_names, datum)
}

/// Map every match name to the first nested list in its group.
pub(crate) fn indexed_group_to_map<'a>(
    head: &'a List<'a>,
) -> (Vec<String>, HashMap<String, &'a List<'a>>) {
    let (names, contents) = pair_match_names(head);
    let mut map = HashMap::new();
    for (idx, name) in names.iter().enumerate() {
        if let Some(Node::List(list)) = contents.get(idx).and_then(|nodes| nodes.first()) {
            map.insert(name.clone(), *list);
        }
    }
    (names, map)
}

/// Parse a property from a list (`tdgp`) or a block sequence (`parT`).
pub(crate) fn parse_property(input: PropInput<'_>, match_name: &str) -> AeResult<Property> {
    let mut prop = Property {
        match_name: match_name.to_string(),
        name: match_name.to_string(),
        ..Property::default()
    };
    if match_name == "ADBE Effect Parade" {
        prop.name = "Effects".to_string();
    }

    match input {
        PropInput::List(head) => {
            if head.identifier == "mrst" {
                prop.markers = parse_markers(head);
                return Ok(prop);
            }
            if head.identifier == "btds" {
                prop.text_document = parse_text_document(head);
                return Ok(prop);
            }
            // A leaf property's value stream, or an orientation wrapper holding one.
            if head.identifier == "tdbs" {
                return Ok(parse_stream(head, match_name));
            }
            if head.identifier == "otst" {
                if let Some(tdbs) = head.sublist_find("tdbs") {
                    return Ok(parse_stream(tdbs, match_name));
                }
            }

            let (names, map) = indexed_group_to_map(head);
            for (idx, name) in names.iter().enumerate() {
                if let Some(list) = map.get(name) {
                    if let Ok(mut sub) = parse_property(PropInput::List(list), name) {
                        sub.index = (idx + 1) as u32;
                        prop.properties.push(sub);
                    }
                }
            }

            // `sspc` groups carry their own name/label and a `parT` block sequence.
            if head.identifier == "sspc" {
                prop.property_type = PropertyType::Group;
                if let Some(fnam) = head.find_type("fnam") {
                    prop.name = fnam.text();
                }
                if let Some(tdgp) = head.sublist_find("tdgp") {
                    if let Some(tdsn) = tdgp.find_type("tdsn") {
                        let label = tdsn.text();
                        if label != "-_0_/-" {
                            prop.label = label;
                        }
                    }
                }
                let par_t = head.sublist_merge("parT");
                let (sub_names, sub_pards) = pair_match_names(&par_t);
                let value_tag = head.sublist_merge("tdgp");
                let (value_names, value_map) = indexed_group_to_map(&value_tag);
                let mut values: Vec<Option<Property>> = vec![None; value_names.len()];
                for (value_idx, name) in value_names.iter().enumerate() {
                    if let Some(list) = value_map.get(name) {
                        if let Ok(mut value) = parse_property(PropInput::List(list), name) {
                            value.index = (value_idx + 1) as u32;
                            values[value_idx] = Some(value);
                        }
                    }
                }
                let take_value =
                    |name: &str, values: &mut Vec<Option<Property>>| -> Option<Property> {
                        let idx = value_names
                            .iter()
                            .position(|value_name| value_name == name)?;
                        values.get_mut(idx).and_then(Option::take)
                    };
                for (idx, name) in sub_names.iter().enumerate() {
                    if idx == 0 {
                        continue;
                    }
                    if let Some(nodes) = sub_pards.get(idx) {
                        if let Ok(mut sub) = parse_property(PropInput::Nodes(nodes), name) {
                            sub.index = idx as u32;
                            if let Some(mut value) = take_value(name, &mut values) {
                                value.name = sub.name.clone();
                                value.label = sub.label.clone();
                                value.index = sub.index;
                                value.property_type = sub.property_type;
                                value.select_options = sub.select_options.clone();
                                prop.properties.push(value);
                            } else {
                                prop.properties.push(sub);
                            }
                        }
                    }
                }
                for value in values.into_iter().flatten() {
                    prop.properties.push(value);
                }
            }
        }
        PropInput::Nodes(nodes) => {
            for node in nodes {
                let Node::Block(block) = node else {
                    continue;
                };
                match block.id.as_ref() {
                    "pdnm" => {
                        let text = block.text();
                        if prop.property_type == PropertyType::Select {
                            prop.select_options = text.split('|').map(str::to_string).collect();
                        } else if !text.is_empty() {
                            prop.name = text;
                        }
                    }
                    "pard" => {
                        if let Some(kind) = block.be_u16(14) {
                            prop.property_type = PropertyType::from_u16(kind);
                        }
                        if let Some(bytes) = block.bytes() {
                            let end = 48.min(bytes.len());
                            let start = 16.min(end);
                            let name = trim_nul(&bytes[start..end]);
                            if !name.is_empty() {
                                prop.name = name;
                            }
                        }
                    }
                    _ => {}
                }
            }
        }
    }

    Ok(prop)
}

/// Parse an `mrst` marker list: key times in `tdbs`, comments in `mrky` `Nmrd`s.
fn parse_markers(mrst: &List) -> Vec<Marker> {
    let mut times = Vec::new();
    if let Some(tdbs) = mrst.sublist_find("tdbs") {
        let time_base = tdbs
            .find_type("tdb4")
            .and_then(|block| block.be_u32(0x0C))
            .unwrap_or(0);
        if let Some(list) = tdbs.sublist_find("list") {
            if let (Some(header), Some(data)) = (
                list.find_type("lhd3"),
                list.find_type("ldat").and_then(Block::bytes),
            ) {
                let count = header.be_u32(0x08).unwrap_or(0) as usize;
                let item_size = header.be_u32(0x10).unwrap_or(0) as usize;
                if item_size >= 4 {
                    for index in 0..count {
                        let start = index * item_size;
                        let Some(record) = data.get(start..start + item_size) else {
                            break;
                        };
                        let units =
                            i32::from_be_bytes([record[0], record[1], record[2], record[3]]);
                        let seconds = if time_base == 0 {
                            0.0
                        } else {
                            units as f64 / f64::from(time_base)
                        };
                        times.push(seconds);
                    }
                }
            }
        }
    }
    let comments: Vec<String> = mrst
        .sublist_find("mrky")
        .map(|mrky| {
            mrky.sublists("Nmrd")
                .into_iter()
                .map(|record| {
                    record
                        .find_type("Utf8")
                        .map(Block::text)
                        .unwrap_or_default()
                })
                .collect()
        })
        .unwrap_or_default();
    let len = times.len().max(comments.len());
    (0..len)
        .map(|index| Marker {
            time_seconds: times.get(index).copied().unwrap_or(0.0),
            comment: comments.get(index).cloned().unwrap_or_default(),
        })
        .collect()
}

/// Parse a `btds` text document wrapper (`tdbs` stream plus serialized `btdk`).
fn parse_text_document(btds: &List) -> Option<TextDocument> {
    let btdk = btds.sublist_find("btdk")?;
    let bytes = btdk.blocks.iter().find_map(Block::bytes)?;
    let input = find_postscript_string(bytes, b"/1 [ << /0 << /0 (")
        .or_else(|| find_postscript_string(bytes, b"/0 << /0 ("))
        .unwrap_or_default();
    let font_name =
        find_postscript_string(bytes, b"/CoolTypeFont /0 << /0 (").filter(|name| !name.is_empty());
    Some(TextDocument { input, font_name })
}

fn find_postscript_string(bytes: &[u8], needle: &[u8]) -> Option<String> {
    let start = bytes
        .windows(needle.len())
        .position(|window| window == needle)?;
    let rest = bytes.get(start + needle.len()..)?;
    if rest.len() >= 2 && rest[0] == 0xFE && rest[1] == 0xFF {
        let mut units = Vec::new();
        let mut index = 2;
        while index < rest.len() {
            if rest[index] == b')' {
                break;
            }
            if index + 1 >= rest.len() {
                break;
            }
            let unit = u16::from_be_bytes([rest[index], rest[index + 1]]);
            index += 2;
            if unit == u16::from(b'\\') {
                if index + 1 >= rest.len() {
                    break;
                }
                let escaped = u16::from_be_bytes([rest[index], rest[index + 1]]);
                index += 2;
                units.push(match escaped {
                    x if x == u16::from(b'n') => u16::from(b'\n'),
                    x if x == u16::from(b'r') => u16::from(b'\r'),
                    x if x == u16::from(b't') => u16::from(b'\t'),
                    x if x == u16::from(b'b') => 8,
                    x if x == u16::from(b'f') => 12,
                    x => x,
                });
            } else {
                units.push(unit);
            }
        }
        let text = String::from_utf16_lossy(&units);
        return Some(text.trim_end_matches(['\r', '\n']).to_string());
    }
    let mut out = Vec::new();
    let mut index = 0;
    while index < rest.len() {
        let byte = rest[index];
        if byte == b')' {
            break;
        }
        if byte == b'\\' {
            index += 1;
            let escaped = *rest.get(index)?;
            match escaped {
                b'n' => out.push(b'\n'),
                b'r' => out.push(b'\r'),
                b't' => out.push(b'\t'),
                b'b' => out.push(8),
                b'f' => out.push(12),
                b'(' | b')' | b'\\' => out.push(escaped),
                b'0'..=b'7' => {
                    let mut value = u32::from(escaped - b'0');
                    for _ in 0..2 {
                        index += 1;
                        let Some(digit) = rest.get(index).copied() else {
                            break;
                        };
                        if !(b'0'..=b'7').contains(&digit) {
                            index -= 1;
                            break;
                        }
                        value = value * 8 + u32::from(digit - b'0');
                    }
                    out.push(value as u8);
                }
                other => out.push(other),
            }
        } else {
            out.push(byte);
        }
        index += 1;
    }
    let text = decode_text_bytes(&out);
    Some(text.trim_end_matches(['\r', '\n']).to_string())
}

fn decode_text_bytes(bytes: &[u8]) -> String {
    if bytes.len() >= 2 && bytes[0] == 0xFE && bytes[1] == 0xFF {
        let (chunks, _) = bytes[2..].as_chunks::<2>();
        let units: Vec<u16> = chunks
            .iter()
            .map(|pair| u16::from_be_bytes(*pair))
            .collect();
        String::from_utf16_lossy(&units)
    } else {
        String::from_utf8_lossy(bytes).into_owned()
    }
}

/// Parse a `LIST:tdbs` value stream into a leaf property.
fn parse_stream(list: &List, match_name: &str) -> Property {
    let mut prop = Property {
        match_name: match_name.to_string(),
        name: match_name.to_string(),
        ..Property::default()
    };

    if let Some(tdsb) = list.find_type("tdsb").and_then(Block::bytes) {
        prop.flags = be_u32_at(tdsb, 0).unwrap_or(0);
    }
    if let Some(tdsn) = list.find_type("tdsn") {
        let label = tdsn.text();
        if !label.is_empty() && label != "-_0_/-" {
            prop.label = label;
        }
    }

    let Some(bytes) = list.find_type("tdb4").and_then(Block::bytes) else {
        return prop;
    };

    let dimensions = be_u16_at(bytes, 0x02).unwrap_or(1);
    let flags = be_u16_at(bytes, 0x04).unwrap_or(0);
    let valueless = be_u16_at(bytes, 0x38).is_some_and(|value| value & 1 != 0);
    let time_base = be_u32_at(bytes, 0x0C).unwrap_or(0);
    let expression_flags = be_u32_at(bytes, 0x74).unwrap_or(0);
    let has_expression = be_u32_at(bytes, 0x78) == Some(0x0100_0000);
    let single_ease = flags & 0x0002 != 0;

    let mut stream = Stream {
        dimensions,
        animated: flags & 0x0001 == 0,
        valueless,
        spatial: flags & 0x0008 != 0,
        time_base,
        expression: has_expression
            .then(|| list.find_type("Utf8").map(Block::text))
            .flatten(),
        expression_enabled: has_expression && expression_flags & 1 == 0,
        ..Stream::default()
    };

    if !stream.animated {
        if let Some(data) = list.find_type("cdat").and_then(Block::bytes) {
            stream.static_value = parse_static_value(data, dimensions, valueless);
        }
    } else if let Some(keyframe_list) = list.sublist_find("list") {
        stream.keyframes =
            parse_keyframes(keyframe_list, dimensions, single_ease, valueless, time_base);
    }

    prop.stream = Some(stream);
    prop
}

/// The static value of a `cdat`: the first `dimensions` doubles.
fn parse_static_value(data: &[u8], dimensions: u16, valueless: bool) -> Vec<f64> {
    if valueless {
        return Vec::new();
    }
    read_doubles(data, 0, dimensions as usize)
}

/// Parse the keyframe items of a `LIST:list` (`lhd3` header + `ldat` records).
fn parse_keyframes(
    list: &List,
    dimensions: u16,
    single_ease: bool,
    valueless: bool,
    time_base: u32,
) -> Vec<Keyframe> {
    let Some(header) = list.find_type("lhd3") else {
        return Vec::new();
    };
    let count = header.be_u32(0x08).unwrap_or(0) as usize;
    let item_size = header.be_u32(0x10).unwrap_or(0) as usize;
    let Some(data) = list.find_type("ldat").and_then(Block::bytes) else {
        return Vec::new();
    };
    if item_size == 0 {
        return Vec::new();
    }

    let mut keyframes = Vec::new();
    for index in 0..count {
        let start = index * item_size;
        let Some(item) = data.get(start..start + item_size) else {
            break;
        };
        keyframes.push(parse_keyframe(
            item,
            dimensions,
            single_ease,
            valueless,
            time_base,
        ));
    }
    keyframes
}

/// Parse one keyframe record.
fn parse_keyframe(
    item: &[u8],
    dimensions: u16,
    single_ease: bool,
    valueless: bool,
    time_base: u32,
) -> Keyframe {
    let time_units = be_i32_at(item, 0).unwrap_or(0);
    let key_flags = be_u16_at(item, 0x06).unwrap_or(0);

    let mut keyframe = Keyframe {
        time_units,
        time_seconds: if time_base == 0 {
            0.0
        } else {
            time_units as f64 / time_base as f64
        },
        in_interpolation: Interpolation::from_u8(item.get(0x04).copied().unwrap_or(0)),
        out_interpolation: Interpolation::from_u8(item.get(0x05).copied().unwrap_or(0)),
        temporal_continuous: key_flags & 0x0008 != 0,
        temporal_auto_bezier: key_flags & 0x0010 != 0,
        roving: key_flags & 0x0020 != 0,
        label: ((key_flags >> 6) & 0x1F) as u8,
        ..Keyframe::default()
    };

    let dims = dimensions as usize;

    if single_ease {
        let spatial_flags = be_u32_at(item, 0x08).unwrap_or(0);
        keyframe.spatial_continuous = spatial_flags & 1 != 0;
        keyframe.spatial_auto_bezier = spatial_flags & 2 != 0;
        keyframe.segment_length = be_f64_at(item, 0x10).unwrap_or(0.0);
        keyframe.in_speed = smallvec::smallvec![be_f64_at(item, 0x18).unwrap_or(0.0)];
        keyframe.in_influence = smallvec::smallvec![be_f64_at(item, 0x20).unwrap_or(0.0)];
        keyframe.out_speed = smallvec::smallvec![be_f64_at(item, 0x28).unwrap_or(0.0)];
        keyframe.out_influence = smallvec::smallvec![be_f64_at(item, 0x30).unwrap_or(0.0)];

        // Value block at 0x38: orientation is 3 little-endian angles, colours are
        // 4 doubles, spatial streams are value + in/out tangents.
        let remaining = item.len().saturating_sub(0x38);
        if valueless {
            if remaining >= 24 {
                keyframe.value = (0..3)
                    .filter_map(|i| le_f64_at(item, 0x38 + i * 8))
                    .collect();
            }
        } else if dims == 4 {
            keyframe.value = read_doubles(item, 0x38, 4);
        } else {
            keyframe.value = read_doubles(item, 0x38, dims);
            keyframe.in_tangent = read_doubles(item, 0x38 + dims * 8, dims);
            keyframe.out_tangent = read_doubles(item, 0x38 + 2 * dims * 8, dims);
        }
    } else if !valueless {
        // value, in speed, in influence, out speed, out influence - `dims` each.
        keyframe.value = read_doubles(item, 0x08, dims);
        keyframe.in_speed = read_doubles(item, 0x08 + dims * 8, dims);
        keyframe.in_influence = read_doubles(item, 0x08 + 2 * dims * 8, dims);
        keyframe.out_speed = read_doubles(item, 0x08 + 3 * dims * 8, dims);
        keyframe.out_influence = read_doubles(item, 0x08 + 4 * dims * 8, dims);
    }

    keyframe
}

#[cfg(test)]
mod tests;
