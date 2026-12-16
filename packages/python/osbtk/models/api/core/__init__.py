# coding: utf-8

# flake8: noqa
from importlib import import_module

_EXPORTS = {
    "BoolResult": "bool_result",
    "ErrorResult": "error_result",
    "GetOriginVectorRequest": "get_origin_vector_request",
    "HelperRequest": "helper_request",
    "HelperResult": "helper_result",
    "InScreenBoundsRequest": "in_screen_bounds_request",
    "IntResult": "int_result",
    "MathRequest": "math_request",
    "MathResult": "math_result",
    "NumberListResult": "number_list_result",
    "OkResult": "ok_result",
    "OriginGetOriginVectorRequest": "origin_get_origin_vector_request",
    "OriginInScreenBoundsRequest": "origin_in_screen_bounds_request",
    "OriginResolveAnchor3dRequest": "origin_resolve_anchor3d_request",
    "OriginResolveAnchorRequest": "origin_resolve_anchor_request",
    "RandomIntRequest": "random_int_request",
    "RandomRequest": "random_request",
    "RandomResult": "random_result",
    "RandomSeedRequest": "random_seed_request",
    "ScalarResult": "scalar_result",
    "SeedResult": "seed_result",
    "StringResult": "string_result",
    "Vector2Result": "vector2_result",
    "Vector3ListResult": "vector3_list_result",
    "Vector3Result": "vector3_result",
    "VersionResult": "version_result",
}


def __getattr__(name: str):
    module = _EXPORTS.get(name)
    if module is None:
        raise AttributeError(f"module {__name__!r} has no attribute {name!r}")
    return getattr(import_module(f".{module}", __name__), name)
