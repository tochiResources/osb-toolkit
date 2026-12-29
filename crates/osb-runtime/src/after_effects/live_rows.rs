use serde::{Deserialize, Serialize};
use utoipa::ToSchema;

use super::live_rows_extra::{AeCameraRow, AeExpressionRow, AeLightRow, AeMaskRow, AeMatteRow};
use super::{AeLayerType, AeMarker, OsbEasing, OsbLayer, OsbOrigin};

/// A `compositions` row of a live After Effects extraction.
#[derive(Debug, Clone, PartialEq, Default, Serialize, Deserialize, ToSchema)]
#[serde(rename_all = "snake_case", default)]
pub struct AeCompositionRow {
    /// The row id (referenced by `AeLayerRow.comp_id`).
    pub id: u32,
    /// The project name.
    pub project: String,
    /// The composition name.
    pub name: String,
    /// The After Effects item id.
    pub comp_id: i64,
    /// The work-area start in milliseconds.
    pub start_ms: f64,
    /// The work-area end in milliseconds.
    pub end_ms: f64,
    /// The duration in milliseconds.
    pub duration_ms: f64,
    /// The frame rate.
    pub frame_rate: f64,
    /// The frame duration in milliseconds.
    pub frame_duration_ms: f64,
    /// The width in pixels.
    pub width: u32,
    /// The height in pixels.
    pub height: u32,
    /// Whether the composition has a camera.
    pub has_camera: bool,
    /// Whether the composition is nested inside another composition.
    pub within_composition: bool,
    /// The parent layer row id, when nested.
    pub parent_layer_id: Option<u32>,
    /// The composition time scale (units per second).
    pub time_scale: Option<u32>,
    /// The frame duration in time-base units.
    pub frame_duration: Option<u32>,
    /// The pixel aspect x component.
    pub pixel_aspect_x: Option<f64>,
    /// The pixel aspect y component.
    pub pixel_aspect_y: Option<f64>,
    /// The work-area start in milliseconds.
    pub work_area_start_ms: Option<f64>,
    /// The work-area end in milliseconds.
    pub work_area_end_ms: Option<f64>,
    /// The shutter angle in degrees.
    pub shutter_angle: Option<f64>,
    /// Whether composition motion blur is enabled.
    pub motion_blur: bool,
    /// The background color (`#rrggbb`).
    pub background_color: Option<String>,
    /// The renderer name.
    pub renderer: Option<String>,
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
    /// The duration in milliseconds.
    pub duration_ms: f64,
    /// Whether the layer is visible.
    pub visible: bool,
    /// Whether the layer blends additively.
    pub additive: bool,
    /// Whether the layer's audio is enabled.
    pub audio_enabled: bool,
    /// The left audio level in decibels.
    pub audio_level_left: Option<f64>,
    /// The right audio level in decibels.
    pub audio_level_right: Option<f64>,
    /// The layer comment.
    pub comment: Option<String>,
    /// The parent layer row id.
    pub parent_layer_id: Option<u32>,
    /// The parent layer name.
    pub parent_name: Option<String>,
    /// The parent layer index.
    pub parent_index: Option<f64>,
    /// Whether the frames are auto-generated.
    pub auto_gen: bool,
    /// The source frame rate.
    pub frame_rate: Option<f64>,
    /// Whether the layer is 3D.
    pub three_d: bool,
    /// Whether the layer was 3D (before conversion).
    pub was_three_d: bool,
    /// Whether the position dimensions are separated.
    pub dimensions_separated: bool,
    /// Whether text is 3D per character.
    pub three_d_per_char: bool,
    /// The sprite origin.
    pub origin: OsbOrigin,
    /// The source bitmap width.
    pub layer_bitmap_width: Option<u32>,
    /// The source bitmap height.
    pub layer_bitmap_height: Option<u32>,
    /// Whether a transform property has a key at the start.
    pub has_key_at_start: bool,
    /// Whether a transform property has a key at the end.
    pub has_key_at_end: bool,
    /// AeToOsb's `group;<name>;` marker comment.
    pub layer_group: Option<String>,
    /// The After Effects layer id (`Layer.id`).
    pub ae_layer_id: Option<i64>,
    /// The After Effects source item id (`Layer.source.id`).
    pub source_item_id: Option<i64>,
    /// The layer stretch in percent.
    pub stretch: Option<f64>,
    /// The layer quality (`best`, `draft`, `wireframe`).
    pub quality: Option<String>,
    /// The layer sampling (`bilinear`, `bicubic`).
    pub sampling: Option<String>,
    /// The frame-blending mode (`frameMix`, `pixelMotion`).
    pub frame_blending: Option<String>,
    /// Whether motion blur is enabled.
    pub motion_blur: bool,
    /// Whether this is an adjustment layer.
    pub adjustment_layer: bool,
    /// Whether this is a guide layer.
    pub guide_layer: bool,
    /// Whether transformations are collapsed.
    pub collapse_transformations: bool,
    /// Whether the layer is shy.
    pub shy: bool,
    /// Whether the layer is locked.
    pub locked: bool,
    /// Whether the layer is soloed.
    pub solo: bool,
    /// Whether effects are enabled.
    pub effects_enabled: bool,
    /// The layer label color index.
    pub label: Option<u8>,
    /// The time remap property as JSON.
    pub time_remap_json: Option<String>,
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
            duration_ms: 0.0,
            visible: true,
            additive: false,
            audio_enabled: false,
            audio_level_left: None,
            audio_level_right: None,
            comment: None,
            parent_layer_id: None,
            parent_name: None,
            parent_index: None,
            auto_gen: false,
            frame_rate: None,
            three_d: false,
            was_three_d: false,
            dimensions_separated: false,
            three_d_per_char: false,
            origin: OsbOrigin::Centre,
            layer_bitmap_width: None,
            layer_bitmap_height: None,
            has_key_at_start: false,
            has_key_at_end: false,
            layer_group: None,
            ae_layer_id: None,
            source_item_id: None,
            stretch: None,
            quality: None,
            sampling: None,
            frame_blending: None,
            motion_blur: false,
            adjustment_layer: false,
            guide_layer: false,
            collapse_transformations: false,
            shy: false,
            locked: false,
            solo: false,
            effects_enabled: true,
            label: None,
            time_remap_json: None,
        }
    }
}

