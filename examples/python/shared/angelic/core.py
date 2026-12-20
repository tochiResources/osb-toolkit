"""Shared constants, deterministic RNG, channels and geometry for the
Angelic Layer storyboard pipeline.
"""

from __future__ import annotations

import math
import struct
from typing import Any

from osbtk.client.options import CreateSampleOptions, CreateSpriteOptions
from osbtk.models import OsbOrigin, Vector2

WIDTH = 854
HEIGHT = 480
BEAT = 454.545454545455
INT_BEAT = 454
AUDIO_DURATION = 321000

COLOR: dict[str, dict[str, float]] = {
    "white": {"r": 1, "g": 1, "b": 1, "a": 1},
    "black": {"r": 0, "g": 0, "b": 0, "a": 1},
    "antiqueWhite": {"r": 250 / 255, "g": 235 / 255, "b": 215 / 255, "a": 1},
    "smoke": {"r": 0.5266665, "g": 0.8390663, "b": 1, "a": 1},
    "beige": {"r": 0.9137547, "g": 0.9137547, "b": 0.9137547, "a": 1},
    "feather1": {"r": 0.21321559, "g": 0.2646741, "b": 0.28693986, "a": 1},
    "royalBlue": {"r": 0.2549, "g": 0.4118, "b": 0.8824, "a": 1},
    "featherA": {"r": 0.7372549, "g": 0.9333334, "b": 1, "a": 0.1},
    "featherB": {"r": 0.7399999, "g": 0.93500006, "b": 1, "a": 0.10333328},
    "lyricsMin": {"r": 1, "g": 1, "b": 1, "a": 1},
    "lyricsMax": {"r": 120 / 255, "g": 120 / 255, "b": 120 / 255, "a": 1},
}

BITMAP: dict[str, dict[str, int]] = {
    "sb/p.png": {"width": 530, "height": 534},
    "sb/feather/feather1.png": {"width": 365, "height": 1021},
    "sb/feather/feather2.png": {"width": 137, "height": 397},
    "sb/feather/feather3.png": {"width": 105, "height": 329},
}

Vec2 = dict[str, float]
Color = dict[str, float]


def make_sprite(layer: Any, path: str, origin: OsbOrigin, x: float, y: float):
    """Creates a sprite through the generator layer client."""
    return layer.create_sprite(
        CreateSpriteOptions(path=path, origin=origin, position=Vector2(x=x, y=y))
    )


def make_sample(layer: Any, path: str, time: float, volume: float):
    """Creates a sample through the generator layer client."""
    return layer.create_sample(
        CreateSampleOptions(path=path, time=time, volume=volume)
    )


def deg(value: float) -> float:
    return (value * math.pi) / 180


def rgba(color: Color) -> list[float]:
    return [color["r"], color["g"], color["b"], color["a"]]


def clamp(value: float, minimum: float, maximum: float) -> float:
    return min(maximum, max(minimum, value))


def lerp(a: float, b: float, t: float) -> float:
    return a + (b - a) * t


def _int32(value: int) -> int:
    value &= 0xFFFFFFFF
    return value - 0x100000000 if value >= 0x80000000 else value


def _fround(value: float) -> float:
    return struct.unpack("<f", struct.pack("<f", value))[0]


class Rng:
    """Deterministic 32-bit seeded RNG matching .NET's legacy System.Random."""

    def __init__(self, seed: int) -> None:
        self.seed_array = [0] * 56
        self.inext = 0
        self.inextp = 21
        subtraction = 2147483647 if seed == -2147483648 else abs(_int32(seed))
        mj = 161803398 - subtraction
        self.seed_array[55] = _int32(mj)
        mk = 1
        for i in range(1, 55):
            index = (21 * i) % 55
            self.seed_array[index] = _int32(mk)
            mk = mj - mk
            if mk < 0:
                mk += 2147483647
            mj = self.seed_array[index]
        for _ in range(1, 5):
            for i in range(1, 56):
                value = self.seed_array[i] - self.seed_array[1 + ((i + 30) % 55)]
                self.seed_array[i] = _int32(value)
                if self.seed_array[i] < 0:
                    self.seed_array[i] = _int32(self.seed_array[i] + 2147483647)

    def _sample(self) -> float:
        self.inext = 1 if self.inext + 1 >= 56 else self.inext + 1
        self.inextp = 1 if self.inextp + 1 >= 56 else self.inextp + 1
        value = self.seed_array[self.inext] - self.seed_array[self.inextp]
        if value == 2147483647:
            value -= 1
        if value < 0:
            value += 2147483647
        self.seed_array[self.inext] = value
        return value * (1.0 / 2147483647)

    def range(self, minimum: float, maximum: float) -> float:
        return minimum + self._sample() * (maximum - minimum)

    def int(self, minimum: float, maximum: float) -> float:
        if maximum <= minimum:
            return minimum
        return math.trunc(self._sample() * (maximum - minimum)) + minimum

    def float(self, minimum: float, maximum: float) -> float:
        return _fround(minimum + self._sample() * (maximum - minimum))


