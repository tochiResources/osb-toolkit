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

using OsbExamples;

namespace OsbExamples.Runtime;

public static class Sprites2d
{
    public static void Main()
    {
        using Scene2dRuntime scene = new();

        // Every 2D object is created on a 2D layer and baked into storyboard sprites.
        var sprite2d = scene.GetLayer2d("main").CreateSprite("sb/dot.png", OsbOrigin.Centre);

        var triangle2d = scene.GetLayer2d(
            "main"

        // Triangles, lines and meshes are drawn with stretched sprites.
        ).CreateTriangle("sb/tri.png", [100, 100], OsbOrigin.TopLeft);

        var line2d = scene.GetLayer2d(
            "main"
        ).CreateLine("sb/line.png", [100, 100], OsbOrigin.CentreLeft);

        var mesh2d = scene.GetLayer2d(
            "main"
        ).CreateMesh(
            "sb/mesh.png",
            OsbOrigin.TopLeft,
            null,
            new Layer2dMeshCreateOptions { BitmapSize = [100, 100] }
        );

        // Nodes group objects and pass their transform on to their children.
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
