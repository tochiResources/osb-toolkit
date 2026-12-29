"""Diagnostics library: `.osu`, `.osb`, beatmap and storyboard-model reports.

Run from the repository root:
    python examples/python/libraries/diagnostics.py
"""

from __future__ import annotations

import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parents[1]))

from helpers import OSB, OSU

from osbtk import client

from osbtk.client.options import (
    DiagnoseBeatmapOptions,
    DiagnoseStoryboardOptions,
    TextRequestOptions,
)

from osbtk.models import Storyboard


def summarize(report: object) -> dict[str, object]:
    return {
        "errors": report.error_count,
        "warnings": report.warning_count,
        "diagnostics": len(report.diagnostics),
    }


def main() -> None:
    beatmap = client.parsing.parse_osu(TextRequestOptions(text=OSU))

    # Diagnostics check text or parsed objects and return warnings and errors, such as missing files
    # or commands that never show.
    results = {
        "osu": summarize(client.diagnostics.diagnose_osu(TextRequestOptions(text=OSU))),
        "osb": summarize(client.diagnostics.diagnose_osb(TextRequestOptions(text=OSB))),
        "beatmap": summarize(
            client.diagnostics.diagnose_beatmap(DiagnoseBeatmapOptions(beatmap=beatmap))
        ),
        "storyboard": summarize(
            client.diagnostics.diagnose_storyboard(
                DiagnoseStoryboardOptions(storyboard=Storyboard(layers=[]))
            )
        ),
    }

    print(results)


if __name__ == "__main__":
    main()
