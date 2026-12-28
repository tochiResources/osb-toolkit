// 2D scene value library: nodes, sprites, lines, triangles, meshes and baking.

using tochiRes.osbTK;
using tochiRes.osbTK.Client;
using tochiRes.osbTK.Model;

using OsbExamples;

using Object2dModel = tochiRes.osbTK.Model.Object2d;
using Scene2dModel = tochiRes.osbTK.Model.Scene2d;
using Scene2dRuntime = tochiRes.osbTK.Client.Runtime.Scene2d;
using StoryboardModel = tochiRes.osbTK.Model.Storyboard;
using Sprite2dRuntime = tochiRes.osbTK.Client.Runtime.Sprite2d;
using Node2dModel = tochiRes.osbTK.Model.Node2d;
using Generator = tochiRes.osbTK.Client.Runtime.Generator;

namespace OsbExamples.Libraries;

public static class Scene2d
{
    public static void Main()
    {
        using Generator generator = new();
        using Scene2dRuntime sceneClient = new();

        // A 2D scene is a tree of nodes; each passes its transform on to its children.
        var root = sceneClient.CreateNode(OsbLayer.Foreground, "root");

        Sprite2dRuntime sprite = sceneClient.GetLayer2d(
            "main"
        ).CreateSprite("sb/dot.png", OsbOrigin.Centre);

        var line = sceneClient.GetLayer2d(
            "main"
        ).CreateLine("sb/line.png", [100, 100], OsbOrigin.CentreLeft);

        var triangle = sceneClient.GetLayer2d(
            "main"
        ).CreateTriangle("sb/tri.png", [100, 100], OsbOrigin.TopLeft);

        var mesh = sceneClient.GetLayer2d(
            "main"
        ).CreateMesh(
            "sb/mesh.png",
            OsbOrigin.TopLeft,
            null,
            new Layer2dMeshCreateOptions { BitmapSize = [100, 100] }
        );

        using var rootObject = new tochiRes.osbTK.Client.Runtime.Object2d(
            ExampleHelpers.AsModel<Object2dModel>(root.Value)
        );

        var withChildren = rootObject
            .AddChild(ExampleHelpers.AsModel<Node2dModel>(sprite.Value))
            .AddChild(ExampleHelpers.AsModel<Node2dModel>(line.Value))
            .AddChild(ExampleHelpers.AsModel<Node2dModel>(triangle.Value))
            .AddChild(ExampleHelpers.AsModel<Node2dModel>(mesh.Value));

        Scene2dModel scene = new(
            root: ExampleHelpers.AsModel<Node2dModel>(withChildren.Value)
        );

        using var bound = new Scene2dRuntime(scene);
        TimeRangeResult range = bound.TimeRange();

        // Bake the scene into storyboard sprites.
        StoryboardModel baked = generator.GenerateScene(new Scene(scene2d: scene));

        ExampleHelpers.Print(
            new
            {
                created = new
                {
                    triangle = ExampleHelpers.AsModel<Node2dModel>(
                        triangle.Value
                    ).Triangle is not null,

                    mesh = ExampleHelpers.AsModel<Node2dModel>(mesh.Value).Mesh is not null,
                },

                layers = baked.Layers.Count,
                range,
            }
        );
    }
}
