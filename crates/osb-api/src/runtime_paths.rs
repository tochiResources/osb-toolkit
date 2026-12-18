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

runtime_op!(
    object2d_add_child,
    "Object2d",
    "Object2d.addChild",
    "/runtime/Object2d.addChild",
    "Append a child object to a 2D parent object and return the updated object.",
    Object2dAddChildRequest,
    Object2d
);
runtime_op!(
    object2d_add_children,
    "Object2d",
    "Object2d.addChildren",
    "/runtime/Object2d.addChildren",
    "Append several children to a 2D parent object and return the updated object.",
    Object2dAddChildrenRequest,
    Object2d
);
runtime_op!(
    object2d_get_child,
    "Object2d",
    "Object2d.getChild",
    "/runtime/Object2d.getChild",
    "Return the child at an index of a 2D parent object, such as one unit of a text.",
    Object2dGetChildRequest,
    Node2d
);
runtime_op!(
    object2d_remove_child,
    "Object2d",
    "Object2d.removeChild",
    "/runtime/Object2d.removeChild",
    "Remove a child by index from a 2D parent object and return the updated object.",
    Object2dRemoveChildRequest,
    Object2d
);
runtime_op!(
    object2d_remove_children,
    "Object2d",
    "Object2d.removeChildren",
    "/runtime/Object2d.removeChildren",
    "Remove several children by index from a 2D parent object and return the updated object.",
    Object2dRemoveChildrenRequest,
    Object2d
);
runtime_op!(
    object2d_time_range,
    "Object2d",
    "Object2d.timeRange",
    "/runtime/Object2d.timeRange",
    "Return the 2D object subtree's keyframed time span.",
    Object2dTimeRangeRequest,
    TimeRangeResult
);
runtime_op!(
    object2d_info,
    "Object2d",
    "Object2d.info",
    "/runtime/Object2d.info",
    "Return the 2D object's identity, hierarchy and configuration information.",
    Object2dRequest,
    Object2dInfo
);
runtime_op!(
    object2d_configure,
    "Object2d",
    "Object2d.configure",
    "/runtime/Object2d.configure",
    "Set the 2D object's static configuration (name, layer, export flags) and return its information. Animated state (position, scale, rotation, opacity, color, flips, additive) is not configurable here: use the command operations.",
    Object2dConfigureRequest,
    Object2dInfo
);
runtime_op!(
    object2d_is_active,
    "Object2d",
    "Object2d.isActive",
    "/runtime/Object2d.isActive",
    "Return whether the 2D object has active commands at a time.",
    Object2dTimeRequest,
    BoolResult
);
runtime_op!(
    object2d_set_exclude,
    "Object2d",
    "Object2d.setExclude",
    "/runtime/Object2d.setExclude",
    "Set whether the 2D object is excluded from output.",
    Object2dExcludeRequest,
    OkResult
);
runtime_op!(
    object2d_color,
    "Object2d",
    "Object2d.color",
    "/runtime/Object2d.color",
    "Apply a color command to the 2D object and its descendants.",
    Object2dColorRequest,
    OkResult
);
runtime_op!(
    object2d_color_at,
    "Object2d",
    "Object2d.colorAt",
    "/runtime/Object2d.colorAt",
    "Sample the 2D object's color at a time.",
    Object2dTimeRequest,
    ColorResult
);
runtime_op!(
    object2d_color_hsb,
    "Object2d",
    "Object2d.colorHsb",
    "/runtime/Object2d.colorHsb",
    "Apply a color-HSB command to the 2D object and its descendants.",
    Object2dColorRequest,
    OkResult
);
runtime_op!(
    object2d_color_hsb_at,
    "Object2d",
    "Object2d.colorHsbAt",
    "/runtime/Object2d.colorHsbAt",
    "Sample the 2D object's color-HSB value at a time.",
    Object2dTimeRequest,
    ColorResult
);
runtime_op!(
    object2d_fade,
    "Object2d",
    "Object2d.fade",
    "/runtime/Object2d.fade",
    "Apply an opacity fade command to the 2D object and its descendants.",
    Object2dFadeRequest,
    OkResult
);
runtime_op!(
    object2d_opacity_at,
    "Object2d",
    "Object2d.opacityAt",
    "/runtime/Object2d.opacityAt",
    "Sample the 2D object's opacity at a time.",
    Object2dTimeRequest,
    ScalarResult
);
runtime_op!(
    object2d_parent,
    "Object2d",
    "Object2d.parent",
    "/runtime/Object2d.parent",
    "Return the 2D object's parent in its scene tree, when present.",
    ParentRequest,
    OptionalObject2dResult
);
runtime_op!(
    object2d_position_at,
    "Object2d",
    "Object2d.positionAt",
    "/runtime/Object2d.positionAt",
    "Sample the 2D object's local position at a time.",
    Object2dTimeRequest,
    Vector2Result
);
runtime_op!(
    object2d_scale_at,
    "Object2d",
    "Object2d.scaleAt",
    "/runtime/Object2d.scaleAt",
    "Sample the 2D object's local scale at a time.",
    Object2dTimeRequest,
    Vector2Result
);
runtime_op!(
    object2d_rotation_at,
    "Object2d",
    "Object2d.rotationAt",
    "/runtime/Object2d.rotationAt",
    "Sample the 2D object's local rotation at a time.",
    Object2dTimeRequest,
    ScalarResult
);
runtime_op!(
    object2d_anchor_at,
    "Object2d",
    "Object2d.anchorAt",
    "/runtime/Object2d.anchorAt",
    "Sample the 2D object's local anchor at a time.",
    Object2dTimeRequest,
    Vector2Result
);
runtime_op!(
    object2d_world_position_at,
    "Object2d",
    "Object2d.worldPositionAt",
    "/runtime/Object2d.worldPositionAt",
    "Sample the 2D object's world position at a time.",
    Object2dTimeRequest,
    Vector2Result
);
runtime_op!(
    object2d_world_scale_at,
    "Object2d",
    "Object2d.worldScaleAt",
    "/runtime/Object2d.worldScaleAt",
    "Sample the 2D object's world scale at a time.",
    Object2dTimeRequest,
    Vector2Result
);
runtime_op!(
    object2d_world_rotation_at,
    "Object2d",
    "Object2d.worldRotationAt",
    "/runtime/Object2d.worldRotationAt",
    "Sample the 2D object's world rotation at a time.",
    Object2dTimeRequest,
    ScalarResult
);
runtime_op!(
    object2d_world_opacity_at,
    "Object2d",
    "Object2d.worldOpacityAt",
    "/runtime/Object2d.worldOpacityAt",
    "Sample the 2D object's world opacity at a time.",
    Object2dTimeRequest,
    ScalarResult
);
runtime_op!(
    object2d_world_color_at,
    "Object2d",
    "Object2d.worldColorAt",
    "/runtime/Object2d.worldColorAt",
    "Sample the 2D object's world color at a time.",
    Object2dTimeRequest,
    ColorResult
);
runtime_op!(
    object2d_world_anchor_at,
    "Object2d",
    "Object2d.worldAnchorAt",
    "/runtime/Object2d.worldAnchorAt",
    "Sample the 2D object's world anchor at a time.",
    Object2dTimeRequest,
    Vector2Result
);
runtime_op!(
    object2d_position_x_at,
    "Object2d",
    "Object2d.positionXAt",
    "/runtime/Object2d.positionXAt",
    "Sample the 2D object's local X position at a time.",
    Object2dTimeRequest,
    ScalarResult
);

runtime_op!(
    object2d_position_y_at,
    "Object2d",
    "Object2d.positionYAt",
    "/runtime/Object2d.positionYAt",
    "Sample the 2D object's local Y position at a time.",
    Object2dTimeRequest,
    ScalarResult
);

runtime_op!(
    object2d_scale_x_at,
    "Object2d",
    "Object2d.scaleXAt",
    "/runtime/Object2d.scaleXAt",
    "Sample the 2D object's local X scale at a time.",
    Object2dTimeRequest,
    ScalarResult
);

runtime_op!(
    object2d_scale_y_at,
    "Object2d",
    "Object2d.scaleYAt",
    "/runtime/Object2d.scaleYAt",
    "Sample the 2D object's local Y scale at a time.",
    Object2dTimeRequest,
    ScalarResult
);

runtime_op!(
    object2d_rotation_x_at,
    "Object2d",
    "Object2d.rotationXAt",
    "/runtime/Object2d.rotationXAt",
    "Sample the 2D object's local X rotation at a time.",
    Object2dTimeRequest,
    ScalarResult
);

runtime_op!(
    object2d_rotation_y_at,
    "Object2d",
    "Object2d.rotationYAt",
    "/runtime/Object2d.rotationYAt",
    "Sample the 2D object's local Y rotation at a time.",
    Object2dTimeRequest,
    ScalarResult
);

runtime_op!(
    object2d_anchor_x_at,
    "Object2d",
    "Object2d.anchorXAt",
    "/runtime/Object2d.anchorXAt",
    "Sample the 2D object's local X anchor at a time.",
    Object2dTimeRequest,
    ScalarResult
);

runtime_op!(
    object2d_anchor_y_at,
    "Object2d",
    "Object2d.anchorYAt",
    "/runtime/Object2d.anchorYAt",
    "Sample the 2D object's local Y anchor at a time.",
    Object2dTimeRequest,
    ScalarResult
);
runtime_op!(
    object3d_add_child,
    "Object3d",
    "Object3d.addChild",
    "/runtime/Object3d.addChild",
    "Append a child object to a 3D parent object and return the updated object.",
    Object3dAddChildRequest,
    Object3d
);
runtime_op!(
    object3d_add_children,
    "Object3d",
    "Object3d.addChildren",
    "/runtime/Object3d.addChildren",
    "Append several children to a 3D parent object and return the updated object.",
    Object3dAddChildrenRequest,
    Object3d
);
runtime_op!(
    object3d_get_child,
    "Object3d",
    "Object3d.getChild",
    "/runtime/Object3d.getChild",
    "Return the child at an index of a 3D parent object, such as one unit of a text.",
    Object3dGetChildRequest,
    Node3d
);
runtime_op!(
    object3d_remove_child,
    "Object3d",
    "Object3d.removeChild",
    "/runtime/Object3d.removeChild",
    "Remove a child by index from a 3D parent object and return the updated object.",
    Object3dRemoveChildRequest,
    Object3d
);
runtime_op!(
    object3d_remove_children,
    "Object3d",
    "Object3d.removeChildren",
    "/runtime/Object3d.removeChildren",
    "Remove several children by index from a 3D parent object and return the updated object.",
    Object3dRemoveChildrenRequest,
    Object3d
);
runtime_op!(
    object3d_time_range,
    "Object3d",
    "Object3d.timeRange",
    "/runtime/Object3d.timeRange",
    "Return the 2D (3D) object subtree's keyframed time span.",
    Object3dTimeRangeRequest,
    TimeRangeResult
);
runtime_op!(
    object3d_info,
    "Object3d",
    "Object3d.info",
    "/runtime/Object3d.info",
    "Return the 2D (3D) object's identity, hierarchy and configuration information.",
    Object3dRequest,
    Object3dInfo
);
runtime_op!(
    object3d_configure,
    "Object3d",
    "Object3d.configure",
    "/runtime/Object3d.configure",
    "Set the 3D object's static configuration (name, layer, export flags) and return its information. Animated state (position, scale, rotation, opacity, color, flips, additive) is not configurable here: use the command operations.",
    Object3dConfigureRequest,
    Object3dInfo
);
runtime_op!(
    object3d_is_active,
    "Object3d",
    "Object3d.isActive",
    "/runtime/Object3d.isActive",
    "Return whether the 2D (3D) object has active commands at a time.",
    Object3dTimeRequest,
    BoolResult
);
runtime_op!(
    object3d_set_exclude,
    "Object3d",
    "Object3d.setExclude",
    "/runtime/Object3d.setExclude",
    "Set whether the 2D (3D) object is excluded from output.",
    Object3dExcludeRequest,
    OkResult
);
runtime_op!(
    object3d_color,
    "Object3d",
    "Object3d.color",
    "/runtime/Object3d.color",
    "Apply a color command to the 2D (3D) object and its descendants.",
    Object3dColorRequest,
    OkResult
);
runtime_op!(
    object3d_color_at,
    "Object3d",
    "Object3d.colorAt",
    "/runtime/Object3d.colorAt",
    "Sample the 2D (3D) object's color at a time.",
    Object3dTimeRequest,
    ColorResult
);
runtime_op!(
    object3d_color_hsb,
    "Object3d",
    "Object3d.colorHsb",
    "/runtime/Object3d.colorHsb",
    "Apply a color-HSB command to the 2D (3D) object and its descendants.",
    Object3dColorRequest,
    OkResult
);
runtime_op!(
    object3d_color_hsb_at,
    "Object3d",
    "Object3d.colorHsbAt",
    "/runtime/Object3d.colorHsbAt",
    "Sample the 2D (3D) object's color-HSB value at a time.",
    Object3dTimeRequest,
    ColorResult
);
runtime_op!(
    object3d_fade,
    "Object3d",
    "Object3d.fade",
    "/runtime/Object3d.fade",
    "Apply an opacity fade command to the 2D (3D) object and its descendants.",
    Object3dFadeRequest,
    OkResult
);
runtime_op!(
    object3d_opacity_at,
    "Object3d",
    "Object3d.opacityAt",
    "/runtime/Object3d.opacityAt",
    "Sample the 2D (3D) object's opacity at a time.",
    Object3dTimeRequest,
    ScalarResult
);
runtime_op!(
    object3d_parent,
    "Object3d",
    "Object3d.parent",
    "/runtime/Object3d.parent",
    "Return the 2D (3D) object's parent in its scene tree, when present.",
    ParentRequest,
    OptionalObject3dResult
);
runtime_op!(
    object3d_position_at,
    "Object3d",
    "Object3d.positionAt",
    "/runtime/Object3d.positionAt",
    "Sample the 2D (3D) object's local position at a time.",
    Object3dTimeRequest,
    Vector3Result
);
runtime_op!(
    object3d_scale_at,
    "Object3d",
    "Object3d.scaleAt",
    "/runtime/Object3d.scaleAt",
    "Sample the 2D (3D) object's local scale at a time.",
    Object3dTimeRequest,
    Vector3Result
);
runtime_op!(
    object3d_rotation_at,
    "Object3d",
    "Object3d.rotationAt",
    "/runtime/Object3d.rotationAt",
    "Sample the 2D (3D) object's local rotation at a time.",
    Object3dTimeRequest,
    Vector3Result
);
runtime_op!(
    object3d_anchor_at,
    "Object3d",
    "Object3d.anchorAt",
    "/runtime/Object3d.anchorAt",
    "Sample the 2D (3D) object's local anchor at a time.",
    Object3dTimeRequest,
    Vector3Result
);
runtime_op!(
    object3d_world_position_at,
    "Object3d",
    "Object3d.worldPositionAt",
    "/runtime/Object3d.worldPositionAt",
    "Sample the 2D (3D) object's world position at a time.",
    Object3dTimeRequest,
    Vector3Result
);
runtime_op!(
    object3d_world_scale_at,
    "Object3d",
    "Object3d.worldScaleAt",
    "/runtime/Object3d.worldScaleAt",
    "Sample the 2D (3D) object's world scale at a time.",
    Object3dTimeRequest,
    Vector3Result
);
runtime_op!(
    object3d_world_rotation_at,
    "Object3d",
    "Object3d.worldRotationAt",
    "/runtime/Object3d.worldRotationAt",
    "Sample the 2D (3D) object's world rotation at a time.",
    Object3dTimeRequest,
    Vector3Result
);
runtime_op!(
    object3d_world_opacity_at,
    "Object3d",
    "Object3d.worldOpacityAt",
    "/runtime/Object3d.worldOpacityAt",
    "Sample the 2D (3D) object's world opacity at a time.",
    Object3dTimeRequest,
    ScalarResult
);
runtime_op!(
    object3d_world_color_at,
    "Object3d",
    "Object3d.worldColorAt",
    "/runtime/Object3d.worldColorAt",
    "Sample the 2D (3D) object's world color at a time.",
    Object3dTimeRequest,
    ColorResult
);
runtime_op!(
    object3d_world_anchor_at,
    "Object3d",
    "Object3d.worldAnchorAt",
    "/runtime/Object3d.worldAnchorAt",
    "Sample the 2D (3D) object's world anchor at a time.",
    Object3dTimeRequest,
    Vector3Result
);
runtime_op!(
    object3d_position_x_at,
    "Object3d",
    "Object3d.positionXAt",
    "/runtime/Object3d.positionXAt",
    "Sample the 3D object's local X position at a time.",
    Object3dTimeRequest,
    ScalarResult
);

