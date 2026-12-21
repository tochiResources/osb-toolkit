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

fn utf16_ps(text: &str) -> Vec<u8> {
    let mut out = b"(\xfe\xff".to_vec();
    for unit in text.encode_utf16() {
        out.extend_from_slice(&unit.to_be_bytes());
    }
    out.push(b')');
    out
}

fn bool_word(flag: bool) -> &'static str {
    if flag {
        "true"
    } else {
        "false"
    }
}

impl TextDocumentSpec {
    /// Encode the PostScript-like `btdk` dictionary body.
    pub fn dictionary(&self) -> Vec<u8> {
        let raw = format!("{}\r", self.text);
        let run_len = raw.encode_utf16().count();
        let mut doc = Vec::new();
        doc.extend_from_slice(b" /0 << /1 << /0 [ << /0 << /0 << /0 ");
        doc.extend_from_slice(&utf16_ps(&self.font));
        doc.extend_from_slice(b" >> >> >> ] >>");
        if let Some([left, top, width, height]) = self.text_box {
            let right = left + width;
            let bottom = top + height;
            let coords = format!("{left} {top} {right} {top} {right} {bottom} {left} {bottom}");
            doc.extend_from_slice(
                format!(
                    " /8 << /0 [ << /0 << /2 << /0 1 /1 2 >> /1 << /0 [{coords}] >> >> >> ] >>"
                )
                .as_bytes(),
            );
        }
        doc.extend_from_slice(b" >> /1 << /1 [ << /0 << /0 ");
        doc.extend_from_slice(&utf16_ps(&raw));
        doc.extend_from_slice(
            format!(
                " /5 << /0 [ << /1 {run_len} /0 << /0 << /5 << /0 {} >> >> >> >> ] >>",
                self.justification
            )
            .as_bytes(),
        );
        doc.extend_from_slice(
            format!(
                " /6 << /0 [ << /1 {run_len} /0 << /0 << /0 << /6 << /0 0 /1 {} /53 << /0 << /1 [{} {} {} {}] >> >> \
/8 {} /2 {} /3 {} /4 false /5 {} /6 {} /7 {} /9 {} /11 1 /12 {} /13 {} /18 false /35 2 /36 {} /52 true /56 true /57 false /58 true /62 1 /63 1 /70 1 >> >> >> >> >> ] >>",
                self.font_size,
                self.fill_argb[0],
                self.fill_argb[1],
                self.fill_argb[2],
                self.fill_argb[3],
                self.tracking,
                bool_word(self.faux_bold),
                bool_word(self.faux_italic),
                self.leading,
                self.horizontal_scale,
                self.vertical_scale,
                self.baseline_shift,
                self.caps,
                self.baseline,
                self.tsume,
            )
            .as_bytes(),
        );
        doc.extend_from_slice(b" /8 << /0 [");
        for (length, amount) in &self.kerning {
            doc.extend_from_slice(format!(" << /1 {length} /0 << /0 {amount} >> >>").as_bytes());
        }
        doc.extend_from_slice(b" ] >> >> >> ] >>");
        doc
    }

    pub(super) fn text_group_chunk(&self) -> Chunk {
        let btdk = opaque_list(b"btdk", self.dictionary());
        let btds = list(b"btds", vec![btdk]);
        list(b"tdgp", vec![tdmn("ADBE Text Document"), btds])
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
        let mut inner = vec![tdsn(&animator.name)];
        for (name, values) in &animator.properties {
            inner.push(tdmn(name));
            inner.push(property_static(values, timebase, None, false));
        }
        children.push(tdmn("ADBE Text Animator"));
        children.push(list(b"tdgp", inner));
    }
    Some(list(b"tdgp", children))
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
        if let EffectParamDefault::Popup { items, .. } = &self.default {
            if !items.is_empty() {
                chunks.push(nested(b"pdnm", vec![text(b"Utf8", &items.join("|"))]));
            }
        }
        chunks
    }
}

fn par_t_chunk(params: &[EffectParamDefinition]) -> Chunk {
    let mut children = vec![data(b"parn", (params.len() as u32).to_be_bytes().to_vec())];
    for param in params {
        children.extend(param.chunks());
    }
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

    fn efdf_chunk(&self) -> Chunk {
        let sspc = list(
            b"sspc",
            vec![fnam(&self.display_name), par_t_chunk(&self.params)],
        );
        list(b"EfDf", vec![tdmn(&self.match_name), sspc])
    }
}

pub(crate) fn effect_definitions_chunk(definitions: &[EffectDefinition]) -> Chunk {
    list(
        b"EfdG",
        definitions
            .iter()
            .map(EffectDefinition::efdf_chunk)
            .collect(),
    )
}

/// A stored parameter value on an effect instance.
#[derive(Debug, Clone, PartialEq)]
pub struct EffectParamValue {
    pub match_name: String,
    pub values: Vec<f64>,
    pub expression: Option<String>,
    pub arbitrary: Option<Vec<u8>>,
}

impl EffectParamValue {
    pub fn new(match_name: impl Into<String>, values: Vec<f64>) -> Self {
        EffectParamValue {
            match_name: match_name.into(),
            values,
            expression: None,
            arbitrary: None,
        }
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

    pub(super) fn chunk(&self, timebase: &Timebase) -> Chunk {
        let mut sspc = vec![fnam(&self.display_name)];
        if !self.definitions.is_empty() {
            sspc.push(par_t_chunk(&self.definitions));
        }
        let mut values = vec![data(
            b"tdsb",
            u32::from(self.enabled).to_be_bytes().to_vec(),
        )];
        for param in &self.params {
            values.push(tdmn(&param.match_name));
            values.push(property_static(
                &param.values,
                timebase,
                param.expression.as_deref(),
                false,
            ));
            if let Some(bytes) = &param.arbitrary {
                values.push(list(b"aRbs", vec![data(b"aRbp", bytes.clone())]));
            }
        }
        sspc.push(list(b"tdgp", values));
        list(b"sspc", sspc)
    }
}
