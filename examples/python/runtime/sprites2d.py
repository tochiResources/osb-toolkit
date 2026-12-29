"""2D sprites and scene leaves: sprite, triangle, line, mesh, node and object.

Run from the repository root:
    python examples/python/runtime/sprites2d.py
"""

from __future__ import annotations

import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parents[1]))

import helpers  # noqa: F401  (adds packages/python to sys.path)
from helpers import as_model

from osbtk.client import (
    Object2d,
    Scene2d as Scene2dClient,
)

from osbtk.client.options import (
    Node2dCreateOptions,
    Object2dStateOptions,
)

from osbtk.models import (
    Node2d,
    Object2d as Object2dModel,
    OsbLayer,
    OsbOrigin,
)


def main() -> None:
    with Scene2dClient() as scene_client:
        # Every 2D object is created on a 2D layer and baked into storyboard sprites.
        sprite2d = scene_client.get_layer2d("main").create_sprite("sb/dot.png", OsbOrigin.CENTRE)

        # Triangles, lines and meshes are drawn with stretched sprites.
        triangle2d = scene_client.get_layer2d("main").create_triangle(
            "sb/tri.png", [100, 100], OsbOrigin.TOPLEFT
        )

        line2d = scene_client.get_layer2d("main").create_line(
            "sb/line.png", [100, 100], OsbOrigin.CENTRELEFT
        )

        mesh2d = scene_client.get_layer2d("main").create_mesh(
            "sb/mesh.png", OsbOrigin.TOPLEFT, bitmapSize=[100, 100]
        )

        # Nodes group objects and pass their transform on to their children.
        node2d = scene_client.create_node(
            Node2dCreateOptions(layer=OsbLayer.FOREGROUND, name="root")
        )

        sprite_model = as_model(Node2d, sprite2d.value)
        triangle_model = as_model(Node2d, triangle2d.value)
        line_model = as_model(Node2d, line2d.value)
        mesh_model = as_model(Node2d, mesh2d.value)

        with Object2d(as_model(Object2dModel, node2d.value)) as root:
            with_child = root.add_child(sprite_model)
            node2d_range = with_child.time_range()
            object2d_state = with_child.state_at(Object2dStateOptions(time=0))

        print(
            {
                "created": {
                    "sprite": sprite_model.sprite is not None,
                    "triangle": triangle_model.triangle is not None,
                    "line": line_model.line is not None,
                    "mesh": mesh_model.mesh is not None,
                },
                "node2dRange": node2d_range,
                "object2dState": object2d_state,
            }
        )


if __name__ == "__main__":
    main()
