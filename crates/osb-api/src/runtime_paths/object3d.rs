#[allow(unused_imports)]
use super::*;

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
    object3d_fade_easing_at,
    "Object3d",
    "Object3d.fadeEasingAt",
    "/runtime/Object3d.fadeEasingAt",
    "Sample the eased normalized progress (0..1) of the active fade command on the Object3d at a time.",
    Object3dTimeRequest,
    ScalarResult
);

runtime_op!(
    object3d_color_easing_at,
    "Object3d",
    "Object3d.colorEasingAt",
    "/runtime/Object3d.colorEasingAt",
    "Sample the eased normalized progress (0..1) of the active color command on the Object3d at a time.",
    Object3dTimeRequest,
    ScalarResult
);

runtime_op!(
    object3d_color_hsb_easing_at,
    "Object3d",
    "Object3d.colorHsbEasingAt",
    "/runtime/Object3d.colorHsbEasingAt",
    "Sample the eased normalized progress (0..1) of the active colorHsb command on the Object3d at a time.",
    Object3dTimeRequest,
    ScalarResult
);
