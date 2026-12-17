"""3D sprites and scene leaves: sprite, triangle, line, mesh, node and object.

Run from the repository root:
    python examples/python/runtime/sprites3d.py
"""

from __future__ import annotations

import json
import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parents[1]))

from shared.helpers import as_model, attempt

from osbtk import Generator, client
from osbtk.client import Object3d
from osbtk.client.options import (
    Line3dCreateOptions,
    Line3dExCreateOptions,
    Mesh3dCreateOptions,
    Mesh3dRotationFlipOptions,
    Node3dCreateOptions,
    Object3dStateOptions,
    ParseBytesOptions,
    ParseObjOptions,
    Sprite3dCreateOptions,
    Triangle3dCreateOptions,
)
from osbtk.models import Node3d, Object3d as Object3dModel, OsbLayer


def main() -> None:
    with Generator() as generator:
        sprite3d = generator.create_sprite3d(
            Sprite3dCreateOptions(texturePath="sb/3d.png", origin=4)
        )
        triangle3d = generator.create_triangle3d(
            Triangle3dCreateOptions(texturePath="sb/tri3d.png")
        )
        line3d = generator.create_line3d(
            Line3dCreateOptions(texturePath="sb/body3d.png")
        )
        line3d_ex = generator.create_line3d_ex(
            Line3dExCreateOptions(
                texturePath="sb/body3d.png",
                edgeSprite="sb/edge.png",
                capSprite="sb/cap.png",
                startThickness=1,
                endThickness=3,
                orientedCaps=True,
            )
        )
        mesh3d = generator.create_mesh3d(Mesh3dCreateOptions(name="mesh"))
        node3d = generator.create_node3d(
            Node3dCreateOptions(name="root3d", layer=OsbLayer.FOREGROUND)
        )

        sprite_model = as_model(Node3d, sprite3d.value)
        triangle_model = as_model(Node3d, triangle3d.value)
        line_model = as_model(Node3d, line3d.value)
        line_ex_model = as_model(Node3d, line3d_ex.value)
        mesh_model = as_model(Node3d, mesh3d.value)

        with Object3d(as_model(Object3dModel, node3d.value)) as root:
            with_child = root.add_child(sprite_model)
            node3d_range = with_child.time_range()
            object3d_state = with_child.state_at(Object3dStateOptions(time=0))
        flipped = mesh3d.rotation_flip(
            Mesh3dRotationFlipOptions(state=object3d_state, flip=True)
        )
        parsed_obj = client.parsing.parse_obj(
            ParseObjOptions(text="v 0 0 0\nv 1 0 0\nv 0 1 0\nf 1 2 3\n")
        )
        parsed_stl = attempt(
            "Parsing.parseStl",
            lambda: client.parsing.parse_stl(ParseBytesOptions(bytes=[0])),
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
            "Parsing.parseGltf",
            lambda: client.parsing.parse_gltf(
                ParseBytesOptions(bytes=list(gltf_json.encode("utf-8")))
            ),
        )

    print(
        {
            "created": {
                "sprite": sprite_model.kind is not None,
                "triangle": triangle_model.kind is not None,
                "line": line_model.kind is not None,
                "lineEx": line_ex_model.kind is not None,
                "mesh": mesh_model.kind is not None,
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
