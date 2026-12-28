"""Benchmark: per-call transport cost and four storyboard-sized native operations.

Times `Engine.version` (the smallest call: what crossing into the native
library and decoding the result costs) and `Parsing.parseOsb`,
`Diagnostics.diagnoseOsb`, `Optimize.optimizeOsb` and the export (the parsed
`Storyboard` model back to `.osb` text with `IO.exportStoryboard`, then written
to a file) on one storyboard: the
`.osb` file at OSBTK_BENCH_OSB, or a generated one of OSBTK_BENCH_SPRITES
sprites (default 4,000) with OSBTK_BENCH_COMMANDS commands each (default 24).
OSBTK_BENCH_RUNS (default 7), OSBTK_BENCH_WARMUPS (default 1) and
OSBTK_BENCH_VERSION_CALLS (default 10,000) set the timing.
OSBTK_BENCH_PIPELINE=1 builds the export model with the Angelic Layer pipeline
instead of parsing the fixture, and OSBTK_BENCH_OPTIMIZE=1 also times the
optimization passes. Prints one `BENCH {json}` line; `yarn bench` runs every
SDK's benchmark over several scenarios and tabulates them.

Run from the repository root:
    python examples/python/benchmark/benchmark.py
"""

from __future__ import annotations

import json
import os
import sys
import tempfile
import time
from pathlib import Path
from typing import Callable

sys.path.insert(0, str(Path(__file__).resolve().parents[1]))

import helpers  # noqa: F401  (adds packages/python to sys.path)

from osbtk import client
from osbtk.bridge import set_filesystem_context
from osbtk.client.options import StoryboardVideoOptions, TextRequestOptions
from osbtk.models import OptimizeOptions, VideoPreset

from storyboard.angelic import build_angelic_layer


def setting(name: str, fallback: int) -> int:
    value = os.environ.get(name, "")
    return int(value) if value else fallback


RUNS = setting("OSBTK_BENCH_RUNS", 7)
WARMUPS = setting("OSBTK_BENCH_WARMUPS", 1)
VERSION_CALLS = setting("OSBTK_BENCH_VERSION_CALLS", 10000)


def positive_setting(name: str, fallback: float) -> float:
    try:
        value = float(os.environ.get(name, ""))
        return value if value > 0 else fallback
    except ValueError:
        return fallback


VIDEO_WIDTH = max(1, round(positive_setting("OSBTK_BENCH_VIDEO_WIDTH", 320)))
VIDEO_HEIGHT = max(1, round(positive_setting("OSBTK_BENCH_VIDEO_HEIGHT", 180)))
VIDEO_FPS = positive_setting("OSBTK_BENCH_VIDEO_FPS", 24.0)
VIDEO_SECONDS = positive_setting("OSBTK_BENCH_VIDEO_SECONDS", 0.0)


def video_export(osb: str, resource_dir: str, beatmap: object | None) -> tuple[float, float]:
    """Exports from the beatmap preview time (full length unless OSBTK_BENCH_VIDEO_SECONDS is set)."""
    output = os.path.join(tempfile.gettempdir(), f"osbtk-bench-video-{os.getpid()}.mp4")
    preview_ms = getattr(beatmap, "preview_time", None) if beatmap is not None else None
    preview_seconds = preview_ms / 1000 if preview_ms is not None and preview_ms >= 0 else 0.0

    options = StoryboardVideoOptions(
        text=osb,
        resourceDir=resource_dir,
        output=output,
        width=VIDEO_WIDTH,
        height=VIDEO_HEIGHT,
        fps=VIDEO_FPS,
        beatmap=beatmap,
        end=preview_seconds + VIDEO_SECONDS if VIDEO_SECONDS > 0 else None,
        crf=40,
        preset=VideoPreset.ULTRAFAST,
    )

    duration = [0.0]

    def export() -> None:
        info = client.media.export_storyboard_video(options)
        duration[0] = info.duration

    try:
        return median(export), duration[0]
    finally:
        if os.path.exists(output):
            os.remove(output)


def storyboard() -> str:
    """The OSBTK_BENCH_OSB file, or the generated storyboard every SDK's benchmark builds the same
    way.
    """
    path = os.environ.get("OSBTK_BENCH_OSB")

    if path:
        return Path(path).read_text(encoding="utf-8")
    lines = ["[Events]"]

    for i in range(setting("OSBTK_BENCH_SPRITES", 4000)):
        lines.append(f'Sprite,Foreground,Centre,"sb/p{i % 50}.png",320,240')

        for k in range(setting("OSBTK_BENCH_COMMANDS", 24)):
            c = k // 2
            s = i * 10 + c * 500

            if k % 2 == 0:
                lines.append(f" F,0,{s},{s + 500},0,1")
            else:
                lines.append(f" M,1,{s},{s + 500},{c},{c * 2},{c + 10},{c * 3}")
    return "\n".join(lines) + "\n"


