"""Image and ImageGen libraries: shapes, effects, processing, info and atlases.

Run from the repository root:
    python examples/python/libraries/image.py
"""

from __future__ import annotations

import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parents[1]))

from helpers import attempt, create_temp_root, remove_tree

from osbtk import client

from osbtk.models import (
    ImageColor,
    ImageOptions,
    ImagePatternKind,
    RgbaColor,
    Shape,
    ShapeKind,
    Vector2,
)

BLACK = ImageColor(r=0, g=0, b=0, a=255)
WHITE = ImageColor(r=255, g=255, b=255, a=255)


def main() -> None:
    root = create_temp_root("libraries-image")
    shape = str(root / "shape.png")

    def out(name: str) -> str:
        return str(root / f"{name}.png")

    try:

        def render_and_process() -> dict[str, object]:
            # Draw a shape to a PNG to work on.
            rendered = client.image_gen.render_shapes(
                64,
                64,
                [
                    Shape(
                        kind=ShapeKind.RECT,
                        center=Vector2(x=32, y=32),
                        size=Vector2(x=32, y=32),
                        fill=RgbaColor(r=255, g=80, b=40, a=255),
                    )
                ],
                shape,
                RgbaColor(r=0, g=0, b=0, a=0),
                supersample=2,
            )

            # Each effect has its own operation: source, output, then the effect's values.
            effects = [
                client.image.glow(shape, out("glow"), 6, ImageColor(r=255, g=200, b=80, a=255)),
                client.image.drop_shadow(shape, out("shadow"), 3, 3, 4, BLACK),
                client.image.outline(shape, out("outline"), 2, WHITE),
                client.image.bevel(shape, out("bevel"), 160, WHITE, BLACK),
                client.image.gradient_map(shape, out("mapped"), BLACK, WHITE),
                client.image.pattern(
                    shape, out("pattern"), ImagePatternKind.STRIPES, 4, WHITE, 0.3
                ),
                client.image.blur(shape, out("blur"), 2),
            ]

            resized = client.image.resize(shape, out("small"), 16, None)

            # Effect values can also be built once and combined in a single process call.
            options = ImageOptions(
                outline=client.image.create_outline(1, BLACK),
                dropShadow=client.image.create_drop_shadow(2, 2, 3, BLACK),
                grayscale=True,
            )

            processed = client.image.process(shape, out("processed"), options)
            info = client.image.info(out("processed"))

            # Pack several images into one atlas texture, with the position of each.
            atlas = client.image_gen.pack_atlas(
                [shape, out("glow"), out("shadow")], out("atlas"), 256
            )

            return {
                "rendered": rendered.width,
                "effects": [image.width for image in effects],
                "resized": [resized.width, resized.height],
                "processed": processed.format,
                "info": info.width,
                "atlasFrames": len(atlas.frames),
            }

        results = attempt("Image/ImageGen", render_and_process)
        print(results)
    finally:
        remove_tree(root)


if __name__ == "__main__":
    main()
