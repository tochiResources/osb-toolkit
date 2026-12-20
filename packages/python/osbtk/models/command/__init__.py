# coding: utf-8

# flake8: noqa
from importlib import import_module

_EXPORTS = {
    "CommandKind": "command_kind",
    "CommandKindStats": "command_kind_stats",
    "CommandRequestKind": "command_request_kind",
    "CommandValue": "command_value",
    "CommandValueColor": "command_value_color",
    "CommandValueNone": "command_value_none",
    "CommandValueParameter": "command_value_parameter",
    "CommandValueScalar": "command_value_scalar",
    "CommandValueVector2": "command_value_vector2",
    "ParameterType": "parameter_type",
    "ParameterValue": "parameter_value",
    "ParameterValueAdditive": "parameter_value_additive",
    "ParameterValueFlipHorizontal": "parameter_value_flip_horizontal",
    "ParameterValueFlipVertical": "parameter_value_flip_vertical",
    "StoryboardCommand": "storyboard_command",
    "StoryboardCommandKind": "storyboard_command_kind",
}


def __getattr__(name: str):
    module = _EXPORTS.get(name)
    if module is None:
        raise AttributeError(f"module {__name__!r} has no attribute {name!r}")
    return getattr(import_module(f".{module}", __name__), name)
