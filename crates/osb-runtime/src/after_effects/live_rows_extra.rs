//! Extended live-extraction rows and the normalized detail models they map to.
//!
//! The original extraction tables cover compositions, layers, keyframes,
//! effects, markers, solids, shapes and text. These models add the structural
//! metadata ExtendScript can read without evaluating expressions: expressions,
//! masks, track mattes, camera/light properties, richer effect definitions,
//! text runs and shape operators. Every row field has a backward-compatible
//! default so older project databases keep working.

use serde::{Deserialize, Serialize};
use utoipa::ToSchema;

fn default_true() -> bool {
    true
}

fn default_opacity() -> f64 {
    100.0
}

/// An `expressions` row of a live After Effects extraction.
#[derive(Debug, Clone, PartialEq, Serialize, Deserialize, ToSchema)]
#[serde(rename_all = "snake_case", default)]
pub struct AeExpressionRow {
    /// The row id.
    pub id: u32,
    /// The layer row id.
    pub layer_id: u32,
    /// The effect row id, for effect property expressions.
    pub effect_id: Option<u32>,
    /// The property name or match name.
    pub property: String,
    /// The property axis (`""`, `x`, `y`, `z`).
    pub axis: String,
    /// The After Effects match name of the property, when known.
    pub match_name: Option<String>,
    /// The expression source (`property.expression`).
    pub source: String,
    /// Whether the expression is enabled.
    #[serde(default = "default_true")]
    pub enabled: bool,
    /// The explicit disabled flag (`tdb4` byte 119 / `expressionEnabled` false).
    #[serde(default)]
    pub disabled: bool,
    /// The expression error reported by After Effects, when any.
    pub error: Option<String>,
}

impl Default for AeExpressionRow {
    fn default() -> Self {
        Self {
            id: 0,
            layer_id: 0,
            effect_id: None,
            property: String::new(),
            axis: String::new(),
            match_name: None,
            source: String::new(),
            enabled: true,
            disabled: false,
            error: None,
        }
    }
}

/// A `masks` row of a live After Effects extraction.
#[derive(Debug, Clone, PartialEq, Serialize, Deserialize, ToSchema)]
#[serde(rename_all = "snake_case", default)]
pub struct AeMaskRow {
    /// The row id.
    pub id: u32,
    /// The layer row id.
    pub layer_id: u32,
    /// The 1-based mask index in the mask parade.
    pub mask_index: u32,
    /// The mask name.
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
    #[serde(default = "default_opacity")]
    pub opacity: f64,
    /// The mask expansion in pixels.
    pub expansion: f64,
    /// The mask path as JSON (`{ "vertices": [...], "closed": true }`, or an array of subpaths).
    pub path_json: Option<String>,
    /// The animated mask path keys as JSON (`[{ "time": 0, "value": {...} }]` or ms).
    pub path_keys_json: Option<String>,
}

impl Default for AeMaskRow {
    fn default() -> Self {
        Self {
            id: 0,
            layer_id: 0,
            mask_index: 0,
            name: None,
            mode: "add".to_string(),
            inverted: false,
            feather_x: 0.0,
            feather_y: 0.0,
            opacity: 100.0,
            expansion: 0.0,
            path_json: None,
            path_keys_json: None,
        }
    }
}

/// A `mattes` row of a live After Effects extraction.
#[derive(Debug, Clone, PartialEq, Serialize, Deserialize, ToSchema)]
#[serde(rename_all = "snake_case", default)]
pub struct AeMatteRow {
    /// The row id.
    pub id: u32,
    /// The layer row id the matte applies to.
    pub layer_id: u32,
    /// The matte mode (`alpha`, `alphaInverted`, `luma`, `lumaInverted`).
    pub mode: String,
    /// Whether the matte is inverted.
    pub inverted: bool,
    /// Whether the matte is linked to the source layer (`setTrackMatte`).
    #[serde(default = "default_true")]
    pub linked: bool,
    /// The matte layer row id.
    pub matte_layer_id: Option<u32>,
    /// The matte layer index in the composition.
    pub matte_layer_index: Option<f64>,
    /// The matte layer name.
    pub matte_layer_name: Option<String>,
    /// The After Effects layer id of the matte layer.
    pub matte_ae_layer_id: Option<i64>,
}

