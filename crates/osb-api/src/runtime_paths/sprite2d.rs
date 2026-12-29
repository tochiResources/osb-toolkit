#[allow(unused_imports)]
use super::*;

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
