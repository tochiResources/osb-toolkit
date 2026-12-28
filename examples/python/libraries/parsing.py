"""Parsing library: `.osu` and `.osb` parsing.

`.osu` export and `.osz` archives live on IO; curve simplification on Curve.

Run from the repository root:
    python examples/python/libraries/parsing.py
"""

from __future__ import annotations

import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parents[1]))

from helpers import (
    OSB,
    OSU,
    attempt,
    create_temp_root,
    remove_tree,
    write_text,
)

from osbtk import client
from osbtk.models import Vector2


def main() -> None:
    root = create_temp_root("libraries-parsing")
    osu_path = root / "map.osu"
    write_text(osu_path, OSU)
    osz_path = root / "map.osz"
    osz_dir = root / "osz"
    osz_dir.mkdir(parents=True, exist_ok=True)

    try:
        # Parse `.osu` and `.osb` text into objects.
        beatmap = client.parsing.parse_osu(OSU)
        parsed_osb = client.parsing.parse_osb(OSB)

        simplified = client.curve.simplify(
            [Vector2(x=0, y=0), Vector2(x=1, y=0.05), Vector2(x=2, y=0)], 0.1
        )

        # Write the beatmap back as `.osu` text.
        exported_osu = client.io.export_osu(beatmap)
        # Archives pack and unpack mapset files.
        export_archive = attempt(
            "IO.exportOsz", lambda: client.io.export_osz(str(osz_path), [str(osu_path)])
        )

        import_archive = attempt(
            "IO.importOsz", lambda: client.io.import_osz(str(osz_path), str(osz_dir))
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
