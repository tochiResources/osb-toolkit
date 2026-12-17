"""Core concepts: version, easing, origin vectors, bounds and typed math.

Run from the repository root:
    python examples/python/libraries/core.py
"""

from __future__ import annotations

import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parents[1]))

import shared.helpers  # noqa: F401  (adds packages/python to sys.path)

from osbtk import client
from osbtk.client.options import (
    ApplyEasingOptions,
    EasingValueOptions,
    OriginGetOriginVectorOptions,
    OriginInScreenBoundsOptions,
    MathClampOptions,
    MathColorLerpOptions,
    MathVec2AddOptions,
)
from osbtk.models import Color4, CubicBezierEasing, OsbEasing, OsbOrigin, Vector2


def main() -> None:
    version = client.version()
    eased = client.easing.apply_easing(ApplyEasingOptions(easing=OsbEasing.INQUAD, t=0.5))
    custom_eased = client.easing.easing_value(
        EasingValueOptions(t=0.5, easing=CubicBezierEasing(0.42, 0, 0.58, 1))
    )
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
    math = {
        "clamp": client.math.clamp(MathClampOptions(value=5, min=0, max=1)),
        "vec2Add": client.math.vec2_add(
            MathVec2AddOptions(
                a=Vector2(1, 2),
                b=Vector2(3, 4),
            )
        ),
        "vec2Dot": Vector2(1, 2).dot(Vector2(3, 4)),
        "vec2Length": Vector2(3, 4).length,
        "colorLerp": client.math.color_lerp(
            MathColorLerpOptions(
                a=Color4.Red,
                b=Color4.Blue,
                t=0.5,
            )
        ),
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
