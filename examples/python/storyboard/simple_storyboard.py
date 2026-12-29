"""A minimal, runnable storyboard authored entirely through the Python SDK.

The storyboard is read back, exported to `.osb` text, diagnosed, and
round-tripped through the parser. No texture or audio files are required to
author the model.

Run from the repository root:
    python examples/python/storyboard/simple_storyboard.py
"""

from __future__ import annotations

import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parents[1]))

from helpers import OSU, create_temp_root, remove_tree, write_text

from osbtk import Generator, StoryboardOptions, create_storyboard, client

from osbtk.client.options import (
    CommandOptions,
    CreateAnimationOptions,
    CreateSampleOptions,
    CreateSpriteOptions,
    DiagnoseStoryboardOptions,
    ExportSettings,
    OptimizeOptions,
    OptimizeStoryboardOptions,
    TextRequestOptions,
)

from osbtk.models import CubicBezierEasing, OsbEasing, OsbLoopType, OsbOrigin, Vector2


def build_storyboard(sb: Generator) -> None:
    # The background sprite fades in and slowly zooms and drifts.
    background = sb.get_layer("Background")

    backdrop = background.create_sprite(
        CreateSpriteOptions(
            path="sb/bg.png",
            origin=OsbOrigin.CENTRE,
            position=Vector2(x=320, y=240),
        )
    )

    backdrop.fade(OsbEasing.OUTQUAD, 0, 800, 0, 1)
    backdrop.scale(OsbEasing.OUTSINE, 0, 4000, 1.05, 1.0)

    backdrop.move(
        OsbEasing.OUTQUAD,
        0,
        4000,
        {"x": 320, "y": 245},
        {"x": 320, "y": 235},
    )

    # The title pops in on the foreground layer.
    foreground = sb.get_layer("Foreground")

    title = foreground.create_sprite(
        CreateSpriteOptions(
            path="sb/title.png",
            origin=OsbOrigin.CENTRE,
            position=Vector2(x=320, y=220),
        )
    )

    title.fade(OsbEasing.OUTBACK, 500, 1200, 0, 1)
    title.scale_vec(0, {"x": 0.8, "y": 0.8})
    title.anchor(OsbEasing.OUTQUAD, 500, 1200, {"x": 0, "y": 0}, {"x": 12, "y": 6})

    # A looping pulse, then a trigger-group flash.
    title.start_loop_group(1500, 3)
    title.fade(OsbEasing.OUTQUAD, 0, 250, 1, 0.35)
    title.fade(OsbEasing.INQUAD, 250, 500, 0.35, 1)
    title.end_group()

    title.start_trigger_group("Passing", 2500, 3200, 1)
    title.fade(OsbEasing.NONE, 0, 150, 1, 0)
    title.fade(OsbEasing.NONE, 150, 300, 0, 1)
    title.end_group()

    # A typed animation handle plus a typed sound sample.
    particle = foreground.create_animation(
        CreateAnimationOptions(
            path="sb/particle.png",
            frames=4,
            frameDelay=50,
            loopType=OsbLoopType.LOOPFOREVER,
            origin=OsbOrigin.CENTRE,
            position=Vector2(x=160, y=320),
        )
    )

    particle.move(
        OsbEasing.OUTEXPO,
        0,
        3000,
        {"x": 160, "y": 320},
        {"x": 500, "y": 120},
    )

    particle.scale(OsbEasing.INQUAD, 0, 3000, 1, 0)
    particle.additive(0, 3000)
    foreground.create_sample(CreateSampleOptions(path="audio/hit.wav", time=2500, volume=80))

    # A nested group with a transform, reversed depth and custom indices.
    child = sb.get_layer("Group").create_group()
    child.rotate(OsbEasing.NONE, 0, 1500, 0.0, 0.35)
    child.fade(OsbEasing.OUTQUAD, 0, 1500, 1.0, 0.8)
    child.reverse_depth(True)
    child.add_index(3)
    child.add_index(-1)

    accent = child.create_sprite(
        CreateSpriteOptions(
            path="sb/accent.png",
            origin=OsbOrigin.CENTRE,
            position=Vector2(x=320, y=360),
        )
    )

    accent.command(
        CommandOptions(
            kind="move",
            startTime=0,
            endTime=1500,
            easing=CubicBezierEasing(0.42, 0, 0.58, 1),
            start={"x": 320, "y": 360},
            end={"x": 320, "y": 300},
        )
    )


def main() -> None:
    root = create_temp_root("simple-storyboard")

    try:

        def run(sb: Generator) -> None:
            build_storyboard(sb)

            # Inspect the live model and handles.
            storyboard = sb.storyboard()
            sprite_count = sb.sprite_count()

            report = client.diagnostics.diagnose_storyboard(
                DiagnoseStoryboardOptions(storyboard=storyboard)
            )

            # Lossless `.osb` export from the live model.
            exported = client.optimize.optimize_storyboard(
                OptimizeStoryboardOptions(
                    storyboard=storyboard,
                    options=OptimizeOptions(),
                    exportSettings=ExportSettings(useFloatForTime=False, numberPrecision=3),
                )
            )

            parsed = client.parsing.parse_osb(TextRequestOptions(text=exported.osb))

            # Round-trip `.osu` text through the parser/exporter, and load it
            # into the live generator context.
            beatmap = client.parsing.parse_osu(TextRequestOptions(text=OSU))
            loaded = sb.load_beatmap(TextRequestOptions(text=OSU))
            beatmap_count = sb.beatmap_count()

            # Write the generated `.osb` with the standard library (the Python
            # SDK does not expose an IO facade).
            output_path = root / "simple-storyboard.osb"
            write_text(output_path, exported.osb)

            print(
                {
                    "outputPath": str(output_path),
                    "sprites": sprite_count,
                    "parsedSprites": parsed.sprite_count,
                    "parsedBeatmap": beatmap.audio_filename,
                    "loadedHitObjects": loaded.hit_objects,
                    "beatmapCount": beatmap_count,
                    "diagnostics": {
                        "errors": report.error_count,
                        "warnings": report.warning_count,
                    },
                    "stats": exported.stats,
                    "bytes": output_path.stat().st_size,
                }
            )

        create_storyboard(StoryboardOptions(width=640, height=480), run)
    finally:
        remove_tree(root)


if __name__ == "__main__":
    main()
