//! Conversion of generic storyboard sprites and sprite groups into 2D/3D scene
//! nodes, shared by the value operations (`addChild`/`addChildren`).
//!
//! A generic [`StoryboardSprite`] carries no scene dimension. Adding one to a
//! 2D node converts it into a [`Node2d`] carrying a [`Sprite2d`] leaf, while
//! adding one to a 3D node converts it into a sprite [`Node3d`]. A
//! [`StoryboardLayer`] (a layer or sprite group) becomes a group node whose
//! children are the converted sprites. Transform commands become node keyframe
//! channels so the converted child participates in parent/child inheritance
//! the same way as a native scene node.

use serde::de::Error as _;
use serde::{Deserialize, Deserializer};
use serde_json::Value;

use crate::enums::{OsbEasing, OsbLayer, OsbOrigin};
use crate::math::{Color4, Vector2};
use crate::model::AnimationMeta;
use crate::storyboard::{
    CommandValue, StoryboardCommand, StoryboardCommandKind, StoryboardLayer, StoryboardLoop,
    StoryboardSprite, StoryboardTrigger,
};
use crate::storyboarding2d::{
    Channel2d, ChannelKeyframe, Node2d, Node2dChild, Sprite2d, Transform2d,
};
use crate::storyboarding3d::{
    Keyframe1, Keyframe2, Keyframe3, Keyframe4, Node3d, Node3dChild, Node3dKind,
};

#[cfg(test)]
mod tests;

mod input;
mod transforms;
use transforms::*;
mod nodes;
pub use nodes::*;
