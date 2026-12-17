"""Generator scene-value factories and stateless scene baking.

Run from the repository root:
    python examples/python/runtime/scene_values.py
"""

from __future__ import annotations

import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parents[1]))

import shared.helpers  # noqa: F401  (adds packages/python to sys.path)
from shared.helpers import as_model

from osbtk import Generator
from osbtk.client.options import (
    GeneratorCamera3dCreateOptions,
    Line2dCreateOptions,
    Mesh2dCreateOptions,
    Node3dCreateOptions,
    SceneCreateOptions,
    SceneGenerateOptions,
    Sprite2dCreateOptions,
    Triangle2dCreateOptions,
    WorldCreateOptions,
)
from osbtk.models import (
    Camera3d,
    DimensionKind,
    Node2d,
    Node3d,
    OsbOrigin,
    Scene,
    Scene2d,
    Sprite2d,
    World,
)


def main() -> None:
    with Generator() as generator:
        sprite = generator.create_sprite2d(
            Sprite2dCreateOptions(texturePath="sb/dot.png", origin=OsbOrigin.CENTRE)
        )
        line = generator.create_line2d(
            Line2dCreateOptions(texturePath="sb/line.png")
        )
        triangle = generator.create_triangle2d(
            Triangle2dCreateOptions(texturePath="sb/tri.png")
        )
        mesh = generator.create_mesh2d(Mesh2dCreateOptions(name="mesh"))
        node = generator.create_node3d(Node3dCreateOptions(name="root"))
        camera = generator.create_camera3d(GeneratorCamera3dCreateOptions())
        scene2d = generator.create_scene2d(SceneCreateOptions())
        world = generator.create_world(
            WorldCreateOptions(kind=DimensionKind.ENUM_3D)
        )

        sprite_model = as_model(Node2d, sprite.value)
        line_model = as_model(Node2d, line.value)
        triangle_model = as_model(Node2d, triangle.value)
        mesh_model = as_model(Node2d, mesh.value)
        node_model = as_model(Node3d, node.value)
        camera_model = as_model(Camera3d, camera.value)
        scene2d_model = as_model(Scene2d, scene2d.value)
        world_model = as_model(World, world.value)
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

    print(
        {
            "sprite": sprite_model.sprite is not None,
            "line": line_model.line is not None,
            "triangle": triangle_model.triangle is not None,
            "mesh": mesh_model.mesh is not None,
            "node": node_model.name is not None,
            "camera": camera_model.index is not None or camera_model.kind is None,
            "scene2d": scene2d_model.root is not None,
            "world": world_model.space is not None,
            "generatedScene": len(generated_scene.layers),
        }
    )


if __name__ == "__main__":
    main()
