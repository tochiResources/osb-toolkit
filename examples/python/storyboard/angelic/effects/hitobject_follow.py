"""Beatmap-driven spotlight sprites that follow hit objects and sliders.

Mirrors the Storybrew HitobjectFollow effect: each time window turns the active
hit objects into spotlight sprites that fade in/out, optionally rotate, and
slide along slider paths sampled by the runtime generator.
"""

from __future__ import annotations

from osbtk import Generator, Math
from osbtk.client.options import BeatmapNameOptions
from osbtk.models import (
    Color4,
    HitObject,
    HitObjectKind,
    OsbEasing,
    OsbLayer,
    OsbOrigin,
    Vector2,
)


def add_hitobject_follow(
    generator: Generator, hit_objects: list[HitObject]
) -> None:
    generator.seed(0)
    beatmap = generator.get_beatmap(BeatmapNameOptions(name="Astral Voyager"))
    layer = generator.get_layer2d("spotlights follow", OsbLayer.BACKGROUND)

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
                paths[generator.random_int(0, len(paths)).value]
                if paths
                else f"sb/spotlight{generator.random_int(0, 3).value}.png".replace(
                    "0", ""
                )
            )
            sprite = layer.create_sprite(path, OsbOrigin.CENTRE)
            sprite.move(0, Vector2(hit.x, hit.y))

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
                sprite.color(hit.start_time, Color4.Black)

            sprite.rotate(
                hit.start_time, Math.radians(generator.random(-70, 70))
            )

            if hit.kind == HitObjectKind.SLIDER:
                timestep = generator.beat_duration_at(hit.start_time) / 8
                time = hit.start_time
                while True:
                    segment_end = time + timestep
                    complete = hit.end_time - segment_end < 5
                    if complete:
                        segment_end = hit.end_time
                    sprite.move(
                        time,
                        segment_end,
                        beatmap.hit_object_position_at(index, time),
                        beatmap.hit_object_position_at(index, segment_end),
                    )
                    if complete:
                        break
                    time += timestep

    # ## Follow windows

    # Short intro/break flashes.
    follow(75431, 77022, 250)
    follow(79976, 80772, 150)
    follow(82704, 84181, 250)
    follow(86795, 88045, 250)

    # First highlight phrase and its shifted repeat.
    follow(91795, 92590, 200, 0.8, 0.02, False, ["sb/spotlight.png"], 2)
    follow(92704, 93499, 200, 0.8, 0.02, False, ["sb/spotlight.png"], 2)
    follow(93613, 94408, 200, 0.8, 0.02, False, ["sb/spotlight.png"], 2)
    follow(94522, 95317, 200, 0.8, 0.02, False)
    follow(95431, 96795, 200, 0.8, 0.02, False, ["sb/spotlight.png"], 2)

    offset = 14545
    follow(
        91795 + offset, 92590 + offset, 200, 0.8, 0.02, False, ["sb/spotlight.png"], 2
    )
    follow(
        92704 + offset, 93499 + offset, 200, 0.8, 0.02, False, ["sb/spotlight.png"], 2
    )
    follow(
        93613 + offset, 94408 + offset, 200, 0.8, 0.02, False, ["sb/spotlight.png"], 2
    )
    follow(94522 + offset, 95317 + offset, 200, 0.8, 0.02, False)
    follow(
        95431 + offset, 96795 + offset, 200, 0.8, 0.02, False, ["sb/spotlight.png"], 2
    )

    # Post-kiai passage and outro.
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
