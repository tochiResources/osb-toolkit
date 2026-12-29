"""Typed motion-graphics helper namespaces and the generated Helpers client.

Run from the repository root:
    python examples/python/libraries/helpers.py
"""

from __future__ import annotations

import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parents[1]))

from helpers import RGB, STATELESS

from osbtk import client
from osbtk.api import HelpersAPI
from osbtk.client import Helpers
from osbtk.client.options import HelperOptions
from osbtk.models import OsbEasing, OsbOrigin


def main() -> None:
    channel = {
        "keys": [
            {"time": 0, "value": [0, 0]},
            {"time": 1000, "value": [100, 50]},
        ]
    }

    commands = [
        {
            "kind": "fade",
            "startTime": 0,
            "endTime": 100,
            "easing": OsbEasing.NONE.value,
            "start": {"kind": "scalar", "value": 0},
            "end": {"kind": "scalar", "value": 1},
        }
    ]

    timeline = {"clips": []}

    # `call` runs any helper by its operation name; the typed helpers below call one directly.
    helper_results = {
        "call": client.helpers.call(
            "easing.stretchEasing",
            {
                "easing": OsbEasing.INQUAD.value,
                "t": 50,
                "from": 0,
                "to": 100,
            },
        ),
        "keyframeCall": client.helpers.scale_keyframes(channel, 2),
        "commandCall": client.storyboarding.Commands.shift_commands(commands, 50),
        "colorCall": client.helpers.lighten(RGB, 0.2),
        "originCall": client.helpers.resolve_anchor("Centre", {"x": 10, "y": -5}, 100, 100),
        "easingCall": client.helpers.amplify_easing("InQuad", 0.5, 2),
        "timelineCall": client.helpers.timeline_duration(timeline),
        "scene2dCall": client.helpers.resolve_scene2d({"root": {"name": "root", "children": []}}),
        "scene3dCall": client.storyboarding3d.Helpers.orbit(radius_x=10, radius_y=10, count=5),
    }

    helper_client = Helpers

    helper_service = {
        "call": helper_client.call(
            HelperOptions(
                name="easing.stretchEasing",
                input={
                    "easing": OsbEasing.INQUAD.value,
                    "t": 50,
                    "from": 0,
                    "to": 100,
                },
            )
        ),
        "commands": helper_client.commands(
            HelperOptions(
                name="command.shiftCommands",
                input={"commands": commands, "delta": 50},
            )
        ),
        "keyframes": helper_client.keyframes(
            HelperOptions(
                name="keyframe.scaleKeyframes",
                input={"channel": channel, "factor": 2},
            )
        ),
    }

    print({"helperResults": helper_results, "helperService": helper_service})


if __name__ == "__main__":
    main()
