# coding: utf-8

# flake8: noqa
from importlib import import_module

_EXPORTS = {
    "Camera2dStateRequest": "camera2d_state_request",
    "Camera3dCreateRequest": "camera3d_create_request",
    "Camera3dLinearizeZRequest": "camera3d_linearize_z_request",
    "Camera3dOpacityAtRequest": "camera3d_opacity_at_request",
    "Camera3dStateRequest": "camera3d_state_request",
    "Camera3dToScreenSpaceRequest": "camera3d_to_screen_space_request",
    "Line2dCreateRequest": "line2d_create_request",
    "Line3dCreateRequest": "line3d_create_request",
    "Line3dExCreateRequest": "line3d_ex_create_request",
    "Mesh2dCreateRequest": "mesh2d_create_request",
    "Mesh3dCreateRequest": "mesh3d_create_request",
    "Node2dAddChildrenRequest": "node2d_add_children_request",
    "Node2dAddChildRequest": "node2d_add_child_request",
    "Node2dCreateRequest": "node2d_create_request",
    "Node2dTimeRangeRequest": "node2d_time_range_request",
    "Node3dAddChildrenRequest": "node3d_add_children_request",
    "Node3dAddChildRequest": "node3d_add_child_request",
    "Node3dCreateRequest": "node3d_create_request",
    "Node3dTimeRangeRequest": "node3d_time_range_request",
    "Object2dStateRequest": "object2d_state_request",
    "Object3dRotationFlipRequest": "object3d_rotation_flip_request",
    "Object3dStateRequest": "object3d_state_request",
    "OptionalWorldResult": "optional_world_result",
    "Scene2dAddChildrenRequest": "scene2d_add_children_request",
    "Scene2dAddChildRequest": "scene2d_add_child_request",
    "Scene2dAddTimelineRequest": "scene2d_add_timeline_request",
    "Scene2dCreateNodeRequest": "scene2d_create_node_request",
    "Scene2dGenerateRequest": "scene2d_generate_request",
    "Scene2dTimeRangeRequest": "scene2d_time_range_request",
    "Scene2dTimeRangeResult": "scene2d_time_range_result",
    "Scene3dAddChildrenRequest": "scene3d_add_children_request",
    "Scene3dAddChildRequest": "scene3d_add_child_request",
    "Scene3dAddTimelineRequest": "scene3d_add_timeline_request",
    "Scene3dGenerateRequest": "scene3d_generate_request",
    "Scene3dTimeRangeRequest": "scene3d_time_range_request",
    "Scene3dTimeRangeResult": "scene3d_time_range_result",
    "SceneCreateRequest": "scene_create_request",
    "SceneGenerateRequest": "scene_generate_request",
    "SceneListResult": "scene_list_result",
    "Sprite2dCreateRequest": "sprite2d_create_request",
    "Sprite3dCreateRequest": "sprite3d_create_request",
    "Triangle2dCreateRequest": "triangle2d_create_request",
    "Triangle3dCreateRequest": "triangle3d_create_request",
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
