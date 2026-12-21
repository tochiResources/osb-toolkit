//! Rich After Effects layer details shared by static and live extraction.

use serde::{Deserialize, Serialize};
use utoipa::ToSchema;

use crate::storyboarding::{OsbLayer, OsbOrigin};

use super::live_models::{
    AeCryptomatte, AeCurves, AeExpression, AeExtractor, AeHueSaturation, AeKernRun, AeLevels,
    AeMeshWarp, AeTextBox, AeTextParagraphRun, AeTextStyleRun,
};

fn default_enabled() -> bool {
    true
}

/// A layer or composition marker.
#[derive(Debug, Clone, PartialEq, Default, Serialize, Deserialize, ToSchema)]
#[serde(rename_all = "camelCase", default)]
pub struct AeMarker {
    /// The composition time in milliseconds.
    pub time: f64,
    /// The marker comment.
    pub comment: String,
    /// The marker kind, when known (`origin`, `layer`, `group`, `ignore`, `bool`).
    #[serde(skip_serializing_if = "Option::is_none")]
    pub kind: Option<String>,
    /// The classified marker value, when known.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub value: Option<String>,
}

/// A supported After Effects effect on a layer.
#[derive(Debug, Clone, PartialEq, Default, Serialize, Deserialize, ToSchema)]
#[serde(rename_all = "camelCase", default)]
pub struct AeEffect {
    /// The 1-based effect index in the effect stack.
    pub effect_index: u32,
    /// The After Effects match name (e.g. `ADBE Fill`).
    pub match_name: String,
    /// The effect family (`fill`, `audioSpectrum`, `audioWaveform`, ...).
    pub effect_type: String,
    /// The effect parameters, including color keyframes for `fill`.
    #[serde(skip_serializing_if = "Option::is_none")]
    #[schema(value_type = Option<Object>)]
    pub params: Option<serde_json::Value>,
    /// The effect row id from a live extraction.
    #[serde(default, skip_serializing_if = "Option::is_none")]
    pub id: Option<u32>,
    /// The effect display name.
    #[serde(default, skip_serializing_if = "Option::is_none")]
    pub display_name: Option<String>,
    /// The effect category.
    #[serde(default, skip_serializing_if = "Option::is_none")]
    pub category: Option<String>,
    /// Whether the effect is enabled.
    #[serde(default = "default_enabled")]
    pub enabled: bool,
    /// Where the parameter definitions come from (`instance`, `project`, `otherInstance`, `missing`).
    #[serde(default, skip_serializing_if = "Option::is_none")]
    pub definition_source: Option<String>,
    /// The parameter default values.
    #[serde(default, skip_serializing_if = "Option::is_none")]
    #[schema(value_type = Option<Object>)]
    pub defaults: Option<serde_json::Value>,
    /// The parameter definitions (name, kind, options, range, default).
    #[serde(default, skip_serializing_if = "Option::is_none")]
    #[schema(value_type = Option<Object>)]
    pub param_definitions: Option<serde_json::Value>,
    /// The effect's arbitrary data as JSON.
    #[serde(default, skip_serializing_if = "Option::is_none")]
    #[schema(value_type = Option<Object>)]
    pub arbitrary: Option<serde_json::Value>,
    /// Decoded Curves arbitrary data, when present.
    #[serde(default, skip_serializing_if = "Option::is_none")]
    pub curves: Option<AeCurves>,
    /// Decoded Levels arbitrary data, when present.
    #[serde(default, skip_serializing_if = "Option::is_none")]
    pub levels: Option<AeLevels>,
    /// Decoded Hue/Saturation arbitrary data, when present.
    #[serde(default, skip_serializing_if = "Option::is_none")]
    pub hue_saturation: Option<AeHueSaturation>,
    /// Decoded Mesh Warp arbitrary data, when present.
    #[serde(default, skip_serializing_if = "Option::is_none")]
    pub mesh_warp: Option<AeMeshWarp>,
    /// Decoded EXtractoR channel names, when present.
    #[serde(default, skip_serializing_if = "Option::is_none")]
    pub extractor: Option<AeExtractor>,
    /// Decoded Cryptomatte layer and selection, when present.
    #[serde(default, skip_serializing_if = "Option::is_none")]
    pub cryptomatte: Option<AeCryptomatte>,
    /// Decoded IDentifier channel type, when present.
    #[serde(default, skip_serializing_if = "Option::is_none")]
    pub identifier_channel: Option<String>,
    /// Expressions on this effect's parameters.
    #[serde(default, skip_serializing_if = "Vec::is_empty")]
    pub expressions: Vec<AeExpression>,
}

