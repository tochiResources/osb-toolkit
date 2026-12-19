//! Wire requests: the bodies each bridge operation accepts.

use serde::{Deserialize, Serialize};
use utoipa::ToSchema;

use crate::curve::CurveSpec;
use crate::enums::{
    CommandRequestKind, EasingValue, FilesystemContext, OsbEasing, OsbLayer, OsbLoopType,
    OsbOrigin, ParameterType,
};
use crate::math::{Box2, Color4, Vector2};
use crate::model::ActiveSpan;
use crate::storyboard::{CommandValue, StoryboardCommandKind};
use crate::storyboarding3d::Scene3d;

/// A `Scene3d.generate` request: a plain 3D scene.
#[derive(Debug, Clone, Serialize, Deserialize, ToSchema)]
pub struct Scene3dGenerateRequest {
    /// The 3D scene.
    pub input: Scene3d,
}

/// A request carrying a block of text (an effect script, `.osu` or `.osb`).
#[derive(Debug, Clone, Serialize, Deserialize, ToSchema)]
pub struct TextRequest {
    /// The text payload.
    pub text: String,
}

/// An FFT request against a `.wav` file.
#[derive(Debug, Clone, Serialize, Deserialize, ToSchema)]
#[serde(rename_all = "camelCase")]
pub struct FftRequest {
    /// Path to the audio file.
    pub path: String,
    /// Sample time in milliseconds.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub time: Option<f64>,
    /// Number of frequency bins.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub magnitudes: Option<usize>,
    /// The easing applied across the bins.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub easing: Option<OsbEasing>,
    /// A normalization cut-off fraction in `0..=1`.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub cutoff: Option<f64>,
    /// A frequency cut-off in hertz.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub frequency_cutoff: Option<f64>,
    /// Whether to duplicate each bin into separate channel values.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub split_channels: Option<bool>,
    /// Spectrum stretch factor (1.0 by default).
    #[serde(skip_serializing_if = "Option::is_none")]
    pub stretch: Option<f64>,
    /// Number of raw FFT floating-point values (default 1024).
    #[serde(skip_serializing_if = "Option::is_none")]
    pub floating_point_values: Option<usize>,
    /// Output length multiplier (source default 10 for advanced sampling).
    #[serde(skip_serializing_if = "Option::is_none")]
    pub length_multiplier: Option<usize>,
}

/// Resolve or create a layer by name or index.
#[derive(Debug, Clone, Default, Serialize, Deserialize, ToSchema)]
#[serde(rename_all = "camelCase")]
pub struct LayerHandleRequest {
    /// The layer name. When supplied without an index, the layer is created on
    /// first use.
    #[serde(default, skip_serializing_if = "Option::is_none")]
    pub name: Option<String>,
    /// The layer index to look up, optionally constrained by `osbLayer`.
    #[serde(default, skip_serializing_if = "Option::is_none")]
    pub index: Option<usize>,
    /// The standard osu! layer to assign when creating a custom layer, or to
    /// constrain an index lookup to layers on that osu! layer. When omitted,
    /// standard layer names keep their matching layer and custom names default
    /// to `Foreground`.
    #[serde(default, skip_serializing_if = "Option::is_none")]
    pub osb_layer: Option<OsbLayer>,
    /// An already-resolved layer handle supplied by clients when binding a layer value.
    #[serde(default, skip_serializing_if = "Option::is_none")]
    pub layer_handle: Option<usize>,
}

/// Locate a generator layer, sprite, node, scene or camera by index or name.
#[derive(Debug, Clone, Default, Serialize, Deserialize, ToSchema)]
#[serde(rename_all = "camelCase")]
pub struct GeneratorObjectRequest {
    /// The object index to look up.
    #[serde(default, skip_serializing_if = "Option::is_none")]
    pub index: Option<usize>,
    /// The object name to look up. Objects without a name never match.
    #[serde(default, skip_serializing_if = "Option::is_none")]
    pub name: Option<String>,
}

