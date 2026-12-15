"""Live generator scene operations and file-backed mapset/project queries.

Run from the repository root:
    python examples/python/runtime/generator_scene_and_files.py
"""

from __future__ import annotations

import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parents[1]))

from shared.helpers import OSU, attempt, create_temp_root, remove_tree, write_text

from osbtk import Runtime, StoryboardOptions, create_storyboard
from osbtk.client.options import (
    FftFrequencyOptions,
    GeneratorContextOptions,
    GeneratorGroupOptions,
    LayerHandleOptions,
    PathOptions,
    TextOptions,
)
from osbtk.models import LayerHandle, OsbLayer


def main() -> None:
    root = create_temp_root("runtime-generator")
    write_text(root / "map.osu", OSU)
    project_file = root / "project.txt"
    write_text(project_file, "project metadata")

    def author(runtime: Runtime) -> None:
        generator = runtime.generator
        generator.configure_context(
            GeneratorContextOptions(
                projectPath=str(root),
                mapsetPath=str(root),
                storyboardFolder="sb",
            )
        )
        generated = generator.generate()
        layer_handle = generator.layer_handle("Foreground")
        group_handle = generator.create_group(
            GeneratorGroupOptions(parent=LayerHandle(layer=layer_handle))
        )
        created_layer = generator.create_layer(
            LayerHandleOptions(name="Lyrics", osbLayer=OsbLayer.OVERLAY)
        )
        got_layer = generator.get_layer(LayerHandleOptions(name="Lyrics"))
        imported = generator.import_osb(
            TextOptions(
                text='[Events]\nSprite,Foreground,Centre,"sb/dot.png",320,240\n F,0,0,100,0,1\n'
            )
        )
        storyboard = generator.storyboard()
        sprite_count = generator.sprite_count()
        audio_duration = generator.audio_duration()
        generator_fft_frequency = generator.get_fft_frequency(
            FftFrequencyOptions(customFrequency=1000)
        )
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
            lambda: generator.get_project_bitmap(
                PathOptions(path=str(project_file))
            ),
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
        create_storyboard(
            StoryboardOptions(width=640, height=480), author
        )
    finally:
        remove_tree(root)


if __name__ == "__main__":
    main()
