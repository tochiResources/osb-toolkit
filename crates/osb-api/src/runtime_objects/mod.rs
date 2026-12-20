//! Wire models and request shapes for the runtime object hierarchy:
//! beatmaps, scenes, cameras, nodes and sprite-like leaves.
//!
//! These value classes carry identity (`*Info`), sampled state (`*State`) and
//! mutation requests. The generated SDKs expose them as runtime clients whose
//! class tree mirrors the contract tags (`Line/Triangle/Mesh -> Sprite -> Node
//! -> Object`; `Camera -> Node`; `Scene -> Object`).

use std::collections::BTreeMap;

use serde::{Deserialize, Serialize};
use utoipa::ToSchema;

use crate::enums::{EasingValue, OsbLayer, OsbOrigin};
use crate::math::{Color4, Quaternion, Vector2, Vector3, Vector4};
use crate::model::{ActiveSpan, AnimationMeta};
use crate::storyboarding2d::{Channel2d, Node2d, Node2dChild, Scene2d, TransformTimeline2d};
use crate::storyboarding3d::{
    BakeOptions, Camera3dKind, Keyframe1, Keyframe3, MeshFace, Node3d, Node3dChild, Scene3d,
    SorterType, TransformTimeline3d,
};

mod object2d;
pub use object2d::*;
mod node2d;
pub use node2d::*;
mod object3d;
pub use object3d::*;
mod node3d;
pub use node3d::*;
mod shapes2d;
pub use shapes2d::*;
mod shapes3d;
pub use shapes3d::*;
mod scene;
pub use scene::*;
mod lookup;
pub use lookup::*;