runtime_op!(
    object3d_position_y_at,
    "Object3d",
    "Object3d.positionYAt",
    "/runtime/Object3d.positionYAt",
    "Sample the 3D object's local Y position at a time.",
    Object3dTimeRequest,
    ScalarResult
);

runtime_op!(
    object3d_position_z_at,
    "Object3d",
    "Object3d.positionZAt",
    "/runtime/Object3d.positionZAt",
    "Sample the 3D object's local Z position at a time.",
    Object3dTimeRequest,
    ScalarResult
);

runtime_op!(
    object3d_scale_x_at,
    "Object3d",
    "Object3d.scaleXAt",
    "/runtime/Object3d.scaleXAt",
    "Sample the 3D object's local X scale at a time.",
    Object3dTimeRequest,
    ScalarResult
);

runtime_op!(
    object3d_scale_y_at,
    "Object3d",
    "Object3d.scaleYAt",
    "/runtime/Object3d.scaleYAt",
    "Sample the 3D object's local Y scale at a time.",
    Object3dTimeRequest,
    ScalarResult
);

runtime_op!(
    object3d_scale_z_at,
    "Object3d",
    "Object3d.scaleZAt",
    "/runtime/Object3d.scaleZAt",
    "Sample the 3D object's local Z scale at a time.",
    Object3dTimeRequest,
    ScalarResult
);

runtime_op!(
    object3d_rotation_x_at,
    "Object3d",
    "Object3d.rotationXAt",
    "/runtime/Object3d.rotationXAt",
    "Sample the 3D object's local X rotation at a time.",
    Object3dTimeRequest,
    ScalarResult
);

runtime_op!(
    object3d_rotation_y_at,
    "Object3d",
    "Object3d.rotationYAt",
    "/runtime/Object3d.rotationYAt",
    "Sample the 3D object's local Y rotation at a time.",
    Object3dTimeRequest,
    ScalarResult
);

runtime_op!(
    object3d_rotation_z_at,
    "Object3d",
    "Object3d.rotationZAt",
    "/runtime/Object3d.rotationZAt",
    "Sample the 3D object's local Z rotation at a time.",
    Object3dTimeRequest,
    ScalarResult
);

runtime_op!(
    object3d_anchor_x_at,
    "Object3d",
    "Object3d.anchorXAt",
    "/runtime/Object3d.anchorXAt",
    "Sample the 3D object's local X anchor at a time.",
    Object3dTimeRequest,
    ScalarResult
);

runtime_op!(
    object3d_anchor_y_at,
    "Object3d",
    "Object3d.anchorYAt",
    "/runtime/Object3d.anchorYAt",
    "Sample the 3D object's local Y anchor at a time.",
    Object3dTimeRequest,
    ScalarResult
);

