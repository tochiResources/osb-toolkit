"""Text: styled text rendered to PNGs, split into letters, words or lines,
and placed as storyboard sprites that can be animated one unit at a time.

Run from the repository root:
    python examples/python/libraries/text.py
"""

from __future__ import annotations

import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parents[1]))

from shared.helpers import create_temp_root, remove_tree

from osbtk import Generator, create_storyboard, client
from osbtk.models import (
    Color4,
    Glyph,
    GlyphAtlas,
    ImageColor,
    ImageOptions,
    OsbEasing,
    OsbOrigin,
    TextFont,
    TextUnit,
    Vector2,
)


def main() -> None:
    root = create_temp_root("libraries-text")
    black = ImageColor(r=0, g=0, b=0, a=255)
    try:
        # An empty font uses the built-in bitmap font; set family for a system font
        # or path for a font file. Effects apply to every rendered image.
        style = client.text.create_style(
            32,
            Color4.White,
            TextFont(),
            letterSpacing=2,
            effects=ImageOptions(
                outline=client.image.create_outline(2, black),
                dropShadow=client.image.create_drop_shadow(2, 2, 2, black),
            ),
        )
        metrics = client.text.measure("Hello osbTK", style)
        image = client.text.render("Hello osbTK", str(root / "title.png"), style)
        # One PNG per word, named by content so reruns reuse them.
        words = client.text.render_units(
            "Hello wide world", str(root / "words"), TextUnit.WORD, style, cleanup=True
        )

        # create_text returns a new group holding one sprite per letter, in reading order.
        result: dict[str, int] = {}

        def run(sb: Generator) -> None:
            sb.configure_context(None, mapsetPath=str(root))
            with sb.get_layer("Foreground").create_text(
                "HELLO", Vector2(x=320, y=240), TextUnit.LETTER, style, anchor=OsbOrigin.CENTRE
            ) as text:
                text.fade(0, 1)
                letters = text.sprites().sprites
                for index in range(len(letters)):
                    start = index * 80
                    with text.get_sprite(index) as letter:
                        letter.fade(OsbEasing.OUTQUAD, start, start + 300, 0, 1)
                        letter.move_y(OsbEasing.OUTBACK, start, start + 300, 260, 240)
                # A hard cut to another texture: the sprite ends and a new one continues.
                with text.get_sprite(0) as first:
                    first.switch_texture(1000, letters[1].texture_path)
                result["letters"] = len(letters)
            result["sprites"] = sb.sprite_count()

        create_storyboard(run)

        # Text can also be laid out from a prepared glyph atlas (one sprite per glyph).
        atlas = GlyphAtlas(
            line_height=16,
            glyphs={
                "A": Glyph(sprite="sb/a.png", advance=12, width=10, height=12),
                "B": Glyph(sprite="sb/b.png", advance=11, width=10, height=12),
            },
        )
        layout = client.text.layout("AB", atlas)

        print(
            {
                "size": [metrics.width, metrics.height],
                "image": [image.width, image.height],
                "words": [unit.text for unit in words.units],
                "layout": len(layout.glyphs),
                **result,
            }
        )
    finally:
        remove_tree(root)


if __name__ == "__main__":
    main()
