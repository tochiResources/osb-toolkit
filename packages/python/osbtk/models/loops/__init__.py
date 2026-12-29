# coding: utf-8

# flake8: noqa
from importlib import import_module

_EXPORTS = {
    "LoopDetectionOutput": "loop_detection_output",
    "LoopSample": "loop_sample",
}


def __getattr__(name: str):
    module = _EXPORTS.get(name)
    if module is None:
        raise AttributeError(f"module {__name__!r} has no attribute {name!r}")
    return getattr(import_module(f".{module}", __name__), name)
