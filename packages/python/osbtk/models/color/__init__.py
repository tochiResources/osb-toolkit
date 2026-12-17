# coding: utf-8

# flake8: noqa
from importlib import import_module

_EXPORTS = {
    "Color4": "color4",
    "ColorApplyOp": "color_apply_op",
    "ColorName": "color_name",
    "ColorSpace": "color_space",
    "ColorStop": "color_stop",
    "LinearGradient": "linear_gradient",
    "RgbaColor": "rgba_color",
}


def __getattr__(name: str):
    module = _EXPORTS.get(name)
    if module is None:
        raise AttributeError(f"module {__name__!r} has no attribute {name!r}")
    return getattr(import_module(f".{module}", __name__), name)
