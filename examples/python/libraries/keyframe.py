"""Keyframe helper client: constructors, channel transforms and generic call.

Run from the repository root:
    python examples/python/libraries/keyframe.py
"""

from __future__ import annotations

import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parents[1]))

from shared.helpers import STATELESS

from osbtk.api.keyframe_api import KeyframeAPI
from osbtk.client import Keyframe
from osbtk.client.options import HelperOptions, KeyframeOptions
from osbtk.models import Easing


def main() -> None:
    keyframe = Keyframe(KeyframeAPI(STATELESS))
    channel = {
        "keys": [
            {"time": 0, "value": [0, 0]},
            {"time": 1000, "value": [100, 50]},
        ]
    }
    results = {
        "align": keyframe.align_keyframes(KeyframeOptions(channel=channel, beat=250)),
        "ease": keyframe.ease_keyframes(
            KeyframeOptions(channel=channel, easing=Easing.OUTQUAD)
        ),
        "flatten": keyframe.flatten(KeyframeOptions(channel=channel, mode="mean")),
        "loop": keyframe.loop_keyframes(KeyframeOptions(channel=channel, count=2)),
        "merge": keyframe.merge_keyframes(
            KeyframeOptions(channel=channel, other=channel)
        ),
        "mirror": keyframe.mirror(KeyframeOptions(channel=channel, pivot=100)),
        "offset": keyframe.offset_keyframes(
            KeyframeOptions(channel=channel, delta=10)
        ),
        "pulse": keyframe.pulse(
            KeyframeOptions(channel=channel, amplitude=10, frequency=2)
        ),
        "randomize": keyframe.randomize(
            KeyframeOptions(channel=channel, seed=1, min=[0], max=[10])
        ),
        "repeat": keyframe.repeat_keyframes(
            KeyframeOptions(channel=channel, count=2)
        ),
        "resample": keyframe.resample_keyframes(
            KeyframeOptions(channel=channel, count=5)
        ),
        "reverse": keyframe.reverse_keyframes(KeyframeOptions(channel=channel)),
        "scale": keyframe.scale_keyframes(
            KeyframeOptions(channel=channel, factor=2)
        ),
        "scatter": keyframe.scatter(KeyframeOptions(seed=1, count=5)),
        "simplify": keyframe.simplify_keyframes(
            KeyframeOptions(channel=channel, tolerance=0.5)
        ),
        "smooth": keyframe.smooth_keyframes(
            KeyframeOptions(channel=channel, window=3)
        ),
        "stagger": keyframe.stagger(KeyframeOptions(index=3, step=100)),
        "call": keyframe.call(
            HelperOptions(
                name="keyframe.scaleKeyframes",
                input={"channel": channel, "factor": 2},
            )
        ),
    }

    print(results)


if __name__ == "__main__":
    main()
