# coding: utf-8

# flake8: noqa
from importlib import import_module

_EXPORTS = {
    "BakedCommand": "baked_command",
    "BakedSprite": "baked_sprite",
    "BakedStoryboard": "baked_storyboard",
    "BakedValue": "baked_value",
    "BakedValueColor": "baked_value_color",
    "BakedValueScalar": "baked_value_scalar",
    "BakedValueVector2": "baked_value_vector2",
    "BakeOptions": "bake_options",
    "Camera2d": "camera2d",
    "Camera2dInfo": "camera2d_info",
    "Camera2dState": "camera2d_state",
    "Camera3d": "camera3d",
    "Camera3dInfo": "camera3d_info",
    "Camera3dKind": "camera3d_kind",
    "Camera3dState": "camera3d_state",
    "DimensionKind": "dimension_kind",
    "OcclusionMethod": "occlusion_method",
    "OcclusionOptions": "occlusion_options",
    "Scene": "scene",
    "Scene2d": "scene2d",
    "Scene2dInfo": "scene2d_info",
    "Scene2dState": "scene2d_state",
    "Scene3d": "scene3d",
    "Scene3dInfo": "scene3d_info",
    "Scene3dState": "scene3d_state",
    "SceneCameraValue": "scene_camera_value",
    "World": "world",
    "WorldSpace": "world_space",
}


def __getattr__(name: str):
    module = _EXPORTS.get(name)
    if module is None:
        raise AttributeError(f"module {__name__!r} has no attribute {name!r}")
    return getattr(import_module(f".{module}", __name__), name)
