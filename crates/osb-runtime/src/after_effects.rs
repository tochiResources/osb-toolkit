//! After Effects projects in storyboard units.
//!
//! [`AeProject`] is the one After Effects model the toolkit works with. It is built
//! either from a statically parsed `.aep`/`.aepx` file ([`AeProject::from_parsed`],
//! via `osb-ae`) or from the rows a live After Effects extraction writes
//! (the `compositions`/`layers`/`keyframes` tables of a project database, [`AeLiveSnapshot`]).
//! Both are normalized to the same units, so everything downstream
//! (`ImportPlan.fromAeProject`) is source-agnostic:
//!
//! - times are composition milliseconds;
//! - positions are osu! storyboard coordinates (the 640x480 playfield, centred in
//!   the composition), and scales are factors (`1` = 100%) relative to that field;
//! - opacity is a fraction (`0..=1`) and rotation is in radians;
//! - colors are `#rrggbb` text values.

use std::collections::HashMap;

use serde::{Deserialize, Serialize};
use utoipa::ToSchema;

use crate::animations::{CubicBezierEasing, OsbEasing};
use crate::storyboarding::{OsbLayer, OsbOrigin};

/// The kind of a project item.
#[derive(Debug, Clone, Copy, PartialEq, Eq, Default, Serialize, Deserialize, ToSchema)]
#[serde(rename_all = "camelCase")]
pub enum AeItemKind {
    /// A project folder.
    Folder,
    /// A composition.
    #[default]
    Composition,
    /// A footage item (file, solid or placeholder).
    Footage,
}

/// An After Effects layer type (the `layer_type` values of a project database).
#[derive(Debug, Clone, Copy, PartialEq, Eq, Default, Serialize, Deserialize, ToSchema)]
pub enum AeLayerType {
    /// A nested composition.
    Composition,
    /// A shape layer.
    Shape,
    /// A text layer.
    Text,
    /// A null object.
    NullLayer,
    /// An adjustment layer.
    Adjustment,
    /// A camera.
    Camera,
    /// A light.
    Light,
    /// A solid.
    Solid,
    /// A missing-footage placeholder.
    Placeholder,
    /// A still image.
    #[default]
    Image,
    /// A video.
    Video,
    /// An image sequence (written as an `Animation`).
    Sequence,
    /// A 3D model layer.
    #[serde(rename = "3D")]
    ThreeD,
    /// An audio layer (written as a `Sample`).
    Audio,
    /// A vector (AI/SVG) layer.
    Vector,
    /// A script layer.
    Script,
    /// A JSON data layer.
    #[serde(rename = "JSON")]
    Json,
    /// A motion-graphics JSON data layer.
    #[serde(rename = "mgJSON")]
    MgJson,
    /// A CSV data layer.
    #[serde(rename = "CSV")]
    Csv,
    /// A text data layer.
    #[serde(rename = "TXT")]
    Txt,
}

impl AeLayerType {
    /// Whether layers of this type can be written to a storyboard.
    pub fn is_supported(self) -> bool {
        !matches!(
            self,
            Self::Adjustment
                | Self::Light
                | Self::Placeholder
                | Self::Video
                | Self::Camera
                | Self::ThreeD
                | Self::Vector
                | Self::Script
                | Self::Json
                | Self::MgJson
                | Self::Csv
                | Self::Txt
        )
    }
}

/// One keyframe of an [`AeChannel`], in storyboard units.
#[derive(Debug, Clone, PartialEq, Default, Serialize, Deserialize, ToSchema)]
#[serde(rename_all = "camelCase")]
pub struct AeKeyframe {
    /// The composition time in milliseconds.
    pub time: f64,
    /// The keyframe value in storyboard units (pixels, scale factor, radians or opacity).
    #[serde(default)]
    pub value: f64,
    /// The text value (`#rrggbb` for colors), when the channel is not numeric.
    #[serde(default, skip_serializing_if = "Option::is_none")]
    pub text: Option<String>,
    /// The named easing of the segment that starts at this keyframe.
    #[serde(default)]
    pub easing: OsbEasing,
    /// The exact After Effects temporal ease of that segment, when known.
    #[serde(default, skip_serializing_if = "Option::is_none")]
    pub bezier: Option<CubicBezierEasing>,
    /// Whether the segment holds its value (no interpolation).
    #[serde(default)]
    pub hold: bool,
}

