"""Runtime timeline context: mapset assignment, difficulty selection,
timeline-hosted scenes and world baking.

Run from the repository root:
    python examples/python/runtime/timeline_context.py
"""

from __future__ import annotations

import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parents[1]))

from shared.helpers import OSU

from osbtk import client
from osbtk.client.options import (
    Scene2dAddChildOptions,
    Sprite2dCreateOptions,
    TimelineContextAddSceneOptions,
    TimelineContextAssignMapsetOptions,
    TimelineContextCreateOptions,
    TimelineContextSelectDifficultyOptions,
    TimelineContextTimeOptions,
    WorldAddTimelineOptions,
    WorldCreateOptions,
    WorldGenerateOptions,
    WorldTimeOptions,
)
from osbtk.models import BakeOptions, Mapset, OsbOrigin, Scene, Scene2d


def main() -> None:
    easy = client.parsing.parse_osu(
        OSU.replace("Version:Normal", "Version:Easy")
    )
    hard = client.parsing.parse_osu(
        OSU.replace("Version:Normal", "Version:Hard").replace("0,500,4", "0,400,4")
    )

    timeline = client.timeline_context.create(
        TimelineContextCreateOptions(
            name="runtime-timeline", startTime=0, endTime=4000
        )
    )
    timeline = client.timeline_context.assign_mapset(
        TimelineContextAssignMapsetOptions(
            timeline=timeline,
            mapset=Mapset(name="demo-mapset", beatmaps=[easy, hard]),
            select=True,
        )
    )
    timeline = client.timeline_context.select_difficulty(
        TimelineContextSelectDifficultyOptions(timeline=timeline, difficulty="Hard")
    )
    active = client.timeline_context.active_beatmap(timeline)
    info = client.timeline_context.context_info(
        TimelineContextTimeOptions(timeline=timeline, time=1000)
    )

    sprite = client.scene2d.create_sprite(
        Sprite2dCreateOptions(
            texturePath="sb/dot.png", name="dot", origin=OsbOrigin.CENTRE
        )
    )
    scene = client.scene2d.add_child(
        Scene2dAddChildOptions(
            child=sprite, scene=Scene2d(name="timeline-scene")
        )
    )
    timeline = client.timeline_context.add_scene(
        TimelineContextAddSceneOptions(
            timeline=timeline, scene=Scene(scene2d=scene)
        )
    )

    world = client.world.create(WorldCreateOptions(name="timeline-world"))
    world = client.world.add_timeline(
        WorldAddTimelineOptions(world=world, timeline=timeline)
    )
    active_timeline = client.world.active_timeline(
        WorldTimeOptions(world=world, time=1000)
    )
    baked = client.world.generate(
        WorldGenerateOptions(
            world=world, options=BakeOptions(startTime=0, endTime=0)
        )
    )

    print(
        {
            "timeline": timeline.name,
            "mapset": info.active_mapset,
            "difficulty": info.active_difficulty,
            "activeBeatmap": active.beatmap.version if active.beatmap else None,
            "bpm": info.bpm,
            "activeTimeline": {
                "found": active_timeline.found,
                "name": active_timeline.name,
            },
            "sprites": sum(len(layer.sprites) for layer in baked.layers),
        }
    )


if __name__ == "__main__":
    main()
