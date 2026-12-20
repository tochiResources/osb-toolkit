"""Live (2D) storyboard effects for the Angelic Layer pipeline."""

from __future__ import annotations

import math

import shared.helpers  # noqa: F401  (adds packages/python to sys.path)
from osbtk import Generator, Layer
from osbtk.models import OsbEasing, OsbLayer, OsbOrigin

from .beatmap import ParticleOptions
from .core import (
    AUDIO_DURATION,
    BEAT,
    BITMAP,
    COLOR,
    HEIGHT,
    INT_BEAT,
    WIDTH,
    Color,
    clamp,
    deg,
    hsl_to_rgb,
    in_screen_bounds,
    make_sample,
    make_sprite,
    rgb_to_hsl,
    ri,
    rnd,
    seed_rng,
)


def author_main(generator: Generator) -> None:
    """Authors the main background, overlays, smoke, god rays and flares."""
    seed_rng(0)

    def layer(name: str, osb_layer: OsbLayer) -> Layer:
        return generator.get_layer(name, osb_layer)

    main_layer = layer("main", OsbLayer.BACKGROUND)
    centered = make_sprite(main_layer, "centered.jpg", OsbOrigin.CENTRE, 320, 240)
    centered.fade(0, 0)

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

    def background(start: float, end: float, opacity: float = 1, fade_out: bool = True) -> None:
        sprite = make_sprite(
            layer("bg", OsbLayer.BACKGROUND), "sb/bg.jpg", OsbOrigin.CENTRE, 320, 240
        )
        scale = HEIGHT / 1080
        real_fade_time = fade_time if fade_out else 0
        sprite.fade(start, opacity)
        sprite.fade(end, end + real_fade_time, opacity, 0)
        sprite.scale(start, scale)

    def girl(
        start: float,
        end: float,
        opacity: float = 1,
        fade_in: float = 0,
        layer_name: str = "girl",
        fade_out: bool = True,
    ) -> None:
        osb_layer = OsbLayer.FOREGROUND if layer_name == "girl" else OsbLayer.BACKGROUND
        sprite = make_sprite(
            layer(layer_name, osb_layer),
            "sb/girl_faded.png",
            OsbOrigin.BOTTOMCENTRE,
            0,
            0,
        )
        scale = (HEIGHT / 901) * 0.88
        real_fade_time = fade_time if fade_out else 0
        sprite.fade(start, start + fade_in, 0, opacity)
        sprite.fade(end, end + real_fade_time, opacity, 0)
        sprite.scale(start, scale)
        sprite.move(start, {"x": 350, "y": 480})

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
        sprite = make_sprite(
            layer("flare center", OsbLayer.FOREGROUND),
            "sb/flare1.jpg",
            OsbOrigin.CENTRE,
            0,
            0,
        )
        real_fade_time = fade_time if fade_out else 0
        sprite.additive(start, end + real_fade_time)
        sprite.rotate(start, end, 0, math.pi * 2)
        if flicker:
            flicker_end = 319295 if end - fade_time > 319295 else end - fade_time
            time = start
            while time < flicker_end:
                sprite.fade(time, time + INT_BEAT, opacity, opacity / flicker_intensity)
                time += INT_BEAT
            sprite.fade(end - fade_time, end, opacity, 0)
        else:
            sprite.fade(start, start + fade_in, 0, opacity)
            sprite.fade(end, end + real_fade_time, opacity, 0)
        sprite.scale(start, scale)
        sprite.move(start, {"x": 320, "y": 200})

    def light_flare_highlight(start: float, end: float) -> None:
        opacity = 0.8
        length = end - start
        loop_count = max(1, math.floor(length / BEAT))
        sprite = make_sprite(
            layer("flare highlight", OsbLayer.OVERLAY),
            "sb/flare2.jpg",
            OsbOrigin.CENTRE,
            0,
            0,
        )
        sprite.additive(start, end)
        sprite.start_loop_group(start, loop_count)
        sprite.fade(0, BEAT, opacity, opacity * 0.4)
        sprite.end_group()
        sprite.scale(start, 1.5)
        sprite.move(start, {"x": 320, "y": 450})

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
        target = layer(layer_name, osb_layer)
        for _ in range(cloud_count):
            random_fade = rnd(0.05, 0.2) * opacity
            randomize_scale = rnd(0.8, 1.5)
            random_start_time = ri(start, start + math.floor(duration / 2))
            random_end_time = ri(
                random_start_time + 10000,
                random_start_time + 10000 + math.floor(duration / divider),
            )
            path = f"sb/smoke/s{int(ri(0, 8))}.png"
            sprite = make_sprite(target, path, OsbOrigin.CENTRE, 0, 0)
            sprite.additive(random_start_time, random_end_time)
            sprite.color(random_start_time, COLOR["smoke"])
            sprite.scale(random_start_time, scale * randomize_scale)
            sprite.fade(random_start_time, random_start_time + 2000, 0, random_fade)
            if random_end_time < end:
                sprite.fade(random_end_time - 2000, random_end_time, random_fade, 0)
            else:
                sprite.fade(end, end + 1000, random_fade, 0)
            y = ri(300, 500)
            sprite.move(
                random_start_time,
                random_end_time,
                {"x": ri(-107, 747), "y": y},
                {"x": ri(-107, 747), "y": y},
            )

    def vignette(start: float, end: float, fade_in_time: float, fade_out_time: float) -> None:
        sprite = make_sprite(
            layer("vignette", OsbLayer.OVERLAY),
            "sb/vignette.png",
            OsbOrigin.CENTRE,
            320,
            240,
        )
        sprite.fade(start, start + fade_in_time, 0, vignette_opacity)
        sprite.fade(end - fade_out_time, end, vignette_opacity, 0)
        sprite.scale_vec(start, {"x": WIDTH / 1920, "y": HEIGHT / 1080})

    def god_rays(start: float, end: float, layer_name: str) -> None:
        light_count = 4
        length = end - start
        duration = ri(8000, 16000)
        for index in range(light_count):
            pos_x = math.trunc(godrays_width / light_count)
            pos_x_offset = abs(854 - godrays_width) / 2
            rotation_start = deg(90 + ri(-godrays_angle, godrays_angle))
            rotation_end = deg(90 + ri(-godrays_angle * 2, godrays_angle))
            sprite = make_sprite(
                layer(layer_name, OsbLayer.FOREGROUND),
                "sb/godray.png",
                OsbOrigin.CENTRELEFT,
                pos_x_offset + pos_x * index,
                -50,
            )
            sprite.scale_vec(start, {"x": 0.5 * 1.5, "y": 1 * 1.5})
            sprite.additive(start, end)
            sprite.fade(start, start + fade_time, 0, 0.35)
            sprite.fade(end - fade_time, end, 0.35, 0)
            sprite.color(start, COLOR["white"])
            sprite.start_loop_group(start, math.trunc(length / duration))
            sprite.rotate(OsbEasing.INOUTSINE, 0, duration / 2, rotation_start, rotation_end)
            sprite.rotate(OsbEasing.INOUTSINE, duration / 2, duration, rotation_end, rotation_start)
            sprite.end_group()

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
    vignette(kiai_start, kiai_end2, INT_BEAT * 3, fade_time)
    vignette(outro_start, outro_end, INT_BEAT * 2, fade_time)


