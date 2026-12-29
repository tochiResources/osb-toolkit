//! Normalized live-extraction detail models shared by live and static paths.

use serde::{Deserialize, Serialize};
use utoipa::ToSchema;

use super::OsbEasing;

/// A normalized property expression on a layer or effect.
#[derive(Debug, Clone, PartialEq, Serialize, Deserialize, ToSchema)]
#[serde(rename_all = "camelCase", default)]
pub struct AeExpression {
    /// The property name or match name.
    pub property: String,
    /// The property axis (`""`, `x`, `y`, `z`).
    pub axis: String,
    /// The After Effects match name, when known.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub match_name: Option<String>,
    /// The 1-based effect index, for effect property expressions.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub effect_index: Option<u32>,
    /// The expression source.
    pub source: String,
    /// Whether the expression is enabled.
    pub enabled: bool,
    /// Whether the expression is explicitly disabled.
    pub disabled: bool,
    /// The expression error reported by After Effects, when any.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub error: Option<String>,
}

impl Default for AeExpression {
    fn default() -> Self {
        Self {
            property: String::new(),
            axis: String::new(),
            match_name: None,
            effect_index: None,
            source: String::new(),
            enabled: true,
            disabled: false,
            error: None,
        }
    }
}

/// One key of an animated mask path.
#[derive(Debug, Clone, PartialEq, Default, Serialize, Deserialize, ToSchema)]
#[serde(rename_all = "camelCase", default)]
pub struct AeMaskPathKey {
    /// The composition time in milliseconds.
    pub time: f64,
    /// The path at this key.
    #[schema(value_type = Option<Object>)]
    #[serde(skip_serializing_if = "Option::is_none")]
    pub value: Option<serde_json::Value>,
    /// The named easing of the segment starting at this key.
    pub easing: OsbEasing,
    /// Whether the segment holds.
    pub hold: bool,
}

/// A normalized layer mask.
#[derive(Debug, Clone, PartialEq, Serialize, Deserialize, ToSchema)]
#[serde(rename_all = "camelCase", default)]
pub struct AeMask {
    /// The 1-based mask index.
    pub index: u32,
    /// The mask name.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub name: Option<String>,
    /// The mask mode (`add`, `subtract`, `intersect`, `lighten`, `darken`, `difference`, `none`).
    pub mode: String,
    /// Whether the mask is inverted.
    pub inverted: bool,
    /// The horizontal feather in pixels.
    pub feather_x: f64,
    /// The vertical feather in pixels.
    pub feather_y: f64,
    /// The mask opacity in percent.
    pub opacity: f64,
    /// The mask expansion in pixels.
    pub expansion: f64,
    /// The mask path (static or first key).
    #[schema(value_type = Option<Object>)]
    #[serde(skip_serializing_if = "Option::is_none")]
    pub path: Option<serde_json::Value>,
    /// The animated path keys.
    #[serde(skip_serializing_if = "Vec::is_empty")]
    pub path_keys: Vec<AeMaskPathKey>,
}

impl Default for AeMask {
    fn default() -> Self {
        Self {
            index: 0,
            name: None,
            mode: "add".to_string(),
            inverted: false,
            feather_x: 0.0,
            feather_y: 0.0,
            opacity: 100.0,
            expansion: 0.0,
            path: None,
            path_keys: Vec::new(),
        }
    }
}

/// A normalized track matte on a layer.
#[derive(Debug, Clone, PartialEq, Serialize, Deserialize, ToSchema)]
#[serde(rename_all = "camelCase", default)]
pub struct AeTrackMatte {
    /// The matte mode (`alpha`, `alphaInverted`, `luma`, `lumaInverted`).
    pub mode: String,
    /// Whether the matte is inverted.
    pub inverted: bool,
    /// The matte layer row id.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub layer_id: Option<u32>,
    /// The matte layer index in the composition.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub layer_index: Option<f64>,
    /// The matte layer name.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub layer_name: Option<String>,
    /// The After Effects layer id of the matte layer.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub ae_layer_id: Option<i64>,
}

impl Default for AeTrackMatte {
    fn default() -> Self {
        Self {
            mode: "alpha".to_string(),
            inverted: false,
            layer_id: None,
            layer_index: None,
            layer_name: None,
            ae_layer_id: None,
        }
    }
}

