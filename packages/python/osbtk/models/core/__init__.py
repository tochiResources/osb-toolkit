# coding: utf-8

# flake8: noqa
from importlib import import_module

_EXPORTS = {
    "Box2": "box2",
    "FilesystemContext": "filesystem_context",
    "Matrix4": "matrix4",
    "MemoryLimits": "memory_limits",
    "MemoryRelease": "memory_release",
    "MemoryUsage": "memory_usage",
    "OsbLayer": "osb_layer",
    "OsbLoopType": "osb_loop_type",
    "OsbOrigin": "osb_origin",
    "Quaternion": "quaternion",
    "Vector2": "vector2",
    "Vector3": "vector3",
    "Vector4": "vector4",
}


def __getattr__(name: str):
    module = _EXPORTS.get(name)
    if module is None:
        raise AttributeError(f"module {__name__!r} has no attribute {name!r}")
    return getattr(import_module(f".{module}", __name__), name)
