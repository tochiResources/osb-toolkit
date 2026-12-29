#[allow(unused_imports)]
use super::*;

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