def author_trademark(generator: Generator) -> None:
    """Authors the intro trademark logo, masks and orbiting particles."""
    seed_rng(0)
    layer = generator.get_layer("trademark", OsbLayer.BACKGROUND)
    start_time = 0
    logo_width = 258
    logo_height = 120
    bg = make_sprite(layer, "sb/trademark/p.png", OsbOrigin.CENTRE, 320, 240)
    logo = make_sprite(layer, "sb/trademark/tochi.png", OsbOrigin.CENTRE, 0, 0)
    logo2 = make_sprite(layer, "sb/trademark/tochi2.png", OsbOrigin.CENTRE, 0, 0)
    mask = make_sprite(layer, "sb/trademark/p.png", OsbOrigin.CENTRE, 0, 0)
    mask2 = make_sprite(layer, "sb/trademark/p.png", OsbOrigin.CENTRE, 0, 0)
    make_sample(layer, "sb/trademark/voicetag2.ogg", start_time - 10000, 90)

    bg.scale_vec(start_time - 10000, {"x": WIDTH, "y": HEIGHT})
    bg.fade(start_time - 10000, start_time - 9000, 0, 1)
    bg.fade(start_time - 800, start_time, 1, 0)
    position = {"x": 320, "y": 240}
    logo2.move(start_time - 7200, position)
    logo2.color(start_time - 7200, COLOR["black"])
    logo2.scale(OsbEasing.OUTSINE, start_time - 7200, start_time - 6300, 0.4, 0.5)
    logo2.fade(start_time - 7200, start_time - 6800, 0, 0.4)
    logo2.fade(start_time - 7200, start_time - 6300, 0.4, 0)
    logo.move(start_time - 7200, position)
    logo.scale(OsbEasing.OUTBACK, start_time - 7200, start_time - 6300, 0.6, 0.5)
    logo.fade(start_time - 7200, start_time - 6300, 0, 1)
    logo.fade(start_time - 1300, start_time - 800, 1, 0)

    s_time = start_time - 9000
    stop = start_time - 7200
    particle_layer = generator.get_layer("trademark particles", OsbLayer.BACKGROUND)
    for _ in range(50):
        sprite = make_sprite(
            particle_layer, "sb/trademark/c.png", OsbOrigin.CENTRE, 0, 0
        )
        radius_start = ri(600, 854)
        radius_end = ri(200, 400)
        angle = rnd(0, math.pi * 2)
        start_pos = {
            "x": 320 + math.cos(angle) * radius_start,
            "y": 240 + math.sin(angle) * radius_start,
        }
        center = {"x": 320 + math.cos(angle), "y": 240 + math.sin(angle)}
        end_pos = {
            "x": 320 + math.cos(angle) * radius_end,
            "y": 240 + math.sin(angle) * radius_end,
        }
        fade = rnd(0.2, 1)
        scale = rnd(0.1, 0.5)
        delay = ri(0, 2000)
        sprite.scale(s_time - 1000, scale)
        sprite.scale(s_time + delay, stop, scale, scale * rnd(1.5, 4))
        sprite.scale(stop, scale)
        sprite.color(s_time - 1000, COLOR["black"])
        sprite.move(OsbEasing.OUTSINE, s_time - 1000, s_time + delay, start_pos, center)
        sprite.move(OsbEasing.OUTELASTIC, stop, stop + 2000, center, end_pos)
        sprite.fade(s_time - ri(500, 1000), s_time, 0, fade)
        sprite.fade(start_time - 1300, start_time - 800, fade, 0)
        mask.rotate(stop + 1400, deg(20))
        mask.scale_vec(stop + 1400, {"x": 30, "y": logo_height * 0.5 + 30})
        mask.move(
            OsbEasing.INOUTEXPO,
            stop + 1400,
            stop + 2900,
            {"x": 320 + logo_width / 2.7, "y": 235},
            {"x": 320 - logo_width / 2.7, "y": 235},
        )
        mask2.rotate(stop + 2500, deg(100))
        mask2.scale_vec(stop + 2500, {"x": 30, "y": logo_width * 0.5 + 30})
        mask2.move(
            OsbEasing.INOUTEXPO,
            stop + 2500,
            stop + 4000,
            {"x": 320, "y": 235 - logo_height * 0.5},
            {"x": 320, "y": 235 + logo_height * 0.5},
        )


