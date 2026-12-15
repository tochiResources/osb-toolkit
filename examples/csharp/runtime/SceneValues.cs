// Generator scene-value factories and stateless scene baking.

using tochiRes.osbTK;
using tochiRes.osbTK.Client;
using tochiRes.osbTK.Model;

using static tochiRes.osbTK.osb;

using OsbExamples.Shared;

using StoryboardModel = tochiRes.osbTK.Model.Storyboard;

namespace OsbExamples.Runtime;

public static class SceneValues
{
    public static void Main()
    {
        SceneNodeValue sprite = GeneratorClient.CreateSprite(
            new GeneratorSpriteCreateOptions
            {
                Dimension = SceneKind.Scene2d,
                TexturePath = "sb/dot.png",
                Origin = OsbOrigin.Centre,
            }
        );
        Node3dInput line = GeneratorClient.CreateLine(
            new Line3dCreateOptions { TexturePath = "sb/line.png" }
        );
        Node3dInput triangle = GeneratorClient.CreateTriangle(
            new Triangle3dCreateOptions { TexturePath = "sb/tri.png" }
        );
        Node3dInput mesh = GeneratorClient.CreateMesh(new Mesh3dCreateOptions { Name = "mesh" });
        SceneNodeValue node = GeneratorClient.CreateNode(
            new GeneratorNodeCreateOptions { Dimension = SceneKind.Scene3d, Name = "root" }
        );
        SceneCameraValue camera = GeneratorClient.CreateCamera(
            new GeneratorCameraCreateOptions { Dimension = SceneKind.Scene3d }
        );
        SceneInput scene2d = GeneratorClient.CreateScene(
            new SceneCreateOptions { Kind = SceneKind.Scene2d }
        );
        SceneInput world = GeneratorClient.CreateWorld(
            new SceneCreateOptions { Kind = SceneKind.Scene3d }
        );
        StoryboardModel generatedScene = GeneratorClient.GenerateScene(
            new SceneGenerateOptions
            {
                Scene = new SceneInput(
                    scene2d: new Scene2dInput(
                        root: new Node2dInput(
                            name: "root",
                            children:
                            [
                                new Node2dInput(
                                    sprite: new Sprite2dInput(
                                        texturePath: "sb/dot.png",
                                        origin: OsbOrigin.Centre
                                    )
                                ),
                            ]
                        )
                    )
                ),
            }
        );

        ExampleHelpers.Print(
            new
            {
                sprite = sprite.Node2d is not null,
                line = line.Kind,
                triangle = triangle.Kind,
                mesh = mesh.Kind,
                node = node.Node3d is not null,
                camera = camera.Camera3d is not null,
                scene2d = scene2d.Scene2d is not null,
                world = world.Scene3d is not null,
                generatedScene = generatedScene.Layers.Count,
            }
        );
    }
}
