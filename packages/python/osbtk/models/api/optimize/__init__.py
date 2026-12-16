# coding: utf-8

# flake8: noqa
from importlib import import_module

_EXPORTS = {
    "ExportOsbRequest": "export_osb_request",
    "ExportStoryboardRequest": "export_storyboard_request",
    "OptimizeOsuRequest": "optimize_osu_request",
    "OptimizeOsuResult": "optimize_osu_result",
    "OptimizeRequest": "optimize_request",
    "OptimizeResult": "optimize_result",
    "OptimizeStoryboardRequest": "optimize_storyboard_request",
}


def __getattr__(name: str):
    module = _EXPORTS.get(name)
    if module is None:
        raise AttributeError(f"module {__name__!r} has no attribute {name!r}")
    return getattr(import_module(f".{module}", __name__), name)
