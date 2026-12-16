# coding: utf-8

# flake8: noqa
from importlib import import_module

_EXPORTS = {
    "AtlasRequest": "atlas_request",
    "AtlasResult": "atlas_result",
    "ImageProcessRequest": "image_process_request",
    "RenderShapesRequest": "render_shapes_request",
}


def __getattr__(name: str):
    module = _EXPORTS.get(name)
    if module is None:
        raise AttributeError(f"module {__name__!r} has no attribute {name!r}")
    return getattr(import_module(f".{module}", __name__), name)
