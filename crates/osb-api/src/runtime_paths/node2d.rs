#[allow(unused_imports)]
use super::*;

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
    node2d_move_easing_at,
    "Node2d",
    "Node2d.moveEasingAt",
    "/runtime/Node2d.moveEasingAt",
    "Sample the eased normalized progress (0..1) of the active move command on the Node2d at a time.",
    Object2dTimeRequest,
    ScalarResult
);

runtime_op!(
    node2d_move_x_easing_at,
    "Node2d",
    "Node2d.moveXEasingAt",
    "/runtime/Node2d.moveXEasingAt",
    "Sample the eased normalized progress (0..1) of the active moveX command on the Node2d at a time.",
    Object2dTimeRequest,
    ScalarResult
);

runtime_op!(
    node2d_move_y_easing_at,
    "Node2d",
    "Node2d.moveYEasingAt",
    "/runtime/Node2d.moveYEasingAt",
    "Sample the eased normalized progress (0..1) of the active moveY command on the Node2d at a time.",
    Object2dTimeRequest,
    ScalarResult
);

runtime_op!(
    node2d_scale_easing_at,
    "Node2d",
    "Node2d.scaleEasingAt",
    "/runtime/Node2d.scaleEasingAt",
    "Sample the eased normalized progress (0..1) of the active scale command on the Node2d at a time.",
    Object2dTimeRequest,
    ScalarResult
);

runtime_op!(
    node2d_scale_vec_easing_at,
    "Node2d",
    "Node2d.scaleVecEasingAt",
    "/runtime/Node2d.scaleVecEasingAt",
    "Sample the eased normalized progress (0..1) of the active scaleVec command on the Node2d at a time.",
    Object2dTimeRequest,
    ScalarResult
);

runtime_op!(
    node2d_scale_x_easing_at,
    "Node2d",
    "Node2d.scaleXEasingAt",
    "/runtime/Node2d.scaleXEasingAt",
    "Sample the eased normalized progress (0..1) of the active scaleX command on the Node2d at a time.",
    Object2dTimeRequest,
    ScalarResult
);

runtime_op!(
    node2d_scale_y_easing_at,
    "Node2d",
    "Node2d.scaleYEasingAt",
    "/runtime/Node2d.scaleYEasingAt",
    "Sample the eased normalized progress (0..1) of the active scaleY command on the Node2d at a time.",
    Object2dTimeRequest,
    ScalarResult
);

runtime_op!(
    node2d_rotate_easing_at,
    "Node2d",
    "Node2d.rotateEasingAt",
    "/runtime/Node2d.rotateEasingAt",
    "Sample the eased normalized progress (0..1) of the active rotate command on the Node2d at a time.",
    Object2dTimeRequest,
    ScalarResult
);

runtime_op!(
    node2d_rotate_x_easing_at,
    "Node2d",
    "Node2d.rotateXEasingAt",
    "/runtime/Node2d.rotateXEasingAt",
    "Sample the eased normalized progress (0..1) of the active rotateX command on the Node2d at a time.",
    Object2dTimeRequest,
    ScalarResult
);

runtime_op!(
    node2d_rotate_y_easing_at,
    "Node2d",
    "Node2d.rotateYEasingAt",
    "/runtime/Node2d.rotateYEasingAt",
    "Sample the eased normalized progress (0..1) of the active rotateY command on the Node2d at a time.",
    Object2dTimeRequest,
    ScalarResult
);

runtime_op!(
    node2d_anchor_easing_at,
    "Node2d",
    "Node2d.anchorEasingAt",
    "/runtime/Node2d.anchorEasingAt",
    "Sample the eased normalized progress (0..1) of the active anchor command on the Node2d at a time.",
    Object2dTimeRequest,
    ScalarResult
);

runtime_op!(
    node2d_anchor_x_easing_at,
    "Node2d",
    "Node2d.anchorXEasingAt",
    "/runtime/Node2d.anchorXEasingAt",
    "Sample the eased normalized progress (0..1) of the active anchorX command on the Node2d at a time.",
    Object2dTimeRequest,
    ScalarResult
);

runtime_op!(
    node2d_anchor_y_easing_at,
    "Node2d",
    "Node2d.anchorYEasingAt",
    "/runtime/Node2d.anchorYEasingAt",
    "Sample the eased normalized progress (0..1) of the active anchorY command on the Node2d at a time.",
    Object2dTimeRequest,
    ScalarResult
);

runtime_op!(
    node2d_orientation_easing_at,
    "Node2d",
    "Node2d.orientationEasingAt",
    "/runtime/Node2d.orientationEasingAt",
    "Sample the eased normalized progress (0..1) of the active orientation command on the Node2d at a time.",
    Object2dTimeRequest,
    ScalarResult
);

runtime_op!(
    node2d_parameter_easing_at,
    "Node2d",
    "Node2d.parameterEasingAt",
    "/runtime/Node2d.parameterEasingAt",
    "Sample the eased normalized progress (0..1) of the active parameter command on the Node2d at a time.",
    Object2dTimeRequest,
    ScalarResult
);

runtime_op!(
    node2d_additive_easing_at,
    "Node2d",
    "Node2d.additiveEasingAt",
    "/runtime/Node2d.additiveEasingAt",
    "Sample the eased normalized progress (0..1) of the active additive command on the Node2d at a time.",
    Object2dTimeRequest,
    ScalarResult
);

runtime_op!(
    node2d_flip_h_easing_at,
    "Node2d",
    "Node2d.flipHEasingAt",
    "/runtime/Node2d.flipHEasingAt",
    "Sample the eased normalized progress (0..1) of the active flipH command on the Node2d at a time.",
    Object2dTimeRequest,
    ScalarResult
);

runtime_op!(
    node2d_flip_v_easing_at,
    "Node2d",
    "Node2d.flipVEasingAt",
    "/runtime/Node2d.flipVEasingAt",
    "Sample the eased normalized progress (0..1) of the active flipV command on the Node2d at a time.",
    Object2dTimeRequest,
    ScalarResult
);