/// A shape geometry item with its paint details.
#[derive(Debug, Clone, PartialEq, Default, Serialize, Deserialize, ToSchema)]
#[serde(rename_all = "camelCase", default)]
pub struct AeShape {
    /// The geometry kind (`rect`, `ellipse`, `star`, `path`).
    pub shape_type: String,
    pub pos_offset_x: Option<f64>,
    pub pos_offset_y: Option<f64>,
    pub skew: Option<f64>,
    pub skew_axis: Option<f64>,
    pub vertices_json: Option<String>,
    pub shape_size_x: Option<f64>,
    pub shape_size_y: Option<f64>,
    pub rect_roundness: Option<f64>,
    pub poly_points: Option<f64>,
    pub rotation: Option<f64>,
    pub inner_radius: Option<f64>,
    pub inner_roundness: Option<f64>,
    pub outer_radius: Option<f64>,
    pub outer_roundness: Option<f64>,
    pub has_stroke: bool,
    pub stroke_width: Option<f64>,
    pub line_cap: Option<String>,
    pub line_join: Option<String>,
    pub line_miter_limit: Option<f64>,
    pub has_dash: bool,
    pub dash_spacing: Option<f64>,
    pub dash_gap: Option<f64>,
    pub dash_offset: Option<f64>,
    pub has_fill: bool,
    pub fill_composite: Option<String>,
    /// The fill color (`#rrggbb`), when read from the vector paint.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub fill_color: Option<String>,
    /// The stroke color (`#rrggbb`), when read from the vector paint.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub stroke_color: Option<String>,
    /// The shape group path (`name/name`), when nested.
    #[serde(default, skip_serializing_if = "Option::is_none")]
    pub group_path: Option<String>,
    /// The fill opacity in percent.
    #[serde(default, skip_serializing_if = "Option::is_none")]
    pub fill_opacity: Option<f64>,
    /// The stroke opacity in percent.
    #[serde(default, skip_serializing_if = "Option::is_none")]
    pub stroke_opacity: Option<f64>,
    /// The gradient type (`linear`, `radial`).
    #[serde(default, skip_serializing_if = "Option::is_none")]
    pub gradient_type: Option<String>,
    /// The gradient start point.
    #[serde(default, skip_serializing_if = "Option::is_none")]
    pub gradient_start_x: Option<f64>,
    /// The gradient start point.
    #[serde(default, skip_serializing_if = "Option::is_none")]
    pub gradient_start_y: Option<f64>,
    /// The gradient end point.
    #[serde(default, skip_serializing_if = "Option::is_none")]
    pub gradient_end_x: Option<f64>,
    /// The gradient end point.
    #[serde(default, skip_serializing_if = "Option::is_none")]
    pub gradient_end_y: Option<f64>,
    /// Trim Paths start in percent.
    #[serde(default, skip_serializing_if = "Option::is_none")]
    pub trim_start: Option<f64>,
    /// Trim Paths end in percent.
    #[serde(default, skip_serializing_if = "Option::is_none")]
    pub trim_end: Option<f64>,
    /// Trim Paths offset in degrees.
    #[serde(default, skip_serializing_if = "Option::is_none")]
    pub trim_offset: Option<f64>,
    /// Repeater copies.
    #[serde(default, skip_serializing_if = "Option::is_none")]
    pub repeater_copies: Option<f64>,
    /// Repeater offset x.
    #[serde(default, skip_serializing_if = "Option::is_none")]
    pub repeater_offset_x: Option<f64>,
    /// Repeater offset y.
    #[serde(default, skip_serializing_if = "Option::is_none")]
    pub repeater_offset_y: Option<f64>,
    /// Repeater rotation in degrees.
    #[serde(default, skip_serializing_if = "Option::is_none")]
    pub repeater_rotation: Option<f64>,
    /// Repeater scale in percent.
    #[serde(default, skip_serializing_if = "Option::is_none")]
    pub repeater_scale: Option<f64>,
    /// Round Corners radius.
    #[serde(default, skip_serializing_if = "Option::is_none")]
    pub round_radius: Option<f64>,
    /// Merge Paths mode code.
    #[serde(default, skip_serializing_if = "Option::is_none")]
    pub merge_mode: Option<i64>,
    /// Offset Paths amount.
    #[serde(default, skip_serializing_if = "Option::is_none")]
    pub offset_amount: Option<f64>,
    /// Pucker & Bloat amount.
    #[serde(default, skip_serializing_if = "Option::is_none")]
    pub pucker_amount: Option<f64>,
    /// Twist angle in degrees.
    #[serde(default, skip_serializing_if = "Option::is_none")]
    pub twist_angle: Option<f64>,
    /// Wiggle Paths size.
    #[serde(default, skip_serializing_if = "Option::is_none")]
    pub wiggle_amount: Option<f64>,
    /// Wiggle Paths frequency.
    #[serde(default, skip_serializing_if = "Option::is_none")]
    pub wiggle_frequency: Option<f64>,
    /// Zig Zag size.
    #[serde(default, skip_serializing_if = "Option::is_none")]
    pub zigzag_size: Option<f64>,
    /// Zig Zag ridges per segment.
    #[serde(default, skip_serializing_if = "Option::is_none")]
    pub zigzag_ridges: Option<f64>,
    /// Any additional shape operators as JSON.
    #[serde(default, skip_serializing_if = "Option::is_none")]
    #[schema(value_type = Option<Object>)]
    pub operators: Option<serde_json::Value>,
    /// Shape group transform position x.
    #[serde(default, skip_serializing_if = "Option::is_none")]
    pub group_position_x: Option<f64>,
    /// Shape group transform position y.
    #[serde(default, skip_serializing_if = "Option::is_none")]
    pub group_position_y: Option<f64>,
    /// Shape group transform anchor x.
    #[serde(default, skip_serializing_if = "Option::is_none")]
    pub group_anchor_x: Option<f64>,
    /// Shape group transform anchor y.
    #[serde(default, skip_serializing_if = "Option::is_none")]
    pub group_anchor_y: Option<f64>,
    /// Shape group transform scale x (percent).
    #[serde(default, skip_serializing_if = "Option::is_none")]
    pub group_scale_x: Option<f64>,
    /// Shape group transform scale y (percent).
    #[serde(default, skip_serializing_if = "Option::is_none")]
    pub group_scale_y: Option<f64>,
    /// Shape group transform rotation in degrees.
    #[serde(default, skip_serializing_if = "Option::is_none")]
    pub group_rotation: Option<f64>,
    /// Shape group opacity in percent.
    #[serde(default, skip_serializing_if = "Option::is_none")]
    pub group_opacity: Option<f64>,
}

