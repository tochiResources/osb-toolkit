"""Full-screen additive pixel pulses for the Angelic Layer pipeline."""

from __future__ import annotations

from osbtk import Generator, StoryboardField
from osbtk.models import Color4, OsbLayer, OsbOrigin, Vector2


def add_pulses(generator: Generator) -> None:
    # ## Pulse builders

    generator.seed(0)
    antique_white = Color4.from_rgba8(250, 235, 215)
    pulses_layer = generator.get_layer2d("pulses", OsbLayer.OVERLAY)
    foreground = generator.get_layer2d("pulses foreground", OsbLayer.FOREGROUND)
    scale = Vector2(StoryboardField.WidthWidescreen, StoryboardField.Height)

    # A full-screen flash on each hit time that fades out.
    def pulse_out(
        layer,
        hits: list[float],
        fade_time: float,
        fade: float,
        color: Color4,
        additive: bool = True,
    ) -> None:
        for hit in hits:
            sprite = layer.create_sprite("sb/pixel.png", OsbOrigin.CENTRE)
            sprite.move(0, Vector2(320, 240))

            if color.r != 1 or color.g != 1 or color.b != 1:
                sprite.color(hit, color)
            if additive:
                sprite.additive(hit, hit + fade_time)
            sprite.fade(hit, hit + fade_time, fade, 0)
            sprite.scale_vec(hit, scale)

    # A full-screen glow that fades in and ends on each hit time.
    def pulse_in(
        layer,
        hits: list[float],
        fade_time: float,
        fade: float,
        color: Color4,
        additive: bool = True,
    ) -> None:
        for hit in hits:
            sprite = layer.create_sprite("sb/pixel.png", OsbOrigin.CENTRE)
            sprite.move(0, Vector2(320, 240))

            if color.r != 1 or color.g != 1 or color.b != 1:
                sprite.color(hit, color)
            if additive:
                sprite.additive(hit - fade_time, hit)
            sprite.fade(hit - fade_time, hit, 0, fade)
            sprite.scale_vec(hit, scale)

    # ## Pulse schedule

    beat_duration = int(generator.beat_duration_at(204522))

    pulse_out(
        pulses_layer,
        [73613, 88158, 103158, 219067, 233613, 248158, 277249, 291795],
        1000,
        0.35,
        antique_white,
    )

    pulse_in(pulses_layer, [117249], 500, 0.35, antique_white)
    pulse_out(pulses_layer, [117249], 3000, 0.35, antique_white)
    pulse_out(pulses_layer, [175431], 5000, 0.15, antique_white)
    pulse_out(pulses_layer, [189976], 5000, 0.05, antique_white)
    pulse_in(foreground, [59067], beat_duration * 4, 1, Color4.White, False)
    pulse_out(foreground, [59067], beat_duration * 4, 0.35, antique_white)
    pulse_in(foreground, [204522], beat_duration * 4, 1, Color4.White, False)
    pulse_out(foreground, [204522], beat_duration * 3, 1, Color4.White, False)
    pulse_out(pulses_layer, [204522], beat_duration * 3, 0.35, antique_white)