_rng = Rng(0)


def seed_rng(seed: int) -> None:
    global _rng
    _rng = Rng(seed)


def rnd(minimum: float, maximum: float) -> float:
    return _rng.range(minimum, maximum)


def rndf(minimum: float, maximum: float) -> float:
    return _rng.float(minimum, maximum)


def ri(minimum: float, maximum: float) -> float:
    return _rng.int(minimum, maximum)


class Channel:
    """A keyframed channel with linear interpolation; missing times use the fallback."""

    def __init__(self, fallback: Any) -> None:
        self._fallback = fallback
        self._values: dict[float, Any] = {}

    def add(self, time: float, value: Any) -> None:
        self._values[time] = value

    @property
    def size(self) -> int:
        return len(self._values)

    def value_at(self, time: float) -> Any:
        if not self._values:
            return self._fallback
        keys = sorted(self._values.items(), key=lambda item: item[0])
        if time <= keys[0][0]:
            return keys[0][1]
        if time >= keys[-1][0]:
            return keys[-1][1]
        for index in range(len(keys) - 1):
            t0, v0 = keys[index]
            t1, v1 = keys[index + 1]
            if time <= t1:
                t = 0.0 if t1 == t0 else (time - t0) / (t1 - t0)
                if isinstance(v0, (int, float)) and not isinstance(v0, bool):
                    return lerp(v0, v1, t)
                if isinstance(v0, list):
                    return [lerp(value, v1[i], t) for i, value in enumerate(v0)]
                return v0
        return keys[-1][1]

    def entries(self) -> list[tuple[float, Any]]:
        return sorted(self._values.items(), key=lambda item: item[0])


Channel3 = dict[str, Channel]


def channel3() -> Channel3:
    return {
        "x": Channel(0),
        "y": Channel(0),
        "z": Channel(0),
    }


def position_keys(channel: Channel3) -> list[dict[str, Any]]:
    times: set[float] = set()
    for item in [
        *channel["x"].entries(),
        *channel["y"].entries(),
        *channel["z"].entries(),
    ]:
        times.add(item[0])
    return [
        {
            "time": time,
            "value": [
                channel["x"].value_at(time),
                channel["y"].value_at(time),
                channel["z"].value_at(time),
            ],
        }
        for time in sorted(times)
    ]


def vector2_keys(channel: Channel) -> list[dict[str, Any]]:
    return [{"time": time, "value": value} for time, value in channel.entries()]


def scalar_keys(channel: Channel) -> list[dict[str, Any]]:
    return [{"time": time, "value": value} for time, value in channel.entries()]


def color_keys(channel: Channel) -> list[dict[str, Any]]:
    return [{"time": time, "value": value} for time, value in channel.entries()]


def set_helper_scalar(
    channel: Channel,
    time: float,
    duration: float,
    value: float,
    reset_duration: float = 0,
    hold_reset: bool = False,
) -> None:
    """Adds a short keyed impulse (with optional hold/reset), as the 3D effects use."""
    delay = 10 if duration < 10 else duration
    previous = channel.value_at(time)
    if channel.size > 0:
        channel.add(time, previous)
    channel.add(time + 8 + delay, value)
    if reset_duration > 0 and hold_reset:
        channel.add(time + 8 + delay + reset_duration, value)
    if reset_duration > 0:
        channel.add(
            time + 8 + delay + reset_duration + (10 if hold_reset else 0),
            previous,
        )


def set_helper_vector(
    channel: Channel,
    time: float,
    duration: float,
    value: list[float],
    reset_duration: float = 0,
    hold_reset: bool = False,
) -> None:
    delay = 10 if duration < 10 else duration
    previous = channel.value_at(time)
    if channel.size > 0:
        channel.add(time, previous)
    channel.add(time + 8 + delay, value)
    if reset_duration > 0 and hold_reset:
        channel.add(time + 8 + delay + reset_duration, value)
    if reset_duration > 0:
        channel.add(
            time + 8 + delay + reset_duration + (10 if hold_reset else 0),
            previous,
        )


