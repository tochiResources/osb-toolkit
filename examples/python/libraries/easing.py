"""OsbEasing helper client: amplification, blending, remapping, sampling and generic call.

Run from the repository root:
    python examples/python/libraries/easing.py
"""

from __future__ import annotations

import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parents[1]))

from helpers import STATELESS

from osbtk.api import EasingAPI
from osbtk.client import Easing as EasingClient

from osbtk.client.options import (
    EasingAmplifyBezierOptions,
    EasingAmplifyEasingOptions,
    EasingBezierValueOptions,
    EasingBlendEasingOptions,
    EasingComposeEasingOptions,
    EasingMirrorEasingOptions,
    EasingPingPongEasingOptions,
    EasingRemapEasingOptions,
    EasingRepeatEasingOptions,
    EasingReverseEasingOptions,
    EasingSampleBezierOptions,
    EasingSampleEasingOptions,
    EasingStaggerEasingOptions,
    EasingStretchEasingOptions,
    HelperOptions,
)

from osbtk.models import OsbEasing, EasingSegment


def main() -> None:
    easing = EasingClient

    segments = [
        EasingSegment(
            **{
                "from": 0,
                "to": 0.5,
                "start": 0,
                "end": 0.5,
                "easing": OsbEasing.INQUAD,
            }
        ),
        EasingSegment(
            **{
                "from": 0.5,
                "to": 1,
                "start": 0.5,
                "end": 1,
                "easing": OsbEasing.OUTQUAD,
            }
        ),
    ]

    # Every helper evaluates an easing at progress `t` (0 to 1) and returns the eased value.
    # `amplify` exaggerates the curve by an amount.
    results = {
        "amplify": easing.amplify_easing(
            EasingAmplifyEasingOptions(easing=OsbEasing.INQUAD, t=0.5, amount=2)
        ),
        "amplifyBezier": easing.amplify_bezier(
            EasingAmplifyBezierOptions(
                x1=0.42,
                y1=0,
                x2=0.58,
                y2=1,
                t=0.5,
                amount=2,
            )
        ),

        # Cubic bezier easing from its two control points (x1, y1, x2, y2), like CSS `cubic-bezier`.
        "bezier": easing.bezier_value(
            EasingBezierValueOptions(x1=0.42, y1=0, x2=0.58, y2=1, t=0.5)
        ),

        # `blendEasing` mixes two easings by an amount; `composeEasing` feeds the inner easing's
        # result into the outer one.
        "blend": easing.blend_easing(
            EasingBlendEasingOptions(
                a=OsbEasing.INQUAD,
                b=OsbEasing.OUTQUAD,
                t=0.5,
                amount=0.5,
            )
        ),
        "call": easing.call(
            HelperOptions(
                name="easing.reverseEasing",
                input={"easing": "InQuad", "t": 0.5},
            )
        ),
        "compose": easing.compose_easing(
            EasingComposeEasingOptions(
                outer=OsbEasing.OUTQUAD,
                inner=OsbEasing.INQUAD,
                t=0.5,
            )
        ),

        # `mirrorEasing` plays the easing forward then back; `pingPongEasing` keeps bouncing past t
        # = 1; `repeatEasing` restarts it `count` times.
        "mirror": easing.mirror_easing(EasingMirrorEasingOptions(easing=OsbEasing.INQUAD, t=0.25)),
        "pingPong": easing.ping_pong_easing(
            EasingPingPongEasingOptions(easing=OsbEasing.INQUAD, t=0.75)
        ),

        # `remapEasing` builds one curve from segments, each mapping a slice of progress to a value
        # range with its own easing.
        "remap": easing.remap_easing(EasingRemapEasingOptions(segments=segments, t=0.5)),
        "repeat": easing.repeat_easing(
            EasingRepeatEasingOptions(easing=OsbEasing.INQUAD, t=1.25, count=2)
        ),
        "reverse": easing.reverse_easing(
            EasingReverseEasingOptions(easing=OsbEasing.INQUAD, t=0.25)
        ),

        # `sampleEasing` and `sampleBezier` return `count` evenly spaced values of the curve.
        "sample": easing.sample_easing(EasingSampleEasingOptions(easing=OsbEasing.INQUAD, count=5)),
        "sampleBezier": easing.sample_bezier(
            EasingSampleBezierOptions(
                x1=0.42,
                y1=0,
                x2=0.58,
                y2=1,
                count=5,
            )
        ),

        # `staggerEasing` gives the delay of item `index` when items start `step` ms apart;
        # `stretchEasing` evaluates the easing over a from..to range instead of 0..1.
        "stagger": easing.stagger_easing(EasingStaggerEasingOptions(index=3, step=100)),
        "stretch": easing.stretch_easing(
            EasingStretchEasingOptions(
                easing=OsbEasing.INQUAD,
                t=50,
                from_=0,
                to=100,
            )
        ),
    }

    print(results)


if __name__ == "__main__":
    main()
