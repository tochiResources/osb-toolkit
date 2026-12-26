# coding: utf-8

# flake8: noqa
from importlib import import_module

_EXPORTS = {
    "ImportOsbRequest": "import_osb_request",
    "ImportOsbResult": "import_osb_result",
    "ParseBytesRequest": "parse_bytes_request",
    "ParseObjRequest": "parse_obj_request",
    "ParseOsbResult": "parse_osb_result",
    "ParseStoryboardRequest": "parse_storyboard_request",
}


def __getattr__(name: str):
    module = _EXPORTS.get(name)
    if module is None:
        raise AttributeError(f"module {__name__!r} has no attribute {name!r}")
    return getattr(import_module(f".{module}", __name__), name)
