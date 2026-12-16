"""The Python SDK: generated OpenAPI models and clients driven through the native
bridge transport, with the shared golden corpus for parity."""

from __future__ import annotations

import asyncio
import json
import math
import unittest
from pathlib import Path
from typing import Any

from osbtk import (
    Disposable,
    EffectGenerator,
    Generator,
    StoryboardOptions,
    create_storyboard,
    client,
)
from osbtk.api.easing_api import EasingAPI
from osbtk.client import (
    Animation as OsbClientAnimation,
    Easing as OsbClientEasing,
    Layer as OsbClientLayer,
    Sample as OsbClientSample,
    Sprite as OsbClientSprite,
)
from osbtk.client.options import (
    CommandOptions,
    CreateAnimationOptions,
    CreateSampleOptions,
    CreateSpriteOptions,
    EasingStretchEasingOptions,
    GeneratorSpriteCreateOptions,
    SpriteTimeOptions,
    to_kwargs,
)
from osbtk.libraries._client import STATELESS
from osbtk.exceptions import ApiException
from osbtk.models import (
    Camera3d,
    CommandRequest,
    CreateSpriteRequest,
    CurveKind,
    CurveSpec,
    Easing,
    Keyframe3,
    Node2d,
    OptimizeOptions,
    OsbLoopType,
    OsbOrigin,
    RgbaColor,
    Scene2d,
    Scene3d,
    SceneKind,
    Sprite2d,
    Shape,
    ShapeKind,
    SpriteTimeRequest,
    Vector2,
)

OSU = (
    "osu file format v14\n\n[General]\nAudioFilename: song.mp3\nMode: 0\n"
    "[TimingPoints]\n0,500,4,2,1,100,1,0\n"
    "[HitObjects]\n256,192,1000,1,0\n"
)



