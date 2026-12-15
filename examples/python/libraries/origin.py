"""Origin helper client: vectors, bounds, anchor resolution and 3D anchors.

Run from the repository root:
    python examples/python/libraries/origin.py
"""

from __future__ import annotations

import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parents[1]))

from shared.helpers import STATELESS

from osbtk.api.origin_api import OriginAPI
from osbtk.client import Origin
from osbtk.client.options import HelperOptions, OriginHelperOptions
from osbtk.models import OsbOrigin, Vector2, Vector3


def main() -> None:
    origin = Origin(OriginAPI(STATELESS))
    results = {
        "call": origin.call(
            HelperOptions(
                name="origin.resolveAnchor",
                input={
                    "origin": "Centre",
                    "anchorOffset": {"x": 10, "y": -5},
                    "width": 100,
                    "height": 100,
                },
            )
        ),
        "getOriginVector": origin.get_origin_vector(
            OriginHelperOptions(origin=OsbOrigin.CENTRE, width=100, height=100)
        ),
        "inScreenBounds": origin.in_screen_bounds(
            OriginHelperOptions(
                position=Vector2(x=427, y=240),
                size=Vector2(x=100, y=100),
                rotation=0,
                originOffset=Vector2(x=50, y=50),
            )
        ),
        "resolveAnchor": origin.resolve_anchor(
            OriginHelperOptions(
                origin=OsbOrigin.CENTRE,
                anchor=Vector3(x=10, y=-5, z=0),
                width=100,
                height=100,
            )
        ),
        "resolveAnchor3d": origin.resolve_anchor3d(
            OriginHelperOptions(
                origin=OsbOrigin.CENTRE,
                anchor=Vector3(x=10, y=-5, z=42),
                width=100,
                height=100,
            )
        ),
    }

    print(results)


if __name__ == "__main__":
    main()
