//! Wire value types for the storyboard model. The math types live in
//! [`crate::math`].

pub use osb_runtime::storyboarding::ActiveSpan;
use osb_runtime::storyboarding::AnimationMeta as RuntimeAnimationMeta;
use serde::{Deserialize, Serialize};
use utoipa::ToSchema;

use crate::enums::{OsbLoopType, OsbOrigin};
use crate::math::{Color4, Vector2};

/// A sprite's sampled state at a point in time.
#[derive(Debug, Clone, Copy, PartialEq, Serialize, Deserialize, ToSchema)]
#[serde(rename_all = "camelCase")]
pub struct SpriteState {
    /// Sampled position.
    pub position: Vector2,
    /// Sampled scale (per axis).
    pub scale: Vector2,
    /// Sampled rotation in radians.
    pub rotation: f64,
    /// Sampled opacity in `0.0..=1.0`.
    pub opacity: f64,
    /// Whether the sprite is composited additively at this time.
    pub additive: bool,
    /// Sampled color.
    pub color: Color4,
    /// Sampled origin offset in texture pixels, added to the enum anchor.
    /// Zero when the origin is not animated.
    pub anchor: Vector2,
    /// Whether the sprite is horizontally flipped at this time.
    pub flip_h: bool,
    /// Whether the sprite is vertically flipped at this time.
    pub flip_v: bool,
}

/// Frame-cycling metadata for an animation sprite.
#[derive(Debug, Clone, Copy, PartialEq, Serialize, Deserialize, ToSchema)]
#[serde(rename_all = "camelCase")]
pub struct AnimationMeta {
    /// Number of frames in the animation.
    pub frames: i32,
    /// Delay between frames, in milliseconds.
    pub frame_delay: f64,
    /// How the animation loops.
    pub loop_type: OsbLoopType,
}

impl From<RuntimeAnimationMeta> for AnimationMeta {
    fn from(value: RuntimeAnimationMeta) -> Self {
        AnimationMeta {
            frames: value.frame_count,
            frame_delay: value.frame_delay,
            loop_type: value.loop_type,
        }
    }
}

/// A sprite's initial state and metadata.
#[derive(Debug, Clone, PartialEq, Serialize, Deserialize, ToSchema)]
#[serde(rename_all = "camelCase")]
pub struct SpriteInfo {
    /// The layer index the sprite lives on.
    pub layer: usize,
    /// The sprite's zero-based index within its layer.
    #[serde(default)]
    #[schema(read_only, required = true, default = 0)]
    pub index: usize,
    /// The sprite index within its layer.
    pub sprite: usize,
    /// The sprite's name (authoring metadata; empty by default).
    pub name: String,
    /// The sprite's texture path (relative to the mapset).
    pub texture_path: String,
    /// The sprite anchor origin.
    pub origin: OsbOrigin,
    /// The sprite's initial position.
    pub position: Vector2,
    /// The sprite's initial scale.
    pub scale: Vector2,
    /// The sprite's initial rotation in radians.
    pub rotation: f64,
    /// The sprite's initial opacity.
    pub opacity: f64,
    /// The sprite's initial color.
    pub color: Color4,
    /// Whether the sprite starts additive.
    pub additive: bool,
    /// Whether the sprite starts horizontally flipped.
    pub flip_h: bool,
    /// Whether the sprite starts vertically flipped.
    pub flip_v: bool,
    /// Whether the sprite is excluded from output.
    pub exclude: bool,
    /// The command split threshold for `.osb` export (`0` disables splitting).
    pub command_split_threshold: f64,
    /// The effective active timespans: the configured in/out pairs resolved
    /// into ordered, merged spans, with open points filled by the start or end
    /// of the sprite's command set (one span over it when none are set).
    pub active_spans: Vec<ActiveSpan>,
    /// The earliest command/group time, or `0` when the sprite has none.
    pub start_time: f64,
    /// The latest command/group time, or `0` when the sprite has none.
    pub end_time: f64,
    /// Animation metadata, or `null` for a plain sprite.
    pub animation: Option<AnimationMeta>,
    /// The number of loop groups on the sprite.
    pub loop_count: usize,
    /// The number of trigger groups on the sprite.
    pub trigger_count: usize,
}

/// A sprite's initial state and metadata for an animation sprite.
#[derive(Debug, Clone, PartialEq, Serialize, Deserialize, ToSchema)]
pub struct AnimationInfo {
    /// Shared sprite information.
    #[serde(flatten)]
    pub sprite: SpriteInfo,
}

/// A sprite's sampled state for an animation sprite.
#[derive(Debug, Clone, PartialEq, Serialize, Deserialize, ToSchema)]
pub struct AnimationState {
    /// Shared sprite state.
    #[serde(flatten)]
    pub sprite: SpriteState,
    /// The active animation frame, when animated.
    #[serde(default)]
    pub animation_frame: Option<usize>,
    /// The active animation frame texture path, when animated.
    #[serde(default)]
    pub animation_frame_texture_path: Option<String>,
}

/// A stable handle to a sprite in a runtime's storyboard.
#[derive(Debug, Clone, Copy, PartialEq, Eq, Serialize, Deserialize, ToSchema)]
pub struct Handle {
    /// The layer index the sprite lives on.
    pub layer: usize,
    /// The sprite index within its layer.
    pub sprite: usize,
}

/// A stable handle to a layer in a runtime's storyboard.
#[derive(Debug, Clone, Copy, PartialEq, Eq, Serialize, Deserialize, ToSchema)]
pub struct LayerHandle {
    /// The layer index.
    pub layer: usize,
}

/// A stable handle to a sound sample in a runtime's storyboard.
#[derive(Debug, Clone, Copy, PartialEq, Eq, Serialize, Deserialize, ToSchema)]
#[serde(rename_all = "camelCase")]
pub struct SampleHandle {
    /// The layer index the sample lives on.
    pub layer: usize,
    /// The sample index within its layer.
    pub sample: usize,
}

/// A sound sample's state and identity.
#[derive(Debug, Clone, PartialEq, Serialize, Deserialize, ToSchema)]
#[serde(rename_all = "camelCase")]
pub struct SampleInfo {
    /// The layer index the sample lives on.
    pub layer: usize,
    /// The sample index within its layer.
    pub sample: usize,
    /// The effective active timespans: the configured in/out pairs resolved
    /// into ordered, merged spans, with open points filled by the sample's
    /// time (one span at it when none are set).
    pub active_spans: Vec<ActiveSpan>,
    /// The sample's storyboard data.
    #[serde(flatten)]
    pub base: crate::storyboard::StoryboardSample,
}

/// A list of sprites on a layer.
#[derive(Debug, Clone, PartialEq, Serialize, Deserialize, ToSchema)]
#[serde(rename_all = "camelCase")]
pub struct SpritesResult {
    /// The sprites, in creation order.
    pub sprites: Vec<SpriteInfo>,
}

/// A list of sound samples on a layer.
#[derive(Debug, Clone, PartialEq, Serialize, Deserialize, ToSchema)]
#[serde(rename_all = "camelCase")]
pub struct SamplesResult {
    /// The samples, in creation order.
    pub samples: Vec<SampleInfo>,
}
