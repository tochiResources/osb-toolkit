"""Generator scene-value factories and stateless scene baking.

Run from the repository root:
    python examples/python/runtime/scene_values.py
"""

from __future__ import annotations

import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parents[1]))

from shared.helpers import STATELESS

from osbtk.api.generator_api import GeneratorAPI
from osbtk.client import OsbGenerator as GeneratorClient
from osbtk.client.options import (
    GeneratorCameraCreateOptions,
    GeneratorNodeCreateOptions,
    GeneratorSpriteCreateOptions,
    Line3dCreateOptions,
    Mesh3dCreateOptions,
    SceneCreateOptions,
    SceneGenerateOptions,
    Triangle3dCreateOptions,
    WorldCreateOptions,
)
from osbtk.models import (
    Node2dInput,
    OsbOrigin,
    Scene2dInput,
    SceneInput,
    SceneKind,
    Sprite2dInput,
)


def main() -> None:
    generator = GeneratorClient(GeneratorAPI(STATELESS))
    sprite = generator.create_sprite(
        GeneratorSpriteCreateOptions(
            dimension=SceneKind.SCENE2D,
            texturePath="sb/dot.png",
            origin=OsbOrigin.CENTRE,
        )
    )
    line = generator.create_line(Line3dCreateOptions(texturePath="sb/line.png"))
    triangle = generator.create_triangle(
        Triangle3dCreateOptions(texturePath="sb/tri.png")
    )
    mesh = generator.create_mesh(Mesh3dCreateOptions(name="mesh"))
    node = generator.create_node(
        GeneratorNodeCreateOptions(
            dimension=SceneKind.SCENE3D,
            name="root",
        )
    )
    camera = generator.create_camera(
        GeneratorCameraCreateOptions(dimension=SceneKind.SCENE3D)
    )
    scene2d = generator.create_scene(SceneCreateOptions(kind=SceneKind.SCENE2D))
    world = generator.create_world(WorldCreateOptions(kind=SceneKind.SCENE3D))
    generated_scene = generator.generate_scene(
        SceneGenerateOptions(
            scene=SceneInput(
                scene2d=Scene2dInput(
                    root=Node2dInput(
                        name="root",
                        children=[
                            Node2dInput(
                                sprite=Sprite2dInput(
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

    print(
        {
            "sprite": sprite.node2d is not None,
            "line": line.kind is not None,
            "triangle": triangle.kind is not None,
            "mesh": mesh.kind is not None,
            "node": node.node3d is not None,
            "camera": camera.camera3d is not None,
            "scene2d": scene2d.scene2d is not None,
            "world": world.space is not None,
            "generatedScene": len(generated_scene.layers),
        }
    )


if __name__ == "__main__":
    main()
