"""3D scene value library: nodes, sprites, lines, triangles, meshes and baking.

Run from the repository root:
    python examples/python/libraries/scene3d.py
"""

from __future__ import annotations

import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parents[1]))

import helpers  # noqa: F401  (adds packages/python to sys.path)
from helpers import as_model

from osbtk import Generator

from osbtk.client import (
    Object3d,
    Scene3d as Scene3dClient,
)

from osbtk.client.options import Node3dCreateOptions

from osbtk.models import (
    BakeOptions,
    Node3d,
    Object3d as Object3dModel,
    OsbLayer,
    Scene,
    Scene3d as Scene3dModel,
)


def main() -> None:
    with Generator() as generator, Scene3dClient() as scene_client:
        # A 3D scene is a tree of nodes; each passes its transform on to its children.
        node = scene_client.create_node(
            Node3dCreateOptions(layer=OsbLayer.FOREGROUND, name="root3d")
        )

        # Leaves come from one of the scene's 3D layers and are projected through the camera when
        # baked.
        sprite = scene_client.get_layer3d("main").create_sprite("sb/dot3d.png", 4)
        line = scene_client.get_layer3d("main").create_line("sb/line3d.png")
        triangle = scene_client.get_layer3d("main").create_triangle("sb/tri3d.png")
        mesh = scene_client.get_layer3d("main").create_mesh("mesh3d")

        node_model = as_model(Node3d, node.value)

        with Object3d(Object3dModel(index=0, children=[node_model])) as root_object:
            with_children = (
                root_object.add_child(as_model(Node3d, sprite.value))
                .add_child(as_model(Node3d, line.value))
                .add_child(as_model(Node3d, triangle.value))
                .add_child(as_model(Node3d, mesh.value))
            )

            nodes = as_model(Object3dModel, with_children.value).children
        scene = Scene3dModel(
            nodes=nodes,
            options=BakeOptions(endTime=100),
        )

        with Scene3dClient(scene) as bound:
            time_range = bound.time_range()

        # Bake the scene into storyboard sprites.
        baked = generator.generate_scene(Scene(scene3d=scene))

    print(
        {
            "sprites": sum(len(layer.sprites) for layer in baked.layers),
            "range": time_range,
        }
    )


if __name__ == "__main__":
    main()
