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

from shared.helpers import OSU, create_temp_root, remove_tree, runtime_layer, write_text

from osbtk import Generator, osb
from osbtk.client.options import (
    CommandOptions,
    CreateAnimationOptions,
    CreateSampleOptions,
    CreateSpriteOptions,
    DiagnoseStoryboardOptions,
    ExportSettingsInput,
    OptimizeOptionsInput,
    OptimizeStoryboardOptions,
    TextOptions,
)
from osbtk.models import CubicBezierEasing, Easing, OsbLoopType, OsbOrigin, Vector2


class SimpleStoryboard(Generator):
    def generate(self) -> None:
        background = runtime_layer(self.runtime, "Background")
        backdrop = background.create_sprite(
            CreateSpriteOptions(
                path="sb/bg.png",
                origin=OsbOrigin.CENTRE,
                position=Vector2(x=320, y=240),
            )
        )
        backdrop.fade(Easing.OUTQUAD, 0, 800, 0, 1)
        backdrop.scale(Easing.OUTSINE, 0, 4000, 1.05, 1.0)
        backdrop.move(
            Easing.OUTQUAD,
            0,
            4000,
            {"x": 320, "y": 245},
            {"x": 320, "y": 235},
        )

        foreground = runtime_layer(self.runtime, "Foreground")
        title = foreground.create_sprite(
            CreateSpriteOptions(
                path="sb/title.png",
                origin=OsbOrigin.CENTRE,
                position=Vector2(x=320, y=220),
            )
        )
        title.fade(Easing.OUTBACK, 500, 1200, 0, 1)
        title.scale_vec(0, {"x": 0.8, "y": 0.8})
        title.anchor(Easing.OUTQUAD, 500, 1200, {"x": 0, "y": 0}, {"x": 12, "y": 6})

        # A looping pulse, then a trigger-group flash.
        title.start_loop_group(1500, 3)
        title.fade(Easing.OUTQUAD, 0, 250, 1, 0.35)
        title.fade(Easing.INQUAD, 250, 500, 0.35, 1)
        title.end_group()

        title.start_trigger_group("Passing", 2500, 3200, 1)
        title.fade(Easing.NONE, 0, 150, 1, 0)
        title.fade(Easing.NONE, 150, 300, 0, 1)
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
            Easing.OUTEXPO,
            0,
            3000,
            {"x": 160, "y": 320},
            {"x": 500, "y": 120},
        )
        particle.scale(Easing.INQUAD, 0, 3000, 1, 0)
        particle.additive(0, 3000)
        foreground.create_sample(
            CreateSampleOptions(path="audio/hit.wav", time=2500, volume=80)
        )

        # A nested group with a transform, reversed depth and custom indices.
        group = runtime_layer(self.runtime, "Group")
        child = group.create_group()
        child.rotate(Easing.NONE, 0, 1500, 0.0, 0.35)
        child.fade(Easing.OUTQUAD, 0, 1500, 1.0, 0.8)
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
                easing=Easing.NONE,
                start={"x": 320, "y": 360},
                end={"x": 320, "y": 300},
                cubicBezier=CubicBezierEasing(0.42, 0, 0.58, 1),
            )
        )


def main() -> None:
    root = create_temp_root("simple-storyboard")
    effect = SimpleStoryboard()
    try:
        effect.generate()

        # Inspect the live model and handles.
        storyboard = effect.storyboard()
        sprite_count = effect.sprite_count()
        report = osb.diagnostics.diagnose_storyboard(
            DiagnoseStoryboardOptions(storyboard=storyboard)
        )

        # Lossless `.osb` export from the live model.
        exported = osb.optimize.optimize_storyboard(
            OptimizeStoryboardOptions(
                storyboard=storyboard,
                options=OptimizeOptionsInput(),
                exportSettings=ExportSettingsInput(
                    useFloatForTime=False, numberPrecision=3
                ),
            )
        )
        parsed = osb.parsing.parse_osb(TextOptions(text=exported.osb))

        # Round-trip `.osu` text through the parser/exporter, and load it into
        # the live generator context.
        beatmap = osb.parsing.parse_osu(TextOptions(text=OSU))
        loaded = effect.runtime.generator.load_beatmap(TextOptions(text=OSU))
        beatmap_count = effect.runtime.generator.beatmap_count()

        # Write the generated `.osb` with the standard library (the Python SDK
        # does not expose an IO facade).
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
    finally:
        effect.close()
        remove_tree(root)


if __name__ == "__main__":
    main()