/// An animatable layer property axis (`position`/`x`, `opacity`, `fillColor`, ...).
#[derive(Debug, Clone, PartialEq, Default, Serialize, Deserialize, ToSchema)]
#[serde(rename_all = "camelCase")]
pub struct AeChannel {
    /// The property (`anchorPoint`, `position`, `scale`, `rotation`, `opacity`,
    /// `fillColor`, `strokeColor`, or an After Effects match name).
    pub property: String,
    /// The axis (`""`, `x`, `y` or `z`).
    #[serde(default)]
    pub axis: String,
    /// The keyframes in time order; a static property has a single keyframe.
    pub keyframes: Vec<AeKeyframe>,
}

/// A composition layer.
#[derive(Debug, Clone, PartialEq, Default, Serialize, Deserialize, ToSchema)]
#[serde(rename_all = "camelCase")]
pub struct AeLayer {
    /// The layer id (unique within the project).
    pub id: u32,
    /// The 1-based layer index in its composition.
    pub index: u32,
    /// The layer name.
    pub name: String,
    /// The layer type.
    pub layer_type: AeLayerType,
    /// The source item id, when the layer draws one.
    #[serde(default, skip_serializing_if = "Option::is_none")]
    pub source_id: Option<u32>,
    /// The parent layer id.
    #[serde(default, skip_serializing_if = "Option::is_none")]
    pub parent_id: Option<u32>,
    /// The source asset path (relative to the project), when known.
    #[serde(default, skip_serializing_if = "Option::is_none")]
    pub path: Option<String>,
    /// The storyboard layer assigned to this layer, when one was assigned.
    #[serde(default, skip_serializing_if = "Option::is_none")]
    pub osb_layer: Option<OsbLayer>,
    /// The sprite origin.
    #[serde(default)]
    pub origin: OsbOrigin,
    /// The composition in point in milliseconds.
    pub start_time: f64,
    /// The composition out point in milliseconds.
    pub end_time: f64,
    /// Whether the layer is visible (video enabled).
    #[serde(default = "default_true")]
    pub visible: bool,
    /// Whether the layer blends additively.
    #[serde(default)]
    pub additive: bool,
    /// Whether the layer's audio is enabled.
    #[serde(default)]
    pub audio_enabled: bool,
    /// Whether the layer is a 3D layer.
    #[serde(default)]
    pub three_d: bool,
    /// Whether the layer's frames are auto-generated (written as an `Animation`).
    #[serde(default)]
    pub auto_gen: bool,
    /// The source frame rate, for sequences.
    #[serde(default, skip_serializing_if = "Option::is_none")]
    pub frame_rate: Option<f64>,
    /// The raw After Effects blending-mode code (static projects only).
    #[serde(default)]
    pub blending_mode: u8,
    /// The animatable property axes.
    #[serde(default)]
    pub channels: Vec<AeChannel>,
}

fn default_true() -> bool {
    true
}

/// A project item: a folder, composition or footage.
#[derive(Debug, Clone, PartialEq, Default, Serialize, Deserialize, ToSchema)]
#[serde(rename_all = "camelCase")]
pub struct AeItem {
    /// The project-wide item id.
    pub id: u32,
    /// The item name.
    pub name: String,
    /// The item kind.
    pub kind: AeItemKind,
    /// The containing folder's id.
    #[serde(default, skip_serializing_if = "Option::is_none")]
    pub parent_id: Option<u32>,
    /// The width in pixels (compositions and footage).
    #[serde(default)]
    pub width: u32,
    /// The height in pixels (compositions and footage).
    #[serde(default)]
    pub height: u32,
    /// The frame rate (compositions and footage).
    #[serde(default)]
    pub frame_rate: f64,
    /// The duration in milliseconds (compositions and footage).
    #[serde(default)]
    pub duration: f64,
    /// Whether the footage is a solid.
    #[serde(default)]
    pub solid: bool,
    /// The composition's layers, top to bottom.
    #[serde(default)]
    pub layers: Vec<AeLayer>,
}

/// The default intensity of After Effects custom (bezier) easings. AeBrew
/// warps them with an exponent of `2 × 2.3`; this is the same exponent in
/// [`CubicBezierEasing::intensity`] units, which matches After Effects'
/// speed/influence curves closely.
pub const AE_EASING_INTENSITY: f64 = 4.6;

