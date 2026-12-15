"""Procedural library: generating projected sprite cells from a source bitmap.

Run from the repository root:
    python examples/python/libraries/procedural.py
"""

from __future__ import annotations

import json
import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parents[1]))

from shared.helpers import (
    CAMERA_CONTEXT,
    STATELESS,
    attempt,
    create_temp_root,
    remove_tree,
)

from osbtk import osb
from osbtk.api.procedural_api import ProceduralAPI
from osbtk.client import Procedural
from osbtk.client.options import RenderShapesOptions, SpriteGenerateOptions
from osbtk.models import (
    RgbaColor,
    Shape,
    ShapeKind,
    SpriteProjectionInput,
    Vector2,
)


def main() -> None:
    root = create_temp_root("libraries-procedural")
    shape_output = root / "shape.png"
    projection = SpriteProjectionInput.from_json(
        json.dumps({"mode": "grid", "slicesX": 2, "slicesY": 2})
    )

    try:
        def run_procedural() -> object:
            osb.image_gen.render_shapes(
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
                )
            )
            procedural = Procedural(ProceduralAPI(STATELESS))
            return procedural.generate(
                SpriteGenerateOptions(
                    anchor=[0.5, 0.5],
                    bitmapSize=Vector2(x=100, y=100),
                    context=CAMERA_CONTEXT,
                    projection=projection,
                    sourcePath=str(shape_output),
                    outDir=str(root / "procedural"),
                )
            )

        procedural = attempt("Procedural.generate", run_procedural)

        print(
            {
                "procedural": (
                    procedural["unavailable"]
                    if isinstance(procedural, dict)
                    else len(procedural.cells)
                )
            }
        )
    finally:
        remove_tree(root)


if __name__ == "__main__":
    main()
