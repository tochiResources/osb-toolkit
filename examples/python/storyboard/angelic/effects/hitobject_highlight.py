"""Beatmap-driven section highlight sliders.

Mirrors the Storybrew HitObjectHighlight effect: one spotlight sprite per
section is animated through the positions of the hit objects inside that
section, with stack offsets and slider segments sampled at beat divisor 16.
"""

from __future__ import annotations

from osbtk import Generator
from osbtk.client.options import BeatmapNameOptions
from osbtk.models import (
    Color4,
    HitObject,
    HitObjectKind,
    OsbLayer,
    OsbOrigin,
    Vector2,
)


def add_hitobject_highlight(
    generator: Generator, hit_objects: list[HitObject]
) -> None:
    generator.seed(0)
    beatmap = generator.get_beatmap(BeatmapNameOptions(name="Astral Voyager"))
    layer = generator.get_layer2d("spotlights highlight", OsbLayer.FOREGROUND)

    # ## Highlight sections

    sections: list[tuple[float, float]] = [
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
        sprite = layer.create_sprite("sb/spotlight.png", OsbOrigin.CENTRE)
        sprite.move(0, Vector2(0, 0))

        sprite.scale(start_time, 3)
        sprite.fade(start_time, start_time + 200, 0, 0.9)
        sprite.fade(end_time, end_time + 200, 0.9, 0)
        sprite.color(start_time, Color4.Black)

        positions: dict[float, Vector2] = {}

        for hit_index, hit in enumerate(hit_objects):
            if start_time != 0 or end_time != 0:
                if hit.start_time < start_time - 5 or end_time - 5 <= hit.start_time:
                    continue

            offset = (
                hit.stack_offset
                if hit.stack_offset is not None
                else Vector2(0, 0)
            )

            def position_at(time: float) -> Vector2:
                position = beatmap.hit_object_position_at(hit_index, time)
                return Vector2(
                    position.x + offset.x,
                    position.y + offset.y,
                )

            if hit.kind == HitObjectKind.SLIDER:
                timestep = generator.beat_duration_at(hit.start_time) / 16
                time = hit.start_time
                while True:
                    complete = hit.end_time - (time + timestep) < 5
                    positions[time] = position_at(
                        hit.end_time if complete else time + timestep
                    )
                    if complete:
                        break
                    time += timestep
            else:
                positions[hit.start_time] = position_at(hit.start_time)

        keys = sorted(positions.items(), key=lambda item: item[0])
        for index in range(len(keys) - 1):
            ta, pa = keys[index]
            tb, pb = keys[index + 1]
            sprite.move(ta, tb, pa, pb)
