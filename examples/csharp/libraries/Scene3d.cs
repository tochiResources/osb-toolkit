// 3D scene value library: nodes, sprites, lines, triangles, meshes and baking.

using tochiRes.osbTK;
using tochiRes.osbTK.Client;
using tochiRes.osbTK.Model;

using Object3dModel = tochiRes.osbTK.Model.Object3d;
using Scene3dModel = tochiRes.osbTK.Model.Scene3d;
using StoryboardModel = tochiRes.osbTK.Model.Storyboard;
using Scene3dRuntime = tochiRes.osbTK.Client.Runtime.Scene3d;
using Node3dModel = tochiRes.osbTK.Model.Node3d;
using Generator = tochiRes.osbTK.Client.Runtime.Generator;

using OsbExamples;

namespace OsbExamples.Libraries;

public static class Scene3d
{
    public static void Main()
    {
        using Generator generator = new();
        using Scene3dRuntime sceneClient = new();

        // A 3D scene is a tree of nodes; each passes its transform on to its children.
        var node = sceneClient.CreateNode(OsbLayer.Foreground, "root3d");

        // Leaves come from one of the scene's 3D layers and are projected through the camera when
        // baked.
        var sprite = sceneClient.GetLayer3d("main").CreateSprite("sb/dot3d.png", 4);
        var line = sceneClient.GetLayer3d("main").CreateLine("sb/line3d.png");
        var triangle = sceneClient.GetLayer3d("main").CreateTriangle("sb/tri3d.png");
        var mesh = sceneClient.GetLayer3d("main").CreateMesh("mesh3d");

        using var root = new tochiRes.osbTK.Client.Runtime.Object3d(
            new Object3dModel(
                kind: ExampleHelpers.AsModel<Node3dModel>(node.Value).Kind,
                children: [ExampleHelpers.AsModel<Node3dModel>(node.Value)]
            )
        );

        var withChildren = root
            .AddChild(ExampleHelpers.AsModel<Node3dModel>(sprite.Value))
            .AddChild(ExampleHelpers.AsModel<Node3dModel>(line.Value))
            .AddChild(ExampleHelpers.AsModel<Node3dModel>(triangle.Value))
            .AddChild(ExampleHelpers.AsModel<Node3dModel>(mesh.Value));

        List<Node3dModel> nodes = ExampleHelpers
            .AsModel<Object3dModel>(withChildren.Value)
            .Children;

        Scene3dModel model = new(
            nodes: nodes,
            options: new BakeOptions(endTime: 100)
        );

        using var bound = new Scene3dRuntime(model);
        TimeRangeResult range = bound.TimeRange();

        // Bake the scene into storyboard sprites.
        StoryboardModel baked = generator.GenerateScene(new Scene(scene3d: model));

        ExampleHelpers.Print(
            new
            {
                sprites = baked.Layers.Sum(layer => layer.Sprites.Count),
                range,
            }
        );
    }
}
