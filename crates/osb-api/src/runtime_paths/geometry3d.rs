#[allow(unused_imports)]
use super::*;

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
