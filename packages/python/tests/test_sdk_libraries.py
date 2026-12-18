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
    Generator as OsbClientGenerator,
    Layer as OsbClientLayer,
    Node2d as Node2dClient,
    Node3d as Node3dClient,
    Sample as OsbClientSample,
    Scene2d as Scene2dClient,
    Scene3d as Scene3dClient,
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
    Node2d as Node2dModel,
    Node3d as Node3dModel,
    OptimizeOptions,
    OsbLoopType,
    OsbOrigin,
    RgbaColor,
    Scene,
    Scene2d as Scene2dModel,
    Scene3d as Scene3dModel,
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



class SdkTestsLibraries(unittest.TestCase):
    def test_bakes_a_typed_3d_scene_with_a_2d_subtree(self) -> None:
        scene2d = Scene2dClient()
        leaf = scene2d.get_layer2d("Foreground").create_sprite(
            texturePath="sb/2d.png", origin=OsbOrigin.CENTRE
        )
        root = scene2d.create_node(None, "root")
        with_leaf = root.add_child(Node2dModel.from_dict(leaf.value.to_dict()))
        subtree = Scene2dModel(
            root=Node2dModel.from_dict(with_leaf.value.to_dict())
        )
        scene3d = Scene3dClient()
        node_client = scene3d.get_layer3d("Foreground").create_sprite(texturePath="sb/3d.png")
        node = Node3dModel.from_dict(node_client.value.to_dict())
        node.scene2d = subtree
        scene_root = scene3d.add_child(node)
        scene = Scene3dModel(
            nodes=[
                Node3dModel.from_dict(child.to_dict())
                for child in (scene_root.value.children or [])
            ]
        )
        self.assertIsNotNone(Scene3dClient(scene).time_range())
        generator = OsbClientGenerator()
        try:
            baked = generator.generate_scene(Scene(scene3d=scene))
        finally:
            generator.close()
        paths = {
            sprite.texture_path
            for layer in baked.layers
            for sprite in layer.sprites
        }
        self.assertIn("sb/3d.png", paths)
        self.assertIn("sb/2d.png", paths)

    def test_drives_the_curve_library(self) -> None:
        curve = CurveSpec(
            kind=CurveKind("Linear"),
            points=[Vector2(x=0.0, y=0.0), Vector2(x=100.0, y=0.0)],
        )
        self.assertAlmostEqual(client.curve.length(curve), 100.0, places=6)
        self.assertAlmostEqual(client.curve.point(curve, 0.5).x, 50.0, places=6)
        self.assertEqual(len(client.curve.sample(curve, 3).points), 3)
        self.assertAlmostEqual(client.curve.bounding_box(curve).max.x, 100.0, places=6)
        simplified = client.curve.simplify(
            [
                Vector2(x=0.0, y=0.0),
                Vector2(x=1.0, y=0.05),
                Vector2(x=2.0, y=0.0),
                Vector2(x=3.0, y=0.0),
            ],
            0.1,
        )
        self.assertEqual(len(simplified.points), 2)
        self.assertAlmostEqual(client.curve.normal(curve, 0.5).x, 0.0, places=6)
        self.assertAlmostEqual(client.curve.curvature(curve, 0.5), 0.0, places=6)
        self.assertAlmostEqual(
            client.curve.distance_to(curve, Vector2(x=50.0, y=10.0)), 10.0, places=6
        )
        self.assertEqual(len(client.curve.offset(curve, 5.0).points), 2)
        self.assertEqual(len(client.curve.arc(Vector2(x=0.0, y=0.0), 10.0, 0.0, 180.0, 3).points), 3)
        self.assertEqual(len(client.curve.ellipse(Vector2(x=0.0, y=0.0), 4.0, 2.0, 4).points), 4)
        hit = client.curve.line_intersect(
            Vector2(x=0.0, y=0.0),
            Vector2(x=10.0, y=10.0),
            Vector2(x=0.0, y=10.0),
            Vector2(x=10.0, y=0.0),
        )
        self.assertIsNotNone(hit)
        self.assertAlmostEqual(hit.x, 5.0, places=6)

    def test_diagnoses_storyboards_and_mapsets(self) -> None:
        report = client.diagnostics.diagnose_osu(
            "osu file format v14\n\n[General]\nAudioFilename: song.mp3\nMode: 0\n"
        )
        self.assertGreaterEqual(report.error_count, 1)
        osb_report = client.diagnostics.diagnose_osb(
            '[Events]\nSprite,Foreground,Centre,"sb/dot.png",320,240\n F,0,0,100,0,1\n'
        )
        self.assertEqual(osb_report.diagnostics, [])

    def test_optimizes_storyboards(self) -> None:
        result = client.optimize.optimize_osb(
            '[Events]\nSprite,Foreground,Centre,"sb/dot.png",320,240\n'
            " F,0,0,100,0,1\n F,0,0,100,0,1\n",
            OptimizeOptions(deduplicate=True),
        )
        self.assertEqual(result.stats.deduplicated, 1)
        self.assertIn("Sprite", result.osb)

    def test_surfaces_image_errors(self) -> None:
        with self.assertRaises(ApiException):
            client.image.info("does-not-exist.png")

    def test_surfaces_media_errors(self) -> None:
        with self.assertRaises(ApiException):
            client.media.info("does-not-exist.mp4")

    def test_runs_a_generator_backed_effect(self) -> None:
        class Pulse(EffectGenerator):
            def generate(self):
                self.get_layer("Foreground").create_sprite("sb/dot.png", "Centre")
                return self.storyboard()

        effect = Pulse()
        try:
            effect.generate()
            self.assertEqual(effect.sprite_count(), 1)
        finally:
            effect.close()

    def test_authors_a_sprite_through_the_facade(self) -> None:
        captured = []

        class Effect(EffectGenerator):
            def generate(self):
                layer = self.get_layer("Foreground")
                sprite = layer.create_sprite("sb/dot.png", "Centre")
                sprite.move("None", 0, 1000, {"x": 0.0, "y": 0.0}, {"x": 100.0, "y": 0.0})
                sprite.start_loop_group(1000, 2)
                sprite.fade(0, 100, 0.0, 1.0)
                sprite.fade(150, 1.0)
                sprite.end_group()
                captured.append((sprite.state_at(500).position.x, self.sprite_count()))
                return self.storyboard()

        effect = Effect()
        try:
            effect.generate()
        finally:
            effect.close()
        self.assertAlmostEqual(captured[0][0], 50.0, places=4)
        self.assertEqual(captured[0][1], 1)

    def test_animates_and_samples_a_sprite_anchor(self) -> None:
        captured = []

        class Effect(EffectGenerator):
            def generate(self):
                layer = self.get_layer("Foreground")
                sprite = layer.create_sprite("sb/dot.png", "Centre")
                sprite.anchor("None", 0, 1000, {"x": 0.0, "y": 0.0}, {"x": 100.0, "y": 50.0})
                captured.append(sprite.state_at(500).anchor)
                return self.storyboard()

        effect = Effect()
        try:
            effect.generate()
        finally:
            effect.close()
        self.assertAlmostEqual(captured[0].x, 50.0, places=4)
        self.assertAlmostEqual(captured[0].y, 25.0, places=4)

    def test_reads_back_the_built_storyboard(self) -> None:
        captured = []

        class Effect(EffectGenerator):
            def generate(self):
                layer = self.get_layer("Foreground")
                sprite = layer.create_sprite("sb/dot.png", "Centre")
                sprite.fade(0, 1000, 0.0, 1.0)
                storyboard = self.storyboard()
                foreground = next(
                    entry for entry in storyboard.layers if entry.identifier == "Foreground"
                )
                captured.append(
                    (
                        foreground.sprites[0].texture_path,
                        foreground.sprites[0].commands[0].kind,
                    )
                )
                return self.storyboard()

        effect = Effect()
        try:
            effect.generate()
        finally:
            effect.close()
        self.assertEqual(captured[0][0], "sb/dot.png")
        self.assertEqual(captured[0][1], "fade")

    def test_nests_groups_through_the_facade(self) -> None:
        captured = []

        class Effect(EffectGenerator):
            def generate(self):
                group = self.get_layer("Group")
                group.create_sprite("sb/group.png", "Centre")
                child = group.create_group()
                child.create_sprite("sb/child.png", "Centre")
                child.reverse_depth(True)
                child.add_index(3)
                child.add_index(-1)
                indexes = child.indexes()
                captured.append((indexes.highest, indexes.lowest, self.sprite_count()))
                child.discard()
                captured.append(self.sprite_count())
                return self.storyboard()

        effect = Effect()
        try:
            effect.generate()
        finally:
            effect.close()
        self.assertEqual(captured[0], (3.0, -1.0, 2))
        self.assertEqual(captured[1], 1)



if __name__ == "__main__":
    unittest.main()
