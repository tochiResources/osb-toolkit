#[allow(unused_imports)]
use super::*;

#[utoipa::path(
    post,
    path = "/bridge/Engine.version",
    tag = "Engine",
    operation_id = "Engine.version",
    description = "Return the native osbTK engine version string.",
    responses((status = 200, description = "The runtime version", body = VersionResult))
)]
#[allow(dead_code)]
pub(crate) fn version() {}

#[utoipa::path(
    post,
    path = "/bridge/Engine.memoryUsage",
    tag = "Engine",
    operation_id = "Engine.memoryUsage",
    description = "Report what the toolkit holds in memory: cached bytes and entries, the reserved WASM linear memory (WASM only), open stateful handles and the current memory limits.",
    responses((status = 200, description = "The memory usage", body = crate::MemoryUsage))
)]
#[allow(dead_code)]
pub(crate) fn engine_memory_usage() {}

#[utoipa::path(
    post,
    path = "/bridge/Engine.configureMemory",
    tag = "Engine",
    operation_id = "Engine.configureMemory",
    description = "Change the process-wide memory limits: the cache cap (applied at once) and when an idle runtime releases retained memory. Native SDKs drop their caches; the WASM SDK starts a fresh instance when no handle is open. Absent fields keep their value.",
    request_body = crate::EngineConfigureMemoryRequest,
    responses((status = 200, description = "The effective limits", body = crate::MemoryLimits))
)]
#[allow(dead_code)]
pub(crate) fn engine_configure_memory() {}

#[utoipa::path(
    post,
    path = "/bridge/Engine.releaseMemory",
    tag = "Engine",
    operation_id = "Engine.releaseMemory",
    description = "Drop the toolkit's in-memory caches now (disk caches are kept).",
    responses((status = 200, description = "The released bytes", body = crate::MemoryRelease))
)]
#[allow(dead_code)]
pub(crate) fn engine_release_memory() {}

#[utoipa::path(
    post,
    path = "/bridge/Object3d.stateAt",
    tag = "Object3d",
    operation_id = "Object3d.stateAt",
    description = "Sample a 3D object node's world transform, opacity and depth state at a time.",
    request_body = Object3dStateRequest,
    responses((status = 200, description = "The sampled 3D object state", body = Object3dState))
)]
#[allow(dead_code)]
pub(crate) fn object3d_state_at() {}

#[utoipa::path(
    post,
    path = "/bridge/Camera3d.stateAt",
    tag = "Camera3d",
    operation_id = "Camera3d.stateAt",
    description = "Sample a 3D camera's projection and view state at a time.",
    request_body = Camera3dStateRequest,
    responses((status = 200, description = "The sampled 3D camera", body = Camera3dState))
)]
#[allow(dead_code)]
pub(crate) fn camera3d_state_at() {}

#[utoipa::path(
    post,
    path = "/bridge/Object2d.stateAt",
    tag = "Object2d",
    operation_id = "Object2d.stateAt",
    description = "Sample a 2D object node's transform, opacity and color state at a time.",
    request_body = Object2dStateRequest,
    responses((status = 200, description = "The sampled 2D object state", body = Object2dState))
)]
#[allow(dead_code)]
pub(crate) fn object2d_state_at() {}

#[utoipa::path(
    post,
    path = "/bridge/Camera2d.stateAt",
    tag = "Camera2d",
    operation_id = "Camera2d.stateAt",
    description = "Sample a 2D camera's position, zoom and rotation at a time.",
    request_body = Camera2dStateRequest,
    responses((status = 200, description = "The sampled 2D camera", body = Camera2dState))
)]
#[allow(dead_code)]
pub(crate) fn camera2d_state_at() {}

#[utoipa::path(
    post,
    path = "/bridge/Camera3d.toScreenSpace",
    tag = "Camera3d",
    operation_id = "Camera3d.toScreenSpace",
    description = "Project a 3D point through the camera into screen-space x, y, depth and w.",
    request_body = Camera3dToScreenSpaceRequest,
    responses((status = 200, description = "The projected screen-space point `(x, y, depth, w)`", body = Vector4))
)]
#[allow(dead_code)]
pub(crate) fn camera3d_to_screen_space() {}

#[utoipa::path(
    post,
    path = "/bridge/Camera3d.linearizeZ",
    tag = "Camera3d",
    operation_id = "Camera3d.linearizeZ",
    description = "Linearize a normalized device depth value through the camera's clip planes.",
    request_body = Camera3dLinearizeZRequest,
    responses((status = 200, description = "The linearized depth", body = ScalarResult))
)]
#[allow(dead_code)]
pub(crate) fn camera3d_linearize_z() {}

// -- world / scene ownership / camera selection / timeline context ----------

