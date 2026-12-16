# coding: utf-8

# flake8: noqa
from importlib import import_module

_EXPORTS = {
    "Mapset": "mapset",
    "Timeline": "timeline",
    "TimelineClip": "timeline_clip",
    "TimelineClipItem": "timeline_clip_item",
    "TimelineContext": "timeline_context",
    "TimelineContextInfo": "timeline_context_info",
    "TimelineKey": "timeline_key",
    "TimelineTree": "timeline_tree",
}


def __getattr__(name: str):
    module = _EXPORTS.get(name)
    if module is None:
        raise AttributeError(f"module {__name__!r} has no attribute {name!r}")
    return getattr(import_module(f".{module}", __name__), name)
