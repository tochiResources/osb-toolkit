using Newtonsoft.Json.Linq;

using System.Collections.Generic;
using System.Linq;

using TochiRes.Errors;

using tochiRes.osbTK.Client;
using tochiRes.osbTK.Model;
using Animation = tochiRes.osbTK.Client.Runtime.Animation;
using Generator = tochiRes.osbTK.Client.Runtime.Generator;
using Group = tochiRes.osbTK.Client.Runtime.Group;
using Layer = tochiRes.osbTK.Client.Runtime.Layer;
using Sample = tochiRes.osbTK.Client.Runtime.Sample;
using Sprite = tochiRes.osbTK.Client.Runtime.Sprite;

using Beatmap = tochiRes.osbTK.Model.Beatmap;

using Xunit;

using Entry = global::tochiRes.osbTK.osb;

namespace tochiRes.osbTK.Tests;

/// <summary>
/// The generated SDK surface: typed models and the generated clients driven
/// through the native bridge transport. The golden-corpus case proves the SDK
/// agrees with Rust, TypeScript, C++, Python and the other bindings.
/// </summary>
public partial class SdkTests
{
    [Fact]
    public void ComputesOriginVectorsAndScreenBounds()
    {
        Vector2 origin = tochiRes.osbTK.Client.Core.Origin.GetOriginVector(
            new OriginGetOriginVectorOptions { Origin = OsbOrigin.Centre, Width = 100, Height = 100 }
        );
        Assert.Equal(50.0, origin.X, 6);
        Assert.True(
            tochiRes.osbTK.Client.Core.Origin.InScreenBounds(
                new OriginInScreenBoundsOptions
                {
                    Position = new Vector2 { X = 427, Y = 240 },
                    Size = new Vector2 { X = 100, Y = 100 },
                    Rotation = 0,
                    Origin = new Vector2 { X = 50, Y = 50 },
                }
            )
        );
    }

    [Fact]
    public void MatchesTheEasingAndTimelineGoldenCorpus()
    {
        var corpus = JObject.Parse(
            File.ReadAllText(GoldenPath("helpers", "easing_timeline.json"))
        );
        foreach (var testCase in corpus["easing"]!.Children<JObject>())
        {
            string name = testCase["name"]!.Value<string>()!;
            var input = (JObject)testCase["input"]!;
            JToken actual = name switch
            {
                "amplifyEasing" => Entry.Storyboarding3d.Helpers.Call(
                    "easing.amplifyEasing",
                    input
                ),
                "stretchEasing" => Entry.Storyboarding3d.Helpers.Call(
                    "easing.stretchEasing",
                    input
                ),
                "reverseEasing" => Entry.Storyboarding3d.Helpers.Call(
                    "easing.reverseEasing",
                    input
                ),
                "mirrorEasing" => Entry.Storyboarding3d.Helpers.Call(
                    "easing.mirrorEasing",
                    input
                ),
                "pingPongEasing" => Entry.Storyboarding3d.Helpers.Call(
                    "easing.pingPongEasing",
                    input
                ),
                "sampleEasing" => Entry.Storyboarding3d.Helpers.Call(
                    "easing.sampleEasing",
                    input
                ),
                "sampleBezier" => Entry.Storyboarding3d.Helpers.Call(
                    "easing.sampleBezier",
                    input
                ),
                _ => throw new InvalidOperationException($"unknown easing case {name}"),
            };
            var expected = testCase["expected"]!;
            if (expected is JArray expectedArray)
            {
                Assert.Equal(expectedArray.Count, ((JArray)actual).Count);
                for (int index = 0; index < expectedArray.Count; index++)
                {
                    Assert.Equal(
                        expectedArray[index]!.Value<double>(),
                        ((JArray)actual)[index]!.Value<double>(),
                        6
                    );
                }
            }
            else
            {
                Assert.Equal(expected.Value<double>(), actual.Value<double>(), 6);
            }
        }

        var timeline = (JObject)corpus["timeline"]!["input"]!;
        Assert.Equal(
            corpus["timeline"]!["duration"]!.Value<double>(),
            Entry.Storyboarding3d.Helpers
                .Call("timeline.durationOf", new JObject { ["timeline"] = timeline })
                .Value<double>(),
            6
        );
        var flushed =
            (JObject)Entry.Storyboarding3d.Helpers.Call(
                "timeline.flushTimeline",
                new JObject { ["timeline"] = timeline }
            );
        var expectedClips = (JArray)corpus["timeline"]!["flush"]!["clips"]!;
        var actualClips = (JArray)flushed["clips"]!;
        Assert.Equal(expectedClips.Count, actualClips.Count);
        for (int index = 0; index < expectedClips.Count; index++)
        {
            var expectedKeys = (JArray)expectedClips[index]!["channel"]!["keys"]!;
            var actualKeys = (JArray)actualClips[index]!["channel"]!["keys"]!;
            Assert.Equal(expectedKeys.Count, actualKeys.Count);
            for (int key = 0; key < expectedKeys.Count; key++)
            {
                Assert.Equal(
                    expectedKeys[key]!["time"]!.Value<double>(),
                    actualKeys[key]!["time"]!.Value<double>(),
                    6
                );
            }
        }
    }