/// How After Effects keyframes are turned into toolkit keyframes.
#[derive(Debug, Clone, Copy, PartialEq, Default, Serialize, Deserialize, ToSchema)]
#[serde(rename_all = "camelCase")]
pub struct AeParseOptions {
    /// The intensity of custom (bezier) easings; [`AE_EASING_INTENSITY`] by
    /// default. `1` keeps the plain bezier curve.
    #[serde(default, skip_serializing_if = "Option::is_none")]
    pub easing_intensity: Option<f64>,
    /// Whether segments keep their exact After Effects curve (`true` by
    /// default); `false` uses the named easing instead (linear when none).
    #[serde(default, skip_serializing_if = "Option::is_none")]
    pub custom_easing: Option<bool>,
}

/// An After Effects project in storyboard units.
#[derive(Debug, Clone, PartialEq, Default, Serialize, Deserialize, ToSchema)]
#[serde(rename_all = "camelCase")]
pub struct AeProject {
    /// The expression engine (`javascript-1.0`/`extendscript`), when known.
    #[serde(default)]
    pub expression_engine: String,
    /// Bits per channel (8, 16 or 32).
    #[serde(default = "default_bit_depth")]
    pub bit_depth: u8,
    /// Every item, depth-first; folders, compositions and footage.
    pub items: Vec<AeItem>,
}

fn default_bit_depth() -> u8 {
    8
}

impl AeProject {
    /// The project's compositions.
    pub fn compositions(&self) -> impl Iterator<Item = &AeItem> {
        self.items
            .iter()
            .filter(|item| item.kind == AeItemKind::Composition)
    }
}

// ---------------------------------------------------------------------------
// Live extraction rows
// ---------------------------------------------------------------------------

/// A `compositions` row of a live After Effects extraction.
#[derive(Debug, Clone, PartialEq, Default, Serialize, Deserialize, ToSchema)]
#[serde(rename_all = "snake_case", default)]
pub struct AeCompositionRow {
    /// The row id (referenced by `AeLayerRow.comp_id`).
    pub id: u32,
    /// The composition name.
    pub name: String,
    /// The After Effects item id.
    pub comp_id: i64,
    /// The duration in milliseconds.
    pub duration_ms: f64,
    /// The frame rate.
    pub frame_rate: f64,
    /// The width in pixels.
    pub width: u32,
    /// The height in pixels.
    pub height: u32,
}

/// A `layers` row of a live After Effects extraction.
#[derive(Debug, Clone, PartialEq, Serialize, Deserialize, ToSchema)]
#[serde(rename_all = "snake_case", default)]
pub struct AeLayerRow {
    /// The row id (referenced by `AeKeyframeRow.layer_id`).
    pub id: u32,
    /// The composition row id.
    pub comp_id: u32,
    /// The layer index.
    pub layer_index: f64,
    /// The source name.
    pub name: String,
    /// The layer name.
    pub layer_name: String,
    /// The stored asset path.
    pub path: Option<String>,
    /// The layer type.
    pub layer_type: AeLayerType,
    /// The assigned storyboard layer.
    pub layer_kind: Option<OsbLayer>,
    /// The in point in milliseconds.
    pub start_ms: f64,
    /// The out point in milliseconds.
    pub end_ms: f64,
    /// Whether the layer is visible.
    pub visible: bool,
    /// Whether the layer blends additively.
    pub additive: bool,
    /// Whether the layer's audio is enabled.
    pub audio_enabled: bool,
    /// The parent layer row id.
    pub parent_layer_id: Option<u32>,
    /// Whether the frames are auto-generated.
    pub auto_gen: bool,
    /// The source frame rate.
    pub frame_rate: Option<f64>,
    /// Whether the layer is 3D.
    pub three_d: bool,
    /// The sprite origin.
    pub origin: OsbOrigin,
}

impl Default for AeLayerRow {
    fn default() -> Self {
        Self {
            id: 0,
            comp_id: 0,
            layer_index: 0.0,
            name: String::new(),
            layer_name: String::new(),
            path: None,
            layer_type: AeLayerType::Image,
            layer_kind: None,
            start_ms: 0.0,
            end_ms: 0.0,
            visible: true,
            additive: false,
            audio_enabled: false,
            parent_layer_id: None,
            auto_gen: false,
            frame_rate: None,
            three_d: false,
            origin: OsbOrigin::Centre,
        }
    }
}

