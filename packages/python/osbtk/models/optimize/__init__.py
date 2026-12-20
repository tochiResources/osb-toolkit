# coding: utf-8

# flake8: noqa
from importlib import import_module

_EXPORTS = {
    "KeyframeSampling": "keyframe_sampling",
    "OptimizeOptions": "optimize_options",
    "OptimizeOsuStats": "optimize_osu_stats",
    "OptimizeStats": "optimize_stats",
}


def __getattr__(name: str):
    module = _EXPORTS.get(name)
    if module is None:
        raise AttributeError(f"module {__name__!r} has no attribute {name!r}")
    return getattr(import_module(f".{module}", __name__), name)
