# coding: utf-8

# flake8: noqa
from importlib import import_module

_EXPORTS = {
    "AxisAnchor": "axis_anchor",
    "BillboardKind": "billboard_kind",
    "LegacyAxis": "legacy_axis",
    "ProjectionContext": "projection_context",
    "SpriteOrientation": "sprite_orientation",
    "SpriteOrientationAutoFlip": "sprite_orientation_auto_flip",
    "SpriteOrientationBillboard": "sprite_orientation_billboard",
    "SpriteOrientationFree": "sprite_orientation_free",
    "SpriteOrientationHybrid": "sprite_orientation_hybrid",
    "SpriteOrientationLegacy": "sprite_orientation_legacy",
    "SpriteOrientationMesh": "sprite_orientation_mesh",
    "SpriteProjection": "sprite_projection",
    "SpriteProjectionAdaptive": "sprite_projection_adaptive",
    "SpriteProjectionAffine": "sprite_projection_affine",
    "SpriteProjectionGrid": "sprite_projection_grid",
    "SpriteProjectionStrips": "sprite_projection_strips",
    "UpAxis": "up_axis",
}


def __getattr__(name: str):
    module = _EXPORTS.get(name)
    if module is None:
        raise AttributeError(f"module {__name__!r} has no attribute {name!r}")
    return getattr(import_module(f".{module}", __name__), name)
