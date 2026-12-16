"""3D scene value library: nodes, sprites, lines, triangles, meshes, cameras and baking.

Run from the repository root:
    python examples/python/libraries/scene3d.py
"""

from __future__ import annotations

import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parents[1]))

import shared.helpers  # noqa: F401  (adds bindings/python to sys.path)

from osbtk import Generator, client
from osbtk.client.options import (
    GeneratorSpriteCreateOptions,
    Line3dCreateOptions,
    Mesh3dCreateOptions,
    Node3dCreateOptions,
    Scene3dAddChildOptions,
    Scene3dGenerateOptions,
    Scene3dTimeRangeOptions,
    Triangle3dCreateOptions,
)
from osbtk.models import Keyframe3, OsbLayer, Scene3d, SceneKind


def main() -> None:
    node = client.scene3d.create_node(
        Node3dCreateOptions(
            layer=OsbLayer.FOREGROUND,
            name="root3d",
        )
    )
    with Generator() as generator:
        sprite = generator.create_sprite(
            GeneratorSpriteCreateOptions(
                dimension=SceneKind.SCENE3D,
                texturePath="sb/dot3d.png",
                origin3d=4,
            )
        ).node3d
    line = client.scene3d.create_line(
        Line3dCreateOptions(texturePath="sb/line3d.png")
    )
    triangle = client.scene3d.create_triangle(
        Triangle3dCreateOptions(texturePath="sb/tri3d.png")
    )
    mesh = client.scene3d.create_mesh(Mesh3dCreateOptions(name="mesh3d"))
    camera = client.scene3d.create_camera()
    # Give the camera a position so the bake produces a concrete projected depth.
    camera.position = [Keyframe3(time=0.0, value=[0.0, 0.0, 5.0])]

    scene = Scene3d(nodes=[node], camera=camera)
    for child in (sprite, line, triangle, mesh):
        scene = client.scene3d.add_child(
            Scene3dAddChildOptions(child=child, scene=scene)
        )
    baked = client.scene3d.generate(Scene3dGenerateOptions(input=scene))
    time_range = client.scene3d.time_range(
        Scene3dTimeRangeOptions(scene=scene)
    )

    print({"sprites": len(baked.sprites), "range": time_range})


if __name__ == "__main__":
    main()
