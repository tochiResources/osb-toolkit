"""Live 2D main effect: background swaps, flares, god rays, smoke and vignette."""

from __future__ import annotations

from osbtk import Generator, Math, StoryboardField
from osbtk.models import Color4, OsbEasing, OsbLayer, OsbOrigin, Vector2


def add_main(generator: Generator) -> None:
    # ## Setup

    generator.seed(0)

    main_layer = generator.get_layer2d("main", OsbLayer.BACKGROUND)
    centered = main_layer.create_sprite("centered.jpg", OsbOrigin.CENTRE)
    centered.move(0, Vector2(320, 240))
    centered.fade(0, 0)

    # Section times in milliseconds: the intro, the kiai sections and the outro.
    intro_start = 885
    intro_start2 = 26340
    intro_end = 59067
    outro_start = 291795
    outro_end = 320885
    kiai_start = 204522
    kiai_end = 233613
    kiai_end2 = 262704
    fade_time = 200
    smoke_count = 100
    smoke_size = 0.5
    godrays_width = 640
    godrays_angle = 10
    vignette_opacity = 0.5

    # ## Builders

    def background(start: float, end: float, opacity: float = 1, fade_out: bool = True) -> None:
        sprite = generator.get_layer2d("bg", OsbLayer.BACKGROUND).create_sprite(
            "sb/bg.jpg", OsbOrigin.CENTRE
        )

        sprite.move(0, Vector2(320, 240))
        scale = StoryboardField.Height / 1080
        real_fade_time = fade_time if fade_out else 0
        sprite.fade(start, opacity)
        sprite.fade(end, end + real_fade_time, opacity, 0)
        sprite.scale(start, scale)

    # The character art, anchored at the bottom. The intro copy sits on a background layer so the
    # flare draws over it.
    def girl(
        start: float,
        end: float,
        opacity: float = 1,
        fade_in: float = 0,
        layer_name: str = "girl",
        fade_out: bool = True,
    ) -> None:
        osb_layer = OsbLayer.FOREGROUND if layer_name == "girl" else OsbLayer.BACKGROUND

        sprite = generator.get_layer2d(layer_name, osb_layer).create_sprite(
            "sb/girl_faded.png", OsbOrigin.BOTTOMCENTRE
        )

        sprite.move(0, Vector2(0, 0))
        scale = (StoryboardField.Height / 901) * 0.88
        real_fade_time = fade_time if fade_out else 0
        sprite.fade(start, start + fade_in, 0, opacity)
        sprite.fade(end, end + real_fade_time, opacity, 0)
        sprite.scale(start, scale)
        sprite.move(start, Vector2(350, 480))

    # A flare that turns once over its window. With `flicker`, it dims on every beat instead of
    # fading in.
    def light_flare_center(
        start: float,
        end: float,
        opacity: float = 0.3,
        fade_in: float = 0,
        scale: float = 1,
        flicker: bool = False,
        flicker_intensity: float = 1.5,
        fade_out: bool = True,
    ) -> None:
        sprite = generator.get_layer2d("flare center", OsbLayer.FOREGROUND).create_sprite(
            "sb/flare1.jpg", OsbOrigin.CENTRE
        )

        sprite.move(0, Vector2(0, 0))
        real_fade_time = fade_time if fade_out else 0
        sprite.additive(start, end + real_fade_time)
        sprite.rotate(start, end, 0, Math.PI * 2)

        if flicker:
            time_step = int(generator.beat_duration_at(start))
            flicker_end = 319295 if end - fade_time > 319295 else end - fade_time
            time = start

            while time < flicker_end:
                sprite.fade(time, time + time_step, opacity, opacity / flicker_intensity)
                time += time_step
            sprite.fade(end - fade_time, end, opacity, 0)
        else:
            sprite.fade(start, start + fade_in, 0, opacity)
            sprite.fade(end, end + real_fade_time, opacity, 0)
        sprite.scale(start, scale)
        sprite.move(start, Vector2(320, 200))

    # A flare that pulses once per beat: a loop group repeats one fade for the length of the window.
    def light_flare_highlight(start: float, end: float) -> None:
        opacity = 0.8
        length = end - start
        beat_duration = generator.beat_duration_at(start)
        loop_count = max(1, Math.floor(length / beat_duration))

        sprite = generator.get_layer2d("flare highlight", OsbLayer.OVERLAY).create_sprite(
            "sb/flare2.jpg", OsbOrigin.CENTRE
        )

        sprite.move(0, Vector2(0, 0))
        sprite.additive(start, end)
        sprite.start_loop_group(loop_count, startTime=start)
        sprite.fade(0, beat_duration, opacity, opacity * 0.4)
        sprite.end_group()
        sprite.scale(start, 1.5)
        sprite.move(start, Vector2(320, 450))

    # Smoke clouds: each gets a random texture, size, opacity, height and drift across the screen,
    # starting in the first half of the window.
    def smoke(
        start: float,
        end: float,
        cloud_count: int,
        divider: float,
        scale: float,
        opacity: float = 1,
        layer_name: str = "smoke bottom",
    ) -> None:
        duration = end - start
        osb_layer = OsbLayer.OVERLAY if layer_name == "smoke top" else OsbLayer.BACKGROUND
        target = generator.get_layer2d(layer_name, osb_layer)

        for _ in range(cloud_count):
            random_fade = generator.random(0.05, 0.2) * opacity
            randomize_scale = generator.random(0.8, 1.5)

            random_start_time = generator.random_int(
                int(start), int(start + Math.floor(duration / 2))
            ).value

            random_end_time = generator.random_int(
                int(random_start_time + 10000),
                int(random_start_time + 10000 + Math.floor(duration / divider)),
            ).value

            sprite = target.create_sprite(
                f"sb/smoke/s{generator.random_int(0, 8).value}.png",
                OsbOrigin.CENTRE,
            )

            sprite.move(0, Vector2(0, 0))
            sprite.additive(random_start_time, random_end_time)
            sprite.color(random_start_time, Color4(0.5266665, 0.8390663, 1, 1))
            sprite.scale(random_start_time, scale * randomize_scale)
            sprite.fade(random_start_time, random_start_time + 2000, 0, random_fade)

            if random_end_time < end:
                sprite.fade(random_end_time - 2000, random_end_time, random_fade, 0)
            else:
                sprite.fade(end, end + 1000, random_fade, 0)
            y = generator.random_int(300, 500).value

            sprite.move(
                random_start_time,
                random_end_time,
                Vector2(generator.random_int(-107, 747).value, y),
                Vector2(generator.random_int(-107, 747).value, y),
            )

    # Darkened screen edges, stretched to the widescreen playfield.
    def vignette(start: float, end: float, fade_in_time: float, fade_out_time: float) -> None:
        sprite = generator.get_layer2d("vignette", OsbLayer.OVERLAY).create_sprite(
            "sb/vignette.png", OsbOrigin.CENTRE
        )

        sprite.move(0, Vector2(320, 240))
        sprite.fade(start, start + fade_in_time, 0, vignette_opacity)
        sprite.fade(end - fade_out_time, end, vignette_opacity, 0)

        sprite.scale_vec(
            start,
            Vector2(
                StoryboardField.WidthWidescreen / 1920,
                StoryboardField.Height / 1080,
            ),
        )

    # Light rays hanging from the top edge, swinging side to side in a loop.
    def god_rays(start: float, end: float, layer_name: str) -> None:
        light_count = 4
        length = end - start
        duration = generator.random_int(8000, 16000).value

        for index in range(light_count):
            pos_x = Math.trunc(godrays_width / light_count)
            pos_x_offset = abs(854 - godrays_width) / 2

            rotation_start = Math.radians(
                90 + generator.random_int(-godrays_angle, godrays_angle).value
            )

            rotation_end = Math.radians(
                90 + generator.random_int(-godrays_angle * 2, godrays_angle).value
            )

            sprite = generator.get_layer2d(layer_name, OsbLayer.FOREGROUND).create_sprite(
                "sb/godray.png", OsbOrigin.CENTRELEFT
            )

            sprite.move(0, Vector2(pos_x_offset + pos_x * index, -50))
            sprite.scale_vec(start, Vector2(0.5 * 1.5, 1 * 1.5))
            sprite.additive(start, end)
            sprite.fade(start, start + fade_time, 0, 0.35)
            sprite.fade(end - fade_time, end, 0.35, 0)
            sprite.color(start, Color4.White)
            sprite.start_loop_group(int(Math.trunc(length / duration)), startTime=start)
            sprite.rotate(OsbEasing.INOUTSINE, 0, duration / 2, rotation_start, rotation_end)
            sprite.rotate(OsbEasing.INOUTSINE, duration / 2, duration, rotation_end, rotation_start)
            sprite.end_group()

    # ## Render calls

    background(intro_start, intro_end, 0.1, False)
    background(kiai_start, kiai_end2, 1)
    background(outro_start, outro_end, 0.1)
    girl(intro_start, intro_end, 0.3, 3000, "girl intro", False)
    girl(kiai_start, kiai_end2)
    girl(outro_start, outro_end, 0.3)
    light_flare_center(intro_start, intro_end, 0.8, 3000, 0.5, False, 1.5, False)
    light_flare_center(kiai_start, kiai_end2)
    light_flare_center(outro_start, outro_end, 0.8, 0, 0.5, True)
    light_flare_highlight(kiai_start, kiai_end)
    smoke(intro_start2, intro_end, smoke_count, 4, smoke_size, 0.6, "smoke top")
    smoke(kiai_start, kiai_end2, smoke_count, 4, smoke_size * 2)
    smoke(kiai_start, kiai_end2, smoke_count, 4, smoke_size, 1, "smoke top")
    god_rays(kiai_start, kiai_end2, "godrays")
    beat_duration = Math.trunc(generator.beat_duration_at(204522))
    vignette(kiai_start, kiai_end2, beat_duration * 3, fade_time)
    vignette(outro_start, outro_end, beat_duration * 2, fade_time)