/// Create a sprite.
#[derive(Debug, Clone, Serialize, Deserialize, ToSchema)]
#[serde(rename_all = "camelCase")]
pub struct CreateSpriteRequest {
    /// The target layer name.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub layer: Option<String>,
    /// The target group handle (takes precedence over `layer`).
    #[serde(skip_serializing_if = "Option::is_none")]
    pub layer_handle: Option<usize>,
    /// The texture path (relative to the mapset).
    pub path: String,
    /// The sprite anchor origin.
    pub origin: OsbOrigin,
    /// The initial position; omitted means the sprite's default.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub position: Option<Vector2>,
}

/// Create an animation sprite.
#[derive(Debug, Clone, Serialize, Deserialize, ToSchema)]
#[serde(rename_all = "camelCase")]
pub struct CreateAnimationRequest {
    /// The target layer name.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub layer: Option<String>,
    /// The target group handle (takes precedence over `layer`).
    #[serde(skip_serializing_if = "Option::is_none")]
    pub layer_handle: Option<usize>,
    /// The texture path (relative to the mapset).
    pub path: String,
    /// The number of frames.
    pub frames: i32,
    /// Delay between frames, in milliseconds.
    pub frame_delay: f64,
    /// How the animation loops.
    pub loop_type: OsbLoopType,
    /// The sprite anchor origin.
    pub origin: OsbOrigin,
    /// The initial position.
    pub position: Vector2,
}

/// A sprite command with typed endpoint values.
#[derive(Debug, Clone, Serialize, Deserialize, ToSchema)]
#[serde(rename_all = "camelCase")]
pub struct CommandRequest {
    /// The command kind.
    pub kind: CommandRequestKind,
    /// The layer handle.
    pub layer: usize,
    /// The sprite handle.
    pub sprite: usize,
    /// The command start time in milliseconds.
    pub start_time: f64,
    /// The command end time in milliseconds.
    pub end_time: f64,
    /// The easing function or custom cubic-bezier curve.
    #[serde(default)]
    pub easing: EasingValue,
    /// The typed start value (scalar, point, color or parameter).
    #[serde(skip_serializing_if = "Option::is_none")]
    pub start: Option<CommandValue>,
    /// The typed end value (scalar, point, color or parameter).
    #[serde(skip_serializing_if = "Option::is_none")]
    pub end: Option<CommandValue>,
    /// The parameter kind for a `parameter` command.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub parameter: Option<ParameterType>,
}

/// Update a sprite's initial state, name or exclusion flag.
#[derive(Debug, Clone, Default, Serialize, Deserialize, ToSchema)]
#[serde(rename_all = "camelCase")]
pub struct SpriteInitialStateRequest {
    /// The layer handle.
    pub layer: usize,
    /// The sprite handle.
    pub sprite: usize,
    /// The new sprite name.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub name: Option<String>,
    /// The new texture path.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub texture_path: Option<String>,
    /// The new anchor origin.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub origin: Option<OsbOrigin>,
    /// The new initial position.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub position: Option<Vector2>,
    /// The new initial scale.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub scale: Option<Vector2>,
    /// The new initial rotation in radians.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub rotation: Option<f64>,
    /// The new initial opacity in `0..=1`.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub opacity: Option<f64>,
    /// The new initial color.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub color: Option<Color4>,
    /// The new initial additive flag.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub additive: Option<bool>,
    /// The new initial horizontal-flip flag.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub flip_h: Option<bool>,
    /// The new initial vertical-flip flag.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub flip_v: Option<bool>,
    /// The new excluded flag.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub exclude: Option<bool>,
    /// The new command split threshold.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub command_split_threshold: Option<f64>,
}

/// Set a sprite's name.
#[derive(Debug, Clone, PartialEq, Serialize, Deserialize, ToSchema)]
#[serde(rename_all = "camelCase")]
pub struct SpriteNameRequest {
    /// The layer handle.
    pub layer: usize,
    /// The sprite handle.
    pub sprite: usize,
    /// The new sprite name.
    pub name: String,
}

