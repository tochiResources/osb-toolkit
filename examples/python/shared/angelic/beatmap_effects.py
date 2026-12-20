"""Live storyboard effects that follow beatmap hit objects and highlight sections."""

from __future__ import annotations

import shared.helpers  # noqa: F401  (adds packages/python to sys.path)
from osbtk import Generator
from osbtk.models import (
    HitObject,
    HitObjectKind,
    OsbEasing,
    OsbLayer,
    OsbOrigin,
    Vector2,
)

from .core import BEAT, COLOR, Vec2, clamp, deg, lerp, make_sprite, ri, rnd, seed_rng


def author_beatmap_effects(generator: Generator, hit_objects: list[HitObject]) -> None:
    """Authors the hit-object follow spotlights and section highlight sliders."""

    def make_spotlight(layer_name: str, osb_layer: OsbLayer):
        seed_rng(0)
        layer = generator.get_layer(layer_name, osb_layer)

        def slider_position_at(hit: HitObject, time: float) -> Vec2:
            duration = max(1, hit.end_time - hit.start_time)
            t = clamp((time - hit.start_time) / duration, 0, 1)
            return {
                "x": lerp(hit.x, hit.end_position.x, t),
                "y": lerp(hit.y, hit.end_position.y, t),
            }

        return layer, slider_position_at

    # HitobjectFollow
    layer, slider_position_at = make_spotlight(
        "spotlights follow", OsbLayer.BACKGROUND
    )

    def follow(
        start_time: float,
        end_time: float,
        fade_out_threshold: float,
        opacity: float = 0.8,
        flicker: float = 0.1,
        use_color: bool = False,
        paths: list[str] | None = None,
        fixed_scale: float = 0,
        fade_time: float = 0,
    ) -> None:
        for index, hit in enumerate(hit_objects):
            if hit.start_time < start_time - 5 or end_time - 5 <= hit.start_time:
                continue
            fade_out_disabled = hit.end_time < end_time - fade_out_threshold
            next_hit = (
                None
                if not fade_out_disabled or index == len(hit_objects) - 1
                else hit_objects[index + 1]
            )
            real_end = (
                next_hit.start_time
                if next_hit is not None
                else hit.end_time + (fade_time if fade_time > 0 else 500)
            )
            path = (
                paths[int(ri(0, len(paths)))]
                if paths
                else f"sb/spotlight{int(ri(0, 3))}.png".replace("0", "")
            )
            sprite = make_sprite(
                layer, path, OsbOrigin.CENTRE, hit.x, hit.y
            )
            sprite.scale(
                hit.start_time,
                fixed_scale
                if fixed_scale > 0
                else (4 if path.endswith("spotlight.png") else 2),
            )
            sprite.fade(
                OsbEasing.INSINE,
                hit.start_time,
                real_end,
                opacity,
                opacity + flicker if fade_out_disabled else 0,
            )
            if use_color:
                sprite.additive(hit.start_time, real_end)
                sprite.color(hit.start_time, hit.color)
            else:
                sprite.color(hit.start_time, COLOR["black"])
            sprite.rotate(hit.start_time, deg(rnd(-70, 70)))
            if hit.kind == HitObjectKind.SLIDER:
                timestep = BEAT / 8
                time = hit.start_time
                while True:
                    segment_end = time + timestep
                    complete = hit.end_time - segment_end < 5
                    if complete:
                        segment_end = hit.end_time
                    start_pos = slider_position_at(hit, time)
                    end_pos = slider_position_at(hit, segment_end)
                    sprite.move(time, segment_end, start_pos, end_pos)
                    if complete:
                        break
                    time += timestep

    follow(75431, 77022, 250)
    follow(79976, 80772, 150)
    follow(82704, 84181, 250)
    follow(86795, 88045, 250)
    follow(91795, 92590, 200, 0.8, 0.02, False, ["sb/spotlight.png"], 2)
    follow(92704, 93499, 200, 0.8, 0.02, False, ["sb/spotlight.png"], 2)
    follow(93613, 94408, 200, 0.8, 0.02, False, ["sb/spotlight.png"], 2)
    follow(94522, 95317, 200, 0.8, 0.02, False)
    follow(95431, 96795, 200, 0.8, 0.02, False, ["sb/spotlight.png"], 2)
    offset = 14545
    follow(91795 + offset, 92590 + offset, 200, 0.8, 0.02, False, ["sb/spotlight.png"], 2)
    follow(92704 + offset, 93499 + offset, 200, 0.8, 0.02, False, ["sb/spotlight.png"], 2)
    follow(93613 + offset, 94408 + offset, 200, 0.8, 0.02, False, ["sb/spotlight.png"], 2)
    follow(94522 + offset, 95317 + offset, 200, 0.8, 0.02, False)
    follow(95431 + offset, 96795 + offset, 200, 0.8, 0.02, False, ["sb/spotlight.png"], 2)
    follow(262704, 284522, 50, 0.8, 0.04, False, ["sb/spotlight.png"], 3, 150)
    follow(
        284522,
        285885,
        200,
        0.8,
        0.02,
        False,
        ["sb/spotlight1.png", "sb/spotlight2.png"],
    )
    follow(285885, 291795, 50, 0.8, 0.04, False, ["sb/spotlight.png"], 3, 150)

    # HitObjectHighlight
    layer, slider_position_at = make_spotlight(
        "spotlights highlight", OsbLayer.FOREGROUND
    )
    sections: list[tuple[int, int]] = [
        (233613, 236795),
        (237249, 240431),
        (240886, 244067),
        (244522, 247931),
        (248158, 251340),
        (251795, 254976),
        (255431, 258613),
        (259067, 262476),
    ]
    for start_time, end_time in sections:
        sprite = make_sprite(layer, "sb/spotlight.png", OsbOrigin.CENTRE, 0, 0)
        sprite.scale(start_time, 3)
        sprite.fade(start_time, start_time + 200, 0, 0.9)
        sprite.fade(end_time, end_time + 200, 0.9, 0)
        sprite.color(start_time, COLOR["black"])
        positions: dict[float, Vec2] = {}

        def value_at(time: float) -> Vec2:
            if not positions:
                return {"x": 0, "y": 0}
            keys = sorted(positions.items(), key=lambda item: item[0])
            if time <= keys[0][0]:
                return keys[0][1]
            if time >= keys[-1][0]:
                return keys[-1][1]
            for index in range(len(keys) - 1):
                t0, p0 = keys[index]
                t1, p1 = keys[index + 1]
                if time <= t1:
                    t = 0 if t1 == t0 else (time - t0) / (t1 - t0)
                    return {
                        "x": lerp(p0["x"], p1["x"], t),
                        "y": lerp(p0["y"], p1["y"], t),
                    }
            return keys[-1][1]

        for hit in hit_objects:
            if start_time != 0 or end_time != 0:
                if hit.start_time < start_time - 5 or end_time - 5 <= hit.start_time:
                    continue
            offset = (
                hit.stack_offset
                if hit.stack_offset is not None
                else Vector2(x=0, y=0)
            )
            if hit.kind == HitObjectKind.SLIDER:
                timestep = BEAT / 16
                time = hit.start_time
                while True:
                    segment_end = time + timestep
                    complete = hit.end_time - segment_end < 5
                    if complete:
                        segment_end = hit.end_time
                    positions[time] = value_at(time)
                    end = slider_position_at(hit, segment_end)
                    positions[time] = {
                        "x": end["x"] + offset.x,
                        "y": end["y"] + offset.y,
                    }
                    if complete:
                        break
                    time += timestep
            else:
                pos = slider_position_at(hit, hit.start_time)
                positions[hit.start_time] = {
                    "x": pos["x"] + offset.x,
                    "y": pos["y"] + offset.y,
                }
        keys = sorted(positions.items(), key=lambda item: item[0])
        for index in range(len(keys) - 1):
            ta, pa = keys[index]
            tb, pb = keys[index + 1]
            sprite.move(ta, tb, pa, pb)
