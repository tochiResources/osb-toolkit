"""Timeline helper client: composition, slicing, transforms and generic call.

Run from the repository root:
    python examples/python/libraries/timeline.py
"""

from __future__ import annotations

import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parents[1]))

from helpers import STATELESS

from osbtk.api import TimelineAPI
from osbtk.client import Timeline

from osbtk.client.options import (
    HelperOptions,
    TimelineAddOptions,
    TimelineAllClipsOptions,
    TimelineChildCountOptions,
    TimelineClipCountOptions,
    TimelineDurationOptions,
    TimelineFlushOptions,
    TimelineGroupOptions,
    TimelineMergeOptions,
    TimelineRepeatOptions,
    TimelineReverseOptions,
    TimelineScaleOptions,
    TimelineShiftOptions,
    TimelineSliceOptions,
    TimelineStaggerOptions,
    TimelineTimeRangeOptions,
)


def main() -> None:
    timeline_client = Timeline

    channel = {
        "keys": [
            {"time": 0, "value": [0, 0]},
            {"time": 1000, "value": [100, 50]},
        ]
    }

    timeline = {
        "clips": [
            {
                "start": 0,
                "channel": {
                    "keys": [
                        {"time": 0, "value": [0]},
                        {"time": 100, "value": [1]},
                    ]
                },
            },
            {"start": 200, "channel": channel},
        ]
    }

    # A timeline holds clips (channels placed at a start time) and child timelines. `add` places a
    # channel at 500 ms.
    results = {
        "add": timeline_client.add(
            TimelineAddOptions(timeline=timeline, channel=channel, start=500)
        ),

        # Queries: every clip (children included), the child and clip counts and the total duration.
        "allClips": timeline_client.all_clips(TimelineAllClipsOptions(timeline=timeline)),
        "childCount": timeline_client.child_count(TimelineChildCountOptions(timeline=timeline)),
        "clipCount": timeline_client.clip_count(TimelineClipCountOptions(timeline=timeline)),
        "duration": timeline_client.duration(TimelineDurationOptions(timeline=timeline)),

        # `flush` bakes the clips into a single timeline; `group` nests one as a child and `merge`
        # joins two.
        "flush": timeline_client.flush(TimelineFlushOptions(timeline=timeline)),
        "group": timeline_client.group(TimelineGroupOptions(timeline=timeline, child=timeline)),
        "merge": timeline_client.merge(TimelineMergeOptions(timeline=timeline, other=timeline)),
        "create": timeline_client.new(),

        # Time edits on the whole tree: repeat, reverse, scale, shift, slice a window and stagger
        # the clips `step` ms apart.
        "repeat": timeline_client.repeat(TimelineRepeatOptions(timeline=timeline, count=2)),
        "reverse": timeline_client.reverse(TimelineReverseOptions(timeline=timeline)),
        "scale": timeline_client.scale(TimelineScaleOptions(timeline=timeline, factor=2)),
        "shift": timeline_client.shift(TimelineShiftOptions(timeline=timeline, delta=100)),
        "slice": timeline_client.slice(TimelineSliceOptions(timeline=timeline, start=0, end=100)),
        "stagger": timeline_client.stagger(TimelineStaggerOptions(timeline=timeline, step=100)),
        "timeRange": timeline_client.time_range(TimelineTimeRangeOptions(timeline=timeline)),
        "call": timeline_client.call(
            HelperOptions(name="timeline.durationOf", input={"timeline": timeline})
        ),
    }

    print(results)


if __name__ == "__main__":
    main()