def rgb_to_hsl(color: Color) -> tuple[float, float, float, float]:
    maximum = max(color["r"], color["g"], color["b"])
    minimum = min(color["r"], color["g"], color["b"])
    l = (maximum + minimum) / 2
    if maximum == minimum:
        return 0, 0, l, color["a"]
    d = maximum - minimum
    s = d / (2 - maximum - minimum) if l > 0.5 else d / (maximum + minimum)
    if maximum == color["r"]:
        h = (color["g"] - color["b"]) / d + (6 if color["g"] < color["b"] else 0)
    elif maximum == color["g"]:
        h = (color["b"] - color["r"]) / d + 2
    else:
        h = (color["r"] - color["g"]) / d + 4
    return h / 6, s, l, color["a"]


def hsl_to_rgb(h: float, s: float, l: float, a: float) -> Color:
    if s == 0:
        return {"r": l, "g": l, "b": l, "a": a}

    def hue(p: float, q: float, t: float) -> float:
        value = t
        if value < 0:
            value += 1
        if value > 1:
            value -= 1
        if value < 1 / 6:
            return p + (q - p) * 6 * value
        if value < 1 / 2:
            return q
        if value < 2 / 3:
            return p + (q - p) * (2 / 3 - value) * 6
        return p

    q = l * (1 + s) if l < 0.5 else l + s - l * s
    p = 2 * l - q
    return {
        "r": hue(p, q, h + 1 / 3),
        "g": hue(p, q, h),
        "b": hue(p, q, h - 1 / 3),
        "a": a,
    }


_ORIGIN_VECTOR: dict[OsbOrigin, Any] = {
    OsbOrigin.TOPLEFT: lambda w, h: {"x": 0, "y": 0},
    OsbOrigin.TOPCENTRE: lambda w, h: {"x": -w / 2, "y": 0},
    OsbOrigin.TOPRIGHT: lambda w, h: {"x": -w, "y": 0},
    OsbOrigin.CENTRELEFT: lambda w, h: {"x": 0, "y": -h / 2},
    OsbOrigin.CENTRE: lambda w, h: {"x": -w / 2, "y": -h / 2},
    OsbOrigin.CENTRERIGHT: lambda w, h: {"x": -w, "y": -h / 2},
    OsbOrigin.BOTTOMLEFT: lambda w, h: {"x": 0, "y": -h},
    OsbOrigin.BOTTOMCENTRE: lambda w, h: {"x": -w / 2, "y": -h},
    OsbOrigin.BOTTOMRIGHT: lambda w, h: {"x": -w, "y": -h},
}

# The widescreen storyboard bounds used by the particle visibility checks.
_SCREEN_LEFT = -106.6667
_SCREEN_RIGHT = 746.6666
_SCREEN_TOP = 0
_SCREEN_BOTTOM = 480
_SCREEN_CENTER = {
    "x": (_SCREEN_LEFT + _SCREEN_RIGHT) / 2,
    "y": (_SCREEN_TOP + _SCREEN_BOTTOM) / 2,
}
_SCREEN_HALF = {
    "x": (_SCREEN_RIGHT - _SCREEN_LEFT) / 2,
    "y": (_SCREEN_BOTTOM - _SCREEN_TOP) / 2,
}


def in_screen_bounds(
    size: dict[str, float],
    start: Vec2,
    end: Vec2,
    rotation: float,
    scale: Vec2,
    origin: OsbOrigin,
    duration: float,
) -> bool:
    """Whether a moving sprite's oriented box ever intersects the screen bounds."""
    w = size["width"] * scale["x"]
    h = size["height"] * scale["y"]
    offset = _ORIGIN_VECTOR[origin](w, h)
    cos = abs(math.cos(rotation))
    sin = abs(math.sin(rotation))
    half_w = w / 2
    half_h = h / 2
    t = 0
    while t < duration:
        progress = 0 if duration == 0 else t / duration
        cx = lerp(start["x"], end["x"], progress) + offset["x"] + w / 2
        cy = lerp(start["y"], end["y"], progress) + offset["y"] + h / 2
        dx = cx - _SCREEN_CENTER["x"]
        dy = cy - _SCREEN_CENTER["y"]
        if abs(dx) <= half_w * cos + half_h * sin + _SCREEN_HALF["x"]:
            if abs(dy) <= half_w * sin + half_h * cos + _SCREEN_HALF["y"]:
                if abs(dx * cos + dy * sin) <= (
                    _SCREEN_HALF["x"] * cos + _SCREEN_HALF["y"] * sin + half_w
                ):
                    if abs(-dx * sin + dy * cos) <= (
                        _SCREEN_HALF["x"] * sin + _SCREEN_HALF["y"] * cos + half_h
                    ):
                        return True
        t += 200
    return False
