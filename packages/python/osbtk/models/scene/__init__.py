# coding: utf-8

# flake8: noqa
from importlib import import_module

_EXPORTS = {
    "BakedCommand": "baked_command",
    "BakedSprite": "baked_sprite",
    "BakedStoryboard": "baked_storyboard",
    "BakedValue": "baked_value",
    "BakedValueOneOf": "baked_value_one_of",
    "BakedValueOneOf1": "baked_value_one_of1",
    "BakedValueOneOf2": "baked_value_one_of2",
    "BakeOptions": "bake_options",
    "Camera2d": "camera2d",
    "Camera2dState": "camera2d_state",
    "Camera3d": "camera3d",
    "Camera3dKind": "camera3d_kind",
    "Camera3dState": "camera3d_state",
    "DimensionKind": "dimension_kind",
    "Line2d": "line2d",
    "Mesh2d": "mesh2d",
    "MeshFace": "mesh_face",
    "Node2d": "node2d",
    "Node2dChild": "node2d_child",
    "Node3d": "node3d",
    "Node3dChild": "node3d_child",
    "Node3dKind": "node3d_kind",
    "Object2dState": "object2d_state",
    "Object3dState": "object3d_state",
    "Scene": "scene",
    "Scene2d": "scene2d",
    "Scene3d": "scene3d",
    "SceneCameraValue": "scene_camera_value",
    "SorterType": "sorter_type",
    "Sprite2d": "sprite2d",
    "Transform2d": "transform2d",
    "TransformTimeline2d": "transform_timeline2d",
    "TransformTimeline3d": "transform_timeline3d",
    "Triangle2d": "triangle2d",
    "World": "world",
    "WorldSpace": "world_space",
}


def __getattr__(name: str):
    module = _EXPORTS.get(name)
    if module is None:
        raise AttributeError(f"module {__name__!r} has no attribute {name!r}")
    return getattr(import_module(f".{module}", __name__), name)
