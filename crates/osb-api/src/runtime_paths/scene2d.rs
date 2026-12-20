#[allow(unused_imports)]
use super::*;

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
    layer2d_create_gameplay_hitobjects2d,
    "Layer2d",
    "Layer2d.createGameplayHitobjects2d",
    "/runtime/Layer2d.createGameplayHitobjects2d",
    "Create the beatmap's hit objects (circles, sliders and spinners) on the layer as one 2D node holding a sprite child per gameplay part with commands, using the shared gameplay options, skin and enabled mods.",
    crate::gameplay::Layer2dHitobjectsCreateRequest,
    Node2d
);

runtime_op!(
    layer2d_create_gameplay_cursor2d,
    "Layer2d",
    "Layer2d.createGameplayCursor2d",
    "/runtime/Layer2d.createGameplayCursor2d",
    "Create an autopilot/replay cursor on the layer as one 2D node holding a sprite child per cursor, trail and Flashlight sprite with commands, using the shared gameplay options, skin and enabled mods.",
    crate::gameplay::Layer2dAutopilotCursorCreateRequest,
    Node2d
);

runtime_op!(
    layer2d_create_gameplay_spinners2d,
    "Layer2d",
    "Layer2d.createGameplaySpinners2d",
    "/runtime/Layer2d.createGameplaySpinners2d",
    "Create the beatmap's spinners on the layer as one 2D node holding a sprite child per spinner part with commands, using the shared gameplay options, skin and enabled mods.",
    crate::gameplay::Layer2dSpinnerCreateRequest,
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
    world2d_create,
    "World2d",
    "World2d.create",
    "/runtime/World2d.create",
    "Create a world value with an initial empty 2D scene, its default 20x scene-space configuration (configurable 10x-50x) and a node transform for elements in the world.",
    crate::world::WorldCreateRequest,
    crate::world::World
);
