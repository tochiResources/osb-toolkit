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
    /// A 3D environment layer (scene lighting/reflection context).
    Environment,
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
                | Self::Environment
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
    /// The normalized After Effects blending mode (`Normal`, `Add`, ...).
    #[serde(default = "default_blending_mode")]
    pub blending_mode: String,
    /// The layer markers.
    #[serde(default)]
    pub markers: Vec<AeMarker>,
    /// The layer comment, when set.
    #[serde(default, skip_serializing_if = "Option::is_none")]
    pub comment: Option<String>,
    /// AeToOsb's `group;<name>;` marker comment, when present.
    #[serde(default, skip_serializing_if = "Option::is_none")]
    pub layer_group: Option<String>,
    /// Whether an AeToOsb `ignore` marker asks to skip this layer.
    #[serde(default)]
    pub ignore: bool,
    /// The left audio level in decibels (audio layers).
    #[serde(default, skip_serializing_if = "Option::is_none")]
    pub audio_level_left: Option<f64>,
    /// The right audio level in decibels (audio layers).
    #[serde(default, skip_serializing_if = "Option::is_none")]
    pub audio_level_right: Option<f64>,
    /// Supported effects on this layer.
    #[serde(default)]
    pub effects: Vec<AeEffect>,
    /// Shape layer geometries.
    #[serde(default)]
    pub shapes: Vec<AeShape>,
    /// Text layer details.
    #[serde(default, skip_serializing_if = "Option::is_none")]
    pub text: Option<AeText>,
    /// Solid layer details.
    #[serde(default, skip_serializing_if = "Option::is_none")]
    pub solid: Option<AeSolid>,
    /// The animatable property axes.
    #[serde(default)]
    pub channels: Vec<AeChannel>,
    /// The After Effects layer id (`Layer.id`), when known.
    #[serde(default, skip_serializing_if = "Option::is_none")]
    pub ae_layer_id: Option<i64>,
    /// The After Effects source item id, when known.
    #[serde(default, skip_serializing_if = "Option::is_none")]
    pub source_ae_item_id: Option<i64>,
    /// The layer stretch in percent (100 = normal, negative = reversed).
    #[serde(default, skip_serializing_if = "Option::is_none")]
    pub stretch: Option<f64>,
    /// The render quality (`best`, `draft`, `wireframe`).
    #[serde(default, skip_serializing_if = "Option::is_none")]
    pub quality: Option<String>,
    /// The sampling mode (`bilinear`, `bicubic`).
    #[serde(default, skip_serializing_if = "Option::is_none")]
    pub sampling: Option<String>,
    /// The frame-blending mode (`frameMix`, `pixelMotion`).
    #[serde(default, skip_serializing_if = "Option::is_none")]
    pub frame_blending: Option<String>,
    /// Whether motion blur is enabled.
    #[serde(default)]
    pub motion_blur: bool,
    /// Whether this is an adjustment layer.
    #[serde(default)]
    pub adjustment: bool,
    /// Whether this is a guide layer.
    #[serde(default)]
    pub guide: bool,
    /// Whether transformations are collapsed.
    #[serde(default)]
    pub collapse_transformations: bool,
    /// Whether the layer is shy.
    #[serde(default)]
    pub shy: bool,
    /// Whether the layer is locked.
    #[serde(default)]
    pub locked: bool,
    /// Whether the layer is soloed.
    #[serde(default)]
    pub solo: bool,
    /// Whether effects are enabled.
    #[serde(default = "default_true")]
    pub effects_enabled: bool,
    /// The layer label color index.
    #[serde(default, skip_serializing_if = "Option::is_none")]
    pub label: Option<u8>,
    /// The time remap property, when present.
    #[schema(value_type = Option<Object>)]
    #[serde(default, skip_serializing_if = "Option::is_none")]
    pub time_remap: Option<serde_json::Value>,
    /// Property expressions on this layer.
    #[serde(default, skip_serializing_if = "Vec::is_empty")]
    pub expressions: Vec<AeExpression>,
    /// Layer masks.
    #[serde(default, skip_serializing_if = "Vec::is_empty")]
    pub masks: Vec<AeMask>,
    /// The track matte, when present.
    #[serde(default, skip_serializing_if = "Option::is_none")]
    pub matte: Option<AeTrackMatte>,
    /// Camera properties, for camera layers.
    #[serde(default, skip_serializing_if = "Option::is_none")]
    pub camera: Option<AeCamera>,
    /// Light properties, for light layers.
    #[serde(default, skip_serializing_if = "Option::is_none")]
    pub light: Option<AeLight>,
    /// Layer styles (drop shadow, stroke, glows, bevel, overlays).
    #[serde(default, skip_serializing_if = "Vec::is_empty")]
    pub layer_styles: Vec<AeLayerStyle>,
    /// A parametric 3D primitive rendered with CPU 3D projection.
    #[serde(default, skip_serializing_if = "Option::is_none")]
    pub primitive: Option<AePrimitive3d>,
    /// Puppet pin deformation data.
    #[serde(default, skip_serializing_if = "Option::is_none")]
    pub puppet: Option<AePuppet>,
}

fn default_true() -> bool {
    true
}

