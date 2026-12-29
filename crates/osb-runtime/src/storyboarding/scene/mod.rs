//! The 2D scene graph: a trait-based object hierarchy mirroring the 3D engine.
//!
//! `Object2d` is the base trait every 2D scene object implements: children, a
//! transform contribution (position/scale/rotation/opacity/color/anchor), and an
//! optional sprite leaf. `Node2d` is the transform-carrying node; `Sprite2d`
//! derives from it, adding the texture. The scene tree is a
//! `Vec<Box<dyn Object2d>>`, so [`Scene2d::resolve`] walks any mix of objects
//! polymorphically and samples the composed transforms into per-sprite `.osb`
//! command sets - the 2D counterpart of the 3D bake.

use std::collections::BTreeMap;

use crate::animations::keyframes::{Axis, Channel, FlattenMode};
use crate::animations::sampling::{is_uniform, position_axes, PositionAxes};
use crate::animations::{ChannelReducers, Keyframe, KeyframedValue, OsbEasing, SceneSampling};

#[cfg(test)]
use crate::animations::timeline::Timeline;
use crate::math::{Color4, Vec2};

use super::helpers::apply_command_channel;
use super::spans::{ActiveSpan, Activity};
use super::{
    CommandType, KindedCommand, OsbLayer, OsbOrigin, ParameterTypeValue, SpriteTarget, Storyboard,
};

pub use crate::common::transform::TransformTimeline2d;

#[cfg(test)]
mod tests;

mod object;
pub use object::*;
mod node;
pub use node::*;
mod shapes;
pub use shapes::*;
mod camera;
pub use camera::*;
mod graph;
pub use graph::*;
mod resolve;
pub(crate) use resolve::*;
mod geometry;
pub use geometry::*;
