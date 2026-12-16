// 3D scene value clients: sprite, triangle, line, mesh, node and object.

using System.Text;

using tochiRes.osbTK.Client;
using tochiRes.osbTK.Client.Runtime;
using tochiRes.osbTK.Model;

using static tochiRes.osbTK.osb;

using Node3dModel = tochiRes.osbTK.Model.Node3d;

using OsbExamples.Shared;

namespace OsbExamples.Runtime;

public static class ValueClients3d
{
    public static void Main()
    {
        Node3dModel sprite3d = Storyboarding.CreateStoryboard(sb =>
            sb.CreateSprite(
                    new GeneratorSpriteCreateOptions
                    {
                        Dimension = SceneKind.Scene3d,
                        TexturePath = "sb/3d.png",
                        Origin3d = 4,
                    }
                )
                .Node3d!
        );
        Node3dModel triangle3d = Triangle3d.Create(
            new Triangle3dCreateOptions { TexturePath = "sb/tri3d.png" }
        );
        Node3dModel line3dNode = Line3d.Create(
            new Line3dCreateOptions { TexturePath = "sb/body3d.png" }
        );
        Node3dModel line3dEx = Line3d.CreateEx(
            new Line3dExCreateOptions
            {
                TexturePath = "sb/body3d.png",
                EdgeSprite = "sb/edge.png",
                CapSprite = "sb/cap.png",
                StartThickness = 1,
                EndThickness = 3,
                OrientedCaps = true,
            }
        );
        Node3dModel mesh3d = Mesh3d.Create(new Mesh3dCreateOptions { Name = "mesh" });

        Node3dModel node3d = tochiRes.osbTK.Client.Runtime.Node3d.Create(
            new Node3dCreateOptions { Name = "root3d", Layer = OsbLayer.Foreground }
        );
        Node3dModel node3dWithChild = tochiRes.osbTK.Client.Runtime.Node3d.AddChild(
            new Node3dAddChildOptions { Child = sprite3d, Node = node3d }
        );
        TimeRangeResult node3dRange = tochiRes.osbTK.Client.Runtime.Node3d.TimeRange(node3dWithChild);
        Node3dModel object3dWithChild = Object3d.AddChild(
            new Node3dAddChildOptions { Child = sprite3d, Node = node3d }
        );
        Object3dState object3dState = Object3d.StateAt(
            new Object3dStateOptions { Node = object3dWithChild, Time = 0 }
        );
        Object3dState flipped = Object3d.RotationFlip(
            new Object3dRotationFlipOptions { State = object3dState, Flip = true }
        );
        Node3dModel parsedObj = Object3d.ParseObj("v 0 0 0\nv 1 0 0\nv 0 1 0\nf 1 2 3\n");
        object parsedStl = ExampleHelpers.Attempt(
            "Object3d.parseStl",
            () => Object3d.ParseStl(new List<int> { 0 })
        );
        string gltfJson = """
            {
              "asset": { "version": "2.0" },
              "scenes": [{ "nodes": [0] }],
              "nodes": [{ "mesh": 0 }],
              "meshes": [{ "primitives": [{ "attributes": { "POSITION": 0 } }] }],
              "buffers": [{
                "byteLength": 36,
                "uri": "data:application/octet-stream;base64,AAAAAAAAAAAAAAAAAACAPwAAAAAAAAAAAAAAAAAAgD8AAAAAAA=="
              }],
              "bufferViews": [{ "buffer": 0, "byteOffset": 0, "byteLength": 36 }],
              "accessors": [{ "bufferView": 0, "componentType": 5126, "count": 3, "type": "VEC3" }]
            }
            """;
        object parsedGltf = ExampleHelpers.Attempt(
            "Object3d.parseGltf",
            () => Object3d.ParseGltf(Encoding.UTF8.GetBytes(gltfJson).Select(b => (int)b).ToList())
        );

        ExampleHelpers.Print(
            new
            {
                created = new
                {
                    sprite = sprite3d.Kind,
                    triangle = triangle3d.Kind,
                    line = line3dNode.Kind,
                    lineEx = line3dEx.Kind,
                    mesh = mesh3d.Kind,
                },
                node3dRange,
                object3dState,
                flipped,
                parsedObj = parsedObj.Kind,
                parsedStl,
                parsedGltf,
            }
        );
    }
}