runtime_op!(
    object3d_anchor_z_at,
    "Object3d",
    "Object3d.anchorZAt",
    "/runtime/Object3d.anchorZAt",
    "Sample the 3D object's local Z anchor at a time.",
    Object3dTimeRequest,
    ScalarResult
);
runtime_op!(
    node2d_state_at,
    "Node2d",
    "Node2d.stateAt",
    "/runtime/Node2d.stateAt",
    "Sample the 2d node's transform and object state at a time.",
    Object2dStateRequest,
    Node2dState
);
runtime_op!(
    node2d_info,
    "Node2d",
    "Node2d.info",
    "/runtime/Node2d.info",
    "Return the 2d node's identity, hierarchy and transform information.",
    Object2dRequest,
    Node2dInfo
);
runtime_op!(
    node2d_configure,
    "Node2d",
    "Node2d.configure",
    "/runtime/Node2d.configure",
    "Set the 2d node's static configuration (name, layer, export flags) and return its information. Animated state (position, scale, rotation, opacity, color, flips, additive) is not configurable here: use the command operations.",
    Node2dConfigureRequest,
    Node2dInfo
);
runtime_op!(
    node2d_command,
    "Node2d",
    "Node2d.command",
    "/runtime/Node2d.command",
    "Append a transform command to the 2d node.",
    Node2dCommandRequest,
    OkResult
);
runtime_op!(
    node2d_start_loop_group,
    "Node2d",
    "Node2d.startLoopGroup",
    "/runtime/Node2d.startLoopGroup",
    "Start a loop command group on the 2d node.",
    Node2dLoopRequest,
    OkResult
);
runtime_op!(
    node2d_end_group,
    "Node2d",
    "Node2d.endGroup",
    "/runtime/Node2d.endGroup",
    "Close the most recent loop or trigger command group on the 2d node.",
    Node2dRequest,
    OkResult
);
runtime_op!(
    node2d_start_trigger_group,
    "Node2d",
    "Node2d.startTriggerGroup",
    "/runtime/Node2d.startTriggerGroup",
    "Start a trigger command group on the 2d node.",
    Node2dTriggerRequest,
    OkResult
);
runtime_op!(
    node2d_commands,
    "Node2d",
    "Node2d.commands",
    "/runtime/Node2d.commands",
    "Return the 2d node's commands, loops and triggers.",
    Node2dRequest,
    SpriteCommandsResult
);
runtime_op!(
    node2d_command_stats,
    "Node2d",
    "Node2d.commandStats",
    "/runtime/Node2d.commandStats",
    "Return command statistics for the 2d node.",
    Node2dRequest,
    SpriteCommandStats
);
runtime_op!(
    node2d_clear_all_commands,
    "Node2d",
    "Node2d.clearAllCommands",
    "/runtime/Node2d.clearAllCommands",
    "Remove all commands from the 2d node.",
    Node2dClearRequest,
    BoolResult
);
runtime_op!(
    node2d_clear_commands,
    "Node2d",
    "Node2d.clearCommands",
    "/runtime/Node2d.clearCommands",
    "Clear matching commands from the 2d node.",
    Node2dClearRequest,
    BoolResult
);
runtime_op!(
    node2d_in_screen_bounds,
    "Node2d",
    "Node2d.inScreenBounds",
    "/runtime/Node2d.inScreenBounds",
    "Check whether the 2d node's sampled bounds intersect the screen.",
    Node2dBoundsRequest,
    BoolResult
);
runtime_op!(
    node2d_set_name,
    "Node2d",
    "Node2d.setName",
    "/runtime/Node2d.setName",
    "Set the 2d node's display name.",
    Node2dNameRequest,
    OkResult
);
runtime_op!(
    node2d_position_at,
    "Node2d",
    "Node2d.positionAt",
    "/runtime/Node2d.positionAt",
    "Sample the 2d node's local position at a time.",
    Object2dTimeRequest,
    Vector2Result
);
runtime_op!(
    node2d_scale_at,
    "Node2d",
    "Node2d.scaleAt",
    "/runtime/Node2d.scaleAt",
    "Sample the 2d node's local scale at a time.",
    Object2dTimeRequest,
    Vector2Result
);
runtime_op!(
    node2d_rotation_at,
    "Node2d",
    "Node2d.rotationAt",
    "/runtime/Node2d.rotationAt",
    "Sample the 2d node's local rotation at a time.",
    Object2dTimeRequest,
    ScalarResult
);
runtime_op!(
    node2d_anchor_at,
    "Node2d",
    "Node2d.anchorAt",
    "/runtime/Node2d.anchorAt",
    "Sample the 2d node's local anchor at a time.",
    Object2dTimeRequest,
    Vector2Result
);
runtime_op!(
    node2d_world_position_at,
    "Node2d",
    "Node2d.worldPositionAt",
    "/runtime/Node2d.worldPositionAt",
    "Sample the 2d node's world position at a time.",
    Object2dTimeRequest,
    Vector2Result
);
runtime_op!(
    node2d_world_scale_at,
    "Node2d",
    "Node2d.worldScaleAt",
    "/runtime/Node2d.worldScaleAt",
    "Sample the 2d node's world scale at a time.",
    Object2dTimeRequest,
    Vector2Result
);
runtime_op!(
    node2d_world_rotation_at,
    "Node2d",
    "Node2d.worldRotationAt",
    "/runtime/Node2d.worldRotationAt",
    "Sample the 2d node's world rotation at a time.",
    Object2dTimeRequest,
    ScalarResult
);
runtime_op!(
    node2d_world_opacity_at,
    "Node2d",
    "Node2d.worldOpacityAt",
    "/runtime/Node2d.worldOpacityAt",
    "Sample the 2d node's world opacity at a time.",
    Object2dTimeRequest,
    ScalarResult
);
runtime_op!(
    node3d_state_at,
    "Node3d",
    "Node3d.stateAt",
    "/runtime/Node3d.stateAt",
    "Sample the 3d node's transform and object state at a time.",
    Object3dStateRequest,
    Node3dState
);
runtime_op!(
    node3d_info,
    "Node3d",
    "Node3d.info",
    "/runtime/Node3d.info",
    "Return the 3d node's identity, hierarchy and transform information.",
    Object3dRequest,
    Node3dInfo
);
runtime_op!(
    node3d_configure,
    "Node3d",
    "Node3d.configure",
    "/runtime/Node3d.configure",
    "Set the 3d node's static configuration (name, layer, export flags) and return its information. Animated state (position, scale, rotation, opacity, color, flips, additive) is not configurable here: use the command operations.",
    Node3dConfigureRequest,
    Node3dInfo
);
runtime_op!(
    node3d_command,
    "Node3d",
    "Node3d.command",
    "/runtime/Node3d.command",
    "Append a transform command to the 3d node.",
    Node3dCommandRequest,
    OkResult
);
runtime_op!(
    node3d_start_loop_group,
    "Node3d",
    "Node3d.startLoopGroup",
    "/runtime/Node3d.startLoopGroup",
    "Start a loop command group on the 3d node.",
    Node3dLoopRequest,
    OkResult
);
runtime_op!(
    node3d_end_group,
    "Node3d",
    "Node3d.endGroup",
    "/runtime/Node3d.endGroup",
    "Close the most recent loop or trigger command group on the 3d node.",
    Node3dRequest,
    OkResult
);
runtime_op!(
    node3d_start_trigger_group,
    "Node3d",
    "Node3d.startTriggerGroup",
    "/runtime/Node3d.startTriggerGroup",
    "Start a trigger command group on the 3d node.",
    Node3dTriggerRequest,
    OkResult
);
runtime_op!(
    node3d_commands,
    "Node3d",
    "Node3d.commands",
    "/runtime/Node3d.commands",
    "Return the 3d node's commands, loops and triggers.",
    Node3dRequest,
    SpriteCommandsResult
);
runtime_op!(
    node3d_command_stats,
    "Node3d",
    "Node3d.commandStats",
    "/runtime/Node3d.commandStats",
    "Return command statistics for the 3d node.",
    Node3dRequest,
    SpriteCommandStats
);
runtime_op!(
    node3d_clear_all_commands,
    "Node3d",
    "Node3d.clearAllCommands",
    "/runtime/Node3d.clearAllCommands",
    "Remove all commands from the 3d node.",
    Node3dClearRequest,
    BoolResult
);
runtime_op!(
    node3d_clear_commands,
    "Node3d",
    "Node3d.clearCommands",
    "/runtime/Node3d.clearCommands",
    "Clear matching commands from the 3d node.",
    Node3dClearRequest,
    BoolResult
);
runtime_op!(
    node3d_in_screen_bounds,
    "Node3d",
    "Node3d.inScreenBounds",
    "/runtime/Node3d.inScreenBounds",
    "Check whether the 3d node's sampled bounds intersect the screen.",
    Node3dBoundsRequest,
    BoolResult
);
runtime_op!(
    node3d_set_name,
    "Node3d",
    "Node3d.setName",
    "/runtime/Node3d.setName",
    "Set the 3d node's display name.",
    Node3dNameRequest,
    OkResult
);
runtime_op!(
    node3d_position_at,
    "Node3d",
    "Node3d.positionAt",
    "/runtime/Node3d.positionAt",
    "Sample the 3d node's local position at a time.",
    Object3dTimeRequest,
    Vector3Result
);
runtime_op!(
    node3d_scale_at,
    "Node3d",
    "Node3d.scaleAt",
    "/runtime/Node3d.scaleAt",
    "Sample the 3d node's local scale at a time.",
    Object3dTimeRequest,
    Vector3Result
);
runtime_op!(
    node3d_rotation_at,
    "Node3d",
    "Node3d.rotationAt",
    "/runtime/Node3d.rotationAt",
    "Sample the 3d node's local rotation at a time.",
    Object3dTimeRequest,
    Vector3Result
);
runtime_op!(
    node3d_anchor_at,
    "Node3d",
    "Node3d.anchorAt",
    "/runtime/Node3d.anchorAt",
    "Sample the 3d node's local anchor at a time.",
    Object3dTimeRequest,
    Vector3Result
);
runtime_op!(
    node3d_world_position_at,
    "Node3d",
    "Node3d.worldPositionAt",
    "/runtime/Node3d.worldPositionAt",
    "Sample the 3d node's world position at a time.",
    Object3dTimeRequest,
    Vector3Result
);
runtime_op!(
    node3d_world_scale_at,
    "Node3d",
    "Node3d.worldScaleAt",
    "/runtime/Node3d.worldScaleAt",
    "Sample the 3d node's world scale at a time.",
    Object3dTimeRequest,
    Vector3Result
);
runtime_op!(
    node3d_world_rotation_at,
    "Node3d",
    "Node3d.worldRotationAt",
    "/runtime/Node3d.worldRotationAt",
    "Sample the 3d node's world rotation at a time.",
    Object3dTimeRequest,
    Vector3Result
);
runtime_op!(
    node3d_world_opacity_at,
    "Node3d",
    "Node3d.worldOpacityAt",
    "/runtime/Node3d.worldOpacityAt",
    "Sample the 3d node's world opacity at a time.",
    Object3dTimeRequest,
    ScalarResult
);
runtime_op!(
    node3d_z_depth_at,
    "Node3d",
    "Node3d.zDepthAt",
    "/runtime/Node3d.zDepthAt",
    "Sample the 3d node's local depth at a time.",
    Object3dTimeRequest,
    ScalarResult
);
runtime_op!(
    node3d_dimensions_at,
    "Node3d",
    "Node3d.dimensionsAt",
    "/runtime/Node3d.dimensionsAt",
    "Sample the 3d node's dimensions at a time.",
    Object3dTimeRequest,
    Vector3Result
);
runtime_op!(
    node3d_world_zdepth_at,
    "Node3d",
    "Node3d.worldZDepthAt",
    "/runtime/Node3d.worldZDepthAt",
    "Sample the 3d node's world depth at a time.",
    Object3dTimeRequest,
    ScalarResult
);
runtime_op!(
    node3d_world_dimensions_at,
    "Node3d",
    "Node3d.worldDimensionsAt",
    "/runtime/Node3d.worldDimensionsAt",
    "Sample the 3d node's world dimensions at a time.",
    Object3dTimeRequest,
    Vector3Result
);
runtime_op!(sprite2d_state_at, "Sprite2d", "Sprite2d.stateAt", "/runtime/Sprite2d.stateAt", "Sample the 2d sprite's full state including texture, additive, animation DOF and LOD at a time.", Object2dStateRequest, Sprite2dState);
runtime_op!(
    sprite2d_info,
    "Sprite2d",
    "Sprite2d.info",
    "/runtime/Sprite2d.info",
    "Return the 2d sprite's identity, transform, texture and fallback information.",
    Object2dRequest,
    Sprite2dInfo
);
runtime_op!(
    sprite2d_configure,
    "Sprite2d",
    "Sprite2d.configure",
    "/runtime/Sprite2d.configure",
    "Set the 2d sprite's static configuration (name, layer, export flags, texture) and return its information. Animated state (position, scale, rotation, opacity, color, flips, additive) is not configurable here: use the command operations.",
    Sprite2dConfigureRequest,
    Sprite2dInfo
);
runtime_op!(
    sprite2d_additive,
    "Sprite2d",
    "Sprite2d.additive",
    "/runtime/Sprite2d.additive",
    "Apply an additive-blend command to the 2d sprite.",
    Object2dAdditiveRequest,
    OkResult
);
runtime_op!(
    sprite2d_additive_at,
    "Sprite2d",
    "Sprite2d.additiveAt",
    "/runtime/Sprite2d.additiveAt",
    "Return whether the 2d sprite is additive at a time.",
    Object2dTimeRequest,
    BoolResult
);
runtime_op!(
    sprite2d_write_osb,
    "Sprite2d",
    "Sprite2d.writeOsb",
    "/runtime/Sprite2d.writeOsb",
    "Write the 2d sprite as .osb text.",
    Object2dWriteOsbRequest,
    StringResult
);
runtime_op!(
    sprite2d_texture_path_at,
    "Sprite2d",
    "Sprite2d.texturePathAt",
    "/runtime/Sprite2d.texturePathAt",
    "Return the 2d sprite's active texture path at a time.",
    Object2dTimeRequest,
    StringResult
);
runtime_op!(
    sprite2d_dof_at,
    "Sprite2d",
    "Sprite2d.dofAt",
    "/runtime/Sprite2d.dofAt",
    "Return the 2d sprite's depth-of-field fallback information at a time.",
    Object2dTimeRequest,
    DOFSpriteInfo
);
runtime_op!(
    sprite2d_lod_at,
    "Sprite2d",
    "Sprite2d.lodAt",
    "/runtime/Sprite2d.lodAt",
    "Return the 2d sprite's level-of-detail fallback information at a time.",
    Object2dTimeRequest,
    LODSpriteInfo
);
runtime_op!(
    sprite2d_position_at,
    "Sprite2d",
    "Sprite2d.positionAt",
    "/runtime/Sprite2d.positionAt",
    "Sample the 2d sprite's local position at a time.",
    Object2dTimeRequest,
    Vector2Result
);
runtime_op!(
    sprite2d_scale_at,
    "Sprite2d",
    "Sprite2d.scaleAt",
    "/runtime/Sprite2d.scaleAt",
    "Sample the 2d sprite's local scale at a time.",
    Object2dTimeRequest,
    Vector2Result
);
runtime_op!(
    sprite2d_rotation_at,
    "Sprite2d",
    "Sprite2d.rotationAt",
    "/runtime/Sprite2d.rotationAt",
    "Sample the 2d sprite's local rotation at a time.",
    Object2dTimeRequest,
    ScalarResult
);
runtime_op!(
    sprite2d_anchor_at,
    "Sprite2d",
    "Sprite2d.anchorAt",
    "/runtime/Sprite2d.anchorAt",
    "Sample the 2d sprite's local anchor at a time.",
    Object2dTimeRequest,
    Vector2Result
);
runtime_op!(
    sprite2d_color_at,
    "Sprite2d",
    "Sprite2d.colorAt",
    "/runtime/Sprite2d.colorAt",
    "Sample the 2d sprite's color at a time.",
    Object2dTimeRequest,
    ColorResult
);
runtime_op!(
    sprite2d_opacity_at,
    "Sprite2d",
    "Sprite2d.opacityAt",
    "/runtime/Sprite2d.opacityAt",
    "Sample the 2d sprite's opacity at a time.",
    Object2dTimeRequest,
    ScalarResult
);
runtime_op!(
    sprite2d_world_position_at,
    "Sprite2d",
    "Sprite2d.worldPositionAt",
    "/runtime/Sprite2d.worldPositionAt",
    "Sample the 2d sprite's world position at a time.",
    Object2dTimeRequest,
    Vector2Result
);
runtime_op!(
    sprite2d_world_scale_at,
    "Sprite2d",
    "Sprite2d.worldScaleAt",
    "/runtime/Sprite2d.worldScaleAt",
    "Sample the 2d sprite's world scale at a time.",
    Object2dTimeRequest,
    Vector2Result
);
runtime_op!(
    sprite2d_world_rotation_at,
    "Sprite2d",
    "Sprite2d.worldRotationAt",
    "/runtime/Sprite2d.worldRotationAt",
    "Sample the 2d sprite's world rotation at a time.",
    Object2dTimeRequest,
    ScalarResult
);
runtime_op!(
    sprite2d_world_opacity_at,
    "Sprite2d",
    "Sprite2d.worldOpacityAt",
    "/runtime/Sprite2d.worldOpacityAt",
    "Sample the 2d sprite's world opacity at a time.",
    Object2dTimeRequest,
    ScalarResult
);
runtime_op!(
    sprite2d_world_color_at,
    "Sprite2d",
    "Sprite2d.worldColorAt",
    "/runtime/Sprite2d.worldColorAt",
    "Sample the 2d sprite's world color at a time.",
    Object2dTimeRequest,
    ColorResult
);
runtime_op!(sprite3d_state_at, "Sprite3d", "Sprite3d.stateAt", "/runtime/Sprite3d.stateAt", "Sample the 3d sprite's full state including texture, additive, animation DOF and LOD at a time.", Object3dStateRequest, Sprite3dState);
runtime_op!(
    sprite3d_info,
    "Sprite3d",
    "Sprite3d.info",
    "/runtime/Sprite3d.info",
    "Return the 3d sprite's identity, transform, texture and fallback information.",
    Object3dRequest,
    Sprite3dInfo
);
runtime_op!(
    sprite3d_configure,
    "Sprite3d",
    "Sprite3d.configure",
    "/runtime/Sprite3d.configure",
    "Set the 3d sprite's static configuration (name, layer, export flags, texture) and return its information. Animated state (position, scale, rotation, opacity, color, flips, additive) is not configurable here: use the command operations.",
    Sprite3dConfigureRequest,
    Sprite3dInfo
);
runtime_op!(
    sprite3d_additive,
    "Sprite3d",
    "Sprite3d.additive",
    "/runtime/Sprite3d.additive",
    "Apply an additive-blend command to the 3d sprite.",
    Object3dAdditiveRequest,
    OkResult
);
runtime_op!(
    sprite3d_additive_at,
    "Sprite3d",
    "Sprite3d.additiveAt",
    "/runtime/Sprite3d.additiveAt",
    "Return whether the 3d sprite is additive at a time.",
    Object3dTimeRequest,
    BoolResult
);
runtime_op!(
    sprite3d_write_osb,
    "Sprite3d",
    "Sprite3d.writeOsb",
    "/runtime/Sprite3d.writeOsb",
    "Write the 3d sprite as .osb text.",
    Object3dWriteOsbRequest,
    StringResult
);
runtime_op!(
    sprite3d_texture_path_at,
    "Sprite3d",
    "Sprite3d.texturePathAt",
    "/runtime/Sprite3d.texturePathAt",
    "Return the 3d sprite's active texture path at a time.",
    Object3dTimeRequest,
    StringResult
);
runtime_op!(
    sprite3d_dof_at,
    "Sprite3d",
    "Sprite3d.dofAt",
    "/runtime/Sprite3d.dofAt",
    "Return the 3d sprite's depth-of-field fallback information at a time.",
    Object3dTimeRequest,
    DOFSpriteInfo
);
runtime_op!(
    sprite3d_lod_at,
    "Sprite3d",
    "Sprite3d.lodAt",
    "/runtime/Sprite3d.lodAt",
    "Return the 3d sprite's level-of-detail fallback information at a time.",
    Object3dTimeRequest,
    LODSpriteInfo
);
runtime_op!(
    sprite3d_position_at,
    "Sprite3d",
    "Sprite3d.positionAt",
    "/runtime/Sprite3d.positionAt",
    "Sample the 3d sprite's local position at a time.",
    Object3dTimeRequest,
    Vector3Result
);
runtime_op!(
    sprite3d_scale_at,
    "Sprite3d",
    "Sprite3d.scaleAt",
    "/runtime/Sprite3d.scaleAt",
    "Sample the 3d sprite's local scale at a time.",
    Object3dTimeRequest,
    Vector3Result
);
runtime_op!(
    sprite3d_rotation_at,
    "Sprite3d",
    "Sprite3d.rotationAt",
    "/runtime/Sprite3d.rotationAt",
    "Sample the 3d sprite's local rotation at a time.",
    Object3dTimeRequest,
    Vector3Result
);
runtime_op!(
    sprite3d_anchor_at,
    "Sprite3d",
    "Sprite3d.anchorAt",
    "/runtime/Sprite3d.anchorAt",
    "Sample the 3d sprite's local anchor at a time.",
    Object3dTimeRequest,
    Vector3Result
);
runtime_op!(
    sprite3d_color_at,
    "Sprite3d",
    "Sprite3d.colorAt",
    "/runtime/Sprite3d.colorAt",
    "Sample the 3d sprite's color at a time.",
    Object3dTimeRequest,
    ColorResult
);
runtime_op!(
    sprite3d_opacity_at,
    "Sprite3d",
    "Sprite3d.opacityAt",
    "/runtime/Sprite3d.opacityAt",
    "Sample the 3d sprite's opacity at a time.",
    Object3dTimeRequest,
    ScalarResult
);
runtime_op!(
    sprite3d_world_position_at,
    "Sprite3d",
    "Sprite3d.worldPositionAt",
    "/runtime/Sprite3d.worldPositionAt",
    "Sample the 3d sprite's world position at a time.",
    Object3dTimeRequest,
    Vector3Result
);
runtime_op!(
    sprite3d_world_scale_at,
    "Sprite3d",
    "Sprite3d.worldScaleAt",
    "/runtime/Sprite3d.worldScaleAt",
    "Sample the 3d sprite's world scale at a time.",
    Object3dTimeRequest,
    Vector3Result
);
runtime_op!(
    sprite3d_world_rotation_at,
    "Sprite3d",
    "Sprite3d.worldRotationAt",
    "/runtime/Sprite3d.worldRotationAt",
    "Sample the 3d sprite's world rotation at a time.",
    Object3dTimeRequest,
    Vector3Result
);
runtime_op!(
    sprite3d_world_opacity_at,
    "Sprite3d",
    "Sprite3d.worldOpacityAt",
    "/runtime/Sprite3d.worldOpacityAt",
    "Sample the 3d sprite's world opacity at a time.",
    Object3dTimeRequest,
    ScalarResult
);
runtime_op!(
    sprite3d_world_color_at,
    "Sprite3d",
    "Sprite3d.worldColorAt",
    "/runtime/Sprite3d.worldColorAt",
    "Sample the 3d sprite's world color at a time.",
    Object3dTimeRequest,
    ColorResult
);
runtime_op!(
    line2d_state_at,
    "Line2d",
    "Line2d.stateAt",
    "/runtime/Line2d.stateAt",
    "Sample the 2d line's full sprite and line state at a time.",
    Object2dStateRequest,
    Line2dState
);
runtime_op!(
    line2d_info,
    "Line2d",
    "Line2d.info",
    "/runtime/Line2d.info",
    "Return the 2d line's identity, sprite, endpoint and thickness information.",
    Object2dRequest,
    Line2dInfo
);
runtime_op!(
    line2d_configure,
    "Line2d",
    "Line2d.configure",
    "/runtime/Line2d.configure",
    "Set the 2d line's static configuration (name, layer, export flags, texture and geometry) and return its information. Animated state (position, scale, rotation, opacity, color, flips, additive) is not configurable here: use the command operations.",
    Line2dConfigureRequest,
    Line2dInfo
);
runtime_op!(
    line2d_start_at,
    "Line2d",
    "Line2d.startAt",
    "/runtime/Line2d.startAt",
    "Sample the 2d line's start point at a time.",
    Object2dTimeRequest,
    Vector2Result
);
runtime_op!(
    line2d_end_at,
    "Line2d",
    "Line2d.endAt",
    "/runtime/Line2d.endAt",
    "Sample the 2d line's end point at a time.",
    Object2dTimeRequest,
    Vector2Result
);
runtime_op!(
    line2d_thickness_at,
    "Line2d",
    "Line2d.thicknessAt",
    "/runtime/Line2d.thicknessAt",
    "Sample the 2d line's thickness at a time.",
    Object2dTimeRequest,
    ScalarResult
);
runtime_op!(
    line2d_texture_path_at,
    "Line2d",
    "Line2d.texturePathAt",
    "/runtime/Line2d.texturePathAt",
    "Return the 2d line's active texture path at a time.",
    Object2dTimeRequest,
    StringResult
);
runtime_op!(
    line2d_additive_at,
    "Line2d",
    "Line2d.additiveAt",
    "/runtime/Line2d.additiveAt",
    "Return whether the 2d line is additive at a time.",
    Object2dTimeRequest,
    BoolResult
);
runtime_op!(
    line2d_dof_at,
    "Line2d",
    "Line2d.dofAt",
    "/runtime/Line2d.dofAt",
    "Return the 2d line's depth-of-field fallback information at a time.",
    Object2dTimeRequest,
    DOFSpriteInfo
);
runtime_op!(
    line2d_lod_at,
    "Line2d",
    "Line2d.lodAt",
    "/runtime/Line2d.lodAt",
    "Return the 2d line's level-of-detail fallback information at a time.",
    Object2dTimeRequest,
    LODSpriteInfo
);
runtime_op!(
    line2d_position_at,
    "Line2d",
    "Line2d.positionAt",
    "/runtime/Line2d.positionAt",
    "Sample the 2d line's local position at a time.",
    Object2dTimeRequest,
    Vector2Result
);
runtime_op!(
    line2d_scale_at,
    "Line2d",
    "Line2d.scaleAt",
    "/runtime/Line2d.scaleAt",
    "Sample the 2d line's local scale at a time.",
    Object2dTimeRequest,
    Vector2Result
);
runtime_op!(
    line2d_rotation_at,
    "Line2d",
    "Line2d.rotationAt",
    "/runtime/Line2d.rotationAt",
    "Sample the 2d line's local rotation at a time.",
    Object2dTimeRequest,
    ScalarResult
);
runtime_op!(
    line2d_anchor_at,
    "Line2d",
    "Line2d.anchorAt",
    "/runtime/Line2d.anchorAt",
    "Sample the 2d line's local anchor at a time.",
    Object2dTimeRequest,
    Vector2Result
);
runtime_op!(
    line2d_color_at,
    "Line2d",
    "Line2d.colorAt",
    "/runtime/Line2d.colorAt",
    "Sample the 2d line's color at a time.",
    Object2dTimeRequest,
    ColorResult
);
runtime_op!(
    line2d_opacity_at,
    "Line2d",
    "Line2d.opacityAt",
    "/runtime/Line2d.opacityAt",
    "Sample the 2d line's opacity at a time.",
    Object2dTimeRequest,
    ScalarResult
);
runtime_op!(
    line3d_state_at,
    "Line3d",
    "Line3d.stateAt",
    "/runtime/Line3d.stateAt",
    "Sample the 3d line's full sprite and line state at a time.",
    Object3dStateRequest,
    Line3dState
);
runtime_op!(
    line3d_info,
    "Line3d",
    "Line3d.info",
    "/runtime/Line3d.info",
    "Return the 3d line's identity, sprite, endpoint and thickness information.",
    Object3dRequest,
    Line3dInfo
);
runtime_op!(
    line3d_configure,
    "Line3d",
    "Line3d.configure",
    "/runtime/Line3d.configure",
    "Set the 3d line's static configuration (name, layer, export flags, texture and geometry) and return its information. Animated state (position, scale, rotation, opacity, color, flips, additive) is not configurable here: use the command operations.",
    Line3dConfigureRequest,
    Line3dInfo
);
runtime_op!(
    line3d_start_at,
    "Line3d",
    "Line3d.startAt",
    "/runtime/Line3d.startAt",
    "Sample the 3d line's start point at a time.",
    Object3dTimeRequest,
    Vector3Result
);
runtime_op!(
    line3d_end_at,
    "Line3d",
    "Line3d.endAt",
    "/runtime/Line3d.endAt",
    "Sample the 3d line's end point at a time.",
    Object3dTimeRequest,
    Vector3Result
);
runtime_op!(
    line3d_thickness_at,
    "Line3d",
    "Line3d.thicknessAt",
    "/runtime/Line3d.thicknessAt",
    "Sample the 3d line's thickness at a time.",
    Object3dTimeRequest,
    ScalarResult
);
runtime_op!(
    line3d_texture_path_at,
    "Line3d",
    "Line3d.texturePathAt",
    "/runtime/Line3d.texturePathAt",
    "Return the 3d line's active texture path at a time.",
    Object3dTimeRequest,
    StringResult
);
runtime_op!(
    line3d_additive_at,
    "Line3d",
    "Line3d.additiveAt",
    "/runtime/Line3d.additiveAt",
    "Return whether the 3d line is additive at a time.",
    Object3dTimeRequest,
    BoolResult
);
runtime_op!(
    line3d_dof_at,
    "Line3d",
    "Line3d.dofAt",
    "/runtime/Line3d.dofAt",
    "Return the 3d line's depth-of-field fallback information at a time.",
    Object3dTimeRequest,
    DOFSpriteInfo
);
runtime_op!(
    line3d_lod_at,
    "Line3d",
    "Line3d.lodAt",
    "/runtime/Line3d.lodAt",
    "Return the 3d line's level-of-detail fallback information at a time.",
    Object3dTimeRequest,
    LODSpriteInfo
);
runtime_op!(
    line3d_position_at,
    "Line3d",
    "Line3d.positionAt",
    "/runtime/Line3d.positionAt",
    "Sample the 3d line's local position at a time.",
    Object3dTimeRequest,
    Vector3Result
);
runtime_op!(
    line3d_scale_at,
    "Line3d",
    "Line3d.scaleAt",
    "/runtime/Line3d.scaleAt",
    "Sample the 3d line's local scale at a time.",
    Object3dTimeRequest,
    Vector3Result
);
runtime_op!(
    line3d_rotation_at,
    "Line3d",
    "Line3d.rotationAt",
    "/runtime/Line3d.rotationAt",
    "Sample the 3d line's local rotation at a time.",
    Object3dTimeRequest,
    Vector3Result
);
runtime_op!(
    line3d_anchor_at,
    "Line3d",
    "Line3d.anchorAt",
    "/runtime/Line3d.anchorAt",
    "Sample the 3d line's local anchor at a time.",
    Object3dTimeRequest,
    Vector3Result
);
runtime_op!(
    line3d_color_at,
    "Line3d",
    "Line3d.colorAt",
    "/runtime/Line3d.colorAt",
    "Sample the 3d line's color at a time.",
    Object3dTimeRequest,
    ColorResult
);
runtime_op!(
    line3d_opacity_at,
    "Line3d",
    "Line3d.opacityAt",
    "/runtime/Line3d.opacityAt",
    "Sample the 3d line's opacity at a time.",
    Object3dTimeRequest,
    ScalarResult
);
runtime_op!(
    triangle2d_state_at,
    "Triangle2d",
    "Triangle2d.stateAt",
    "/runtime/Triangle2d.stateAt",
    "Sample the 2d triangle's full sprite and triangle state at a time.",
    Object2dStateRequest,
    Triangle2dState
);
runtime_op!(
    triangle2d_info,
    "Triangle2d",
    "Triangle2d.info",
    "/runtime/Triangle2d.info",
    "Return the 2d triangle's identity, sprite, points and bitmap-size information.",
    Object2dRequest,
    Triangle2dInfo
);
runtime_op!(
    triangle2d_configure,
    "Triangle2d",
    "Triangle2d.configure",
    "/runtime/Triangle2d.configure",
    "Set the 2d triangle's static configuration (name, layer, export flags, texture and geometry) and return its information. Animated state (position, scale, rotation, opacity, color, flips, additive) is not configurable here: use the command operations.",
    Triangle2dConfigureRequest,
    Triangle2dInfo
);
runtime_op!(
    triangle2d_points_at,
    "Triangle2d",
    "Triangle2d.pointsAt",
    "/runtime/Triangle2d.pointsAt",
    "Sample the 2d triangle's points at a time.",
    Object2dTimeRequest,
    PointListResult
);
runtime_op!(
    triangle2d_texture_path_at,
    "Triangle2d",
    "Triangle2d.texturePathAt",
    "/runtime/Triangle2d.texturePathAt",
    "Return the 2d triangle's active texture path at a time.",
    Object2dTimeRequest,
    StringResult
);
runtime_op!(
    triangle2d_additive_at,
    "Triangle2d",
    "Triangle2d.additiveAt",
    "/runtime/Triangle2d.additiveAt",
    "Return whether the 2d triangle is additive at a time.",
    Object2dTimeRequest,
    BoolResult
);
runtime_op!(
    triangle2d_dof_at,
    "Triangle2d",
    "Triangle2d.dofAt",
    "/runtime/Triangle2d.dofAt",
    "Return the 2d triangle's depth-of-field fallback information at a time.",
    Object2dTimeRequest,
    DOFSpriteInfo
);
runtime_op!(
    triangle2d_lod_at,
    "Triangle2d",
    "Triangle2d.lodAt",
    "/runtime/Triangle2d.lodAt",
    "Return the 2d triangle's level-of-detail fallback information at a time.",
    Object2dTimeRequest,
    LODSpriteInfo
);
runtime_op!(
    triangle2d_position_at,
    "Triangle2d",
    "Triangle2d.positionAt",
    "/runtime/Triangle2d.positionAt",
    "Sample the 2d triangle's local position at a time.",
    Object2dTimeRequest,
    Vector2Result
);
runtime_op!(
    triangle2d_scale_at,
    "Triangle2d",
    "Triangle2d.scaleAt",
    "/runtime/Triangle2d.scaleAt",
    "Sample the 2d triangle's local scale at a time.",
    Object2dTimeRequest,
    Vector2Result
);
runtime_op!(
    triangle2d_rotation_at,
    "Triangle2d",
    "Triangle2d.rotationAt",
    "/runtime/Triangle2d.rotationAt",
    "Sample the 2d triangle's local rotation at a time.",
    Object2dTimeRequest,
    ScalarResult
);
runtime_op!(
    triangle2d_anchor_at,
    "Triangle2d",
    "Triangle2d.anchorAt",
    "/runtime/Triangle2d.anchorAt",
    "Sample the 2d triangle's local anchor at a time.",
    Object2dTimeRequest,
    Vector2Result
);
runtime_op!(
    triangle2d_color_at,
    "Triangle2d",
    "Triangle2d.colorAt",
    "/runtime/Triangle2d.colorAt",
    "Sample the 2d triangle's color at a time.",
    Object2dTimeRequest,
    ColorResult
);
runtime_op!(
    triangle2d_opacity_at,
    "Triangle2d",
    "Triangle2d.opacityAt",
    "/runtime/Triangle2d.opacityAt",
    "Sample the 2d triangle's opacity at a time.",
    Object2dTimeRequest,
    ScalarResult
);
runtime_op!(
    triangle3d_state_at,
    "Triangle3d",
    "Triangle3d.stateAt",
    "/runtime/Triangle3d.stateAt",
    "Sample the 3d triangle's full sprite and triangle state at a time.",
    Object3dStateRequest,
    Triangle3dState
);
runtime_op!(
    triangle3d_info,
    "Triangle3d",
    "Triangle3d.info",
    "/runtime/Triangle3d.info",
    "Return the 3d triangle's identity, sprite, points and bitmap-size information.",
    Object3dRequest,
    Triangle3dInfo
);
runtime_op!(
    triangle3d_configure,
    "Triangle3d",
    "Triangle3d.configure",
    "/runtime/Triangle3d.configure",
    "Set the 3d triangle's static configuration (name, layer, export flags, texture and geometry) and return its information. Animated state (position, scale, rotation, opacity, color, flips, additive) is not configurable here: use the command operations.",
    Triangle3dConfigureRequest,
    Triangle3dInfo
);
runtime_op!(
    triangle3d_points_at,
    "Triangle3d",
    "Triangle3d.pointsAt",
    "/runtime/Triangle3d.pointsAt",
    "Sample the 3d triangle's points at a time.",
    Object3dTimeRequest,
    PointListResult
);
runtime_op!(
    triangle3d_texture_path_at,
    "Triangle3d",
    "Triangle3d.texturePathAt",
    "/runtime/Triangle3d.texturePathAt",
    "Return the 3d triangle's active texture path at a time.",
    Object3dTimeRequest,
    StringResult
);
runtime_op!(
    triangle3d_additive_at,
    "Triangle3d",
    "Triangle3d.additiveAt",
    "/runtime/Triangle3d.additiveAt",
    "Return whether the 3d triangle is additive at a time.",
    Object3dTimeRequest,
    BoolResult
);
runtime_op!(
    triangle3d_dof_at,
    "Triangle3d",
    "Triangle3d.dofAt",
    "/runtime/Triangle3d.dofAt",
    "Return the 3d triangle's depth-of-field fallback information at a time.",
    Object3dTimeRequest,
    DOFSpriteInfo
);
runtime_op!(
    triangle3d_lod_at,
    "Triangle3d",
    "Triangle3d.lodAt",
    "/runtime/Triangle3d.lodAt",
    "Return the 3d triangle's level-of-detail fallback information at a time.",
    Object3dTimeRequest,
    LODSpriteInfo
);
runtime_op!(
    triangle3d_position_at,
    "Triangle3d",
    "Triangle3d.positionAt",
    "/runtime/Triangle3d.positionAt",
    "Sample the 3d triangle's local position at a time.",
    Object3dTimeRequest,
    Vector3Result
);
runtime_op!(
    triangle3d_scale_at,
    "Triangle3d",
    "Triangle3d.scaleAt",
    "/runtime/Triangle3d.scaleAt",
    "Sample the 3d triangle's local scale at a time.",
    Object3dTimeRequest,
    Vector3Result
);
runtime_op!(
    triangle3d_rotation_at,
    "Triangle3d",
    "Triangle3d.rotationAt",
    "/runtime/Triangle3d.rotationAt",
    "Sample the 3d triangle's local rotation at a time.",
    Object3dTimeRequest,
    Vector3Result
);
runtime_op!(
    triangle3d_anchor_at,
    "Triangle3d",
    "Triangle3d.anchorAt",
    "/runtime/Triangle3d.anchorAt",
    "Sample the 3d triangle's local anchor at a time.",
    Object3dTimeRequest,
    Vector3Result
);
runtime_op!(
    triangle3d_color_at,
    "Triangle3d",
    "Triangle3d.colorAt",
    "/runtime/Triangle3d.colorAt",
    "Sample the 3d triangle's color at a time.",
    Object3dTimeRequest,
    ColorResult
);
runtime_op!(
    triangle3d_opacity_at,
    "Triangle3d",
    "Triangle3d.opacityAt",
    "/runtime/Triangle3d.opacityAt",
    "Sample the 3d triangle's opacity at a time.",
    Object3dTimeRequest,
    ScalarResult
);
runtime_op!(
    mesh2d_state_at,
    "Mesh2d",
    "Mesh2d.stateAt",
    "/runtime/Mesh2d.stateAt",
    "Sample the 2d mesh's full sprite and mesh state at a time.",
    Object2dStateRequest,
    Mesh2dState
);
runtime_op!(
    mesh2d_info,
    "Mesh2d",
    "Mesh2d.info",
    "/runtime/Mesh2d.info",
    "Return the 2d mesh's identity, transform and geometry information.",
    Object2dRequest,
    Mesh2dInfo
);
runtime_op!(
    mesh2d_configure,
    "Mesh2d",
    "Mesh2d.configure",
    "/runtime/Mesh2d.configure",
    "Set the 2d mesh's static configuration (name, layer, export flags, texture and geometry) and return its information. Animated state (position, scale, rotation, opacity, color, flips, additive) is not configurable here: use the command operations.",
    Mesh2dConfigureRequest,
    Mesh2dInfo
);
runtime_op!(
    mesh2d_rotation_flip,
    "Mesh2d",
    "Mesh2d.rotationFlip",
    "/runtime/Mesh2d.rotationFlip",
    "Flip the rotation of a 2d mesh state.",
    Mesh2dRotationFlipRequest,
    Object2dState
);
runtime_op!(
    mesh2d_vertices_at,
    "Mesh2d",
    "Mesh2d.verticesAt",
    "/runtime/Mesh2d.verticesAt",
    "Sample the 2d mesh's vertices at a time.",
    Object2dTimeRequest,
    PointListResult
);
runtime_op!(
    mesh2d_points_at,
    "Mesh2d",
    "Mesh2d.pointsAt",
    "/runtime/Mesh2d.pointsAt",
    "Sample the 2d mesh's points at a time.",
    Object2dTimeRequest,
    PointListResult
);
runtime_op!(
    mesh2d_faces_at,
    "Mesh2d",
    "Mesh2d.facesAt",
    "/runtime/Mesh2d.facesAt",
    "Return the 2d mesh's faces at a time.",
    Object2dTimeRequest,
    MeshFacesResult
);
runtime_op!(
    mesh2d_materials_at,
    "Mesh2d",
    "Mesh2d.materialsAt",
    "/runtime/Mesh2d.materialsAt",
    "Return the 2d mesh's material map at a time.",
    Object2dTimeRequest,
    MeshMaterialsResult
);
runtime_op!(
    mesh2d_texture_path_at,
    "Mesh2d",
    "Mesh2d.texturePathAt",
    "/runtime/Mesh2d.texturePathAt",
    "Return the 2d mesh's active texture path at a time.",
    Object2dTimeRequest,
    StringResult
);
runtime_op!(
    mesh2d_additive_at,
    "Mesh2d",
    "Mesh2d.additiveAt",
    "/runtime/Mesh2d.additiveAt",
    "Return whether the 2d mesh is additive at a time.",
    Object2dTimeRequest,
    BoolResult
);
runtime_op!(
    mesh2d_dof_at,
    "Mesh2d",
    "Mesh2d.dofAt",
    "/runtime/Mesh2d.dofAt",
    "Return the 2d mesh's depth-of-field fallback information at a time.",
    Object2dTimeRequest,
    DOFSpriteInfo
);
runtime_op!(
    mesh2d_lod_at,
    "Mesh2d",
    "Mesh2d.lodAt",
    "/runtime/Mesh2d.lodAt",
    "Return the 2d mesh's level-of-detail fallback information at a time.",
    Object2dTimeRequest,
    LODSpriteInfo
);
runtime_op!(
    mesh2d_position_at,
    "Mesh2d",
    "Mesh2d.positionAt",
    "/runtime/Mesh2d.positionAt",
    "Sample the 2d mesh's local position at a time.",
    Object2dTimeRequest,
    Vector2Result
);
runtime_op!(
    mesh2d_scale_at,
    "Mesh2d",
    "Mesh2d.scaleAt",
    "/runtime/Mesh2d.scaleAt",
    "Sample the 2d mesh's local scale at a time.",
    Object2dTimeRequest,
    Vector2Result
);
runtime_op!(
    mesh2d_rotation_at,
    "Mesh2d",
    "Mesh2d.rotationAt",
    "/runtime/Mesh2d.rotationAt",
    "Sample the 2d mesh's local rotation at a time.",
    Object2dTimeRequest,
    ScalarResult
);
runtime_op!(
    mesh2d_anchor_at,
    "Mesh2d",
    "Mesh2d.anchorAt",
    "/runtime/Mesh2d.anchorAt",
    "Sample the 2d mesh's local anchor at a time.",
    Object2dTimeRequest,
    Vector2Result
);
runtime_op!(
    mesh2d_color_at,
    "Mesh2d",
    "Mesh2d.colorAt",
    "/runtime/Mesh2d.colorAt",
    "Sample the 2d mesh's color at a time.",
    Object2dTimeRequest,
    ColorResult
);
runtime_op!(
    mesh2d_opacity_at,
    "Mesh2d",
    "Mesh2d.opacityAt",
    "/runtime/Mesh2d.opacityAt",
    "Sample the 2d mesh's opacity at a time.",
    Object2dTimeRequest,
    ScalarResult
);
runtime_op!(
    mesh3d_state_at,
    "Mesh3d",
    "Mesh3d.stateAt",
    "/runtime/Mesh3d.stateAt",
    "Sample the 3d mesh's full sprite and mesh state at a time.",
    Object3dStateRequest,
    Mesh3dState
);
runtime_op!(
    mesh3d_info,
    "Mesh3d",
    "Mesh3d.info",
    "/runtime/Mesh3d.info",
    "Return the 3d mesh's identity, transform and geometry information.",
    Object3dRequest,
    Mesh3dInfo
);
runtime_op!(
    mesh3d_configure,
    "Mesh3d",
    "Mesh3d.configure",
    "/runtime/Mesh3d.configure",
    "Set the 3d mesh's static configuration (name, layer, export flags, texture and geometry) and return its information. Animated state (position, scale, rotation, opacity, color, flips, additive) is not configurable here: use the command operations.",
    Mesh3dConfigureRequest,
    Mesh3dInfo
);
runtime_op!(
    mesh3d_rotation_flip,
    "Mesh3d",
    "Mesh3d.rotationFlip",
    "/runtime/Mesh3d.rotationFlip",
    "Flip the rotation of a 3d mesh state.",
    Mesh3dRotationFlipRequest,
    Object3dState
);
runtime_op!(
    mesh3d_vertices_at,
    "Mesh3d",
    "Mesh3d.verticesAt",
    "/runtime/Mesh3d.verticesAt",
    "Sample the 3d mesh's vertices at a time.",
    Object3dTimeRequest,
    Vector3ListResult
);
runtime_op!(
    mesh3d_points_at,
    "Mesh3d",
    "Mesh3d.pointsAt",
    "/runtime/Mesh3d.pointsAt",
    "Sample the 3d mesh's points at a time.",
    Object3dTimeRequest,
    PointListResult
);
runtime_op!(
    mesh3d_faces_at,
    "Mesh3d",
    "Mesh3d.facesAt",
    "/runtime/Mesh3d.facesAt",
    "Return the 3d mesh's faces at a time.",
    Object3dTimeRequest,
    MeshFacesResult
);
runtime_op!(
    mesh3d_materials_at,
    "Mesh3d",
    "Mesh3d.materialsAt",
    "/runtime/Mesh3d.materialsAt",
    "Return the 3d mesh's material map at a time.",
    Object3dTimeRequest,
    MeshMaterialsResult
);
runtime_op!(
    mesh3d_texture_path_at,
    "Mesh3d",
    "Mesh3d.texturePathAt",
    "/runtime/Mesh3d.texturePathAt",
    "Return the 3d mesh's active texture path at a time.",
    Object3dTimeRequest,
    StringResult
);
runtime_op!(
    mesh3d_additive_at,
    "Mesh3d",
    "Mesh3d.additiveAt",
    "/runtime/Mesh3d.additiveAt",
    "Return whether the 3d mesh is additive at a time.",
    Object3dTimeRequest,
    BoolResult
);
runtime_op!(
    mesh3d_dof_at,
    "Mesh3d",
    "Mesh3d.dofAt",
    "/runtime/Mesh3d.dofAt",
    "Return the 3d mesh's depth-of-field fallback information at a time.",
    Object3dTimeRequest,
    DOFSpriteInfo
);
runtime_op!(
    mesh3d_lod_at,
    "Mesh3d",
    "Mesh3d.lodAt",
    "/runtime/Mesh3d.lodAt",
    "Return the 3d mesh's level-of-detail fallback information at a time.",
    Object3dTimeRequest,
    LODSpriteInfo
);
runtime_op!(
    mesh3d_position_at,
    "Mesh3d",
    "Mesh3d.positionAt",
    "/runtime/Mesh3d.positionAt",
    "Sample the 3d mesh's local position at a time.",
    Object3dTimeRequest,
    Vector3Result
);
runtime_op!(
    mesh3d_scale_at,
    "Mesh3d",
    "Mesh3d.scaleAt",
    "/runtime/Mesh3d.scaleAt",
    "Sample the 3d mesh's local scale at a time.",
    Object3dTimeRequest,
    Vector3Result
);
runtime_op!(
    mesh3d_rotation_at,
    "Mesh3d",
    "Mesh3d.rotationAt",
    "/runtime/Mesh3d.rotationAt",
    "Sample the 3d mesh's local rotation at a time.",
    Object3dTimeRequest,
    Vector3Result
);
runtime_op!(
    mesh3d_anchor_at,
    "Mesh3d",
    "Mesh3d.anchorAt",
    "/runtime/Mesh3d.anchorAt",
    "Sample the 3d mesh's local anchor at a time.",
    Object3dTimeRequest,
    Vector3Result
);
runtime_op!(
    mesh3d_color_at,
    "Mesh3d",
    "Mesh3d.colorAt",
    "/runtime/Mesh3d.colorAt",
    "Sample the 3d mesh's color at a time.",
    Object3dTimeRequest,
    ColorResult
);
runtime_op!(
    mesh3d_opacity_at,
    "Mesh3d",
    "Mesh3d.opacityAt",
    "/runtime/Mesh3d.opacityAt",
    "Sample the 3d mesh's opacity at a time.",
    Object3dTimeRequest,
    ScalarResult
);
runtime_op!(
    camera2d_info,
    "Camera2d",
    "Camera2d.info",
    "/runtime/Camera2d.info",
    "Return the 2d camera's identity, transform and projection information.",
    Camera2dRequest,
    Camera2dInfo
);
runtime_op!(
    camera2d_configure,
    "Camera2d",
    "Camera2d.configure",
    "/runtime/Camera2d.configure",
    "Set the 2d camera's static configuration (name, layer, export flags) and return its information. Animated state (position, scale, rotation, opacity, color, flips, additive) is not configurable here: use the command operations.",
    Camera2dConfigureRequest,
    Camera2dInfo
);
runtime_op!(
    camera2d_position_at,
    "Camera2d",
    "Camera2d.positionAt",
    "/runtime/Camera2d.positionAt",
    "Sample the 2d camera's position at a time.",
    Camera2dTimeRequest,
    Vector2Result
);
runtime_op!(
    camera2d_rotation_at,
    "Camera2d",
    "Camera2d.rotationAt",
    "/runtime/Camera2d.rotationAt",
    "Sample the 2d camera's rotation at a time.",
    Camera2dTimeRequest,
    ScalarResult
);
runtime_op!(
    camera2d_anchor_at,
    "Camera2d",
    "Camera2d.anchorAt",
    "/runtime/Camera2d.anchorAt",
    "Sample the 2d camera's anchor at a time.",
    Camera2dTimeRequest,
    Vector2Result
);
runtime_op!(
    camera2d_opacity_at,
    "Camera2d",
    "Camera2d.opacityAt",
    "/runtime/Camera2d.opacityAt",
    "Sample the 2d camera's opacity at a time.",
    Camera2dTimeRequest,
    ScalarResult
);
runtime_op!(
    camera2d_color_at,
    "Camera2d",
    "Camera2d.colorAt",
    "/runtime/Camera2d.colorAt",
    "Sample the 2d camera's color at a time.",
    Camera2dTimeRequest,
    ColorResult
);
runtime_op!(
    camera2d_world_position_at,
    "Camera2d",
    "Camera2d.worldPositionAt",
    "/runtime/Camera2d.worldPositionAt",
    "Sample the 2d camera's world position at a time.",
    Camera2dTimeRequest,
    Vector2Result
);
runtime_op!(
    camera2d_world_rotation_at,
    "Camera2d",
    "Camera2d.worldRotationAt",
    "/runtime/Camera2d.worldRotationAt",
    "Sample the 2d camera's world rotation at a time.",
    Camera2dTimeRequest,
    ScalarResult
);
runtime_op!(
    camera2d_zoom_at,
    "Camera2d",
    "Camera2d.zoomAt",
    "/runtime/Camera2d.zoomAt",
    "Sample the 2d camera's zoom at a time.",
    Camera2dTimeRequest,
    Vector2Result
);
runtime_op!(
    camera3d_info,
    "Camera3d",
    "Camera3d.info",
    "/runtime/Camera3d.info",
    "Return the 3d camera's identity, transform and projection information.",
    Camera3dRequest,
    Camera3dInfo
);
runtime_op!(
    camera3d_configure,
    "Camera3d",
    "Camera3d.configure",
    "/runtime/Camera3d.configure",
    "Set the 3d camera's static configuration (name, layer, export flags) and return its information. Animated state (position, scale, rotation, opacity, color, flips, additive) is not configurable here: use the command operations.",
    Camera3dConfigureRequest,
    Camera3dInfo
);
runtime_op!(
    camera3d_position_at,
    "Camera3d",
    "Camera3d.positionAt",
    "/runtime/Camera3d.positionAt",
    "Sample the 3d camera's position at a time.",
    Camera3dTimeRequest,
    Vector3Result
);
runtime_op!(
    camera3d_rotation_at,
    "Camera3d",
    "Camera3d.rotationAt",
    "/runtime/Camera3d.rotationAt",
    "Sample the 3d camera's rotation at a time.",
    Camera3dTimeRequest,
    Vector3Result
);
runtime_op!(
    camera3d_anchor_at,
    "Camera3d",
    "Camera3d.anchorAt",
    "/runtime/Camera3d.anchorAt",
    "Sample the 3d camera's anchor at a time.",
    Camera3dTimeRequest,
    Vector3Result
);
runtime_op!(
    camera3d_opacity_at,
    "Camera3d",
    "Camera3d.opacityAt",
    "/runtime/Camera3d.opacityAt",
    "Sample the 3d camera's opacity at a time.",
    Camera3dTimeRequest,
    ScalarResult
);
runtime_op!(
    camera3d_color_at,
    "Camera3d",
    "Camera3d.colorAt",
    "/runtime/Camera3d.colorAt",
    "Sample the 3d camera's color at a time.",
    Camera3dTimeRequest,
    ColorResult
);
runtime_op!(
    camera3d_world_position_at,
    "Camera3d",
    "Camera3d.worldPositionAt",
    "/runtime/Camera3d.worldPositionAt",
    "Sample the 3d camera's world position at a time.",
    Camera3dTimeRequest,
    Vector3Result
);
runtime_op!(
    camera3d_world_rotation_at,
    "Camera3d",
    "Camera3d.worldRotationAt",
    "/runtime/Camera3d.worldRotationAt",
    "Sample the 3d camera's world rotation at a time.",
    Camera3dTimeRequest,
    Vector3Result
);
runtime_op!(
    camera3d_z_depth_at,
    "Camera3d",
    "Camera3d.zDepthAt",
    "/runtime/Camera3d.zDepthAt",
    "Sample the 3d camera's depth at a time.",
    Camera3dTimeRequest,
    ScalarResult
);
runtime_op!(
    scene2d_info,
    "Scene2d",
    "Scene2d.info",
    "/runtime/Scene2d.info",
    "Return the 2d scene's identity, root, timeline and bake information.",
    Scene2dRequest,
    Scene2dInfo
);
runtime_op!(
    scene2d_state_at,
    "Scene2d",
    "Scene2d.stateAt",
    "/runtime/Scene2d.stateAt",
    "Sample the 2d scene's state at a time.",
    Scene2dStateRequest,
    Scene2dState
);
runtime_op!(
    scene2d_configure,
    "Scene2d",
    "Scene2d.configure",
    "/runtime/Scene2d.configure",
    "Set the 2d scene's static configuration (name, layer, export flags) and return its information. Animated state (position, scale, rotation, opacity, color, flips, additive) is not configurable here: use the command operations.",
    Scene2dConfigureRequest,
    Scene2dInfo
);
runtime_op!(
    scene2d_create_camera2d,
    "Scene2d",
    "Scene2d.createCamera2d",
    "/runtime/Scene2d.createCamera2d",
    "Create a 2D camera value for the 2d scene.",
    SceneCameraCreateRequest,
    Camera2d
);
runtime_op!(
    scene2d_create_camera3d,
    "Scene2d",
    "Scene2d.createCamera3d",
    "/runtime/Scene2d.createCamera3d",
    "Create a 3D camera value for the 2d scene.",
    SceneCamera3dCreateRequest,
    Camera3d
);
runtime_op!(
    scene2d_get_camera,
    "Scene2d",
    "Scene2d.getCamera",
    "/runtime/Scene2d.getCamera",
    "Find a camera attached to the 2d scene by index or name.",
    SceneCameraLookupRequest,
    SceneCameraValue
);
runtime_op!(
    scene2d_get_camera2d,
    "Scene2d",
    "Scene2d.getCamera2d",
    "/runtime/Scene2d.getCamera2d",
    "Find a 2D camera attached to the 2d scene by index or name.",
    SceneCameraLookupRequest,
    Camera2d
);
runtime_op!(
    scene2d_get_camera3d,
    "Scene2d",
    "Scene2d.getCamera3d",
    "/runtime/Scene2d.getCamera3d",
    "Find a 3D camera attached to the 2d scene by index or name.",
    SceneCameraLookupRequest,
    Camera3d
);
runtime_op!(
    scene2d_create_node,
    "Scene2d",
    "Scene2d.createNode",
    "/runtime/Scene2d.createNode",
    "Create a group node in the 2d scene.",
    Node2dCreateRequest,
    Node2d
);
runtime_op!(
    scene2d_get_node,
    "Scene2d",
    "Scene2d.getNode",
    "/runtime/Scene2d.getNode",
    "Find a node in the 2d scene by index or name.",
    RuntimeObjectLookupRequest,
    Node2d
);
runtime_op!(
    scene2d_position_at,
    "Scene2d",
    "Scene2d.positionAt",
    "/runtime/Scene2d.positionAt",
    "Sample the 2d scene's position at a time.",
    Scene2dStateRequest,
    Vector2Result
);
runtime_op!(
    scene2d_scale_at,
    "Scene2d",
    "Scene2d.scaleAt",
    "/runtime/Scene2d.scaleAt",
    "Sample the 2d scene's scale at a time.",
    Scene2dStateRequest,
    Vector2Result
);
runtime_op!(
    scene2d_rotation_at,
    "Scene2d",
    "Scene2d.rotationAt",
    "/runtime/Scene2d.rotationAt",
    "Sample the 2d scene's rotation at a time.",
    Scene2dStateRequest,
    ScalarResult
);
runtime_op!(
    scene2d_opacity_at,
    "Scene2d",
    "Scene2d.opacityAt",
    "/runtime/Scene2d.opacityAt",
    "Sample the 2d scene's opacity at a time.",
    Scene2dStateRequest,
    ScalarResult
);
runtime_op!(
    scene2d_color_at,
    "Scene2d",
    "Scene2d.colorAt",
    "/runtime/Scene2d.colorAt",
    "Sample the 2d scene's color at a time.",
    Scene2dStateRequest,
    ColorResult
);
runtime_op!(
    scene2d_world_position_at,
    "Scene2d",
    "Scene2d.worldPositionAt",
    "/runtime/Scene2d.worldPositionAt",
    "Sample the 2d scene's world position at a time.",
    Scene2dStateRequest,
    Vector2Result
);
runtime_op!(
    scene2d_world_scale_at,
    "Scene2d",
    "Scene2d.worldScaleAt",
    "/runtime/Scene2d.worldScaleAt",
    "Sample the 2d scene's world scale at a time.",
    Scene2dStateRequest,
    Vector2Result
);
runtime_op!(
    scene2d_world_rotation_at,
    "Scene2d",
    "Scene2d.worldRotationAt",
    "/runtime/Scene2d.worldRotationAt",
    "Sample the 2d scene's world rotation at a time.",
    Scene2dStateRequest,
    ScalarResult
);
runtime_op!(
    scene2d_world_opacity_at,
    "Scene2d",
    "Scene2d.worldOpacityAt",
    "/runtime/Scene2d.worldOpacityAt",
    "Sample the 2d scene's world opacity at a time.",
    Scene2dStateRequest,
    ScalarResult
);
runtime_op!(
    scene2d_world_color_at,
    "Scene2d",
    "Scene2d.worldColorAt",
    "/runtime/Scene2d.worldColorAt",
    "Sample the 2d scene's world color at a time.",
    Scene2dStateRequest,
    ColorResult
);
runtime_op!(
    scene3d_info,
    "Scene3d",
    "Scene3d.info",
    "/runtime/Scene3d.info",
    "Return the 3d scene's identity, root, timeline and bake information.",
    Scene3dRequest,
    Scene3dInfo
);
runtime_op!(
    scene3d_state_at,
    "Scene3d",
    "Scene3d.stateAt",
    "/runtime/Scene3d.stateAt",
    "Sample the 3d scene's state at a time.",
    Scene3dStateRequest,
    Scene3dState
);
runtime_op!(
    scene3d_configure,
    "Scene3d",
    "Scene3d.configure",
    "/runtime/Scene3d.configure",
    "Set the 3d scene's static configuration (name, layer, export flags) and return its information. Animated state (position, scale, rotation, opacity, color, flips, additive) is not configurable here: use the command operations.",
    Scene3dConfigureRequest,
    Scene3dInfo
);
runtime_op!(
    scene3d_create_camera2d,
    "Scene3d",
    "Scene3d.createCamera2d",
    "/runtime/Scene3d.createCamera2d",
    "Create a 2D camera value for the 3d scene.",
    SceneCameraCreateRequest,
    Camera2d
);
runtime_op!(
    scene3d_create_camera3d,
    "Scene3d",
    "Scene3d.createCamera3d",
    "/runtime/Scene3d.createCamera3d",
    "Create a 3D camera value for the 3d scene.",
    SceneCamera3dCreateRequest,
    Camera3d
);
runtime_op!(
    scene3d_get_camera,
    "Scene3d",
    "Scene3d.getCamera",
    "/runtime/Scene3d.getCamera",
    "Find a camera attached to the 3d scene by index or name.",
    SceneCameraLookupRequest,
    SceneCameraValue
);
runtime_op!(
    scene3d_get_camera2d,
    "Scene3d",
    "Scene3d.getCamera2d",
    "/runtime/Scene3d.getCamera2d",
    "Find a 2D camera attached to the 3d scene by index or name.",
    SceneCameraLookupRequest,
    Camera2d
);
runtime_op!(
    scene3d_get_camera3d,
    "Scene3d",
    "Scene3d.getCamera3d",
    "/runtime/Scene3d.getCamera3d",
    "Find a 3D camera attached to the 3d scene by index or name.",
    SceneCameraLookupRequest,
    Camera3d
);
runtime_op!(
    scene3d_create_node,
    "Scene3d",
    "Scene3d.createNode",
    "/runtime/Scene3d.createNode",
    "Create a group node in the 3d scene.",
    Node3dCreateRequest,
    Node3d
);
runtime_op!(
    scene3d_get_node,
    "Scene3d",
    "Scene3d.getNode",
    "/runtime/Scene3d.getNode",
    "Find a node in the 3d scene by index or name.",
    RuntimeObjectLookupRequest,
    Node3d
);
runtime_op!(
    scene3d_position_at,
    "Scene3d",
    "Scene3d.positionAt",
    "/runtime/Scene3d.positionAt",
    "Sample the 3d scene's position at a time.",
    Scene3dStateRequest,
    Vector3Result
);
runtime_op!(
    scene3d_scale_at,
    "Scene3d",
    "Scene3d.scaleAt",
    "/runtime/Scene3d.scaleAt",
    "Sample the 3d scene's scale at a time.",
    Scene3dStateRequest,
    Vector3Result
);
runtime_op!(
    scene3d_rotation_at,
    "Scene3d",
    "Scene3d.rotationAt",
    "/runtime/Scene3d.rotationAt",
    "Sample the 3d scene's rotation at a time.",
    Scene3dStateRequest,
    Vector3Result
);
runtime_op!(
    scene3d_opacity_at,
    "Scene3d",
    "Scene3d.opacityAt",
    "/runtime/Scene3d.opacityAt",
    "Sample the 3d scene's opacity at a time.",
    Scene3dStateRequest,
    ScalarResult
);
runtime_op!(
    scene3d_color_at,
    "Scene3d",
    "Scene3d.colorAt",
    "/runtime/Scene3d.colorAt",
    "Sample the 3d scene's color at a time.",
    Scene3dStateRequest,
    ColorResult
);
runtime_op!(
    scene3d_world_position_at,
    "Scene3d",
    "Scene3d.worldPositionAt",
    "/runtime/Scene3d.worldPositionAt",
    "Sample the 3d scene's world position at a time.",
    Scene3dStateRequest,
    Vector3Result
);
runtime_op!(
    scene3d_world_scale_at,
    "Scene3d",
    "Scene3d.worldScaleAt",
    "/runtime/Scene3d.worldScaleAt",
    "Sample the 3d scene's world scale at a time.",
    Scene3dStateRequest,
    Vector3Result
);
runtime_op!(
    scene3d_world_rotation_at,
    "Scene3d",
    "Scene3d.worldRotationAt",
    "/runtime/Scene3d.worldRotationAt",
    "Sample the 3d scene's world rotation at a time.",
    Scene3dStateRequest,
    Vector3Result
);
runtime_op!(
    scene3d_world_opacity_at,
    "Scene3d",
    "Scene3d.worldOpacityAt",
    "/runtime/Scene3d.worldOpacityAt",
    "Sample the 3d scene's world opacity at a time.",
    Scene3dStateRequest,
    ScalarResult
);
runtime_op!(
    scene3d_world_color_at,
    "Scene3d",
    "Scene3d.worldColorAt",
    "/runtime/Scene3d.worldColorAt",
    "Sample the 3d scene's world color at a time.",
    Scene3dStateRequest,
    ColorResult
);
runtime_op!(
    generator_create_beatmap,
    "Generator",
    "Generator.createBeatmap",
    "/runtime/Generator.createBeatmap",
    "Create a beatmap value from typed fields and return the runtime Beatmap client.",
    BeatmapCreateRequest,
    Beatmap
);
runtime_op!(
    generator_create_control_point,
    "Generator",
    "Generator.createControlPoint",
    "/runtime/Generator.createControlPoint",
    "Create a control-point value from typed fields and return the runtime ControlPoint client.",
    ControlPointCreateRequest,
    ControlPoint
);
runtime_op!(
    generator_create_object2d,
    "Generator",
    "Generator.createObject2d",
    "/runtime/Generator.createObject2d",
    "Create an empty 2D object value.",
    Node2dCreateRequest,
    Object2d
);
runtime_op!(
    generator_create_object3d,
    "Generator",
    "Generator.createObject3d",
    "/runtime/Generator.createObject3d",
    "Create an empty 3D object value.",
    Node3dCreateRequest,
    Object3d
);
runtime_op!(
    generator_get_object2d,
    "Generator",
    "Generator.getObject2d",
    "/runtime/Generator.getObject2d",
    "Find a object object in the generator's 2d scene by index or name.",
    GeneratorObjectRequest,
    Object2d
);
runtime_op!(
    generator_get_object3d,
    "Generator",
    "Generator.getObject3d",
    "/runtime/Generator.getObject3d",
    "Find a object object in the generator's 3d scene by index or name.",
    GeneratorObjectRequest,
    Object3d
);
runtime_op!(
    generator_get_control_point,
    "Generator",
    "Generator.getControlPoint",
    "/runtime/Generator.getControlPoint",
    "Find a control point in the generator's active beatmap by index or name.",
    GeneratorObjectRequest,
    ControlPoint
);
runtime_op!(
    beatmap_configure,
    "Beatmap",
    "Beatmap.configure",
    "/runtime/Beatmap.configure",
    "Update the beatmap runtime value's metadata fields and return it.",
    BeatmapConfigureRequest,
    Beatmap
);
runtime_op!(
    control_point_configure,
    "ControlPoint",
    "ControlPoint.configure",
    "/runtime/ControlPoint.configure",
    "Update the control point runtime value's fields and return it.",
    ControlPointConfigureRequest,
    ControlPoint
);

