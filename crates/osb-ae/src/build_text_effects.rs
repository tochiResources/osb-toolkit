//! Text document, text animator and effect definition/instance builders.

use crate::tree::Chunk;

use crate::build_chunks::*;
use crate::build_config::Timebase;

/// A text layer's document settings.
#[derive(Debug, Clone, PartialEq)]
pub struct TextDocumentSpec {
    pub text: String,
    pub font: String,
    pub font_size: f64,
    pub fill_argb: [f64; 4],
    pub tracking: f64,
    pub justification: i64,
    pub leading: f64,
    pub faux_bold: bool,
    pub faux_italic: bool,
    pub caps: i64,
    pub baseline: i64,
    pub baseline_shift: f64,
    pub horizontal_scale: f64,
    pub vertical_scale: f64,
    pub tsume: f64,
    pub text_box: Option<[f64; 4]>,
    pub kerning: Vec<(u32, f64)>,
}

impl Default for TextDocumentSpec {
    fn default() -> Self {
        TextDocumentSpec {
            text: "Text".to_string(),
            font: "MyriadPro-Regular".to_string(),
            font_size: 72.0,
            fill_argb: [1.0, 1.0, 1.0, 1.0],
            tracking: 0.0,
            justification: 0,
            leading: 98.0,
            faux_bold: false,
            faux_italic: false,
            caps: 0,
            baseline: 0,
            baseline_shift: 0.0,
            horizontal_scale: 1.0,
            vertical_scale: 1.0,
            tsume: 0.0,
            text_box: None,
            kerning: Vec::new(),
        }
    }
}

use crate::typed::{parse_text_dict, serialize_text_dict, TextValue};

const TEXT_COS_TEMPLATE: &[u8] = include_bytes!("../assets/text_cos_template.cos");

fn tv_dict(pairs: Vec<(&str, TextValue)>) -> TextValue {
    TextValue::Dict(
        pairs
            .into_iter()
            .map(|(key, value)| (key.to_string(), value))
            .collect(),
    )
}

fn font_name_of(entry: &TextValue) -> Option<&str> {
    entry.get("0")?.get("0")?.get("0")?.as_str()
}

fn make_font_entry(name: &str) -> TextValue {
    tv_dict(vec![(
        "0",
        tv_dict(vec![
            ("99", TextValue::Name("CoolTypeFont".into())),
            (
                "0",
                tv_dict(vec![
                    ("0", TextValue::Str(name.to_string())),
                    ("2", TextValue::Int(1)),
                ]),
            ),
        ]),
    )])
}

fn bump_font_holder(holder: &mut TextValue, index: i64) {
    if let Some(TextValue::Int(current)) = holder.get_mut("0") {
        if *current >= index {
            *current += 1;
        }
    }
}

fn bump_font_style(style: &mut TextValue, index: i64) {
    bump_font_holder(style, index);
}

fn bump_font_references(top: &mut TextValue, index: i64) {
    if let Some(TextValue::Array(docs)) = top.get_mut("1").and_then(|value| value.get_mut("1")) {
        for doc in docs {
            if let Some(TextValue::Array(runs)) = doc
                .get_mut("0")
                .and_then(|value| value.get_mut("6"))
                .and_then(|value| value.get_mut("0"))
            {
                for run in runs {
                    if let Some(style) = run
                        .get_mut("0")
                        .and_then(|value| value.get_mut("0"))
                        .and_then(|value| value.get_mut("6"))
                    {
                        bump_font_style(style, index);
                    }
                }
            }
        }
    }
    if let Some(default_char) = top.get_mut("1").and_then(|value| value.get_mut("2")) {
        bump_font_holder(default_char, index);
    }
    if let Some(typography) = top
        .get_mut("1")
        .and_then(|value| value.get_mut("0"))
        .and_then(|value| value.get_mut("0"))
    {
        bump_font_holder(typography, index);
    }
    if let Some(TextValue::Array(presets)) = top
        .get_mut("0")
        .and_then(|value| value.get_mut("5"))
        .and_then(|value| value.get_mut("0"))
    {
        for preset in presets {
            if let Some(style) = preset.get_mut("0").and_then(|value| value.get_mut("6")) {
                bump_font_holder(style, index);
            }
        }
    }
    if let Some(TextValue::Array(sessions)) = top.get_mut("1").and_then(|value| value.get_mut("5"))
    {
        let mut appended = false;
        for session in sessions {
            if let Some(TextValue::Array(records)) = session.get_mut("4") {
                for record in records.iter_mut() {
                    bump_font_holder(record, index);
                }
                if !appended {
                    records.push(tv_dict(vec![("0", TextValue::Int(index))]));
                    appended = true;
                }
            }
        }
    }
}

