"""2D scene value library: nodes, sprites, lines, triangles, meshes and baking.

Run from the repository root:
    python examples/python/libraries/scene2d.py
"""

from __future__ import annotations

import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parents[1]))

import shared.helpers  # noqa: F401  (adds bindings/python to sys.path)

from osbtk import Generator, client
from osbtk.client.options import (
    GeneratorSpriteCreateOptions,
    Line2dCreateOptions,
    Mesh2dCreateOptions,
    Scene2dAddChildOptions,
    Scene2dCreateNodeOptions,
    Scene2dGenerateOptions,
    Scene2dTimeRangeOptions,
    Triangle2dCreateOptions,
)
from osbtk.models import Scene2d, OsbLayer, OsbOrigin, SceneKind


def main() -> None:
    root = client.scene2d.create_node(
        Scene2dCreateNodeOptions(
            layer=OsbLayer.FOREGROUND,
            name="root",
        )
    )
    with Generator() as generator:
        sprite = generator.create_sprite(
            GeneratorSpriteCreateOptions(
                dimension=SceneKind.SCENE2D,
                texturePath="sb/dot.png",
                origin=OsbOrigin.CENTRE,
            )
        ).node2d
    camera = client.scene2d.create_camera()
    line = client.line2d.create(
        Line2dCreateOptions(
            texturePath="sb/line.png",
            origin=OsbOrigin.CENTRELEFT,
            bitmapSize=[100, 100],
        )
    )
    triangle = client.triangle2d.create(
        Triangle2dCreateOptions(
            texturePath="sb/tri.png",
            origin=OsbOrigin.TOPLEFT,
            bitmapSize=[100, 100],
        )
    )
    mesh = client.mesh2d.create(
        Mesh2dCreateOptions(
            texturePath="sb/mesh.png",
            origin=OsbOrigin.TOPLEFT,
            bitmapSize=[100, 100],
        )
    )
    with_sprite = client.scene2d.add_child(
        Scene2dAddChildOptions(
            child=sprite,
            scene=Scene2d(root=root),
        )
    )
    with_line = client.scene2d.add_child(
        Scene2dAddChildOptions(child=line, scene=with_sprite)
    )
    baked = client.scene2d.generate(Scene2dGenerateOptions(input=with_line))
    time_range = client.scene2d.time_range(
        Scene2dTimeRangeOptions(scene=with_line)
    )

    print(
        {
            "created": {
                "camera": camera is not None,
                "triangle": triangle.triangle is not None,
                "mesh": mesh.mesh is not None,
            },
            "layers": len(baked.layers),
            "range": time_range,
        }
    )


if __name__ == "__main__":
    main()
