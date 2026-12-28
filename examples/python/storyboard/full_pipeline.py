"""Full storyboard pipeline: recreates the "Angelic layer (Kurubukko Remix)"
storyboard by [tochiii](https://osu.ppy.sh/users/3664366) for
https://osu.ppy.sh/beatmapsets/2301567 using only the Python SDK, then
diagnoses it, optimizes/exports the `.osb`, parses the result and writes it
through the host filesystem.

Run from the repository root:
    python examples/python/storyboard/full_pipeline.py
"""

from __future__ import annotations

import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parents[1]))

from helpers import create_temp_root, remove_tree
from storyboard.angelic import build_angelic_layer

from osbtk import client
from osbtk.client.options import OptimizeStoryboardOptions
from osbtk.models import ExportSettings, OptimizeOptions


def main() -> None:
    storyboard = build_angelic_layer()
    report = client.diagnostics.diagnose_storyboard(storyboard)

    exported = client.optimize.optimize_storyboard(
        OptimizeStoryboardOptions(
            storyboard=storyboard,
            options=OptimizeOptions(),
            exportSettings=ExportSettings(useFloatForTime=False, numberPrecision=4),
        )
    )

    parsed = client.parsing.parse_osb(exported.osb)

    root_dir = create_temp_root("full-pipeline")

    try:
        output_path = root_dir / "2301567.osb"
        output_path.write_text(exported.osb, encoding="utf-8", newline="")
        bytes_written = output_path.stat().st_size

        print(
            {
                "layers": len(storyboard.layers),
                "sprites": sum(len(layer.sprites) for layer in storyboard.layers),
                "parsedSprites": parsed.sprite_count,
                "diagnostics": {
                    "errors": report.error_count,
                    "warnings": report.warning_count,
                },
                "commandsBefore": exported.stats.commands_before,
                "commandsAfter": exported.stats.commands_after,
                "bytes": bytes_written,
            }
        )
    finally:
        remove_tree(root_dir)


if __name__ == "__main__":
    main()
