// 3D scene value library: nodes, sprites, lines, triangles, meshes, cameras and baking.

using tochiRes.osbTK;
using tochiRes.osbTK.Client;
using tochiRes.osbTK.Model;

using Scene3dModel = tochiRes.osbTK.Model.Scene3d;

using OsbExamples.Shared;

namespace OsbExamples.Libraries;

public static class Scene3d
{
    public static void Main()
    {
        Node3d node = tochiRes.osbTK.Client.Runtime.Scene3d.CreateNode(
            new Node3dCreateOptions { Layer = OsbLayer.Foreground, Name = "root3d" }
        );
        Node3d sprite = osb.Storyboarding.CreateStoryboard(sb =>
            sb.CreateSprite(
                    new GeneratorSpriteCreateOptions
                    {
                        Dimension = SceneKind.Scene3d,
                        TexturePath = "sb/dot3d.png",
                        Origin3d = 4,
                    }
                )
                .Node3d!
        );
        Node3d line = tochiRes.osbTK.Client.Runtime.Scene3d.CreateLine("sb/line3d.png");
        Node3d triangle = tochiRes.osbTK.Client.Runtime.Scene3d.CreateTriangle("sb/tri3d.png");
        Node3d mesh = tochiRes.osbTK.Client.Runtime.Scene3d.CreateMesh("mesh3d");
        Camera3d camera = tochiRes.osbTK.Client.Runtime.Scene3d.CreateCamera();
        camera.Position = [new Keyframe3(time: 0, value: [0, 0, 5])];
        camera.NearClip = [new Keyframe1(time: 0, value: 1)];
        camera.FarClip = [new Keyframe1(time: 0, value: 100)];

        Scene3dModel scene = tochiRes.osbTK.Client.Runtime.Scene3d.AddChild(
            new Scene3dAddChildOptions
            {
                Child = sprite,
                Scene = new Scene3dModel(
                    nodes: [node],
                    camera: camera,
                    options: new BakeOptions(endTime: 100)
                ),
            }
        );
        scene = tochiRes.osbTK.Client.Runtime.Scene3d.AddChild(new Scene3dAddChildOptions { Child = line, Scene = scene });
        scene = tochiRes.osbTK.Client.Runtime.Scene3d.AddChild(
            new Scene3dAddChildOptions { Child = triangle, Scene = scene }
        );
        Scene3dModel complete = tochiRes.osbTK.Client.Runtime.Scene3d.AddChild(
            new Scene3dAddChildOptions { Child = mesh, Scene = scene }
        );
        BakedStoryboard baked = tochiRes.osbTK.Client.Runtime.Scene3d.Generate(complete);
        Scene3dTimeRangeResult range = tochiRes.osbTK.Client.Runtime.Scene3d.TimeRange(complete);

        ExampleHelpers.Print(new { sprites = baked.Sprites.Count, range });
    }
}
