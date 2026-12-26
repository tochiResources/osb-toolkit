#[allow(unused_imports)]
use super::*;

#[utoipa::path(
    post,
    path = "/runtime/Generator.importOsb",
    tag = "Generator",
    operation_id = "Generator.importOsb",
    description = "Import a .osb storyboard file (read through `IO.importOsb`) into the active storyboard and return its sprite count.",
    request_body = ImportOsbRequest,
    responses((status = 200, description = "The sprite count after import", body = ImportOsbResult))
)]
#[allow(dead_code)]
pub(crate) fn import_osb() {}

#[utoipa::path(
    post,
    path = "/runtime/Generator.random",
    tag = "Generator",
    operation_id = "Generator.random",
    description = "Return a deterministic random number in the requested range.",
    request_body = RandomRequest,
    responses((status = 200, description = "A deterministic random value", body = RandomResult))
)]
#[allow(dead_code)]
pub(crate) fn random() {}

#[utoipa::path(
    post,
    path = "/runtime/Generator.randomInt",
    tag = "Generator",
    operation_id = "Generator.randomInt",
    description = "Return a deterministic random 64-bit integer in the requested range.",
    request_body = RandomIntRequest,
    responses((status = 200, description = "A deterministic random integer in min..max", body = IntResult))
)]
#[allow(dead_code)]
pub(crate) fn generator_random_int() {}

#[utoipa::path(
    post,
    path = "/runtime/Generator.seed",
    tag = "Generator",
    operation_id = "Generator.seed",
    description = "Set the generator's deterministic RNG seed and return it.",
    request_body = RandomSeedRequest,
    responses((status = 200, description = "The applied RNG seed", body = SeedResult))
)]
#[allow(dead_code)]
pub(crate) fn generator_seed() {}

#[utoipa::path(
    post,
    path = "/runtime/Generator.randomSeed",
    tag = "Generator",
    operation_id = "Generator.randomSeed",
    description = "Return the current deterministic RNG seed.",
    responses((status = 200, description = "The current RNG seed", body = SeedResult))
)]
#[allow(dead_code)]
pub(crate) fn generator_random_seed() {}

#[utoipa::path(
    post,
    path = "/runtime/Generator.addDependency",
    tag = "Generator",
    operation_id = "Generator.addDependency",
    description = "Register a project-relative path as a generator dependency for host watching.",
    request_body = PathRequest,
    responses((status = 200, description = "The dependency was registered for host watching", body = OkResult))
)]
#[allow(dead_code)]
pub(crate) fn generator_add_dependency() {}

#[utoipa::path(
    post,
    path = "/runtime/Generator.isWatched",
    tag = "Generator",
    operation_id = "Generator.isWatched",
    description = "Return whether a path is registered as a generator dependency.",
    request_body = PathRequest,
    responses((status = 200, description = "Whether the path is a registered dependency", body = BoolResult))
)]
#[allow(dead_code)]
pub(crate) fn generator_is_watched() {}

#[utoipa::path(
    post,
    path = "/runtime/Generator.log",
    tag = "Generator",
    operation_id = "Generator.log",
    description = "Append a line to the generator log.",
    request_body = TextRequest,
    responses((status = 200, description = "The line was appended to the generator log", body = OkResult))
)]
#[allow(dead_code)]
pub(crate) fn generator_log() {}

#[utoipa::path(
    post,
    path = "/runtime/Generator.setLog",
    tag = "Generator",
    operation_id = "Generator.setLog",
    description = "Replace the generator log text.",
    request_body = TextRequest,
    responses((status = 200, description = "The generator log text was replaced", body = OkResult))
)]
#[allow(dead_code)]
pub(crate) fn generator_set_log() {}

#[utoipa::path(
    post,
    path = "/runtime/Generator.logText",
    tag = "Generator",
    operation_id = "Generator.logText",
    description = "Return the accumulated generator log text.",
    responses((status = 200, description = "The generator log text", body = StringResult))
)]
#[allow(dead_code)]
pub(crate) fn generator_log_text() {}

#[utoipa::path(
    post,
    path = "/runtime/Generator.getMapsetBitmap",
    tag = "Generator",
    operation_id = "Generator.getMapsetBitmap",
    description = "Read image dimensions from a path relative to the mapset root.",
    request_body = PathRequest,
    responses((status = 200, description = "The mapset image dimensions", body = BitmapInfo))
)]
#[allow(dead_code)]
pub(crate) fn generator_get_mapset_bitmap() {}