/// One layer style (Drop Shadow, Outer Glow, Bevel and Emboss, ...).
#[derive(Debug, Clone, PartialEq, Default, Serialize, Deserialize, ToSchema)]
#[serde(rename_all = "camelCase", default)]
pub struct AeLayerStyle {
    /// The style name (`Drop Shadow`, `Stroke`, ...).
    pub name: String,
    /// The style properties keyed by After Effects match name.
    #[serde(skip_serializing_if = "Option::is_none")]
    #[schema(value_type = Option<Object>)]
    pub properties: Option<serde_json::Value>,
}

/// A text animator selector (range, wiggly, expression).
#[derive(Debug, Clone, PartialEq, Serialize, Deserialize, ToSchema)]
#[serde(rename_all = "camelCase", default)]
pub struct AeTextSelector {
    /// The selector units (`percent`, `index`).
    pub units: String,
    /// The combine mode (`add`, `subtract`, `intersect`, `min`, `max`, `difference`).
    pub mode: String,
    /// The range shape (`square`, `rampUp`, `rampDown`, `triangle`, `round`, `smooth`).
    pub shape: String,
    /// The selector smoothness in percent.
    pub smoothness: f64,
    /// Ease high in percent.
    pub ease_high: f64,
    /// Ease low in percent.
    pub ease_low: f64,
    /// Whether the selector order is randomized.
    pub randomize: bool,
    /// The randomize seed.
    pub seed: u64,
    /// The selector amount in percent.
    pub amount: f64,
    /// The selector offset.
    pub offset: f64,
    /// The selector start.
    pub start: f64,
    /// The selector end.
    pub end: f64,
    /// What the selector is based on (`characters`, `charactersExcludingSpaces`, `words`, `lines`, `glyphs`).
    pub based_on: String,
    /// The expression selector source, when present.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub expression: Option<String>,
    /// Additional raw selector properties.
    #[serde(skip_serializing_if = "Option::is_none")]
    #[schema(value_type = Option<Object>)]
    pub properties: Option<serde_json::Value>,
}

