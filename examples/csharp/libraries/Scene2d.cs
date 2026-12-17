// 2D scene value library: nodes, sprites, lines, triangles, meshes and baking.

using tochiRes.osbTK;
using tochiRes.osbTK.Client;
using tochiRes.osbTK.Model;

using OsbExamples.Shared;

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
        var root = sceneClient.CreateNode(OsbLayer.Foreground, "root");
        Sprite2dRuntime sprite = sceneClient.CreateSprite(
            new Sprite2dCreateOptions
            {
                TexturePath = "sb/dot.png",
                Origin = OsbOrigin.Centre,
            }
        );
        var line = sceneClient.CreateLine(
            new Line2dCreateOptions
            {
                TexturePath = "sb/line.png",
                Origin = OsbOrigin.CentreLeft,
                BitmapSize = [100, 100],
            }
        );
        var triangle = sceneClient.CreateTriangle(
            new Triangle2dCreateOptions
            {
                TexturePath = "sb/tri.png",
                Origin = OsbOrigin.TopLeft,
                BitmapSize = [100, 100],
            }
        );
        var mesh = sceneClient.CreateMesh(
            new Mesh2dCreateOptions
            {
                TexturePath = "sb/mesh.png",
                Origin = OsbOrigin.TopLeft,
                BitmapSize = [100, 100],
            }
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
        StoryboardModel baked = generator.GenerateScene(new Scene(scene2d: scene));

        ExampleHelpers.Print(
            new
            {
                created = new
                {
                    triangle = ExampleHelpers.AsModel<Node2dModel>(triangle.Value).Triangle is not null,
                    mesh = ExampleHelpers.AsModel<Node2dModel>(mesh.Value).Mesh is not null,
                },
                layers = baked.Layers.Count,
                range,
            }
        );
    }
}