def author_pulses(generator: Generator) -> None:
    """Authors the full-screen additive pixel pulses on the beat hits."""
    seed_rng(0)
    pulses_layer = generator.get_layer("pulses", OsbLayer.OVERLAY)
    foreground = generator.get_layer("pulses foreground", OsbLayer.FOREGROUND)
    scale = {"x": WIDTH, "y": HEIGHT}

    def pulse_out(
        layer: Layer,
        hits: list[float],
        fade_time: float,
        fade: float,
        color: Color,
        additive: bool = True,
    ) -> None:
        for hit in hits:
            sprite = make_sprite(layer, "sb/pixel.png", OsbOrigin.CENTRE, 320, 240)
            if color["r"] != 1 or color["g"] != 1 or color["b"] != 1:
                sprite.color(hit, color)
            if additive:
                sprite.additive(hit, hit + fade_time)
            sprite.fade(hit, hit + fade_time, fade, 0)
            sprite.scale_vec(hit, scale)

    def pulse_in(
        layer: Layer,
        hits: list[float],
        fade_time: float,
        fade: float,
        color: Color,
        additive: bool = True,
    ) -> None:
        for hit in hits:
            sprite = make_sprite(layer, "sb/pixel.png", OsbOrigin.CENTRE, 320, 240)
            if color["r"] != 1 or color["g"] != 1 or color["b"] != 1:
                sprite.color(hit, color)
            if additive:
                sprite.additive(hit - fade_time, hit)
            sprite.fade(hit - fade_time, hit, 0, fade)
            sprite.scale_vec(hit, scale)

    pulse_out(
        pulses_layer,
        [73613, 88158, 103158, 219067, 233613, 248158, 277249, 291795],
        1000,
        0.35,
        COLOR["antiqueWhite"],
    )
    pulse_in(pulses_layer, [117249], 500, 0.35, COLOR["antiqueWhite"])
    pulse_out(pulses_layer, [117249], 3000, 0.35, COLOR["antiqueWhite"])
    pulse_out(pulses_layer, [175431], 5000, 0.15, COLOR["antiqueWhite"])
    pulse_out(pulses_layer, [189976], 5000, 0.05, COLOR["antiqueWhite"])
    pulse_in(foreground, [59067], INT_BEAT * 4, 1, COLOR["white"], False)
    pulse_out(foreground, [59067], INT_BEAT * 4, 0.35, COLOR["antiqueWhite"])
    pulse_in(foreground, [204522], INT_BEAT * 4, 1, COLOR["white"], False)
    pulse_out(foreground, [204522], INT_BEAT * 3, 1, COLOR["white"], False)
    pulse_out(pulses_layer, [204522], INT_BEAT * 3, 0.35, COLOR["antiqueWhite"])


