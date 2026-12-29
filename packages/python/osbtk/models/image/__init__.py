# coding: utf-8

# flake8: noqa
from importlib import import_module

_EXPORTS = {
    "AtlasFrame": "atlas_frame",
    "BitmapInfo": "bitmap_info",
    "FillRule": "fill_rule",
    "GradientFill": "gradient_fill",
    "GradientKind": "gradient_kind",
    "GradientStop": "gradient_stop",
    "ImageBevel": "image_bevel",
    "ImageColor": "image_color",
    "ImageCrop": "image_crop",
    "ImageDropShadow": "image_drop_shadow",
    "ImageGlow": "image_glow",
    "ImageGradientMap": "image_gradient_map",
    "ImageInfo": "image_info",
    "ImageOptions": "image_options",
    "ImageOutline": "image_outline",
    "ImagePattern": "image_pattern",
    "ImagePatternKind": "image_pattern_kind",
    "LineCap": "line_cap",
    "LineJoin": "line_join",
    "PatternFill": "pattern_fill",
    "Shape": "shape",
    "ShapeKind": "shape_kind",
    "ShapePatternKind": "shape_pattern_kind",
}


def __getattr__(name: str):
    module = _EXPORTS.get(name)
    if module is None:
        raise AttributeError(f"module {__name__!r} has no attribute {name!r}")
    return getattr(import_module(f".{module}", __name__), name)
