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
        Storyboarding.CreateStoryboard(sb =>
        {
            Node2d sprite = tochiRes.osbTK.Client.Libraries.Scene2d.CreateSprite(
                new Sprite2dCreateOptions { TexturePath = "sb/dot.png", Origin = OsbOrigin.Centre }
            );
            Node2d line = tochiRes.osbTK.Client.Libraries.Scene2d.CreateLine(
                new Line2dCreateOptions { TexturePath = "sb/line.png" }
            );
            Node2d triangle = tochiRes.osbTK.Client.Libraries.Scene2d.CreateTriangle(
                new Triangle2dCreateOptions { TexturePath = "sb/tri.png" }
            );
            Node2d mesh = tochiRes.osbTK.Client.Libraries.Scene2d.CreateMesh(
                new Mesh2dCreateOptions { Name = "mesh" }
            );
            Node3d node = sb.CreateNode3d(new Node3dCreateOptions { Name = "root" });
            Camera3d camera = sb.CreateCamera3d(new GeneratorCamera3dCreateOptions());
            Scene2d scene2d = sb.CreateScene2d(new SceneCreateOptions());
            World world = sb.CreateWorld(new WorldCreateOptions { Kind = DimensionKind._3d });
            StoryboardModel generatedScene = sb.GenerateScene(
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
                    sprite = sprite.Sprite is not null,
                    line = line.Line is not null,
                    triangle = triangle.Triangle is not null,
                    mesh = mesh.Mesh is not null,
                    node = node.Name is not null,
                    camera = camera.Index is not null || camera.Kind is null,
                    scene2d = scene2d.Root is not null,
                    world = world.Space is not null,
                    generatedScene = generatedScene.Layers.Count,
                }
            );
        });
    }
}
