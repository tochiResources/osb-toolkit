"""2D scene value library: nodes, sprites, lines, triangles, meshes and baking.

Run from the repository root:
    python examples/python/libraries/scene2d.py
"""

from __future__ import annotations

import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parents[1]))

import helpers  # noqa: F401  (adds packages/python to sys.path)
from helpers import as_model

from osbtk import Generator

from osbtk.client import (
    Object2d,
    Scene2d as Scene2dClient,
)

from osbtk.client.options import Node2dCreateOptions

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
        # A 2D scene is a tree of nodes; each passes its transform on to its children.
        root = scene_client.create_node(Node2dCreateOptions(layer=OsbLayer.FOREGROUND, name="root"))
        sprite = scene_client.get_layer2d("main").create_sprite("sb/dot.png", OsbOrigin.CENTRE)

        line = scene_client.get_layer2d("main").create_line(
            "sb/line.png", [100, 100], OsbOrigin.CENTRELEFT
        )

        triangle = scene_client.get_layer2d("main").create_triangle(
            "sb/tri.png", [100, 100], OsbOrigin.TOPLEFT
        )

        mesh = scene_client.get_layer2d("main").create_mesh(
            "sb/mesh.png", OsbOrigin.TOPLEFT, bitmapSize=[100, 100]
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

        # Bake the scene into storyboard sprites.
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
