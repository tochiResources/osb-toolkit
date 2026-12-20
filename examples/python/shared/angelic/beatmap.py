"""Synthetic beatmap, lyric glyph metrics and particle presets for the pipeline.
The beatmap supplies the timing point and the hit objects that the follow and
highlight effects react to; the bitmap sizes match the mapset assets.
"""

from __future__ import annotations

import math
from dataclasses import dataclass, replace

from osbtk.models import OsbEasing, OsbLayer, OsbOrigin

from .core import BEAT, COLOR, Color, Vec2

FOLLOW_WINDOWS: list[tuple[int, int]] = [
    (75431, 77022),
    (79976, 80772),
    (82704, 84181),
    (86795, 88045),
    (91795, 92590),
    (92704, 93499),
    (93613, 94408),
    (94522, 95317),
    (95431, 96795),
    (106340, 107135),
    (107249, 108044),
    (108158, 108953),
    (109067, 109862),
    (109976, 111340),
    (262704, 284522),
    (284522, 285885),
    (285885, 291795),
]

FOLLOW_COUNTS = [8, 4, 8, 6, 6, 5, 6, 4, 8, 10, 5, 6, 5, 4, 138, 3, 18]

HIGHLIGHT_WINDOWS: list[tuple[int, int]] = [
    (233613, 236795),
    (237249, 240431),
    (240886, 244067),
    (244522, 247931),
    (248158, 251340),
    (251795, 254976),
    (255431, 258613),
    (259067, 262476),
]
HIGHLIGHT_ITERATIONS = [67, 67, 67, 67, 67, 67, 67, 65]


def _round(value: float) -> int:
    """Rounds half up like JavaScript's Math.round for positive values."""
    return math.floor(value + 0.5)


def synthetic_beatmap() -> str:
    """Builds the synthetic beatmap: one timing point plus the follow/highlight objects."""
    lines = [
        "osu file format v14",
        "",
        "[General]",
        "AudioFilename: audio.ogg",
        "Mode: 0",
        "StackLeniency: 0.1",
        "",
        "[Metadata]",
        "Title:Angelic layer (Kurubukko Remix)",
        "Artist:SHIKI",
        "Creator:Lince Cosmico",
        "Version:Astral Voyager",
        "BeatmapSetID:2301567",
        "",
        "[Difficulty]",
        "CircleSize:4",
        "OverallDifficulty:8.4",
        "ApproachRate:9",
        "SliderMultiplier:1.6",
        "SliderTickRate:1",
        "",
        "[TimingPoints]",
        "482,454.545454545455,4,2,1,30,1,0",
        "",
        "[HitObjects]",
    ]
    first = True
    hits: list[dict[str, object]] = []

    def add_hit(x: float, y: float, time: float, circle: bool, length: float) -> None:
        cx = _round(x)
        cy = _round(y)
        if circle:
            hits.append(
                {
                    "time": time,
                    "line": f"{cx},{cy},{_round(time)},1,0,0:0:0:0:",
                }
            )
            return
        ex = _round(x + length)
        hits.append(
            {
                "time": time,
                "line": (
                    f"{cx},{cy},{_round(time)},2,0,L|{ex}:{cy},1,"
                    f"{length:.6f},0|0,2:0|0,0:0:0:"
                ),
            }
        )

    for window_index, (start, end) in enumerate(FOLLOW_WINDOWS):
        count = FOLLOW_COUNTS[window_index]
        span = end - start - 12
        for index in range(count):
            time = start + 6 + (span * index) / max(1, count)
            x = 80 + ((index * 37 + window_index * 23) % 440)
            y = 80 + ((index * 29 + window_index * 17) % 300)
            add_hit(x, y, time, first, 8)
            first = False

    for window_index, (start, _end) in enumerate(HIGHLIGHT_WINDOWS):
        iterations = HIGHLIGHT_ITERATIONS[window_index]
        timestep = BEAT / 16
        duration = 5 + (iterations - 1) * timestep + timestep / 2
        pixel_length = (duration * 1.6 * 100) / BEAT
        add_hit(
            120 + window_index * 20,
            140 + window_index * 24,
            start + 100,
            False,
            pixel_length,
        )

    hits.sort(key=lambda hit: hit["time"])
    for hit in hits:
        lines.append(str(hit["line"]))
    return "\n".join(lines) + "\n"


