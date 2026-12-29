# coding: utf-8

# flake8: noqa
from importlib import import_module

_EXPORTS = {
    "KeyframesResult": "keyframes_result",
    "OptimizeOsuRequest": "optimize_osu_request",
    "OptimizeOsuResult": "optimize_osu_result",
    "OptimizeReduceCommandsRequest": "optimize_reduce_commands_request",
    "OptimizeReduceCommandsResult": "optimize_reduce_commands_result",
    "OptimizeReduceKeyframesRequest": "optimize_reduce_keyframes_request",
    "OptimizeRequest": "optimize_request",
    "OptimizeResult": "optimize_result",
    "OptimizeSmoothKeyframesRequest": "optimize_smooth_keyframes_request",
    "OptimizeStoryboardRequest": "optimize_storyboard_request",
}


def __getattr__(name: str):
    module = _EXPORTS.get(name)
    if module is None:
        raise AttributeError(f"module {__name__!r} has no attribute {name!r}")
    return getattr(import_module(f".{module}", __name__), name)