/// A `keyframes` row of a live After Effects extraction.
#[derive(Debug, Clone, PartialEq, Default, Serialize, Deserialize, ToSchema)]
#[serde(rename_all = "snake_case", default)]
pub struct AeKeyframeRow {
    /// The layer row id.
    pub layer_id: u32,
    /// The property name.
    pub property: String,
    /// The axis (`""`, `x`, `y`, `z`).
    pub axis: String,
    /// The keyframe's index in its channel.
    pub key_index: u32,
    /// The time in milliseconds.
    pub time_ms: f64,
    /// The keyframe value as AE stores it (`null` when the key has no numeric value).
    pub value_num: Option<f64>,
    /// The text value (`#rrggbb` colors).
    pub value_text: Option<String>,
    /// The named easing.
    pub easing: OsbEasing,
    /// The After Effects cubic-bezier ease, first control point x.
    pub ae_easing_x1: Option<f64>,
    /// First control point y.
    pub ae_easing_y1: Option<f64>,
    /// Second control point x.
    pub ae_easing_x2: Option<f64>,
    /// Second control point y.
    pub ae_easing_y2: Option<f64>,
    /// Whether the segment holds.
    pub hold: bool,
}

/// The rows of a live After Effects extraction (a project database).
#[derive(Debug, Clone, PartialEq, Default, Serialize, Deserialize, ToSchema)]
#[serde(rename_all = "camelCase")]
pub struct AeLiveSnapshot {
    /// The `compositions` rows.
    #[serde(default)]
    pub compositions: Vec<AeCompositionRow>,
    /// The `layers` rows, in extraction order.
    pub layers: Vec<AeLayerRow>,
    /// The `keyframes` rows.
    #[serde(default)]
    pub keyframes: Vec<AeKeyframeRow>,
}

impl AeProject {
    /// Applies the parse options to every keyframe's custom easing.
    fn with_options(mut self, options: &AeParseOptions) -> Self {
        let intensity = options.easing_intensity.unwrap_or(AE_EASING_INTENSITY);
        let custom = options.custom_easing.unwrap_or(true);
        for item in &mut self.items {
            for layer in &mut item.layers {
                for channel in &mut layer.channels {
                    for key in &mut channel.keyframes {
                        if !custom {
                            key.bezier = None;
                        } else if let Some(bezier) = &mut key.bezier {
                            bezier.intensity = intensity;
                        }
                    }
                }
            }
        }
        self
    }

    /// Build a project from live extraction rows. The rows are already in
    /// storyboard units; layers keep their row order, grouped by composition.
    pub fn from_live(snapshot: &AeLiveSnapshot, options: &AeParseOptions) -> Self {
        Self::live_rows(snapshot).with_options(options)
    }

    fn live_rows(snapshot: &AeLiveSnapshot) -> Self {
        let mut items: Vec<AeItem> = snapshot
            .compositions
            .iter()
            .map(|row| AeItem {
                id: row.id,
                name: row.name.clone(),
                kind: AeItemKind::Composition,
                parent_id: None,
                width: row.width,
                height: row.height,
                frame_rate: row.frame_rate,
                duration: row.duration_ms,
                solid: false,
                layers: Vec::new(),
            })
            .collect();

        let mut keys: HashMap<u32, Vec<&AeKeyframeRow>> = HashMap::new();
        for key in &snapshot.keyframes {
            keys.entry(key.layer_id).or_default().push(key);
        }

        for row in &snapshot.layers {
            let layer = AeLayer {
                id: row.id,
                index: row.layer_index.max(0.0) as u32,
                name: if row.layer_name.is_empty() {
                    row.name.clone()
                } else {
                    row.layer_name.clone()
                },
                layer_type: row.layer_type,
                source_id: None,
                parent_id: row.parent_layer_id,
                path: row.path.clone(),
                osb_layer: row.layer_kind,
                origin: row.origin,
                start_time: row.start_ms,
                end_time: row.end_ms,
                visible: row.visible,
                additive: row.additive,
                audio_enabled: row.audio_enabled,
                three_d: row.three_d,
                auto_gen: row.auto_gen,
                frame_rate: row.frame_rate,
                blending_mode: 0,
                channels: live_channels(keys.get(&row.id).map(Vec::as_slice).unwrap_or(&[])),
            };
            let item = match items.iter().position(|item| item.id == row.comp_id) {
                Some(index) => &mut items[index],
                None => {
                    items.push(AeItem {
                        id: row.comp_id,
                        kind: AeItemKind::Composition,
                        ..AeItem::default()
                    });
                    items.last_mut().unwrap()
                }
            };
            item.layers.push(layer);
        }

        AeProject {
            expression_engine: String::new(),
            bit_depth: 8,
            items,
        }
    }
}

