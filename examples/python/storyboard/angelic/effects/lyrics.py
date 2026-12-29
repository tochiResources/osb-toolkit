"""Floating credit lines rendered through the runtime generator layer text API.

Each line is a text node whose letters are animated independently on the beat,
replacing manual glyph lookup and hand-placed glyph sprites.
"""

from __future__ import annotations

from osbtk import Generator

from osbtk.models import (
    OsbEasing,
    OsbOrigin,
    TextStyle,
    TextUnit,
    Vector2,
)


def add_lyrics(generator: Generator) -> None:
    # ## Text lines

    layer = generator.get_layer2d("lyrics", "Background")
    section_start = 117249
    section_end = 204522
    lyrics_beat = int(generator.beat_duration_at(168158))

    lines = [
        ("beatmap : lince cosmico", 200),
        ("storyboard : tochiii", 260),
        ("hitsounds : ttmnzk", 320),
    ]

    pulse_times = [160886, 162022, 162476, 162704, 164522, 166340, 167476]

    for time in range(168158, 174295, lyrics_beat):
        pulse_times.append(time)

    for text, y in lines:
        node = layer.create_text(
            text,
            Vector2(320, y),
            TextUnit.LETTER,
            TextStyle(size=20),
            anchor=OsbOrigin.CENTRE,
            directory="sb/lyrics",
        )

        node.fade(section_start, section_start + 100, 0, 1)
        node.fade(section_end - 100, section_end, 1, 0)

        node.move(
            OsbEasing.OUTSINE,
            section_start,
            section_start + 600,
            Vector2(340, y + 20),
            Vector2(320, y),
        )

        letter_count = len(node.value.children or [])

        for index in range(letter_count):
            letter = node.get_child(index)

            for base in pulse_times:
                letter.scale(OsbEasing.OUTEXPO, base + 13, base + 143, 2.5, 1)
