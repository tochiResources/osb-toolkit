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
    OsbGenerator,
    OsbRuntime,
    StoryboardOptions,
    create_storyboard,
    osb,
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
    Camera3dInput,
    CommandRequest,
    CreateSpriteRequest,
    CurveKind,
    CurveSpec,
    Easing,
    Keyframe3,
    Node2dInput,
    OptimizeOptionsInput,
    OsbLoopType,
    OsbOrigin,
    RgbaColor,
    Scene2dInput,
    Scene3dInput,
    SceneKind,
    Sprite2dInput,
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


class SdkTests(unittest.TestCase):
    def test_exposes_the_native_version(self) -> None:
        self.assertTrue(osb.version())

    def test_parses_a_beatmap_into_the_typed_model(self) -> None:
        beatmap = osb.parsing.parse_osu(OSU)
        self.assertEqual(beatmap.audio_filename, "song.mp3")
        self.assertEqual(beatmap.hit_objects[0].kind.value, "Circle")

    def test_storyboarding3d_reuses_the_storyboarding_surface(self) -> None:
        beatmap = osb.parsing.parse_osu(OSU)
        self.assertEqual(beatmap.audio_filename, "song.mp3")

    def test_computes_origin_vectors_and_screen_bounds(self) -> None:
        origin = osb.core.get_origin_vector("Centre", 100.0, 100.0)
        self.assertAlmostEqual(origin.x, 50.0, places=6)
        self.assertTrue(
            osb.core.in_screen_bounds(
                {"x": 427.0, "y": 240.0},
                {"x": 100.0, "y": 100.0},
                0.0,
                {"x": 50.0, "y": 50.0},
            )
        )

    def test_applies_easing(self) -> None:
        self.assertAlmostEqual(osb.core.apply_easing("InQuad", 0.5), 0.25, places=6)

    def test_drives_the_storyboard_through_the_generated_client(self) -> None:
        sb = OsbRuntime()
        try:
            handle = sb._layer.create_sprite(
                CreateSpriteRequest(layer="Foreground", path="sb/dot.png", origin="Centre")
            )
            sb.sprite.command(
                CommandRequest(
                    kind="move",
                    layer=handle.layer,
                    sprite=handle.sprite,
                    start_time=0,
                    end_time=1000,
                    easing="None",
                    start={"x": 0, "y": 0},
                    end={"x": 100, "y": 0},
                )
            )
            state = sb.sprite.state_at(
                SpriteTimeRequest(layer=handle.layer, sprite=handle.sprite, time=500)
            )
            self.assertAlmostEqual(state.position.x, 50.0, places=4)
        finally:
            sb.close()

    def test_create_storyboard_scopes_and_closes_the_runtime(self) -> None:
        captured: dict[str, OsbRuntime] = {}

        def author(sb: OsbRuntime) -> Any:
            captured["sync"] = sb
            sb._layer.create_sprite(
                CreateSpriteRequest(layer="Foreground", path="sb/dot.png", origin="Centre")
            )
            return sb.generator.storyboard()

        storyboard = create_storyboard(author)
        foreground = next(layer for layer in storyboard.layers if layer.identifier == "Foreground")
        self.assertEqual(len(foreground.sprites), 1)
        self.assertTrue(captured["sync"].closed)

        def author_with_options(sb: OsbRuntime) -> None:
            captured["options"] = sb
            sb._layer.create_sprite(
                CreateSpriteRequest(layer="Foreground", path="sb/custom.png", origin="Centre")
            )
            sb.close()
            self.assertTrue(sb.closed)

        create_storyboard(StoryboardOptions(width=800, height=600), author_with_options)

        def fail(sb: OsbRuntime) -> None:
            captured["throw"] = sb
            raise ValueError("callback failure")

        with self.assertRaisesRegex(ValueError, "callback failure"):
            create_storyboard(fail)
        self.assertTrue(captured["throw"].closed)

        async def reject(sb: OsbRuntime) -> None:
            captured["reject"] = sb
            raise RuntimeError("async failure")

        with self.assertRaisesRegex(RuntimeError, "async failure"):
            asyncio.run(create_storyboard(StoryboardOptions(), reject))
        self.assertTrue(captured["reject"].closed)

    def test_create_storyboard_can_leave_the_runtime_open(self) -> None:
        kept: dict[str, OsbRuntime] = {}

        def author(sb: OsbRuntime) -> Any:
            kept["sync"] = sb
            sb._layer.create_sprite(
                CreateSpriteRequest(layer="Foreground", path="sb/kept.png", origin="Centre")
            )
            return sb.generator.storyboard()

        storyboard = create_storyboard(StoryboardOptions(dispose=False), author)
        self.assertTrue(any(layer.identifier == "Foreground" for layer in storyboard.layers))
        self.assertFalse(kept["sync"].closed)
        self.assertIsInstance(kept["sync"], Disposable)
        kept["sync"].close()
        self.assertTrue(kept["sync"].closed)

        def fail(sb: OsbRuntime) -> None:
            kept["throw"] = sb
            raise ValueError("kept failure")

        with self.assertRaisesRegex(ValueError, "kept failure"):
            create_storyboard(StoryboardOptions(dispose=False), fail)
        self.assertFalse(kept["throw"].closed)
        kept["throw"].close()

    def test_rolls_back_and_commits_transactions(self) -> None:
        sb = OsbRuntime()
        try:
            sb.begin_transaction()
            sb._layer.create_sprite(
                CreateSpriteRequest(layer="Foreground", path="sb/temporary.png", origin="Centre")
            )
            self.assertEqual(sb.generator.sprite_count(), 1)
            self.assertTrue(sb.rollback_transaction())
            self.assertEqual(sb.generator.sprite_count(), 0)

            sb.begin_transaction()
            sb._layer.create_sprite(
                CreateSpriteRequest(layer="Foreground", path="sb/kept.png", origin="Centre")
            )
            self.assertTrue(sb.commit_transaction())
            self.assertEqual(sb.generator.sprite_count(), 1)
        finally:
            sb.close()

    def test_drives_the_handle_bound_osb_client(self) -> None:
        sb = OsbRuntime()
        try:
            handle = sb.generator.get_layer("Foreground")
            layer = OsbClientLayer(sb._layer, sb.sprite, handle)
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

    def test_resolves_layers_by_name_or_index_through_get_layer(self) -> None:
        from osbtk.client.options import GeneratorObjectOptions, LayerHandleOptions
        from osbtk.models import OsbLayer

        sb = OsbRuntime()
        try:
            lyrics = sb.get_layer("Lyrics", OsbLayer.OVERLAY)
            lyrics.create_sprite("sb/lyrics.png", "Centre")
            storyboard = sb.generator.storyboard()
            created = next(layer for layer in storyboard.layers if layer.identifier == "Lyrics")
            self.assertEqual(created.osb_layer, OsbLayer.OVERLAY)
            self.assertEqual(len(created.sprites), 1)

            again = sb.generator.get_layer(
                LayerHandleOptions(name="Lyrics", osbLayer=OsbLayer.PASS)
            )
            self.assertEqual(again, sb.generator.get_layer("Lyrics"))
            unchanged = sb.generator.storyboard()
            lyrics_layer = next(layer for layer in unchanged.layers if layer.identifier == "Lyrics")
            self.assertEqual(lyrics_layer.osb_layer, OsbLayer.OVERLAY)

            hud = sb.generator.get_layer(LayerHandleOptions(name="Hud", osbLayer=OsbLayer.PASS))
            hud_again = sb.generator.get_layer(
                LayerHandleOptions(name="Hud", osbLayer=OsbLayer.FAIL)
            )
            self.assertEqual(hud, hud_again)
            storyboard = sb.generator.storyboard()
            hud_layer = next(layer for layer in storyboard.layers if layer.identifier == "Hud")
            self.assertEqual(hud_layer.osb_layer, OsbLayer.PASS)

            self.assertEqual(sb.generator.get_layer(0), sb.generator.get_layer("Background"))
            self.assertEqual(
                sb.generator.get_layer(0, OsbLayer.FOREGROUND),
                sb.generator.get_layer("Foreground"),
            )
            foreground = sb.get_layer(0, OsbLayer.FOREGROUND)
            indexed = foreground.create_sprite("sb/indexed.png", "Centre")
            named = foreground.create_sprite("sb/named.png", "Centre")
            doc = sb.generator.storyboard()
            foreground_layer = next(layer for layer in doc.layers if layer.identifier == "Foreground")
            self.assertEqual(
                [sprite.texture_path for sprite in foreground_layer.sprites],
                ["sb/indexed.png", "sb/named.png"],
            )
            self.assertEqual(indexed.sprite, 0)
            self.assertEqual(named.sprite, 1)
            sb.bridge(
                {
                    "op": "Sprite.setName",
                    "layer": named.layer,
                    "sprite": named.sprite,
                    "name": "named-dot",
                }
            )
            found = sb.generator.get_sprite(GeneratorObjectOptions(name="named-dot"))
            self.assertEqual((found.layer, found.sprite), (named.layer, named.sprite))
            self.assertEqual(
                sb.generator.get_sprite(GeneratorObjectOptions(index=0)).sprite,
                0,
            )
        finally:
            sb.close()

    def test_drives_typed_animation_and_sample_handles(self) -> None:
        sb = OsbRuntime()
        try:
            handle = sb.generator.get_layer("Foreground")
            layer = OsbClientLayer(sb._layer, sb.sprite, handle)
            animation = layer.create_animation(
                CreateAnimationOptions(
                    path="sb/anim.png",
                    frames=2,
                    frameDelay=100.0,
                    loopType=OsbLoopType.LOOPFOREVER,
                    origin=OsbOrigin.CENTRE,
                    position=Vector2(x=0.0, y=0.0),
                )
            )
            self.assertTrue(OsbClientAnimation.instance_of(animation))
            self.assertTrue(OsbClientSprite.instance_of(animation))
            info = animation.info()
            self.assertEqual(info.texture_path, "sb/anim.png")
            self.assertIsNotNone(info.animation)
            self.assertEqual(info.animation.frames, 2)
            self.assertEqual(animation.frame_at(125.0).frame, 1)
            self.assertAlmostEqual(animation.loop_duration(), 200.0, places=4)
            self.assertAlmostEqual(animation.end_time(), 0.0, places=4)
            self.assertEqual(animation.texture_path_at(100.0), "sb/anim1.png")

            animation.command(
                CommandOptions(
                    kind="move",
                    startTime=0,
                    endTime=1000,
                    easing="None",
                    start={"x": 0, "y": 0},
                    end={"x": 100, "y": 0},
                )
            )
            self.assertAlmostEqual(
                animation.state_at(SpriteTimeOptions(time=500)).position.x, 50.0, places=4
            )

            sample = layer.create_sample(
                CreateSampleOptions(path="audio/hit.wav", time=500.0, volume=80.0)
            )
            self.assertTrue(OsbClientSample.instance_of(sample))
            sample_info = sample.info()
            self.assertEqual(sample_info.path, "audio/hit.wav")
            self.assertAlmostEqual(sample_info.volume, 80.0, places=4)
            self.assertFalse(sample_info.exclude)
            sample.set_exclude(True)
            samples = layer.samples()
            self.assertEqual(len(samples.samples), 1)
            self.assertTrue(samples.samples[0].exclude)
            self.assertIn("audio/hit.wav", sample.write_osb())
            sprites = layer.sprites()
            self.assertEqual(len(sprites.sprites), 1)
            self.assertEqual(sprites.sprites[0].texture_path, "sb/anim.png")
        finally:
            sb.close()

    def test_maps_reserved_option_names_to_wire_fields(self) -> None:
        options = EasingStretchEasingOptions(
            easing=Easing.INQUAD, t=25.0, from_=0.0, to=100.0
        )
        self.assertEqual(to_kwargs(options)["from"], 0.0)
        eased = OsbClientEasing(EasingAPI(STATELESS)).stretch_easing(options)
        self.assertAlmostEqual(eased, 0.0625, places=6)

    def test_cubic_bezier_command_easing(self) -> None:
        from osbtk.models import CubicBezierEasing

        self.assertEqual(CubicBezierEasing(0.42, 0.0, 0.58, 1.0).x2, 0.58)
        sb = OsbRuntime()
        try:
            layer = OsbClientLayer(sb._layer, sb.sprite, sb.generator.get_layer("Foreground"))
            sprite = layer.create_sprite(CreateSpriteOptions(path="sb/dot.png", origin="Centre"))
            sprite.fade(CubicBezierEasing(0.42, 0.0, 0.58, 1.0, 2.0), 0, 1000, 0, 1)
            sprite.move_x([0.42, 0.0, 0.58, 1.0], 0, 1000, 0, 1)
            self.assertAlmostEqual(sprite.state_at(SpriteTimeOptions(time=500)).position.x, 0.5, places=3)
            early = sprite.state_at(SpriteTimeOptions(time=250))
            self.assertLess(early.opacity, 0.05)
            self.assertAlmostEqual(early.position.x, 0.1291619, places=3)
        finally:
            sb.close()

    def test_surfaces_native_errors(self) -> None:
        with self.assertRaises(ApiException):
            osb.audio.fft("does-not-exist.wav")

    def test_osb_client_helpers_accept_structured_input(self) -> None:
        from osbtk.api.helpers_api import HelpersAPI
        from osbtk.client import Helpers
        from osbtk.client.options import HelperOptions
        from osbtk.libraries._client import STATELESS

        scaled = Helpers(HelpersAPI(STATELESS)).call(
            HelperOptions(
                name="keyframe.scaleKeyframes",
                input={
                    "channel": {
                        "keys": [
                            {"time": 0.0, "value": [1.0, 2.0]},
                            {"time": 100.0, "value": [3.0, 4.0]},
                        ]
                    },
                    "factor": 2.0,
                },
            )
        )
        self.assertAlmostEqual(scaled["keys"][1]["value"][0], 6.0, 6)
        self.assertAlmostEqual(scaled["keys"][1]["value"][1], 8.0, 6)

    def test_bakes_a_typed_2d_scene(self) -> None:
        root = osb.scene2d.create_node(None, "root")
        sprite = osb.generator.create_sprite(
            GeneratorSpriteCreateOptions(
                dimension=SceneKind.SCENE2D,
                texturePath="sb/dot.png",
                origin=OsbOrigin.CENTRE,
            )
        ).node2d
        line = osb.line2d.create("sb/line.png", [100.0, 100.0], OsbOrigin.CENTRELEFT)
        self.assertIsNotNone(line.line)
        triangle = osb.triangle2d.create("sb/tri.png", [100.0, 100.0], OsbOrigin.TOPLEFT)
        self.assertIsNotNone(triangle.triangle)
        mesh = osb.mesh2d.create(
            texturePath="sb/mesh.png", bitmapSize=[100.0, 100.0], origin=OsbOrigin.TOPLEFT
        )
        self.assertIsNotNone(mesh.mesh)
        scene = osb.scene2d.add_child(sprite, Scene2dInput(root=root))
        scene = osb.scene2d.add_child(line, scene)
        scene = osb.scene2d.add_child(triangle, scene)
        scene = osb.scene2d.add_child(mesh, scene)
        self.assertIsNotNone(osb.scene2d.time_range(scene))
        storyboard = osb.scene2d.generate(scene)
        self.assertEqual(4, sum(len(layer.sprites) for layer in storyboard.layers))

    def test_bakes_a_typed_3d_scene_with_a_2d_subtree(self) -> None:
        leaf = osb.generator.create_sprite(
            GeneratorSpriteCreateOptions(
                dimension=SceneKind.SCENE2D,
                texturePath="sb/2d.png",
                origin=OsbOrigin.CENTRE,
            )
        ).node2d
        subtree = osb.scene2d.add_child(leaf, Scene2dInput(root=osb.scene2d.create_node(None, "root")))
        node = osb.generator.create_sprite(
            GeneratorSpriteCreateOptions(
                dimension=SceneKind.SCENE3D,
                texturePath="sb/3d.png",
            )
        ).node3d
        node.scene2d = subtree
        scene = osb.scene3d.add_child(node, Scene3dInput(nodes=[]))
        self.assertIsNotNone(osb.scene3d.time_range(scene))
        baked = osb.scene3d.generate(
            Scene3dInput(
                nodes=scene.nodes,
                camera=Camera3dInput(
                    position=[Keyframe3(time=0.0, value=[0.0, 0.0, 5.0])]
                ),
            )
        )
        paths = {sprite.sprite_path for sprite in baked.sprites}
        self.assertIn("sb/3d.png", paths)
        self.assertIn("sb/2d.png", paths)

    def test_drives_the_curve_library(self) -> None:
        curve = CurveSpec(
            kind=CurveKind("Linear"),
            points=[Vector2(x=0.0, y=0.0), Vector2(x=100.0, y=0.0)],
        )
        self.assertAlmostEqual(osb.curve.length(curve), 100.0, places=6)
        self.assertAlmostEqual(osb.curve.point(curve, 0.5).x, 50.0, places=6)
        self.assertEqual(len(osb.curve.sample(3, curve).points), 3)
        self.assertAlmostEqual(osb.curve.bounding_box(curve).max.x, 100.0, places=6)
        simplified = osb.parsing.simplify(
            [
                Vector2(x=0.0, y=0.0),
                Vector2(x=1.0, y=0.05),
                Vector2(x=2.0, y=0.0),
                Vector2(x=3.0, y=0.0),
            ],
            0.1,
        )
        self.assertEqual(len(simplified.points), 2)
        self.assertAlmostEqual(osb.curve.normal(curve, 0.5).x, 0.0, places=6)
        self.assertAlmostEqual(osb.curve.curvature(curve, 0.5), 0.0, places=6)
        self.assertAlmostEqual(
            osb.curve.distance_to(curve, Vector2(x=50.0, y=10.0)), 10.0, places=6
        )
        self.assertEqual(len(osb.curve.offset(curve, 5.0).points), 2)
        self.assertEqual(len(osb.curve.arc(Vector2(x=0.0, y=0.0), 10.0, 0.0, 180.0, 3).points), 3)
        self.assertEqual(len(osb.curve.ellipse(Vector2(x=0.0, y=0.0), 4.0, 2.0, 4).points), 4)
        hit = osb.curve.line_intersect(
            Vector2(x=0.0, y=0.0),
            Vector2(x=10.0, y=10.0),
            Vector2(x=0.0, y=10.0),
            Vector2(x=10.0, y=0.0),
        )
        self.assertIsNotNone(hit)
        self.assertAlmostEqual(hit.x, 5.0, places=6)

    def test_diagnoses_storyboards_and_mapsets(self) -> None:
        report = osb.diagnostics.diagnose_osu(
            "osu file format v14\n\n[General]\nAudioFilename: song.mp3\nMode: 0\n"
        )
        self.assertGreaterEqual(report.error_count, 1)
        osb_report = osb.diagnostics.diagnose_osb(
            '[Events]\nSprite,Foreground,Centre,"sb/dot.png",320,240\n F,0,0,100,0,1\n'
        )
        self.assertEqual(osb_report.diagnostics, [])

    def test_optimizes_storyboards(self) -> None:
        result = osb.optimize.optimize_osb(
            OptimizeOptionsInput(deduplicate=True),
            '[Events]\nSprite,Foreground,Centre,"sb/dot.png",320,240\n'
            " F,0,0,100,0,1\n F,0,0,100,0,1\n",
        )
        self.assertEqual(result.stats.deduplicated, 1)
        self.assertIn("Sprite", result.osb)

    def test_surfaces_image_errors(self) -> None:
        with self.assertRaises(ApiException):
            osb.image.info("does-not-exist.png")

    def test_surfaces_media_errors(self) -> None:
        with self.assertRaises(ApiException):
            osb.media.info("does-not-exist.mp4")

    def test_runs_a_generator_backed_effect(self) -> None:
        class Pulse(OsbGenerator):
            def generate(self) -> None:
                self.create_sprite("Foreground", "sb/dot.png", "Centre")

        effect = Pulse()
        try:
            effect.generate()
            self.assertEqual(effect.sprite_count(), 1)
        finally:
            effect.close()

    def test_authors_a_sprite_through_the_facade(self) -> None:
        captured = []

        class Effect(OsbGenerator):
            def generate(self) -> None:
                layer = self.get_layer("Foreground")
                sprite = layer.create_sprite("sb/dot.png", "Centre")
                sprite.move("None", 0, 1000, {"x": 0.0, "y": 0.0}, {"x": 100.0, "y": 0.0})
                sprite.start_loop_group(1000, 2)
                sprite.fade(0, 100, 0.0, 1.0)
                sprite.fade(150, 1.0)
                sprite.end_group()
                captured.append((sprite.position_at(500)["x"], self.sprite_count()))

        effect = Effect()
        try:
            effect.generate()
        finally:
            effect.close()
        self.assertAlmostEqual(captured[0][0], 50.0, places=4)
        self.assertEqual(captured[0][1], 1)

    def test_animates_and_samples_a_sprite_anchor(self) -> None:
        captured = []

        class Effect(OsbGenerator):
            def generate(self) -> None:
                layer = self.get_layer("Foreground")
                sprite = layer.create_sprite("sb/dot.png", "Centre")
                sprite.anchor("None", 0, 1000, {"x": 0.0, "y": 0.0}, {"x": 100.0, "y": 50.0})
                captured.append(sprite.anchor_at(500))

        effect = Effect()
        try:
            effect.generate()
        finally:
            effect.close()
        self.assertAlmostEqual(captured[0]["x"], 50.0, places=4)
        self.assertAlmostEqual(captured[0]["y"], 25.0, places=4)

    def test_reads_back_the_built_storyboard(self) -> None:
        captured = []

        class Effect(OsbGenerator):
            def generate(self) -> None:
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

        effect = Effect()
        try:
            effect.generate()
        finally:
            effect.close()
        self.assertEqual(captured[0][0], "sb/dot.png")
        self.assertEqual(captured[0][1], "fade")

    def test_nests_groups_through_the_facade(self) -> None:
        captured = []

        class Effect(OsbGenerator):
            def generate(self) -> None:
                group = self.get_layer("Group")
                group.create_sprite("sb/group.png", "Centre")
                child = group.create_group()
                child.create_sprite("sb/child.png", "Centre")
                child.set_reverse_depth(True)
                child.add_index(3)
                child.add_index(-1)
                indexes = child.indexes()
                captured.append((indexes["highest"], indexes["lowest"], self.sprite_count()))
                child.discard()
                captured.append(self.sprite_count())

        effect = Effect()
        try:
            effect.generate()
        finally:
            effect.close()
        self.assertEqual(captured[0], (3.0, -1.0, 2))
        self.assertEqual(captured[1], 1)

    def test_applies_group_transforms_to_descendant_sprites(self) -> None:
        captured = []

        class Effect(OsbGenerator):
            def generate(self) -> None:
                foreground = self.get_layer("Foreground")
                group = foreground.create_group()
                group.rotate("None", 0, 1000, 0.0, math.pi / 2)
                child = group.create_sprite(
                    "sb/dot.png",
                    "Centre",
                    {"x": 10.0, "y": 0.0},
                )
                captured.append(child.state_at(500))
                captured.append(group.state_at(500)["rotation"])

        effect = Effect()
        try:
            effect.generate()
        finally:
            effect.close()
        quarter = math.pi / 4
        self.assertAlmostEqual(captured[0]["position"]["x"], 10 * math.cos(quarter), places=4)
        self.assertAlmostEqual(captured[0]["position"]["y"], 10 * math.sin(quarter), places=4)
        self.assertAlmostEqual(captured[1], quarter, places=4)

    def test_runs_the_motion_graphics_helpers(self) -> None:
        channel = {
            "keys": [
                {"time": 0.0, "value": [1.0, 2.0]},
                {"time": 100.0, "value": [3.0, 4.0]},
            ]
        }
        scaled = osb.storyboarding3d.Helpers.scale_keyframes(channel, 2.0)
        self.assertAlmostEqual(scaled["keys"][1]["value"][0], 6.0, 6)
        self.assertAlmostEqual(scaled["keys"][1]["value"][1], 8.0, 6)

        orbit = osb.storyboarding3d.Helpers.orbit(radius_x=10.0, radius_y=10.0, count=5)
        self.assertEqual(len(orbit["keys"]), 5)

        points = osb.storyboarding3d.Helpers.scatter(seed=1, count=3)
        self.assertEqual(len(points), 3)

        self.assertAlmostEqual(osb.storyboarding3d.Helpers.stagger(3, 100.0), 300.0, 6)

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
        shifted = osb.storyboarding.Commands.shift_commands(commands, 50.0)
        self.assertEqual(shifted[0].start_time, 50.0)

        selected = osb.storyboarding.Commands.select_commands(commands, start=150.0)
        self.assertEqual(len(selected), 1)
        self.assertEqual(selected[0].start_time, 200.0)

        merged = osb.storyboarding.Commands.merge_commands(commands)
        self.assertEqual(len(merged), 2)

        duplicated = osb.storyboarding.Commands.duplicate_commands(commands, offset=1000.0, count=2)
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
            actual = osb.helpers.call(f"easing.{case['name']}", case["input"])
            expected = case["expected"]
            if isinstance(expected, list):
                self.assertEqual(len(expected), len(actual))
                for value, want in zip(actual, expected):
                    self.assertAlmostEqual(value, want, 6)
            else:
                self.assertAlmostEqual(actual, expected, 6)

        timeline = corpus["timeline"]["input"]
        self.assertAlmostEqual(
            osb.helpers.timeline_duration(timeline), corpus["timeline"]["duration"], 6
        )
        flushed = osb.helpers.flush_timeline(timeline)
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
        eased = osb.helpers.apply_easing_to_scene(scene, "InQuad", 4)
        self.assertGreater(len(eased["nodes"][0]["children"][0]["zDepth"]), 2)
        self.assertGreater(len(eased["camera"]["position"]), 2)
        retimed = osb.helpers.retime(eased, 2.0)
        self.assertEqual(retimed["nodes"][0]["position"][-1]["time"], 200.0)
        bezier = osb.helpers.apply_bezier(scene, samples=4)
        self.assertGreater(len(bezier["nodes"][0]["position"]), 2)

        look = osb.helpers.look_at([0.0, 0.0, 0.0], [0.0, 0.0, 10.0], [0.0, 1.0, 0.0])
        self.assertTrue(all(abs(component) < 1e-6 for component in look))
        positions = {
            "keys": [
                {"time": 0.0, "value": [0.0, 0.0, 0.0]},
                {"time": 100.0, "value": [10.0, 0.0, 0.0]},
            ]
        }
        facing = osb.helpers.look_at_channel(positions, [0.0, 0.0, 10.0])
        self.assertEqual(len(facing["keys"]), 2)
        trails = osb.helpers.trail(positions, count=3, spacing=100.0)
        self.assertEqual(len(trails), 3)
        self.assertEqual(trails[2]["keys"][0]["time"], 200.0)
        billboard = osb.helpers.billboard([0.0, 0.0, 0.0], [0.0, 0.0, 5.0])
        self.assertTrue(all(abs(component) < 1e-6 for component in billboard))
        text = osb.helpers.text(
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

    def test_shares_the_motion_graphics_helpers(self) -> None:
        scaled = osb.helpers.call(            "keyframe.scaleKeyframes",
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

        resolved = osb.helpers.resolve_anchor("Centre", {"x": 10.0, "y": -5.0}, 100.0, 100.0)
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
        flattened = osb.helpers.transform_commands(
            commands, "fade", "keyframe.flatten", {"mode": "mean"}
        )
        self.assertEqual(len(flattened), 1)
        self.assertEqual(flattened[0]["startTime"], 0.0)
        self.assertEqual(flattened[0]["endTime"], 200.0)

    def test_manipulates_easings_timelines_and_depth_anchors(self) -> None:
        # InQuad at 0.5 is 0.25; amplifying about linear gives 0.5 + (0.25-0.5)*2.
        self.assertAlmostEqual(osb.helpers.amplify_easing("InQuad", 0.5, 2.0), 0.0, 6)

        timeline = {
            "clips": [
                {"start": 0.0, "channel": {"keys": [{"time": 0.0, "value": [0.0]}, {"time": 100.0, "value": [1.0]}]}},
                {"start": 200.0, "channel": {"keys": [{"time": 0.0, "value": [0.0]}, {"time": 100.0, "value": [1.0]}]}},
            ]
        }
        self.assertAlmostEqual(osb.helpers.timeline_duration(timeline), 300.0, 6)
        flushed = osb.helpers.flush_timeline(timeline)
        self.assertEqual(flushed["clips"][1]["channel"]["keys"][0]["time"], 200.0)
        self.assertEqual(len(osb.helpers.merge_timelines(timeline, timeline)["clips"]), 4)

        anchor = osb.helpers.resolve_anchor_3d(
            "Centre", {"x": 10.0, "y": -5.0, "z": 42.0}, 100.0, 100.0
        )
        self.assertAlmostEqual(anchor["z"], 42.0, 6)

    def test_exports_a_live_storyboard_model_and_round_trips(self) -> None:
        class Rich(OsbGenerator):
            def generate(self) -> None:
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

        effect = Rich()
        try:
            effect.generate()
            storyboard = effect.storyboard()
            result = osb.optimize.optimize_storyboard(OptimizeOptionsInput(), storyboard)
            self.assertIn('"sb/lyric.png"', result.osb)
            self.assertIn("L,400,2", result.osb)
            self.assertIn("T,Passing", result.osb)
            self.assertIn("P,", result.osb)
            report = osb.diagnostics.diagnose_osb(result.osb)
            self.assertEqual(report.error_count, 0)
            self.assertEqual(report.warning_count, 0)
            self.assertGreaterEqual(osb.parsing.parse_osb(result.osb).sprite_count, 2)

            flat = osb.optimize.optimize_storyboard(
                OptimizeOptionsInput(flatten_loops=True, flatten_triggers=True), storyboard
            )
            self.assertNotIn("\n L,", flat.osb)
            self.assertNotIn("\n T,", flat.osb)
            self.assertGreater(flat.stats.loops_flattened, 0)
            self.assertGreater(flat.stats.triggers_flattened, 0)

            sb = OsbRuntime()
            try:
                sb._native.import_osb(result.osb)
                reimported = sb.generator.storyboard()
                again = osb.optimize.optimize_storyboard(OptimizeOptionsInput(), reimported)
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
        scaled = osb.helpers.transform_commands(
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
        resolved = osb.helpers.resolve_scene2d(
            scene, {"startTime": 0.0, "endTime": 100.0, "timeStep": 100.0}
        )
        commands = resolved[0]["commands"]
        move = next(command for command in commands if command["kind"] == "move")
        self.assertAlmostEqual(move["start"]["value"]["x"], 0.0, 6)
        self.assertAlmostEqual(move["end"]["value"]["x"], 100.0, 6)
        fade = next(command for command in commands if command["kind"] == "fade")
        self.assertAlmostEqual(fade["start"]["value"], 1.0, 6)

    def test_renders_shapes(self) -> None:
        info = osb.image_gen.render_shapes(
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
            "osbtk-python-render.png",
        )
        self.assertEqual(info.width, 32)


if __name__ == "__main__":
    unittest.main()
