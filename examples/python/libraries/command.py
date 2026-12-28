"""Command factories and the command editing helpers.

Run from the repository root:
    python examples/python/libraries/command.py
"""

from __future__ import annotations

import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parents[1]))

import helpers  # noqa: F401  (puts the local SDK on the import path)

from osbtk import client

from osbtk.models import (
    Color4,
    CommandValue,
    FlattenMode,
    OsbEasing,
    ParameterType,
    StoryboardCommandKind,
    Vector2,
)


def main() -> None:
    command = client.command
    # Factories follow the OsbSprite argument order: easing, startTime, endTime, start, end.
    # Shorter forms drop the easing, or give one time and value for an instant command.
    commands = [
        command.create_fade(0, 100, 0, 1),
        command.create_fade(OsbEasing.OUTQUAD, 200, 300, 1, 0),
        command.create_move(0, Vector2(x=320, y=240)),
        command.create_move_x(OsbEasing.INOUTSINE, 0, 500, 100, 540),
        command.create_color(0, Color4(r=1, g=0.5, b=0.2, a=1)),
        command.create_parameter(0, 300, ParameterType.ADDITIVE),
        command.create_command(
            StoryboardCommandKind.ROTATE,
            0,
            CommandValue.from_dict({"kind": "scalar", "value": 0.5}),
        ),
    ]

    # Select the fade commands; most helpers below edit only these.
    fades = command.select_commands(commands, kind=StoryboardCommandKind.FADE)

    # Editing helpers take the command list first, then their main values.
    fade = StoryboardCommandKind.FADE

    # `alignCommands` snaps command times to a beat divided into subdivisions.
    results = {
        "align": command.align_commands(commands, beat=500, subdivision=4),

        # Bake an easing into a command: it is split into `samples` linear steps that follow the
        # curve.
        "applyBezier": command.apply_bezier(fades, fade, 0.42, 0, 0.58, 1, samples=4),
        "applyEasing": command.apply_easing(fades, fade, OsbEasing.OUTQUAD, samples=4),
        "call": command.call(
            "command.shiftCommands", {"commands": [c.to_dict() for c in commands], "delta": 50}
        ),

        # `duplicateCommands` repeats the commands `count` times, each copy `offset` ms later.
        "duplicate": command.duplicate_commands(fades, offset=1000, count=2),

        # `filterCommands` keeps and `removeCommands` drops the commands of a kind inside a time
        # window.
        "filter": command.filter_commands(commands, kind=fade, start=0, end=150),

        # `flattenCommands` collapses the values to one (here their mean); `mapCommands` scales
        # them; `mergeCommands` joins neighbours that continue each other.
        "flatten": command.flatten_commands(fades, mode=FlattenMode.MEAN),
        "map": command.map_commands(fades, valueScale=2),
        "merge": command.merge_commands(fades),

        # `quantizeCommands` rounds times and values to steps; `randomizeCommands` replaces the
        # values with seeded random ones between min and max.
        "quantize": command.quantize_commands(fades, timeStep=50, valueStep=0.1),
        "randomize": command.randomize_commands(fades, seed=1, min=0, max=1),
        "remove": command.remove_commands(commands, kind=fade, start=0, end=100),

        # Time edits: reverse inside a window, scale by a factor, change the easing, shift by a
        # delta or split at a time.
        "reverse": command.reverse_commands(fades, 0, 300),
        "scale": command.scale_commands(fades, 2),
        "setEasing": command.set_easing(fades, OsbEasing.OUTQUAD),
        "shift": command.shift_commands(commands, 100),
        "split": command.split_commands(fades, 150),
    }

    print(
        {
            "created": len(commands),
            "fades": len(fades),
            **{
                name: len(value) if isinstance(value, list) else value
                for name, value in results.items()
            },
        }
    )


if __name__ == "__main__":
    main()