/// Write one sprite to its `.osb` text form with writer settings.
#[derive(Debug, Clone, PartialEq, Serialize, Deserialize, ToSchema)]
#[serde(rename_all = "camelCase")]
pub struct SpriteWriteOsbRequest {
    /// The layer handle.
    pub layer: usize,
    /// The sprite handle.
    pub sprite: usize,
    /// Optional writer/export settings.
    #[serde(default, skip_serializing_if = "Option::is_none")]
    pub export_settings: Option<crate::optimize::ExportSettings>,
}

/// Set a sprite's excluded flag.
#[derive(Debug, Clone, Copy, PartialEq, Eq, Serialize, Deserialize, ToSchema)]
#[serde(rename_all = "camelCase")]
pub struct SpriteExcludeRequest {
    /// The layer handle.
    pub layer: usize,
    /// The sprite handle.
    pub sprite: usize,
    /// Whether the sprite is excluded from output.
    pub exclude: bool,
}

/// Clear all commands on a sprite, optionally within a time range.
#[derive(Debug, Clone, Copy, PartialEq, Serialize, Deserialize, ToSchema)]
#[serde(rename_all = "camelCase")]
pub struct SpriteClearRequest {
    /// The layer handle.
    pub layer: usize,
    /// The sprite handle.
    pub sprite: usize,
    /// The range start in milliseconds (unbounded when omitted).
    #[serde(skip_serializing_if = "Option::is_none")]
    pub from_time: Option<f64>,
    /// The range end in milliseconds (unbounded when omitted).
    #[serde(skip_serializing_if = "Option::is_none")]
    pub to_time: Option<f64>,
    /// Split/trim overlapping commands at the cut boundaries (default `true`).
    #[serde(skip_serializing_if = "Option::is_none")]
    pub clean_cut: Option<bool>,
}

/// Clear commands of one kind on a sprite, optionally within a time range.
#[derive(Debug, Clone, Copy, PartialEq, Serialize, Deserialize, ToSchema)]
#[serde(rename_all = "camelCase")]
pub struct SpriteClearCommandsRequest {
    /// The layer handle.
    pub layer: usize,
    /// The sprite handle.
    pub sprite: usize,
    /// The command kind to clear.
    pub kind: StoryboardCommandKind,
    /// The range start in milliseconds (unbounded when omitted).
    #[serde(skip_serializing_if = "Option::is_none")]
    pub from_time: Option<f64>,
    /// The range end in milliseconds (unbounded when omitted).
    #[serde(skip_serializing_if = "Option::is_none")]
    pub to_time: Option<f64>,
    /// Split/trim overlapping commands at the cut boundaries (default `true`).
    #[serde(skip_serializing_if = "Option::is_none")]
    pub clean_cut: Option<bool>,
}

/// An instance screen-bounds query.
#[derive(Debug, Clone, Copy, PartialEq, Serialize, Deserialize, ToSchema)]
#[serde(rename_all = "camelCase")]
pub struct SpriteBoundsRequest {
    /// The layer handle.
    pub layer: usize,
    /// The sprite handle.
    pub sprite: usize,
    /// The sample time in milliseconds.
    pub time: f64,
    /// The sprite's bitmap size in pixels.
    pub size: Vector2,
    /// A custom storyboard bounds rectangle (defaults to the widescreen area).
    #[serde(skip_serializing_if = "Option::is_none")]
    pub bounds: Option<Box2>,
    /// An additional origin offset in texture pixels.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub origin_offset: Option<Vector2>,
}

/// Start a loop group.
#[derive(Debug, Clone, Serialize, Deserialize, ToSchema)]
#[serde(rename_all = "camelCase")]
pub struct StartLoopGroupRequest {
    /// The layer handle.
    pub layer: usize,
    /// The sprite handle.
    pub sprite: usize,
    /// The loop start time in milliseconds.
    pub start_time: f64,
    /// The number of iterations.
    pub count: f64,
}

