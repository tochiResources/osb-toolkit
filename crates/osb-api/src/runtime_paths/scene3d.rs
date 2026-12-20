#[allow(unused_imports)]
use super::*;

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
    layer3d_create_gameplay_hitobjects3d,
    "Layer3d",
    "Layer3d.createGameplayHitobjects3d",
    "/runtime/Layer3d.createGameplayHitobjects3d",
    "Create the beatmap's hit objects (circles, sliders and spinners) on the layer as one 3D node holding a sprite child per gameplay part with commands, using the shared gameplay options, skin and enabled mods.",
    crate::gameplay::Layer3dHitobjectsCreateRequest,
    Node3d
);

runtime_op!(
    layer3d_create_gameplay_cursor3d,
    "Layer3d",
    "Layer3d.createGameplayCursor3d",
    "/runtime/Layer3d.createGameplayCursor3d",
    "Create an autopilot/replay cursor on the layer as one 3D node holding a sprite child per cursor, trail and Flashlight sprite with commands, using the shared gameplay options, skin and enabled mods.",
    crate::gameplay::Layer3dAutopilotCursorCreateRequest,
    Node3d
);

runtime_op!(
    layer3d_create_gameplay_spinners3d,
    "Layer3d",
    "Layer3d.createGameplaySpinners3d",
    "/runtime/Layer3d.createGameplaySpinners3d",
    "Create the beatmap's spinners on the layer as one 3D node holding a sprite child per spinner part with commands, using the shared gameplay options, skin and enabled mods.",
    crate::gameplay::Layer3dSpinnerCreateRequest,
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
    world3d_create,
    "World3d",
    "World3d.create",
    "/runtime/World3d.create",
    "Create a world value with an initial empty 3D scene, its default 20x scene-space configuration (configurable 10x-50x) and a node transform for elements in the world.",
    crate::world::WorldCreateRequest,
    crate::world::World
);
