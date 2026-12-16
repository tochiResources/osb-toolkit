// 2D sprites and scene leaves: sprite, triangle, line, mesh, node and object.

using tochiRes.osbTK;
using tochiRes.osbTK.Client;
using tochiRes.osbTK.Client.Libraries;
using tochiRes.osbTK.Client.Runtime;
using tochiRes.osbTK.Model;

using static tochiRes.osbTK.osb;

using Node2dModel = tochiRes.osbTK.Model.Node2d;

using OsbExamples.Shared;

namespace OsbExamples.Runtime;

public static class Sprites2d
{
    public static void Main()
    {
        Node2dModel sprite2d = tochiRes.osbTK.Client.Libraries.Scene2d.CreateSprite(
            new Sprite2dCreateOptions { TexturePath = "sb/dot.png", Origin = OsbOrigin.Centre }
        );
        Node2dModel triangle2d = tochiRes.osbTK.Client.Libraries.Triangle2d.Create(
            new Triangle2dCreateOptions
            {
                TexturePath = "sb/tri.png",
                Origin = OsbOrigin.TopLeft,
                BitmapSize = [100, 100],
            }
        );
        Node2dModel line2d = tochiRes.osbTK.Client.Libraries.Line2d.Create(
            new Line2dCreateOptions
            {
                TexturePath = "sb/line.png",
                Origin = OsbOrigin.CentreLeft,
                BitmapSize = [100, 100],
            }
        );
        Node2dModel mesh2d = tochiRes.osbTK.Client.Libraries.Mesh2d.Create(
            new Mesh2dCreateOptions
            {
                TexturePath = "sb/mesh.png",
                Origin = OsbOrigin.TopLeft,
                BitmapSize = [100, 100],
            }
        );

        Node2dModel node2d = tochiRes.osbTK.Client.Libraries.Node2d.Create(
            new Node2dCreateOptions { Layer = OsbLayer.Foreground, Name = "root" }
        );
        Node2dModel node2dWithChild = tochiRes.osbTK.Client.Libraries.Node2d.AddChild(
            new Node2dAddChildOptions { Child = sprite2d, Node = node2d }
        );
        TimeRangeResult node2dRange = tochiRes.osbTK.Client.Libraries.Node2d.TimeRange(node2dWithChild);
        Node2dModel object2dWithChild = tochiRes.osbTK.Client.Libraries.Object2d.AddChild(
            new Node2dAddChildOptions { Child = sprite2d, Node = node2d }
        );
        Object2dState object2dState = tochiRes.osbTK.Client.Libraries.Object2d.StateAt(
            new Object2dStateOptions { Node = object2dWithChild, Time = 0 }
        );

        ExampleHelpers.Print(
            new
            {
                created = new
                {
                    sprite = sprite2d.Sprite is not null,
                    triangle = triangle2d.Triangle is not null,
                    line = line2d.Line is not null,
                    mesh = mesh2d.Mesh is not null,
                },
                node2dRange,
                object2dState,
            }
        );
    }
}
