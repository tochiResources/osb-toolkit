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
    SpriteTimeOptions,
    to_kwargs,
)
from osbtk.libraries._client import STATELESS
from osbtk.exceptions import ApiException
from osbtk.models import (
    BakeOptions,
    Camera3d,
    CommandRequest,
    CreateSpriteRequest,
    CurveKind,
    CurveSpec,
    Easing,
    Keyframe3,
    Node2d,
    Node3d,
    Node3dKind,
    OptimizeOptions,
    OsbLayer,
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



class SdkTestsRuntime(unittest.TestCase):
    def test_resolves_layers_by_name_or_index_through_get_layer(self) -> None:
        from osbtk.client.options import LayerHandleOptions
        from osbtk.models import OsbLayer

        sb = Generator()
        try:
            lyrics = sb.get_layer("Lyrics", OsbLayer.OVERLAY)
            lyrics.create_sprite("sb/lyrics.png", "Centre")
            storyboard = sb.storyboard()
            created = next(layer for layer in storyboard.layers if layer.identifier == "Lyrics")
            self.assertEqual(created.osb_layer, OsbLayer.OVERLAY)
            self.assertEqual(len(created.sprites), 1)

            again = sb.get_layer(
                LayerHandleOptions(name="Lyrics", osbLayer=OsbLayer.PASS)
            )
            self.assertEqual(again.handle, sb.get_layer("Lyrics").handle)
            unchanged = sb.storyboard()
            lyrics_layer = next(layer for layer in unchanged.layers if layer.identifier == "Lyrics")
            self.assertEqual(lyrics_layer.osb_layer, OsbLayer.OVERLAY)

            hud = sb.get_layer(LayerHandleOptions(name="Hud", osbLayer=OsbLayer.PASS))
            hud_again = sb.get_layer(
                LayerHandleOptions(name="Hud", osbLayer=OsbLayer.FAIL)
            )
            self.assertEqual(hud.handle, hud_again.handle)
            storyboard = sb.storyboard()
            hud_layer = next(layer for layer in storyboard.layers if layer.identifier == "Hud")
            self.assertEqual(hud_layer.osb_layer, OsbLayer.PASS)

            self.assertEqual(sb.get_layer(0).handle, sb.get_layer("Background").handle)
            self.assertEqual(
                sb.get_layer(0, OsbLayer.FOREGROUND).handle,
                sb.get_layer("Foreground").handle,
            )
            foreground = sb.get_layer(0, OsbLayer.FOREGROUND)
            indexed = foreground.create_sprite("sb/indexed.png", "Centre")
            named = foreground.create_sprite("sb/named.png", "Centre")
            doc = sb.storyboard()
            foreground_layer = next(layer for layer in doc.layers if layer.identifier == "Foreground")
            self.assertEqual(
                [sprite.texture_path for sprite in foreground_layer.sprites],
                ["sb/indexed.png", "sb/named.png"],
            )
            self.assertEqual(indexed.sprite, 0)
            self.assertEqual(named.sprite, 1)
            named.set_name("named-dot")
            self.assertEqual((named.layer, named.sprite), (indexed.layer, indexed.sprite + 1))
            self.assertNotIn("get_sprite", dir(Generator))
        finally:
            sb.close()

    def test_drives_typed_animation_and_sample_handles(self) -> None:
        sb = Generator()
        try:
            layer = sb.get_layer("Foreground")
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

    def test_exposes_readonly_collection_indexes(self) -> None:
        sb = Generator()
        try:
            layer = sb.get_layer("Foreground")
            layer.create_sprite("sb/first.png", "Centre")
            second = layer.create_sprite("sb/second.png", "Centre")
            self.assertEqual(1, second.info().index)
            listed = layer.sprites().sprites
            self.assertEqual([0, 1], [sprite.index for sprite in listed])
            storyboard = sb.storyboard()
            for layer_index, storyboard_layer in enumerate(storyboard.layers):
                self.assertEqual(layer_index, storyboard_layer.index)
                for sprite_index, sprite in enumerate(storyboard_layer.sprites):
                    self.assertEqual(sprite_index, sprite.index)
        finally:
            sb.close()
        node = Node2d(name="root")
        self.assertEqual(0, node.index)
        self.assertNotIn("index", node.to_dict())
        parsed = Node2d.from_dict({"index": 3, "name": "n"})
        self.assertEqual(3, parsed.index)

    def test_maps_reserved_option_names_to_wire_fields(self) -> None:
        options = EasingStretchEasingOptions(
            easing=Easing.INQUAD, t=25.0, from_=0.0, to=100.0
        )
        self.assertEqual(to_kwargs(options)["from"], 0.0)
        eased = OsbClientEasing.stretch_easing(options)
        self.assertAlmostEqual(eased, 0.0625, places=6)

    def test_cubic_bezier_command_easing(self) -> None:
        from osbtk.models import CubicBezierEasing

        self.assertEqual(CubicBezierEasing(0.42, 0.0, 0.58, 1.0).x2, 0.58)
        sb = Generator()
        try:
            layer = sb.get_layer("Foreground")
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
        sb = Generator()
        try:
            with self.assertRaises(ApiException):
                sb.create_audio().fft("does-not-exist.wav")
        finally:
            sb.close()

    def test_osb_client_helpers_accept_structured_input(self) -> None:
        from osbtk.api.helpers_api import HelpersAPI
        from osbtk.client import Helpers
        from osbtk.client.options import HelperOptions
        from osbtk.libraries._client import STATELESS

        scaled = Helpers.call(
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
        root = client.scene2d.create_node(None, "root")
        sprite = client.scene2d.create_sprite(
            texturePath="sb/dot.png", origin=OsbOrigin.CENTRE
        )
        line = client.line2d.create("sb/line.png", [100.0, 100.0], OsbOrigin.CENTRELEFT)
        self.assertIsNotNone(line.line)
        triangle = client.triangle2d.create("sb/tri.png", [100.0, 100.0], OsbOrigin.TOPLEFT)
        self.assertIsNotNone(triangle.triangle)
        mesh = client.mesh2d.create(
            texturePath="sb/mesh.png", bitmapSize=[100.0, 100.0], origin=OsbOrigin.TOPLEFT
        )
        self.assertIsNotNone(mesh.mesh)
        scene = client.scene2d.add_child(sprite, Scene2d(root=root))
        scene = client.scene2d.add_child(line, scene)
        scene = client.scene2d.add_child(triangle, scene)
        scene = client.scene2d.add_child(mesh, scene)
        self.assertIsNotNone(client.scene2d.time_range(scene))
        storyboard = client.scene2d.generate(scene)
        self.assertEqual(4, sum(len(layer.sprites) for layer in storyboard.layers))



    def test_adds_generic_storyboard_sprites_and_layers_as_children(self) -> None:
        sb = Generator()
        try:
            sb.get_layer("Foreground").create_sprite("sb/dot.png", OsbOrigin.CENTRE)
            storyboard = sb.storyboard()
        finally:
            sb.close()
        layer = next(entry for entry in storyboard.layers if entry.identifier == "Foreground")
        sprite = layer.sprites[0]

        scene = client.scene2d.add_children(
            [sprite, layer],
            Scene2d(root=client.scene2d.create_node(None, "root")),
        )
        children = scene.root.children
        self.assertEqual([0, 1], [child.index for child in children])
        self.assertEqual("sb/dot.png", children[0].sprite.texture_path)
        self.assertEqual(OsbOrigin.CENTRE, children[0].sprite.origin)
        self.assertEqual(OsbLayer.FOREGROUND, children[1].layer)
        self.assertEqual(1, len(children[1].children))
        baked = client.scene2d.generate(scene)
        self.assertTrue(
            any(
                entry.texture_path == "sb/dot.png"
                for baked_layer in baked.layers
                for entry in baked_layer.sprites
            )
        )
        node = client.node2d.add_child(sprite, Node2d(name="root"))
        self.assertEqual(1, len(node.children))
        object_node = client.object2d.add_children([layer], Node2d(name="object"))
        self.assertEqual(1, len(object_node.children[0].children))

        scene3d = client.scene3d.add_children([sprite, layer], Scene3d(nodes=[]))
        self.assertEqual(2, len(scene3d.nodes))
        self.assertEqual([0, 1], [entry.index for entry in scene3d.nodes])
        self.assertEqual(Node3dKind.SPRITE, scene3d.nodes[0].kind)
        self.assertEqual("sb/dot.png", scene3d.nodes[0].sprite)
        self.assertEqual(Node3dKind.GROUP, scene3d.nodes[1].kind)
        self.assertEqual(OsbLayer.FOREGROUND, scene3d.nodes[1].layer)
        self.assertTrue(scene3d.nodes[1].children_inherit_layer)
        self.assertEqual("sb/dot.png", scene3d.nodes[1].children[0].sprite)
        baked3d = client.scene3d.generate(
            Scene3d(nodes=scene3d.nodes, options=BakeOptions(endTime=0.0))
        )
        self.assertTrue(any(entry.sprite_path == "sb/dot.png" for entry in baked3d.sprites))
        node3d = client.node3d.add_children([sprite], Node3d(kind=Node3dKind.GROUP))
        self.assertEqual(Node3dKind.SPRITE, node3d.children[0].kind)
        object3d = client.object3d.add_child(layer, Node3d())
        self.assertEqual(Node3dKind.GROUP, object3d.children[0].kind)
        with self.assertRaises(ApiException):
            client.scene3d.add_children([Node3d(isCamera=True)], Scene3d(nodes=[]))


if __name__ == "__main__":
    unittest.main()