def glyph_metrics() -> dict[str, dict[str, object]]:
    entries: list[tuple[str, int, int]] = [
        ("b", 45, 16),
        ("e", 42, 33),
        ("a", 39, 33),
        ("t", 31, 20),
        ("m", 55, 33),
        ("p", 45, 33),
        (":", 15, 35),
        ("l", 17, 16),
        ("i", 13, 16),
        ("n", 44, 33),
        ("c", 41, 33),
        ("o", 44, 33),
        ("s", 37, 33),
        ("r", 29, 33),
        ("y", 39, 20),
        ("d", 45, 16),
        ("h", 44, 16),
        ("u", 44, 33),
        ("z", 37, 33),
        ("k", 39, 16),
    ]
    metrics: dict[str, dict[str, object]] = {}
    for character, advance, offset_y in entries:
        hex_code = f"{ord(character):04x}"
        metrics[character] = {
            "path": f"sb/lyrics/{hex_code}.png",
            "advance": advance,
            "offsetY": offset_y,
        }
    return metrics


@dataclass(frozen=True)
class ParticleOptions:
    path: str
    origin: OsbOrigin
    scale: Vec2
    rotation: float
    color: Color
    color_variance: float
    additive: bool
    particle_count: int
    lifetime: float
    spawn_origin: Vec2
    spawn_spread: float
    angle: float
    cutoff_at_y: float
    angle_spread: float
    speed: float
    easing: OsbEasing
    layer_name: str
    osb_layer: OsbLayer
    varying_speed: bool = False
    feather: bool = False


FEATHER_A = ParticleOptions(
    path="sb/feather/feather1.png",
    origin=OsbOrigin.CENTRE,
    scale={"x": 0.05, "y": 0.05},
    rotation=360,
    color=COLOR["featherA"],
    color_variance=0.2,
    additive=True,
    particle_count=200,
    lifetime=5000,
    spawn_origin={"x": 320, "y": 200},
    spawn_spread=100,
    angle=-20,
    cutoff_at_y=0,
    angle_spread=20,
    speed=50,
    easing=OsbEasing.NONE,
    layer_name="feathers",
    osb_layer=OsbLayer.FOREGROUND,
    varying_speed=True,
    feather=True,
)

FEATHER_B = replace(
    FEATHER_A,
    color=COLOR["featherB"],
    color_variance=0.6,
    angle=-160,
)

SLOW_OPTIONS = ParticleOptions(
    path="sb/p.png",
    origin=OsbOrigin.CENTRE,
    scale={"x": 0.01, "y": 0.01},
    rotation=0,
    color=COLOR["white"],
    color_variance=0,
    additive=True,
    particle_count=150,
    lifetime=10000,
    spawn_origin={"x": 320, "y": 480},
    spawn_spread=360,
    angle=-90,
    cutoff_at_y=300,
    angle_spread=60,
    speed=10,
    easing=OsbEasing.NONE,
    layer_name="",
    osb_layer=OsbLayer.BACKGROUND,
)

PARTICLE_BOTTOM = replace(
    SLOW_OPTIONS,
    path="sb/p.png",
    scale={"x": 0.005, "y": 0.005},
    particle_count=200,
    speed=50,
    layer_name="particles bottom",
    osb_layer=OsbLayer.BACKGROUND,
)

PARTICLE_TOP = replace(
    PARTICLE_BOTTOM,
    scale={"x": 0.01, "y": 0.01},
    particle_count=100,
    layer_name="particles top",
    osb_layer=OsbLayer.OVERLAY,
)