#[utoipa::path(
    post,
    path = "/runtime/Generator.getProjectBitmap",
    tag = "Generator",
    operation_id = "Generator.getProjectBitmap",
    description = "Read image dimensions from a path relative to the project root.",
    request_body = PathRequest,
    responses((status = 200, description = "The project image dimensions", body = BitmapInfo))
)]
#[allow(dead_code)]
pub(crate) fn generator_get_project_bitmap() {}

#[utoipa::path(
    post,
    path = "/runtime/Generator.getBitmap",
    tag = "Generator",
    operation_id = "Generator.getBitmap",
    description = "Read image dimensions and metadata from an arbitrary file path.",
    request_body = PathRequest,
    responses((status = 200, description = "The image dimensions at an arbitrary path", body = BitmapInfo))
)]
#[allow(dead_code)]
pub(crate) fn generator_get_bitmap() {}

#[utoipa::path(
    post,
    path = "/runtime/Generator.readProjectFile",
    tag = "Generator",
    operation_id = "Generator.readProjectFile",
    description = "Read a text file relative to the project root.",
    request_body = PathRequest,
    responses((status = 200, description = "The project file's text contents", body = StringResult))
)]
#[allow(dead_code)]
pub(crate) fn generator_read_project_file() {}

#[utoipa::path(
    post,
    path = "/runtime/Generator.readMapsetFile",
    tag = "Generator",
    operation_id = "Generator.readMapsetFile",
    description = "Read a text file relative to the mapset root.",
    request_body = PathRequest,
    responses((status = 200, description = "The mapset file's text contents", body = StringResult))
)]
#[allow(dead_code)]
pub(crate) fn generator_read_mapset_file() {}

#[utoipa::path(
    post,
    path = "/runtime/Generator.storyboard",
    tag = "Generator",
    operation_id = "Generator.storyboard",
    description = "Return the current storyboard model built by the generator.",
    responses((status = 200, description = "The built storyboard model", body = Storyboard))
)]
#[allow(dead_code)]
pub(crate) fn storyboard() {}

#[utoipa::path(
    post,
    path = "/runtime/Generator.spriteCount",
    tag = "Generator",
    operation_id = "Generator.spriteCount",
    description = "Return the number of sprites in the generated storyboard.",
    responses((status = 200, description = "The storyboard sprite count", body = SpriteCountResult))
)]
#[allow(dead_code)]
pub(crate) fn sprite_count() {}

// -- scene/object value classes --------------------------------------------

#[utoipa::path(
    post,
    path = "/runtime/Generator.getLayer",
    tag = "Generator",
    operation_id = "Generator.getLayer",
    description = "Resolve a layer by name (creating a custom layer on first use with an optional osu! layer assignment) or by index, optionally constrained to an osu! layer.",
    request_body = LayerHandleRequest,
    responses((status = 200, description = "The resolved layer handle", body = LayerHandle))
)]
#[allow(dead_code)]
pub(crate) fn generator_get_layer() {}

#[utoipa::path(
    post,
    path = "/runtime/Generator.getWorld",
    tag = "Generator",
    operation_id = "Generator.getWorld",
    description = "Find the generator runtime's world by index or name.",
    request_body = GeneratorObjectRequest,
    responses((status = 200, description = "The matching world value", body = World))
)]
#[allow(dead_code)]
pub(crate) fn generator_get_world() {}

#[utoipa::path(
    post,
    path = "/runtime/Generator.getGroup",
    tag = "Generator",
    operation_id = "Generator.getGroup",
    description = "Find a storyboard group by index or name.",
    request_body = GeneratorObjectRequest,
    responses((status = 200, description = "The matching group handle", body = LayerHandle))
)]
#[allow(dead_code)]
pub(crate) fn generator_get_group() {}

#[utoipa::path(
    post,
    path = "/runtime/Generator.getNode",
    tag = "Generator",
    operation_id = "Generator.getNode",
    description = "Find a generator or scene node by index or name.",
    request_body = GeneratorObjectRequest,
    responses((status = 200, description = "The matching node value", body = Node3d))
)]
#[allow(dead_code)]
pub(crate) fn generator_get_node() {}

