"""Timeline helper client: composition, slicing, transforms and generic call.

Run from the repository root:
    python examples/python/libraries/timeline.py
"""

from __future__ import annotations

import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parents[1]))

from shared.helpers import STATELESS

from osbtk.api.timeline_api import TimelineAPI
from osbtk.client import Timeline
from osbtk.client.options import HelperOptions, TimelineOptions


def main() -> None:
    timeline_client = Timeline(TimelineAPI(STATELESS))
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
    results = {
        "add": timeline_client.add(
            TimelineOptions(timeline=timeline, channel=channel, start=500)
        ),
        "allClips": timeline_client.all_clips(TimelineOptions(timeline=timeline)),
        "childCount": timeline_client.child_count(TimelineOptions(timeline=timeline)),
        "clipCount": timeline_client.clip_count(TimelineOptions(timeline=timeline)),
        "duration": timeline_client.duration(TimelineOptions(timeline=timeline)),
        "flush": timeline_client.flush(TimelineOptions(timeline=timeline)),
        "group": timeline_client.group(TimelineOptions(child=timeline)),
        "merge": timeline_client.merge(
            TimelineOptions(timeline=timeline, other=timeline)
        ),
        "create": timeline_client.new(TimelineOptions(channel=channel)),
        "repeat": timeline_client.repeat(
            TimelineOptions(timeline=timeline, count=2)
        ),
        "reverse": timeline_client.reverse(TimelineOptions(timeline=timeline)),
        "scale": timeline_client.scale(
            TimelineOptions(timeline=timeline, factor=2)
        ),
        "shift": timeline_client.shift(
            TimelineOptions(timeline=timeline, delta=100)
        ),
        "slice": timeline_client.slice(
            TimelineOptions(timeline=timeline, start=0, end=100)
        ),
        "stagger": timeline_client.stagger(
            TimelineOptions(timeline=timeline, start=0, step=100, count=3)
        ),
        "timeRange": timeline_client.time_range(TimelineOptions(timeline=timeline)),
        "call": timeline_client.call(
            HelperOptions(name="timeline.durationOf", input={"timeline": timeline})
        ),
    }

    print(results)


if __name__ == "__main__":
    main()