fn paint_value(argb: [f64; 4]) -> TextValue {
    tv_dict(vec![
        ("99", TextValue::Name("SimplePaint".into())),
        (
            "0",
            tv_dict(vec![
                ("0", TextValue::Int(1)),
                (
                    "1",
                    TextValue::Array(argb.into_iter().map(TextValue::Float).collect()),
                ),
            ]),
        ),
    ])
}

fn box_coords(left: f64, top: f64, width: f64, height: f64) -> Vec<f64> {
    let left = f64::from(left as f32);
    let top = f64::from(top as f32);
    let right = f64::from((left + f64::from(width as f32)) as f32);
    let bottom = f64::from((top + f64::from(height as f32)) as f32);
    let mut coords = Vec::with_capacity(32);
    for (x, y) in [
        (left, top),
        (left, top),
        (right, top),
        (right, top),
        (right, top),
        (right, top),
        (right, bottom),
        (right, bottom),
        (right, bottom),
        (right, bottom),
        (left, bottom),
        (left, bottom),
        (left, bottom),
        (left, bottom),
        (left, top),
        (left, top),
    ] {
        coords.push(x);
        coords.push(y);
    }
    coords
}

impl TextDocumentSpec {
    /// Encode the authentic AE PostScript-like `btdk` dictionary body.
    ///
    /// Starts from an AE 2026 point-text COS template and applies the document
    /// settings with the same layout and key ordering AE writes.
    pub fn dictionary(&self) -> Vec<u8> {
        let mut top = parse_text_dict(TEXT_COS_TEMPLATE);
        let normalized = self.text.replace("\r\n", "\r").replace('\n', "\r");
        let raw = format!("{normalized}\r");
        let total_units = raw.encode_utf16().count();
        let parts: Vec<String> = {
            let mut split: Vec<String> = raw.split('\r').map(str::to_string).collect();
            if split.last().is_some_and(String::is_empty) {
                split.pop();
            }
            split
        };

        let existing_font = top
            .get_mut("0")
            .and_then(|value| value.get_mut("1"))
            .and_then(|value| value.get_mut("0"))
            .and_then(|value| value.as_array())
            .and_then(|fonts| {
                fonts
                    .iter()
                    .position(|entry| font_name_of(entry) == Some(self.font.as_str()))
            });
        let font_index = if let Some(index) = existing_font {
            index
        } else {
            if let Some(fonts) = top
                .get_mut("0")
                .and_then(|value| value.get_mut("1"))
                .and_then(|value| value.get_mut("0"))
                .and_then(TextValue::as_array_mut)
            {
                fonts.insert(0, make_font_entry(&self.font));
            }
            bump_font_references(&mut top, 0);
            0
        };

        let doc = top
            .get_mut("1")
            .and_then(|value| value.get_mut("1"))
            .and_then(TextValue::as_array_mut)
            .and_then(|docs| docs.first_mut())
            .expect("text template document");

        {
            let inner = doc.get_mut("0").expect("text template document body");
            inner.set("0", TextValue::Str(raw.clone()));
            if let Some(TextValue::Array(runs)) =
                inner.get_mut("6").and_then(|value| value.get_mut("0"))
            {
                if let Some(first) = runs.first_mut() {
                    first.set("1", TextValue::Int(total_units as i64));
                }
                runs.truncate(1);
            }
            if let Some(TextValue::Array(paragraphs)) =
                inner.get_mut("5").and_then(|value| value.get_mut("0"))
            {
                if let Some(template) = paragraphs.first().cloned() {
                    let mut rebuilt = Vec::with_capacity(parts.len());
                    for part in &parts {
                        let mut entry = template.clone();
                        entry.set(
                            "1",
                            TextValue::Int((part.encode_utf16().count() + 1) as i64),
                        );
                        if let Some(para_style) = entry
                            .get_mut("0")
                            .and_then(|value| value.get_mut("0"))
                            .and_then(|value| value.get_mut("5"))
                        {
                            para_style.set("0", TextValue::Int(self.justification));
                        }
                        rebuilt.push(entry);
                    }
                    *paragraphs = rebuilt;
                }
            }
            inner.remove("8");
            inner.remove("7");
            let mut kern_values: Vec<Option<f64>> = Vec::new();
            let mut has_kerning = false;
            if !self.kerning.is_empty() {
                kern_values = vec![None; total_units];
                let mut cursor = 0usize;
                for (length, amount) in &self.kerning {
                    for _ in 0..*length {
                        if cursor >= kern_values.len() {
                            break;
                        }
                        kern_values[cursor] = Some(*amount);
                        cursor += 1;
                    }
                }
                has_kerning = kern_values.iter().any(Option::is_some);
            }
            if let Some(style) = inner
                .get_mut("6")
                .and_then(|value| value.get_mut("0"))
                .and_then(TextValue::as_array_mut)
                .and_then(|runs| runs.first_mut())
                .and_then(|entry| entry.get_mut("0"))
                .and_then(|value| value.get_mut("0"))
                .and_then(|value| value.get_mut("6"))
            {
                style.set("0", TextValue::Int(font_index as i64));
                style.set("1", TextValue::Float(self.font_size));
                style.set("2", TextValue::Bool(self.faux_bold));
                style.set("3", TextValue::Bool(self.faux_italic));
                style.set("4", TextValue::Bool(false));
                style.set("5", TextValue::Float(self.leading));
                style.set("6", TextValue::Float(self.horizontal_scale));
                style.set("7", TextValue::Float(self.vertical_scale));
                style.set("8", TextValue::Int(self.tracking.round() as i64));
                style.set("9", TextValue::Float(self.baseline_shift));
                style.set("12", TextValue::Int(self.caps));
                style.set("13", TextValue::Int(self.baseline));
                style.set("36", TextValue::Float(self.tsume));
                style.set("53", paint_value(self.fill_argb));
                if has_kerning {
                    style.set("11", TextValue::Int(0));
                }
            }
            if has_kerning {
                let mut runs = Vec::new();
                let mut index = 0usize;
                while index < kern_values.len() {
                    if let Some(amount) = kern_values[index] {
                        runs.push(tv_dict(vec![
                            (
                                "0",
                                tv_dict(vec![("0", TextValue::Int(amount.round() as i64))]),
                            ),
                            ("1", TextValue::Int(1)),
                        ]));
                        index += 1;
                    } else {
                        let mut end = index;
                        while end < kern_values.len() && kern_values[end].is_none() {
                            end += 1;
                        }
                        runs.push(tv_dict(vec![
                            ("0", tv_dict(vec![])),
                            ("1", TextValue::Int((end - index) as i64)),
                        ]));
                        index = end;
                    }
                }
                inner.set("8", tv_dict(vec![("0", TextValue::Array(runs))]));
                if let Some(amount) = kern_values.first().and_then(|value| *value) {
                    inner.set("7", TextValue::Int(amount.round() as i64));
                }
            }
        }

        if let Some(state) = doc.get_mut("1") {
            if parts.len() <= 1 {
                state.remove("1");
            } else {
                let runs: Vec<TextValue> = parts
                    .iter()
                    .map(|part| {
                        tv_dict(vec![
                            ("0", tv_dict(vec![("1", TextValue::Int(1))])),
                            (
                                "1",
                                TextValue::Int((part.encode_utf16().count() + 1) as i64),
                            ),
                        ])
                    })
                    .collect();
                let holder = tv_dict(vec![("0", TextValue::Array(runs))]);
                if state.get("1").is_some() {
                    state.set("1", holder);
                } else if let TextValue::Dict(pairs) = state {
                    let position = pairs
                        .iter()
                        .position(|(key, _)| key == "2")
                        .unwrap_or(pairs.len());
                    pairs.insert(position, ("1".to_string(), holder));
                }
            }
        }

        if let Some([left, top_pos, width, height]) = self.text_box {
            if let Some(frame) = top
                .get_mut("0")
                .and_then(|value| value.get_mut("8"))
                .and_then(|value| value.get_mut("0"))
                .and_then(TextValue::as_array_mut)
                .and_then(|frames| frames.first_mut())
                .and_then(|entry| entry.get_mut("0"))
            {
                if let Some(meta) = frame.get_mut("2") {
                    meta.set("0", TextValue::Int(1));
                    meta.set(
                        "6",
                        TextValue::Array(vec![TextValue::Float(-2.0), TextValue::Float(-2.0)]),
                    );
                    if let Some(eleven) = meta.get_mut("11") {
                        eleven.set("4", TextValue::Int(-2));
                        eleven.set("18", TextValue::Float(-2.0));
                    }
                    if let TextValue::Dict(pairs) = meta {
                        pairs.sort_by(|(a, _), (b, _)| {
                            a.parse::<i64>()
                                .unwrap_or(0)
                                .cmp(&b.parse::<i64>().unwrap_or(0))
                        });
                    }
                }
                let coords = box_coords(left, top_pos, width, height);
                frame.set(
                    "1",
                    tv_dict(vec![(
                        "0",
                        TextValue::Array(coords.into_iter().map(TextValue::Float).collect()),
                    )]),
                );
            }
        }

        serialize_text_dict(&top)
    }