fn live_channels(rows: &[&AeKeyframeRow]) -> Vec<AeChannel> {
    let mut channels: Vec<AeChannel> = Vec::new();
    let mut order: Vec<(String, String, Vec<&AeKeyframeRow>)> = Vec::new();
    for row in rows {
        match order
            .iter_mut()
            .find(|(property, axis, _)| *property == row.property && *axis == row.axis)
        {
            Some((_, _, list)) => list.push(row),
            None => order.push((row.property.clone(), row.axis.clone(), vec![row])),
        }
    }
    for (property, axis, mut list) in order {
        list.sort_by_key(|row| row.key_index);
        let keyframes = list
            .into_iter()
            .map(|row| AeKeyframe {
                time: row.time_ms,
                value: row.value_num.unwrap_or(0.0),
                text: row.value_text.clone(),
                easing: row.easing,
                bezier: match (
                    row.ae_easing_x1,
                    row.ae_easing_y1,
                    row.ae_easing_x2,
                    row.ae_easing_y2,
                ) {
                    (Some(x1), Some(y1), Some(x2), Some(y2)) => {
                        Some(CubicBezierEasing::new(x1, y1, x2, y2))
                    }
                    _ => None,
                },
                hold: row.hold,
            })
            .collect();
        channels.push(AeChannel {
            property,
            axis,
            keyframes,
        });
    }
    channels
}

// ---------------------------------------------------------------------------
// Static projects (`osb-ae`)
// ---------------------------------------------------------------------------

/// How composition pixels map onto storyboard coordinates.
#[derive(Debug, Clone, Copy)]
struct Field {
    scale: f64,
    offset_x: f64,
}

impl Field {
    fn for_composition(width: u32, height: u32) -> Self {
        if width == 0 || height == 0 {
            return Self {
                scale: 1.0,
                offset_x: 0.0,
            };
        }
        let scale = 480.0 / f64::from(height);
        Self {
            scale,
            offset_x: (f64::from(width) * scale - 640.0) / 2.0,
        }
    }
}

impl AeProject {
    /// Normalize a statically parsed `.aep`/`.aepx` project.
    pub fn from_parsed(project: &osb_ae::Project, options: &AeParseOptions) -> Self {
        Self::parsed(project).with_options(options)
    }

    fn parsed(project: &osb_ae::Project) -> Self {
        let mut items = Vec::new();
        let mut sources: HashMap<u32, (String, AeItemKind, bool)> = HashMap::new();
        collect_sources(&project.root_folder, &mut sources);
        flatten(&project.root_folder, None, &sources, &mut items);
        AeProject {
            expression_engine: project.expression_engine.clone(),
            bit_depth: match project.depth {
                osb_ae::Bpc::Eight => 8,
                osb_ae::Bpc::Sixteen => 16,
                osb_ae::Bpc::ThirtyTwo => 32,
            },
            items,
        }
    }
}

fn item_kind(item: &osb_ae::Item) -> Option<AeItemKind> {
    match item.item_type {
        osb_ae::ItemType::Folder => Some(AeItemKind::Folder),
        osb_ae::ItemType::Composition => Some(AeItemKind::Composition),
        osb_ae::ItemType::Footage => Some(AeItemKind::Footage),
        osb_ae::ItemType::Unknown => None,
    }
}

fn collect_sources(item: &osb_ae::Item, out: &mut HashMap<u32, (String, AeItemKind, bool)>) {
    if let Some(kind) = item_kind(item) {
        let solid = item.footage_type == osb_ae::FootageType::Solid;
        out.insert(item.id, (item.name.clone(), kind, solid));
    }
    for child in &item.folder_contents {
        collect_sources(child, out);
    }
}

