# coding: utf-8

# flake8: noqa
from importlib import import_module

_EXPORTS = {
    "Channel2d": "channel2d",
    "ChannelKeyframe": "channel_keyframe",
    "Keyframe1": "keyframe1",
    "Keyframe2": "keyframe2",
    "Keyframe3": "keyframe3",
    "Keyframe4": "keyframe4",
    "KeyframeTransformValue": "keyframe_transform_value",
}


def __getattr__(name: str):
    module = _EXPORTS.get(name)
    if module is None:
        raise AttributeError(f"module {__name__!r} has no attribute {name!r}")
    return getattr(import_module(f".{module}", __name__), name)
