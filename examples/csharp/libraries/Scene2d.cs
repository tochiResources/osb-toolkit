// 2D scene value library: nodes, sprites, lines, triangles, meshes and baking.

using tochiRes.osbTK;
using tochiRes.osbTK.Client;
using tochiRes.osbTK.Model;

using OsbExamples.Shared;

using Scene2dModel = tochiRes.osbTK.Model.Scene2d;
using StoryboardModel = tochiRes.osbTK.Model.Storyboard;

namespace OsbExamples.Libraries;

public static class Scene2d
{
    public static void Main()
    {
        Node2d root = tochiRes.osbTK.Client.Runtime.Scene2d.CreateNode(
            new Scene2dCreateNodeOptions { Layer = OsbLayer.Foreground, Name = "root" }
        );
        Node2d sprite = osb.Storyboarding.CreateStoryboard(sb =>
            sb.CreateSprite(
                    new GeneratorSpriteCreateOptions
                    {
                        Dimension = SceneKind.Scene2d,
                        TexturePath = "sb/dot.png",
                        Origin = OsbOrigin.Centre,
                    }
                )
                .Node2d!
        );
        Camera2d camera = tochiRes.osbTK.Client.Runtime.Scene2d.CreateCamera();
        Node2d line = tochiRes.osbTK.Client.Runtime.Line2d.Create(
            new Line2dCreateOptions
            {
                TexturePath = "sb/line.png",
                Origin = OsbOrigin.CentreLeft,
                BitmapSize = [100, 100],
            }
        );
        Node2d triangle = tochiRes.osbTK.Client.Runtime.Triangle2d.Create(
            new Triangle2dCreateOptions
            {
                TexturePath = "sb/tri.png",
                Origin = OsbOrigin.TopLeft,
                BitmapSize = [100, 100],
            }
        );
        Node2d mesh = tochiRes.osbTK.Client.Runtime.Mesh2d.Create(
            new Mesh2dCreateOptions
            {
                TexturePath = "sb/mesh.png",
                Origin = OsbOrigin.TopLeft,
                BitmapSize = [100, 100],
            }
        );
        Scene2dModel withSprite = tochiRes.osbTK.Client.Runtime.Scene2d.AddChild(
            new Scene2dAddChildOptions { Child = sprite, Scene = new Scene2dModel(root: root) }
        );
        Scene2dModel withLine = tochiRes.osbTK.Client.Runtime.Scene2d.AddChild(
            new Scene2dAddChildOptions { Child = line, Scene = withSprite }
        );
        StoryboardModel baked = tochiRes.osbTK.Client.Runtime.Scene2d.Generate(withLine);
        Scene2dTimeRangeResult range = tochiRes.osbTK.Client.Runtime.Scene2d.TimeRange(withLine);

        ExampleHelpers.Print(
            new
            {
                created = new
                {
                    camera = camera is not null,
                    triangle = triangle.Triangle is not null,
                    mesh = mesh.Mesh is not null,
                },
                layers = baked.Layers.Count,
                range,
            }
        );
    }
}
