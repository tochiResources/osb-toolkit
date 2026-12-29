"""Core concepts: version, easing, origin vectors, bounds and typed math.

Run from the repository root:
    python examples/python/libraries/core.py
"""

from __future__ import annotations

import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parents[1]))

import helpers  # noqa: F401  (adds packages/python to sys.path)

from osbtk import client

from osbtk.client.options import (
    ApplyEasingOptions,
    EasingValueOptions,
    OriginGetOriginVectorOptions,
    OriginInScreenBoundsOptions,
)

from osbtk.models import Color4, CubicBezierEasing, OsbEasing, OsbOrigin, Vector2


def main() -> None:
    version = client.version()

    # Evaluate a named easing, or a custom cubic bezier one, at a progress from 0 to 1.
    eased = client.easing.apply_easing(ApplyEasingOptions(easing=OsbEasing.INQUAD, t=0.5))

    custom_eased = client.easing.easing_value(
        EasingValueOptions(t=0.5, easing=CubicBezierEasing(0.42, 0, 0.58, 1))
    )

    # Origins: the offset an origin puts on a sprite of a given size, and whether a sprite is on
    # screen.
    origin_vector = client.origin.get_origin_vector(
        OriginGetOriginVectorOptions(origin=OsbOrigin.CENTRE, width=100, height=100)
    )

    in_bounds = client.origin.in_screen_bounds(
        OriginInScreenBoundsOptions(
            position=Vector2(x=427, y=240),
            size=Vector2(x=100, y=100),
            rotation=0,
            origin=origin_vector,
        )
    )
    # Scalar helpers live on math; vectors and colors have their own classes.
    math = {
        "clamp": client.math.clamp(5, 0, 1),
        "vec2Add": client.vector2.add(Vector2(1, 2), Vector2(3, 4)),
        "vec2Dot": Vector2(1, 2).dot(Vector2(3, 4)),
        "vec2Length": Vector2(3, 4).length,
        "colorLerp": client.color.lerp(Color4.Red, Color4.Blue, 0.5),
        "colorMix": Color4.Red.lerp(Color4.Blue, 0.5),
        "pi": client.math.PI,
    }

    print(
        {
            "version": version,
            "eased": eased,
            "customEased": custom_eased,
            "originVector": origin_vector,
            "inBounds": in_bounds,
            "math": math,
        }
    )


if __name__ == "__main__":
    main()
