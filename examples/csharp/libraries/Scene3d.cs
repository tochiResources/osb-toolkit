// 3D scene value library: nodes, sprites, lines, triangles, meshes, cameras and baking.

using tochiRes.osbTK;
using tochiRes.osbTK.Client;
using tochiRes.osbTK.Model;

using OsbExamples.Shared;

namespace OsbExamples.Libraries;

public static class Scene3d
{
    public static void Main()
    {
        Node3dInput node = osb.Scene3d.CreateNode(
            new Node3dCreateOptions { Layer = OsbLayer.Foreground, Name = "root3d" }
        );
        Node3dInput sprite = osb.GeneratorClient
            .CreateSprite(
                new GeneratorSpriteCreateOptions
                {
                    Dimension = SceneKind.Scene3d,
                    TexturePath = "sb/dot3d.png",
                    Origin3d = 4,
                }
            )
            .Node3d!;
        Node3dInput line = osb.Scene3d.CreateLine("sb/line3d.png");
        Node3dInput triangle = osb.Scene3d.CreateTriangle("sb/tri3d.png");
        Node3dInput mesh = osb.Scene3d.CreateMesh("mesh3d");
        Camera3dInput camera = osb.Scene3d.CreateCamera();
        camera.Position = [new Keyframe3(time: 0, value: [0, 0, 5])];
        camera.NearClip = [new Keyframe1(time: 0, value: 1)];
        camera.FarClip = [new Keyframe1(time: 0, value: 100)];

        Scene3dInput scene = osb.Scene3d.AddChild(
            new Scene3dAddChildOptions
            {
                Child = sprite,
                Scene = new Scene3dInput(
                    nodes: [node],
                    camera: camera,
                    options: new BakeOptionsInput(endTime: 100)
                ),
            }
        );
        scene = osb.Scene3d.AddChild(new Scene3dAddChildOptions { Child = line, Scene = scene });
        scene = osb.Scene3d.AddChild(
            new Scene3dAddChildOptions { Child = triangle, Scene = scene }
        );
        Scene3dInput complete = osb.Scene3d.AddChild(
            new Scene3dAddChildOptions { Child = mesh, Scene = scene }
        );
        BakedStoryboard baked = osb.Scene3d.Generate(complete);
        Scene3dTimeRangeResult range = osb.Scene3d.TimeRange(complete);

        ExampleHelpers.Print(new { sprites = baked.Sprites.Count, range });
    }
}
