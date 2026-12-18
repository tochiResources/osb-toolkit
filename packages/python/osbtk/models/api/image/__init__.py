# coding: utf-8

# flake8: noqa
from importlib import import_module

_EXPORTS = {
    "AtlasRequest": "atlas_request",
    "AtlasResult": "atlas_result",
    "ImageAdjustRequest": "image_adjust_request",
    "ImageBevelCreateRequest": "image_bevel_create_request",
    "ImageBevelRequest": "image_bevel_request",
    "ImageColorCreateRequest": "image_color_create_request",
    "ImageDropShadowCreateRequest": "image_drop_shadow_create_request",
    "ImageDropShadowRequest": "image_drop_shadow_request",
    "ImageFilterRequest": "image_filter_request",
    "ImageGlowCreateRequest": "image_glow_create_request",
    "ImageGlowRequest": "image_glow_request",
    "ImageGradientMapCreateRequest": "image_gradient_map_create_request",
    "ImageGradientMapRequest": "image_gradient_map_request",
    "ImageOutlineCreateRequest": "image_outline_create_request",
    "ImageOutlineRequest": "image_outline_request",
    "ImagePatternCreateRequest": "image_pattern_create_request",
    "ImagePatternRequest": "image_pattern_request",
    "ImageProcessRequest": "image_process_request",
    "ImageResizeRequest": "image_resize_request",
    "RenderShapesRequest": "render_shapes_request",
}


def __getattr__(name: str):
    module = _EXPORTS.get(name)
    if module is None:
        raise AttributeError(f"module {__name__!r} has no attribute {name!r}")
    return getattr(import_module(f".{module}", __name__), name)
