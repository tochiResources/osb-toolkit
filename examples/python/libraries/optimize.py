"""Optimize library: storyboard/beatmap optimization, export and live-model export.

Run from the repository root:
    python examples/python/libraries/optimize.py
"""

from __future__ import annotations

import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parents[1]))

from shared.helpers import OSB, OSU

from osbtk import osb
from osbtk.client.options import (
    ExportOsbOptions,
    ExportStoryboardOptions,
    OptimizeOptions,
    OptimizeOsuOptions,
    OptimizeStoryboardOptions,
)
from osbtk.models import (
    ExportSettingsInput,
    OptimizeOptionsInput,
    Storyboard,
)


def main() -> None:
    optimize_options = OptimizeOptionsInput(
        deduplicate=True,
        remove_redundant=False,
        merge_adjacent=False,
        split_threshold=None,
        flatten_loops=False,
        flatten_triggers=False,
        deduplicate_sprites=False,
        sort_sprites=False,
    )
    optimized_osb = osb.optimize.optimize_osb(
        OptimizeOptions(text=OSB, options=optimize_options)
    )
    optimized_osu = osb.optimize.optimize_osu(OptimizeOsuOptions(text=OSU))
    exported_osb = osb.optimize.export_osb(
        ExportOsbOptions(
            text=OSB,
            exportSettings=ExportSettingsInput(numberPrecision=3),
        )
    )
    exported_storyboard = osb.optimize.export_storyboard(
        ExportStoryboardOptions(
            storyboard=Storyboard(layers=[]),
            exportSettings=ExportSettingsInput(useFloatForMove=True),
        )
    )
    optimized_storyboard = osb.optimize.optimize_storyboard(
        OptimizeStoryboardOptions(
            storyboard=Storyboard(layers=[]),
            options=optimize_options,
            exportSettings=ExportSettingsInput(numberPrecision=3),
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
