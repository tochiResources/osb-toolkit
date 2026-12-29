# coding: utf-8

# flake8: noqa
from importlib import import_module

_EXPORTS = {
    "ArcRequest": "arc_request",
    "BooleanRequest": "boolean_request",
    "ContourListResult": "contour_list_result",
    "CurveDistanceRequest": "curve_distance_request",
    "CurveOffsetRequest": "curve_offset_request",
    "CurvePointRequest": "curve_point_request",
    "CurveRequest": "curve_request",
    "CurveSampleRequest": "curve_sample_request",
    "EllipseRequest": "ellipse_request",
    "FitRequest": "fit_request",
    "FitResult": "fit_result",
    "LineIntersectRequest": "line_intersect_request",
    "OptionalPointResult": "optional_point_result",
    "PathRequest": "path_request",
    "PointListResult": "point_list_result",
    "SimplifyRequest": "simplify_request",
    "StrokeRequest": "stroke_request",
}


def __getattr__(name: str):
    module = _EXPORTS.get(name)
    if module is None:
        raise AttributeError(f"module {__name__!r} has no attribute {name!r}")
    return getattr(import_module(f".{module}", __name__), name)
