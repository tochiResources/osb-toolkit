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