    private const string RichOsu =
        "osu file format v14\n\n[General]\nAudioFilename: song.mp3\nMode: 0\n"
        + "[Editor]\nBookmarks: 1000,2500\n"
        + "[Metadata]\nTitle:Test\nArtist:Artist\nCreator:Creator\nVersion:Hard\nBeatmapID:42\nBeatmapSetID:7\n"
        + "[Difficulty]\nHPDrainRate:5\nCircleSize:4\nOverallDifficulty:6\nApproachRate:7\nSliderMultiplier:1.4\nSliderTickRate:1\n"
        + "[Events]\n0,0,\"bg.jpg\",0,0\n2,1000,2500\n"
        + "[TimingPoints]\n0,500,4,2,1,100,1,0\n5000,-50,4,2,1,100,0,0\n"
        + "[HitObjects]\n100,100,1000,1,0\n";

    [Fact]
    public void ParsesOsuFilesAndResolvesOrientationAndLoops()
    {
        string path = Path.Combine(Path.GetTempPath(), $"osbtk-cs-{Guid.NewGuid():N}.osu");
        File.WriteAllText(path, RichOsu);
        try
        {
            Beatmap beatmap = tochiRes.osbTK.Client.Libraries.IO.ImportOsu(path);
            Assert.Equal(42, beatmap.Id);
            Assert.Equal(5, beatmap.HpDrainRate);
            Assert.Equal(new List<double> { 1000, 2500 }, beatmap.Bookmarks);
            Assert.Single(beatmap.Breaks);
            Assert.Equal(100, beatmap.TimingPoints[0].Volume);
        }
        finally
        {
            File.Delete(path);
        }

        var identity = new Matrix4(
            new List<double> { 1, 0, 0, 0, 0, 1, 0, 0, 0, 0, 1, 0, 0, 0, 0, 1 }
        );
        var camera = new Camera3dState(
            aspectRatio: 1,
            dofFocus: 0,
            dofMaxBlur: 0,
            dofRange: 0,
            farClip: 100,
            farFade: 100,
            focusDistance: 1,
            nearClip: 0,
            nearFade: 0,
            resolutionScale: 1,
            viewProjection: identity
        );
        var context = new ProjectionContext(
            camera: camera,
            rotationXyz: new Vector3(),
            spriteScale: new Vector2 { X = 1, Y = 1 },
            w: 1,
            worldScale: new Vector3 { X = 1, Y = 1, Z = 1 },
            wvp: identity
        );
        var orientation = new SpriteOrientation(
            new SpriteOrientationLegacy(
                axis: LegacyAxis.UnitX,
                mode: SpriteOrientationLegacy.ModeEnum.Legacy
            )
        );
        ResolvedSpriteOutput resolved = tochiRes.osbTK.Client.Libraries.Orientation.Resolve(orientation, context);
        Assert.True(double.IsFinite(resolved.Rotation));
        Assert.Equal(1, resolved.Scale.X, 6);

        LoopDetectResult loop = tochiRes.osbTK.Client.Libraries.Loop.Detect(
            new LoopDetectOptions
            {
                Samples = new List<LoopSample>
                {
                    new(0, 0),
                    new(10, 0),
                    new(20, 0),
                    new(30, 0),
                },
                MinPeriod = 10,
                MaxPeriod = 40,
                Tolerance = 0.001,
            }
        );
        Assert.NotNull(loop.Detection);
        Assert.Equal(10, loop.Detection.Period, 6);
    }

