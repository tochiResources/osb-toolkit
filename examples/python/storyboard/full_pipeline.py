"""End-to-end storyboard pipeline: beatmap parsing -> timeline context ->
scene graph -> world bake -> diagnostics -> optimized `.osb` export ->
parser round-trip -> host file output.

Run from the repository root:
    python examples/python/storyboard/full_pipeline.py
"""

from __future__ import annotations

import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parents[1]))

from shared.helpers import OSU, as_model, create_temp_root, remove_tree, write_text

from osbtk import Generator, client
from osbtk.client import Object2d, Scene2d as Scene2dClient
from osbtk.client.options import (
    ExportSettings,
    Node2dCreateOptions,
    Object2dAddChildrenOptions,
    OptimizeOptions,
    OptimizeStoryboardOptions,
    Sprite2dCreateOptions,
    TimelineContextAddSceneOptions,
    TimelineContextAssignMapsetOptions,
    TimelineContextCreateOptions,
    TimelineContextSelectDifficultyOptions,
    TimelineContextTimeOptions,
    WorldAddTimelineOptions,
    WorldCreateOptions,
    WorldGenerateOptions,
)
from osbtk.models import (
    BakeOptions,
    Channel2d,
    ChannelKeyframe,
    Mapset,
    Node2d,
    Object2d as Object2dModel,
    OsbLayer,
    OsbOrigin,
    Scene,
    Scene2d,
    Transform2d,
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
            name="full-pipeline", startTime=0, endTime=1000
        )
    )
    timeline = client.timeline_context.assign_mapset(
        TimelineContextAssignMapsetOptions(
            timeline=timeline,
            mapset=Mapset(name="pipeline-mapset", beatmaps=[easy, hard]),
            select=True,
        )
    )
    timeline = client.timeline_context.select_difficulty(
        TimelineContextSelectDifficultyOptions(timeline=timeline, difficulty="Hard")
    )
    active_beatmap = client.timeline_context.active_beatmap(timeline)
    info = client.timeline_context.context_info(
        TimelineContextTimeOptions(timeline=timeline, time=500)
    )

    with Scene2dClient() as scene_client:
        root = scene_client.create_node(
            Node2dCreateOptions(name="root", layer=OsbLayer.FOREGROUND)
        )
        backdrop = scene_client.create_sprite(
            Sprite2dCreateOptions(
                texturePath="sb/bg.png", name="backdrop", origin=OsbOrigin.CENTRE
            )
        )
        backdrop_model = as_model(Node2d, backdrop.value)
        backdrop_model.transform = Transform2d(
            position=Channel2d(
                keys=[
                    ChannelKeyframe(time=0, value=[427, 240]),
                    ChannelKeyframe(time=1000, value=[427, 230]),
                ]
            ),
            scale=Channel2d(
                keys=[
                    ChannelKeyframe(time=0, value=[1.05, 1.05]),
                    ChannelKeyframe(time=1000, value=[1, 1]),
                ]
            ),
            opacity=Channel2d(keys=[ChannelKeyframe(time=0, value=[1])]),
        )
        title = scene_client.create_sprite(
            Sprite2dCreateOptions(
                texturePath="sb/title.png", name="title", origin=OsbOrigin.CENTRE
            )
        )
        title_model = as_model(Node2d, title.value)
        title_model.transform = Transform2d(
            position=Channel2d(keys=[ChannelKeyframe(time=0, value=[427, 220])]),
            opacity=Channel2d(
                keys=[
                    ChannelKeyframe(time=0, value=[0]),
                    ChannelKeyframe(time=500, value=[1]),
                ]
            ),
        )
        with Object2d(as_model(Object2dModel, root.value)) as root_object:
            with_children = root_object.add_children(
                Object2dAddChildrenOptions(
                    children=[backdrop_model, title_model]
                )
            )
            root_model = as_model(Node2d, with_children.value)
        scene = Scene2d(root=root_model)
    timeline = client.timeline_context.add_scene(
        TimelineContextAddSceneOptions(
            timeline=timeline, scene=Scene(scene2d=scene)
        )
    )

    with Generator() as generator:
        with generator.create_world(
            WorldCreateOptions(name="pipeline-world")
        ) as world:
            with world.add_timeline(
                WorldAddTimelineOptions(timeline=timeline)
            ) as with_timeline:
                storyboard = with_timeline.generate(
                    WorldGenerateOptions(
                        options=BakeOptions(startTime=0, endTime=1000)
                    )
                )
    report = client.diagnostics.diagnose_storyboard(storyboard)
    exported = client.optimize.optimize_storyboard(
        OptimizeStoryboardOptions(
            options=OptimizeOptions(),
            storyboard=storyboard,
            exportSettings=ExportSettings(useFloatForTime=False, numberPrecision=3),
        )
    )
    parsed = client.parsing.parse_osb(exported.osb)

    root_dir = create_temp_root("full-pipeline")
    try:
        output_path = root_dir / "full-pipeline.osb"
        write_text(output_path, exported.osb)
        print(
            {
                "difficulty": info.active_difficulty,
                "activeBeatmap": (
                    active_beatmap.beatmap.version
                    if active_beatmap.beatmap is not None
                    else None
                ),
                "bpm": info.bpm,
                "layers": len(storyboard.layers),
                "sprites": sum(len(layer.sprites) for layer in storyboard.layers),
                "parsedSprites": parsed.sprite_count,
                "diagnostics": {
                    "errors": report.error_count,
                    "warnings": report.warning_count,
                },
                "commandsBefore": exported.stats.commands_before,
                "commandsAfter": exported.stats.commands_after,
                "bytes": output_path.stat().st_size,
            }
        )
    finally:
        remove_tree(root_dir)


if __name__ == "__main__":
    main()
