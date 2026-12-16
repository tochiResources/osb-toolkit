"""Image and ImageGen libraries: shape rendering, processing, info and atlases.

Run from the repository root:
    python examples/python/libraries/image.py
"""

from __future__ import annotations

import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parents[1]))

from shared.helpers import attempt, create_temp_root, remove_tree

from osbtk import client
from osbtk.client.options import (
    AtlasOptions,
    ImageProcessOptions,
    PathOptions,
    RenderShapesOptions,
)
from osbtk.models import (
    ImageOptions,
    RgbaColor,
    Shape,
    ShapeKind,
    Vector2,
)


def main() -> None:
    root = create_temp_root("libraries-image")
    shape_output = root / "shape.png"
    processed_path = root / "processed.png"

    try:
        def render_and_process() -> dict[str, object]:
            rendered = client.image_gen.render_shapes(
                RenderShapesOptions(
                    width=32,
                    height=32,
                    output=str(shape_output),
                    shapes=[
                        Shape(
                            kind=ShapeKind.RECT,
                            center=Vector2(x=16, y=16),
                            size=Vector2(x=16, y=16),
                            fill=RgbaColor(r=255, g=80, b=40, a=255),
                        )
                    ],
                    background=RgbaColor(r=0, g=0, b=0, a=0),
                    supersample=2,
                )
            )
            processed = client.image.process(
                ImageProcessOptions(
                    path=str(shape_output),
                    output=str(processed_path),
                    options=ImageOptions(grayscale=True),
                )
            )
            info = client.image.info(PathOptions(path=str(processed_path)))
            atlas = client.image_gen.pack_atlas(
                AtlasOptions(
                    maxWidth=64,
                    output=str(root / "atlas.png"),
                    paths=[str(shape_output), str(processed_path)],
                    padding=1,
                )
            )
            return {
                "rendered": rendered.width,
                "processed": processed.format,
                "info": info.width,
                "atlas": {
                    "width": atlas.width,
                    "height": atlas.height,
                    "frames": len(atlas.frames),
                },
            }

        results = attempt("Image/ImageGen", render_and_process)
        print(results)
    finally:
        remove_tree(root)


if __name__ == "__main__":
    main()