fn flatten(
    item: &osb_ae::Item,
    parent: Option<u32>,
    sources: &HashMap<u32, (String, AeItemKind, bool)>,
    out: &mut Vec<AeItem>,
) {
    let Some(kind) = item_kind(item) else {
        return;
    };
    // The root folder (id 0) is implicit.
    let is_root = item.id == 0 && kind == AeItemKind::Folder;
    if !is_root {
        let [width, height] = item.footage_dimensions;
        let field = Field::for_composition(u32::from(width), u32::from(height));
        out.push(AeItem {
            id: item.id,
            name: item.name.clone(),
            kind,
            parent_id: parent,
            width: u32::from(width),
            height: u32::from(height),
            frame_rate: item.footage_framerate,
            duration: item.footage_seconds * 1000.0,
            solid: item.footage_type == osb_ae::FootageType::Solid,
            layers: item
                .composition_layers
                .iter()
                .map(|layer| static_layer(layer, field, sources))
                .collect(),
        });
    }
    let parent = if is_root { None } else { Some(item.id) };
    for child in &item.folder_contents {
        flatten(child, parent, sources, out);
    }
}

fn static_layer(
    layer: &osb_ae::Layer,
    field: Field,
    sources: &HashMap<u32, (String, AeItemKind, bool)>,
) -> AeLayer {
    let source = sources.get(&layer.source_id);
    let layer_type = match layer.layer_type {
        1 => AeLayerType::Light,
        2 => AeLayerType::Camera,
        3 => AeLayerType::Text,
        4 => AeLayerType::Shape,
        5 | 7 => AeLayerType::ThreeD,
        _ if layer.adjustment_layer_enabled => AeLayerType::Adjustment,
        _ => match source {
            None => AeLayerType::NullLayer,
            Some((_, AeItemKind::Composition, _)) => AeLayerType::Composition,
            Some((_, _, true)) => AeLayerType::Solid,
            Some((name, _, _)) if is_audio(name) => AeLayerType::Audio,
            Some((name, _, _)) if is_video(name) => AeLayerType::Video,
            Some(_) => AeLayerType::Image,
        },
    };
    let to_ms =
        |layer_seconds: f64| (layer.start_time + layer_seconds * layer.stretch / 100.0) * 1000.0;
    AeLayer {
        id: layer.id,
        index: layer.index,
        name: layer.name.clone(),
        layer_type,
        source_id: (layer.source_id != 0).then_some(layer.source_id),
        parent_id: (layer.parent_id != 0).then_some(layer.parent_id),
        path: source.map(|(name, _, _)| name.clone()),
        osb_layer: None,
        origin: OsbOrigin::Centre,
        start_time: layer.composition_in_point() * 1000.0,
        end_time: layer.composition_out_point() * 1000.0,
        visible: layer.video_enabled,
        additive: false,
        audio_enabled: layer.audio_enabled,
        three_d: layer.three_d_enabled,
        auto_gen: false,
        frame_rate: None,
        blending_mode: layer.blending_mode,
        channels: transform_channels(&layer.properties, field, &to_ms),
    }
}

fn is_audio(name: &str) -> bool {
    let lower = name.to_ascii_lowercase();
    [".wav", ".mp3", ".ogg", ".aif", ".aiff", ".m4a", ".flac"]
        .iter()
        .any(|ext| lower.ends_with(ext))
}

fn is_video(name: &str) -> bool {
    let lower = name.to_ascii_lowercase();
    [".mp4", ".mov", ".avi", ".webm", ".mkv", ".flv", ".wmv"]
        .iter()
        .any(|ext| lower.ends_with(ext))
}

fn find_property<'a>(
    properties: &'a [osb_ae::Property],
    match_name: &str,
) -> Option<&'a osb_ae::Property> {
    for property in properties {
        if property.match_name == match_name {
            return Some(property);
        }
        if let Some(found) = find_property(&property.properties, match_name) {
            return Some(found);
        }
    }
    None
}

/// The value mapping of one transform property axis.
struct AxisMap<'a> {
    property: &'static str,
    axis: &'static str,
    dimension: usize,
    map: &'a dyn Fn(f64) -> f64,
    /// A static value equal to this is the default and is not emitted.
    default: Option<f64>,
}

