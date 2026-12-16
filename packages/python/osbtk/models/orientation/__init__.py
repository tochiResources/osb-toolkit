# coding: utf-8

# flake8: noqa
from importlib import import_module

_EXPORTS = {
    "AxisAnchor": "axis_anchor",
    "BillboardKind": "billboard_kind",
    "LegacyAxis": "legacy_axis",
    "ProjectionContext": "projection_context",
    "SpriteOrientation": "sprite_orientation",
    "SpriteOrientationOneOf": "sprite_orientation_one_of",
    "SpriteOrientationOneOf1": "sprite_orientation_one_of1",
    "SpriteOrientationOneOf2": "sprite_orientation_one_of2",
    "SpriteOrientationOneOf3": "sprite_orientation_one_of3",
    "SpriteOrientationOneOf4": "sprite_orientation_one_of4",
    "SpriteOrientationOneOf5": "sprite_orientation_one_of5",
    "SpriteProjection": "sprite_projection",
    "SpriteProjectionOneOf": "sprite_projection_one_of",
    "SpriteProjectionOneOf1": "sprite_projection_one_of1",
    "SpriteProjectionOneOf2": "sprite_projection_one_of2",
    "SpriteProjectionOneOf3": "sprite_projection_one_of3",
    "UpAxis": "up_axis",
}


def __getattr__(name: str):
    module = _EXPORTS.get(name)
    if module is None:
        raise AttributeError(f"module {__name__!r} has no attribute {name!r}")
    return getattr(import_module(f".{module}", __name__), name)