    pub(super) fn text_group_chunk(&self, timebase: &Timebase) -> Chunk {
        let btdk = opaque_list(b"btdk", self.dictionary());
        let mut tdb4 = vec![0u8; 124];
        tdb4[0..2].copy_from_slice(&0xdb99u16.to_be_bytes());
        tdb4[2..4].copy_from_slice(&1u16.to_be_bytes());
        tdb4[5] = 1;
        tdb4[8..10].copy_from_slice(&1u16.to_be_bytes());
        tdb4[10] = 0;
        tdb4[11] = 4;
        tdb4[12..16].copy_from_slice(&timebase.internal_timebase().to_be_bytes());
        tdb4[16..24].copy_from_slice(&0.0001f64.to_be_bytes());
        for at in [24usize, 32, 40, 48] {
            tdb4[at..at + 8].copy_from_slice(&1.0f64.to_be_bytes());
        }
        tdb4[57] = 1;
        tdb4[59] = 0x08;
        let tdbs = list(
            b"tdbs",
            vec![
                data(b"tdsb", vec![0, 0, 0, 1]),
                tdsn("-_0_/-"),
                data(b"tdb4", tdb4),
                data(b"cdat", vec![0, 0, 0, 0]),
            ],
        );
        let btds = list(b"btds", vec![tdbs, btdk]);
        let guid = {
            let mut hash: u64 = 0xcbf2_9ce4_8422_2325;
            for byte in self.text.bytes().chain(self.font.bytes()) {
                hash ^= u64::from(byte);
                hash = hash.wrapping_mul(0x0000_0100_0000_01b3);
            }
            let mut out = [0u8; 16];
            out[..8].copy_from_slice(&hash.to_be_bytes());
            out[8..].copy_from_slice(&hash.rotate_left(31).to_be_bytes());
            out
        };
        let btgu = list(
            b"btgu",
            vec![data(b"pgui", guid.to_vec()), data(b"pgui", vec![0u8; 16])],
        );
        let children = vec![
            data(b"tdsb", vec![0, 0, 0, 1]),
            tdsn(""),
            tdmn("ADBE Text Document"),
            btds,
            btgu,
            tdmn("ADBE Group End"),
        ];
        list(b"tdgp", children)
    }
}

