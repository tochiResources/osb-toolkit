//! The generic motion-graphics helper operations and their typed request/result
//! models.
//!
//! The generic `Helpers.*` and `*.call` bridge ops dispatch by `name` to the
//! canonical Rust helper libraries. Each named helper operation has its own
//! dedicated request/options model and a typed result instead of sharing one
//! untyped option bag and `HelperResult`.

use serde::{Deserialize, Serialize};
use utoipa::ToSchema;

use crate::enums::{
    ChannelAxis, ColorApplyOp, ColorSpace, EasingValue, FlattenMode, OsbEasing, OsbOrigin,
};
use crate::math::{Color4, Vector2, Vector3, Vector4};
use crate::scene_ops::TimeRangeResult;
use crate::storyboard::{StoryboardCommand, StoryboardCommandKind};
use crate::storyboarding2d::Channel2d;

/// A motion-graphics helper call: a helper `name` plus its input.
#[derive(Debug, Clone, Serialize, Deserialize, ToSchema)]
pub struct HelperRequest {
    /// The helper name, e.g. `flatten`, `orbit`, `selectCommands`.
    pub name: String,
    /// The helper's input (a keyframe channel, a command list, or its parameters).
    #[serde(default)]
    pub input: serde_json::Value,
}

/// A dynamic motion-graphics helper result whose shape depends on the invoked helper.
#[derive(Debug, Clone, Serialize, Deserialize, ToSchema)]
pub struct HelperResult {
    /// The raw JSON result value returned by the invoked helper.
    pub value: serde_json::Value,
}

/// A list of scalar numbers.
#[derive(Debug, Clone, PartialEq, Serialize, Deserialize, ToSchema)]
pub struct NumberListResult {
    /// The numeric values.
    pub value: Vec<f64>,
}

/// A single 2D vector value.
#[derive(Debug, Clone, Copy, PartialEq, Serialize, Deserialize, ToSchema)]
pub struct Vector2Result {
    /// The evaluated 2D vector.
    pub value: Vector2,
}

/// A single 3D vector value.
#[derive(Debug, Clone, Copy, PartialEq, Serialize, Deserialize, ToSchema)]
pub struct Vector3Result {
    /// The evaluated 3D vector.
    pub value: Vector3,
}

/// A list of 3D vectors.
#[derive(Debug, Clone, PartialEq, Serialize, Deserialize, ToSchema)]
pub struct Vector3ListResult {
    /// The vector values.
    pub value: Vec<Vector3>,
}

/// A single color value.
#[derive(Debug, Clone, Copy, PartialEq, Serialize, Deserialize, ToSchema)]
pub struct ColorResult {
    /// The evaluated RGBA color.
    pub value: Color4,
}

/// A keyframe channel value.
#[derive(Debug, Clone, PartialEq, Serialize, Deserialize, ToSchema)]
pub struct ChannelResult {
    /// The keyframe channel.
    pub value: Channel2d,
}

mod easing;
pub use easing::*;
mod color;
pub use color::*;
mod command;
pub use command::*;
mod timeline;
pub use timeline::*;
mod keyframe;
pub use keyframe::*;
