"""Typed Animation and Sample handles: helpers, metadata and class guards.

Run from the repository root:
    python examples/python/runtime/animations_and_samples.py
"""

from __future__ import annotations

import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parents[1]))

import helpers  # noqa: F401  (adds packages/python to sys.path)

from osbtk import Generator, StoryboardOptions, create_storyboard
from osbtk.client import Animation, Sample, Sprite

from osbtk.client.options import (
    CreateAnimationOptions,
    CreateSampleOptions,
    ExportSettings,
    SampleWriteOsbOptions,
)

from osbtk.models import OsbLoopType, OsbOrigin, Vector2


def main() -> None:
    def run_example(sb: Generator) -> None:
        foreground = sb.get_layer("Foreground")

        # An animation is a sprite that cycles through numbered frame files (`frame0.png`,
        # `frame1.png`, ...).
        animation = foreground.create_animation(
            CreateAnimationOptions(
                path="sb/frame.png",
                frames=4,
                frameDelay=50,
                loopType=OsbLoopType.LOOPFOREVER,
                origin=OsbOrigin.CENTRE,
                position=Vector2(x=100, y=100),
            )
        )

        # Query the animation: when it ends, which frame and texture show at a time, and its loop
        # length.
        animation_end = animation.end_time()
        animation_frame = animation.frame_at(100)
        animation_info = animation.info()
        loop_duration = animation.loop_duration()
        texture_path = animation.texture_path_at(100)

        # A sample plays an audio file at a time and volume.
        sample = foreground.create_sample(
            CreateSampleOptions(path="audio/hit.wav", time=500, volume=80)
        )

        sample_info = sample.info()
        sample.set_exclude(False)

        sample_line = sample.write_osb(
            SampleWriteOsbOptions(exportSettings=ExportSettings(numberPrecision=2))
        )

        sample2 = sample.create("audio/hit.wav", 750, 70, "Foreground")

        # Class guards tell the runtime client types apart; an animation is also a sprite.
        guards = [
            Animation.instance_of(animation),
            Sample.instance_of(sample),
            Sprite.instance_of(animation),
            Sample.instance_of(sample2),
        ]

        print(
            {
                "animation": {
                    "end": animation_end,
                    "frame": animation_frame.frame,
                    "info": animation_info.name,
                    "loopDuration": loop_duration,
                    "texturePath": texture_path,
                },
                "sample": {
                    "info": sample_info.path,
                    "line": sample_line,
                },
                "guards": guards,
            }
        )

    create_storyboard(StoryboardOptions(width=640, height=480), run_example)


if __name__ == "__main__":
    main()
