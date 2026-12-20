//! Effect instances, parameter definitions and parameter values.

use std::collections::HashMap;

use super::bytes::{array, be_f32, be_f64, be_i32, be_u16, be_u32, cstr, text, until_nul};
use super::keys::KeyList;
use super::node::Node;
use super::project::{Layer, Project, PropGroup, PropNode, Property};

/// The parameter type (`pard` `u32` at byte 12).
#[derive(Debug, Clone, Copy, PartialEq, Eq)]
pub enum ParamKind {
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
    Other(u32),
}

impl ParamKind {
    fn from_u32(value: u32) -> Self {
        match value {
            0 => Self::Layer,
            1 => Self::IntSlider,
            2 => Self::FixedSlider,
            3 => Self::Angle,
            4 => Self::Checkbox,
            5 => Self::Color,
            6 => Self::Point,
            7 => Self::Popup,
            9 => Self::NoData,
            10 => Self::FloatSlider,
            11 => Self::ArbitraryData,
            12 => Self::Path,
            13 => Self::GroupStart,
            14 => Self::GroupEnd,
            15 => Self::Button,
            other => Self::Other(other),
        }
    }
}

/// A decoded parameter value.
#[derive(Debug, Clone, Copy, PartialEq)]
pub enum ParamValue {
    Number(f64),
    Bool(bool),
    Point([f64; 2]),
    Layer(u32),
    Argb([f64; 4]),
    Index(u32),
}

/// What a Layer Control points at.
#[derive(Debug, Clone, Copy, PartialEq, Eq)]
pub enum LayerRef {
    This,
    Nothing,
    Layer(u32),
}

/// Where an instance's parameter definitions come from.
#[derive(Debug, Clone, Copy, PartialEq, Eq)]
pub enum DefinitionSource {
    Instance,
    Project,
    OtherInstance,
    Missing,
}

/// An effect instance on a layer (`LIST sspc`).
#[derive(Debug, Clone)]
pub struct Effect<'f, 'a: 'f> {
    match_name: String,
    pub(crate) chunk: Node<'f, 'a>,
}

impl<'f, 'a: 'f> Effect<'f, 'a> {
    pub fn match_name(&self) -> &str {
        &self.match_name
    }

    pub fn chunk(&self) -> Node<'f, 'a> {
        self.chunk
    }

    pub fn name(&self) -> Option<String> {
        self.chunk.child(b"fnam")?.child(b"Utf8")?.bytes().map(text)
    }

    pub fn user_name(&self) -> Option<String> {
        let root = self.chunk.child_list(b"tdgp")?;
        let name = root.child(b"tdsn")?.child(b"Utf8")?.bytes().map(text)?;
        (name != "-_0_/-" && !name.is_empty()).then_some(name)
    }

    pub fn enabled(&self) -> Option<bool> {
        match be_u32(self.chunk.child_list(b"tdgp")?.child(b"tdsb")?.bytes()?, 0)? {
            1 => Some(true),
            0 => Some(false),
            _ => None,
        }
    }

    pub fn display_name(&self) -> Option<String> {
        self.user_name().or_else(|| self.name())
    }

    pub fn declared_param_count(&self) -> Option<u32> {
        be_u32(self.chunk.child_list(b"parT")?.child(b"parn")?.bytes()?, 0)
    }

    pub fn has_own_definitions(&self) -> bool {
        self.chunk
            .child_list(b"parT")
            .is_some_and(|part| part.children().any(|child| child.is(b"pard")))
    }

    pub fn value_record_names(&self) -> Vec<String> {
        let mut seen = std::collections::HashSet::new();
        self.chunk
            .child_list(b"tdgp")
            .and_then(PropGroup::from_chunk)
            .map(|group| group.entries())
            .unwrap_or_default()
            .into_iter()
            .filter(|entry| matches!(entry.node, PropNode::Property(_)))
            .map(|entry| entry.match_name)
            .filter(|name| seen.insert(name.clone()))
            .collect()
    }

    pub fn params(&self) -> Vec<EffectParam<'f, 'a>> {
        match self.chunk.child_list(b"parT") {
            Some(part) => self.params_from(part, false),
            None => Vec::new(),
        }
    }

    fn params_from(&self, part: Node<'f, 'a>, borrowed: bool) -> Vec<EffectParam<'f, 'a>> {
        let mut out: Vec<EffectParam<'f, 'a>> = Vec::new();
        let mut values: HashMap<String, Option<Property<'f, 'a>>> = HashMap::new();
        for entry in self
            .chunk
            .child_list(b"tdgp")
            .and_then(PropGroup::from_chunk)
            .map(|group| group.entries())
            .unwrap_or_default()
        {
            let stored = match entry.node {
                PropNode::Property(property) => Some(property),
                _ => None,
            };
            values.entry(entry.match_name).or_insert(stored);
        }
        let mut pending: Option<String> = None;
        for child in part.children() {
            if child.is(b"tdmn") {
                pending = child.bytes().map(|bytes| text(until_nul(bytes)));
            } else if child.is(b"pard") {
                let Some(pard) = child.bytes() else {
                    continue;
                };
                let match_name = pending.take().unwrap_or_default();
                let stored = values.get(&match_name).copied().flatten();
                out.push(EffectParam {
                    index: out.len(),
                    match_name,
                    kind: Pard(pard).kind(),
                    name: Pard(pard).name().unwrap_or_default(),
                    items: None,
                    borrowed_definition: borrowed,
                    pard,
                    stored,
                });
            } else if child.is(b"pdnm") {
                if let Some(last) = out.last_mut() {
                    if let Some(bytes) = child
                        .child(b"Utf8")
                        .and_then(Node::bytes)
                        .filter(|bytes| !bytes.is_empty())
                    {
                        last.items = Some(text(bytes).split('|').map(str::to_string).collect());
                    }
                }
            }
        }
        out
    }
}

