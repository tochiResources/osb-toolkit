"""Generator scene-value factories and stateless scene baking.

Run from the repository root:
    python examples/python/runtime/scene_values.py
"""

from __future__ import annotations

import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parents[1]))

import shared.helpers  # noqa: F401  (adds bindings/python to sys.path)

from osbtk import Generator, client
from osbtk.client.options import (
    SceneGenerateOptions,
    WorldCreateOptions,
)
from osbtk.models import (
    Node2d,
    OsbOrigin,
    Scene2d,
    Scene,
    DimensionKind,
    Sprite2d,
)


def main() -> None:
    generator = Generator()
    sprite = client.scene2d.create_sprite(
        texturePath="sb/dot.png",
        origin=OsbOrigin.CENTRE,
    )
    line = client.scene2d.create_line(texturePath="sb/line.png")
    triangle = client.scene2d.create_triangle(texturePath="sb/tri.png")
    mesh = client.scene2d.create_mesh(name="mesh")
    node = generator.create_node3d(name="root")
    camera = generator.create_camera3d()
    scene2d = generator.create_scene2d()
    world = generator.create_world(WorldCreateOptions(kind=DimensionKind.ENUM_3D))
    generated_scene = generator.generate_scene(
        SceneGenerateOptions(
            scene=Scene(
                scene2d=Scene2d(
                    root=Node2d(
                        name="root",
                        children=[
                            Node2d(
                                sprite=Sprite2d(
                                    texture_path="sb/dot.png",
                                    origin=OsbOrigin.CENTRE,
                                )
                            )
                        ],
                    )
                )
            )
        )
    )

    generator.close()

    print(
        {
            "sprite": sprite.sprite is not None,
            "line": line.line is not None,
            "triangle": triangle.triangle is not None,
            "mesh": mesh.mesh is not None,
            "node": node.name is not None,
            "camera": camera.index is not None or camera.kind is None,
            "scene2d": scene2d.root is not None,
            "world": world.space is not None,
            "generatedScene": len(generated_scene.layers),
        }
    )


if __name__ == "__main__":
    main()
