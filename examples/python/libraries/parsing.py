"""Parsing library: inline/file parsing, simplification, `.osu` export and `.osz` archives.

Run from the repository root:
    python examples/python/libraries/parsing.py
"""

from __future__ import annotations

import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parents[1]))

from shared.helpers import (
    OSB,
    OSU,
    attempt,
    create_temp_root,
    remove_tree,
    write_text,
)

from osbtk import client
from osbtk.client.options import (
    ExportOsuOptions,
    OszExportOptions,
    OszImportOptions,
    PathOptions,
    SimplifyOptions,
    TextRequestOptions,
)
from osbtk.models import Vector2


def main() -> None:
    root = create_temp_root("libraries-parsing")
    osu_path = root / "map.osu"
    write_text(osu_path, OSU)
    osz_path = root / "map.osz"
    osz_dir = root / "osz"
    osz_dir.mkdir(parents=True, exist_ok=True)

    try:
        beatmap = client.parsing.parse_osu(TextRequestOptions(text=OSU))
        parsed_file = attempt(
            "Parsing.parseOsuFile",
            lambda: client.parsing.parse_osu_file(PathOptions(path=str(osu_path))),
        )
        parsed_osb = client.parsing.parse_osb(TextRequestOptions(text=OSB))
        simplified = client.parsing.simplify(
            SimplifyOptions(
                points=[
                    Vector2(x=0, y=0),
                    Vector2(x=1, y=0.05),
                    Vector2(x=2, y=0),
                ],
                tolerance=0.1,
            )
        )
        exported_osu = client.parsing.export_osu(ExportOsuOptions(beatmap=beatmap))
        export_archive = attempt(
            "Parsing.exportOsz",
            lambda: client.parsing.export_osz(
                OszExportOptions(output=str(osz_path), files=[str(osu_path)])
            ),
        )
        import_archive = attempt(
            "Parsing.importOsz",
            lambda: client.parsing.import_osz(
                OszImportOptions(path=str(osz_path), outputDir=str(osz_dir))
            ),
        )

        def archive_summary(result: object) -> object:
            if isinstance(result, dict):
                return result
            return {
                "files": result.files,
                "hasOsb": result.osb_text is not None,
                "hasOsu": result.osu_text is not None,
            }

        print(
            {
                "audio": beatmap.audio_filename,
                "parsedFile": (
                    parsed_file["unavailable"]
                    if isinstance(parsed_file, dict)
                    else parsed_file.title
                ),
                "parsedOsb": parsed_osb.sprite_count,
                "simplified": len(simplified.points),
                "exportedOsu": len(exported_osu.text),
                "importArchive": archive_summary(import_archive),
                "exportArchive": archive_summary(export_archive),
            }
        )
    finally:
        remove_tree(root)


if __name__ == "__main__":
    main()
