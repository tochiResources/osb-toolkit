#[allow(unused_imports)]
use super::*;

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