/// A text animator group appended to a text layer.
#[derive(Debug, Clone, PartialEq)]
pub struct TextAnimatorSpec {
    pub name: String,
    pub properties: Vec<(String, Vec<f64>)>,
}

impl TextAnimatorSpec {
    pub fn new(name: impl Into<String>) -> Self {
        TextAnimatorSpec {
            name: name.into(),
            properties: Vec::new(),
        }
    }
}

pub(super) fn text_animators_chunk(
    animators: &[TextAnimatorSpec],
    timebase: &Timebase,
) -> Option<Chunk> {
    if animators.is_empty() {
        return None;
    }
    let mut children = Vec::new();
    for animator in animators {
        let mut inner = vec![tdmn("ADBE Text Selectors"), tdgp_children(None, vec![])];
        let mut props = Vec::new();
        props.push(tdmn(&animator.name));
        for (name, values) in &animator.properties {
            props.push(tdmn(name));
            props.push(property_static(values, timebase, None, false));
        }
        inner.push(tdmn("ADBE Text Animator Properties"));
        inner.push(tdgp_children(None, props));
        children.push(tdmn("ADBE Text Animator"));
        children.push(tdgp_named(Some(&animator.name), vec![], inner));
    }
    Some(tdgp_named(Some("Text Animators"), vec![], children))
}

/// The parameter kinds supported in builder definitions.
#[derive(Debug, Clone, Copy, PartialEq, Eq)]
pub enum EffectParamKind {
    Layer,
    IntSlider,
    FixedSlider,
    Angle,
    Checkbox,
    Color,
    Point,
    Popup,
    NoData,
    FloatSlider,
    ArbitraryData,
    Path,
    GroupStart,
    GroupEnd,
    Button,
}

impl EffectParamKind {
    fn code(self) -> u32 {
        match self {
            Self::Layer => 0,
            Self::IntSlider => 1,
            Self::FixedSlider => 2,
            Self::Angle => 3,
            Self::Checkbox => 4,
            Self::Color => 5,
            Self::Point => 6,
            Self::Popup => 7,
            Self::NoData => 9,
            Self::FloatSlider => 10,
            Self::ArbitraryData => 11,
            Self::Path => 12,
            Self::GroupStart => 13,
            Self::GroupEnd => 14,
            Self::Button => 15,
        }
    }
}

/// A parameter default value.
#[derive(Debug, Clone, PartialEq, Default)]
pub enum EffectParamDefault {
    Float(f64),
    Int(i32),
    Bool(bool),
    Fixed(f64),
    Point([f64; 2]),
    Color([f64; 4]),
    Popup {
        index: u32,
        items: Vec<String>,
    },
    Layer(u32),
    #[default]
    None,
}

/// One definition in an effect's parameter list.
#[derive(Debug, Clone, PartialEq)]
pub struct EffectParamDefinition {
    pub match_name: String,
    pub name: String,
    pub kind: EffectParamKind,
    pub default: EffectParamDefault,
    pub min: Option<f64>,
    pub max: Option<f64>,
}

