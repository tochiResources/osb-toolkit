// 2D sprites and scene leaves: sprite, triangle, line, mesh, node and object.

using tochiRes.osbTK;
using tochiRes.osbTK.Client;
using tochiRes.osbTK.Client.Runtime;
using tochiRes.osbTK.Model;

using static tochiRes.osbTK.osb;

using Object2dModel = tochiRes.osbTK.Model.Object2d;
using Object2dRuntime = tochiRes.osbTK.Client.Runtime.Object2d;
using Node2dModel = tochiRes.osbTK.Model.Node2d;
using Scene2dRuntime = tochiRes.osbTK.Client.Runtime.Scene2d;

using OsbExamples.Shared;

namespace OsbExamples.Runtime;

public static class Sprites2d
{
    public static void Main()
    {
        using Scene2dRuntime scene = new();
        var sprite2d = scene.CreateSprite(
            new Sprite2dCreateOptions { TexturePath = "sb/dot.png", Origin = OsbOrigin.Centre }
        );
        var triangle2d = scene.CreateTriangle(
            new Triangle2dCreateOptions
            {
                TexturePath = "sb/tri.png",
                Origin = OsbOrigin.TopLeft,
                BitmapSize = [100, 100],
            }
        );
        var line2d = scene.CreateLine(
            new Line2dCreateOptions
            {
                TexturePath = "sb/line.png",
                Origin = OsbOrigin.CentreLeft,
                BitmapSize = [100, 100],
            }
        );
        var mesh2d = scene.CreateMesh(
            new Mesh2dCreateOptions
            {
                TexturePath = "sb/mesh.png",
                Origin = OsbOrigin.TopLeft,
                BitmapSize = [100, 100],
            }
        );

        var node2d = scene.CreateNode(
            new Node2dCreateOptions { Layer = OsbLayer.Foreground, Name = "root" }
        );
        Node2dModel spriteModel = ExampleHelpers.AsModel<Node2dModel>(sprite2d.Value);
        Node2dModel triangleModel = ExampleHelpers.AsModel<Node2dModel>(triangle2d.Value);
        Node2dModel lineModel = ExampleHelpers.AsModel<Node2dModel>(line2d.Value);
        Node2dModel meshModel = ExampleHelpers.AsModel<Node2dModel>(mesh2d.Value);
        using var root = new Object2dRuntime(
            ExampleHelpers.AsModel<Object2dModel>(node2d.Value)
        );
        var object2dWithChild = root.AddChild(spriteModel);
        TimeRangeResult node2dRange = object2dWithChild.TimeRange();
        Object2dState object2dState = object2dWithChild.StateAt(0);

        ExampleHelpers.Print(
            new
            {
                created = new
                {
                    sprite = spriteModel.Sprite is not null,
                    triangle = triangleModel.Triangle is not null,
                    line = lineModel.Line is not null,
                    mesh = meshModel.Mesh is not null,
                },
                node2dRange,
                object2dState,
            }
        );
    }
}
