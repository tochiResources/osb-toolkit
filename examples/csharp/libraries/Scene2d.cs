// 2D scene value library: nodes, sprites, lines, triangles, meshes and baking.

using tochiRes.osbTK;
using tochiRes.osbTK.Client;
using tochiRes.osbTK.Model;

using OsbExamples.Shared;

using StoryboardModel = tochiRes.osbTK.Model.Storyboard;

namespace OsbExamples.Libraries;

public static class Scene2d
{
    public static void Main()
    {
        Node2dInput root = osb.Scene2d.CreateNode(
            new Scene2dCreateNodeOptions { Layer = OsbLayer.Foreground, Name = "root" }
        );
        Node2dInput sprite = osb.GeneratorClient
            .CreateSprite(
                new GeneratorSpriteCreateOptions
                {
                    Dimension = SceneKind.Scene2d,
                    TexturePath = "sb/dot.png",
                    Origin = OsbOrigin.Centre,
                }
            )
            .Node2d!;
        Camera2dInput camera = osb.Scene2d.CreateCamera();
        Node2dInput line = osb.Line2d.Create(
            new Line2dCreateOptions
            {
                TexturePath = "sb/line.png",
                Origin = OsbOrigin.CentreLeft,
                BitmapSize = [100, 100],
            }
        );
        Node2dInput triangle = osb.Triangle2d.Create(
            new Triangle2dCreateOptions
            {
                TexturePath = "sb/tri.png",
                Origin = OsbOrigin.TopLeft,
                BitmapSize = [100, 100],
            }
        );
        Node2dInput mesh = osb.Mesh2d.Create(
            new Mesh2dCreateOptions
            {
                TexturePath = "sb/mesh.png",
                Origin = OsbOrigin.TopLeft,
                BitmapSize = [100, 100],
            }
        );
        Scene2dInput withSprite = osb.Scene2d.AddChild(
            new Scene2dAddChildOptions { Child = sprite, Scene = new Scene2dInput(root: root) }
        );
        Scene2dInput withLine = osb.Scene2d.AddChild(
            new Scene2dAddChildOptions { Child = line, Scene = withSprite }
        );
        StoryboardModel baked = osb.Scene2d.Generate(withLine);
        Scene2dTimeRangeResult range = osb.Scene2d.TimeRange(withLine);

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