impl EffectParamDefinition {
    pub fn new(
        match_name: impl Into<String>,
        name: impl Into<String>,
        kind: EffectParamKind,
    ) -> Self {
        EffectParamDefinition {
            match_name: match_name.into(),
            name: name.into(),
            kind,
            default: EffectParamDefault::None,
            min: None,
            max: None,
        }
    }

    fn pard(&self) -> Vec<u8> {
        let default = match (&self.default, self.kind) {
            (EffectParamDefault::Float(value), _) => PardDefault::Float(*value),
            (EffectParamDefault::Int(value), _) => PardDefault::Int(*value),
            (EffectParamDefault::Bool(value), _) => PardDefault::Bool(*value),
            (EffectParamDefault::Fixed(value), _) => PardDefault::Fixed(*value),
            (EffectParamDefault::Point(value), _) => PardDefault::Point(*value),
            (EffectParamDefault::Color(value), _) => PardDefault::Color(*value),
            (EffectParamDefault::Popup { index, items }, _) => PardDefault::Popup {
                index: *index,
                count: items.len() as u32,
            },
            (EffectParamDefault::Layer(id), _) => PardDefault::Layer(*id),
            (EffectParamDefault::None, EffectParamKind::Checkbox) => PardDefault::Bool(false),
            (EffectParamDefault::None, _) => PardDefault::Float(0.0),
        };
        pard(self.kind.code(), &self.name, default, self.min, self.max)
    }

    fn chunks(&self) -> Vec<Chunk> {
        let mut chunks = vec![tdmn(&self.match_name), data(b"pard", self.pard())];
        let pdnm = match &self.default {
            EffectParamDefault::Popup { items, .. } => Some(items.join("|")),
            EffectParamDefault::Bool(_) | EffectParamDefault::None
                if matches!(
                    self.kind,
                    EffectParamKind::Checkbox | EffectParamKind::Button
                ) =>
            {
                Some(self.name.clone())
            }
            _ if matches!(self.kind, EffectParamKind::Button) => Some(self.name.clone()),
            _ => None,
        };
        if let Some(label) = pdnm {
            chunks.push(nested(b"pdnm", vec![text(b"Utf8", &label)]));
        }
        chunks
    }
}

fn par_t_chunk(params: &[EffectParamDefinition]) -> Chunk {
    let mut children = vec![data(
        b"parn",
        ((params.len() + 1) as u32).to_be_bytes().to_vec(),
    )];
    for param in params {
        children.extend(param.chunks());
    }
    children.push(tdmn("ADBE Effect Built In Params"));
    children.push(data(
        b"pard",
        pard(9, "", PardDefault::Float(0.0), None, None),
    ));
    list(b"parT", children)
}

/// A project-level effect definition (`EfdG`/`EfDf`).
#[derive(Debug, Clone, PartialEq)]
pub struct EffectDefinition {
    pub match_name: String,
    pub display_name: String,
    pub params: Vec<EffectParamDefinition>,
}

impl EffectDefinition {
    pub fn new(match_name: impl Into<String>, display_name: impl Into<String>) -> Self {
        EffectDefinition {
            match_name: match_name.into(),
            display_name: display_name.into(),
            params: Vec::new(),
        }
    }

    fn efdf_chunk(&self, timebase: &Timebase) -> Chunk {
        let sspc = effect_sspc_chunk(
            &self.display_name,
            Some(&self.params),
            &default_param_values(&self.params),
            true,
            timebase,
            true,
        );
        list(b"EfDf", vec![tdmn(&self.match_name), sspc])
    }
}

fn default_param_values(params: &[EffectParamDefinition]) -> Vec<EffectParamValue> {
    params
        .iter()
        .map(|param| {
            let values = match &param.default {
                EffectParamDefault::Float(v) => vec![*v],
                EffectParamDefault::Int(v) => vec![f64::from(*v)],
                EffectParamDefault::Bool(v) => vec![f64::from(u8::from(*v))],
                EffectParamDefault::Fixed(v) => vec![*v],
                EffectParamDefault::Point(v) => vec![v[0], v[1]],
                EffectParamDefault::Color(v) => v.to_vec(),
                EffectParamDefault::Popup { index, .. } => vec![f64::from(*index)],
                EffectParamDefault::Layer(id) => vec![f64::from(*id)],
                EffectParamDefault::None => vec![0.0],
            };
            EffectParamValue::new(&param.match_name, values)
        })
        .collect()
}

