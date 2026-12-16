"""Core concepts: version, easing, origin vectors, bounds and raw math.

Run from the repository root:
    python examples/python/libraries/core.py
"""

from __future__ import annotations

import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parents[1]))

import shared.helpers  # noqa: F401  (adds bindings/python to sys.path)

from osbtk import client
from osbtk.client.options import (
    ApplyEasingOptions,
    EasingValueOptions,
    GetOriginVectorOptions,
    InScreenBoundsOptions,
    MathOptions,
)
from osbtk.models import CubicBezierEasing, Easing, OsbOrigin, Vector2


def main() -> None:
    version = client.version()
    eased = client.core.apply_easing(ApplyEasingOptions(easing=Easing.INQUAD, t=0.5))
    custom_eased = client.core.easing_value(
        EasingValueOptions(t=0.5, cubicBezier=CubicBezierEasing(0.42, 0, 0.58, 1))
    )
    origin_vector = client.core.get_origin_vector(
        GetOriginVectorOptions(origin=OsbOrigin.CENTRE, width=100, height=100)
    )
    in_bounds = client.core.in_screen_bounds(
        InScreenBoundsOptions(
            position=Vector2(x=427, y=240),
            size=Vector2(x=100, y=100),
            rotation=0,
            origin=origin_vector,
        )
    )
    math = client.core.math(
        MathOptions(
            name="vec2.add",
            args=[{"x": 1, "y": 2}, {"x": 3, "y": 4}],
        )
    )

    print(
        {
            "version": version,
            "eased": eased,
            "customEased": custom_eased,
            "originVector": origin_vector,
            "inBounds": in_bounds,
            "math": math.value,
        }
    )


if __name__ == "__main__":
    main()
