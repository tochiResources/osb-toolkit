"""Text library: laying out glyphs into a layout and a 3D plane.

Run from the repository root:
    python examples/python/libraries/text.py
"""

from __future__ import annotations

import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parents[1]))

from shared.helpers import STATELESS

from osbtk.api.text_api import TextAPI
from osbtk.client import Text
from osbtk.client.options import TextLayoutOptions
from osbtk.models import GlyphAtlasInput, GlyphInput


def main() -> None:
    text_client = Text(TextAPI(STATELESS))
    atlas = GlyphAtlasInput(
        line_height=16,
        glyphs={
            "A": GlyphInput(
                sprite="sb/a.png",
                advance=12,
                width=10,
                height=12,
            ),
            "B": GlyphInput(
                sprite="sb/b.png",
                advance=11,
                width=10,
                height=12,
            ),
        },
    )
    layout = text_client.layout(TextLayoutOptions(atlas=atlas, text="AB"))
    plane = text_client.plane(TextLayoutOptions(atlas=atlas, text="AB"))

    print(
        {
            "layout": len(layout.glyphs),
            "plane": plane.kind.value if plane.kind is not None else None,
        }
    )


if __name__ == "__main__":
    main()