/// Start a trigger group.
#[derive(Debug, Clone, Serialize, Deserialize, ToSchema)]
#[serde(rename_all = "camelCase")]
pub struct StartTriggerGroupRequest {
    /// The layer handle.
    pub layer: usize,
    /// The sprite handle.
    pub sprite: usize,
    /// The trigger name (matches a hit object).
    pub name: String,
    /// The trigger start time in milliseconds.
    pub start_time: f64,
    /// The trigger end time in milliseconds.
    pub end_time: f64,
    /// The trigger group index.
    pub group: i32,
}

/// A sprite handle pair.
#[derive(Debug, Clone, Copy, Serialize, Deserialize, ToSchema)]
pub struct HandleRequest {
    /// The layer handle.
    pub layer: usize,
    /// The sprite handle.
    pub sprite: usize,
}

/// A sprite handle pair plus a sample time.
#[derive(Debug, Clone, Copy, Serialize, Deserialize, ToSchema)]
pub struct SpriteTimeRequest {
    /// The layer handle.
    pub layer: usize,
    /// The sprite handle.
    pub sprite: usize,
    /// The sample time in milliseconds.
    pub time: f64,
}

/// An integer random request (`min..max` with an exclusive upper bound).
#[derive(Debug, Clone, Copy, PartialEq, Eq, Serialize, Deserialize, ToSchema)]
pub struct RandomIntRequest {
    /// The inclusive lower bound.
    pub min: i64,
    /// The exclusive upper bound.
    pub max: i64,
}

/// Set the deterministic RNG seed.
#[derive(Debug, Clone, Copy, PartialEq, Eq, Serialize, Deserialize, ToSchema)]
pub struct RandomSeedRequest {
    /// The new RNG seed.
    pub seed: i64,
}

/// Query the FFT frequency for an audio path or custom override.
#[derive(Debug, Clone, Default, PartialEq, Serialize, Deserialize, ToSchema)]
#[serde(rename_all = "camelCase")]
pub struct FftFrequencyRequest {
    /// Optional audio path (relative to the mapset root) to inspect.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub path: Option<String>,
    /// A positive custom frequency override in hertz.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub custom_frequency: Option<f64>,
}

/// Configure generator context paths and metadata.
#[derive(Debug, Clone, Default, PartialEq, Serialize, Deserialize, ToSchema)]
#[serde(rename_all = "camelCase")]
pub struct GeneratorContextRequest {
    /// The script name.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub name: Option<String>,
    /// The script base identifier.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub base_name: Option<String>,
    /// The project root directory.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub project_path: Option<String>,
    /// The mapset root directory.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub mapset_path: Option<String>,
    /// The storyboard folder name.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub storyboard_folder: Option<String>,
    /// Whether the effect is marked multithreaded.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub multithreaded: Option<bool>,
    /// Optionally reseed the deterministic RNG.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub random_seed: Option<i64>,
    /// The storyboard width in pixels (default `640`).
    #[serde(skip_serializing_if = "Option::is_none")]
    pub width: Option<f64>,
    /// The storyboard height in pixels (default `480`).
    #[serde(skip_serializing_if = "Option::is_none")]
    pub height: Option<f64>,
    /// The filesystem context (`native` or `memory`; default `native`).
    #[serde(skip_serializing_if = "Option::is_none")]
    pub filesystem: Option<FilesystemContext>,
}

/// A time query.
#[derive(Debug, Clone, Copy, Serialize, Deserialize, ToSchema)]
pub struct TimeRequest {
    /// The time in milliseconds.
    pub time: f64,
}

/// A deterministic random request.
#[derive(Debug, Clone, Copy, Serialize, Deserialize, ToSchema)]
pub struct RandomRequest {
    /// The inclusive lower bound.
    pub min: f64,
    /// The exclusive upper bound.
    pub max: f64,
}

/// An easing evaluation request.
#[derive(Debug, Clone, Copy, Serialize, Deserialize, ToSchema)]
pub struct ApplyEasingRequest {
    /// The easing function.
    pub easing: OsbEasing,
    /// The normalized time in `0.0..=1.0`.
    pub t: f64,
}

