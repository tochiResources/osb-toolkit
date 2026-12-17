# coding: utf-8

# flake8: noqa
from importlib import import_module

_EXPORTS = {
    "CommandKind": "command_kind",
    "CommandKindStats": "command_kind_stats",
    "CommandRequestKind": "command_request_kind",
    "CommandValue": "command_value",
    "CommandValueOneOf": "command_value_one_of",
    "CommandValueOneOf1": "command_value_one_of1",
    "CommandValueOneOf2": "command_value_one_of2",
    "ParameterType": "parameter_type",
    "ParameterValue": "parameter_value",
    "ParameterValueOneOf": "parameter_value_one_of",
    "ParameterValueOneOf1": "parameter_value_one_of1",
    "ParameterValueOneOf2": "parameter_value_one_of2",
    "StoryboardCommand": "storyboard_command",
    "StoryboardCommandKind": "storyboard_command_kind",
}


def __getattr__(name: str):
    module = _EXPORTS.get(name)
    if module is None:
        raise AttributeError(f"module {__name__!r} has no attribute {name!r}")
    return getattr(import_module(f".{module}", __name__), name)