impl Default for AeTextSelector {
    fn default() -> Self {
        AeTextSelector {
            units: "percent".to_string(),
            mode: "add".to_string(),
            shape: "square".to_string(),
            smoothness: 0.0,
            ease_high: 0.0,
            ease_low: 0.0,
            randomize: false,
            seed: 0,
            amount: 100.0,
            offset: 0.0,
            start: 0.0,
            end: 100.0,
            based_on: "characters".to_string(),
            expression: None,
            properties: None,
        }
    }
}

/// A text animator group: per-character properties and selectors.
#[derive(Debug, Clone, PartialEq, Default, Serialize, Deserialize, ToSchema)]
#[serde(rename_all = "camelCase", default)]
pub struct AeTextAnimator {
    /// The animator name.
    pub name: String,
    /// Animator properties keyed by After Effects match name (positions are
    /// pixels, scale/opacities percent, rotation/skew degrees, tracking pixels).
    #[serde(skip_serializing_if = "Option::is_none")]
    #[schema(value_type = Option<Object>)]
    pub properties: Option<serde_json::Value>,
    /// The animator's selectors.
    #[serde(skip_serializing_if = "Vec::is_empty")]
    pub selectors: Vec<AeTextSelector>,
}

/// A native parametric 3D primitive layer rendered with CPU 3D projection.
#[derive(Debug, Clone, PartialEq, Serialize, Deserialize, ToSchema)]
#[serde(rename_all = "camelCase", default)]
pub struct AePrimitive3d {
    /// `cube`, `sphere`, `plane`, `torus`, `cone` or `cylinder`.
    pub kind: String,
    /// Width in composition pixels.
    pub size_x: f64,
    /// Height in composition pixels.
    pub size_y: f64,
    /// Depth in composition pixels.
    pub size_z: f64,
    /// Longitude/radial segments.
    pub segments: u32,
    /// Latitude/ring segments.
    pub rings: u32,
    /// Base color (`#rrggbb`).
    #[serde(skip_serializing_if = "Option::is_none")]
    pub color: Option<String>,
    /// X rotation in degrees.
    pub rotation_x: f64,
    /// Y rotation in degrees.
    pub rotation_y: f64,
    /// Z rotation in degrees.
    pub rotation_z: f64,
    /// Draw face outlines instead of filled faces.
    pub wireframe: bool,
}

impl Default for AePrimitive3d {
    fn default() -> Self {
        AePrimitive3d {
            kind: "cube".to_string(),
            size_x: 100.0,
            size_y: 100.0,
            size_z: 100.0,
            segments: 24,
            rings: 12,
            color: Some("#cccccc".to_string()),
            rotation_x: 25.0,
            rotation_y: 35.0,
            rotation_z: 0.0,
            wireframe: false,
        }
    }
}

/// One Puppet pin with position, starch, bend and advanced/overlap data.
#[derive(Debug, Clone, PartialEq, Default, Serialize, Deserialize, ToSchema)]
#[serde(rename_all = "camelCase", default)]
pub struct AePuppetPin {
    /// Pin name.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub name: Option<String>,
    /// Current pin position `[x, y]` (normalized `0..1` or pixels when > 2).
    #[serde(skip_serializing_if = "Vec::is_empty")]
    pub position: Vec<f64>,
    /// Rest position `[x, y]` at binding time.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub rest_position: Option<Vec<f64>>,
    /// Starch amount in percent.
    pub starch: f64,
    /// Bend amount in percent/degrees.
    pub bend: f64,
    /// Advanced puppet options as JSON.
    #[serde(skip_serializing_if = "Option::is_none")]
    #[schema(value_type = Option<Object>)]
    pub advanced: Option<serde_json::Value>,
    /// Overlap/overlay options as JSON.
    #[serde(skip_serializing_if = "Option::is_none")]
    #[schema(value_type = Option<Object>)]
    pub overlap: Option<serde_json::Value>,
}

/// Puppet pin data on a layer.
#[derive(Debug, Clone, PartialEq, Serialize, Deserialize, ToSchema)]
#[serde(rename_all = "camelCase", default)]
pub struct AePuppet {
    /// Whether the puppet effect is enabled.
    pub enabled: bool,
    /// The pins.
    #[serde(skip_serializing_if = "Vec::is_empty")]
    pub pins: Vec<AePuppetPin>,
    /// Raw mesh/advanced data as JSON.
    #[serde(skip_serializing_if = "Option::is_none")]
    #[schema(value_type = Option<Object>)]
    pub mesh: Option<serde_json::Value>,
}

impl Default for AePuppet {
    fn default() -> Self {
        AePuppet {
            enabled: true,
            pins: Vec::new(),
            mesh: None,
        }
    }
}

