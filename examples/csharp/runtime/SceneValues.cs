// Generator scene-value factories and stateless scene baking.

using tochiRes.osbTK;
using tochiRes.osbTK.Client;
using tochiRes.osbTK.Client.Runtime;
using tochiRes.osbTK.Model;

using OsbExamples.Shared;

using Generator = tochiRes.osbTK.Client.Runtime.Generator;
using Node2dModel = tochiRes.osbTK.Model.Node2d;
using Node3dModel = tochiRes.osbTK.Model.Node3d;
using Scene2dModel = tochiRes.osbTK.Model.Scene2d;
using Sprite2dModel = tochiRes.osbTK.Model.Sprite2d;
using StoryboardModel = tochiRes.osbTK.Model.Storyboard;
using WorldModel = tochiRes.osbTK.Model.World;

namespace OsbExamples.Runtime;

public static class SceneValues
{
    public static void Main()
    {
        using Generator generator = new();
        var sprite = generator.CreateSprite2d(
            new Sprite2dCreateOptions { TexturePath = "sb/dot.png", Origin = OsbOrigin.Centre }
        );
        var line = generator.CreateLine2d("sb/line.png");
        var triangle = generator.CreateTriangle2d("sb/tri.png");
        var mesh = generator.CreateMesh2d(new Mesh2dCreateOptions { Name = "mesh" });
        var node = generator.CreateNode3d(new Node3dCreateOptions { Name = "root" });
        var camera = generator.CreateCamera3d(new GeneratorCamera3dCreateOptions());
        var scene2d = generator.CreateScene2d(new SceneCreateOptions());
        var world = generator.CreateWorld(new WorldCreateOptions { Kind = DimensionKind._3d });
        Node2dModel spriteModel = ExampleHelpers.AsModel<Node2dModel>(sprite.Value);
        Node2dModel lineModel = ExampleHelpers.AsModel<Node2dModel>(line.Value);
        Node2dModel triangleModel = ExampleHelpers.AsModel<Node2dModel>(triangle.Value);
        Node2dModel meshModel = ExampleHelpers.AsModel<Node2dModel>(mesh.Value);
        StoryboardModel generatedScene = generator.GenerateScene(
            new Scene(
                scene2d: new Scene2dModel(
                    root: new Node2dModel(
                        name: "root",
                        children:
                        [
                            new Node2dModel(
                                sprite: new Sprite2dModel(
                                    texturePath: "sb/dot.png",
                                    origin: OsbOrigin.Centre
                                )
                            ),
                        ]
                    )
                )
            )
        );

        ExampleHelpers.Print(
            new
            {
                sprite = spriteModel.Sprite is not null,
                line = lineModel.Line is not null,
                triangle = triangleModel.Triangle is not null,
                mesh = meshModel.Mesh is not null,
                node = ExampleHelpers.AsModel<Node3dModel>(node.Value).Name is not null,
                camera = camera.Value is tochiRes.osbTK.Model.Camera3d,
                scene2d = ExampleHelpers.AsModel<Scene2dModel>(scene2d.Value).Root is not null,
                world = ExampleHelpers.AsModel<WorldModel>(world.Value).Space is not null,
                generatedScene = generatedScene.Layers.Count,
            }
        );
    }
}