fn effect_tdb4_bytes(
    kind: u32,
    dims: usize,
    timebase: &Timebase,
    expression: Option<&str>,
    animated: bool,
) -> Vec<u8> {
    let mut header = vec![0u8; 124];
    header[0..2].copy_from_slice(&0xdb99u16.to_be_bytes());
    header[2..4].copy_from_slice(&(dims.max(1) as u16).to_be_bytes());
    header[12..16].copy_from_slice(&timebase.internal_timebase().to_be_bytes());
    header[16..24].copy_from_slice(&0.0001f64.to_be_bytes());
    for at in [24usize, 32, 40, 48] {
        header[at..at + 8].copy_from_slice(&1.0f64.to_be_bytes());
    }
    let mut spatial_static = 1u8;
    let mut pad2a = 0u16;
    let hint_type: u16;
    let mut hint_flag = 0u8;
    let mut cvot = 0u8;
    let mut no_value = 0u8;
    let type_flags: u8;
    let category: u8;
    let mut reserved_48 = 0u32;
    let mut spatial_marker = 0u8;
    match kind {
        0 => {
            hint_type = 1;
            type_flags = 4;
            category = 4;
            reserved_48 = 0x8000_0000;
        }
        1 => {
            hint_type = 0xffff;
            hint_flag = 0xff;
            cvot = 0xff;
            type_flags = 4;
            category = 4;
        }
        2 | 3 => {
            hint_type = 0xffff;
            hint_flag = 0xff;
            cvot = 0xff;
            type_flags = 4;
            category = 6;
        }
        4 => {
            hint_type = 1;
            cvot = 4;
            type_flags = 4;
            category = 4;
        }
        5 => {
            spatial_static = 7;
            pad2a = 1;
            hint_type = 2;
            hint_flag = 0xff;
            cvot = 0xff;
            type_flags = 1;
            category = 1;
            spatial_marker = 1;
        }
        6 | 18 => {
            spatial_static = 15;
            pad2a = 3;
            hint_type = 0xffff;
            hint_flag = 0xff;
            cvot = 0xff;
            type_flags = if kind == 18 { 8 } else { 4 };
            category = if kind == 18 { 9 } else { 6 };
            spatial_marker = 1;
        }
        7 => {
            hint_type = 1;
            cvot = 4;
            type_flags = 4;
            category = 4;
        }
        9 => {
            hint_type = 1;
            type_flags = 8;
            category = 9;
            reserved_48 = 0x8000_0000;
        }
        10 => {
            hint_type = 0xffff;
            hint_flag = 0xff;
            cvot = 0xff;
            type_flags = 8;
            category = 9;
        }
        11 => {
            spatial_static = 7;
            pad2a = 1;
            hint_type = 6;
            hint_flag = 0;
            cvot = 7;
            no_value = 1;
            type_flags = 8;
            category = 0;
            spatial_marker = 1;
        }
        12 => {
            hint_type = 1;
            type_flags = 4;
            category = 4;
            reserved_48 = 0x8000_0000;
        }
        13..=15 => {
            hint_type = 1;
            type_flags = 8;
            category = 9;
            reserved_48 = 0x8000_0000;
        }
        _ => {
            hint_type = 1;
            type_flags = 8;
            category = 9;
            reserved_48 = 0x8000_0000;
        }
    }
    header[5] = if animated { 0 } else { spatial_static };
    if animated {
        header[68] = 1;
    }
    header[6..8].copy_from_slice(&pad2a.to_be_bytes());
    header[8..10].copy_from_slice(&hint_type.to_be_bytes());
    header[10] = hint_flag;
    header[11] = cvot;
    header[57] = no_value;
    header[59] = type_flags;
    header[60] = category;
    header[72..76].copy_from_slice(&reserved_48.to_be_bytes());
    header[79] = spatial_marker;
    if expression.is_some() {
        header[119] = 0;
        header[120] = 1;
    }
    header
}

fn effect_cdat(kind: u32, values: &[f64]) -> Vec<u8> {
    if kind == 11 {
        return vec![0u8; 4];
    }
    let (dims, per_dim, numeric) = match kind {
        5 => (4usize, 3usize, true),
        6 => (2, 3, true),
        18 => (3, 3, true),
        0 | 9 | 12 | 13 | 14 | 15 => (1, 5, false),
        _ => (values.len().max(1), 5, true),
    };
    let count = dims * per_dim;
    let mut out = Vec::with_capacity(count * 8);
    for index in 0..count {
        let value = if numeric {
            values.get(index).copied().unwrap_or(0.0)
        } else {
            0.0
        };
        out.extend_from_slice(&value.to_be_bytes());
    }
    out
}

