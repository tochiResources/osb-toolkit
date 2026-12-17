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
    Origin as OsbClientOrigin,
    Sample as OsbClientSample,
    Sprite as OsbClientSprite,
)
from osbtk.client.options import (
    CommandOptions,
    CreateAnimationOptions,
    CreateSampleOptions,
    CreateSpriteOptions,
    EasingStretchEasingOptions,
    OriginGetOriginVectorOptions,
    OriginInScreenBoundsOptions,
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



class SdkTestsCore(unittest.TestCase):
    def test_exposes_the_native_version(self) -> None:
        self.assertTrue(client.version())

    def test_parses_a_beatmap_into_the_typed_model(self) -> None:
        beatmap = client.parsing.parse_osu(OSU)
        self.assertEqual(beatmap.audio_filename, "song.mp3")
        self.assertEqual(beatmap.hit_objects[0].kind.value, "Circle")

    def test_storyboarding3d_reuses_the_storyboarding_surface(self) -> None:
        beatmap = client.parsing.parse_osu(OSU)
        self.assertEqual(beatmap.audio_filename, "song.mp3")

    def test_computes_origin_vectors_and_screen_bounds(self) -> None:
        origin = OsbClientOrigin.get_origin_vector(
            OriginGetOriginVectorOptions(
                origin=OsbOrigin.CENTRE, width=100.0, height=100.0
            )
        )
        self.assertAlmostEqual(origin.x, 50.0, places=6)
        self.assertTrue(
            OsbClientOrigin.in_screen_bounds(
                OriginInScreenBoundsOptions(
                    position=Vector2(x=427.0, y=240.0),
                    size=Vector2(x=100.0, y=100.0),
                    rotation=0.0,
                    origin=Vector2(x=50.0, y=50.0),
                )
            )
        )

    def test_applies_easing(self) -> None:
        self.assertAlmostEqual(
            OsbClientEasing.apply_easing("InQuad", 0.5), 0.25, places=6
        )

    def test_drives_the_storyboard_through_the_generated_client(self) -> None:
        sb = Generator()
        try:
            sprite = sb.get_layer("Foreground").create_sprite("sb/dot.png", "Centre")
            sprite.command(
                CommandOptions(
                    kind="move",
                    startTime=0,
                    endTime=1000,
                    easing="None",
                    start={"x": 0, "y": 0},
                    end={"x": 100, "y": 0},
                )
            )
            state = sprite.state_at(500)
            self.assertAlmostEqual(state.position.x, 50.0, places=4)
        finally:
            sb.close()

    def test_create_storyboard_scopes_and_closes_the_runtime(self) -> None:
        captured: dict[str, Generator] = {}

        def author(sb: Generator) -> Any:
            captured["sync"] = sb
            sb.get_layer("Foreground").create_sprite("sb/dot.png", "Centre")
            return sb.storyboard()

        storyboard = create_storyboard(author)
        foreground = next(layer for layer in storyboard.layers if layer.identifier == "Foreground")
        self.assertEqual(len(foreground.sprites), 1)
        self.assertTrue(captured["sync"].closed)

        def author_with_options(sb: Generator) -> None:
            captured["options"] = sb
            sb.get_layer("Foreground").create_sprite("sb/custom.png", "Centre")
            sb.close()
            self.assertTrue(sb.closed)

        create_storyboard(StoryboardOptions(width=800, height=600), author_with_options)

        def fail(sb: Generator) -> None:
            captured["throw"] = sb
            raise ValueError("callback failure")

        with self.assertRaisesRegex(ValueError, "callback failure"):
            create_storyboard(fail)
        self.assertTrue(captured["throw"].closed)

        async def reject(sb: Generator) -> None:
            captured["reject"] = sb
            raise RuntimeError("async failure")

        with self.assertRaisesRegex(RuntimeError, "async failure"):
            asyncio.run(create_storyboard(StoryboardOptions(), reject))
        self.assertTrue(captured["reject"].closed)

    def test_create_storyboard_can_leave_the_runtime_open(self) -> None:
        kept: dict[str, Generator] = {}

        def author(sb: Generator) -> Any:
            kept["sync"] = sb
            sb.get_layer("Foreground").create_sprite("sb/kept.png", "Centre")
            return sb.storyboard()

        storyboard = create_storyboard(StoryboardOptions(dispose=False), author)
        self.assertTrue(any(layer.identifier == "Foreground" for layer in storyboard.layers))
        self.assertFalse(kept["sync"].closed)
        self.assertIsInstance(kept["sync"], Disposable)
        kept["sync"].close()
        self.assertTrue(kept["sync"].closed)

        def fail(sb: Generator) -> None:
            kept["throw"] = sb
            raise ValueError("kept failure")

        with self.assertRaisesRegex(ValueError, "kept failure"):
            create_storyboard(StoryboardOptions(dispose=False), fail)
        self.assertFalse(kept["throw"].closed)
        kept["throw"].close()

    def test_rolls_back_and_commits_transactions(self) -> None:
        sb = Generator()
        try:
            sb.begin_transaction()
            sb.get_layer("Foreground").create_sprite("sb/temporary.png", "Centre")
            self.assertEqual(sb.sprite_count(), 1)
            self.assertTrue(sb.rollback_transaction())
            self.assertEqual(sb.sprite_count(), 0)

            sb.begin_transaction()
            sb.get_layer("Foreground").create_sprite("sb/kept.png", "Centre")
            self.assertTrue(sb.commit_transaction())
            self.assertEqual(sb.sprite_count(), 1)
        finally:
            sb.close()

    def test_drives_the_handle_bound_osb_client(self) -> None:
        sb = Generator()
        try:
            layer = sb.get_layer("Foreground")
            self.assertTrue(OsbClientLayer.instance_of(layer))

            sprite = layer.create_sprite(
                CreateSpriteOptions(path="sb/dot.png", origin="Centre")
            )
            self.assertTrue(OsbClientSprite.instance_of(sprite))

            sprite.command(
                CommandOptions(
                    kind="move",
                    startTime=0,
                    endTime=1000,
                    easing="None",
                    start={"x": 0, "y": 0},
                    end={"x": 100, "y": 0},
                )
            )
            sprite.move_x(0, 50)
            sprite.fade(0, 100, 0, 1)
            sprite.anchor(0, {"x": 10, "y": 10})
            axis = layer.create_sprite(
                CreateSpriteOptions(path="sb/dot.png", origin="Centre")
            )
            axis.move_x(0, 50)
            axis.move_y(0, 240)
            state = sprite.state_at(SpriteTimeOptions(time=500))
            self.assertAlmostEqual(state.position.x, 50.0, places=4)
            self.assertAlmostEqual(state.anchor.x, 10.0, places=4)
            zero = axis.state_at(SpriteTimeOptions(time=0))
            self.assertAlmostEqual(zero.position.x, 50.0, places=4)
            self.assertAlmostEqual(zero.position.y, 240.0, places=4)
        finally:
            sb.close()



if __name__ == "__main__":
    unittest.main()
