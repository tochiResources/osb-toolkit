"""Live generator scene operations and file-backed mapset/project queries.

Run from the repository root:
    python examples/python/runtime/generator_scene_and_files.py
"""

from __future__ import annotations

import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parents[1]))

from helpers import OSU, attempt, create_temp_root, remove_tree, write_text

from osbtk import Generator, StoryboardOptions, create_storyboard

from osbtk.client.options import (
    FftFrequencyOptions,
    GeneratorContextOptions,
    LayerHandleOptions,
    PathOptions,
)

from osbtk.models import OsbLayer


def main() -> None:
    root = create_temp_root("runtime-generator")
    write_text(root / "map.osu", OSU)
    project_file = root / "project.txt"
    write_text(project_file, "project metadata")

    def run_example(sb: Generator) -> None:
        generator = sb

        generator.configure_context(
            GeneratorContextOptions(
                projectPath=str(root),
                mapsetPath=str(root),
                storyboardFolder="sb",
            )
        )

        generated = generator.generate()
        layer_handle = generator.get_layer("Foreground").handle
        group_handle = generator.create_group(layer_handle).handle

        created_layer = generator.get_layer(
            LayerHandleOptions(name="Lyrics", osbLayer=OsbLayer.OVERLAY)
        ).handle

        got_layer = generator.get_layer(created_layer).handle
        osb_path = root / "import.osb"

        write_text(
            osb_path, '[Events]\nSprite,Foreground,Centre,"sb/dot.png",320,240\n F,0,0,100,0,1\n'
        )

        # Import an existing `.osb` into the storyboard being built.
        imported = generator.import_osb(str(osb_path))
        storyboard = generator.storyboard()
        sprite_count = generator.sprite_count()

        # Audio helpers: the track length and its spectrum.
        audio_duration = generator.audio_duration()

        generator_fft_frequency = generator.get_fft_frequency(
            FftFrequencyOptions(customFrequency=1000)
        )

        # Mapset and project files: read text files and load bitmaps relative to each folder.
        mapset = attempt(
            "Generator.loadMapset",
            lambda: generator.load_mapset(PathOptions(path=str(root))),
        )

        mapset_file = attempt(
            "Generator.readMapsetFile",
            lambda: generator.read_mapset_file(PathOptions(path="map.osu")),
        )

        mapset_bitmap = attempt(
            "Generator.getMapsetBitmap",
            lambda: generator.get_mapset_bitmap(PathOptions(path="bg.png")),
        )

        project_bitmap = attempt(
            "Generator.getProjectBitmap",
            lambda: generator.get_project_bitmap(PathOptions(path=str(project_file))),
        )

        any_bitmap = attempt(
            "Generator.getBitmap",
            lambda: generator.get_bitmap(PathOptions(path=str(project_file))),
        )

        print(
            {
                "generated": len(generated.layers),
                "groupHandle": group_handle,
                "layerHandle": layer_handle,
                "createdLayer": created_layer,
                "gotLayer": got_layer,
                "imported": imported,
                "storyboard": len(storyboard.layers),
                "spriteCount": sprite_count,
                "audioDuration": audio_duration,
                "generatorFftFrequency": generator_fft_frequency,
                "mapset": mapset,
                "mapsetFile": mapset_file,
                "mapsetBitmap": mapset_bitmap,
                "projectBitmap": project_bitmap,
                "anyBitmap": any_bitmap,
            }
        )

    try:
        create_storyboard(StoryboardOptions(width=640, height=480), run_example)
    finally:
        remove_tree(root)


if __name__ == "__main__":
    main()
