"""Subdivision library: tessellating a quad sprite against a projected grid.

Run from the repository root:
    python examples/python/libraries/subdivision.py
"""

from __future__ import annotations

import json
import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parents[1]))

from helpers import CAMERA_CONTEXT, STATELESS, attempt

from osbtk.api import SubdivisionAPI
from osbtk.client import Subdivision
from osbtk.client.options import SubdivisionOptions
from osbtk.models import SpriteProjection, Vector2


def main() -> None:
    projection = SpriteProjection.from_json(
        json.dumps({"mode": "grid", "slicesX": 2, "slicesY": 2})
    )

    subdivision = Subdivision

    # Split a sprite into a grid of smaller sprites, so each piece can be projected on its own (for
    # 3D or warps).
    subdivided = attempt(
        "Subdivision.sprite",
        lambda: subdivision.sprite(
            SubdivisionOptions(
                anchor=[0.5, 0.5],
                bitmapSize=Vector2(x=100, y=100),
                context=CAMERA_CONTEXT,
                projection=projection,
            )
        ),
    )

    print(
        {
            "subdivided": (
                subdivided["unavailable"] if isinstance(subdivided, dict) else len(subdivided.cells)
            )
        }
    )


if __name__ == "__main__":
    main()