runtime_op!(
    animation2d_state_at,
    "Animation2d",
    "Animation2d.stateAt",
    "/runtime/Animation2d.stateAt",
    "Sample the 2d animation sprite's state at a time.",
    Object2dStateRequest,
    Animation2dState
);
runtime_op!(
    animation2d_info,
    "Animation2d",
    "Animation2d.info",
    "/runtime/Animation2d.info",
    "Return the 2d animation sprite's identity, animation and frame information.",
    Object2dRequest,
    Animation2dInfo
);
runtime_op!(
    animation2d_configure,
    "Animation2d",
    "Animation2d.configure",
    "/runtime/Animation2d.configure",
    "Set the 2d animation sprite's static configuration (name, layer, export flags, texture) and return its information. Animated state (position, scale, rotation, opacity, color, flips, additive) is not configurable here: use the command operations.",
    Animation2dConfigureRequest,
    Animation2dInfo
);
runtime_op!(
    animation2d_frame_at,
    "Animation2d",
    "Animation2d.frameAt",
    "/runtime/Animation2d.frameAt",
    "Return the 2d animation frame active at a time.",
    Object2dTimeRequest,
    IntResult
);
runtime_op!(
    animation2d_loop_duration,
    "Animation2d",
    "Animation2d.loopDuration",
    "/runtime/Animation2d.loopDuration",
    "Return one 2d animation loop duration in milliseconds.",
    Object2dRequest,
    ScalarResult
);
runtime_op!(
    animation2d_end_time,
    "Animation2d",
    "Animation2d.endTime",
    "/runtime/Animation2d.endTime",
    "Return the effective end time of the 2d animation sprite.",
    Object2dRequest,
    ScalarResult
);
runtime_op!(
    animation2d_texture_path_at,
    "Animation2d",
    "Animation2d.texturePathAt",
    "/runtime/Animation2d.texturePathAt",
    "Return the 2d animation frame texture path active at a time.",
    Object2dTimeRequest,
    StringResult
);
runtime_op!(
    animation2d_animation_frame_at,
    "Animation2d",
    "Animation2d.animationFrameAt",
    "/runtime/Animation2d.animationFrameAt",
    "Return the 2d animation's active frame index at a time.",
    Object2dTimeRequest,
    IntResult
);
runtime_op!(
    animation2d_animation_frame_texture_path_at,
    "Animation2d",
    "Animation2d.animationFrameTexturePathAt",
    "/runtime/Animation2d.animationFrameTexturePathAt",
    "Return the 2d animation's active frame texture path at a time.",
    Object2dTimeRequest,
    OptionalStringResult
);
runtime_op!(
    animation3d_state_at,
    "Animation3d",
    "Animation3d.stateAt",
    "/runtime/Animation3d.stateAt",
    "Sample the 3d animation sprite's state at a time.",
    Object3dStateRequest,
    Animation3dState
);
runtime_op!(
    animation3d_info,
    "Animation3d",
    "Animation3d.info",
    "/runtime/Animation3d.info",
    "Return the 3d animation sprite's identity, animation and frame information.",
    Object3dRequest,
    Animation3dInfo
);
runtime_op!(
    animation3d_configure,
    "Animation3d",
    "Animation3d.configure",
    "/runtime/Animation3d.configure",
    "Set the 3d animation sprite's static configuration (name, layer, export flags, texture) and return its information. Animated state (position, scale, rotation, opacity, color, flips, additive) is not configurable here: use the command operations.",
    Animation3dConfigureRequest,
    Animation3dInfo
);
runtime_op!(
    animation3d_frame_at,
    "Animation3d",
    "Animation3d.frameAt",
    "/runtime/Animation3d.frameAt",
    "Return the 3d animation frame active at a time.",
    Object3dTimeRequest,
    IntResult
);
runtime_op!(
    animation3d_loop_duration,
    "Animation3d",
    "Animation3d.loopDuration",
    "/runtime/Animation3d.loopDuration",
    "Return one 3d animation loop duration in milliseconds.",
    Object3dRequest,
    ScalarResult
);
runtime_op!(
    animation3d_end_time,
    "Animation3d",
    "Animation3d.endTime",
    "/runtime/Animation3d.endTime",
    "Return the effective end time of the 3d animation sprite.",
    Object3dRequest,
    ScalarResult
);
runtime_op!(
    animation3d_texture_path_at,
    "Animation3d",
    "Animation3d.texturePathAt",
    "/runtime/Animation3d.texturePathAt",
    "Return the 3d animation frame texture path active at a time.",
    Object3dTimeRequest,
    StringResult
);
runtime_op!(
    animation3d_animation_frame_at,
    "Animation3d",
    "Animation3d.animationFrameAt",
    "/runtime/Animation3d.animationFrameAt",
    "Return the 3d animation's active frame index at a time.",
    Object3dTimeRequest,
    IntResult
);
runtime_op!(
    animation3d_animation_frame_texture_path_at,
    "Animation3d",
    "Animation3d.animationFrameTexturePathAt",
    "/runtime/Animation3d.animationFrameTexturePathAt",
    "Return the 3d animation's active frame texture path at a time.",
    Object3dTimeRequest,
    OptionalStringResult
);
runtime_op!(
    node2d_orientation,
    "Node2d",
    "Node2d.orientation",
    "/runtime/Node2d.orientation",
    "Append a quaternion orientation command to the 2d node.",
    Node2dOrientationRequest,
    OkResult
);
runtime_op!(
    node2d_orientation_at,
    "Node2d",
    "Node2d.orientationAt",
    "/runtime/Node2d.orientationAt",
    "Sample the 2d node's orientation quaternion at a time.",
    Object2dTimeRequest,
    Vector4Result
);
runtime_op!(
    node3d_orientation,
    "Node3d",
    "Node3d.orientation",
    "/runtime/Node3d.orientation",
    "Append a quaternion orientation command to the 3d node.",
    Node3dOrientationRequest,
    OkResult
);
runtime_op!(
    node3d_orientation_at,
    "Node3d",
    "Node3d.orientationAt",
    "/runtime/Node3d.orientationAt",
    "Sample the 3d node's orientation quaternion at a time.",
    Object3dTimeRequest,
    Vector4Result
);
runtime_op!(
    camera2d_dof_at,
    "Camera2d",
    "Camera2d.dofAt",
    "/runtime/Camera2d.dofAt",
    "Sample depth-of-field opacity and blur for a 2d camera distance.",
    Camera2dDistanceRequest,
    crate::world::WorldDofResult
);
runtime_op!(
    camera2d_lod_at,
    "Camera2d",
    "Camera2d.lodAt",
    "/runtime/Camera2d.lodAt",
    "Select the 2d camera LOD level for a distance.",
    Camera2dDistanceRequest,
    crate::world::LodSampleResult
);
runtime_op!(
    camera3d_dof_at,
    "Camera3d",
    "Camera3d.dofAt",
    "/runtime/Camera3d.dofAt",
    "Sample depth-of-field opacity and blur for a 3d camera distance.",
    Camera3dDistanceRequest,
    crate::world::WorldDofResult
);
runtime_op!(
    camera3d_lod_at,
    "Camera3d",
    "Camera3d.lodAt",
    "/runtime/Camera3d.lodAt",
    "Select the 3d camera LOD level for a distance.",
    Camera3dDistanceRequest,
    crate::world::LodSampleResult
);
runtime_op!(
    node2d_move,
    "Node2d",
    "Node2d.move",
    "/runtime/Node2d.move",
    "Append a move command to the 2d node.",
    Node2dVectorCommandRequest,
    OkResult
);
runtime_op!(
    node2d_move_x,
    "Node2d",
    "Node2d.moveX",
    "/runtime/Node2d.moveX",
    "Append a horizontal move command to the 2d node.",
    Node2dScalarCommandRequest,
    OkResult
);
runtime_op!(
    node2d_move_y,
    "Node2d",
    "Node2d.moveY",
    "/runtime/Node2d.moveY",
    "Append a vertical move command to the 2d node.",
    Node2dScalarCommandRequest,
    OkResult
);
runtime_op!(
    node2d_scale,
    "Node2d",
    "Node2d.scale",
    "/runtime/Node2d.scale",
    "Append a uniform scale command to the 2d node.",
    Node2dScalarCommandRequest,
    OkResult
);
runtime_op!(
    node2d_scale_vec,
    "Node2d",
    "Node2d.scaleVec",
    "/runtime/Node2d.scaleVec",
    "Append a per-axis scale command to the 2d node.",
    Node2dVectorCommandRequest,
    OkResult
);
runtime_op!(
    node2d_rotate,
    "Node2d",
    "Node2d.rotate",
    "/runtime/Node2d.rotate",
    "Append a rotation command to the 2d node.",
    Node2dScalarCommandRequest,
    OkResult
);
runtime_op!(
    node2d_anchor,
    "Node2d",
    "Node2d.anchor",
    "/runtime/Node2d.anchor",
    "Append an anchor command to the 2d node.",
    Node2dVectorCommandRequest,
    OkResult
);
runtime_op!(
    node2d_scale_x,
    "Node2d",
    "Node2d.scaleX",
    "/runtime/Node2d.scaleX",
    "Append an X-axis scale command to the 2d node.",
    Node2dScalarCommandRequest,
    OkResult
);
runtime_op!(
    node2d_scale_y,
    "Node2d",
    "Node2d.scaleY",
    "/runtime/Node2d.scaleY",
    "Append a Y-axis scale command to the 2d node.",
    Node2dScalarCommandRequest,
    OkResult
);
runtime_op!(
    node2d_rotate_x,
    "Node2d",
    "Node2d.rotateX",
    "/runtime/Node2d.rotateX",
    "Append an X-axis rotation command to the 2d node.",
    Node2dScalarCommandRequest,
    OkResult
);
runtime_op!(
    node2d_rotate_y,
    "Node2d",
    "Node2d.rotateY",
    "/runtime/Node2d.rotateY",
    "Append a Y-axis rotation command to the 2d node.",
    Node2dScalarCommandRequest,
    OkResult
);
runtime_op!(
    node2d_anchor_x,
    "Node2d",
    "Node2d.anchorX",
    "/runtime/Node2d.anchorX",
    "Append an X-axis anchor command to the 2d node.",
    Node2dScalarCommandRequest,
    OkResult
);
runtime_op!(
    node2d_anchor_y,
    "Node2d",
    "Node2d.anchorY",
    "/runtime/Node2d.anchorY",
    "Append a Y-axis anchor command to the 2d node.",
    Node2dScalarCommandRequest,
    OkResult
);
runtime_op!(
    node2d_parameter,
    "Node2d",
    "Node2d.parameter",
    "/runtime/Node2d.parameter",
    "Append a parameter command to the 2d node.",
    Node2dParameterCommandRequest,
    OkResult
);
runtime_op!(
    node2d_additive,
    "Node2d",
    "Node2d.additive",
    "/runtime/Node2d.additive",
    "Toggle additive blending on to the 2d node.",
    Node2dToggleCommandRequest,
    OkResult
);
runtime_op!(
    node2d_flip_h,
    "Node2d",
    "Node2d.flipH",
    "/runtime/Node2d.flipH",
    "Toggle horizontal flipping on to the 2d node.",
    Node2dToggleCommandRequest,
    OkResult
);
runtime_op!(
    node2d_flip_v,
    "Node2d",
    "Node2d.flipV",
    "/runtime/Node2d.flipV",
    "Toggle vertical flipping on to the 2d node.",
    Node2dToggleCommandRequest,
    OkResult
);
runtime_op!(
    node3d_move,
    "Node3d",
    "Node3d.move",
    "/runtime/Node3d.move",
    "Append a move command to the 3d node.",
    Node3dVectorCommandRequest,
    OkResult
);
runtime_op!(
    node3d_move_x,
    "Node3d",
    "Node3d.moveX",
    "/runtime/Node3d.moveX",
    "Append a horizontal move command to the 3d node.",
    Node3dScalarCommandRequest,
    OkResult
);
runtime_op!(
    node3d_move_y,
    "Node3d",
    "Node3d.moveY",
    "/runtime/Node3d.moveY",
    "Append a vertical move command to the 3d node.",
    Node3dScalarCommandRequest,
    OkResult
);
runtime_op!(
    node3d_move_z,
    "Node3d",
    "Node3d.moveZ",
    "/runtime/Node3d.moveZ",
    "Append a Z-axis move command to the 3d node.",
    Node3dScalarCommandRequest,
    OkResult
);
runtime_op!(
    node3d_scale,
    "Node3d",
    "Node3d.scale",
    "/runtime/Node3d.scale",
    "Append a uniform scale command to the 3d node.",
    Node3dScalarCommandRequest,
    OkResult
);
runtime_op!(
    node3d_scale_vec,
    "Node3d",
    "Node3d.scaleVec",
    "/runtime/Node3d.scaleVec",
    "Append a per-axis scale command to the 3d node.",
    Node3dVectorCommandRequest,
    OkResult
);
runtime_op!(
    node3d_scale_x,
    "Node3d",
    "Node3d.scaleX",
    "/runtime/Node3d.scaleX",
    "Append an X-axis scale command to the 3d node.",
    Node3dScalarCommandRequest,
    OkResult
);
runtime_op!(
    node3d_scale_y,
    "Node3d",
    "Node3d.scaleY",
    "/runtime/Node3d.scaleY",
    "Append a Y-axis scale command to the 3d node.",
    Node3dScalarCommandRequest,
    OkResult
);
runtime_op!(
    node3d_scale_z,
    "Node3d",
    "Node3d.scaleZ",
    "/runtime/Node3d.scaleZ",
    "Append a Z-axis scale command to the 3d node.",
    Node3dScalarCommandRequest,
    OkResult
);
runtime_op!(
    node3d_rotate,
    "Node3d",
    "Node3d.rotate",
    "/runtime/Node3d.rotate",
    "Append a rotation command to the 3d node.",
    Node3dScalarCommandRequest,
    OkResult
);
runtime_op!(
    node3d_rotate_x,
    "Node3d",
    "Node3d.rotateX",
    "/runtime/Node3d.rotateX",
    "Append an X-axis rotation command to the 3d node.",
    Node3dScalarCommandRequest,
    OkResult
);
runtime_op!(
    node3d_rotate_y,
    "Node3d",
    "Node3d.rotateY",
    "/runtime/Node3d.rotateY",
    "Append a Y-axis rotation command to the 3d node.",
    Node3dScalarCommandRequest,
    OkResult
);
runtime_op!(
    node3d_rotate_z,
    "Node3d",
    "Node3d.rotateZ",
    "/runtime/Node3d.rotateZ",
    "Append a Z-axis rotation command to the 3d node.",
    Node3dScalarCommandRequest,
    OkResult
);
runtime_op!(
    node3d_anchor,
    "Node3d",
    "Node3d.anchor",
    "/runtime/Node3d.anchor",
    "Append an anchor command to the 3d node.",
    Node3dVectorCommandRequest,
    OkResult
);
runtime_op!(
    node3d_anchor_x,
    "Node3d",
    "Node3d.anchorX",
    "/runtime/Node3d.anchorX",
    "Append an X-axis anchor command to the 3d node.",
    Node3dScalarCommandRequest,
    OkResult
);
runtime_op!(
    node3d_anchor_y,
    "Node3d",
    "Node3d.anchorY",
    "/runtime/Node3d.anchorY",
    "Append a Y-axis anchor command to the 3d node.",
    Node3dScalarCommandRequest,
    OkResult
);
runtime_op!(
    node3d_anchor_z,
    "Node3d",
    "Node3d.anchorZ",
    "/runtime/Node3d.anchorZ",
    "Append a Z-axis anchor command to the 3d node.",
    Node3dScalarCommandRequest,
    OkResult
);
runtime_op!(
    node3d_parameter,
    "Node3d",
    "Node3d.parameter",
    "/runtime/Node3d.parameter",
    "Append a parameter command to the 3d node.",
    Node3dParameterCommandRequest,
    OkResult
);
runtime_op!(
    node3d_additive,
    "Node3d",
    "Node3d.additive",
    "/runtime/Node3d.additive",
    "Toggle additive blending on to the 3d node.",
    Node3dToggleCommandRequest,
    OkResult
);
runtime_op!(
    node3d_flip_h,
    "Node3d",
    "Node3d.flipH",
    "/runtime/Node3d.flipH",
    "Toggle horizontal flipping on to the 3d node.",
    Node3dToggleCommandRequest,
    OkResult
);
runtime_op!(
    node3d_flip_v,
    "Node3d",
    "Node3d.flipV",
    "/runtime/Node3d.flipV",
    "Toggle vertical flipping on to the 3d node.",
    Node3dToggleCommandRequest,
    OkResult
);

