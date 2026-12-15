//! Typed wire models for the 3D object parser, subdivision/procedural sprite
//! service and text planes. The implementation stays canonical in
//! `osb-runtime::storyboarding3d`.

use std::collections::BTreeMap;

use serde::{Deserialize, Serialize};
use utoipa::ToSchema;

use crate::math::{Color4, Matrix4, Vector2, Vector3};
use crate::storyboarding3d::Node3dInput;

/// The source up-axis for mesh parsing.
#[derive(Debug, Clone, Copy, PartialEq, Eq, Serialize, Deserialize, ToSchema, Default)]
#[serde(rename_all = "camelCase")]
pub enum UpAxis {
    /// Y-up (glTF and most engines).
    #[default]
    Y,
    /// Z-up (Blender default).
    Z,
}

/// Fine-grained mesh parsing/material options.
#[derive(Debug, Clone, PartialEq, Serialize, Deserialize, ToSchema, Default)]
#[serde(rename_all = "camelCase")]
pub struct ObjParseOptionsInput {
    /// Uniform vertex scale.
    #[serde(default)]
    pub scale: Option<f64>,
    /// Source up-axis.
    #[serde(default)]
    pub up_axis: Option<UpAxis>,
    /// The sprite path used by untextured faces.
    #[serde(default)]
    pub sprite_path: Option<String>,
    /// The sprite bitmap size used for scale conversion.
    #[serde(default)]
    pub bitmap_size: Option<[f64; 2]>,
    /// Material name -> sprite path.
    #[serde(default)]
    pub materials: BTreeMap<String, String>,
}

/// A text-based OBJ parsing request.
#[derive(Debug, Clone, PartialEq, Serialize, Deserialize, ToSchema)]
#[serde(rename_all = "camelCase")]
pub struct ParseObjRequest {
    /// The OBJ text.
    pub text: String,
    /// Parsing/material options.
    #[serde(default)]
    pub parse_options: ObjParseOptionsInput,
}

/// A binary STL/GLB parsing request.
#[derive(Debug, Clone, PartialEq, Serialize, Deserialize, ToSchema)]
#[serde(rename_all = "camelCase")]
pub struct ParseBytesRequest {
    /// The file bytes.
    pub bytes: Vec<u8>,
    /// Parsing/material options.
    #[serde(default)]
    pub parse_options: ObjParseOptionsInput,
}

/// The parsed mesh as a 3D mesh node ready to add to a scene.
pub type ParsedMeshResult = Node3dInput;

/// The sampled camera values needed by the orientation/subdivision algorithms.
#[derive(Debug, Clone, Copy, PartialEq, Serialize, Deserialize, ToSchema)]
#[serde(rename_all = "camelCase")]
pub struct Camera3dState {
    /// The camera view-projection matrix.
    pub view_projection: Matrix4,
    /// The camera aspect ratio.
    pub aspect_ratio: f64,
    /// The focus distance.
    pub focus_distance: f64,
    /// Screen pixels per world unit.
    pub resolution_scale: f64,
    /// Near clip.
    pub near_clip: f64,
    /// Near fade.
    pub near_fade: f64,
    /// Far fade.
    pub far_fade: f64,
    /// Far clip.
    pub far_clip: f64,
    /// DOF focus.
    pub dof_focus: f64,
    /// DOF range.
    pub dof_range: f64,
    /// DOF max blur.
    pub dof_max_blur: f64,
}

/// The projected sprite context used by subdivision and orientation.
#[derive(Debug, Clone, Copy, PartialEq, Serialize, Deserialize, ToSchema)]
#[serde(rename_all = "camelCase")]
pub struct ProjectionContextInput {
    /// The world-view-projection matrix for the sprite's local space.
    pub wvp: Matrix4,
    /// The sampled camera.
    pub camera: Camera3dState,
    /// The sprite's own scale.
    pub sprite_scale: Vector2,
    /// The node's world scale.
    pub world_scale: Vector3,
    /// The node's Euler rotation in radians.
    pub rotation_xyz: Vector3,
    /// The projected `w` at the sprite origin.
    pub w: f64,
}

