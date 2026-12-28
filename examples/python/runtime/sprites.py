"""Sprite commands, loop/trigger groups, state queries and command editing.

Run from the repository root:
    python examples/python/runtime/sprites.py
"""

from __future__ import annotations

import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parents[1]))

import helpers  # noqa: F401  (adds packages/python to sys.path)

from osbtk import Generator, StoryboardOptions, create_storyboard

from osbtk.client.options import (
    CommandOptions,
    CreateSpriteOptions,
    ExportSettings,
    SpriteBoundsOptions,
    SpriteClearCommandsOptions,
    SpriteExcludeOptions,
    SpriteInitialStateOptions,
    SpriteNameOptions,
    SpriteTimeOptions,
    SpriteWriteOsbOptions,
)

from osbtk.models import (
    CubicBezierEasing,
    OsbEasing,
    OsbOrigin,
    ParameterType,
    StoryboardCommandKind,
    Vector2,
)


def main() -> None:
    def run_example(sb: Generator) -> None:
        foreground = sb.get_layer("Foreground")

        # Create a sprite on the Foreground layer, centred on the playfield.
        sprite = foreground.create_sprite(
            CreateSpriteOptions(
                path="sb/dot.png",
                origin=OsbOrigin.CENTRE,
                position=Vector2(x=320, y=240),
            )
        )

        # `command` is the generic form: a command kind, easing, start/end times and typed start/end
        # values.
        sprite.command(
            "move",
            OsbEasing.OUTQUAD,
            0,
            1000,
            {"x": 0, "y": 0},
            {"x": 100, "y": 0},
        )

        sprite.command(
            CommandOptions(
                kind="fade",
                startTime=0,
                endTime=1000,
                easing=CubicBezierEasing(0.42, 0, 0.58, 1),
                start=0,
                end=1,
            )
        )

        sprite.move(OsbEasing.OUTQUAD, 0, 1000, {"x": 0, "y": 0}, {"x": 200, "y": 0})
        sprite.move_x(0, 10)
        sprite.move_y(0, 20)
        sprite.scale(0, 1.2)
        sprite.scale_vec(OsbEasing.NONE, 0, 1000, {"x": 1, "y": 1}, {"x": 2, "y": 2})
        sprite.rotate(0, 0.5)
        sprite.fade(0, 1)
        sprite.color(0, {"r": 1, "g": 1, "b": 1, "a": 1})
        sprite.color_hsb(0, {"r": 1, "g": 0, "b": 0, "a": 1})
        sprite.anchor(0, {"x": 10, "y": 10})
        sprite.additive(0, 500)
        sprite.flip_h(0, 500)
        sprite.flip_v(0, 500)
        sprite.parameter(OsbEasing.NONE, 0, 500, ParameterType.ADDITIVE)

        # Loop and trigger groups: the commands added until `endGroup` belong to the group, timed
        # relative to its start.
        sprite.start_loop_group(1000, 2)
        sprite.fade(0, 1)
        sprite.end_group()
        sprite.start_trigger_group("Passing", 1000, 2000, 1)
        sprite.fade(0, 1)
        sprite.end_group()

        # Read the sprite back: its state at a time, metadata, commands, command statistics and the
        # time range they cover.
        state = sprite.state_at(SpriteTimeOptions(time=500))
        sprite_info = sprite.info()
        sprite_commands = sprite.commands()
        sprite_stats = sprite.command_stats()
        sprite_time_range = sprite.time_range()
        active = sprite.is_active(SpriteTimeOptions(time=500))

        in_bounds = sprite.in_screen_bounds(
            SpriteBoundsOptions(size=Vector2(x=100, y=100), time=500)
        )

        # text.
        initial_state = sprite.set_initial_state(
            SpriteInitialStateOptions(
                name="Dot",
                position=Vector2(x=320, y=240),
                exclude=False,
            )
        )

        sprite.set_name(SpriteNameOptions(name="DotRenamed"))
        sprite.set_exclude(SpriteExcludeOptions(exclude=False))

        osb_text = sprite.write_osb(
            SpriteWriteOsbOptions(exportSettings=ExportSettings(numberPrecision=3))
        )

        # Remove the fade commands inside a time window (cutting the ones that cross it), then every
        # command.
        cleared = sprite.clear_commands(
            SpriteClearCommandsOptions(
                kind=StoryboardCommandKind.FADE,
                cleanCut=True,
                fromTime=0,
                toTime=1000,
            )
        )

        sprite.clear_all_commands()

        zero = sprite.state_at(SpriteTimeOptions(time=0))
        anchor = zero.anchor
        sprite.anchor(0, {"x": anchor.x, "y": anchor.y})
        sampled = sprite.state_at(SpriteTimeOptions(time=0))

        print(
            {
                "state": state.position,
                "info": sprite_info.name,
                "commands": len(sprite_commands.commands),
                "stats": sprite_stats.command_count,
                "timeRange": sprite_time_range,
                "active": active,
                "inBounds": in_bounds,
                "initialState": initial_state.name,
                "cleared": cleared,
                "writeOsbBytes": len(osb_text),
                "anchor": {"x": anchor.x, "y": anchor.y},
                "positionAt": sampled.position,
                "scaleAt": sampled.scale,
                "rotateAt": sampled.rotation,
                "opacityAt": sampled.opacity,
                "colorAt": sampled.color,
                "additiveAt": sampled.additive,
                "flipHAt": sampled.flip_h,
                "flipVAt": sampled.flip_v,
            }
        )

    create_storyboard(StoryboardOptions(width=640, height=480), run_example)


if __name__ == "__main__":
    main()