impl<'f, 'a: 'f> Layer<'f, 'a> {
    pub fn effects(&self) -> Vec<Effect<'f, 'a>> {
        let Some(root) = self.properties() else {
            return Vec::new();
        };
        let Some(PropNode::Group(parade)) = root.get("ADBE Effect Parade") else {
            return Vec::new();
        };
        parade
            .entries()
            .into_iter()
            .filter_map(|entry| match entry.node {
                PropNode::Other(chunk) if chunk.is_list(b"sspc") => Some(Effect {
                    match_name: entry.match_name,
                    chunk,
                }),
                _ => None,
            })
            .collect()
    }
}

impl<'f, 'a: 'f> Project<'f, 'a> {
    /// Project-level effect definitions (`EfdG/EfDf`): match name and `parT`.
    pub fn effect_definitions(&self) -> Vec<(String, Node<'f, 'a>)> {
        let Some(defs) = self.effect_defs else {
            return Vec::new();
        };
        let mut out = Vec::new();
        let mut seen = std::collections::HashSet::new();
        for definition in defs.children().filter(|child| child.is_list(b"EfDf")) {
            let mut name: Option<String> = None;
            for child in definition.children() {
                if child.is(b"tdmn") {
                    name = child.bytes().map(|bytes| text(until_nul(bytes)));
                } else if child.is_list(b"sspc") {
                    if let Some(name) = name.take() {
                        if let Some(part) = child
                            .child_list(b"parT")
                            .filter(|part| part.children().any(|c| c.is(b"pard")))
                        {
                            if seen.insert(name.clone()) {
                                out.push((name, part));
                            }
                        }
                    }
                }
            }
        }
        out
    }

    pub fn definition_source(&self, effect: &Effect<'f, 'a>) -> DefinitionSource {
        if effect.has_own_definitions() {
            return DefinitionSource::Instance;
        }
        if self
            .effect_definitions()
            .iter()
            .any(|(name, _)| name == effect.match_name())
        {
            return DefinitionSource::Project;
        }
        for item in self.all_items() {
            if let Some(comp) = item.comp() {
                for layer in comp.layers() {
                    for other in layer.effects() {
                        if other.match_name() == effect.match_name() && other.has_own_definitions()
                        {
                            return DefinitionSource::OtherInstance;
                        }
                    }
                }
            }
        }
        DefinitionSource::Missing
    }

    pub fn effect_params(&self, effect: &Effect<'f, 'a>) -> Vec<EffectParam<'f, 'a>> {
        if effect.has_own_definitions() {
            return effect.params();
        }
        if let Some((_, part)) = self
            .effect_definitions()
            .into_iter()
            .find(|(name, _)| name == effect.match_name())
        {
            return effect.params_from(part, true);
        }
        for item in self.all_items() {
            if let Some(comp) = item.comp() {
                for layer in comp.layers() {
                    for other in layer.effects() {
                        if other.match_name() == effect.match_name() && other.has_own_definitions()
                        {
                            if let Some(part) = other.chunk.child_list(b"parT") {
                                return effect.params_from(part, true);
                            }
                        }
                    }
                }
            }
        }
        Vec::new()
    }
}

