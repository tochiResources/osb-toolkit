"""Easing helper client: amplification, blending, remapping, sampling and generic call.

Run from the repository root:
    python examples/python/libraries/easing.py
"""

from __future__ import annotations

import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parents[1]))

from shared.helpers import STATELESS

from osbtk.api.easing_api import EasingAPI
from osbtk.client import Easing as EasingClient
from osbtk.client.options import EasingAmplifyBezierOptions, EasingAmplifyEasingOptions, EasingBezierValueOptions, EasingBlendEasingOptions, EasingComposeEasingOptions, EasingMirrorEasingOptions, EasingPingPongEasingOptions, EasingRemapEasingOptions, EasingRepeatEasingOptions, EasingReverseEasingOptions, EasingSampleBezierOptions, EasingSampleEasingOptions, EasingStaggerEasingOptions, EasingStretchEasingOptions, HelperOptions
from osbtk.models import Easing, EasingSegmentInput


def main() -> None:
    easing = EasingClient(EasingAPI(STATELESS))
    segments = [
        EasingSegmentInput(
            **{
                "from": 0,
                "to": 0.5,
                "start": 0,
                "end": 0.5,
                "easing": Easing.INQUAD,
            }
        ),
        EasingSegmentInput(
            **{
                "from": 0.5,
                "to": 1,
                "start": 0.5,
                "end": 1,
                "easing": Easing.OUTQUAD,
            }
        ),
    ]
    results = {
        "amplify": easing.amplify_easing(
            EasingAmplifyEasingOptions(easing=Easing.INQUAD, t=0.5, amount=2)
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
        "bezier": easing.bezier_value(
            EasingBezierValueOptions(x1=0.42, y1=0, x2=0.58, y2=1, t=0.5)
        ),
        "blend": easing.blend_easing(
            EasingBlendEasingOptions(
                a=Easing.INQUAD,
                b=Easing.OUTQUAD,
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
                outer=Easing.OUTQUAD,
                inner=Easing.INQUAD,
                t=0.5,
            )
        ),
        "mirror": easing.mirror_easing(
            EasingMirrorEasingOptions(easing=Easing.INQUAD, t=0.25)
        ),
        "pingPong": easing.ping_pong_easing(
            EasingPingPongEasingOptions(easing=Easing.INQUAD, t=0.75)
        ),
        "remap": easing.remap_easing(
            EasingRemapEasingOptions(segments=segments, t=0.5)
        ),
        "repeat": easing.repeat_easing(
            EasingRepeatEasingOptions(easing=Easing.INQUAD, t=1.25, count=2)
        ),
        "reverse": easing.reverse_easing(
            EasingReverseEasingOptions(easing=Easing.INQUAD, t=0.25)
        ),
        "sample": easing.sample_easing(
            EasingSampleEasingOptions(easing=Easing.INQUAD, count=5)
        ),
        "sampleBezier": easing.sample_bezier(
            EasingSampleBezierOptions(
                x1=0.42,
                y1=0,
                x2=0.58,
                y2=1,
                count=5,
            )
        ),
        "stagger": easing.stagger_easing(
            EasingStaggerEasingOptions(index=3, step=100)
        ),
        "stretch": easing.stretch_easing(
            EasingStretchEasingOptions(
                easing=Easing.INQUAD,
                t=50,
                from_=0,
                to=100,
            )
        ),
    }

    print(results)


if __name__ == "__main__":
    main()
