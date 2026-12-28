"""Layer listings, depth/index controls, flush/discard and nested groups.

Run from the repository root:
    python examples/python/runtime/layers_and_groups.py
"""

from __future__ import annotations

import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parents[1]))

import helpers  # noqa: F401  (adds packages/python to sys.path)

from osbtk import Generator, StoryboardOptions, create_storyboard

from osbtk.client.options import (
    CreateAnimationOptions,
    CreateSampleOptions,
    CreateSpriteOptions,
)

from osbtk.models import OsbEasing, OsbLayer, OsbLoopType, OsbOrigin, Vector2


def main() -> None:
    def run_example(sb: Generator) -> None:
        foreground = sb.get_layer("Foreground")

        # Layers hold sprites, animations and samples.
        sprite = foreground.create_sprite(
            CreateSpriteOptions(
                path="sb/dot.png",
                origin=OsbOrigin.CENTRE,
                position=Vector2(x=320, y=240),
            )
        )

        sprite_info = sprite.info()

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

        animation.fade(OsbEasing.NONE, 0, 1000, 0, 1)
        animation_info = animation.info()
        foreground.create_sample(CreateSampleOptions(path="audio/hit.wav", time=500, volume=80))

        # List what the layer holds, then change its draw order among the other layers.
        sprites = foreground.sprites()
        samples = foreground.samples()
        indexes_before = foreground.indexes()
        foreground.move_to_top()
        foreground.move_to_bottom()
        foreground.reverse_depth(True)
        foreground.change_position(OsbLayer.FOREGROUND)

        # A group collects sprites inside the layer and is moved, flushed or discarded as one.
        group = foreground.create_group()
        group.add_index(2)
        group_indexes = group.indexes()

        # `flush` writes pending objects to the storyboard; `discardSprite` and `discard` remove
        # them instead.
        flushed = foreground.flush()

        discard_target = foreground.create_sprite(
            CreateSpriteOptions(path="sb/extra.png", origin=OsbOrigin.CENTRE)
        )

        discard_target_info = discard_target.info()
        discarded_sprite = foreground.discard_sprite(discard_target_info.sprite)

        group_child = group.create_sprite(
            CreateSpriteOptions(path="sb/group.png", origin=OsbOrigin.CENTRE)
        )

        group_child_info = group_child.info()
        discarded_layer_count = group.discard()

        print(
            {
                "spriteName": sprite_info.name,
                "animation": animation_info.texture_path,
                "sprites": len(sprites.sprites),
                "samples": len(samples.samples),
                "indexesBefore": indexes_before,
                "groupIndexes": group_indexes,
                "flushed": flushed,
                "discardedSprite": discarded_sprite,
                "groupChild": group_child_info.texture_path,
                "discardedLayerCount": discarded_layer_count,
            }
        )

    create_storyboard(StoryboardOptions(width=640, height=480), run_example)


if __name__ == "__main__":
    main()