#[utoipa::path(
    post,
    path = "/runtime/Generator.getNode2d",
    tag = "Generator",
    operation_id = "Generator.getNode2d",
    description = "Find a generator or 2D scene node by index or name.",
    request_body = GeneratorObjectRequest,
    responses((status = 200, description = "The matching 2D node value", body = Node2d))
)]
#[allow(dead_code)]
pub(crate) fn generator_get_node2d() {}

#[utoipa::path(
    post,
    path = "/runtime/Generator.getNode3d",
    tag = "Generator",
    operation_id = "Generator.getNode3d",
    description = "Find a generator or 3D scene node by index or name.",
    request_body = GeneratorObjectRequest,
    responses((status = 200, description = "The matching 3D node value", body = Node3d))
)]
#[allow(dead_code)]
pub(crate) fn generator_get_node3d() {}

#[utoipa::path(
    post,
    path = "/runtime/Generator.getScene",
    tag = "Generator",
    operation_id = "Generator.getScene",
    description = "Find a generator scene by index or name.",
    request_body = GeneratorObjectRequest,
    responses((status = 200, description = "The matching scene value", body = Scene))
)]
#[allow(dead_code)]
pub(crate) fn generator_get_scene() {}

#[utoipa::path(
    post,
    path = "/runtime/Generator.getCamera",
    tag = "Generator",
    operation_id = "Generator.getCamera",
    description = "Find a generator or world camera by index or name.",
    request_body = GeneratorObjectRequest,
    responses((status = 200, description = "The matching camera value", body = SceneCameraValue))
)]
#[allow(dead_code)]
pub(crate) fn generator_get_camera() {}

#[utoipa::path(
    post,
    path = "/runtime/Generator.getCamera2d",
    tag = "Generator",
    operation_id = "Generator.getCamera2d",
    description = "Find a 2D generator or world camera by index or name.",
    request_body = GeneratorObjectRequest,
    responses((status = 200, description = "The matching 2D camera value", body = Camera2d))
)]
#[allow(dead_code)]
pub(crate) fn generator_get_camera2d() {}

#[utoipa::path(
    post,
    path = "/runtime/Generator.getCamera3d",
    tag = "Generator",
    operation_id = "Generator.getCamera3d",
    description = "Find a 3D generator or world camera by index or name.",
    request_body = GeneratorObjectRequest,
    responses((status = 200, description = "The matching 3D camera value", body = Camera3d))
)]
#[allow(dead_code)]
pub(crate) fn generator_get_camera3d() {}

#[utoipa::path(
    post,
    path = "/runtime/Generator.createGroup",
    tag = "Generator",
    operation_id = "Generator.createGroup",
    description = "Create an anonymous nested child group beneath a layer selected like getLayer.",
    request_body = LayerHandleRequest,
    responses((status = 200, description = "The created group handle", body = LayerHandle))
)]
#[allow(dead_code)]
pub(crate) fn generator_create_group() {}

#[utoipa::path(
    post,
    path = "/runtime/Generator.createScene2d",
    tag = "Generator",
    operation_id = "Generator.createScene2d",
    description = "Create an empty 2D scene value for building a baked storyboard.",
    request_body = SceneCreateRequest,
    responses((status = 200, description = "A new empty 2D scene value", body = Scene2d))
)]
#[allow(dead_code)]
pub(crate) fn generator_create_scene2d() {}

#[utoipa::path(
    post,
    path = "/runtime/Generator.createScene3d",
    tag = "Generator",
    operation_id = "Generator.createScene3d",
    description = "Create an empty 3D scene value for building a baked storyboard.",
    request_body = SceneCreateRequest,
    responses((status = 200, description = "A new empty 3D scene value", body = Scene3d))
)]
#[allow(dead_code)]
pub(crate) fn generator_create_scene3d() {}

#[utoipa::path(
    post,
    path = "/runtime/Generator.createWorld",
    tag = "Generator",
    operation_id = "Generator.createWorld",
    description = "Create the runtime's single world (fails in a live runtime when a world already exists) with its initial world space and no initial scene. Use `createWorld2d` or `createWorld3d` for a world with an initial 2D or 3D scene.",
    request_body = WorldCreateRequest,
    responses((status = 200, description = "The created world value", body = World))
)]
#[allow(dead_code)]
pub(crate) fn generator_create_world() {}