    [Fact]
    public void QueriesBeatmapViewsAndMapsetContext()
    {
        Beatmap beatmap = tochiRes.osbTK.Client.Core.Parsing.ParseOsu(RichOsu);
        using var beatmapClient = new tochiRes.osbTK.Client.Runtime.Beatmap(beatmap);
        Assert.Equal(6.0, beatmapClient.DifficultyRange(5, 10, 6, 4), 6);
        Assert.Equal(120.0, beatmapClient.BpmAt(100), 6);
        Assert.Equal(500.0, beatmapClient.BeatDurationAt(100), 6);
        Assert.Equal("Test", ((Beatmap)beatmapClient.Info().Value).Title);
        Assert.Single(beatmapClient.HitObjects().HitObjects);
        Assert.Equal(2, beatmapClient.ControlPoints().ControlPoints.Count);
        Assert.Single(beatmapClient.TimingPoints().TimingPoints);
        Assert.True(beatmapClient.TimingTicks(0, 1000, 4).Ticks.Count >= 5);

        string dir = Path.Combine(Path.GetTempPath(), $"osbtk-mapset-{Guid.NewGuid():N}");
        using Client.Runtime.Generator sb = new();
        try
        {
            LoadBeatmapResult loaded = sb.LoadBeatmap(RichOsu);
            Assert.Equal(1, loaded.HitObjects);
            Assert.Equal(1, sb.BeatmapCount());
            Assert.Equal(1, sb.Beatmaps().Count);
            Assert.Equal(42, ((Beatmap)sb.GetBeatmap("Hard").Value).Id);
            Assert.Single(sb.HitObjects().HitObjects);
            Assert.Equal(2, sb.ControlPoints().ControlPoints.Count);
            Assert.Single(sb.TimingPoints().TimingPoints);
            Assert.True(sb.TimingTicks(0, 1000, 4).Ticks.Count >= 5);

            Directory.CreateDirectory(dir);
            File.WriteAllText(Path.Combine(dir, "easy.osu"), RichOsu.Replace("Version:Hard", "Version:Easy"));
            File.WriteAllText(Path.Combine(dir, "hard.osu"), RichOsu);
            BeatmapsResult mapset = sb.LoadMapset(dir);
            Assert.Equal(2, mapset.Count);
            Assert.True(sb.SelectBeatmap("Hard"));
            Assert.Equal("Hard", sb.Beatmap()!.VarVersion);
            Assert.False(sb.SelectBeatmap("Insane"));
        }
        finally
        {
            if (Directory.Exists(dir))
            {
                Directory.Delete(dir, recursive: true);
            }
        }
    }

