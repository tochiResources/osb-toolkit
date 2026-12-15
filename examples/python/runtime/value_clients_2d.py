"""2D scene value clients: sprite, triangle, line, mesh, node and object.

Run from the repository root:
    python examples/python/runtime/value_clients_2d.py
"""

from __future__ import annotations

import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parents[1]))

from shared.helpers import STATELESS

from osbtk.api.line2d_api import Line2dAPI
from osbtk.api.mesh2d_api import Mesh2dAPI
from osbtk.api.node2d_api import Node2dAPI
from osbtk.api.object2d_api import Object2dAPI
from osbtk.api.sprite2d_api import Sprite2dAPI
from osbtk.api.triangle2d_api import Triangle2dAPI
from osbtk.client import (
    Line2d,
    Mesh2d,
    Node2d,
    Object2d,
    Sprite2d,
    Triangle2d,
)
from osbtk.client.options import (
    Line2dCreateOptions,
    Mesh2dCreateOptions,
    Node2dAddChildOptions,
    Node2dCreateOptions,
    Node2dTimeRangeOptions,
    Object2dStateOptions,
    Scene2dCreateSpriteOptions,
    Triangle2dCreateOptions,
)
from osbtk.models import OsbLayer, OsbOrigin


def main() -> None:
    sprite2d = Sprite2d(Sprite2dAPI(STATELESS)).create(
        Scene2dCreateSpriteOptions(
            texturePath="sb/dot.png",
            origin=OsbOrigin.CENTRE,
        )
    )
    triangle2d = Triangle2d(Triangle2dAPI(STATELESS)).create(
        Triangle2dCreateOptions(
            texturePath="sb/tri.png",
            origin=OsbOrigin.TOPLEFT,
            bitmapSize=[100, 100],
        )
    )
    line2d = Line2d(Line2dAPI(STATELESS)).create(
        Line2dCreateOptions(
            texturePath="sb/line.png",
            origin=OsbOrigin.CENTRELEFT,
            bitmapSize=[100, 100],
        )
    )
    mesh2d = Mesh2d(Mesh2dAPI(STATELESS)).create(
        Mesh2dCreateOptions(
            texturePath="sb/mesh.png",
            origin=OsbOrigin.TOPLEFT,
            bitmapSize=[100, 100],
        )
    )

    node2d_client = Node2d(Node2dAPI(STATELESS))
    node2d = node2d_client.create(
        Node2dCreateOptions(layer=OsbLayer.FOREGROUND, name="root")
    )
    node2d_with_child = node2d_client.add_child(
        Node2dAddChildOptions(child=sprite2d, node=node2d)
    )
    node2d_range = node2d_client.time_range(
        Node2dTimeRangeOptions(node=node2d_with_child)
    )
    object2d = Object2d(Object2dAPI(STATELESS))
    object2d_with_child = object2d.add_child(
        Node2dAddChildOptions(child=sprite2d, node=node2d)
    )
    object2d_state = object2d.state_at(
        Object2dStateOptions(node=object2d_with_child, time=0)
    )

    print(
        {
            "created": {
                "sprite": sprite2d.sprite is not None,
                "triangle": triangle2d.triangle is not None,
                "line": line2d.line is not None,
                "mesh": mesh2d.mesh is not None,
            },
            "node2dRange": node2d_range,
            "object2dState": object2d_state,
        }
    )


if __name__ == "__main__":
    main()
