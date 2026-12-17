"""Runtime timeline context: mapset assignment, difficulty selection,
timeline-hosted scenes and world baking.

Run from the repository root:
    python examples/python/runtime/timeline_context.py
"""

from __future__ import annotations

import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parents[1]))

from shared.helpers import OSU, as_model

from osbtk import Generator, client
from osbtk.client import Object2d, Scene2d as Scene2dClient
from osbtk.client.options import (
    Node2dCreateOptions,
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
from osbtk.models import (
    BakeOptions,
    Mapset,
    Node2d,
    Object2d as Object2dModel,
    OsbOrigin,
    Scene,
    Scene2d,
)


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

    with Scene2dClient() as scene_client:
        root = scene_client.create_node(Node2dCreateOptions(name="root"))
        sprite = scene_client.create_sprite(
            Sprite2dCreateOptions(
                texturePath="sb/dot.png", name="dot", origin=OsbOrigin.CENTRE
            )
        )
        sprite_model = as_model(Node2d, sprite.value)
        with Object2d(as_model(Object2dModel, root.value)) as root_object:
            with_child = root_object.add_child(sprite_model)
            root_model = as_model(Node2d, with_child.value)
        scene = Scene2d(name="timeline-scene", root=root_model)
    timeline = client.timeline_context.add_scene(
        TimelineContextAddSceneOptions(
            timeline=timeline, scene=Scene(scene2d=scene)
        )
    )

    with Generator() as generator:
        with generator.create_world(
            WorldCreateOptions(name="timeline-world")
        ) as world:
            with world.add_timeline(
                WorldAddTimelineOptions(timeline=timeline)
            ) as with_timeline:
                active_timeline = with_timeline.active_timeline(
                    WorldTimeOptions(time=1000)
                )
                baked = with_timeline.generate(
                    WorldGenerateOptions(
                        options=BakeOptions(startTime=0, endTime=0)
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