/// One parameter of an effect.
#[derive(Debug, Clone)]
pub struct EffectParam<'f, 'a: 'f> {
    pub index: usize,
    pub match_name: String,
    pub kind: ParamKind,
    pub name: String,
    pub items: Option<Vec<String>>,
    pub borrowed_definition: bool,
    pard: &'f [u8],
    stored: Option<Property<'f, 'a>>,
}

impl<'f, 'a: 'f> EffectParam<'f, 'a> {
    pub fn pard(&self) -> &'f [u8] {
        self.pard
    }

    pub fn stored(&self) -> Option<Property<'f, 'a>> {
        self.stored
    }

    pub fn is_animated(&self) -> bool {
        self.stored.is_some_and(|property| property.is_animated())
    }

    pub fn keys(&self) -> Option<KeyList<'f>> {
        self.stored?.keys()
    }

    pub fn stored_value(&self) -> Option<ParamValue> {
        let property = self.stored?;
        if self.kind != ParamKind::Layer && property.flags() != Some(1) {
            return None;
        }
        self.recorded_value()
    }

    pub fn recorded_value(&self) -> Option<ParamValue> {
        let property = self.stored?;
        if self.kind == ParamKind::Layer {
            return be_u32(property.chunk().child(b"tdpi")?.bytes()?, 0).map(ParamValue::Layer);
        }
        if !matches!(property.flags(), Some(1 | 3)) || property.is_animated() {
            return None;
        }
        let values = property.static_value()?;
        match self.kind {
            ParamKind::FloatSlider
            | ParamKind::FixedSlider
            | ParamKind::Angle
            | ParamKind::IntSlider => values.first().copied().map(ParamValue::Number),
            ParamKind::Checkbox => values.first().map(|value| ParamValue::Bool(*value != 0.0)),
            ParamKind::Point => {
                let [x, y] = *values.as_slice().first_chunk::<2>()?;
                Some(ParamValue::Point([x, y]))
            }
            ParamKind::Popup => {
                let index = values.first().copied()?;
                (0.0..=f64::from(u32::MAX))
                    .contains(&index)
                    .then(|| ParamValue::Index(index.round() as u32))
            }
            ParamKind::Color => {
                let [a, r, g, b] = *values.as_slice().first_chunk::<4>()?;
                Some(ParamValue::Argb([
                    a / 255.0,
                    r / 255.0,
                    g / 255.0,
                    b / 255.0,
                ]))
            }
            _ => None,
        }
    }

    pub fn pard_default(&self) -> Option<ParamValue> {
        match self.kind {
            ParamKind::Popup if self.borrowed_definition => None,
            kind => Pard(self.pard).default(kind),
        }
    }

    pub fn value(&self) -> Option<ParamValue> {
        self.recorded_value()
            .or_else(|| self.pard_default())
            .or(match self.kind {
                ParamKind::Checkbox if self.stored.is_none() => Some(ParamValue::Bool(false)),
                _ => None,
            })
    }

    pub fn is_default(&self) -> Option<bool> {
        match (self.stored, self.kind) {
            (
                _,
                ParamKind::Layer | ParamKind::Button | ParamKind::GroupStart | ParamKind::GroupEnd,
            ) => None,
            (None, _) => Some(true),
            (Some(_), ParamKind::Popup) => Some(false),
            (Some(_), _) => self
                .pard_default()
                .map(|default| Some(default == self.recorded_value().unwrap_or(default)))?,
        }
    }

    pub fn point_px(&self, layer_width: f64, layer_height: f64) -> Option<[f64; 2]> {
        match self.value()? {
            ParamValue::Point([x, y]) if self.kind == ParamKind::Point => {
                Some([x * layer_width, y * layer_height])
            }
            _ => None,
        }
    }

    pub fn layer_ref(&self, owner_layer_id: u32) -> Option<LayerRef> {
        if self.kind != ParamKind::Layer || self.index == 0 {
            return None;
        }
        match self.stored_value()? {
            ParamValue::Layer(0) => Some(LayerRef::Nothing),
            ParamValue::Layer(id) if id == owner_layer_id => Some(LayerRef::This),
            ParamValue::Layer(id) => Some(LayerRef::Layer(id)),
            _ => None,
        }
    }

    pub fn valid_max(&self) -> Option<f64> {
        Pard(self.pard).valid_max(self.kind)
    }

    pub fn valid_min(&self) -> Option<f64> {
        Pard(self.pard).valid_min(self.kind)
    }

    pub fn slider_range(&self) -> Option<(f64, f64)> {
        Pard(self.pard).slider_range(self.kind)
    }

    pub fn popup_item_count(&self) -> Option<u16> {
        Pard(self.pard).popup_item_count()
    }

    pub fn popup_selected_index(&self) -> Option<u32> {
        match self.value()? {
            ParamValue::Index(index) if self.kind == ParamKind::Popup => Some(index),
            _ => None,
        }
    }

    pub fn popup_selected_item(&self) -> Option<&str> {
        let index = usize::try_from(self.popup_selected_index()?)
            .ok()?
            .checked_sub(1)?;
        self.items.as_ref()?.get(index).map(String::as_str)
    }
}