/// A sprite subdivision strategy.
#[derive(Debug, Clone, Copy, PartialEq, Serialize, Deserialize, ToSchema)]
#[serde(tag = "mode", rename_all = "camelCase")]
pub enum SpriteProjectionInput {
    /// One affine sprite.
    Affine,
    /// One-dimensional strips.
    Strips {
        /// Number of slices.
        #[serde(default = "one_u32")]
        slices: u32,
    },
    /// An NxM grid.
    Grid {
        /// Columns.
        #[serde(default = "one_u32")]
        slices_x: u32,
        /// Rows.
        #[serde(default = "one_u32")]
        slices_y: u32,
    },
    /// Adaptive quadtree subdivision.
    Adaptive {
        /// Per-cell distortion threshold in pixels.
        #[serde(default = "one_f64")]
        threshold_px: f64,
        /// Maximum slices.
        #[serde(default = "one_u32")]
        max_slices: u32,
    },
}

fn one_u32() -> u32 {
    1
}

fn one_f64() -> f64 {
    1.0
}

/// The legacy screen-orientation axis for [`SpriteOrientationInput`].
#[derive(Debug, Clone, Copy, PartialEq, Eq, Serialize, Deserialize, ToSchema, Default)]
#[serde(rename_all = "camelCase")]
pub enum LegacyAxisInput {
    /// No screen-axis lock.
    Fixed,
    /// Anchor on the projected local X axis.
    #[default]
    UnitX,
    /// Anchor on the projected local Y axis.
    UnitY,
}

/// The billboard orientation taxonomy for [`SpriteOrientationInput`].
#[derive(Debug, Clone, Copy, PartialEq, Eq, Serialize, Deserialize, ToSchema, Default)]
#[serde(rename_all = "camelCase")]
pub enum BillboardKindInput {
    /// Always parallel to the screen.
    #[default]
    ScreenAligned,
    /// Faces the camera while keeping the world up axis.
    ViewAligned,
    /// Keeps the world Y axis upright.
    AxisY,
    /// Keeps the world X axis upright.
    AxisX,
    /// Keeps the sprite's own screen rotation.
    Fixed,
}

/// The axis used by the free decomposition orientation mode.
#[derive(Debug, Clone, Copy, PartialEq, Eq, Serialize, Deserialize, ToSchema, Default)]
#[serde(rename_all = "camelCase")]
pub enum AxisAnchorInput {
    /// Pick the longer projected axis.
    #[default]
    Auto,
    /// Anchor on the local X axis.
    X,
    /// Anchor on the local Y axis.
    Y,
}

/// Auto-flip controls for the auto-flip orientation mode.
#[derive(Debug, Clone, Copy, PartialEq, Serialize, Deserialize, ToSchema)]
#[serde(rename_all = "camelCase")]
pub struct AutoFlipSettingsInput {
    /// Whether automatic sign flipping is enabled.
    #[serde(default = "default_true")]
    pub enabled: bool,
    /// Degrees past 90 in which the scale sign flips.
    #[serde(default = "one_f64")]
    pub threshold: f64,
}

impl Default for AutoFlipSettingsInput {
    fn default() -> Self {
        AutoFlipSettingsInput {
            enabled: true,
            threshold: 1.0,
        }
    }
}

fn default_true() -> bool {
    true
}

/// A sprite screen-orientation algorithm.
#[derive(Debug, Clone, PartialEq, Serialize, Deserialize, ToSchema)]
#[serde(tag = "mode", rename_all = "camelCase")]
pub enum SpriteOrientationInput {
    /// Legacy single-axis orientation with unsigned scale.
    Legacy {
        /// The anchor axis.
        #[serde(default)]
        axis: LegacyAxisInput,
    },
    /// Signed scale with foreshortening and automatic sign flip.
    AutoFlip {
        /// The anchor axis.
        #[serde(default)]
        axis: LegacyAxisInput,
        /// Auto-flip settings.
        #[serde(default)]
        auto_flip: AutoFlipSettingsInput,
    },
    /// Signed QR/Gram-Schmidt decomposition.
    Free {
        /// The anchor axis.
        #[serde(default)]
        anchor: AxisAnchorInput,
        /// Whether to apply the origin correction.
        #[serde(default)]
        origin_correction: bool,
    },
    /// Subdivision/mesh orientation.
    Mesh,
    /// Billboard orientation taxonomy.
    Billboard {
        /// The billboard mode.
        #[serde(default)]
        kind: BillboardKindInput,
    },
    /// Free orientation with an automatic adaptive mesh upgrade.
    Hybrid {
        /// Distortion threshold in pixels.
        upgrade_threshold_px: f64,
        /// Maximum slices.
        max_slices: u32,
    },
}