/// A text layer's document details.
#[derive(Debug, Clone, PartialEq, Default, Serialize, Deserialize, ToSchema)]
#[serde(rename_all = "camelCase", default)]
pub struct AeText {
    pub input: String,
    pub font_name: Option<String>,
    pub font_family: Option<String>,
    pub font_location: Option<String>,
    pub font_size: Option<f64>,
    pub tracking: Option<f64>,
    pub tsume: Option<f64>,
    pub scale_x: Option<f64>,
    pub scale_y: Option<f64>,
    pub baseline_shift: Option<f64>,
    pub baseline_locs: Option<String>,
    pub all_caps: bool,
    pub font_style: Option<String>,
    pub line_height: Option<f64>,
    pub horizontal: bool,
    pub has_color_fill: bool,
    pub color: Option<String>,
    pub has_stroke: bool,
    pub stroke_color: Option<String>,
    pub stroke_thickness: Option<f64>,
    /// The paragraph (box) text frame.
    #[serde(default, skip_serializing_if = "Option::is_none")]
    pub box_frame: Option<AeTextBox>,
    /// The document's font list.
    #[serde(default, skip_serializing_if = "Vec::is_empty")]
    pub fonts: Vec<String>,
    /// The selected font index.
    #[serde(default, skip_serializing_if = "Option::is_none")]
    pub font_index: Option<u32>,
    /// Style runs.
    #[serde(default, skip_serializing_if = "Vec::is_empty")]
    pub style_runs: Vec<AeTextStyleRun>,
    /// Paragraph runs.
    #[serde(default, skip_serializing_if = "Vec::is_empty")]
    pub paragraph_runs: Vec<AeTextParagraphRun>,
    /// Manual kerning runs.
    #[serde(default, skip_serializing_if = "Vec::is_empty")]
    pub kerning: Vec<AeKernRun>,
    /// The paragraph justification.
    #[serde(default, skip_serializing_if = "Option::is_none")]
    pub justification: Option<String>,
    /// Whether faux bold is on.
    #[serde(default)]
    pub faux_bold: bool,
    /// Whether faux italic is on.
    #[serde(default)]
    pub faux_italic: bool,
    /// Whether fill is applied.
    #[serde(default)]
    pub apply_fill: bool,
    /// Whether stroke is applied.
    #[serde(default)]
    pub apply_stroke: bool,
    /// Whether stroke draws over fill.
    #[serde(default)]
    pub stroke_over_fill: bool,
    /// The line orientation (`horizontal`/`vertical`).
    #[serde(default, skip_serializing_if = "Option::is_none")]
    pub line_orientation: Option<String>,
    /// The text composer name.
    #[serde(default, skip_serializing_if = "Option::is_none")]
    pub text_composer: Option<String>,
    /// Text animators (per-character properties and selectors).
    #[serde(default, skip_serializing_if = "Vec::is_empty")]
    pub animators: Vec<AeTextAnimator>,
}

/// A solid layer's source details.
#[derive(Debug, Clone, PartialEq, Default, Serialize, Deserialize, ToSchema)]
#[serde(rename_all = "camelCase", default)]
pub struct AeSolid {
    pub bitmap_width: u32,
    pub bitmap_height: u32,
    /// The solid color (`#rrggbb`).
    pub color: String,
    pub hide: bool,
}

/// The marker hints AeToOsb reads from a layer's marker comments.
#[derive(Debug, Clone, PartialEq, Eq, Default)]
pub(super) struct MarkerHints {
    pub(super) layer: Option<OsbLayer>,
    pub(super) origin: Option<OsbOrigin>,
    pub(super) group: Option<String>,
    pub(super) ignore: bool,
}

/// The canonical osu! layer for a marker alias, or `None`.
pub(super) fn layer_marker(comment: &str) -> Option<OsbLayer> {
    match comment.trim().to_ascii_lowercase().as_str() {
        "bg" | "background" => Some(OsbLayer::Background),
        "f" | "fail" => Some(OsbLayer::Fail),
        "p" | "pass" => Some(OsbLayer::Pass),
        "fg" | "foreground" => Some(OsbLayer::Foreground),
        "o" | "overlay" => Some(OsbLayer::Overlay),
        _ => None,
    }
}

