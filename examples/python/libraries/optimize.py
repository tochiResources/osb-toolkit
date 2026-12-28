"""Optimize library: storyboard/beatmap optimization, export and live-model export.

Run from the repository root:
    python examples/python/libraries/optimize.py
"""

from __future__ import annotations

import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parents[1]))

from helpers import OSB, OSU

from osbtk import client

from osbtk.models import (
    ExportSettings,
    OptimizeOptions,
    Storyboard,
)


def main() -> None:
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

    # Each flag turns on one optimization pass; the rest stay off for this example.
    optimized_osb = client.optimize.optimize_osb(OSB, optimize_options)
    optimized_osu = client.optimize.optimize_osu(OSU)
    # Plain export (no optimization) lives on IO.
    exported_osb = client.io.export_osb(OSB, exportSettings=ExportSettings(numberPrecision=3))

    exported_storyboard = client.io.export_storyboard(
        Storyboard(layers=[]), exportSettings=ExportSettings(useFloatForMove=True)
    )

    # `optimizeStoryboard` optimizes a storyboard object and writes it as `.osb` text.
    optimized_storyboard = client.optimize.optimize_storyboard(
        Storyboard(layers=[]),
        optimize_options,
        exportSettings=ExportSettings(numberPrecision=3),
    )

    print(
        {
            "osb": len(optimized_osb.osb),
            "osu": len(optimized_osu.text),
            "exportedOsb": len(exported_osb),
            "exportedStoryboard": len(exported_storyboard),
            "optimizedStoryboard": len(optimized_storyboard.osb),
        }
    )


if __name__ == "__main__":
    main()