// -- axis-specific layers and storyboard object generators ------------------

use crate::layers::*;

runtime_op!(
    layer2d_create_sprite,
    "Layer2d",
    "Layer2d.createSprite",
    "/runtime/Layer2d.createSprite",
    "Create a 2D sprite on the layer; the layer is assigned from this layer.",
    Layer2dSpriteCreateRequest,
    Object2d
);
runtime_op!(
    layer2d_create_animation,
    "Layer2d",
    "Layer2d.createAnimation",
    "/runtime/Layer2d.createAnimation",
    "Create a 2D animation on the layer; the layer is assigned from this layer.",
    Layer2dSpriteCreateRequest,
    Object2d
);
runtime_op!(
    layer2d_create_line,
    "Layer2d",
    "Layer2d.createLine",
    "/runtime/Layer2d.createLine",
    "Create a 2D line on the layer; the layer is assigned from this layer.",
    Layer2dLineCreateRequest,
    Object2d
);
runtime_op!(
    layer2d_create_triangle,
    "Layer2d",
    "Layer2d.createTriangle",
    "/runtime/Layer2d.createTriangle",
    "Create a 2D triangle on the layer; the layer is assigned from this layer.",
    Layer2dTriangleCreateRequest,
    Object2d
);
runtime_op!(
    layer2d_create_mesh,
    "Layer2d",
    "Layer2d.createMesh",
    "/runtime/Layer2d.createMesh",
    "Create a 2D mesh on the layer; the layer is assigned from this layer.",
    Layer2dMeshCreateRequest,
    Object2d
);
runtime_op!(
    layer2d_create_text,
    "Layer2d",
    "Layer2d.createText",
    "/runtime/Layer2d.createText",
    "Create a text on the layer: a 2D node at `position` holding one sprite child per letter, word, sentence, line or paragraph in reading order (`getChild(index)`), so node commands animate the whole text and child commands single units.",
    crate::text::Layer2dTextCreateRequest,
    Node2d
);
runtime_op!(
    layer2d_get_sprite,
    "Layer2d",
    "Layer2d.getSprite",
    "/runtime/Layer2d.getSprite",
    "Look up a 2D sprite created on the layer by index or name.",
    Layer2dObjectRequest,
    Object2d
);
runtime_op!(
    layer2d_get_animation,
    "Layer2d",
    "Layer2d.getAnimation",
    "/runtime/Layer2d.getAnimation",
    "Look up a 2D animation created on the layer by index or name.",
    Layer2dObjectRequest,
    Object2d
);
runtime_op!(
    layer2d_get_line,
    "Layer2d",
    "Layer2d.getLine",
    "/runtime/Layer2d.getLine",
    "Look up a 2D line created on the layer by index or name.",
    Layer2dObjectRequest,
    Object2d
);
runtime_op!(
    layer2d_get_triangle,
    "Layer2d",
    "Layer2d.getTriangle",
    "/runtime/Layer2d.getTriangle",
    "Look up a 2D triangle created on the layer by index or name.",
    Layer2dObjectRequest,
    Object2d
);
runtime_op!(
    layer2d_get_mesh,
    "Layer2d",
    "Layer2d.getMesh",
    "/runtime/Layer2d.getMesh",
    "Look up a 2D mesh created on the layer by index or name.",
    Layer2dObjectRequest,
    Object2d
);
runtime_op!(
    layer3d_create_sprite,
    "Layer3d",
    "Layer3d.createSprite",
    "/runtime/Layer3d.createSprite",
    "Create a 3D sprite on the layer; the layer is assigned from this layer.",
    Layer3dSpriteCreateRequest,
    Object3d
);
runtime_op!(
    layer3d_create_animation,
    "Layer3d",
    "Layer3d.createAnimation",
    "/runtime/Layer3d.createAnimation",
    "Create a 3D animation on the layer; the layer is assigned from this layer.",
    Layer3dSpriteCreateRequest,
    Object3d
);
runtime_op!(
    layer3d_create_line,
    "Layer3d",
    "Layer3d.createLine",
    "/runtime/Layer3d.createLine",
    "Create a 3D line on the layer; the layer is assigned from this layer.",
    Layer3dLineCreateRequest,
    Object3d
);
runtime_op!(
    layer3d_create_line_ex,
    "Layer3d",
    "Layer3d.createLineEx",
    "/runtime/Layer3d.createLineEx",
    "Create an extended 3D line with edge and cap sprites on the layer; the layer is assigned from this layer.",
    Layer3dLineExCreateRequest,
    Object3d
);
runtime_op!(
    layer3d_create_triangle,
    "Layer3d",
    "Layer3d.createTriangle",
    "/runtime/Layer3d.createTriangle",
    "Create a 3D triangle on the layer; the layer is assigned from this layer.",
    Layer3dTriangleCreateRequest,
    Object3d
);
runtime_op!(
    layer3d_create_mesh,
    "Layer3d",
    "Layer3d.createMesh",
    "/runtime/Layer3d.createMesh",
    "Create a 3D mesh on the layer; the layer is assigned from this layer.",
    Layer3dMeshCreateRequest,
    Object3d
);
runtime_op!(
    layer3d_create_text,
    "Layer3d",
    "Layer3d.createText",
    "/runtime/Layer3d.createText",
    "Create a text on the layer: a 3D node at `position` holding one sprite child per letter, word, sentence, line or paragraph in reading order on its XY plane (`getChild(index)`), so node commands animate the whole text and child commands single units.",
    crate::text::Layer3dTextCreateRequest,
    Node3d
);
runtime_op!(
    layer3d_get_sprite,
    "Layer3d",
    "Layer3d.getSprite",
    "/runtime/Layer3d.getSprite",
    "Look up a 3D sprite created on the layer by index or name.",
    Layer3dObjectRequest,
    Object3d
);
runtime_op!(
    layer3d_get_animation,
    "Layer3d",
    "Layer3d.getAnimation",
    "/runtime/Layer3d.getAnimation",
    "Look up a 3D animation created on the layer by index or name.",
    Layer3dObjectRequest,
    Object3d
);
runtime_op!(
    layer3d_get_line,
    "Layer3d",
    "Layer3d.getLine",
    "/runtime/Layer3d.getLine",
    "Look up a 3D line created on the layer by index or name.",
    Layer3dObjectRequest,
    Object3d
);
runtime_op!(
    layer3d_get_triangle,
    "Layer3d",
    "Layer3d.getTriangle",
    "/runtime/Layer3d.getTriangle",
    "Look up a 3D triangle created on the layer by index or name.",
    Layer3dObjectRequest,
    Object3d
);
runtime_op!(
    layer3d_get_mesh,
    "Layer3d",
    "Layer3d.getMesh",
    "/runtime/Layer3d.getMesh",
    "Look up a 3D mesh created on the layer by index or name.",
    Layer3dObjectRequest,
    Object3d
);
runtime_op!(
    storyboard_object_generator_get_layer2d,
    "StoryboardObjectGenerator",
    "StoryboardObjectGenerator.getLayer2d",
    "/runtime/StoryboardObjectGenerator.getLayer2d",
    "Resolve or create a storyboard layer by name or index and bind it to the 2D object model.",
    crate::request::LayerHandleRequest,
    crate::layers::Layer2d
);
runtime_op!(
    storyboard_object_generator_get_layer3d,
    "StoryboardObjectGenerator",
    "StoryboardObjectGenerator.getLayer3d",
    "/runtime/StoryboardObjectGenerator.getLayer3d",
    "Resolve or create a storyboard layer by name or index and bind it to the 3D object model.",
    crate::request::LayerHandleRequest,
    crate::layers::Layer3d
);
runtime_op!(
    storyboard_object_scene2d_get_layer2d,
    "StoryboardObjectScene2d",
    "StoryboardObjectScene2d.getLayer2d",
    "/runtime/StoryboardObjectScene2d.getLayer2d",
    "Resolve or create a storyboard layer by name or index and bind it to the 2D object model.",
    crate::request::LayerHandleRequest,
    crate::layers::Layer2d
);
runtime_op!(
    storyboard_object_scene2d_get_layer3d,
    "StoryboardObjectScene2d",
    "StoryboardObjectScene2d.getLayer3d",
    "/runtime/StoryboardObjectScene2d.getLayer3d",
    "Resolve or create a storyboard layer by name or index and bind it to the 3D object model.",
    crate::request::LayerHandleRequest,
    crate::layers::Layer3d
);
runtime_op!(
    storyboard_object_scene3d_get_layer2d,
    "StoryboardObjectScene3d",
    "StoryboardObjectScene3d.getLayer2d",
    "/runtime/StoryboardObjectScene3d.getLayer2d",
    "Resolve or create a storyboard layer by name or index and bind it to the 2D object model.",
    crate::request::LayerHandleRequest,
    crate::layers::Layer2d
);
runtime_op!(
    storyboard_object_scene3d_get_layer3d,
    "StoryboardObjectScene3d",
    "StoryboardObjectScene3d.getLayer3d",
    "/runtime/StoryboardObjectScene3d.getLayer3d",
    "Resolve or create a storyboard layer by name or index and bind it to the 3D object model.",
    crate::request::LayerHandleRequest,
    crate::layers::Layer3d
);
runtime_op!(
    generator_get_layer2d,
    "Generator",
    "Generator.getLayer2d",
    "/runtime/Generator.getLayer2d",
    "Resolve or create a storyboard layer by name or index and bind it to the 2D object model.",
    crate::request::LayerHandleRequest,
    crate::layers::Layer2d
);
runtime_op!(
    generator_get_layer3d,
    "Generator",
    "Generator.getLayer3d",
    "/runtime/Generator.getLayer3d",
    "Resolve or create a storyboard layer by name or index and bind it to the 3D object model.",
    crate::request::LayerHandleRequest,
    crate::layers::Layer3d
);
runtime_op!(
    world2d_create,
    "World2d",
    "World2d.create",
    "/runtime/World2d.create",
    "Create a world value with an initial empty 2D scene, its default 20x scene-space configuration (configurable 10x-50x) and a node transform for elements in the world.",
    crate::world::WorldCreateRequest,
    crate::world::World
);
runtime_op!(
    generator_create_world2d,
    "Generator",
    "Generator.createWorld2d",
    "/runtime/Generator.createWorld2d",
    "Create the runtime's single world (fails when a world already exists) with an initial empty 2D scene.",
    crate::world::WorldCreateRequest,
    crate::world::World
);
runtime_op!(
    world3d_create,
    "World3d",
    "World3d.create",
    "/runtime/World3d.create",
    "Create a world value with an initial empty 3D scene, its default 20x scene-space configuration (configurable 10x-50x) and a node transform for elements in the world.",
    crate::world::WorldCreateRequest,
    crate::world::World
);
runtime_op!(
    generator_create_world3d,
    "Generator",
    "Generator.createWorld3d",
    "/runtime/Generator.createWorld3d",
    "Create the runtime's single world (fails when a world already exists) with an initial empty 3D scene.",
    crate::world::WorldCreateRequest,
    crate::world::World
);
