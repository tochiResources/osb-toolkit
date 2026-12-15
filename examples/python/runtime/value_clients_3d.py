"""3D scene value clients: sprite, triangle, line, mesh, node and object.

Run from the repository root:
    python examples/python/runtime/value_clients_3d.py
"""

from __future__ import annotations

import json
import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parents[1]))

from shared.helpers import STATELESS, attempt

from osbtk.api.generator_api import GeneratorAPI
from osbtk.api.line3d_api import Line3dAPI
from osbtk.api.mesh3d_api import Mesh3dAPI
from osbtk.api.node3d_api import Node3dAPI
from osbtk.api.object3d_api import Object3dAPI
from osbtk.api.triangle3d_api import Triangle3dAPI
from osbtk.client import (
    OsbGenerator as GeneratorClient,
    Line3d,
    Mesh3d,
    Node3d,
    Object3d,
    Triangle3d,
)
from osbtk.client.options import (
    GeneratorSpriteCreateOptions,
    Line3dCreateOptions,
    Line3dExCreateOptions,
    Mesh3dCreateOptions,
    Node3dAddChildOptions,
    Node3dCreateOptions,
    Node3dTimeRangeOptions,
    Object3dRotationFlipOptions,
    Object3dStateOptions,
    ParseBytesOptions,
    ParseObjOptions,
    Triangle3dCreateOptions,
)
from osbtk.models import OsbLayer, SceneKind


def main() -> None:
    generator = GeneratorClient(GeneratorAPI(STATELESS))
    sprite3d = generator.create_sprite(
        GeneratorSpriteCreateOptions(
            dimension=SceneKind.SCENE3D,
            texturePath="sb/3d.png",
            origin3d=4,
        )
    ).node3d
    triangle3d = Triangle3d(Triangle3dAPI(STATELESS)).create(
        Triangle3dCreateOptions(
            texturePath="sb/tri3d.png",
        )
    )
    line3d = Line3d(Line3dAPI(STATELESS))
    line3d_node = line3d.create(Line3dCreateOptions(texturePath="sb/body3d.png"))
    line3d_ex = line3d.create_ex(
        Line3dExCreateOptions(
            texturePath="sb/body3d.png",
            edgeSprite="sb/edge.png",
            capSprite="sb/cap.png",
            startThickness=1,
            endThickness=3,
            orientedCaps=True,
        )
    )
    mesh3d = Mesh3d(Mesh3dAPI(STATELESS)).create(Mesh3dCreateOptions(name="mesh"))

    node3d_client = Node3d(Node3dAPI(STATELESS))
    node3d = node3d_client.create(
        Node3dCreateOptions(name="root3d", layer=OsbLayer.FOREGROUND)
    )
    node3d_with_child = node3d_client.add_child(
        Node3dAddChildOptions(child=sprite3d, node=node3d)
    )
    node3d_range = node3d_client.time_range(
        Node3dTimeRangeOptions(node=node3d_with_child)
    )
    object3d = Object3d(Object3dAPI(STATELESS))
    object3d_with_child = object3d.add_child(
        Node3dAddChildOptions(child=sprite3d, node=node3d)
    )
    object3d_state = object3d.state_at(
        Object3dStateOptions(node=object3d_with_child, time=0)
    )
    flipped = object3d.rotation_flip(
        Object3dRotationFlipOptions(state=object3d_state, flip=True)
    )
    parsed_obj = object3d.parse_obj(
        ParseObjOptions(text="v 0 0 0\nv 1 0 0\nv 0 1 0\nf 1 2 3\n")
    )
    parsed_stl = attempt(
        "Object3d.parseStl",
        lambda: object3d.parse_stl(ParseBytesOptions(bytes=[0])),
    )
    gltf_json = json.dumps(
        {
            "asset": {"version": "2.0"},
            "scenes": [{"nodes": [0]}],
            "nodes": [{"mesh": 0}],
            "meshes": [{"primitives": [{"attributes": {"POSITION": 0}}]}],
            "buffers": [
                {
                    "byteLength": 36,
                    "uri": "data:application/octet-stream;base64,AAAAAAAAAAAAAAAAAACAPwAAAAAAAAAAAAAAAAAAgD8AAAAAAA==",
                }
            ],
            "bufferViews": [{"buffer": 0, "byteOffset": 0, "byteLength": 36}],
            "accessors": [
                {
                    "bufferView": 0,
                    "componentType": 5126,
                    "count": 3,
                    "type": "VEC3",
                }
            ],
        }
    )
    parsed_gltf = attempt(
        "Object3d.parseGltf",
        lambda: object3d.parse_gltf(
            ParseBytesOptions(bytes=list(gltf_json.encode("utf-8")))
        ),
    )

    print(
        {
            "created": {
                "sprite": sprite3d.kind is not None,
                "triangle": triangle3d.kind is not None,
                "line": line3d_node.kind is not None,
                "lineEx": line3d_ex.kind is not None,
                "mesh": mesh3d.kind is not None,
            },
            "node3dRange": node3d_range,
            "object3dState": object3d_state,
            "flipped": flipped,
            "parsedObj": parsed_obj.kind,
            "parsedStl": (
                parsed_stl["unavailable"]
                if isinstance(parsed_stl, dict)
                else parsed_stl.kind
            ),
            "parsedGltf": (
                parsed_gltf["unavailable"]
                if isinstance(parsed_gltf, dict)
                else parsed_gltf.kind
            ),
        }
    )


if __name__ == "__main__":
    main()
