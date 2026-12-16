"""Optimize library: storyboard/beatmap optimization, export and live-model export.

Run from the repository root:
    python examples/python/libraries/optimize.py
"""

from __future__ import annotations

import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parents[1]))

from shared.helpers import OSB, OSU

from osbtk import client
from osbtk.client.options import (
    ExportOsbOptions,
    ExportStoryboardOptions,
    OptimizeOsuOptions,
    OptimizeRequestOptions,
    OptimizeStoryboardOptions,
)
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
    optimized_osb = client.optimize.optimize_osb(
        OptimizeRequestOptions(text=OSB, options=optimize_options)
    )
    optimized_osu = client.optimize.optimize_osu(OptimizeOsuOptions(text=OSU))
    exported_osb = client.optimize.export_osb(
        ExportOsbOptions(
            text=OSB,
            exportSettings=ExportSettings(numberPrecision=3),
        )
    )
    exported_storyboard = client.optimize.export_storyboard(
        ExportStoryboardOptions(
            storyboard=Storyboard(layers=[]),
            exportSettings=ExportSettings(useFloatForMove=True),
        )
    )
    optimized_storyboard = client.optimize.optimize_storyboard(
        OptimizeStoryboardOptions(
            storyboard=Storyboard(layers=[]),
            options=optimize_options,
            exportSettings=ExportSettings(numberPrecision=3),
        )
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
