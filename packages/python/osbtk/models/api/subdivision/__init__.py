# coding: utf-8

# flake8: noqa
from importlib import import_module

_EXPORTS = {
    "SubdivisionRequest": "subdivision_request",
    "SubdivisionResult": "subdivision_result",
}


def __getattr__(name: str):
    module = _EXPORTS.get(name)
    if module is None:
        raise AttributeError(f"module {__name__!r} has no attribute {name!r}")
    return getattr(import_module(f".{module}", __name__), name)
