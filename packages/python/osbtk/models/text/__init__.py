# coding: utf-8

# flake8: noqa
from importlib import import_module

_EXPORTS = {
    "Glyph": "glyph",
    "GlyphAtlas": "glyph_atlas",
    "PlacedGlyphOutput": "placed_glyph_output",
    "TextAlign": "text_align",
    "TextCaps": "text_caps",
    "TextDirection": "text_direction",
    "TextFont": "text_font",
    "TextGlyph": "text_glyph",
    "TextImage": "text_image",
    "TextJustify": "text_justify",
    "TextKernRun": "text_kern_run",
    "TextLine": "text_line",
    "TextMetrics": "text_metrics",
    "TextOptions": "text_options",
    "TextStyle": "text_style",
    "TextStyleRun": "text_style_run",
    "TextUnit": "text_unit",
    "TextUnitImage": "text_unit_image",
}


def __getattr__(name: str):
    module = _EXPORTS.get(name)
    if module is None:
        raise AttributeError(f"module {__name__!r} has no attribute {name!r}")
    return getattr(import_module(f".{module}", __name__), name)