def author_particle_effect(
    generator: Generator,
    seed: int | None,
    start: float,
    end: float,
    options: ParticleOptions,
) -> None:
    """Authors one looping 2D particle effect with visibility culling."""
    if seed is not None:
        seed_rng(seed)
    end = min(end, AUDIO_DURATION)
    start = min(start, end)
    duration = end - start
    loop_count = max(1, math.floor(duration / options.lifetime))
    layer = generator.get_layer(options.layer_name, options.osb_layer)
    for index in range(options.particle_count):
        spawn_angle = rnd(0, math.pi * 2)
        spawn_distance = options.spawn_spread * math.sqrt(rnd(0, 1))
        speed = (
            options.speed * rnd(0.5, 1.5)
            if options.varying_speed
            else options.speed
        )
        move_angle = deg(
            options.angle + rnd(-options.angle_spread, options.angle_spread) * 0.5
        )
        move_distance = speed * options.lifetime * 0.001
        sprite_rotation = move_angle + deg(options.rotation)
        start_position = {
            "x": options.spawn_origin["x"] + math.cos(spawn_angle) * spawn_distance,
            "y": options.spawn_origin["y"] + math.sin(spawn_angle) * spawn_distance,
        }
        end_position_real = {
            "x": start_position["x"] + math.cos(move_angle) * move_distance,
            "y": start_position["y"] + math.sin(move_angle) * move_distance,
        }
        end_position = {
            "x": end_position_real["x"],
            "y": clamp(end_position_real["y"], options.cutoff_at_y, 1000),
        }
        loop_duration = duration / loop_count
        start_time = start + (index * loop_duration) / options.particle_count
        end_time = start_time + loop_duration * loop_count
        if options.feather:
            scale = {
                "x": options.scale["x"] * rnd(0.5, 1.5),
                "y": options.scale["y"] * rnd(0.5, 1.5),
            }
        else:
            shift = rnd(0.5, 1.2)
            scale = {"x": options.scale["x"] * shift, "y": options.scale["y"] * shift}
        feather_index = int(ri(1, 4)) if options.feather else 0
        flip_h = ri(0, 20) if options.feather else 0
        path = (
            f"sb/feather/feather{feather_index}.png"
            if options.feather
            else options.path
        )
        bitmap = BITMAP[path]
        if not in_screen_bounds(
            bitmap,
            start_position,
            end_position,
            sprite_rotation,
            scale,
            options.origin,
            loop_duration,
        ):
            continue
        color = options.color
        if options.color_variance > 0:
            variance = clamp(options.color_variance, 0, 1)
            h, s, l, _ = rgb_to_hsl(color)
            s_min = max(0, s - variance * 0.5)
            s_max = min(s_min + variance, 1)
            v_min = max(0, l - variance * 0.5)
            v_max = min(v_min + variance, 1)
            color = hsl_to_rgb(h, rnd(s_min, s_max), rnd(v_min, v_max), color["a"])
        sprite = make_sprite(layer, path, options.origin, 0, 0)
        if options.feather:
            if sprite_rotation != 0:
                rotation_start = rnd(-sprite_rotation, sprite_rotation)
                rotation_end = rnd(-sprite_rotation, sprite_rotation)
                sprite.rotate(start_time, end_time, rotation_start, rotation_end)
        elif sprite_rotation != 0:
            sprite.rotate(start_time, sprite_rotation)
        if color["r"] != 1 or color["g"] != 1 or color["b"] != 1:
            sprite.color(start_time, color)
        if scale["x"] != 1 or scale["y"] != 1:
            if scale["x"] != scale["y"]:
                sprite.scale_vec(start_time, scale)
            else:
                sprite.scale(start_time, scale["x"])
        if options.additive:
            sprite.additive(start_time, end_time)
        if options.feather and flip_h > 10:
            sprite.flip_h(start_time, end_time)
        sprite.start_loop_group(start_time, loop_count)
        sprite.fade(OsbEasing.OUT, 0, loop_duration * 0.2, 0, color["a"])
        sprite.fade(OsbEasing.IN, loop_duration * 0.8, loop_duration, color["a"], 0)
        sprite.move(options.easing, 0, loop_duration, start_position, end_position)
        sprite.end_group()


