#[allow(unused_imports)]
use super::*;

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
