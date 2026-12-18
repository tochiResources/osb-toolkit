# coding: utf-8

# flake8: noqa
from importlib import import_module

_EXPORTS = {
    "Glyph": "glyph",
    "GlyphAtlas": "glyph_atlas",
    "PlacedGlyphOutput": "placed_glyph_output",
    "TextAlign": "text_align",
    "TextDirection": "text_direction",
    "TextFont": "text_font",
    "TextGlyph": "text_glyph",
    "TextGroup": "text_group",
    "TextImage": "text_image",
    "TextLine": "text_line",
    "TextMetrics": "text_metrics",
    "TextOptions": "text_options",
    "TextSprite": "text_sprite",
    "TextStyle": "text_style",
    "TextUnit": "text_unit",
    "TextUnitImage": "text_unit_image",
}


def __getattr__(name: str):
    module = _EXPORTS.get(name)
    if module is None:
        raise AttributeError(f"module {__name__!r} has no attribute {name!r}")
    return getattr(import_module(f".{module}", __name__), name)
