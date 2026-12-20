#[allow(unused_imports)]
use super::*;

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

runtime_op!(
    node3d_move_easing_at,
    "Node3d",
    "Node3d.moveEasingAt",
    "/runtime/Node3d.moveEasingAt",
    "Sample the eased normalized progress (0..1) of the active move command on the Node3d at a time.",
    Object3dTimeRequest,
    ScalarResult
);

runtime_op!(
    node3d_move_x_easing_at,
    "Node3d",
    "Node3d.moveXEasingAt",
    "/runtime/Node3d.moveXEasingAt",
    "Sample the eased normalized progress (0..1) of the active moveX command on the Node3d at a time.",
    Object3dTimeRequest,
    ScalarResult
);

runtime_op!(
    node3d_move_y_easing_at,
    "Node3d",
    "Node3d.moveYEasingAt",
    "/runtime/Node3d.moveYEasingAt",
    "Sample the eased normalized progress (0..1) of the active moveY command on the Node3d at a time.",
    Object3dTimeRequest,
    ScalarResult
);

runtime_op!(
    node3d_move_z_easing_at,
    "Node3d",
    "Node3d.moveZEasingAt",
    "/runtime/Node3d.moveZEasingAt",
    "Sample the eased normalized progress (0..1) of the active moveZ command on the Node3d at a time.",
    Object3dTimeRequest,
    ScalarResult
);

runtime_op!(
    node3d_scale_easing_at,
    "Node3d",
    "Node3d.scaleEasingAt",
    "/runtime/Node3d.scaleEasingAt",
    "Sample the eased normalized progress (0..1) of the active scale command on the Node3d at a time.",
    Object3dTimeRequest,
    ScalarResult
);

runtime_op!(
    node3d_scale_vec_easing_at,
    "Node3d",
    "Node3d.scaleVecEasingAt",
    "/runtime/Node3d.scaleVecEasingAt",
    "Sample the eased normalized progress (0..1) of the active scaleVec command on the Node3d at a time.",
    Object3dTimeRequest,
    ScalarResult
);

runtime_op!(
    node3d_scale_x_easing_at,
    "Node3d",
    "Node3d.scaleXEasingAt",
    "/runtime/Node3d.scaleXEasingAt",
    "Sample the eased normalized progress (0..1) of the active scaleX command on the Node3d at a time.",
    Object3dTimeRequest,
    ScalarResult
);

runtime_op!(
    node3d_scale_y_easing_at,
    "Node3d",
    "Node3d.scaleYEasingAt",
    "/runtime/Node3d.scaleYEasingAt",
    "Sample the eased normalized progress (0..1) of the active scaleY command on the Node3d at a time.",
    Object3dTimeRequest,
    ScalarResult
);

runtime_op!(
    node3d_scale_z_easing_at,
    "Node3d",
    "Node3d.scaleZEasingAt",
    "/runtime/Node3d.scaleZEasingAt",
    "Sample the eased normalized progress (0..1) of the active scaleZ command on the Node3d at a time.",
    Object3dTimeRequest,
    ScalarResult
);

runtime_op!(
    node3d_rotate_easing_at,
    "Node3d",
    "Node3d.rotateEasingAt",
    "/runtime/Node3d.rotateEasingAt",
    "Sample the eased normalized progress (0..1) of the active rotate command on the Node3d at a time.",
    Object3dTimeRequest,
    ScalarResult
);

runtime_op!(
    node3d_rotate_x_easing_at,
    "Node3d",
    "Node3d.rotateXEasingAt",
    "/runtime/Node3d.rotateXEasingAt",
    "Sample the eased normalized progress (0..1) of the active rotateX command on the Node3d at a time.",
    Object3dTimeRequest,
    ScalarResult
);

runtime_op!(
    node3d_rotate_y_easing_at,
    "Node3d",
    "Node3d.rotateYEasingAt",
    "/runtime/Node3d.rotateYEasingAt",
    "Sample the eased normalized progress (0..1) of the active rotateY command on the Node3d at a time.",
    Object3dTimeRequest,
    ScalarResult
);

runtime_op!(
    node3d_rotate_z_easing_at,
    "Node3d",
    "Node3d.rotateZEasingAt",
    "/runtime/Node3d.rotateZEasingAt",
    "Sample the eased normalized progress (0..1) of the active rotateZ command on the Node3d at a time.",
    Object3dTimeRequest,
    ScalarResult
);

runtime_op!(
    node3d_orientation_easing_at,
    "Node3d",
    "Node3d.orientationEasingAt",
    "/runtime/Node3d.orientationEasingAt",
    "Sample the eased normalized progress (0..1) of the active orientation command on the Node3d at a time.",
    Object3dTimeRequest,
    ScalarResult
);

runtime_op!(
    node3d_anchor_easing_at,
    "Node3d",
    "Node3d.anchorEasingAt",
    "/runtime/Node3d.anchorEasingAt",
    "Sample the eased normalized progress (0..1) of the active anchor command on the Node3d at a time.",
    Object3dTimeRequest,
    ScalarResult
);

runtime_op!(
    node3d_anchor_x_easing_at,
    "Node3d",
    "Node3d.anchorXEasingAt",
    "/runtime/Node3d.anchorXEasingAt",
    "Sample the eased normalized progress (0..1) of the active anchorX command on the Node3d at a time.",
    Object3dTimeRequest,
    ScalarResult
);

runtime_op!(
    node3d_anchor_y_easing_at,
    "Node3d",
    "Node3d.anchorYEasingAt",
    "/runtime/Node3d.anchorYEasingAt",
    "Sample the eased normalized progress (0..1) of the active anchorY command on the Node3d at a time.",
    Object3dTimeRequest,
    ScalarResult
);

runtime_op!(
    node3d_anchor_z_easing_at,
    "Node3d",
    "Node3d.anchorZEasingAt",
    "/runtime/Node3d.anchorZEasingAt",
    "Sample the eased normalized progress (0..1) of the active anchorZ command on the Node3d at a time.",
    Object3dTimeRequest,
    ScalarResult
);

runtime_op!(
    node3d_parameter_easing_at,
    "Node3d",
    "Node3d.parameterEasingAt",
    "/runtime/Node3d.parameterEasingAt",
    "Sample the eased normalized progress (0..1) of the active parameter command on the Node3d at a time.",
    Object3dTimeRequest,
    ScalarResult
);

runtime_op!(
    node3d_additive_easing_at,
    "Node3d",
    "Node3d.additiveEasingAt",
    "/runtime/Node3d.additiveEasingAt",
    "Sample the eased normalized progress (0..1) of the active additive command on the Node3d at a time.",
    Object3dTimeRequest,
    ScalarResult
);

runtime_op!(
    node3d_flip_h_easing_at,
    "Node3d",
    "Node3d.flipHEasingAt",
    "/runtime/Node3d.flipHEasingAt",
    "Sample the eased normalized progress (0..1) of the active flipH command on the Node3d at a time.",
    Object3dTimeRequest,
    ScalarResult
);

runtime_op!(
    node3d_flip_v_easing_at,
    "Node3d",
    "Node3d.flipVEasingAt",
    "/runtime/Node3d.flipVEasingAt",
    "Sample the eased normalized progress (0..1) of the active flipV command on the Node3d at a time.",
    Object3dTimeRequest,
    ScalarResult
);