    [Fact]
    public void Supports3dRotationLine3dExAndCameraHelpers()
    {
        var cameraInput = new Camera3d(
            farClip: new List<Keyframe1> { new(0, 10) },
            nearClip: new List<Keyframe1> { new(0, 1) },
            position: new List<Keyframe3> { new(0, new List<double> { 0, 0, 5 }) }
        );
        using var cameraClient = new tochiRes.osbTK.Client.Runtime.Camera3d(cameraInput);
        Camera3dState state = cameraClient.StateAt(0);
        Vector4 projected = cameraClient.ToScreenSpace(
            new Camera3dToScreenSpaceOptions
            {
                Camera = state,
                Point = new Vector3(),
                Transform = state.ViewProjection,
            }
        );
        Assert.Equal(427.0, projected.X, 0);
        Assert.Equal(240.0, projected.Y, 0);
        double expected = (2 * 1.0) / (10 + 1 - 0.5 * (10 - 1));
        Assert.Equal(expected, cameraClient.LinearizeZ(state, 0.5), 6);
        Assert.Equal(1.0, cameraClient.OpacityAt(5), 6);

        using Client.Runtime.Generator generator = new();
        var lineClient = generator.GetLayer3d("Foreground").CreateLineEx(
            new Layer3dLineExCreateOptions
            {
                TexturePath = "sb/body.png",
                EdgeSprite = "sb/edge.png",
                CapSprite = "sb/cap.png",
                StartThickness = 1,
                EndThickness = 3,
                OrientedCaps = true,
            }
        );
        Node3d extended = AsModel<Node3d>(lineClient.Value);
        Assert.Equal(Node3dKind.LineEx, extended.Kind);
        Assert.Equal("sb/edge.png", extended.EdgeSprite);
        Assert.Equal(3, extended.EndThickness[0].Value);

        var node = new Node3d(
            drawBelowParent: true,
            orientation: new List<Keyframe4>
            {
                new(0, new List<double> { 0, 0, 0, 1 }),
            },
            rotationX: new List<Keyframe1> { new(0, 0), new(1000, 1) },
            sorter: SorterType.ByIndex,
            sprite: "sb/dot.png"
        );
        var objectModel = Newtonsoft.Json.JsonConvert.DeserializeObject<tochiRes.osbTK.Model.Object3d>(
            Newtonsoft.Json.JsonConvert.SerializeObject(node)
        )!;
        using var objectClient = new tochiRes.osbTK.Client.Runtime.Object3d(objectModel);
        Object3dState objectState = objectClient.StateAt(500);
        Assert.Equal(500, objectState.Time);
        Assert.Equal(0.5, objectState.RotationXyz.X, 6);
        Assert.Equal(0.4667, objectState.RotationBefore.X, 3);
        using var meshClient = new tochiRes.osbTK.Client.Runtime.Mesh3d();
        Object3dState flipped = meshClient.RotationFlip(objectState, new tochiRes.osbTK.Client.Mesh3dRotationFlipOptions { Flip = true });
        Assert.Equal(-0.5, flipped.RotationXyz.X, 6);
    }

    [Fact]
    public void AddsGenericStoryboardSpritesAndLayersAsChildren()
    {
        using Client.Runtime.Generator sb = new();
        Layer runtimeLayer = sb.GetLayer("Foreground");
        runtimeLayer.CreateSprite("sb/dot.png", OsbOrigin.Centre);
        Storyboard storyboard = sb.Storyboard();
        StoryboardLayer genericLayer = storyboard.Layers.Single(entry => entry.Identifier == "Foreground");
        StoryboardSprite genericSprite = genericLayer.Sprites[0];

        using var object2dClient = new tochiRes.osbTK.Client.Runtime.Object2d(
            new tochiRes.osbTK.Model.Object2d(name: "root")
        );
        var scene2dRoot = object2dClient.AddChildren([
            new Node2dChild(genericSprite),
            new Node2dChild(genericLayer),
        ]);
        var scene2dModel = new Scene2d(root: AsModel<Node2d>(scene2dRoot.Value));
        Assert.Equal(
            new[] { 0, 1 },
            scene2dModel.Root.Children.Select(child => child.Index).ToArray()
        );
        Assert.Equal("sb/dot.png", scene2dModel.Root.Children[0].Sprite.TexturePath);
        Assert.Equal(OsbLayer.Foreground, scene2dModel.Root.Children[1].Layer);
        Assert.Single(scene2dModel.Root.Children[1].Children);
        using Client.Runtime.Generator sceneGenerator = new();
        Storyboard baked2d = sceneGenerator.GenerateScene(new Scene(scene2d: scene2dModel));
        Assert.Contains(
            baked2d.Layers.SelectMany(entry => entry.Sprites),
            entry => entry.TexturePath == "sb/dot.png"
        );

        using var node2dClient = new tochiRes.osbTK.Client.Runtime.Node2d(
            new Node2d(name: "root")
        );
        var node2dWithChild = node2dClient.AddChild(new Node2dChild(genericSprite));
        Assert.Single(AsModel<Node2d>(node2dWithChild.Value).Children);
        var object2dWithChild = object2dClient.AddChildren([new Node2dChild(genericLayer)]);
        Assert.Single(AsModel<Node2d>(object2dWithChild.Value).Children[0].Children);

        using var object3dClient = new tochiRes.osbTK.Client.Runtime.Object3d(
            new tochiRes.osbTK.Model.Object3d(kind: Node3dKind.Group)
        );
        var scene3dRoot = object3dClient.AddChildren([
            new Node3dChild(genericSprite),
            new Node3dChild(genericLayer),
        ]);
        var scene3dModel = new Scene3d(
            nodes: [.. (AsModel<Node3d>(scene3dRoot.Value).Children ?? [])],
            options: new BakeOptions(endTime: 0)
        );
        Assert.Equal(2, scene3dModel.Nodes.Count);
        Assert.Equal(Node3dKind.Sprite, scene3dModel.Nodes[0].Kind);
        Assert.Equal("sb/dot.png", scene3dModel.Nodes[0].Sprite);
        Assert.Equal(Node3dKind.Group, scene3dModel.Nodes[1].Kind);
        Assert.True(scene3dModel.Nodes[1].ChildrenInheritLayer.GetValueOrDefault());
        Assert.Single(scene3dModel.Nodes[1].Children);
        Storyboard baked3d = sceneGenerator.GenerateScene(new Scene(scene3d: scene3dModel));
        Assert.Contains(
            baked3d.Layers.SelectMany(entry => entry.Sprites),
            entry => entry.TexturePath == "sb/dot.png"
        );

        using var node3dClient = new tochiRes.osbTK.Client.Runtime.Node3d(
            new Node3d(kind: Node3dKind.Group)
        );
        var node3dWithChild = node3dClient.AddChildren([new Node3dChild(genericSprite)]);
        Assert.Equal(Node3dKind.Sprite, AsModel<Node3d>(node3dWithChild.Value).Children[0].Kind);
        var object3dWithChild = object3dClient.AddChild(new Node3dChild(genericLayer));
        Assert.Equal(Node3dKind.Group, AsModel<Node3d>(object3dWithChild.Value).Children[0].Kind);
        var cameraChild = new Node3d(isCamera: true);
        using var fresh3d = new tochiRes.osbTK.Client.Runtime.Node3d(new Node3d());
        Assert.ThrowsAny<Exception>(() => fresh3d.AddChildren([new Node3dChild(cameraChild)]));
    }