/// A `keyframes` row of a live After Effects extraction.
#[derive(Debug, Clone, PartialEq, Default, Serialize, Deserialize, ToSchema)]
#[serde(rename_all = "snake_case", default)]
pub struct AeKeyframeRow {
    /// The row id.
    pub id: u32,
    /// The layer row id.
    pub layer_id: u32,
    /// The effect row id, for effect keyframes.
    pub effect_id: Option<u32>,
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

/// An `effects` row of a live After Effects extraction.
#[derive(Debug, Clone, PartialEq, Serialize, Deserialize, ToSchema)]
#[serde(rename_all = "snake_case", default)]
pub struct AeEffectRow {
    pub id: u32,
    pub layer_id: u32,
    pub effect_index: u32,
    pub match_name: String,
    pub effect_type: String,
    pub params_json: String,
    /// The effect display name.
    pub display_name: Option<String>,
    /// The effect category.
    pub category: Option<String>,
    /// Whether the effect is enabled.
    pub enabled: bool,
    /// Where the parameter definitions come from.
    pub definition_source: Option<String>,
    /// The parameter default values as JSON.
    pub defaults_json: Option<String>,
    /// The parameter definitions as JSON.
    pub param_definitions_json: Option<String>,
    /// The arbitrary data as JSON (Curves, Levels, Hue/Saturation, Mesh Warp).
    pub arbitrary_json: Option<String>,
}

impl Default for AeEffectRow {
    fn default() -> Self {
        Self {
            id: 0,
            layer_id: 0,
            effect_index: 0,
            match_name: String::new(),
            effect_type: String::new(),
            params_json: String::new(),
            display_name: None,
            category: None,
            enabled: true,
            definition_source: None,
            defaults_json: None,
            param_definitions_json: None,
            arbitrary_json: None,
        }
    }
}

/// A `markers` row of a live After Effects extraction.
#[derive(Debug, Clone, PartialEq, Default, Serialize, Deserialize, ToSchema)]
#[serde(rename_all = "snake_case", default)]
pub struct AeMarkerRow {
    pub id: u32,
    pub comp_id: Option<u32>,
    pub layer_id: Option<u32>,
    pub time_ms: f64,
    pub comment: String,
    pub kind: String,
    pub value: Option<String>,
}

/// A `solid` row of a live After Effects extraction.
#[derive(Debug, Clone, PartialEq, Default, Serialize, Deserialize, ToSchema)]
#[serde(rename_all = "snake_case", default)]
pub struct AeSolidRow {
    pub layer_id: u32,
    pub bitmap_width: u32,
    pub bitmap_height: u32,
    pub color: String,
    pub hide: bool,
}

/// A `shape` row of a live After Effects extraction.
#[derive(Debug, Clone, PartialEq, Default, Serialize, Deserialize, ToSchema)]
#[serde(rename_all = "snake_case", default)]
pub struct AeShapeRow {
    pub layer_id: u32,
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
    pub group_path: Option<String>,
    pub fill_opacity: Option<f64>,
    pub stroke_opacity: Option<f64>,
    pub gradient_type: Option<String>,
    pub gradient_start_x: Option<f64>,
    pub gradient_start_y: Option<f64>,
    pub gradient_end_x: Option<f64>,
    pub gradient_end_y: Option<f64>,
    pub trim_start: Option<f64>,
    pub trim_end: Option<f64>,
    pub trim_offset: Option<f64>,
    pub repeater_copies: Option<f64>,
    pub repeater_offset_x: Option<f64>,
    pub repeater_offset_y: Option<f64>,
    pub repeater_rotation: Option<f64>,
    pub repeater_scale: Option<f64>,
    pub round_radius: Option<f64>,
    pub merge_mode: Option<i64>,
    pub offset_amount: Option<f64>,
    pub pucker_amount: Option<f64>,
    pub twist_angle: Option<f64>,
    pub wiggle_amount: Option<f64>,
    pub wiggle_frequency: Option<f64>,
    pub zigzag_size: Option<f64>,
    pub zigzag_ridges: Option<f64>,
    pub operators_json: Option<String>,
}

/// A `text` row of a live After Effects extraction.
#[derive(Debug, Clone, PartialEq, Default, Serialize, Deserialize, ToSchema)]
#[serde(rename_all = "snake_case", default)]
pub struct AeTextRow {
    pub layer_id: u32,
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
    pub box_json: Option<String>,
    pub fonts_json: Option<String>,
    pub font_index: Option<u32>,
    pub style_runs_json: Option<String>,
    pub paragraph_runs_json: Option<String>,
    pub kerning_json: Option<String>,
    pub justification: Option<String>,
    pub faux_bold: bool,
    pub faux_italic: bool,
    pub apply_fill: bool,
    pub apply_stroke: bool,
    pub stroke_over_fill: bool,
    pub line_orientation: Option<String>,
    pub text_composer: Option<String>,
}

/// The rows of a live After Effects extraction (a project database).
#[derive(Debug, Clone, PartialEq, Default, Serialize, Deserialize, ToSchema)]
#[serde(rename_all = "camelCase")]
pub struct AeLiveSnapshot {
    /// The `compositions` rows.
    #[serde(default)]
    pub compositions: Vec<AeCompositionRow>,
    /// The `layers` rows, in extraction order.
    #[serde(default)]
    pub layers: Vec<AeLayerRow>,
    /// The `keyframes` rows.
    #[serde(default)]
    pub keyframes: Vec<AeKeyframeRow>,
    /// The `effects` rows.
    #[serde(default)]
    pub effects: Vec<AeEffectRow>,
    /// The `markers` rows.
    #[serde(default)]
    pub markers: Vec<AeMarkerRow>,
    /// The `solid` rows.
    #[serde(default)]
    pub solid: Vec<AeSolidRow>,
    /// The `shape` rows.
    #[serde(default)]
    pub shape: Vec<AeShapeRow>,
    /// The `text` rows.
    #[serde(default)]
    pub text: Vec<AeTextRow>,
    /// The `expressions` rows.
    #[serde(default)]
    pub expressions: Vec<AeExpressionRow>,
    /// The `masks` rows.
    #[serde(default)]
    pub masks: Vec<AeMaskRow>,
    /// The `mattes` rows.
    #[serde(default)]
    pub mattes: Vec<AeMatteRow>,
    /// The `cameras` rows.
    #[serde(default)]
    pub cameras: Vec<AeCameraRow>,
    /// The `lights` rows.
    #[serde(default)]
    pub lights: Vec<AeLightRow>,
    /// The extraction schema version.
    #[serde(default, skip_serializing_if = "Option::is_none")]
    pub schema_version: Option<u32>,
    /// The static project file the extraction came from, when known.
    #[serde(default, skip_serializing_if = "Option::is_none")]
    pub source_file: Option<String>,
    /// The static project's modification time in milliseconds, for the stale guard.
    #[serde(default, skip_serializing_if = "Option::is_none")]
    pub source_mtime_ms: Option<f64>,
    /// The static project's checksum, for the stale guard.
    #[serde(default, skip_serializing_if = "Option::is_none")]
    pub source_checksum: Option<String>,
    /// The static project's version/save stamp, for the stale guard.
    #[serde(default, skip_serializing_if = "Option::is_none")]
    pub source_version: Option<String>,
}

/// Convert a live marker row to the shared marker model.
pub(super) fn live_marker(row: &AeMarkerRow) -> AeMarker {
    let (kind, value) = if row.kind.is_empty() {
        super::details::classify_marker(&row.comment)
    } else {
        (
            row.kind.clone(),
            row.value
                .clone()
                .or_else(|| super::details::classify_marker(&row.comment).1),
        )
    };
    AeMarker {
        time: row.time_ms,
        comment: row.comment.clone(),
        kind: Some(kind),
        value,
    }
}