/// A parameter definition (`pard`, 148 bytes).
#[derive(Debug, Clone, Copy)]
pub struct Pard<'f>(pub &'f [u8]);

impl Pard<'_> {
    pub fn code(self) -> Option<u32> {
        be_u32(self.0, 12)
    }

    pub fn kind(self) -> ParamKind {
        ParamKind::from_u32(self.code().unwrap_or(u32::MAX))
    }

    pub fn name(self) -> Option<String> {
        cstr(self.0, 16, 32)
    }

    pub fn default(self, kind: ParamKind) -> Option<ParamValue> {
        let pard = self.0;
        match kind {
            ParamKind::FloatSlider => be_f64(pard, 56).map(ParamValue::Number),
            ParamKind::FixedSlider | ParamKind::Angle => {
                be_i32(pard, 56).map(|value| ParamValue::Number(f64::from(value) / 65536.0))
            }
            ParamKind::IntSlider => {
                be_i32(pard, 56).map(|value| ParamValue::Number(f64::from(value)))
            }
            ParamKind::Checkbox => be_u32(pard, 56).map(|value| ParamValue::Bool(value != 0)),
            ParamKind::Popup => be_u32(pard, 56).map(ParamValue::Index),
            ParamKind::Point => {
                let point = [
                    f64::from(be_i32(pard, 56)?) / 65536.0,
                    f64::from(be_i32(pard, 60)?) / 65536.0,
                ];
                let percent = point.iter().any(|value| value.abs() > 1.0 + 1e-9);
                Some(ParamValue::Point(if percent {
                    point.map(|value| value / 100.0)
                } else {
                    point
                }))
            }
            ParamKind::Color => {
                let [a, r, g, b] = array::<4>(pard, 56)?.map(|value| f64::from(value) / 255.0);
                Some(ParamValue::Argb([a, r, g, b]))
            }
            _ => None,
        }
    }

    pub fn valid_max(self, kind: ParamKind) -> Option<f64> {
        match kind {
            ParamKind::FixedSlider => be_i32(self.0, 128).map(|value| f64::from(value) / 65536.0),
            ParamKind::FloatSlider => be_f32(self.0, 108).map(f64::from),
            ParamKind::IntSlider => be_i32(self.0, 128).map(f64::from),
            _ => None,
        }
    }

    pub fn valid_min(self, kind: ParamKind) -> Option<f64> {
        match kind {
            ParamKind::FloatSlider => be_f32(self.0, 104).map(f64::from),
            _ => None,
        }
    }

    pub fn slider_range(self, kind: ParamKind) -> Option<(f64, f64)> {
        match kind {
            ParamKind::FloatSlider => Some((
                f64::from(be_f32(self.0, 112)?),
                f64::from(be_f32(self.0, 116)?),
            )),
            ParamKind::FixedSlider => Some((
                f64::from(be_i32(self.0, 132)?) / 65536.0,
                f64::from(be_i32(self.0, 136)?) / 65536.0,
            )),
            ParamKind::IntSlider => Some((
                f64::from(be_i32(self.0, 132)?),
                f64::from(be_i32(self.0, 136)?),
            )),
            _ => None,
        }
    }

    pub fn popup_item_count(self) -> Option<u16> {
        be_u16(self.0, 60)
    }
}
