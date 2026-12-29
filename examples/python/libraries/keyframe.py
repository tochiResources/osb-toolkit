"""Keyframe helper client: constructors, channel transforms and generic call.

Run from the repository root:
    python examples/python/libraries/keyframe.py
"""

from __future__ import annotations

import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parents[1]))

from helpers import STATELESS

from osbtk.api import KeyframeAPI
from osbtk.client import Keyframe

from osbtk.client.options import (
    HelperOptions,
    KeyframeAlignKeyframesOptions,
    KeyframeEaseKeyframesOptions,
    KeyframeFlattenOptions,
    KeyframeLoopKeyframesOptions,
    KeyframeMergeKeyframesOptions,
    KeyframeMirrorOptions,
    KeyframeOffsetKeyframesOptions,
    KeyframePulseOptions,
    KeyframeRandomizeOptions,
    KeyframeRepeatKeyframesOptions,
    KeyframeResampleKeyframesOptions,
    KeyframeReverseKeyframesOptions,
    KeyframeScaleKeyframesOptions,
    KeyframeScatterOptions,
    KeyframeSimplifyKeyframesOptions,
    KeyframeSmoothKeyframesOptions,
    KeyframeStaggerOptions,
)

from osbtk.models import OsbEasing, FlattenMode


def main() -> None:
    keyframe = Keyframe

    channel = {
        "keys": [
            {"time": 0, "value": [0, 0]},
            {"time": 1000, "value": [100, 50]},
        ]
    }

    # A channel is a list of timed values. `alignKeyframes` snaps the times to a beat length;
    # `easeKeyframes` sets the easing between them.
    results = {
        "align": keyframe.align_keyframes(KeyframeAlignKeyframesOptions(channel=channel, beat=250)),
        "ease": keyframe.ease_keyframes(
            KeyframeEaseKeyframesOptions(channel=channel, easing=OsbEasing.OUTQUAD)
        ),

        # `flatten` collapses the values to one (here their mean).
        "flatten": keyframe.flatten(KeyframeFlattenOptions(channel=channel, mode=FlattenMode.MEAN)),

        # `loopKeyframes` and `repeatKeyframes` play the channel `count` times; `mergeKeyframes`
        # joins two channels; `mirror` reflects the times around a pivot.
        "loop": keyframe.loop_keyframes(KeyframeLoopKeyframesOptions(channel=channel, count=2)),
        "merge": keyframe.merge_keyframes(
            KeyframeMergeKeyframesOptions(channel=channel, other=channel)
        ),
        "mirror": keyframe.mirror(KeyframeMirrorOptions(channel=channel, pivot=100)),
        "offset": keyframe.offset_keyframes(
            KeyframeOffsetKeyframesOptions(channel=channel, delta=10)
        ),

        # Generators: `pulse` builds a wave from an amplitude and frequency; `scatter` and `stagger`
        # build seeded or evenly delayed values.
        "pulse": keyframe.pulse(KeyframePulseOptions(amplitude=10, frequency=2)),

        # `randomize` replaces the values with seeded random ones between min and max.
        "randomize": keyframe.randomize(
            KeyframeRandomizeOptions(channel=channel, seed=1, min=0, max=10)
        ),
        "repeat": keyframe.repeat_keyframes(
            KeyframeRepeatKeyframesOptions(channel=channel, count=2)
        ),

        # `resampleKeyframes` evaluates the channel at `count` even times; `simplifyKeyframes` drops
        # keys the curve does not need within a tolerance; `smoothKeyframes` averages over a window.
        "resample": keyframe.resample_keyframes(
            KeyframeResampleKeyframesOptions(channel=channel, count=5)
        ),
        "reverse": keyframe.reverse_keyframes(KeyframeReverseKeyframesOptions(channel=channel)),
        "scale": keyframe.scale_keyframes(KeyframeScaleKeyframesOptions(channel=channel, factor=2)),
        "scatter": keyframe.scatter(KeyframeScatterOptions(seed=1, count=5)),
        "simplify": keyframe.simplify_keyframes(
            KeyframeSimplifyKeyframesOptions(channel=channel, tolerance=0.5)
        ),
        "smooth": keyframe.smooth_keyframes(
            KeyframeSmoothKeyframesOptions(channel=channel, window=3)
        ),
        "stagger": keyframe.stagger(KeyframeStaggerOptions(index=3, step=100)),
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
