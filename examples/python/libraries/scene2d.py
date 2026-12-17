"""2D scene value library: nodes, sprites, lines, triangles, meshes and baking.

Run from the repository root:
    python examples/python/libraries/scene2d.py
"""

from __future__ import annotations

import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parents[1]))

import shared.helpers  # noqa: F401  (adds packages/python to sys.path)
from shared.helpers import as_model

from osbtk import Generator
from osbtk.client import Object2d, Scene2d as Scene2dClient
from osbtk.client.options import (
    Line2dCreateOptions,
    Mesh2dCreateOptions,
    Node2dCreateOptions,
    Sprite2dCreateOptions,
    Triangle2dCreateOptions,
)
from osbtk.models import (
    Node2d,
    Object2d as Object2dModel,
    OsbLayer,
    OsbOrigin,
    Scene,
    Scene2d as Scene2dModel,
)


def main() -> None:
    with Generator() as generator, Scene2dClient() as scene_client:
        root = scene_client.create_node(
            Node2dCreateOptions(layer=OsbLayer.FOREGROUND, name="root")
        )
        sprite = scene_client.create_sprite(
            Sprite2dCreateOptions(texturePath="sb/dot.png", origin=OsbOrigin.CENTRE)
        )
        line = scene_client.create_line(
            Line2dCreateOptions(
                texturePath="sb/line.png",
                origin=OsbOrigin.CENTRELEFT,
                bitmapSize=[100, 100],
            )
        )
        triangle = scene_client.create_triangle(
            Triangle2dCreateOptions(
                texturePath="sb/tri.png",
                origin=OsbOrigin.TOPLEFT,
                bitmapSize=[100, 100],
            )
        )
        mesh = scene_client.create_mesh(
            Mesh2dCreateOptions(
                texturePath="sb/mesh.png",
                origin=OsbOrigin.TOPLEFT,
                bitmapSize=[100, 100],
            )
        )

        sprite_model = as_model(Node2d, sprite.value)
        line_model = as_model(Node2d, line.value)
        triangle_model = as_model(Node2d, triangle.value)
        mesh_model = as_model(Node2d, mesh.value)
        with Object2d(as_model(Object2dModel, root.value)) as root_object:
            with_children = (
                root_object.add_child(sprite_model)
                .add_child(line_model)
                .add_child(triangle_model)
                .add_child(mesh_model)
            )
            root_model = as_model(Node2d, with_children.value)
        scene = Scene2dModel(root=root_model)
        with Scene2dClient(scene) as bound:
            time_range = bound.time_range()
        baked = generator.generate_scene(Scene(scene2d=scene))

        print(
            {
                "created": {
                    "triangle": triangle_model.triangle is not None,
                    "mesh": mesh_model.mesh is not None,
                },
                "layers": len(baked.layers),
                "range": time_range,
            }
        )


if __name__ == "__main__":
    main()