    [Fact]
    public void ExposesReadOnlyIndexesAndSortIndex()
    {
        using Client.Runtime.Generator sb = new();
        Layer layer = sb.GetLayer("Foreground");
        Sprite first = layer.CreateSprite("sb/first.png", OsbOrigin.Centre);
        Sprite second = layer.CreateSprite("sb/second.png", OsbOrigin.Centre);
        Assert.Equal(0, first.Info().Index);
        Assert.Equal(1, second.Info().Index);
        SpritesResult listed = layer.Sprites();
        Assert.Equal(new[] { 0, 1 }, listed.Sprites.Select(sprite => sprite.Index).ToArray());
        Storyboard storyboard = sb.Storyboard();
        for (int layerIndex = 0; layerIndex < storyboard.Layers.Count; layerIndex++)
        {
            StoryboardLayer storyboardLayer = storyboard.Layers[layerIndex];
            Assert.Equal(layerIndex, storyboardLayer.Index);
            for (int spriteIndex = 0; spriteIndex < storyboardLayer.Sprites.Count; spriteIndex++)
            {
                Assert.Equal(spriteIndex, storyboardLayer.Sprites[spriteIndex].Index);
            }
        }

        Node2d node = new Node2d(name: "root");
        Assert.Equal(0, node.Index);
        Assert.Null(JObject.FromObject(node)["index"]);
        Node2d parsed = Newtonsoft.Json.JsonConvert.DeserializeObject<Node2d>(
            "{\"index\":3,\"name\":\"n\"}"
        )!;
        Assert.Equal(3, parsed.Index);

        Node3d group = new Node3d(
            kind: Node3dKind.Group,
            sorter: SorterType.ByIndex,
            children:
            [
                new Node3d(sprite: "sb/low.png", sortIndex: 1),
                new Node3d(sprite: "sb/high.png", sortIndex: 5),
            ]
        );
        using Client.Runtime.Generator generator = new();
        Storyboard baked = generator.GenerateScene(
            new Scene(scene3d: new Scene3d(nodes: [group], options: new BakeOptions(endTime: 0)))
        );
        Assert.Equal(
            new[] { "sb/high.png", "sb/low.png" },
            baked.Layers
                .SelectMany(layer => layer.Sprites)
                .Select(sprite => sprite.TexturePath)
                .ToArray()
        );
    }

}