fn default_blending_mode() -> String {
    "Normal".to_string()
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
    /// The footage file path or source item path, when known.
    #[serde(default, skip_serializing_if = "Option::is_none")]
    pub path: Option<String>,
    /// The solid fill color (`#rrggbb`), for solid footage.
    #[serde(default, skip_serializing_if = "Option::is_none")]
    pub solid_color: Option<String>,
    /// Composition markers.
    #[serde(default)]
    pub markers: Vec<AeMarker>,
    /// Whether a live extraction marked this composition as nested.
    #[serde(default)]
    pub within_composition: bool,
    /// The composition's layers, top to bottom.
    #[serde(default)]
    pub layers: Vec<AeLayer>,
    /// The After Effects item id (`Item.id`), when known.
    #[serde(default, skip_serializing_if = "Option::is_none")]
    pub ae_item_id: Option<i64>,
    /// The composition time scale (units per second).
    #[serde(default, skip_serializing_if = "Option::is_none")]
    pub time_scale: Option<u32>,
    /// The composition frame duration in time-base units.
    #[serde(default, skip_serializing_if = "Option::is_none")]
    pub frame_duration: Option<u32>,
    /// The composition pixel aspect x component.
    #[serde(default, skip_serializing_if = "Option::is_none")]
    pub pixel_aspect_x: Option<f64>,
    /// The composition pixel aspect y component.
    #[serde(default, skip_serializing_if = "Option::is_none")]
    pub pixel_aspect_y: Option<f64>,
    /// The work-area start in milliseconds.
    #[serde(default, skip_serializing_if = "Option::is_none")]
    pub work_area_start: Option<f64>,
    /// The work-area end in milliseconds.
    #[serde(default, skip_serializing_if = "Option::is_none")]
    pub work_area_end: Option<f64>,
    /// The composition shutter angle in degrees.
    #[serde(default, skip_serializing_if = "Option::is_none")]
    pub shutter_angle: Option<f64>,
    /// Whether composition motion blur is enabled.
    #[serde(default)]
    pub motion_blur: bool,
    /// The composition background color (`#rrggbb`).
    #[serde(default, skip_serializing_if = "Option::is_none")]
    pub background_color: Option<String>,
    /// The composition renderer name.
    #[serde(default, skip_serializing_if = "Option::is_none")]
    pub renderer: Option<String>,
}

/// The default intensity of After Effects custom (bezier) easings. `1` keeps
/// the exact speed/influence cubic-bezier curve; a different value warps its
/// timing about linear (as the older AeBrew-style `4.6` approximation did).
pub const AE_EASING_INTENSITY: f64 = 1.0;

/// How After Effects keyframes are turned into toolkit keyframes.
#[derive(Debug, Clone, PartialEq, Default, Serialize, Deserialize, ToSchema)]
#[serde(rename_all = "camelCase")]
pub struct AeParseOptions {
    /// The intensity of custom (bezier) easings; [`AE_EASING_INTENSITY`] by
    /// default. `1` keeps the exact speed/influence cubic-bezier curve.
    #[serde(default, skip_serializing_if = "Option::is_none")]
    pub easing_intensity: Option<f64>,
    /// Whether segments keep their exact After Effects curve (`true` by
    /// default); `false` uses the named easing instead (linear when none).
    #[serde(default, skip_serializing_if = "Option::is_none")]
    pub custom_easing: Option<bool>,
    /// The project root used to turn absolute footage paths into relative ones.
    #[serde(default, skip_serializing_if = "Option::is_none")]
    pub project_root: Option<String>,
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
    /// Diagnostics from optional static enrichment or row normalization.
    #[serde(default, skip_serializing_if = "Vec::is_empty")]
    pub diagnostics: Vec<AeDiagnostic>,
    /// Adobe disk-cache settings/data stored in the `.aep`/`.aepx` document, when present.
    #[serde(default, skip_serializing_if = "Option::is_none")]
    pub adobe_cache: Option<AeAdobeCache>,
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

#[cfg(test)]
mod tests;
#[cfg(test)]
mod tests_phase4;

mod audio_cache;
pub use audio_cache::*;
mod details;
pub use details::*;
mod extract;
mod extract_generators;
mod shapes;
use extract::*;
use shapes::*;
mod live;
use live_static::Field;
mod live_channels;
use live_channels::live_channels;
mod live_rows;
mod live_static;
pub use live_rows::*;
mod live_rows_extra;
pub use live_rows_extra::*;
mod live_models;
pub use live_models::*;
mod channels;
mod engine_extras;
mod live_enrich;
mod live_enrich_layer;
mod live_enrich_map;
mod live_enrich_merge;
use channels::*;
use engine_extras::normalize_engine_extras;
pub mod expressions;
pub use expressions::{
    bake_ae_expressions, parse_program, sample_channel_keyframes, AeHost, ExprContext, ExprError,
    ExprHost, ExprLimits, ExprQuery, ExprResult, ExprSession, ExpressionErrorPolicy,
    ExpressionOptions, MemoHost, Program, Value,
};
pub mod keyframes;
mod native_effects;
pub use native_effects::{
    apply_native_effect_channels, has_native_fill_animation, is_command_only_effect,
    is_native_fill_effect, prepare_raster_layer,
};