/// A named-or-custom easing evaluation request.
#[derive(Debug, Clone, Copy, Serialize, Deserialize, ToSchema)]
#[serde(rename_all = "camelCase")]
pub struct EasingValueRequest {
    /// The easing function or custom cubic-bezier curve.
    #[serde(default)]
    pub easing: EasingValue,
    /// The normalized time in `0.0..=1.0`.
    pub t: f64,
}

/// A sound-sample handle pair.
#[derive(Debug, Clone, Copy, PartialEq, Eq, Serialize, Deserialize, ToSchema)]
#[serde(rename_all = "camelCase")]
pub struct SampleHandleRequest {
    /// The layer handle.
    pub layer: usize,
    /// The sample handle.
    pub sample: usize,
}

/// Write one sample to its `.osb` text line with writer settings.
#[derive(Debug, Clone, PartialEq, Serialize, Deserialize, ToSchema)]
#[serde(rename_all = "camelCase")]
pub struct SampleWriteOsbRequest {
    /// The layer handle.
    pub layer: usize,
    /// The sample handle.
    pub sample: usize,
    /// Optional writer/export settings.
    #[serde(default, skip_serializing_if = "Option::is_none")]
    pub export_settings: Option<crate::optimize::ExportSettings>,
}

/// Set a sample's excluded flag.
#[derive(Debug, Clone, Copy, PartialEq, Eq, Serialize, Deserialize, ToSchema)]
#[serde(rename_all = "camelCase")]
pub struct SampleExcludeRequest {
    /// The layer handle.
    pub layer: usize,
    /// The sample handle.
    pub sample: usize,
    /// Whether the sample is excluded from output.
    pub exclude: bool,
}

/// Create a sound sample on a layer.
#[derive(Debug, Clone, Serialize, Deserialize, ToSchema)]
pub struct CreateSampleRequest {
    /// The target layer name.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub layer: Option<String>,
    /// The target group handle (takes precedence over `layer`).
    #[serde(rename = "layerHandle", skip_serializing_if = "Option::is_none")]
    pub layer_handle: Option<usize>,
    /// The sample path (relative to the mapset).
    pub path: String,
    /// The sample time in milliseconds.
    pub time: f64,
    /// The sample volume (`0..=100`).
    #[serde(skip_serializing_if = "Option::is_none")]
    pub volume: Option<f64>,
}

/// A group (or layer) handle request.
#[derive(Debug, Clone, Copy, Serialize, Deserialize, ToSchema)]
pub struct GroupRequest {
    /// The group handle.
    pub layer: usize,
}

/// Look up a sprite, animation or sample on a layer or group by index.
#[derive(Debug, Clone, Copy, Serialize, Deserialize, ToSchema)]
pub struct LayerObjectRequest {
    /// The layer or group handle.
    pub layer: usize,
    /// The index among the layer's sprites, animations or samples.
    pub index: usize,
}

/// Set a group's reverse-depth flag.
#[derive(Debug, Clone, Copy, Serialize, Deserialize, ToSchema)]
pub struct GroupReverseDepthRequest {
    /// The group handle.
    pub layer: usize,
    /// Whether children are emitted in reverse order.
    pub value: bool,
}

/// Record a depth index on a group.
#[derive(Debug, Clone, Copy, Serialize, Deserialize, ToSchema)]
pub struct GroupAddIndexRequest {
    /// The group handle.
    pub layer: usize,
    /// The index to record.
    pub index: f64,
}

/// Move a group to another osu! layer (`ChangePosition`).
#[derive(Debug, Clone, Copy, Serialize, Deserialize, ToSchema)]
#[serde(rename_all = "camelCase")]
pub struct GroupChangePositionRequest {
    /// The group handle.
    pub layer: usize,
    /// The destination osu! layer.
    pub osb_layer: OsbLayer,
}