fn transform_channels(
    properties: &[osb_ae::Property],
    field: Field,
    to_ms: &dyn Fn(f64) -> f64,
) -> Vec<AeChannel> {
    let position_x = |value: f64| value * field.scale - field.offset_x;
    let position_y = |value: f64| value * field.scale;
    let scale = |value: f64| value / 100.0 * field.scale;
    let opacity = |value: f64| value / 100.0;
    let rotation = |value: f64| value.to_radians();

    let mut channels = Vec::new();
    let mut push = |match_name: &str, axes: &[AxisMap<'_>]| {
        let Some(stream) = find_property(properties, match_name).and_then(|p| p.stream.as_ref())
        else {
            return;
        };
        for axis in axes {
            if let Some(channel) = stream_channel(stream, axis, to_ms) {
                channels.push(channel);
            }
        }
    };

    if find_property(properties, "ADBE Position_0").is_some() {
        push(
            "ADBE Position_0",
            &[AxisMap {
                property: "position",
                axis: "x",
                dimension: 0,
                map: &position_x,
                default: None,
            }],
        );
        push(
            "ADBE Position_1",
            &[AxisMap {
                property: "position",
                axis: "y",
                dimension: 0,
                map: &position_y,
                default: None,
            }],
        );
    } else {
        push(
            "ADBE Position",
            &[
                AxisMap {
                    property: "position",
                    axis: "x",
                    dimension: 0,
                    map: &position_x,
                    default: None,
                },
                AxisMap {
                    property: "position",
                    axis: "y",
                    dimension: 1,
                    map: &position_y,
                    default: None,
                },
            ],
        );
    }
    push(
        "ADBE Scale",
        &[
            AxisMap {
                property: "scale",
                axis: "x",
                dimension: 0,
                map: &scale,
                default: Some(field.scale),
            },
            AxisMap {
                property: "scale",
                axis: "y",
                dimension: 1,
                map: &scale,
                default: Some(field.scale),
            },
        ],
    );
    push(
        "ADBE Rotate Z",
        &[AxisMap {
            property: "rotation",
            axis: "",
            dimension: 0,
            map: &rotation,
            default: Some(0.0),
        }],
    );
    push(
        "ADBE Opacity",
        &[AxisMap {
            property: "opacity",
            axis: "",
            dimension: 0,
            map: &opacity,
            default: Some(1.0),
        }],
    );
    channels
}

fn stream_channel(
    stream: &osb_ae::Stream,
    axis: &AxisMap<'_>,
    to_ms: &dyn Fn(f64) -> f64,
) -> Option<AeChannel> {
    let keyframes: Vec<AeKeyframe> = if stream.animated && !stream.keyframes.is_empty() {
        let keys = &stream.keyframes;
        keys.iter()
            .enumerate()
            .map(|(index, key)| {
                let value = (axis.map)(key.value.get(axis.dimension).copied().unwrap_or(0.0));
                let hold = key.out_interpolation == osb_ae::Interpolation::Hold;
                let bezier = keys
                    .get(index + 1)
                    .filter(|_| key.out_interpolation == osb_ae::Interpolation::Bezier)
                    .and_then(|next| segment_bezier(key, next, axis.dimension, stream.spatial));
                AeKeyframe {
                    time: to_ms(key.time_seconds),
                    value,
                    text: None,
                    easing: OsbEasing::None,
                    bezier,
                    hold,
                }
            })
            .collect()
    } else {
        let value = (axis.map)(stream.static_value.get(axis.dimension).copied()?);
        if axis
            .default
            .is_some_and(|default| (value - default).abs() < 1e-9)
        {
            return None;
        }
        vec![AeKeyframe {
            time: to_ms(0.0),
            value,
            ..AeKeyframe::default()
        }]
    };
    Some(AeChannel {
        property: axis.property.to_string(),
        axis: axis.axis.to_string(),
        keyframes,
    })
}