/// The canonical osu! origin for a marker alias, or `None`.
pub(super) fn origin_marker(comment: &str) -> Option<OsbOrigin> {
    match comment.trim().to_ascii_lowercase().as_str() {
        "tl" | "topleft" => Some(OsbOrigin::TopLeft),
        "tc" | "topcentre" | "topcenter" => Some(OsbOrigin::TopCentre),
        "tr" | "topright" => Some(OsbOrigin::TopRight),
        "cl" | "centreleft" | "centerleft" => Some(OsbOrigin::CentreLeft),
        "c" | "centre" | "center" => Some(OsbOrigin::Centre),
        "cr" | "centreright" | "centerright" => Some(OsbOrigin::CentreRight),
        "bl" | "bottomleft" => Some(OsbOrigin::BottomLeft),
        "bc" | "bottomcentre" | "bottomcenter" => Some(OsbOrigin::BottomCentre),
        "br" | "bottomright" => Some(OsbOrigin::BottomRight),
        _ => None,
    }
}

/// Classify a marker comment into `(kind, value)` for the marker details model.
pub(super) fn classify_marker(comment: &str) -> (String, Option<String>) {
    let text = comment.trim();
    if text.eq_ignore_ascii_case("ignore") {
        return ("ignore".into(), None);
    }
    if let Some(origin) = origin_marker(text) {
        return ("origin".into(), Some(origin.name().into()));
    }
    if let Some(layer) = layer_marker(text) {
        return ("layer".into(), Some(layer.name().into()));
    }
    if text.contains(';') {
        return ("group".into(), None);
    }
    ("bool".into(), None)
}

/// Read the origin/layer/group/ignore hints from marker comments.
pub(super) fn marker_hints(markers: &[AeMarker]) -> MarkerHints {
    let mut hints = MarkerHints::default();
    for marker in markers {
        let comment = &marker.comment;
        if comment.contains(';') {
            let lower = comment.to_ascii_lowercase();
            if lower.starts_with("group;") || lower.starts_with("g;") {
                hints.group = Some(comment.clone());
            }
            continue;
        }
        if comment.trim().eq_ignore_ascii_case("ignore") {
            hints.ignore = true;
        }
        if hints.origin.is_none() {
            hints.origin = origin_marker(comment);
        }
        if hints.layer.is_none() {
            hints.layer = layer_marker(comment);
        }
    }
    hints
}

/// A `#rrggbb` hex color from an After Effects color stream (0..1 or 0..255).
pub(super) fn color_hex(values: &[f64]) -> Option<String> {
    if values.len() < 3 {
        return None;
    }
    let raw = &values[..3];
    let scaled = raw.iter().any(|value| *value > 1.000_001);
    let channel = |value: f64| {
        let byte = if scaled { value } else { value * 255.0 };
        byte.round().clamp(0.0, 255.0) as u8
    };
    Some(format!(
        "#{:02x}{:02x}{:02x}",
        channel(raw[0]),
        channel(raw[1]),
        channel(raw[2])
    ))
}

/// Normalize an asset path to a project-relative path (AeToOsb's rule: never
/// persist an absolute path; paths outside the root keep their file name).
pub fn project_relative_path(root: Option<&str>, path: &str) -> String {
    let normalize = |value: &str| {
        value
            .replace('\\', "/")
            .trim_start_matches("./")
            .trim_end_matches('/')
            .to_string()
    };
    let normalize_relative = |value: &str| -> String {
        let mut out = String::new();
        let mut previous_slash = false;
        for ch in value.replace('\\', "/").chars() {
            if ch == '/' {
                if !previous_slash && !out.is_empty() {
                    out.push(ch);
                }
                previous_slash = true;
            } else {
                out.push(ch);
                previous_slash = false;
            }
        }
        let out = out.trim_start_matches("./").to_string();
        out
    };
    let absolute = |value: &str| {
        value.starts_with('/') || value.starts_with('\\') || value.as_bytes().get(1) == Some(&b':')
    };
    let abs = normalize(path);
    if path.is_empty() {
        return String::new();
    }
    if !absolute(path) && !abs.starts_with("..") {
        return normalize_relative(&abs);
    }
    if let Some(root) = root.map(normalize).filter(|root| !root.is_empty()) {
        if let Some(rest) = abs.strip_prefix(&format!("{root}/")) {
            return normalize_relative(rest);
        }
        let lower_abs = abs.to_ascii_lowercase();
        let lower_prefix = format!("{}/", root.to_ascii_lowercase());
        if lower_abs.starts_with(&lower_prefix) {
            return normalize_relative(&abs[lower_prefix.len()..]);
        }
    }
    abs.rsplit('/').next().unwrap_or(&abs).to_string()
}