/// A normalized camera layer's properties.
#[derive(Debug, Clone, PartialEq, Default, Serialize, Deserialize, ToSchema)]
#[serde(rename_all = "camelCase", default)]
pub struct AeCamera {
    /// The zoom in pixels.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub zoom: Option<f64>,
    /// The position `[x, y, z]`.
    #[schema(value_type = Option<Object>)]
    #[serde(skip_serializing_if = "Option::is_none")]
    pub position: Option<serde_json::Value>,
    /// The point of interest `[x, y, z]`.
    #[schema(value_type = Option<Object>)]
    #[serde(skip_serializing_if = "Option::is_none")]
    pub point_of_interest: Option<serde_json::Value>,
    /// The orientation `[x, y, z]` in degrees.
    #[schema(value_type = Option<Object>)]
    #[serde(skip_serializing_if = "Option::is_none")]
    pub orientation: Option<serde_json::Value>,
    /// Whether the camera auto-focuses.
    pub auto_focus: bool,
    /// The focus distance in pixels.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub focus_distance: Option<f64>,
    /// The aperture in pixels.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub aperture: Option<f64>,
    /// The depth-of-field blur level in percent.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub blur_level: Option<f64>,
    /// Whether depth of field is enabled.
    pub depth_of_field: bool,
    /// Any remaining properties.
    #[schema(value_type = Option<Object>)]
    #[serde(skip_serializing_if = "Option::is_none")]
    pub properties: Option<serde_json::Value>,
}

/// A normalized light layer's properties.
#[derive(Debug, Clone, PartialEq, Default, Serialize, Deserialize, ToSchema)]
#[serde(rename_all = "camelCase", default)]
pub struct AeLight {
    /// The light type (`parallel`, `spot`, `point`, `ambient`).
    pub light_type: String,
    /// The intensity in percent.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub intensity: Option<f64>,
    /// The color (`#rrggbb`).
    #[serde(skip_serializing_if = "Option::is_none")]
    pub color: Option<String>,
    /// The radius in pixels.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub radius: Option<f64>,
    /// The falloff distance in pixels.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub falloff: Option<f64>,
    /// Whether the light casts shadows.
    pub casts_shadows: bool,
    /// The shadow darkness in percent.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub shadow_darkness: Option<f64>,
    /// The shadow diffusion in pixels.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub shadow_diffusion: Option<f64>,
    /// Any remaining properties.
    #[schema(value_type = Option<Object>)]
    #[serde(skip_serializing_if = "Option::is_none")]
    pub properties: Option<serde_json::Value>,
}

/// A paragraph (box) text frame.
#[derive(Debug, Clone, PartialEq, Default, Serialize, Deserialize, ToSchema)]
#[serde(rename_all = "camelCase", default)]
pub struct AeTextBox {
    /// The frame's left edge.
    pub x: f64,
    /// The frame's top edge.
    pub y: f64,
    /// The frame width.
    pub width: f64,
    /// The frame height.
    pub height: f64,
}

/// One style run of a text document.
#[derive(Debug, Clone, PartialEq, Default, Serialize, Deserialize, ToSchema)]
#[serde(rename_all = "camelCase", default)]
pub struct AeTextStyleRun {
    /// The run length in characters.
    pub length: u32,
    /// The font size.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub font_size: Option<f64>,
    /// The fill color (`#rrggbb`).
    #[serde(skip_serializing_if = "Option::is_none")]
    pub fill_color: Option<String>,
    /// The stroke color (`#rrggbb`).
    #[serde(skip_serializing_if = "Option::is_none")]
    pub stroke_color: Option<String>,
    /// The tracking amount.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub tracking: Option<f64>,
    /// Whether faux bold is on.
    pub faux_bold: bool,
    /// Whether faux italic is on.
    pub faux_italic: bool,
    /// The capitalisation (`normal`, `small`, `all`).
    #[serde(skip_serializing_if = "Option::is_none")]
    pub caps: Option<String>,
    /// Whether auto leading is on.
    pub auto_leading: bool,
    /// The leading, when set.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub leading: Option<f64>,
    /// The font index into the document's font list.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub font_index: Option<u32>,
    /// The baseline mode (`normal`, `superscript`, `subscript`).
    #[serde(skip_serializing_if = "Option::is_none")]
    pub baseline: Option<String>,
    /// The horizontal scale multiplier.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub horizontal_scale: Option<f64>,
    /// The vertical scale multiplier.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub vertical_scale: Option<f64>,
    /// The baseline shift.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub baseline_shift: Option<f64>,
    /// The auto kerning mode (`none`, `metrics`, `optical`).
    #[serde(skip_serializing_if = "Option::is_none")]
    pub auto_kern: Option<String>,
    /// Whether ligatures are on.
    pub ligatures: bool,
    /// The baseline direction.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub baseline_direction: Option<i32>,
    /// The tsume setting.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub tsume: Option<f64>,
    /// Whether line breaks are suppressed.
    pub no_break: bool,
    /// Whether fill is applied.
    pub apply_fill: bool,
    /// Whether stroke is applied.
    pub apply_stroke: bool,
    /// Whether stroke draws over fill.
    pub stroke_over_fill: bool,
    /// The stroke line join.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub line_join: Option<i32>,
    /// The stroke width.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub stroke_width: Option<f64>,
    /// The digit set.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub digit_set: Option<i32>,
}