/// The cubic-bezier ease of the segment `key -> next` from After Effects'
/// speed/influence pairs, or `None` when it is linear.
fn segment_bezier(
    key: &osb_ae::Keyframe,
    next: &osb_ae::Keyframe,
    dimension: usize,
    spatial: bool,
) -> Option<CubicBezierEasing> {
    let dimension = if spatial { 0 } else { dimension };
    let duration = next.time_seconds - key.time_seconds;
    let start = key.value.get(dimension).copied().unwrap_or(0.0);
    let end = next.value.get(dimension).copied().unwrap_or(0.0);
    let change = if spatial {
        // Spatial speeds are along the motion path.
        key.value
            .iter()
            .zip(&next.value)
            .map(|(a, b)| (b - a) * (b - a))
            .sum::<f64>()
            .sqrt()
    } else {
        end - start
    };
    if duration <= 0.0 || change.abs() < 1e-12 {
        return None;
    }
    let out_influence = key
        .out_influence
        .get(dimension)
        .copied()
        .unwrap_or(1.0 / 3.0);
    let out_speed = key.out_speed.get(dimension).copied().unwrap_or(0.0);
    let in_influence = next
        .in_influence
        .get(dimension)
        .copied()
        .unwrap_or(1.0 / 3.0);
    let in_speed = next.in_speed.get(dimension).copied().unwrap_or(0.0);
    let x1 = out_influence.clamp(0.0, 1.0);
    let y1 = x1 * out_speed * duration / change;
    let x2 = 1.0 - in_influence.clamp(0.0, 1.0);
    let y2 = 1.0 - in_influence.clamp(0.0, 1.0) * in_speed * duration / change;
    let linear = (y1 - x1).abs() < 1e-6 && (y2 - x2).abs() < 1e-6;
    (!linear).then(|| CubicBezierEasing::new(x1, y1, x2, y2))
}

#[cfg(test)]
mod tests {
    use super::*;

    #[test]
    fn groups_live_rows_into_compositions_and_channels() {
        let snapshot: AeLiveSnapshot = serde_json::from_value(serde_json::json!({
            "compositions": [{ "id": 1, "name": "Main", "comp_id": 7, "width": 854, "height": 480 }],
            "layers": [
                { "id": 3, "comp_id": 1, "name": "bg.png", "layer_name": "bg", "layer_type": "Image",
                  "layer_kind": "Background", "start_ms": 0, "end_ms": 1000, "path": "assets/bg.png" },
                { "id": 4, "comp_id": 2, "name": "orphan", "layer_name": "", "layer_type": "Audio",
                  "start_ms": 500, "end_ms": 600 }
            ],
            "keyframes": [
                { "layer_id": 3, "property": "opacity", "key_index": 1, "time_ms": 1000, "value_num": 1 },
                { "layer_id": 3, "property": "opacity", "key_index": 0, "time_ms": 0, "value_num": 0,
                  "easing": "OutQuad", "ae_easing_x1": 0.3, "ae_easing_y1": 0, "ae_easing_x2": 0.7, "ae_easing_y2": 1 },
                { "layer_id": 3, "property": "position", "axis": "x", "key_index": 0, "time_ms": 0, "value_num": 320 }
            ]
        }))
        .unwrap();
        let project = AeProject::from_live(&snapshot, &AeParseOptions::default());
        let bezier = project.items[0].layers[0]
            .channels
            .iter()
            .find_map(|channel| channel.keyframes.iter().find_map(|key| key.bezier))
            .unwrap();
        assert_eq!(bezier.intensity, AE_EASING_INTENSITY);
        let plain = AeProject::from_live(
            &snapshot,
            &AeParseOptions {
                custom_easing: Some(false),
                ..AeParseOptions::default()
            },
        );
        assert!(plain.items[0].layers[0]
            .channels
            .iter()
            .all(|channel| channel.keyframes.iter().all(|key| key.bezier.is_none())));
        assert_eq!(project.items.len(), 2);
        let main = &project.items[0];
        assert_eq!(main.name, "Main");
        let layer = &main.layers[0];
        assert_eq!(layer.name, "bg");
        assert_eq!(layer.osb_layer, Some(OsbLayer::Background));
        assert_eq!(layer.channels.len(), 2);
        let opacity = &layer.channels[0];
        assert_eq!(opacity.property, "opacity");
        assert_eq!(opacity.keyframes[0].time, 0.0);
        assert_eq!(opacity.keyframes[0].easing, OsbEasing::OutQuad);
        assert!(opacity.keyframes[0].bezier.is_some());
        assert_eq!(project.items[1].layers[0].name, "orphan");
        assert_eq!(project.items[1].layers[0].layer_type, AeLayerType::Audio);
    }

    #[test]
    fn maps_composition_pixels_onto_the_playfield() {
        let field = Field::for_composition(1920, 1080);
        let x = 960.0 * field.scale - field.offset_x;
        assert!((x - 320.0).abs() < 1e-9);
        assert!((540.0 * field.scale - 240.0).abs() < 1e-9);
    }
}
