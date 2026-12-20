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
    public void EditsSpriteCommandsStatsBoundsAndState()
    {
        using Client.Runtime.Generator sb = new();
        Client.Runtime.Sprite sprite = sb
            .GetLayer("Foreground")
            .CreateSprite("sb/dot.png", OsbOrigin.Centre, new Vector2 { X = 320, Y = 240 });
        sprite.Move(0, 1000, new Vector2 { X = 0, Y = 0 }, new Vector2 { X = 100, Y = 0 });
        sprite.Command(
            new CommandOptions
            {
                Kind = CommandRequestKind.Fade,
                StartTime = 0,
                EndTime = 1000,
                Easing = new CubicBezierEasing { X1 = 0.42, Y1 = 0.0, X2 = 0.58, Y2 = 1.0 },
                Start = 0.0,
                End = 1.0,
            }
        );
        Assert.Equal(50.0, sprite.PositionAt(500).X, 4);
        SpriteCommandsResult commands = sprite.Commands();
        Assert.Equal(2, commands.Commands.Count);
        StoryboardCommand fade = commands.Commands.Single(command => command.Kind == StoryboardCommandKind.Fade);
        Assert.Equal(0.42, fade.Easing.GetCubicBezierEasing().X1);
        Assert.Equal(1.0, fade.Easing.GetCubicBezierEasing().Y2);
        SpriteCommandStats stats = sprite.CommandStats();
        Assert.Equal(2, stats.CommandCount);
        Assert.Equal(2.0, stats.CommandCost);
        Assert.True(stats.HasMoveCommand);
        Assert.True(stats.HasFadeCommand);
        Assert.True(sprite.IsActive(500));
        Assert.False(sprite.IsActive(1500));
        TimeRangeResult range = sprite.TimeRange();
        Assert.Equal(0.0, range.Start);
        Assert.Equal(1000.0, range.End);
        Assert.True(
            sprite.InScreenBounds(
                new SpriteBoundsOptions
                {
                    Time = 500,
                    Size = new Vector2 { X = 100, Y = 100 },
                }
            )
        );
        SpriteInfo updated = sprite.SetInitialState(
            new SpriteInitialStateOptions
            {
                Name = "Dot",
                TexturePath = "sb/new.png",
                Position = new Vector2 { X = 10, Y = 20 },
                Exclude = true,
                CommandSplitThreshold = 5,
                Opacity = 0.5,
            }
        );
        Assert.Equal("Dot", updated.Name);
        Assert.Equal("sb/new.png", updated.TexturePath);
        Assert.True(updated.Exclude);
        Assert.Equal(5.0, updated.CommandSplitThreshold);
        sprite.SetName("Renamed");
        sprite.SetExclude(false);
        SpriteInfo info = sprite.Info();
        Assert.Equal("Renamed", info.Name);
        Assert.False(info.Exclude);
        Assert.True(
            sprite.ClearCommands(
                new SpriteClearCommandsOptions
                {
                    Kind = StoryboardCommandKind.Fade,
                    FromTime = 200,
                    ToTime = 800,
                    CleanCut = true,
                }
            )
        );
        SpriteCommandStats afterCut = sprite.CommandStats();
        Assert.Equal(2, afterCut.ByKind.Single(entry => entry.Kind == StoryboardCommandKind.Fade).Count);
        Assert.True(sprite.ClearAllCommands());
        Assert.Empty(sprite.Commands().Commands);
    }

    [Fact]
    public void SamplesAnimationsAndLoopGroups()
    {
        using Client.Runtime.Generator sb = new();
        Animation sprite = sb
            .GetLayer("Foreground")
            .CreateAnimation(
                "sb/frame.png",
                4,
                50,
                OsbLoopType.LoopForever,
                OsbOrigin.Centre,
                new Vector2 { X = 320, Y = 240 }
            );
        sprite.StartLoopGroup(0, 3).Fade(0, 100, 0, 1).EndGroup();

        Assert.Equal(4, sprite.Info().Animation!.Frames);
        Assert.Equal(OsbLoopType.LoopForever, sprite.Info().Animation.LoopType);
        Assert.Equal(1, sprite.Info().LoopCount);
        Assert.Equal(200.0, sprite.LoopDuration());
        Assert.Equal("sb/frame2.png", sprite.TexturePathAt(100));
        Assert.Equal(300, sprite.EndTime());
        Assert.Equal(4, sb.GetLayer("Foreground").Sprites().Sprites[0].Animation!.Frames);

        Client.Runtime.Sample sample = sb
            .GetLayer("Pass")
            .CreateSample("audio/hit.wav", 100, 80);
        sample.SetExclude(true);
        SampleInfo sampleInfo = sample.Info();
        Assert.Equal("audio/hit.wav", sampleInfo.Path);
        Assert.Equal(80.0, sampleInfo.Volume);
        Assert.True(sampleInfo.Exclude);
        Assert.True(sb.GetLayer("Pass").Samples().Samples[0].Exclude);
    }

    [Fact]
    public void LoadsAndQueriesABeatmap()
    {
        using Client.Runtime.Generator sb = new();
        sb.LoadBeatmap(
            "osu file format v14\n\n[General]\nAudioFilename: song.mp3\nMode: 0\n"
                + "[TimingPoints]\n0,500,4,2,1,100,1,0\n"
                + "[HitObjects]\n256,192,1000,1,0\n"
        );
        Assert.Equal("song.mp3", sb.Beatmap()!.AudioFilename);
        Assert.Equal(120.0, sb.TimingPointAt(1500).Bpm);
    }

    [Fact]
    public void SurfacesNativeErrorsAsSdkExceptions()
    {
        osbTKException error = Assert.Throws<osbTKException>(() =>
            Entry.Storyboarding.CreateStoryboard(sb =>
            {
                sb.CreateAudio().Fft("does-not-exist.wav");
            })
        );
        Assert.IsAssignableFrom<TochiResException>(error);
        Assert.Equal(ErrorCodes.NativeCallFailed, error.Code);
        Assert.Equal("native", error.Category);
    }

    [Fact]
    public void ExposesTheStoryboardFacade()
    {
        using Client.Runtime.Generator sb = new();
        Layer layer = sb.GetLayer("Foreground");
        Sprite sprite = layer
            .CreateSprite("sb/dot.png", OsbOrigin.Centre)
            .Move(OsbEasing.None, 0, 1000, new Vector2 { X = 0, Y = 0 }, new Vector2 { X = 100, Y = 0 })
            .Fade(0, 1.0);
        Assert.Equal(50.0, sprite.PositionAt(500).X, 4);

        layer.CreateSample("sb/hit.ogg", 1000, 80);

        FftResult fft = sb.GetFft(0, 8);
        Assert.Equal(8, fft.Magnitudes.Count);
    }

    [Fact]
    public void NestsGroupsThroughTheFacade()
    {
        using Client.Runtime.Generator sb = new();
        Layer group = sb.GetLayer("Group");
        group.CreateSprite("sb/group.png", OsbOrigin.Centre);
        Group child = group.CreateGroup();
        child.CreateSprite("sb/child.png", OsbOrigin.Centre);
        child.ReverseDepth(true).AddIndex(3).AddIndex(-1);

        GroupIndexesResult indexes = child.Indexes();
        Assert.Equal(3.0, indexes.Highest);
        Assert.Equal(-1.0, indexes.Lowest);
        Assert.Equal(2, sb.SpriteCount());

        child.Discard();
        Assert.Equal(1, sb.SpriteCount());
    }

    [Fact]
    public void Storyboarding3dReusesTheStoryboardingSurface()
    {
        Beatmap beatmap = Entry.Storyboarding3d.ParseOsu(
            "osu file format v14\n\n[General]\nAudioFilename: song.mp3\nMode: 0\n"
                + "[TimingPoints]\n0,500,4,2,1,100,1,0\n"
                + "[HitObjects]\n256,192,1000,1,0\n"
        );
        Assert.Equal("song.mp3", beatmap.AudioFilename);

        using Client.Runtime.Generator sb = new();
        Sprite sprite = sb
            .GetLayer("Foreground")
            .CreateSprite("sb/dot.png", OsbOrigin.Centre);
        sprite.Move(0, 1000, new Vector2 { X = 0, Y = 0 }, new Vector2 { X = 100, Y = 0 });

        Assert.Equal(50.0, sprite.PositionAt(500).X, 4);
        Assert.Equal(1, sb.SpriteCount());
    }

    [Fact]
    public void BakesATyped2dScene()
    {
        using var sceneClient = new tochiRes.osbTK.Client.Runtime.Scene2d();
        var rootClient = sceneClient.CreateNode(new Node2dCreateOptions { Name = "root" });
        var spriteClient = sceneClient.GetLayer2d("Foreground").CreateSprite(new Layer2dSpriteCreateOptions { Origin = OsbOrigin.Centre, TexturePath = "sb/dot.png" }
        );
        var lineClient = sceneClient.GetLayer2d("Foreground").CreateLine(new Layer2dLineCreateOptions
            {
                TexturePath = "sb/line.png",
                Origin = OsbOrigin.CentreLeft,
                BitmapSize = [100, 100],
            }
        );
        var triangleClient = sceneClient.GetLayer2d("Foreground").CreateTriangle(new Layer2dTriangleCreateOptions
            {
                TexturePath = "sb/tri.png",
                Origin = OsbOrigin.TopLeft,
                BitmapSize = [100, 100],
            }
        );
        var meshClient = sceneClient.GetLayer2d("Foreground").CreateMesh(new Layer2dMeshCreateOptions
            {
                TexturePath = "sb/mesh.png",
                Origin = OsbOrigin.TopLeft,
                BitmapSize = [100, 100],
            }
        );
        Node2d sprite = AsModel<Node2d>(spriteClient.Value);
        Node2d line = AsModel<Node2d>(lineClient.Value);
        Node2d triangle = AsModel<Node2d>(triangleClient.Value);
        Node2d mesh = AsModel<Node2d>(meshClient.Value);
        Assert.NotNull(line.Line);
        Assert.NotNull(triangle.Triangle);
        mesh.Mesh.Vertices =
        [
            new Vector2 { X = 0, Y = 0 },
            new Vector2 { X = 100, Y = 0 },
            new Vector2 { X = 0, Y = 100 },
        ];
        mesh.Mesh.Faces = [new MeshFace { Indices = [0, 1, 2] }];
        var rootObject = new tochiRes.osbTK.Client.Runtime.Object2d(
            new tochiRes.osbTK.Model.Object2d(name: "root")
        );
        var withSprite = rootObject.AddChild(sprite);
        var withLine = withSprite.AddChild(line);
        var withTriangle = withLine.AddChild(triangle);
        var withMesh = withTriangle.AddChild(mesh);
        var sceneModel = new Scene2d(root: AsModel<Node2d>(withMesh.Value));
        Assert.NotNull(new tochiRes.osbTK.Client.Runtime.Scene2d(sceneModel).TimeRange());
        using Client.Runtime.Generator generator = new();
        Storyboard storyboard = generator.GenerateScene(new Scene(scene2d: sceneModel));
        Assert.Equal(6, storyboard.Layers.SelectMany(layer => layer.Sprites).Count());
    }

    [Fact]
    public void BakesTheSharedGoldenCorpus()
    {
        JObject corpus = JObject.Parse(File.ReadAllText(GoldenCorpusPath()));
        int cases = 0;
        foreach (JToken testCase in (JArray)corpus["cases"]!)
        {
            Scene3d scene = testCase["input"]!.ToObject<Scene3d>()!;
            using Client.Runtime.Generator generator = new();
            Storyboard baked = generator.GenerateScene(new Scene(scene3d: scene));
            List<StoryboardSprite> sprites = baked.Layers.SelectMany(layer => layer.Sprites).ToList();
            JToken expect = testCase["expect"]!;

            if (expect["spriteCount"] is not null)
            {
                Assert.Equal(expect["spriteCount"]!.Value<int>(), sprites.Count);
            }
            if (expect["firstSpritePath"] is not null)
            {
                Assert.Equal(expect["firstSpritePath"]!.Value<string>(), sprites[0].TexturePath);
            }
            cases++;
        }

        Assert.True(cases > 0, "the golden corpus must have cases");
    }

    [Fact]
    public void BakesATypedSceneAndEvaluatesCustomEasing()
    {
        using var sceneClient = new tochiRes.osbTK.Client.Runtime.Scene3d();
        var nodeClient = sceneClient.CreateNode();
        var spriteClient = sceneClient.GetLayer3d("Foreground").CreateSprite(new Layer3dSpriteCreateOptions { TexturePath = "sb/dot.png", Origin = 4 }
        );
        Node3d spriteModel = AsModel<Node3d>(spriteClient.Value);
        Scene3d scene = new(
            nodes: [spriteModel],
            options: new BakeOptions(endTime: 0)
        );
        Assert.NotNull(nodeClient.Value);
        var added = new tochiRes.osbTK.Client.Runtime.Object3d(
            new tochiRes.osbTK.Model.Object3d(kind: Node3dKind.Group)
        ).AddChild(spriteModel);
        Assert.Single(AsModel<Node3d>(added.Value).Children ?? []);
        Assert.NotNull(new tochiRes.osbTK.Client.Runtime.Scene3d(scene).TimeRange());
        using Client.Runtime.Generator generator = new();
        Storyboard baked = generator.GenerateScene(new Scene(scene3d: scene));
        List<StoryboardSprite> sprites = baked.Layers.SelectMany(layer => layer.Sprites).ToList();
        Assert.Single(sprites);
        Assert.Equal("sb/dot.png", sprites[0].TexturePath);
        Assert.NotEmpty(sprites[0].Commands);

        CubicBezierEasing ease = new() { X1 = 0.42, Y1 = 0.0, X2 = 0.58, Y2 = 1.0 };
        Assert.Equal(0.0, tochiRes.osbTK.Client.Core.Easing.EasingValue(0.0, ease), 6);
        Assert.Equal(1.0, tochiRes.osbTK.Client.Core.Easing.EasingValue(1.0, ease), 6);
    }

    [Fact]
    public void DrivesTheCurveLibrary()
    {
        CurveSpec curve = new(
            kind: CurveKind.Linear,
            points: [new Vector2 { X = 0, Y = 0 }, new Vector2 { X = 100, Y = 0 }]
        );
        Assert.Equal(100.0, tochiRes.osbTK.Client.Core.Curve.Length(curve), 6);
        Assert.Equal(50.0, tochiRes.osbTK.Client.Core.Curve.Point(curve, 0.5).X, 6);
        Assert.Equal(3, tochiRes.osbTK.Client.Core.Curve.Sample(curve, 3).Points.Count);
        Assert.Equal(100.0, tochiRes.osbTK.Client.Core.Curve.BoundingBox(curve).Max.X, 6);
        Assert.Equal(0.0, tochiRes.osbTK.Client.Core.Curve.Normal(curve, 0.5).X, 6);
        Assert.Equal(0.0, tochiRes.osbTK.Client.Core.Curve.Curvature(curve, 0.5), 6);
        Assert.Equal(10.0, tochiRes.osbTK.Client.Core.Curve.DistanceTo(curve, new Vector2 { X = 50, Y = 10 }), 6);
        Assert.Equal(2, tochiRes.osbTK.Client.Core.Curve.Offset(curve, 5.0).Points.Count);

        PointListResult simplified = tochiRes.osbTK.Client.Core.Curve.Simplify(
            [
                new Vector2 { X = 0, Y = 0 },
                new Vector2 { X = 1, Y = 0.05 },
                new Vector2 { X = 2, Y = 0 },
                new Vector2 { X = 3, Y = 0 },
            ],
            0.1
        );
        Assert.Equal(2, simplified.Points.Count);

        Assert.Equal(3, tochiRes.osbTK.Client.Core.Curve.Arc(new Vector2 { X = 0, Y = 0 }, 10, 0, 180, 3).Points.Count);
        Assert.Equal(4, tochiRes.osbTK.Client.Core.Curve.Ellipse(new Vector2 { X = 0, Y = 0 }, 4, 2, 4).Points.Count);
        Vector2 hit = tochiRes.osbTK.Client.Core.Curve.LineIntersect(
            new Vector2 { X = 0, Y = 0 },
            new Vector2 { X = 10, Y = 10 },
            new Vector2 { X = 0, Y = 10 },
            new Vector2 { X = 10, Y = 0 }
        );
        Assert.Equal(5.0, hit.X, 6);
    }

}