impl Default for SpriteOrientationInput {
    fn default() -> Self {
        SpriteOrientationInput::Legacy {
            axis: LegacyAxisInput::UnitX,
        }
    }
}

/// Resolve a sprite's screen-space rotation and scale from its orientation mode and projection context.
#[derive(Debug, Clone, PartialEq, Serialize, Deserialize, ToSchema)]
#[serde(rename_all = "camelCase")]
pub struct OrientationResolveRequest {
    /// The orientation algorithm.
    pub orientation: SpriteOrientationInput,
    /// The projected sprite context.
    pub context: ProjectionContextInput,
}

/// The resolved affine rotation/scale for a sprite orientation.
#[derive(Debug, Clone, Copy, PartialEq, Serialize, Deserialize, ToSchema)]
#[serde(rename_all = "camelCase")]
pub struct ResolvedSpriteOutput {
    /// Screen rotation in radians.
    pub rotation: f64,
    /// Screen scale.
    pub scale: Vector2,
}

/// One sampled signal point used by loop detection.
#[derive(Debug, Clone, Copy, PartialEq, Serialize, Deserialize, ToSchema)]
#[serde(rename_all = "camelCase")]
pub struct LoopSampleInput {
    /// Sample time.
    pub time: f64,
    /// Sampled value.
    pub value: f64,
}

/// Detect a repeating loop period in a channel or sample sequence.
#[derive(Debug, Clone, PartialEq, Serialize, Deserialize, ToSchema)]
#[serde(rename_all = "camelCase")]
pub struct LoopDetectRequest {
    /// The sampled signal.
    pub samples: Vec<LoopSampleInput>,
    /// Minimum candidate period.
    pub min_period: f64,
    /// Maximum candidate period.
    pub max_period: f64,
    /// Maximum allowed mismatch.
    pub tolerance: f64,
}

/// The detected fundamental period of a sampled signal.
#[derive(Debug, Clone, Copy, PartialEq, Serialize, Deserialize, ToSchema)]
#[serde(rename_all = "camelCase")]
pub struct LoopDetectionOutput {
    /// The fundamental period.
    pub period: f64,
    /// Phase offset (the first sample time).
    pub phase: f64,
    /// Maximum mismatch for the detected period.
    pub error: f64,
}

/// The `Loop.detect` result.
#[derive(Debug, Clone, Copy, PartialEq, Serialize, Deserialize, ToSchema)]
#[serde(rename_all = "camelCase")]
pub struct LoopDetectResult {
    /// The detected loop, or `null` when no period matched.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub detection: Option<LoopDetectionOutput>,
}

/// Subdivide a sprite into cells across a grid for rendering or spatial indexing.
#[derive(Debug, Clone, Copy, PartialEq, Serialize, Deserialize, ToSchema)]
#[serde(rename_all = "camelCase")]
pub struct SubdivisionRequest {
    /// The projected sprite context.
    pub context: ProjectionContextInput,
    /// The sprite anchor in local `0..1` space.
    pub anchor: [f64; 2],
    /// The subdivision strategy.
    pub projection: SpriteProjectionInput,
    /// The source bitmap size.
    pub bitmap_size: Vector2,
}

/// One subdivided cell.
#[derive(Debug, Clone, Copy, PartialEq, Serialize, Deserialize, ToSchema)]
#[serde(rename_all = "camelCase")]
pub struct SubSpriteOutput {
    /// The cell index.
    pub index: [u32; 2],
    /// The `[min, max]` UV rectangle.
    pub uv: [[f64; 2]; 2],
    /// Screen position.
    pub position: Vector2,
    /// Screen scale.
    pub scale: Vector2,
    /// Screen rotation in radians.
    pub rotation: f64,
    /// The osu! origin id.
    pub origin: u8,
    /// The depth.
    pub depth: f64,
}

/// The subdivision result.
#[derive(Debug, Clone, PartialEq, Serialize, Deserialize, ToSchema)]
#[serde(rename_all = "camelCase")]
pub struct SubdivisionResult {
    /// Whether more than one cell was produced.
    pub subdivided: bool,
    /// A human-readable reason for the result.
    pub reason: String,
    /// The cells.
    pub cells: Vec<SubSpriteOutput>,
}