class SdkTestsScenes(unittest.TestCase):
    def test_applies_group_transforms_to_descendant_sprites(self) -> None:
        captured = []

        class Effect(EffectGenerator):
            def generate(self):
                foreground = self.get_layer("Foreground")
                group = foreground.create_group()
                group.rotate("None", 0, 1000, 0.0, math.pi / 2)
                child = group.create_sprite(
                    "sb/dot.png",
                    "Centre",
                    {"x": 10.0, "y": 0.0},
                )
                captured.append(child.state_at(500))
                captured.append(group.state_at(500).rotation)
                return self.storyboard()

        effect = Effect()
        try:
            effect.generate()
        finally:
            effect.close()
        quarter = math.pi / 4
        self.assertAlmostEqual(captured[0].position.x, 10 * math.cos(quarter), places=4)
        self.assertAlmostEqual(captured[0].position.y, 10 * math.sin(quarter), places=4)
        self.assertAlmostEqual(captured[1], quarter, places=4)

    def test_runs_the_motion_graphics_helpers(self) -> None:
        channel = {
            "keys": [
                {"time": 0.0, "value": [1.0, 2.0]},
                {"time": 100.0, "value": [3.0, 4.0]},
            ]
        }
        scaled = client.storyboarding3d.Helpers.scale_keyframes(channel, 2.0)
        self.assertAlmostEqual(scaled["keys"][1]["value"][0], 6.0, 6)
        self.assertAlmostEqual(scaled["keys"][1]["value"][1], 8.0, 6)

        orbit = client.storyboarding3d.Helpers.orbit(radius_x=10.0, radius_y=10.0, count=5)
        self.assertEqual(len(orbit["keys"]), 5)

        points = client.storyboarding3d.Helpers.scatter(seed=1, count=3)
        self.assertEqual(len(points), 3)

        self.assertAlmostEqual(client.storyboarding3d.Helpers.stagger(3, 100.0), 300.0, 6)

    def test_runs_the_command_helpers(self) -> None:
        commands = [
            {
                "kind": "fade",
                "startTime": 0.0,
                "endTime": 100.0,
                "easing": "None",
                "start": {"kind": "scalar", "value": 0.0},
                "end": {"kind": "scalar", "value": 1.0},
            },
            {
                "kind": "fade",
                "startTime": 200.0,
                "endTime": 300.0,
                "easing": "None",
                "start": {"kind": "scalar", "value": 1.0},
                "end": {"kind": "scalar", "value": 0.0},
            },
        ]
        shifted = client.storyboarding.Commands.shift_commands(commands, 50.0)
        self.assertEqual(shifted[0].start_time, 50.0)

        selected = client.storyboarding.Commands.select_commands(commands, start=150.0)
        self.assertEqual(len(selected), 1)
        self.assertEqual(selected[0].start_time, 200.0)

        merged = client.storyboarding.Commands.merge_commands(commands)
        self.assertEqual(len(merged), 2)

        duplicated = client.storyboarding.Commands.duplicate_commands(commands, offset=1000.0, count=2)
        self.assertEqual(len(duplicated), 4)

    def test_matches_the_easing_and_timeline_golden_corpus(self) -> None:
        corpus = json.loads(
            (
                Path(__file__).resolve().parents[3]
                / "crates"
                / "osb-runtime"
                / "tests"
                / "golden"
                / "helpers"
                / "easing_timeline.json"
            ).read_text(encoding="utf-8")
        )
        for case in corpus["easing"]:
            actual = client.helpers.call(f"easing.{case['name']}", case["input"])
            expected = case["expected"]
            if isinstance(expected, list):
                self.assertEqual(len(expected), len(actual))
                for value, want in zip(actual, expected):
                    self.assertAlmostEqual(value, want, 6)
            else:
                self.assertAlmostEqual(actual, expected, 6)

        timeline = corpus["timeline"]["input"]
        self.assertAlmostEqual(
            client.helpers.timeline_duration(timeline), corpus["timeline"]["duration"], 6
        )
        flushed = client.helpers.flush_timeline(timeline)
        self.assertEqual(
            [
                [round(key["time"], 6) for key in clip["channel"]["keys"]]
                for clip in flushed["clips"]
            ],
            [
                [round(key["time"], 6) for key in clip["channel"]["keys"]]
                for clip in corpus["timeline"]["flush"]["clips"]
            ],
        )

    def test_re_eases_a_whole_3d_scene(self) -> None:
        scene = {
            "nodes": [
                {
                    "sprite": "sb/dot.png",
                    "position": [
                        {"time": 0.0, "value": [0.0, 0.0, 0.0]},
                        {"time": 100.0, "value": [100.0, 0.0, 0.0]},
                    ],
                    "children": [
                        {
                            "sprite": "sb/child.png",
                            "zDepth": [
                                {"time": 0.0, "value": 0.0},
                                {"time": 100.0, "value": 10.0},
                            ],
                        }
                    ],
                }
            ],
            "camera": {
                "position": [
                    {"time": 0.0, "value": [0.0, 0.0, 5.0]},
                    {"time": 100.0, "value": [0.0, 0.0, 10.0]},
                ]
            },
        }
        eased = client.helpers.apply_easing_to_scene(scene, "InQuad", 4)
        self.assertGreater(len(eased["nodes"][0]["children"][0]["zDepth"]), 2)
        self.assertGreater(len(eased["camera"]["position"]), 2)
        retimed = client.helpers.retime(eased, 2.0)
        self.assertEqual(retimed["nodes"][0]["position"][-1]["time"], 200.0)
        bezier = client.helpers.apply_bezier(scene, samples=4)
        self.assertGreater(len(bezier["nodes"][0]["position"]), 2)

        look = client.helpers.look_at([0.0, 0.0, 0.0], [0.0, 0.0, 10.0], [0.0, 1.0, 0.0])
        self.assertTrue(all(abs(component) < 1e-6 for component in look))
        positions = {
            "keys": [
                {"time": 0.0, "value": [0.0, 0.0, 0.0]},
                {"time": 100.0, "value": [10.0, 0.0, 0.0]},
            ]
        }
        facing = client.helpers.look_at_channel(positions, [0.0, 0.0, 10.0])
        self.assertEqual(len(facing["keys"]), 2)
        trails = client.helpers.trail(positions, count=3, spacing=100.0)
        self.assertEqual(len(trails), 3)
        self.assertEqual(trails[2]["keys"][0]["time"], 200.0)
        billboard = client.helpers.billboard([0.0, 0.0, 0.0], [0.0, 0.0, 5.0])
        self.assertTrue(all(abs(component) < 1e-6 for component in billboard))
        text = client.helpers.text(
            "AB",
            {
                "lineHeight": 16,
                "glyphs": {
                    "A": {"sprite": "sb/a.png", "advance": 10, "width": 8, "height": 12},
                    "B": {"sprite": "sb/b.png", "advance": 9, "width": 8, "height": 12},
                },
            },
        )
        self.assertEqual(2, len(text["glyphs"]))



if __name__ == "__main__":
    unittest.main()