/// Append a transform command to a group.
#[derive(Debug, Clone, Serialize, Deserialize, ToSchema)]
#[serde(rename_all = "camelCase")]
pub struct GroupCommandRequest {
    /// The group handle.
    pub layer: usize,
    /// The command kind.
    pub kind: CommandRequestKind,
    /// The command start time in milliseconds.
    pub start_time: f64,
    /// The command end time in milliseconds.
    pub end_time: f64,
    /// The easing function or custom cubic-bezier curve.
    #[serde(default)]
    pub easing: EasingValue,
    /// The typed start value (scalar, point, color or parameter).
    #[serde(skip_serializing_if = "Option::is_none")]
    pub start: Option<CommandValue>,
    /// The typed end value (scalar, point, color or parameter).
    #[serde(skip_serializing_if = "Option::is_none")]
    pub end: Option<CommandValue>,
    /// The parameter kind for a `parameter` command.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub parameter: Option<ParameterType>,
}

/// Sample a group's transform at a time.
#[derive(Debug, Clone, Copy, PartialEq, Serialize, Deserialize, ToSchema)]
pub struct GroupTimeRequest {
    /// The group handle.
    pub layer: usize,
    /// The sample time in milliseconds.
    pub time: f64,
}

/// Clear all commands on a group, optionally within a time range.
#[derive(Debug, Clone, Copy, PartialEq, Serialize, Deserialize, ToSchema)]
#[serde(rename_all = "camelCase")]
pub struct GroupClearRequest {
    /// The group handle.
    pub layer: usize,
    /// The range start in milliseconds (unbounded when omitted).
    #[serde(skip_serializing_if = "Option::is_none")]
    pub from_time: Option<f64>,
    /// The range end in milliseconds (unbounded when omitted).
    #[serde(skip_serializing_if = "Option::is_none")]
    pub to_time: Option<f64>,
    /// Split/trim overlapping commands at the cut boundaries (default `true`).
    #[serde(skip_serializing_if = "Option::is_none")]
    pub clean_cut: Option<bool>,
}

/// Clear commands of one kind on a group, optionally within a time range.
#[derive(Debug, Clone, Copy, PartialEq, Serialize, Deserialize, ToSchema)]
#[serde(rename_all = "camelCase")]
pub struct GroupClearCommandsRequest {
    /// The group handle.
    pub layer: usize,
    /// The command kind to clear.
    pub kind: StoryboardCommandKind,
    /// The range start in milliseconds (unbounded when omitted).
    #[serde(skip_serializing_if = "Option::is_none")]
    pub from_time: Option<f64>,
    /// The range end in milliseconds (unbounded when omitted).
    #[serde(skip_serializing_if = "Option::is_none")]
    pub to_time: Option<f64>,
    /// Split/trim overlapping commands at the cut boundaries (default `true`).
    #[serde(skip_serializing_if = "Option::is_none")]
    pub clean_cut: Option<bool>,
}

/// Update a group's initial transform state.
#[derive(Debug, Clone, Default, Serialize, Deserialize, ToSchema)]
#[serde(rename_all = "camelCase")]
pub struct GroupInitialStateRequest {
    /// The group handle.
    pub layer: usize,
    /// The new initial position.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub position: Option<Vector2>,
    /// The new initial scale.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub scale: Option<Vector2>,
    /// The new initial rotation in radians.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub rotation: Option<f64>,
    /// The new initial opacity in `0..=1`.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub opacity: Option<f64>,
    /// The new initial color tint.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub color: Option<Color4>,
    /// The new initial origin anchor offset.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub anchor: Option<Vector2>,
    /// The new initial additive flag.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub additive: Option<bool>,
    /// The new initial horizontal-flip flag.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub flip_h: Option<bool>,
    /// The new initial vertical-flip flag.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub flip_v: Option<bool>,
}

/// Check whether a group's sampled bounds intersect the screen.
#[derive(Debug, Clone, Copy, PartialEq, Serialize, Deserialize, ToSchema)]
#[serde(rename_all = "camelCase")]
pub struct GroupBoundsRequest {
    /// The group handle.
    pub layer: usize,
    /// The sample time in milliseconds.
    pub time: f64,
    /// The group bitmap size in pixels.
    pub size: Vector2,
    /// A custom storyboard bounds rectangle (defaults to the widescreen area).
    #[serde(skip_serializing_if = "Option::is_none")]
    pub bounds: Option<Box2>,
    /// An additional origin offset in texture pixels.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub origin_offset: Option<Vector2>,
}

