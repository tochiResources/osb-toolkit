#[allow(unused_imports)]
use super::*;

runtime_op!(
    generator_create_beatmap,
    "Generator",
    "Generator.createBeatmap",
    "/runtime/Generator.createBeatmap",
    "Create a beatmap value from typed fields and return the runtime Beatmap client.",
    BeatmapCreateRequest,
    Beatmap
);

runtime_op!(
    generator_create_control_point,
    "Generator",
    "Generator.createControlPoint",
    "/runtime/Generator.createControlPoint",
    "Create a control-point value from typed fields and return the runtime ControlPoint client.",
    ControlPointCreateRequest,
    ControlPoint
);

runtime_op!(
    generator_create_object2d,
    "Generator",
    "Generator.createObject2d",
    "/runtime/Generator.createObject2d",
    "Create an empty 2D object value.",
    Node2dCreateRequest,
    Object2d
);

runtime_op!(
    generator_create_object3d,
    "Generator",
    "Generator.createObject3d",
    "/runtime/Generator.createObject3d",
    "Create an empty 3D object value.",
    Node3dCreateRequest,
    Object3d
);

runtime_op!(
    generator_get_object2d,
    "Generator",
    "Generator.getObject2d",
    "/runtime/Generator.getObject2d",
    "Find a object object in the generator's 2d scene by index or name.",
    GeneratorObjectRequest,
    Object2d
);

runtime_op!(
    generator_get_object3d,
    "Generator",
    "Generator.getObject3d",
    "/runtime/Generator.getObject3d",
    "Find a object object in the generator's 3d scene by index or name.",
    GeneratorObjectRequest,
    Object3d
);

runtime_op!(
    generator_get_control_point,
    "Generator",
    "Generator.getControlPoint",
    "/runtime/Generator.getControlPoint",
    "Find a control point in the generator's active beatmap by index or name.",
    GeneratorObjectRequest,
    ControlPoint
);

runtime_op!(
    beatmap_configure,
    "Beatmap",
    "Beatmap.configure",
    "/runtime/Beatmap.configure",
    "Update the beatmap runtime value's metadata fields and return it.",
    BeatmapConfigureRequest,
    Beatmap
);

runtime_op!(
    control_point_configure,
    "ControlPoint",
    "ControlPoint.configure",
    "/runtime/ControlPoint.configure",
    "Update the control point runtime value's fields and return it.",
    ControlPointConfigureRequest,
    ControlPoint
);

runtime_op!(
    storyboard_object_generator_get_layer2d,
    "StoryboardObjectGenerator",
    "StoryboardObjectGenerator.getLayer2d",
    "/runtime/StoryboardObjectGenerator.getLayer2d",
    "Resolve or create a storyboard layer by name or index and bind it to the 2D object model.",
    crate::request::LayerHandleRequest,
    crate::layers::Layer2d
);

runtime_op!(
    storyboard_object_generator_get_layer3d,
    "StoryboardObjectGenerator",
    "StoryboardObjectGenerator.getLayer3d",
    "/runtime/StoryboardObjectGenerator.getLayer3d",
    "Resolve or create a storyboard layer by name or index and bind it to the 3D object model.",
    crate::request::LayerHandleRequest,
    crate::layers::Layer3d
);

runtime_op!(
    generator_get_layer2d,
    "Generator",
    "Generator.getLayer2d",
    "/runtime/Generator.getLayer2d",
    "Resolve or create a storyboard layer by name or index and bind it to the 2D object model.",
    crate::request::LayerHandleRequest,
    crate::layers::Layer2d
);

runtime_op!(
    generator_get_layer3d,
    "Generator",
    "Generator.getLayer3d",
    "/runtime/Generator.getLayer3d",
    "Resolve or create a storyboard layer by name or index and bind it to the 3D object model.",
    crate::request::LayerHandleRequest,
    crate::layers::Layer3d
);

runtime_op!(
    generator_create_world2d,
    "Generator",
    "Generator.createWorld2d",
    "/runtime/Generator.createWorld2d",
    "Create the runtime's single world (fails when a world already exists) with an initial empty 2D scene.",
    crate::world::WorldCreateRequest,
    crate::world::World
);

runtime_op!(
    generator_create_world3d,
    "Generator",
    "Generator.createWorld3d",
    "/runtime/Generator.createWorld3d",
    "Create the runtime's single world (fails when a world already exists) with an initial empty 3D scene.",
    crate::world::WorldCreateRequest,
    crate::world::World
);
