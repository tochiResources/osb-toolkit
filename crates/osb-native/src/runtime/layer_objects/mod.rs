//! Objects stored by a live runtime: the values `Layer2d`/`Layer3d` factories (and
//! the generator's value factories) create.
//!
//! Every stored object and each of its children gets an `id`. An operation on a
//! value with an id reads and updates the stored object, so a client never has to
//! refresh its copy:
//!
//! - a plain 2D sprite or animation created on a `Layer2d` is backed by a real
//!   storyboard sprite on that layer, so its commands (loops and triggers included)
//!   are written exactly like `OsbSprite` commands;
//! - every other layer object (groups such as texts, lines, triangles, meshes and
//!   all 3D objects) records its commands as keyframes and is baked onto its layer
//!   whenever the storyboard is read.

use std::borrow::Cow;
use std::collections::HashMap;

use osb_api::storyboarding2d::{Channel2d, ChannelKeyframe, Node2d, Scene2d as ApiScene2d};
use osb_api::storyboarding3d::{Keyframe1, Keyframe3, Keyframe4, Node3d, Scene3d as ApiScene3d};
use osb_api::{
    BoolResult, EasingValue, GenerateOptions, OkResult, OsbEasing, StoryboardCommandKind,
};
use osb_runtime::storyboarding::{
    Command, CommandValue as RuntimeValue, LayerHandle as RuntimeLayerHandle, OsbSprite,
    SpriteHandle, Storyboard,
};
use serde_json::{json, Value};

use super::{apply_sprite_command, command_value_to_raw, OsbTKRuntime};
use crate::{error_json, to_json};

/// A stored object created on a storyboard layer.
#[derive(Debug, Clone, Copy)]
pub(crate) struct LayerObject {
    /// The storyboard layer handle the object was created on.
    pub layer: usize,
    /// The object's index in the runtime's stored 2D or 3D values.
    pub index: usize,
    /// The storyboard sprite backing a plain 2D sprite or animation.
    pub sprite: Option<SpriteHandle>,
    /// The layer's sprite count when the object was created: a baked object's
    /// sprites are written there, between the sprites created before and after.
    pub slot: usize,
    /// The object's creation order among every layer object.
    pub order: usize,
}

mod store;
pub(crate) use store::*;
mod route;
pub(crate) use route::*;
mod commands;
use commands::*;
mod output;
pub(crate) use output::*;
