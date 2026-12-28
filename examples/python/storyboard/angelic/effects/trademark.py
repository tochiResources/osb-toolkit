"""Intro trademark card and its orbiting particles."""

from __future__ import annotations

from osbtk import Generator, Math, StoryboardField
from osbtk.client.options import CreateSampleOptions
from osbtk.models import Color4, OsbEasing, OsbLayer, OsbOrigin, Vector2


def add_trademark(generator: Generator) -> None:
    # ## Trademark card

    generator.seed(0)
    layer = generator.get_layer2d("trademark", OsbLayer.BACKGROUND)
    start_time = 0
    logo_width = 258
    logo_height = 120
    bg = layer.create_sprite("sb/trademark/p.png", OsbOrigin.CENTRE)
    bg.move(0, Vector2(320, 240))
    logo = layer.create_sprite("sb/trademark/tochi.png", OsbOrigin.CENTRE)
    logo.move(0, Vector2(0, 0))

    # The logo, a shadow copy behind it and two masks that wipe across it.
    logo2 = layer.create_sprite("sb/trademark/tochi2.png", OsbOrigin.CENTRE)
    logo2.move(0, Vector2(0, 0))
    mask = layer.create_sprite("sb/trademark/p.png", OsbOrigin.CENTRE)
    mask.move(0, Vector2(0, 0))
    mask2 = layer.create_sprite("sb/trademark/p.png", OsbOrigin.CENTRE)
    mask2.move(0, Vector2(0, 0))

    generator.get_layer("trademark", OsbLayer.BACKGROUND).create_sample(
        CreateSampleOptions(path="sb/trademark/voicetag2.ogg", time=start_time - 10000, volume=90)
    )

    bg.scale_vec(
        start_time - 10000,
        Vector2(StoryboardField.WidthWidescreen, StoryboardField.Height),
    )

    bg.fade(start_time - 10000, start_time - 9000, 0, 1)
    bg.fade(start_time - 800, start_time, 1, 0)
    position = Vector2(320, 240)
    logo2.move(start_time - 7200, position)
    logo2.color(start_time - 7200, Color4.Black)
    logo2.scale(OsbEasing.OUTSINE, start_time - 7200, start_time - 6300, 0.4, 0.5)
    logo2.fade(start_time - 7200, start_time - 6800, 0, 0.4)
    logo2.fade(start_time - 7200, start_time - 6300, 0.4, 0)
    logo.move(start_time - 7200, position)
    logo.scale(OsbEasing.OUTBACK, start_time - 7200, start_time - 6300, 0.6, 0.5)
    logo.fade(start_time - 7200, start_time - 6300, 0, 1)
    logo.fade(start_time - 1300, start_time - 800, 1, 0)

    # ## Orbiting particles

    s_time = start_time - 9000
    stop = start_time - 7200

    # Particles fly in from outside the screen, gather around the logo, then burst outward when it
    # appears.
    particle_layer = generator.get_layer2d("trademark particles", OsbLayer.BACKGROUND)

    for _ in range(50):
        sprite = particle_layer.create_sprite("sb/trademark/c.png", OsbOrigin.CENTRE)
        sprite.move(0, Vector2(0, 0))
        radius_start = generator.random_int(600, 854).value
        radius_end = generator.random_int(200, 400).value
        angle = generator.random(0, Math.PI * 2)

        start_pos = Vector2(
            320 + Math.cos(angle) * radius_start,
            240 + Math.sin(angle) * radius_start,
        )

        center = Vector2(320 + Math.cos(angle), 240 + Math.sin(angle))

        end_pos = Vector2(
            320 + Math.cos(angle) * radius_end,
            240 + Math.sin(angle) * radius_end,
        )

        fade = generator.random(0.2, 1)
        scale = generator.random(0.1, 0.5)
        delay = generator.random_int(0, 2000).value
        sprite.scale(s_time - 1000, scale)

        sprite.scale(
            min(s_time + delay, stop),
            stop,
            scale,
            scale * generator.random(1.5, 4),
        )

        sprite.scale(stop, scale)
        sprite.color(s_time - 1000, Color4.Black)
        sprite.move(OsbEasing.OUTSINE, s_time - 1000, s_time + delay, start_pos, center)
        sprite.move(OsbEasing.OUTELASTIC, stop, stop + 2000, center, end_pos)
        sprite.fade(s_time - generator.random_int(500, 1000).value, s_time, 0, fade)
        sprite.fade(start_time - 1300, start_time - 800, fade, 0)
        mask.rotate(stop + 1400, Math.radians(20))
        mask.scale_vec(stop + 1400, Vector2(30, logo_height * 0.5 + 30))

        mask.move(
            OsbEasing.INOUTEXPO,
            stop + 1400,
            stop + 2900,
            Vector2(320 + logo_width / 2.7, 235),
            Vector2(320 - logo_width / 2.7, 235),
        )

        mask2.rotate(stop + 2500, Math.radians(100))
        mask2.scale_vec(stop + 2500, Vector2(30, logo_width * 0.5 + 30))

        mask2.move(
            OsbEasing.INOUTEXPO,
            stop + 2500,
            stop + 4000,
            Vector2(320, 235 - logo_height * 0.5),
            Vector2(320, 235 + logo_height * 0.5),
        )
