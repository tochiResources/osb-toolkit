#[allow(unused_imports)]
use super::*;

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
    object2d_fade_easing_at,
    "Object2d",
    "Object2d.fadeEasingAt",
    "/runtime/Object2d.fadeEasingAt",
    "Sample the eased normalized progress (0..1) of the active fade command on the Object2d at a time.",
    Object2dTimeRequest,
    ScalarResult
);

runtime_op!(
    object2d_color_easing_at,
    "Object2d",
    "Object2d.colorEasingAt",
    "/runtime/Object2d.colorEasingAt",
    "Sample the eased normalized progress (0..1) of the active color command on the Object2d at a time.",
    Object2dTimeRequest,
    ScalarResult
);

runtime_op!(
    object2d_color_hsb_easing_at,
    "Object2d",
    "Object2d.colorHsbEasingAt",
    "/runtime/Object2d.colorHsbEasingAt",
    "Sample the eased normalized progress (0..1) of the active colorHsb command on the Object2d at a time.",
    Object2dTimeRequest,
    ScalarResult
);
