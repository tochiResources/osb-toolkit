"""3D scene value library: nodes, sprites, lines, triangles, meshes and baking.

Run from the repository root:
    python examples/python/libraries/scene3d.py
"""

from __future__ import annotations

import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parents[1]))

import shared.helpers  # noqa: F401  (adds packages/python to sys.path)
from shared.helpers import as_model

from osbtk import Generator
from osbtk.client import Object3d, Scene3d as Scene3dClient
from osbtk.client.options import (
    Line3dCreateOptions,
    Mesh3dCreateOptions,
    Node3dCreateOptions,
    Sprite3dCreateOptions,
    Triangle3dCreateOptions,
)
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
        node = scene_client.create_node(
            Node3dCreateOptions(layer=OsbLayer.FOREGROUND, name="root3d")
        )
        sprite = scene_client.create_sprite(
            Sprite3dCreateOptions(texturePath="sb/dot3d.png", origin=4)
        )
        line = scene_client.create_line(
            Line3dCreateOptions(texturePath="sb/line3d.png")
        )
        triangle = scene_client.create_triangle(
            Triangle3dCreateOptions(texturePath="sb/tri3d.png")
        )
        mesh = scene_client.create_mesh(Mesh3dCreateOptions(name="mesh3d"))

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
        baked = generator.generate_scene(Scene(scene3d=scene))

    print(
        {
            "sprites": sum(len(layer.sprites) for layer in baked.layers),
            "range": time_range,
        }
    )


if __name__ == "__main__":
    main()