#[allow(clippy::too_many_arguments)]
fn effect_scalar_animated_chunk(
    kind: u32,
    label: Option<&str>,
    keys: &[crate::build_spec::KeyframeSpec],
    defaults: &[f64],
    min: Option<f64>,
    max: Option<f64>,
    timebase: &Timebase,
    expression: Option<&str>,
) -> Chunk {
    let default = defaults.first().copied().unwrap_or(0.0);
    let mut sorted: Vec<&crate::build_spec::KeyframeSpec> = keys.iter().collect();
    sorted.sort_by(|a, b| a.time_ms.total_cmp(&b.time_ms));
    let record_size = 48usize;
    let mut records = Vec::with_capacity(sorted.len());
    for key in &sorted {
        let mut record = vec![0u8; record_size];
        let units = if key.time_ms.is_finite() {
            timebase.tick_units(key.time_ms)
        } else {
            0
        };
        record[0..4].copy_from_slice(&units.to_be_bytes());
        record[4] = interpolation_code(key.in_interpolation);
        record[5] = interpolation_code(key.out_interpolation);
        let mut flags = (u16::from(key.label) & 0x001f) << 6;
        if key.temporal_continuous {
            flags |= 0x0008;
        }
        if key.temporal_auto_bezier {
            flags |= 0x0010;
        }
        if key.roving {
            flags |= 0x0020;
        }
        record[6..8].copy_from_slice(&flags.to_be_bytes());
        let value = key.value.first().copied().unwrap_or(default);
        let in_speed = key.in_speed.first().copied().unwrap_or(0.0);
        let in_influence = key.in_influence.first().copied().unwrap_or(0.0);
        let out_speed = key.out_speed.first().copied().unwrap_or(0.0);
        let out_influence = key.out_influence.first().copied().unwrap_or(0.0);
        record[8..16].copy_from_slice(&value.to_be_bytes());
        record[16..24].copy_from_slice(&in_speed.to_be_bytes());
        record[24..32].copy_from_slice(&in_influence.to_be_bytes());
        record[32..40].copy_from_slice(&out_speed.to_be_bytes());
        record[40..48].copy_from_slice(&out_influence.to_be_bytes());
        records.push(record);
    }
    let key_list = key_list_records(record_size as u32, sorted.len() as u32, records);
    let header = effect_tdb4_bytes(kind, 1, timebase, expression, true);
    let mut children = vec![
        data(b"tdsb", vec![0, 0, 0, 1]),
        tdsn(label.unwrap_or("-_0_/-")),
        data(b"tdb4", header),
        key_list,
    ];
    if let Some(expression) = expression {
        children.push(text(b"Utf8", expression));
    }
    if matches!(kind, 1 | 2 | 10) {
        let low = min.unwrap_or(0.0);
        let high = max.unwrap_or(0.0);
        children.push(data(b"tdum", low.to_be_bytes().to_vec()));
        children.push(data(b"tduM", high.to_be_bytes().to_vec()));
    }
    list(b"tdbs", children)
}

#[allow(clippy::too_many_arguments)]
fn effect_property_chunk(
    kind: u32,
    label: Option<&str>,
    values: &[f64],
    keys: &[crate::build_spec::KeyframeSpec],
    min: Option<f64>,
    max: Option<f64>,
    timebase: &Timebase,
    expression: Option<&str>,
    arbitrary: Option<&[u8]>,
) -> (Chunk, Option<Chunk>) {
    if kind == 5 {
        // Colour parameters use the same native colour `tdb4` header and
        // 152-byte keyframe records as layer properties.
        let chunk = if keys.is_empty() {
            crate::build_chunks::property_static_kind(
                Some("ADBE Fill-0002"),
                values,
                timebase,
                expression,
                PropKind::Color,
            )
        } else {
            property_animated_kind(
                Some("ADBE Fill-0002"),
                keys,
                values,
                timebase,
                expression,
                PropKind::Color,
            )
        };
        return (chunk, None);
    }
    let dims = match kind {
        6 => 2,
        18 => 3,
        _ => values.len().max(1),
    };
    let scalar_animated = !keys.is_empty() && dims == 1 && matches!(kind, 1 | 2 | 3 | 10);
    if scalar_animated {
        return (
            effect_scalar_animated_chunk(kind, label, keys, values, min, max, timebase, expression),
            None,
        );
    }
    let header = effect_tdb4_bytes(kind, dims, timebase, expression, false);
    let mut children = vec![
        data(b"tdsb", vec![0, 0, 0, 1]),
        tdsn(label.unwrap_or("-_0_/-")),
        data(b"tdb4", header),
        data(b"cdat", effect_cdat(kind, values)),
    ];
    if let Some(expression) = expression {
        children.push(text(b"Utf8", expression));
    }
    match kind {
        0 => {
            let id = values
                .first()
                .copied()
                .unwrap_or(0.0)
                .round()
                .clamp(0.0, f64::from(u32::MAX)) as u32;
            children.push(data(b"tdpi", id.to_be_bytes().to_vec()));
            children.push(data(b"tdps", 0u32.to_be_bytes().to_vec()));
        }
        12 => {
            let id = values
                .first()
                .copied()
                .unwrap_or(0.0)
                .round()
                .clamp(0.0, f64::from(u32::MAX)) as u32;
            children.push(data(b"tdli", id.to_be_bytes().to_vec()));
        }
        _ => {}
    }
    if matches!(kind, 1 | 2 | 10) {
        let low = min.unwrap_or(0.0);
        let high = max.unwrap_or(0.0);
        children.push(data(b"tdum", low.to_be_bytes().to_vec()));
        children.push(data(b"tduM", high.to_be_bytes().to_vec()));
    }
    let extra = (kind == 11).then(|| {
        let mut children = Vec::new();
        if let Some(bytes) = arbitrary {
            children.push(data(b"aRbp", bytes.to_vec()));
        }
        list(b"aRbs", children)
    });
    (list(b"tdbs", children), extra)
}

