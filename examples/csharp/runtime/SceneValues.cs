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
        Node3d line = GeneratorClient.CreateLine(
            new Line3dCreateOptions { TexturePath = "sb/line.png" }
        );
        Node3d triangle = GeneratorClient.CreateTriangle(
            new Triangle3dCreateOptions { TexturePath = "sb/tri.png" }
        );
        Node3d mesh = GeneratorClient.CreateMesh(new Mesh3dCreateOptions { Name = "mesh" });
        SceneNodeValue node = GeneratorClient.CreateNode(
            new GeneratorNodeCreateOptions { Dimension = SceneKind.Scene3d, Name = "root" }
        );
        SceneCameraValue camera = GeneratorClient.CreateCamera(
            new GeneratorCameraCreateOptions { Dimension = SceneKind.Scene3d }
        );
        Scene scene2d = GeneratorClient.CreateScene(
            new SceneCreateOptions { Kind = SceneKind.Scene2d }
        );
        World world = GeneratorClient.CreateWorld(
            new WorldCreateOptions { Kind = SceneKind.Scene3d }
        );
        StoryboardModel generatedScene = GeneratorClient.GenerateScene(
            new SceneGenerateOptions
            {
                Scene = new Scene(
                    scene2d: new Scene2d(
                        root: new Node2d(
                            name: "root",
                            children:
                            [
                                new Node2d(
                                    sprite: new Sprite2d(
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
                world = world.Space is not null,
                generatedScene = generatedScene.Layers.Count,
            }
        );
    }
}
