//! Runtime object class operations generated from the contract operation list.
//! Every operation is value-in/value-out over the typed wire models.

use crate::helper::{ColorResult, Vector2Result, Vector3ListResult, Vector3Result};
use crate::mapset::{Beatmap, ControlPoint};
use crate::math_ops::Vector4Result;
use crate::request::GeneratorObjectRequest;
use crate::response::{
    BoolResult, IntResult, OkResult, PointListResult, ScalarResult, StringResult,
};
use crate::runtime_objects::*;
use crate::scene_ops::*;
use crate::storyboard::{SpriteCommandStats, SpriteCommandsResult};
use crate::storyboarding2d::{Camera2d, Node2d};
use crate::storyboarding3d::{Camera3d, Node3d};

#[allow(unused_imports)]
use crate::{OsbLayer, OsbOrigin};

#[allow(unused_imports)]
use crate::math::{Box2, Color4, Vector2, Vector3};

macro_rules! runtime_op {
    ($fn_name:ident, $tag:literal, $name:literal, $path:literal, $desc:literal, $req:ty, $ret:ty) => {
        #[utoipa::path(
                                    post,
                                    path = $path,
                                    tag = $tag,
                                    operation_id = $name,
                                    description = $desc,
                                    request_body = $req,
                                    responses((status = 200, description = $desc, body = $ret))
                                )]
        #[allow(dead_code)]
        pub(crate) fn $fn_name() {}
    };
}

// -- axis-specific layers and storyboard object generators ------------------

use crate::layers::*;

mod object2d;
pub use object2d::*;
mod object3d;
pub use object3d::*;
mod node2d;
pub use node2d::*;
mod node3d;
pub use node3d::*;
mod sprite2d;
pub use sprite2d::*;
mod sprite3d;
pub use sprite3d::*;
mod geometry2d;
pub use geometry2d::*;
mod geometry3d;
pub use geometry3d::*;
mod scene2d;
pub use scene2d::*;
mod scene3d;
pub use scene3d::*;
mod generator;
pub use generator::*;
mod effects;
pub use effects::*;
