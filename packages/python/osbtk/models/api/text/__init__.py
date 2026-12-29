# coding: utf-8

# flake8: noqa
from importlib import import_module

_EXPORTS = {
    "Layer2dAutopilotCursorCreateRequest": "layer2d_autopilot_cursor_create_request",
    "Layer2dHitobjectsCreateRequest": "layer2d_hitobjects_create_request",
    "Layer2dSpinnerCreateRequest": "layer2d_spinner_create_request",
    "Layer2dTextCreateRequest": "layer2d_text_create_request",
    "Layer3dAutopilotCursorCreateRequest": "layer3d_autopilot_cursor_create_request",
    "Layer3dHitobjectsCreateRequest": "layer3d_hitobjects_create_request",
    "Layer3dSpinnerCreateRequest": "layer3d_spinner_create_request",
    "Layer3dTextCreateRequest": "layer3d_text_create_request",
    "LayerAutopilotCursorCreateRequest": "layer_autopilot_cursor_create_request",
    "LayerHitobjectsCreateRequest": "layer_hitobjects_create_request",
    "LayerSpinnerCreateRequest": "layer_spinner_create_request",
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
