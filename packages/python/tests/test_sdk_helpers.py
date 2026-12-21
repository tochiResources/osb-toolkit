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
from osbtk.api import EasingAPI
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
    OsbEasing,
    Keyframe3,
    Node2d,
    OptimizeOptions,
    OsbLoopType,
    OsbOrigin,
    RgbaColor,
    Scene2d,
    Scene3d,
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



class SdkTestsHelpers(unittest.TestCase):
    def test_shares_the_motion_graphics_helpers(self) -> None:
        scaled = client.helpers.call(            "keyframe.scaleKeyframes",
            {
                "channel": {
                    "keys": [
                        {"time": 0.0, "value": [1.0, 2.0]},
                        {"time": 100.0, "value": [3.0, 4.0]},
                    ]
                },
                "factor": 2.0,
            },
        )
        self.assertAlmostEqual(scaled["keys"][1]["value"][0], 6.0, 6)
        self.assertAlmostEqual(scaled["keys"][1]["value"][1], 8.0, 6)

        resolved = client.helpers.resolve_anchor("Centre", {"x": 10.0, "y": -5.0}, 100.0, 100.0)
        self.assertAlmostEqual(resolved["x"], 60.0, 6)
        self.assertAlmostEqual(resolved["y"], 45.0, 6)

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
                "startTime": 100.0,
                "endTime": 200.0,
                "easing": "None",
                "start": {"kind": "scalar", "value": 1.0},
                "end": {"kind": "scalar", "value": 0.0},
            },
        ]
        flattened = client.helpers.transform_commands(
            commands, "fade", "keyframe.flatten", {"mode": "mean"}
        )
        self.assertEqual(len(flattened), 1)
        self.assertEqual(flattened[0]["startTime"], 0.0)
        self.assertEqual(flattened[0]["endTime"], 200.0)

    def test_manipulates_easings_timelines_and_depth_anchors(self) -> None:
        # InQuad at 0.5 is 0.25; amplifying about linear gives 0.5 + (0.25-0.5)*2.
        self.assertAlmostEqual(client.helpers.amplify_easing("InQuad", 0.5, 2.0), 0.0, 6)

        timeline = {
            "clips": [
                {"start": 0.0, "channel": {"keys": [{"time": 0.0, "value": [0.0]}, {"time": 100.0, "value": [1.0]}]}},
                {"start": 200.0, "channel": {"keys": [{"time": 0.0, "value": [0.0]}, {"time": 100.0, "value": [1.0]}]}},
            ]
        }
        self.assertAlmostEqual(client.helpers.timeline_duration(timeline), 300.0, 6)
        flushed = client.helpers.flush_timeline(timeline)
        self.assertEqual(flushed["clips"][1]["channel"]["keys"][0]["time"], 200.0)
        self.assertEqual(len(client.helpers.merge_timelines(timeline, timeline)["clips"]), 4)

        anchor = client.helpers.resolve_anchor_3d(
            "Centre", {"x": 10.0, "y": -5.0, "z": 42.0}, 100.0, 100.0
        )
        self.assertAlmostEqual(anchor["z"], 42.0, 6)

    def test_exports_a_live_storyboard_model_and_round_trips(self) -> None:
        class Rich(EffectGenerator):
            def generate(self):
                layer = self.get_layer("Foreground")
                dot = layer.create_sprite("sb/dot.png", "Centre", {"x": 320.0, "y": 240.0})
                dot.move("OutQuad", 0, 1000, {"x": 320.0, "y": 240.0}, {"x": 320.0, "y": 200.0})
                dot.fade("None", 0, 200, 0.0, 1.0)
                dot.additive(0, 100)
                dot.flip_h(100, 200)
                dot.flip_v(200, 300)
                dot.start_loop_group(400, 2)
                dot.scale("OutQuad", 0, 200, 1.0, 2.0)
                dot.end_group()
                dot.start_trigger_group("Passing", 100, 300, 1)
                dot.fade("None", 0, 100, 1.0, 0.0)
                dot.end_group()
                lyrics = self.get_layer("Lyrics")
                line = lyrics.create_sprite("sb/lyric.png", "Centre", {"x": 100.0, "y": 100.0})
                line.fade("None", 0, 500, 0.0, 1.0)
                return self.storyboard()

        effect = Rich()
        try:
            storyboard = effect.generate()
            result = client.optimize.optimize_storyboard(storyboard, OptimizeOptions())
            self.assertIn('"sb/lyric.png"', result.osb)
            self.assertIn("L,400,2", result.osb)
            self.assertIn("T,Passing", result.osb)
            self.assertIn("P,", result.osb)
            report = client.diagnostics.diagnose_osb(result.osb)
            self.assertEqual(report.error_count, 0)
            self.assertEqual(report.warning_count, 0)
            self.assertGreaterEqual(client.parsing.parse_osb(result.osb).sprite_count, 2)

            flat = client.optimize.optimize_storyboard(
                storyboard, OptimizeOptions(flatten_loops=True, flatten_triggers=True)
            )
            self.assertNotIn("\n L,", flat.osb)
            self.assertNotIn("\n T,", flat.osb)
            self.assertGreater(flat.stats.loops_flattened, 0)
            self.assertGreater(flat.stats.triggers_flattened, 0)

            sb = Generator()
            try:
                import tempfile

                with tempfile.TemporaryDirectory() as directory:
                    path = Path(directory) / "storyboard.osb"
                    path.write_text(result.osb, encoding="utf-8")
                    sb.import_osb(str(path))
                    reimported = sb.storyboard()
                    again = client.optimize.optimize_storyboard(reimported, OptimizeOptions())
                    self.assertEqual(again.osb, result.osb)
            finally:
                sb.close()
        finally:
            effect.close()

    def test_command_helpers_preserve_parameter_subtypes(self) -> None:
        commands = [
            {
                "kind": "parameter",
                "startTime": 0.0,
                "endTime": 100.0,
                "easing": "None",
                "start": {"kind": "parameter", "value": {"additive": 1.0}},
                "end": {"kind": "parameter", "value": {"additive": 1.0}},
            },
            {
                "kind": "parameter",
                "startTime": 100.0,
                "endTime": 200.0,
                "easing": "None",
                "start": {"kind": "parameter", "value": {"flipHorizontal": 1.0}},
                "end": {"kind": "parameter", "value": {"flipHorizontal": 1.0}},
            },
        ]
        scaled = client.helpers.transform_commands(
            commands, "parameter", "keyframe.scaleKeyframes", {"factor": 2.0}
        )
        self.assertEqual(len(scaled), 2)
        self.assertEqual(scaled[0]["start"]["value"], {"additive": 2.0})
        self.assertEqual(scaled[0]["end"]["value"], {"additive": 2.0})
        self.assertEqual(scaled[1]["start"]["value"], {"flipHorizontal": 2.0})
        self.assertEqual(scaled[1]["end"]["value"], {"flipHorizontal": 2.0})

    def test_scene2d_honours_sprite_transform_and_inheritance_flags(self) -> None:
        scene = {
            "root": {
                "transform": {
                    "position": {"keys": [{"time": 0.0, "value": [10.0, 0.0]}]},
                    "opacity": {"keys": [{"time": 0.0, "value": [0.5]}]},
                },
                "inheritsOpacity": False,
                "inheritsTransform": False,
                "children": [
                    {
                        "sprite": {
                            "texturePath": "sb/dot.png",
                            "origin": "Centre",
                            "transform": {
                                "position": {
                                    "keys": [
                                        {"time": 0.0, "value": [0.0, 0.0]},
                                        {"time": 100.0, "value": [100.0, 0.0]},
                                    ]
                                }
                            },
                        }
                    }
                ],
            }
        }
        resolved = client.helpers.resolve_scene2d(
            scene, {"startTime": 0.0, "endTime": 100.0, "timeStep": 100.0}
        )
        commands = resolved[0]["commands"]
        # Only x changes, so the bake writes a moveX.
        move = next(command for command in commands if command["kind"] == "moveX")
        self.assertAlmostEqual(move["start"]["value"], 0.0, 6)
        self.assertAlmostEqual(move["end"]["value"], 100.0, 6)
        fade = next(command for command in commands if command["kind"] == "fade")
        self.assertAlmostEqual(fade["start"]["value"], 1.0, 6)

    def test_renders_shapes(self) -> None:
        import tempfile

        with tempfile.TemporaryDirectory() as directory:
            output = str(Path(directory) / "render.png")
            info = client.image_gen.render_shapes(
                32,
                32,
                [
                    Shape(
                        kind=ShapeKind("Rect"),
                        center=Vector2(x=16.0, y=16.0),
                        size=Vector2(x=20.0, y=20.0),
                        fill=RgbaColor(r=10, g=20, b=30, a=255),
                    )
                ],
                output,
            )
            self.assertEqual(info.width, 32)




if __name__ == "__main__":
    unittest.main()