#[utoipa::path(
    post,
    path = "/bridge/World.addScene",
    tag = "World",
    operation_id = "World.addScene",
    description = "Add a 2D or 3D scene to a world; scenes may only belong to worlds and timelines.",
    request_body = WorldAddSceneRequest,
    responses((status = 200, description = "The world with the scene added", body = World))
)]
#[allow(dead_code)]
pub(crate) fn world_add_scene() {}

#[utoipa::path(
    post,
    path = "/bridge/World.addCamera",
    tag = "World",
    operation_id = "World.addCamera",
    description = "Add a 2D or 3D camera node to a world; cameras belong only to worlds and control their own clipping, depth-of-field and LOD.",
    request_body = WorldAddCameraRequest,
    responses((status = 200, description = "The world with the camera added", body = World))
)]
#[allow(dead_code)]
pub(crate) fn world_add_camera() {}

#[utoipa::path(
    post,
    path = "/bridge/World.addTimeline",
    tag = "World",
    operation_id = "World.addTimeline",
    description = "Add a timeline context to a world; timelines may only belong to worlds and scenes.",
    request_body = WorldAddTimelineRequest,
    responses((status = 200, description = "The world with the timeline added", body = World))
)]
#[allow(dead_code)]
pub(crate) fn world_add_timeline() {}

#[utoipa::path(
    post,
    path = "/bridge/World.activeCamera",
    tag = "World",
    operation_id = "World.activeCamera",
    description = "Select the active world camera: the active-command camera with the largest index.",
    request_body = WorldTimeRequest,
    responses((status = 200, description = "The active world camera selection", body = ActiveItemResult))
)]
#[allow(dead_code)]
pub(crate) fn world_active_camera() {}

#[utoipa::path(
    post,
    path = "/bridge/World.activeScene",
    tag = "World",
    operation_id = "World.activeScene",
    description = "Select the active world scene: the active-command scene with the largest index.",
    request_body = WorldTimeRequest,
    responses((status = 200, description = "The active world scene selection", body = ActiveItemResult))
)]
#[allow(dead_code)]
pub(crate) fn world_active_scene() {}

#[utoipa::path(
    post,
    path = "/bridge/World.activeTimeline",
    tag = "World",
    operation_id = "World.activeTimeline",
    description = "Select the active world timeline: the active-command timeline with the largest index.",
    request_body = WorldTimeRequest,
    responses((status = 200, description = "The active world timeline selection", body = ActiveItemResult))
)]
#[allow(dead_code)]
pub(crate) fn world_active_timeline() {}

#[utoipa::path(
    post,
    path = "/bridge/World.space",
    tag = "World",
    operation_id = "World.space",
    description = "Resolve the world's initial space scale, size and transform matrices.",
    request_body = WorldRequest,
    responses((status = 200, description = "The resolved world space", body = WorldSpaceResult))
)]
#[allow(dead_code)]
pub(crate) fn world_space() {}

#[utoipa::path(
    post,
    path = "/bridge/World.timeRange",
    tag = "World",
    operation_id = "World.timeRange",
    description = "Return the keyframed time span across a world's scenes, cameras, timelines and world elements.",
    request_body = WorldRequest,
    responses((status = 200, description = "The world's keyframed span", body = TimeRangeResult))
)]
#[allow(dead_code)]
pub(crate) fn world_time_range() {}

#[utoipa::path(
    post,
    path = "/bridge/World.generate",
    tag = "World",
    operation_id = "World.generate",
    description = "Bake a world's active scene or world elements through its active camera and world space into a storyboard model.",
    request_body = WorldGenerateRequest,
    responses((status = 200, description = "The baked storyboard model", body = Storyboard))
)]
#[allow(dead_code)]
pub(crate) fn world_generate() {}

#[utoipa::path(
    post,
    path = "/bridge/Scene2d.addTimeline",
    tag = "Scene2d",
    operation_id = "Scene2d.addTimeline",
    description = "Add a timeline context to a 2D scene and return the updated scene.",
    request_body = Scene2dAddTimelineRequest,
    responses((status = 200, description = "The scene with the timeline added", body = Scene2d))
)]
#[allow(dead_code)]
pub(crate) fn scene2d_add_timeline() {}

#[utoipa::path(
    post,
    path = "/bridge/Scene3d.addTimeline",
    tag = "Scene3d",
    operation_id = "Scene3d.addTimeline",
    description = "Add a timeline context to a 3D scene and return the updated scene.",
    request_body = Scene3dAddTimelineRequest,
    responses((status = 200, description = "The scene with the timeline added", body = Scene3d))
)]
#[allow(dead_code)]
pub(crate) fn scene3d_add_timeline() {}
