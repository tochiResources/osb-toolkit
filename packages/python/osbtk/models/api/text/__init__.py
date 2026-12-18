# coding: utf-8

# flake8: noqa
from importlib import import_module

_EXPORTS = {
    "Layer2dTextCreateRequest": "layer2d_text_create_request",
    "Layer3dTextCreateRequest": "layer3d_text_create_request",
    "LayerTextCreateRequest": "layer_text_create_request",
    "TextLayoutRequest": "text_layout_request",
    "TextLayoutResult": "text_layout_result",
    "TextMeasureRequest": "text_measure_request",
    "TextRenderRequest": "text_render_request",
    "TextRequest": "text_request",
    "TextStyleCreateRequest": "text_style_create_request",
    "TextUnitsRequest": "text_units_request",
    "TextUnitsResult": "text_units_result",
}


def __getattr__(name: str):
    module = _EXPORTS.get(name)
    if module is None:
        raise AttributeError(f"module {__name__!r} has no attribute {name!r}")
    return getattr(import_module(f".{module}", __name__), name)
