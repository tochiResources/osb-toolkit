"""osu! storyboard field and playfield conventions across the Python SDK."""

from __future__ import annotations

import unittest

from osbtk import OsuPlayfield, StoryboardField, client


class SdkTestsConventions(unittest.TestCase):
    def test_exposes_static_constants(self) -> None:
        self.assertEqual(StoryboardField.SizeCompact.x, 640)
        self.assertEqual(StoryboardField.SizeCompact.y, 480)
        self.assertEqual(StoryboardField.SizeWidescreen.x, 854)
        self.assertEqual(StoryboardField.SizeWidescreen.y, 480)
        self.assertEqual(StoryboardField.BoundsWidescreen.min.x, -107)
        self.assertEqual(StoryboardField.BoundsWidescreen.max.x, 747)
        self.assertEqual(OsuPlayfield.Size.x, 512)
        self.assertEqual(OsuPlayfield.Size.y, 384)
        self.assertEqual(OsuPlayfield.StoryboardSize.x, 640)
        self.assertEqual(OsuPlayfield.StoryboardOffset.x, 64)
        self.assertEqual(OsuPlayfield.StoryboardOffset.y, 56)
        self.assertEqual(OsuPlayfield.HitobjectStackingOffset, 6.4)
        self.assertEqual(OsuPlayfield.ObjectRadius, 64)
        self.assertEqual(OsuPlayfield.StoryboardWidescreenBounds.min.x, -107)
        self.assertEqual(OsuPlayfield.StoryboardWidescreenBounds.max.x, 747)

    def test_exposes_stateless_operations(self) -> None:
        self.assertEqual(client.storyboard_field.get_size_compact().x, 640)
        self.assertEqual(client.storyboard_field.get_size_widescreen().x, 854)
        self.assertEqual(client.osu_playfield.get_size().y, 384)
        self.assertEqual(client.osu_playfield.get_storyboard_size().x, 640)
        self.assertEqual(client.osu_playfield.get_storyboard_widescreen_size().x, 854)
        offset = client.osu_playfield.get_storyboard_offset()
        self.assertEqual((offset.x, offset.y), (64, 56))
        self.assertEqual(client.osu_playfield.get_hitobject_stacking_offset(), 6.4)
        bounds = client.osu_playfield.get_storyboard_widescreen_bounds()
        self.assertEqual((bounds.min.x, bounds.max.x), (-107, 747))


if __name__ == "__main__":
    unittest.main()