def author_phyllotaxis(generator: Generator) -> None:
    """Authors the 2D phyllotaxis (golden-spiral) feather swirls."""
    seed_rng(2)
    layer = generator.get_layer("phyllotaxis", OsbLayer.BACKGROUND)
    start_time = 262704
    end_time = 291795
    bg = make_sprite(layer, "sb/pixel.png", OsbOrigin.CENTRE, 320, 240)
    bg.scale_vec(start_time, {"x": WIDTH, "y": HEIGHT})
    bg.fade(start_time, start_time + 150, 0, 1)
    bg.fade(end_time, end_time + 1500, 1, 0)
    overlay = make_sprite(layer, "sb/highlight.png", OsbOrigin.CENTRE, 320, 240)
    overlay.scale(start_time, 0.6)
    overlay.color(start_time, {"r": 233 / 255, "g": 233 / 255, "b": 233 / 255, "a": 1})
    overlay.fade(start_time, start_time + 1500, 0, 1)
    overlay.fade(end_time, end_time + 50, 1, 0)
    duration = end_time - start_time
    smoothness = 5000
    for _ in range(15):
        start = start_time + ri(0, math.floor(duration / 6))
        end = end_time - ri(0, math.floor(duration / 6))
        count = int(ri(40, 70))
        angle = rnd(-5.0, 6.0)
        spacing = int(ri(5, 20))
        center = {"x": ri(100, 600), "y": ri(50, 430)}
        points: list[list[dict[str, float]]] = [[] for _ in range(count)]
        opposite_angle = angle <= 0
        angle_step = 0.000001
        for index in range(count):
            radius = spacing * math.sqrt(index)
            t = start
            while t < end:
                theta = index * (deg(angle) + angle_step * (start - t))
                actual = -theta if opposite_angle else theta
                points[index].append(
                    {
                        "time": t,
                        "x": radius * math.cos(actual) + center["x"],
                        "y": radius * math.sin(actual) + center["y"],
                    }
                )
                t += smoothness
        for index in range(count):
            path = f"sb/feather/feather{int(ri(2, 4))}.png"
            sprite = make_sprite(layer, path, OsbOrigin.CENTRE, 0, 0)
            time_per_sprite = 10
            sprite.fade(
                start + time_per_sprite * index - 200,
                start + time_per_sprite * index,
                0,
                1,
            )
            sprite.fade(
                end - time_per_sprite * index - 200,
                end - time_per_sprite * index,
                1,
                0,
            )
            frames = points[index]
            for frame in range(len(frames) - 1):
                a = frames[frame]
                b = frames[frame + 1]
                sprite.move(
                    a["time"],
                    b["time"],
                    {"x": a["x"], "y": a["y"]},
                    {"x": b["x"], "y": b["y"]},
                )
            scale_multiplier = rnd(0.1, 1)
            real_scaling = rnd(0.03, 0.3)
            sprite.scale(
                start + time_per_sprite * index,
                start + time_per_sprite * index + 200,
                0.03 * scale_multiplier,
                real_scaling * scale_multiplier,
            )
            rotation_angle = rnd(0, 360)
            sprite.rotate(
                start,
                end,
                deg(rotation_angle),
                deg(rotation_angle),
            )
            black = rnd(0, 0.25)
            sprite.color(index, {"r": black, "g": black, "b": black, "a": 1})
