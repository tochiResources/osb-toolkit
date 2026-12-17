"""Command helper client: selection, transforms, easing, quantization and generic call.

Run from the repository root:
    python examples/python/libraries/command.py
"""

from __future__ import annotations

import json
import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parents[1]))

from shared.helpers import STATELESS

from osbtk.api import CommandAPI
from osbtk.client import Command
from osbtk.client.options import CommandAlignCommandsOptions, CommandApplyBezierOptions, CommandApplyEasingOptions, CommandDuplicateCommandsOptions, CommandFilterCommandsOptions, CommandFlattenCommandsOptions, CommandMapCommandsOptions, CommandMergeCommandsOptions, CommandQuantizeCommandsOptions, CommandRandomizeCommandsOptions, CommandRemoveCommandsOptions, CommandReverseCommandsOptions, CommandScaleCommandsOptions, CommandSelectCommandsOptions, CommandSetEasingOptions, CommandShiftCommandsOptions, CommandSplitCommandsOptions, HelperOptions
from osbtk.models import (
    CommandValue,
    EasingValue,
    OsbEasing,
    FlattenMode,
    StoryboardCommand,
    StoryboardCommandKind,
)


def scalar(value: float | int) -> CommandValue:
    return CommandValue.from_json(
        json.dumps({"kind": "scalar", "value": value})
    )


def fade_command(
    start_time: float,
    end_time: float,
    start: float,
    end: float,
) -> StoryboardCommand:
    return StoryboardCommand(
        kind=StoryboardCommandKind.FADE,
        startTime=start_time,
        endTime=end_time,
        easing=EasingValue(OsbEasing.NONE),
        start=scalar(start),
        end=scalar(end),
    )


def main() -> None:
    command_client = Command
    commands = [
        fade_command(0, 100, 0, 1),
        fade_command(200, 300, 1, 0),
    ]
    results = {
        "align": command_client.align_commands(
            CommandAlignCommandsOptions(
                commands=commands,
                beat=500,
                offset=0,
                subdivision=4,
                valueStep=0,
            )
        ),
        "applyBezier": command_client.apply_bezier(
            CommandApplyBezierOptions(
                commands=commands,
                kind=StoryboardCommandKind.FADE,
                x1=0.42,
                y1=0,
                x2=0.58,
                y2=1,
                samples=4,
            )
        ),
        "applyEasing": command_client.apply_easing(
            CommandApplyEasingOptions(
                commands=commands,
                kind=StoryboardCommandKind.FADE,
                easing=OsbEasing.OUTQUAD,
                samples=4,
            )
        ),
        "call": command_client.call(
            HelperOptions(
                name="command.shiftCommands",
                input={
                    "commands": [command.to_dict() for command in commands],
                    "delta": 50,
                },
            )
        ),
        "duplicate": command_client.duplicate_commands(
            CommandDuplicateCommandsOptions(commands=commands, offset=1000, count=2)
        ),
        "filter": command_client.filter_commands(
            CommandFilterCommandsOptions(
                commands=commands,
                kind=StoryboardCommandKind.FADE,
                start=0,
                end=150,
            )
        ),
        "flatten": command_client.flatten_commands(
            CommandFlattenCommandsOptions(commands=commands, mode=FlattenMode.MEAN)
        ),
        "map": command_client.map_commands(
            CommandMapCommandsOptions(
                commands=commands,
                valueScale=2,
                valueOffset=0,
            )
        ),
        "merge": command_client.merge_commands(
            CommandMergeCommandsOptions(commands=commands, tolerance=0)
        ),
        "quantize": command_client.quantize_commands(
            CommandQuantizeCommandsOptions(
                commands=commands,
                timeStep=50,
                valueStep=0.1,
            )
        ),
        "randomize": command_client.randomize_commands(
            CommandRandomizeCommandsOptions(
                commands=commands,
                seed=1,
                min=0,
                max=1,
            )
        ),
        "remove": command_client.remove_commands(
            CommandRemoveCommandsOptions(
                commands=commands,
                kind=StoryboardCommandKind.FADE,
                start=0,
                end=100,
            )
        ),
        "reverse": command_client.reverse_commands(
            CommandReverseCommandsOptions(commands=commands, start=0, end=300)
        ),
        "scale": command_client.scale_commands(
            CommandScaleCommandsOptions(commands=commands, factor=2, anchor=0)
        ),
        "select": command_client.select_commands(
            CommandSelectCommandsOptions(commands=commands, start=150)
        ),
        "setEasing": command_client.set_easing(
            CommandSetEasingOptions(commands=commands, easing=OsbEasing.OUTQUAD)
        ),
        "shift": command_client.shift_commands(
            CommandShiftCommandsOptions(commands=commands, delta=100)
        ),
        "split": command_client.split_commands(
            CommandSplitCommandsOptions(commands=commands, at=150)
        ),
    }

    print(results)


if __name__ == "__main__":
    main()