def median(action: Callable[[], object]) -> float:
    """The median of `RUNS` timed runs after the warm-ups, in milliseconds."""

    for _ in range(WARMUPS):
        action()
    runs = []

    for _ in range(RUNS):
        start = time.perf_counter()
        action()
        runs.append((time.perf_counter() - start) * 1000)
    return sorted(runs)[RUNS // 2]


OPTIMIZE_PROFILES = [
    ("removeRedundant", OptimizeOptions(remove_redundant=True)),
    ("deduplicate", OptimizeOptions(deduplicate=True)),
    ("mergeAdjacent", OptimizeOptions(merge_adjacent=True)),
    ("deduplicateSprites", OptimizeOptions(deduplicate_sprites=True)),
    ("removeInvisibleSprites", OptimizeOptions(remove_invisible_sprites=True)),
    ("flattenLoops", OptimizeOptions(flatten_loops=True)),
    ("flattenTriggers", OptimizeOptions(flatten_triggers=True)),
    ("splitThreshold", OptimizeOptions(split_threshold=1000)),
    ("sortSprites", OptimizeOptions(sort_sprites=True)),
    (
        "all",
        OptimizeOptions(
            remove_redundant=True,
            deduplicate=True,
            merge_adjacent=True,
            deduplicate_sprites=True,
            remove_invisible_sprites=True,
            sort_sprites=True,
        ),
    ),
]


def optimization_profiles(osb: str) -> list[dict[str, object]]:
    bytes_before = len(osb.encode("utf-8"))
    profiles: list[dict[str, object]] = []

    for profile_id, options in OPTIMIZE_PROFILES:
        result: list[object] = [None]

        def optimize() -> None:
            result[0] = client.optimize.optimize_osb(osb, options)

        ms = median(optimize)
        exported = result[0]
        stats = exported.stats  # type: ignore[union-attr]

        profiles.append(
            {
                "id": profile_id,
                "ms": round(ms, 1),
                "commandsBefore": stats.commands_before,
                "commandsAfter": stats.commands_after,
                "bytesBefore": bytes_before,
                "bytesAfter": len(exported.osb.encode("utf-8")),  # type: ignore[union-attr]
            }
        )
    return profiles


def io_context_benchmarks(osb: str) -> dict[str, dict[str, float]]:
    def check_read(path: str) -> None:
        if len(client.io.read_string(path)) != len(osb):
            raise RuntimeError("IO read returned a different length")

    native_path = os.path.join(tempfile.gettempdir(), f"osbtk-bench-io-{os.getpid()}.osb")
    set_filesystem_context("native")

    try:
        native_write = median(lambda: client.io.write_string(native_path, osb))
        native_read = median(lambda: check_read(native_path))
    finally:
        if os.path.exists(native_path):
            os.remove(native_path)

    memory_path = "/osbtk-bench-io.osb"
    set_filesystem_context("memory")

    try:
        memory_write = median(lambda: client.io.write_string(memory_path, osb))
        memory_read = median(lambda: check_read(memory_path))

        try:
            client.io.remove_file(memory_path)
        except Exception:
            pass
    finally:
        set_filesystem_context("native")
    return {
        "native": {"writeMs": round(native_write, 1), "readMs": round(native_read, 1)},
        "memory": {"writeMs": round(memory_write, 1), "readMs": round(memory_read, 1)},
    }


def main() -> None:
    osb = storyboard()

    optimize_options = OptimizeOptions(
        deduplicate=True,
        remove_redundant=False,
        merge_adjacent=False,
        split_threshold=None,
        flatten_loops=False,
        flatten_triggers=False,
        deduplicate_sprites=False,
        sort_sprites=False,
    )

    def versions() -> None:
        for _ in range(VERSION_CALLS):
            client.version()

    version_ms = median(versions)
    parse_ms = median(lambda: client.parsing.parse_osb(osb))
    diagnose_ms = median(lambda: client.diagnostics.diagnose_osb(TextRequestOptions(text=osb)))
    optimize_ms = median(lambda: client.optimize.optimize_osb(osb, optimize_options))

    # The export starts from the storyboard model, the way a script that builds
    # or edits a storyboard ends: model -> .osb text -> file. The Angelic Layer
    # scenario can build that model through the pipeline instead of parsing the
    # fixture text.
    model = (
        build_angelic_layer()
        if os.environ.get("OSBTK_BENCH_PIPELINE") == "1"
        else client.parsing.parse_storyboard(osb)
    )

    export_path = os.path.join(tempfile.gettempdir(), f"osbtk-bench-{os.getpid()}.osb")

    def export() -> None:
        client.io.write_string(export_path, client.io.export_storyboard(model))

    export_ms = median(export)

    if os.path.exists(export_path):
        os.remove(export_path)

    source = os.environ.get("OSBTK_BENCH_OSB")
    resource_dir = os.path.dirname(os.path.abspath(source)) if source else os.getcwd()
    beatmap_path = os.environ.get("OSBTK_BENCH_BEATMAP")

    beatmap = (
        client.parsing.parse_osu(
            TextRequestOptions(text=Path(beatmap_path).read_text(encoding="utf-8"))
        )
        if beatmap_path and os.path.exists(beatmap_path)
        else None
    )

    video_ms, video_duration = video_export(osb, resource_dir, beatmap)
    io = io_context_benchmarks(osb)

    result = {
        "sdk": "python",
        "versionUs": round(version_ms * 1000 / VERSION_CALLS, 2),
        "parseOsbMs": round(parse_ms, 1),
        "diagnoseOsbMs": round(diagnose_ms, 1),
        "optimizeOsbMs": round(optimize_ms, 1),
        "exportOsbMs": round(export_ms, 1),
        "videoExportMs": round(video_ms, 1),
        "videoFrames": max(1, round(video_duration * VIDEO_FPS)),
        "videoSeconds": round(video_duration, 3),
        "io": io,
    }

    if os.environ.get("OSBTK_BENCH_OPTIMIZE") == "1":
        result["optimization"] = optimization_profiles(osb)
    print("BENCH " + json.dumps(result, separators=(",", ":")))


if __name__ == "__main__":
    main()
