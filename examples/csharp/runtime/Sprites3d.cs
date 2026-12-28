// 3D sprites and scene leaves: sprite, triangle, line, mesh, node and object.

using System.Text;

using tochiRes.osbTK.Client;
using tochiRes.osbTK.Client.Runtime;
using tochiRes.osbTK.Model;

using static tochiRes.osbTK.osb;

using Object3dModel = tochiRes.osbTK.Model.Object3d;
using Object3dRuntime = tochiRes.osbTK.Client.Runtime.Object3d;
using Node3dModel = tochiRes.osbTK.Model.Node3d;
using Generator = tochiRes.osbTK.Client.Runtime.Generator;

using OsbExamples;

namespace OsbExamples.Runtime;

public static class Sprites3d
{
    private static string KindOf(object result) =>
        result is Node3dModel node ? node.Kind?.ToString() ?? "null" : result.ToString() ?? "null";

    private static List<int> BytesOf(string text) =>
        Encoding.UTF8.GetBytes(text).Select(value => (int)value).ToList();

    public static void Main()
    {
        using Generator generator = new();

        // Every 3D object is created on a 3D layer and projected through the camera when baked.
        var sprite3d = generator.GetLayer3d("Foreground").CreateSprite("sb/3d.png", 4);

        // Triangles, lines and meshes are drawn with stretched sprites.
        var triangle3d = generator.GetLayer3d("Foreground").CreateTriangle("sb/tri3d.png");
        var line3dNode = generator.GetLayer3d("Foreground").CreateLine("sb/body3d.png");

        var line3dEx = generator
            .GetLayer3d("Foreground")
            .CreateLineEx(
                "sb/body3d.png",
                "sb/edge.png",
                "sb/cap.png",
                null,
                new Layer3dLineExCreateOptions
                {
                    StartThickness = 1,
                    EndThickness = 3,
                    OrientedCaps = true,
                }
            );

        // Meshes take their faces from an OBJ, STL or glTF model.
        var mesh3d = generator.GetLayer3d("Foreground").CreateMesh("mesh");

        // Nodes group objects and pass their transform on to their children.
        var node3d = generator.CreateNode3d(
            new Node3dCreateOptions { Name = "root3d", Layer = OsbLayer.Foreground }
        );

        Node3dModel spriteModel = ExampleHelpers.AsModel<Node3dModel>(sprite3d.Value);
        Node3dModel triangleModel = ExampleHelpers.AsModel<Node3dModel>(triangle3d.Value);
        Node3dModel lineModel = ExampleHelpers.AsModel<Node3dModel>(line3dNode.Value);
        Node3dModel lineExModel = ExampleHelpers.AsModel<Node3dModel>(line3dEx.Value);
        Node3dModel meshModel = ExampleHelpers.AsModel<Node3dModel>(mesh3d.Value);

        using var root = new Object3dRuntime(
            ExampleHelpers.AsModel<Object3dModel>(node3d.Value)
        );

        var object3dWithChild = root.AddChild(spriteModel);
        TimeRangeResult node3dRange = object3dWithChild.TimeRange();
        Object3dState object3dState = object3dWithChild.StateAt(0);

        Object3dState flipped = mesh3d.RotationFlip(
            object3dState,
            new Mesh3dRotationFlipOptions { Flip = true }
        );

        Node3dModel parsedObj = tochiRes.osbTK.Client.Core.Parsing.ParseObj(
            "v 0 0 0\nv 1 0 0\nv 0 1 0\nf 1 2 3\n"
        );

        object parsedStl = ExampleHelpers.Attempt(
            "Parsing.parseStl",
            () => tochiRes.osbTK.Client.Core.Parsing.ParseStl([0])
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
            "Parsing.parseGltf",
            () => tochiRes.osbTK.Client.Core.Parsing.ParseGltf(BytesOf(gltfJson))
        );

        ExampleHelpers.Print(
            new
            {
                created = new
                {
                    sprite = spriteModel.Kind is not null,
                    triangle = triangleModel.Kind is not null,
                    line = lineModel.Kind is not null,
                    lineEx = lineExModel.Kind is not null,
                    mesh = meshModel.Kind is not null,
                },

                node3dRange,
                object3dState,
                flipped,
                parsedObj = parsedObj.Kind,
                parsedStl = KindOf(parsedStl),
                parsedGltf = KindOf(parsedGltf),
            }
        );
    }
}