impl Default for AeMatteRow {
    fn default() -> Self {
        Self {
            id: 0,
            layer_id: 0,
            mode: "alpha".to_string(),
            inverted: false,
            linked: true,
            matte_layer_id: None,
            matte_layer_index: None,
            matte_layer_name: None,
            matte_ae_layer_id: None,
        }
    }
}

/// A `cameras` row of a live After Effects extraction.
#[derive(Debug, Clone, PartialEq, Default, Serialize, Deserialize, ToSchema)]
#[serde(rename_all = "snake_case", default)]
pub struct AeCameraRow {
    /// The layer row id.
    pub layer_id: u32,
    /// The camera zoom in pixels.
    pub zoom: Option<f64>,
    /// The position (`[x, y, z]`) as JSON.
    pub position: Option<String>,
    /// The point of interest (`[x, y, z]`) as JSON.
    pub point_of_interest: Option<String>,
    /// The orientation (`[x, y, z]` degrees) as JSON.
    pub orientation: Option<String>,
    /// Whether the camera auto-focuses.
    pub auto_focus: bool,
    /// The focus distance in pixels.
    pub focus_distance: Option<f64>,
    /// The aperture in pixels.
    pub aperture: Option<f64>,
    /// The depth-of-field blur level in percent.
    pub blur_level: Option<f64>,
    /// Whether depth of field is enabled.
    pub depth_of_field: bool,
    /// Any remaining camera properties as JSON.
    pub properties_json: Option<String>,
}

/// A `lights` row of a live After Effects extraction.
#[derive(Debug, Clone, PartialEq, Default, Serialize, Deserialize, ToSchema)]
#[serde(rename_all = "snake_case", default)]
pub struct AeLightRow {
    /// The layer row id.
    pub layer_id: u32,
    /// The light type (`parallel`, `spot`, `point`, `ambient`).
    pub light_type: String,
    /// The light intensity in percent.
    pub intensity: Option<f64>,
    /// The light color (`#rrggbb`).
    pub color: Option<String>,
    /// The light radius in pixels.
    pub radius: Option<f64>,
    /// The light falloff distance in pixels.
    pub falloff: Option<f64>,
    /// Whether the light casts shadows.
    pub casts_shadows: bool,
    /// The shadow darkness in percent.
    pub shadow_darkness: Option<f64>,
    /// The shadow diffusion in pixels.
    pub shadow_diffusion: Option<f64>,
    /// Any remaining light properties as JSON.
    pub properties_json: Option<String>,
}

/// The on-disk format of an optional static enrichment project.
#[derive(Debug, Clone, Copy, PartialEq, Eq, Serialize, Deserialize, ToSchema)]
#[serde(rename_all = "lowercase")]
pub enum AeStaticFormat {
    /// Binary RIFX `.aep`.
    Aep,
    /// XML `.aepx`.
    Aepx,
}

/// An optional static `.aep`/`.aepx` project supplied to enrich live rows.
#[derive(Debug, Clone, Default, Serialize, Deserialize, ToSchema)]
#[serde(rename_all = "camelCase")]
pub struct AeLiveEnrichment {
    /// The static project file path (used when `bytes` is empty).
    #[serde(default, skip_serializing_if = "Option::is_none")]
    pub path: Option<String>,
    /// The static project bytes.
    #[serde(default, skip_serializing_if = "Vec::is_empty")]
    #[serde(with = "osb_core::binary")]
    pub bytes: Vec<u8>,
    /// The format; inferred from the path or content when absent.
    #[serde(default, skip_serializing_if = "Option::is_none")]
    pub format: Option<AeStaticFormat>,
    /// The static file's modification time in milliseconds, for the stale guard.
    #[serde(default, skip_serializing_if = "Option::is_none")]
    pub mtime_ms: Option<f64>,
    /// The static file's checksum, for the stale guard.
    #[serde(default, skip_serializing_if = "Option::is_none")]
    pub checksum: Option<String>,
    /// The static file's version/save stamp, for the stale guard.
    #[serde(default, skip_serializing_if = "Option::is_none")]
    pub version: Option<String>,
}