/// Generate procedural sprite resources and return the manifest of written files.
#[derive(Debug, Clone, PartialEq, Serialize, Deserialize, ToSchema)]
#[serde(rename_all = "camelCase")]
pub struct SpriteGenerateRequest {
    /// The projected sprite context.
    pub context: ProjectionContextInput,
    /// The source sprite path.
    pub source_path: String,
    /// The output directory.
    pub out_dir: String,
    /// The sprite anchor in local `0..1` space.
    pub anchor: [f64; 2],
    /// The subdivision strategy.
    pub projection: SpriteProjectionInput,
    /// The source bitmap size.
    pub bitmap_size: Vector2,
}

/// One generated sub-sprite entry.
#[derive(Debug, Clone, PartialEq, Serialize, Deserialize, ToSchema)]
#[serde(rename_all = "camelCase")]
pub struct GeneratedSpriteOutput {
    /// The cell index.
    pub index: [u32; 2],
    /// The `[min, max]` UV rectangle.
    pub uv: [[f64; 2]; 2],
    /// The generated sprite path.
    pub sprite_path: String,
    /// The screen position.
    pub position: [f64; 2],
    /// The screen scale.
    pub scale: [f64; 2],
    /// The screen rotation.
    pub rotation: f64,
}

/// The generated sprite manifest.
#[derive(Debug, Clone, PartialEq, Serialize, Deserialize, ToSchema)]
#[serde(rename_all = "camelCase")]
pub struct SpriteManifestResult {
    /// The content-addressed cache key.
    pub cache_key: String,
    /// The source sprite path.
    pub source_path: String,
    /// Whether the sprite was subdivided.
    pub subdivided: bool,
    /// The generated cells.
    pub cells: Vec<GeneratedSpriteOutput>,
}

/// One glyph in a bitmap atlas.
#[derive(Debug, Clone, PartialEq, Serialize, Deserialize, ToSchema)]
#[serde(rename_all = "camelCase")]
pub struct GlyphInput {
    /// The glyph sprite path.
    pub sprite: String,
    /// The horizontal advance.
    #[serde(default)]
    pub advance: f64,
    /// The draw width.
    #[serde(default)]
    pub width: f64,
    /// The draw height.
    #[serde(default)]
    pub height: f64,
    /// The horizontal bearing.
    #[serde(default)]
    pub offset_x: f64,
    /// The vertical bearing.
    #[serde(default)]
    pub offset_y: f64,
}

/// A bitmap glyph atlas keyed by character.
#[derive(Debug, Clone, PartialEq, Serialize, Deserialize, ToSchema, Default)]
#[serde(rename_all = "camelCase")]
pub struct GlyphAtlasInput {
    /// The line height.
    #[serde(default)]
    pub line_height: f64,
    /// The glyphs keyed by character.
    #[serde(default)]
    pub glyphs: BTreeMap<String, GlyphInput>,
}

/// Text layout options.
#[derive(Debug, Clone, PartialEq, Serialize, Deserialize, ToSchema, Default)]
#[serde(rename_all = "camelCase")]
pub struct TextOptionsInput {
    /// The glyph scale.
    #[serde(default)]
    pub size: Option<f64>,
    /// Extra tracking.
    #[serde(default)]
    pub tracking: Option<f64>,
    /// Line-height multiplier.
    #[serde(default)]
    pub line_spacing: Option<f64>,
    /// The glyph origin id (`0..8`).
    #[serde(default)]
    pub origin: Option<u8>,
    /// The tint.
    #[serde(default)]
    pub color: Option<Color4>,
    /// The fallback advance.
    #[serde(default)]
    pub fallback_advance: Option<f64>,
}

/// A text layout/plane request.
#[derive(Debug, Clone, PartialEq, Serialize, Deserialize, ToSchema)]
#[serde(rename_all = "camelCase")]
pub struct TextLayoutRequest {
    /// The text.
    pub text: String,
    /// The glyph atlas.
    pub atlas: GlyphAtlasInput,
    /// The layout options.
    #[serde(default)]
    pub layout_options: TextOptionsInput,
}

/// One laid-out glyph.
#[derive(Debug, Clone, PartialEq, Serialize, Deserialize, ToSchema)]
#[serde(rename_all = "camelCase")]
pub struct PlacedGlyphOutput {
    /// The source character.
    pub character: String,
    /// The glyph sprite path.
    pub sprite: String,
    /// The local position.
    pub position: [f64; 3],
    /// The draw size.
    pub size: [f64; 2],
}

/// The laid-out glyphs.
#[derive(Debug, Clone, PartialEq, Serialize, Deserialize, ToSchema)]
pub struct TextLayoutResult {
    /// The glyph placements.
    pub glyphs: Vec<PlacedGlyphOutput>,
}