/// A curve query.
#[derive(Debug, Clone, Serialize, Deserialize, ToSchema)]
pub struct CurveRequest {
    /// The curve.
    pub curve: CurveSpec,
}

/// A curve query at a parametric or arc-length position.
#[derive(Debug, Clone, Serialize, Deserialize, ToSchema)]
#[serde(rename_all = "camelCase")]
pub struct CurvePointRequest {
    /// The curve.
    pub curve: CurveSpec,
    /// The position in `0.0..=1.0`.
    pub t: f64,
    /// Sample by arc length instead of the raw parameter (default `false`).
    #[serde(skip_serializing_if = "Option::is_none")]
    pub by_arc_length: Option<bool>,
}

/// A curve sampling request.
#[derive(Debug, Clone, Serialize, Deserialize, ToSchema)]
#[serde(rename_all = "camelCase")]
pub struct CurveSampleRequest {
    /// The curve.
    pub curve: CurveSpec,
    /// The number of points to sample.
    pub count: usize,
    /// Sample by arc length instead of the raw parameter (default `false`).
    #[serde(skip_serializing_if = "Option::is_none")]
    pub by_arc_length: Option<bool>,
}

/// A Douglas-Peucker simplification request.
#[derive(Debug, Clone, Serialize, Deserialize, ToSchema)]
pub struct SimplifyRequest {
    /// The polyline to simplify.
    pub points: Vec<Vector2>,
    /// The maximum deviation to allow.
    pub tolerance: f64,
}

/// A curve offset request.
#[derive(Debug, Clone, Serialize, Deserialize, ToSchema)]
pub struct CurveOffsetRequest {
    /// The curve.
    pub curve: CurveSpec,
    /// The signed offset along the curve's local normal.
    pub distance: f64,
}

/// A curve hit-test request.
#[derive(Debug, Clone, Serialize, Deserialize, ToSchema)]
pub struct CurveDistanceRequest {
    /// The curve.
    pub curve: CurveSpec,
    /// The query point.
    pub point: Vector2,
}

/// An FFT request against the runtime's loaded audio.
#[derive(Debug, Clone, Serialize, Deserialize, ToSchema)]
#[serde(rename_all = "camelCase")]
pub struct GetFftRequest {
    /// Sample time in milliseconds.
    pub time: f64,
    /// Number of frequency bins.
    pub magnitudes: usize,
    /// The easing applied across the bins.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub easing: Option<OsbEasing>,
    /// A normalization cut-off fraction in `0..=1`.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub cutoff: Option<f64>,
    /// Optional audio path (relative to the mapset root) to sample instead of
    /// the loaded audio.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub path: Option<String>,
    /// Whether to duplicate each bin into separate channel values.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub split_channels: Option<bool>,
    /// Spectrum stretch factor (1.0 by default).
    #[serde(skip_serializing_if = "Option::is_none")]
    pub stretch: Option<f64>,
    /// Number of raw FFT floating-point values (default 1024).
    #[serde(skip_serializing_if = "Option::is_none")]
    pub floating_point_values: Option<usize>,
    /// Output length multiplier (source default 10 for advanced sampling).
    #[serde(skip_serializing_if = "Option::is_none")]
    pub length_multiplier: Option<usize>,
    /// A frequency cut-off in hertz (enables advanced spectrum sampling).
    #[serde(skip_serializing_if = "Option::is_none")]
    pub frequency_cutoff: Option<f64>,
}

/// The anchor offset for an origin.
#[derive(Debug, Clone, Copy, Serialize, Deserialize, ToSchema)]
pub struct GetOriginVectorRequest {
    /// The sprite anchor origin.
    pub origin: OsbOrigin,
    /// The sprite width.
    pub width: f64,
    /// The sprite height.
    pub height: f64,
}