#[utoipa::path(
    post,
    path = "/runtime/Generator.generateScene",
    tag = "Generator",
    operation_id = "Generator.generateScene",
    description = "Bake a 2D or 3D scene into a storyboard model, with optional time step, command sampling and generate options.",
    request_body = SceneGenerateRequest,
    responses((status = 200, description = "The baked storyboard model", body = Storyboard))
)]
#[allow(dead_code)]
pub(crate) fn generator_generate_scene() {}

#[utoipa::path(
    post,
    path = "/runtime/Generator.createNode2d",
    tag = "Generator",
    operation_id = "Generator.createNode2d",
    description = "Create an empty 2D group node with an optional layer and name.",
    request_body = Node2dCreateRequest,
    responses((status = 200, description = "A new 2D group node value", body = Node2d))
)]
#[allow(dead_code)]
pub(crate) fn generator_create_node2d() {}

#[utoipa::path(
    post,
    path = "/runtime/Generator.createNode3d",
    tag = "Generator",
    operation_id = "Generator.createNode3d",
    description = "Create an empty 3D group node with an optional layer and name.",
    request_body = Node3dCreateRequest,
    responses((status = 200, description = "A new 3D group node value", body = Node3d))
)]
#[allow(dead_code)]
pub(crate) fn generator_create_node3d() {}

#[utoipa::path(
    post,
    path = "/runtime/Generator.createCamera2d",
    tag = "Generator",
    operation_id = "Generator.createCamera2d",
    description = "Create an empty 2D camera value for use in a world.",
    request_body = GeneratorCamera2dCreateRequest,
    responses((status = 200, description = "A new 2D camera value", body = Camera2d))
)]
#[allow(dead_code)]
pub(crate) fn generator_create_camera2d() {}

#[utoipa::path(
    post,
    path = "/runtime/Generator.createCamera3d",
    tag = "Generator",
    operation_id = "Generator.createCamera3d",
    description = "Create an empty 3D camera value for use in a world.",
    request_body = GeneratorCamera3dCreateRequest,
    responses((status = 200, description = "A new 3D camera value", body = Camera3d))
)]
#[allow(dead_code)]
pub(crate) fn generator_create_camera3d() {}

#[utoipa::path(
    post,
    path = "/runtime/Generator.beginTransaction",
    tag = "Generator",
    operation_id = "Generator.beginTransaction",
    description = "Snapshot the current storyboard so later changes can be rolled back.",
    responses((status = 200, description = "The storyboard snapshot was recorded for rollback", body = OkResult))
)]
#[allow(dead_code)]
pub(crate) fn generator_begin_transaction() {}

#[utoipa::path(
    post,
    path = "/runtime/Generator.commitTransaction",
    tag = "Generator",
    operation_id = "Generator.commitTransaction",
    description = "Accept the most recent transaction snapshot and keep its changes.",
    responses((status = 200, description = "Whether a transaction was committed", body = BoolResult))
)]
#[allow(dead_code)]
pub(crate) fn generator_commit_transaction() {}

#[utoipa::path(
    post,
    path = "/runtime/Generator.rollbackTransaction",
    tag = "Generator",
    operation_id = "Generator.rollbackTransaction",
    description = "Restore the storyboard to the most recent transaction snapshot.",
    responses((status = 200, description = "Whether a transaction was rolled back", body = BoolResult))
)]
#[allow(dead_code)]
pub(crate) fn generator_rollback_transaction() {}

#[utoipa::path(
    post,
    path = "/runtime/Generator.world",
    tag = "Generator",
    operation_id = "Generator.world",
    description = "Return the runtime's single world, or null when no world has been created yet.",
    responses((status = 200, description = "The runtime's world, or null", body = OptionalWorldResult))
)]
#[allow(dead_code)]
pub(crate) fn generator_world() {}

#[utoipa::path(
    post,
    path = "/runtime/Generator.scenes",
    tag = "Generator",
    operation_id = "Generator.scenes",
    description = "Return the scenes created in the runtime and their count.",
    responses((status = 200, description = "The runtime's scenes and count", body = SceneListResult))
)]
#[allow(dead_code)]
pub(crate) fn generator_scenes() {}