/// One paragraph run of a text document.
#[derive(Debug, Clone, PartialEq, Default, Serialize, Deserialize, ToSchema)]
#[serde(rename_all = "camelCase", default)]
pub struct AeTextParagraphRun {
    /// The run length in characters.
    pub length: u32,
    /// The justification (`left`, `right`, `center`, `fullLeft`, ...).
    #[serde(skip_serializing_if = "Option::is_none")]
    pub justification: Option<String>,
    /// The first line indent.
    pub first_line_indent: f64,
    /// The start indent.
    pub start_indent: f64,
    /// The end indent.
    pub end_indent: f64,
    /// Space before the paragraph.
    pub space_before: f64,
    /// Space after the paragraph.
    pub space_after: f64,
    /// The leading type code.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub leading_type: Option<i32>,
    /// Whether auto-hyphenation is on.
    pub auto_hyphenate: bool,
    /// Whether hanging roman punctuation is on.
    pub hanging_roman: bool,
    /// Whether the every-line composer is on.
    pub every_line_composer: bool,
    /// The text direction code.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub direction: Option<i32>,
}

/// One manual kerning run of a text document.
#[derive(Debug, Clone, PartialEq, Default, Serialize, Deserialize, ToSchema)]
#[serde(rename_all = "camelCase", default)]
pub struct AeKernRun {
    /// The run length in characters.
    pub length: u32,
    /// The kerning amount.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub amount: Option<f64>,
}

/// A Curves effect's arbitrary data.
#[derive(Debug, Clone, PartialEq, Default, Serialize, Deserialize, ToSchema)]
#[serde(rename_all = "camelCase", default)]
pub struct AeCurves {
    /// The RGB, Red, Green, Blue and Alpha curves as `(input, output)` points.
    pub curves: Vec<Vec<AeCurvePoint>>,
}

/// One point of a curves LUT.
#[derive(Debug, Clone, Copy, PartialEq, Eq, Default, Serialize, Deserialize, ToSchema)]
#[serde(rename_all = "camelCase", default)]
pub struct AeCurvePoint {
    /// The input value (0-255).
    pub x: u8,
    /// The output value (0-255).
    pub y: u8,
}

/// A Levels effect's arbitrary data.
#[derive(Debug, Clone, PartialEq, Default, Serialize, Deserialize, ToSchema)]
#[serde(rename_all = "camelCase", default)]
pub struct AeLevels {
    /// The stored header words.
    pub header: Vec<u32>,
    /// RGB, Red, Green, Blue and Alpha channels: input black, white, gamma, output black, white.
    pub channels: Vec<Vec<f64>>,
}

/// A Hue/Saturation effect's arbitrary data.
#[derive(Debug, Clone, PartialEq, Default, Serialize, Deserialize, ToSchema)]
#[serde(rename_all = "camelCase", default)]
pub struct AeHueSaturation {
    /// The master hue, saturation and lightness.
    pub master: Vec<i32>,
    /// The six color ranges.
    pub ranges: Vec<AeHueSaturationRange>,
}

/// One Hue/Saturation color range.
#[derive(Debug, Clone, PartialEq, Default, Serialize, Deserialize, ToSchema)]
#[serde(rename_all = "camelCase", default)]
pub struct AeHueSaturationRange {
    /// The four boundary values (two lower, two upper).
    pub points: Vec<i32>,
    /// The hue, saturation and lightness offsets.
    pub hsl: Vec<i32>,
}

