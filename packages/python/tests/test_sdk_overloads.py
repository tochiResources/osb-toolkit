"""Positional overload coverage across the Python SDK."""

from __future__ import annotations

import unittest

from osbtk import StoryboardOptions, create_storyboard
from osbtk.client.options import CreateSpriteOptions
from osbtk.models import CreateSpriteRequest, OsbOrigin, Vector2


class SdkTestsOverloads(unittest.TestCase):
    def test_accepts_positional_overloads(self) -> None:
        options = CreateSpriteOptions("sb/dot.png", OsbOrigin.CENTRE)
        self.assertEqual("sb/dot.png", options.path)
        self.assertEqual(OsbOrigin.CENTRE, options.origin)

        request = CreateSpriteRequest(OsbOrigin.CENTRE, "sb/dot.png")
        self.assertEqual("sb/dot.png", request.path)

        vector = Vector2(1.0, 2.0)
        self.assertEqual(1.0, vector.x)
        self.assertEqual(2.0, vector.y)

        storyboard = create_storyboard(
            800,
            600,
            lambda sb: (
                sb.get_layer("Foreground").create_sprite("sb/dot.png", "Centre"),
                sb.storyboard(),
            )[1],
        )
        self.assertTrue(any(layer.identifier == "Foreground" for layer in storyboard.layers))

        create_storyboard(
            640,
            lambda sb: sb.get_layer("Background").create_sprite("sb/width.png", "Centre"),
        )
        self.assertIsNotNone(StoryboardOptions(width=640, height=480))


if __name__ == "__main__":
    unittest.main()


class SdkTestsCommandsAndText(unittest.TestCase):
    def test_command_forms_follow_osb_sprite(self) -> None:
        from osbtk.models import OsbEasing

        def run(sb):  # type: ignore[no-untyped-def]
            sprite = sb.get_layer("Foreground").create_sprite("sb/dot.png", "Centre")
            sprite.fade(100, 0.5)
            sprite.move_x(0, 1000, 0, 100)
            sprite.scale(OsbEasing.OUTQUAD, 0, 500, 1, 2)
            return sprite.commands().commands

        commands = create_storyboard(run)
        kinds = [command.kind for command in commands]
        self.assertIn("fade", kinds)
        self.assertIn("moveX", kinds)
        fade = next(command for command in commands if command.kind == "fade")
        self.assertEqual(fade.start_time, fade.end_time)

    def test_create_text_returns_a_disposable_group(self) -> None:
        import shutil
        import tempfile

        from osbtk.models import TextStyle, TextUnit

        mapset = tempfile.mkdtemp(prefix="osbtk-text-")
        try:

            def run(sb):  # type: ignore[no-untyped-def]
                sb.configure_context(None, mapsetPath=mapset)
                with sb.get_layer("Foreground").create_text(
                    "hi hi", Vector2(x=320, y=240), TextUnit.LETTER, TextStyle(size=16)
                ) as text:
                    paths = [sprite.texture_path for sprite in text.sprites().sprites]
                    with text.get_sprite(0) as first:
                        first.fade(0, 1)
                return paths

            paths = create_storyboard(run)
            self.assertEqual(4, len(paths))
            self.assertEqual(paths[0], paths[2])
            self.assertTrue(paths[0].startswith("sb/text/text-"))
        finally:
            shutil.rmtree(mapset, ignore_errors=True)
