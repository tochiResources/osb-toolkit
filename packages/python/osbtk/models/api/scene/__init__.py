# coding: utf-8

# flake8: noqa
from importlib import import_module

_EXPORTS = {
    "Camera2dConfigureRequest": "camera2d_configure_request",
    "Camera2dDistanceRequest": "camera2d_distance_request",
    "Camera2dRequest": "camera2d_request",
    "Camera2dStateRequest": "camera2d_state_request",
    "Camera2dTimeRequest": "camera2d_time_request",
    "Camera3dConfigureRequest": "camera3d_configure_request",
    "Camera3dCreateRequest": "camera3d_create_request",
    "Camera3dDistanceRequest": "camera3d_distance_request",
    "Camera3dLinearizeZRequest": "camera3d_linearize_z_request",
    "Camera3dOpacityAtRequest": "camera3d_opacity_at_request",
    "Camera3dRequest": "camera3d_request",
    "Camera3dStateRequest": "camera3d_state_request",
    "Camera3dTimeRequest": "camera3d_time_request",
    "Camera3dToScreenSpaceRequest": "camera3d_to_screen_space_request",
    "OptionalWorldResult": "optional_world_result",
    "Scene2dAddChildrenRequest": "scene2d_add_children_request",
    "Scene2dAddChildRequest": "scene2d_add_child_request",
    "Scene2dAddTimelineRequest": "scene2d_add_timeline_request",
    "Scene2dConfigureRequest": "scene2d_configure_request",
    "Scene2dCreateNodeRequest": "scene2d_create_node_request",
    "Scene2dGenerateRequest": "scene2d_generate_request",
    "Scene2dRequest": "scene2d_request",
    "Scene2dStateRequest": "scene2d_state_request",
    "Scene2dTimeRangeRequest": "scene2d_time_range_request",
    "Scene2dTimeRangeResult": "scene2d_time_range_result",
    "Scene3dAddChildrenRequest": "scene3d_add_children_request",
    "Scene3dAddChildRequest": "scene3d_add_child_request",
    "Scene3dAddTimelineRequest": "scene3d_add_timeline_request",
    "Scene3dConfigureRequest": "scene3d_configure_request",
    "Scene3dGenerateRequest": "scene3d_generate_request",
    "Scene3dRequest": "scene3d_request",
    "Scene3dStateRequest": "scene3d_state_request",
    "Scene3dTimeRangeRequest": "scene3d_time_range_request",
    "Scene3dTimeRangeResult": "scene3d_time_range_result",
    "SceneCamera3dCreateRequest": "scene_camera3d_create_request",
    "SceneCameraCreateRequest": "scene_camera_create_request",
    "SceneCameraLookupRequest": "scene_camera_lookup_request",
    "SceneCreateRequest": "scene_create_request",
    "SceneGenerateRequest": "scene_generate_request",
    "SceneListResult": "scene_list_result",
    "SceneTargetRequest": "scene_target_request",
    "WorldAddCameraRequest": "world_add_camera_request",
    "WorldAddSceneRequest": "world_add_scene_request",
    "WorldAddTimelineRequest": "world_add_timeline_request",
    "WorldCreateRequest": "world_create_request",
    "WorldDistanceRequest": "world_distance_request",
    "WorldDofResult": "world_dof_result",
    "WorldGenerateRequest": "world_generate_request",
    "WorldRequest": "world_request",
    "WorldSpaceResult": "world_space_result",
    "WorldTimeRequest": "world_time_request",
}


def __getattr__(name: str):
    module = _EXPORTS.get(name)
    if module is None:
        raise AttributeError(f"module {__name__!r} has no attribute {name!r}")
    return getattr(import_module(f".{module}", __name__), name)
