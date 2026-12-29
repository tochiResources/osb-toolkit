# coding: utf-8

# flake8: noqa
from importlib import import_module

_EXPORTS = {
    "OriginGetOriginVectorRequest": "origin_get_origin_vector_request",
    "OriginInScreenBoundsRequest": "origin_in_screen_bounds_request",
    "OriginResolveAnchor3dRequest": "origin_resolve_anchor3d_request",
    "OriginResolveAnchorRequest": "origin_resolve_anchor_request",
}


def __getattr__(name: str):
    module = _EXPORTS.get(name)
    if module is None:
        raise AttributeError(f"module {__name__!r} has no attribute {name!r}")
    return getattr(import_module(f".{module}", __name__), name)