pub(super) fn effect_sspc_chunk(
    display_name: &str,
    definitions: Option<&[EffectParamDefinition]>,
    params: &[EffectParamValue],
    enabled: bool,
    timebase: &Timebase,
    definition: bool,
) -> Chunk {
    let mut sspc = vec![fnam(display_name)];
    if let Some(defs) = definitions {
        if !defs.is_empty() {
            sspc.push(par_t_chunk(defs));
        }
    }
    let mut values = vec![
        data(b"tdsb", u32::from(enabled).to_be_bytes().to_vec()),
        tdsn("-_0_/-"),
    ];
    for param in params {
        let definition =
            definitions.and_then(|defs| defs.iter().find(|def| def.match_name == param.match_name));
        let kind = definition.map_or(10, |def| def.kind.code());
        values.push(tdmn(&param.match_name));
        let (stream, extra) = effect_property_chunk(
            kind,
            definition.map(|def| def.name.as_str()),
            &param.values,
            &param.keyframes,
            definition.and_then(|def| def.min),
            definition.and_then(|def| def.max),
            timebase,
            param.expression.as_deref(),
            param.arbitrary.as_deref(),
        );
        values.push(stream);
        if let Some(extra) = extra {
            values.push(extra);
        }
    }
    values.push(tdmn("ADBE Effect Built In Params"));
    values.push(tdgp_named(Some("Compositing Options"), vec![], vec![]));
    values.push(tdmn("ADBE Group End"));
    sspc.push(list(b"tdgp", values));
    sspc.push(data(b"pgui", vec![0u8; 16]));
    if definition {
        // Project-level `EfDf` definitions end with the effect label flag.
        sspc.push(data(b"elab", vec![0xff]));
    }
    list(b"sspc", sspc)
}

pub(crate) fn effect_definitions_chunk(
    definitions: &[EffectDefinition],
    timebase: &Timebase,
) -> Chunk {
    let mut children = vec![data(b"EfDC", vec![1, 0, 0, 0])];
    children.extend(
        definitions
            .iter()
            .map(|definition| definition.efdf_chunk(timebase)),
    );
    list(b"EfdG", children)
}

/// A stored parameter value on an effect instance.
#[derive(Debug, Clone, PartialEq)]
pub struct EffectParamValue {
    pub match_name: String,
    pub values: Vec<f64>,
    /// Animated keyframes for the parameter; empty keeps it static.
    pub keyframes: Vec<crate::build_spec::KeyframeSpec>,
    pub expression: Option<String>,
    pub arbitrary: Option<Vec<u8>>,
}

impl EffectParamValue {
    pub fn new(match_name: impl Into<String>, values: Vec<f64>) -> Self {
        EffectParamValue {
            match_name: match_name.into(),
            values,
            keyframes: Vec::new(),
            expression: None,
            arbitrary: None,
        }
    }

    pub fn with_keyframes(mut self, keyframes: Vec<crate::build_spec::KeyframeSpec>) -> Self {
        self.keyframes = keyframes;
        self
    }
}

/// An effect instance on a layer (`LIST sspc`).
#[derive(Debug, Clone, PartialEq)]
pub struct EffectInstance {
    pub match_name: String,
    pub display_name: String,
    pub enabled: bool,
    pub params: Vec<EffectParamValue>,
    pub definitions: Vec<EffectParamDefinition>,
}

impl EffectInstance {
    pub fn new(match_name: impl Into<String>, display_name: impl Into<String>) -> Self {
        EffectInstance {
            match_name: match_name.into(),
            display_name: display_name.into(),
            enabled: true,
            params: Vec::new(),
            definitions: Vec::new(),
        }
    }

    pub(super) fn chunk_with_project(
        &self,
        timebase: &Timebase,
        project_definitions: &[EffectDefinition],
    ) -> Chunk {
        let definitions = if self.definitions.is_empty() {
            project_definitions
                .iter()
                .find(|definition| definition.match_name == self.match_name)
                .map(|definition| definition.params.as_slice())
        } else {
            Some(self.definitions.as_slice())
        };
        effect_sspc_chunk(
            &self.display_name,
            definitions,
            &self.params,
            self.enabled,
            timebase,
            false,
        )
    }
}