/// Whether a rotated sprite's bounding box intersects the widescreen
/// storyboard area.
#[derive(Debug, Clone, Copy, Serialize, Deserialize, ToSchema)]
pub struct InScreenBoundsRequest {
    /// The sprite centre position.
    pub position: Vector2,
    /// The sprite size.
    pub size: Vector2,
    /// The rotation in radians.
    pub rotation: f64,
    /// The anchor offset (from `GetOriginVector`).
    pub origin: Vector2,
}

/// A request to switch a sprite to another texture at a time with a hard cut.
#[derive(Debug, Clone, PartialEq, Serialize, Deserialize, ToSchema)]
#[serde(rename_all = "camelCase")]
pub struct SpriteSwitchTextureRequest {
    /// The layer index the sprite lives on.
    pub layer: usize,
    /// The sprite index within its layer.
    pub sprite: usize,
    /// The switch time in milliseconds.
    pub time: f64,
    /// The new texture path (relative to the mapset).
    pub texture_path: String,
    /// How long the old sprite keeps drawing after `time`, in milliseconds.
    #[serde(default)]
    pub overlap: f64,
}

/// Set a sprite's (or animation's) static configuration: name, export flags and
/// After Effects-style in/out points. Output clips the commands to the points:
/// commands crossing a point are split there and the state at the in point is
/// held, like a texture switch, so motion stays continuous.
#[derive(Debug, Clone, PartialEq, Serialize, Deserialize, ToSchema)]
#[serde(rename_all = "camelCase")]
pub struct SpriteConfigureRequest {
    /// The layer handle.
    pub layer: usize,
    /// The sprite handle.
    pub sprite: usize,
    /// The sprite's name.
    #[serde(default, skip_serializing_if = "Option::is_none")]
    pub name: Option<String>,
    /// Whether the sprite is excluded from output.
    #[serde(default, skip_serializing_if = "Option::is_none")]
    pub exclude: Option<bool>,
    /// The command split threshold for `.osb` export.
    #[serde(default, skip_serializing_if = "Option::is_none")]
    pub command_split_threshold: Option<f64>,
    /// The in/out point pairs the object is active in, replacing the current
    /// ones (an empty list clears them). Either point of a pair may be left
    /// open: it then runs to the first or last command. Pairs are resolved into
    /// ordered, merged timespans.
    #[serde(default, skip_serializing_if = "Option::is_none")]
    pub active_spans: Option<Vec<ActiveSpan>>,
}

/// Set a sample's static configuration: export flag and in/out points (a
/// sample playing outside them is dropped from output).
#[derive(Debug, Clone, PartialEq, Serialize, Deserialize, ToSchema)]
#[serde(rename_all = "camelCase")]
pub struct SampleConfigureRequest {
    /// The layer handle.
    pub layer: usize,
    /// The sample handle.
    pub sample: usize,
    /// Whether the sample is excluded from output.
    #[serde(default, skip_serializing_if = "Option::is_none")]
    pub exclude: Option<bool>,
    /// The in/out point pairs the object is active in, replacing the current
    /// ones (an empty list clears them). Either point of a pair may be left
    /// open: it then runs to the first or last command. Pairs are resolved into
    /// ordered, merged timespans.
    #[serde(default, skip_serializing_if = "Option::is_none")]
    pub active_spans: Option<Vec<ActiveSpan>>,
}

/// Set a layer's or group's static configuration: reverse depth and in/out
/// points applied to every sprite and sample in it (intersected with their own).
#[derive(Debug, Clone, PartialEq, Serialize, Deserialize, ToSchema)]
#[serde(rename_all = "camelCase")]
pub struct LayerConfigureRequest {
    /// The layer or group handle.
    pub layer: usize,
    /// Whether children are emitted in reverse order.
    #[serde(default, skip_serializing_if = "Option::is_none")]
    pub reverse_depth: Option<bool>,
    /// The in/out point pairs the object is active in, replacing the current
    /// ones (an empty list clears them). Either point of a pair may be left
    /// open: it then runs to the first or last command. Pairs are resolved into
    /// ordered, merged timespans.
    #[serde(default, skip_serializing_if = "Option::is_none")]
    pub active_spans: Option<Vec<ActiveSpan>>,
}
