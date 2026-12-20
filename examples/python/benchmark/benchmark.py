"""Benchmark: per-call transport cost and four storyboard-sized native operations.

Times `Engine.version` (the smallest call: what crossing into the native
library and decoding the result costs) and `Parsing.parseOsb`,
`Diagnostics.diagnoseOsb`, `Optimize.optimizeOsb` and the export (the parsed
`Storyboard` model back to `.osb` text with `IO.exportStoryboard`, then written
to a file) on one storyboard: the
`.osb` file at OSBTK_BENCH_OSB, or a generated one of OSBTK_BENCH_SPRITES
sprites (default 4,000) with OSBTK_BENCH_COMMANDS commands each (default 24).
OSBTK_BENCH_RUNS (default 7), OSBTK_BENCH_WARMUPS (default 1) and
OSBTK_BENCH_VERSION_CALLS (default 10,000) set the timing. Prints one
`BENCH {json}` line; `yarn bench` runs every SDK's benchmark over several
scenarios and tabulates them.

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

import shared.helpers  # noqa: F401  (adds packages/python to sys.path)

from osbtk import client
from osbtk.client.options import TextRequestOptions
from osbtk.models import OptimizeOptions


def setting(name: str, fallback: int) -> int:
    value = os.environ.get(name, "")
    return int(value) if value else fallback


RUNS = setting("OSBTK_BENCH_RUNS", 7)
WARMUPS = setting("OSBTK_BENCH_WARMUPS", 1)
VERSION_CALLS = setting("OSBTK_BENCH_VERSION_CALLS", 10000)


def storyboard() -> str:
    """The OSBTK_BENCH_OSB file, or the generated storyboard every SDK's benchmark builds the same way."""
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

    # The export starts from the parsed model, the way a script that builds or
    # edits a storyboard ends: model -> .osb text -> file.
    model = client.parsing.parse_storyboard(osb)
    export_path = os.path.join(tempfile.gettempdir(), f"osbtk-bench-{os.getpid()}.osb")

    def export() -> None:
        client.io.write_string(export_path, client.io.export_storyboard(model))

    export_ms = median(export)
    if os.path.exists(export_path):
        os.remove(export_path)

    result = {
        "sdk": "python",
        "versionUs": round(version_ms * 1000 / VERSION_CALLS, 2),
        "parseOsbMs": round(parse_ms, 1),
        "diagnoseOsbMs": round(diagnose_ms, 1),
        "optimizeOsbMs": round(optimize_ms, 1),
        "exportOsbMs": round(export_ms, 1),
    }
    print("BENCH " + json.dumps(result, separators=(",", ":")))


if __name__ == "__main__":
    main()
