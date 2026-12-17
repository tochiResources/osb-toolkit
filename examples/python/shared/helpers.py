"""Shared fixtures and host helpers for the Python SDK examples."""

from __future__ import annotations

import math
import os
import shutil
import struct
import sys
import tempfile
from pathlib import Path
from typing import Callable, TypeVar

_ROOT = Path(__file__).resolve().parents[3]
_BINDINGS_PYTHON = _ROOT / "packages" / "python"
if os.environ.get("OSBTK_USE_BUILT_SDK") != "1" and str(_BINDINGS_PYTHON) not in sys.path:
    sys.path.insert(0, str(_BINDINGS_PYTHON))

from osbtk import Generator
from osbtk.libraries._client import STATELESS
from osbtk.models import (
    Camera3dState,
    Matrix4,
    ProjectionContext,
    Vector2,
    Vector3,
)

OSU = """osu file format v14

[General]
AudioFilename: audio/song.mp3
Mode: 0

[Metadata]
Title:Python Examples
Artist:osbTK
Creator:T0chi
Version:Normal

[TimingPoints]
0,500,4,2,1,100,1,0
2000,-50,4,2,1,100,0,0

[HitObjects]
256,192,1000,1,0
"""

OSB = """[Events]
Sprite,Foreground,Centre,"sb/dot.png",320,240
 F,0,0,1000,0,1
 M,0,0,1000,320,240,420,240
"""

RGB = {"r": 1, "g": 0.5, "b": 0.25, "a": 1}

IDENTITY = Matrix4(m=[1, 0, 0, 0, 0, 1, 0, 0, 0, 0, 1, 0, 0, 0, 0, 1])

CAMERA_CONTEXT = ProjectionContext(
    wvp=IDENTITY,
    camera=Camera3dState(
        view_projection=IDENTITY,
        aspect_ratio=1,
        focus_distance=1,
        resolution_scale=1,
        near_clip=0,
        near_fade=0,
        far_fade=100,
        far_clip=100,
        dof_focus=0,
        dof_range=0,
        dof_max_blur=0,
    ),
    sprite_scale=Vector2(x=1, y=1),
    world_scale=Vector3(x=1, y=1, z=1),
    rotation_xyz=Vector3(x=0, y=0, z=0),
    w=1,
)

T = TypeVar("T")


def attempt(label: str, run: Callable[[], T]) -> T | dict[str, str]:
    """Runs an operation, capturing host or SDK limitations."""
    try:
        return run()
    except Exception as error:  # noqa: BLE001 - examples report unavailable operations
        message = " ".join(str(error).splitlines())
        return {"unavailable": f"{label}: {message}"}


def create_temp_root(name: str) -> Path:
    """Creates a temporary directory for an example."""
    return Path(tempfile.mkdtemp(prefix=f"osbtk-py-{name}-"))


def remove_tree(path: Path) -> None:
    """Removes a temporary directory created by an example."""
    shutil.rmtree(path, ignore_errors=True)


def write_text(path: Path, text: str) -> None:
    """Stages a UTF-8 text fixture for file-backed SDK operations."""
    path.parent.mkdir(parents=True, exist_ok=True)
    path.write_text(text, encoding="utf-8")


def write_wav(path: Path) -> None:
    """Writes a short mono 440 Hz WAV file for audio examples."""
    sample_rate = 8000
    samples = 800
    pcm = bytearray()
    for index in range(samples):
        value = round(math.sin((index / sample_rate) * 2 * math.pi * 440) * 12000)
        pcm.extend(struct.pack("<h", value))
    path.parent.mkdir(parents=True, exist_ok=True)
    header = (
        b"RIFF"
        + struct.pack("<I", 36 + len(pcm))
        + b"WAVEfmt "
        + struct.pack("<IHHIIHH", 16, 1, 1, sample_rate, sample_rate * 2, 2, 16)
        + b"data"
        + struct.pack("<I", len(pcm))
    )
    path.write_bytes(header + bytes(pcm))


def as_model(model: type[T], value: object) -> T:
    """Coerces a runtime client value into a generated model type."""
    if isinstance(value, model):
        return value
    data = value.to_dict() if hasattr(value, "to_dict") else value
    return model.from_dict(data)

def sb_layer(sb: Generator, name: str):
    """Returns the generated Layer client for a layer name."""
    return sb.get_layer(name)