/// A Mesh Warp effect's arbitrary data.
#[derive(Debug, Clone, PartialEq, Default, Serialize, Deserialize, ToSchema)]
#[serde(rename_all = "camelCase", default)]
pub struct AeMeshWarp {
    /// The number of grid columns (vertices - 1).
    pub columns: u32,
    /// The number of grid rows (vertices - 1).
    pub rows: u32,
    /// The stored tail bytes.
    #[serde(with = "osb_core::binary")]
    pub tail: Vec<u8>,
    /// Per-vertex position and four tangents.
    pub vertices: Vec<AeMeshVertex>,
}

/// One Mesh Warp vertex.
#[derive(Debug, Clone, PartialEq, Default, Serialize, Deserialize, ToSchema)]
#[serde(rename_all = "camelCase", default)]
pub struct AeMeshVertex {
    /// The vertex position.
    pub position: Vec<f64>,
    /// The top handle.
    pub top: Vec<f64>,
    /// The right handle.
    pub right: Vec<f64>,
    /// The bottom handle.
    pub bottom: Vec<f64>,
    /// The left handle.
    pub left: Vec<f64>,
}

/// An EXtractoR effect's channel names (arbitrary data).
#[derive(Debug, Clone, PartialEq, Default, Serialize, Deserialize, ToSchema)]
#[serde(rename_all = "camelCase", default)]
pub struct AeExtractor {
    /// The red output channel name (`R` or `(copy)`).
    pub red: String,
    /// The green output channel name.
    pub green: String,
    /// The blue output channel name.
    pub blue: String,
    /// The alpha output channel name.
    pub alpha: String,
}

/// A Cryptomatte effect's arbitrary data.
#[derive(Debug, Clone, PartialEq, Default, Serialize, Deserialize, ToSchema)]
#[serde(rename_all = "camelCase", default)]
pub struct AeCryptomatte {
    /// The Cryptomatte layer name.
    pub layer: String,
    /// The selection expression (names, wildcards or quoted comma lists).
    pub selection: String,
}

/// Adobe After Effects disk-cache settings/data stored with a project.
#[derive(Debug, Clone, PartialEq, Default, Serialize, Deserialize, ToSchema)]
#[serde(rename_all = "camelCase", default)]
pub struct AeAdobeCache {
    /// The cache directory, when the project records one.
    #[serde(default, skip_serializing_if = "Option::is_none")]
    pub directory: Option<String>,
    /// Explicit composition-frame cache entries (full-resolution complete frames).
    #[serde(default, skip_serializing_if = "Vec::is_empty")]
    pub frames: Vec<AeAdobeCacheFrame>,
}

/// One cached composition frame reference stored with a project.
#[derive(Debug, Clone, PartialEq, Default, Serialize, Deserialize, ToSchema)]
#[serde(rename_all = "camelCase", default)]
pub struct AeAdobeCacheFrame {
    /// The composition name (or id as text).
    #[serde(default, skip_serializing_if = "Option::is_none")]
    pub composition: Option<String>,
    /// Frame time in milliseconds.
    #[serde(
        default,
        alias = "timeMs",
        alias = "time_ms",
        skip_serializing_if = "Option::is_none"
    )]
    pub time: Option<f64>,
    /// Cache file name or path (relative to the cache directory when not absolute).
    #[serde(alias = "path", alias = "filename")]
    pub file: String,
    /// Full-resolution width, when pinned.
    #[serde(default, skip_serializing_if = "Option::is_none")]
    pub width: Option<u32>,
    /// Full-resolution height, when pinned.
    #[serde(default, skip_serializing_if = "Option::is_none")]
    pub height: Option<u32>,
}

/// One diagnostic from optional static enrichment or row normalization.
#[derive(Debug, Clone, PartialEq, Default, Serialize, Deserialize, ToSchema)]
#[serde(rename_all = "camelCase", default)]
pub struct AeDiagnostic {
    /// A stable short category (`stale-static-source`, `merged-layer-metadata`, ...).
    pub kind: String,
    /// A human-readable detail.
    pub message: String,
    /// The After Effects composition item id, when applicable.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub comp_id: Option<i64>,
    /// The After Effects layer id, when applicable.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub ae_layer_id: Option<i64>,
}
