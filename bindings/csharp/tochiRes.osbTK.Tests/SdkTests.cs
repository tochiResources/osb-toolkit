using Newtonsoft.Json.Linq;

using System.Collections.Generic;
using System.Linq;

using TochiRes.Errors;

using tochiRes.osbTK.Client;
using tochiRes.osbTK.Client.Runtime;
using tochiRes.osbTK.Model;

using Beatmap = tochiRes.osbTK.Model.Beatmap;

using Xunit;

using Entry = global::tochiRes.osbTK.osb;

namespace tochiRes.osbTK.Tests;

/// <summary>
/// The generated SDK surface: typed models and the generated clients driven
/// through the native bridge transport. The golden-corpus case proves the SDK
/// agrees with Rust, TypeScript, C++, Python and the other bindings.
/// </summary>
public class SdkTests
{
    [Fact]
    public void ExposesTheNativeVersion() => Assert.False(string.IsNullOrEmpty(Entry.Version));

    [Fact]
    public void ExposesTheGeneratedSceneObjectAndTextSurfaces()
    {
        SceneNodeValue sprite = Entry.GeneratorClient.CreateSprite(SceneKind.Scene3d, "sb/dot.png");
        Assert.Equal(Node3dKind.Sprite, sprite.Node3d.Kind);
        var scene = new SceneInput
        {
            Scene3d = new Scene3dInput(
                nodes: new List<Node3dInput> { sprite.Node3d }
            ),
        };
        Storyboard storyboard = Entry.GeneratorClient.GenerateScene(scene);
        Assert.NotEmpty(storyboard.Layers);

        Node3dInput mesh = Entry.Object3d.ParseObj(
            "v 0 0 0\nv 1 0 0\nv 0 1 0\nf 1 2 3\n"
        );
        Assert.Equal(Node3dKind.Mesh, mesh.Kind);
        Assert.Equal(3, mesh.Vertices.Count);

        var atlas = new GlyphAtlasInput(
            glyphs: new Dictionary<string, GlyphInput>
            {
                ["a"] = new GlyphInput(sprite: "sb/a.png", width: 10, height: 10),
            },
            lineHeight: 10
        );
        TextLayoutResult layout = Entry.Text.Layout(atlas, "a");
        Assert.Single(layout.Glyphs);
    }

    [Fact]
    public void ParsesABeatmapIntoTheTypedModel()
    {
        Beatmap beatmap = Entry.Parsing.ParseOsu(
            "osu file format v14\n\n[General]\nAudioFilename: song.mp3\nMode: 0\n"
                + "[TimingPoints]\n0,500,4,2,1,100,1,0\n"
                + "[HitObjects]\n256,192,1000,1,0\n"
        );
        Assert.Equal("song.mp3", beatmap.AudioFilename);
        Assert.Equal(120.0, beatmap.TimingPoints[0].Bpm);
        Assert.Equal(HitObjectKind.Circle, beatmap.HitObjects[0].Kind);
    }

    [Fact]
    public void AppliesEasing() => Assert.Equal(0.25, Entry.Core.ApplyEasing(Easing.InQuad, 0.5), 6);

    [Fact]
    public void DrivesTheStoryboardThroughTheGeneratedClient()
    {
        using Entry.Storyboarding.Runtime runtime = new();
        Sprite sprite = runtime
            .Layer("Foreground")
            .CreateSprite("sb/dot.png", OsbOrigin.Centre);
        sprite.Move(0, 1000, new Vector2 { X = 0, Y = 0 }, new Vector2 { X = 100, Y = 0 });
        sprite.FlipH(0, 1000);
        sprite.FlipV(0, 1000);

        Assert.Equal(50.0, sprite.PositionAt(500).X, 4);
        Assert.True(sprite.FlipHAt(500));
        Assert.True(sprite.FlipVAt(500));
        Assert.Equal(1, runtime.SpriteCount);
    }

    [Fact]
    public void ReadsBackTheBuiltStoryboard()
    {
        using Entry.Storyboarding.Runtime runtime = new();
        Sprite sprite = runtime
            .Layer("Foreground")
            .CreateSprite("sb/dot.png", OsbOrigin.Centre);
        sprite.Fade(0, 1000, 0, 1);

        Storyboard storyboard = runtime.Storyboard;
        StoryboardLayer foreground = storyboard.Layers.Single(layer => layer.Identifier == "Foreground");
        Assert.Equal("sb/dot.png", foreground.Sprites[0].TexturePath);
        Assert.Equal(StoryboardCommandKind.Fade, foreground.Sprites[0].Commands[0].Kind);
    }

    [Fact]
    public void AnimatesAndSamplesASpriteAnchor()
    {
        using Entry.Storyboarding.Runtime runtime = new();
        Sprite sprite = runtime
            .Layer("Foreground")
            .CreateSprite("sb/dot.png", OsbOrigin.Centre);
        sprite.Anchor(
            Easing.None,
            0,
            1000,
            new Vector2 { X = 0, Y = 0 },
            new Vector2 { X = 100, Y = 50 }
        );

        Assert.Equal(50.0, sprite.AnchorAt(500).X, 4);
        Assert.Equal(25.0, sprite.AnchorAt(500).Y, 4);

        sprite.SetAnchor(new Vector2 { X = 7, Y = 8 });
        Assert.Equal(7.0, sprite.AnchorAt(0).X, 4);
        Assert.Equal(8.0, sprite.AnchorAt(0).Y, 4);
    }

    [Fact]
    public void ConfiguresGeneratorContextRandomFftAndAuthoringHelpers()
    {
        using Entry.Storyboarding.Runtime runtime = new();
        GeneratorContextInfo configured = runtime.Generator.ConfigureContext(
            new GeneratorContextOptions
            {
                Name = "Effect",
                BaseName = "base",
                StoryboardFolder = "sb",
                Multithreaded = true,
                RandomSeed = 42,
            }
        );
        Assert.Equal("Effect", configured.Name);
        Assert.Equal("base", configured.BaseName);
        Assert.Equal("sb", configured.StoryboardFolder);
        Assert.True(configured.Multithreaded);
        Assert.Equal(42, configured.RandomSeed);

        Assert.Equal(99, runtime.Generator.Seed(99).Seed);
        Assert.Equal(99, runtime.Generator.RandomSeed().Seed);
        long first = runtime.Generator.RandomInt(new RandomIntOptions { Min = 0, Max = 1000 }).Value;
        runtime.Generator.Seed(99);
        long second = runtime.Generator.RandomInt(new RandomIntOptions { Min = 0, Max = 1000 }).Value;
        Assert.Equal(first, second);

        Assert.Equal(1000.0, runtime.Generator.GetFftFrequency(new FftFrequencyOptions { CustomFrequency = 1000 }));
        Assert.Equal(2000.0, runtime.Audio.GetFftFrequency(new FftFrequencyOptions { CustomFrequency = 2000 }));
        FftResult fft = runtime.Generator.GetFft(
            new GetFftOptions
            {
                Time = 0,
                Magnitudes = 4,
                FloatingPointValues = 16,
                LengthMultiplier = 2,
            }
        );
        Assert.Equal(8, fft.Magnitudes.Count);

        runtime.Generator.AddDependency("dep.txt");
        Assert.True(runtime.Generator.IsWatched("dep.txt"));
        runtime.Generator.Log("one");
        runtime.Generator.Log(new TextOptions { Text = "two" });
        Assert.Equal("one\ntwo\n", runtime.Generator.LogText());
        runtime.Generator.SetLog(new TextOptions { Text = "reset" });
        Assert.Equal("reset\n", runtime.Generator.LogText());
        GeneratorContextInfo info = runtime.Generator.ContextInfo();
        Assert.Contains("dep.txt", info.Dependencies);
        Assert.Equal("reset\n", info.Log);
    }

    [Fact]
    public void RunsTypedKeyframeAndHelperClients()
    {
        static JToken AsToken(object value) => value is JToken token ? token : JToken.FromObject(value);
        JToken scaled = AsToken(
            Entry.Keyframe.ScaleKeyframes(
                new KeyframeOptions
                {
                    Channel = JObject.Parse(
                        "{\"keys\":[{\"time\":0,\"value\":[1]},{\"time\":100,\"value\":[2]}]}"
                    ),
                    Factor = 3,
                }
            )
        );
        Assert.Equal(3.0, scaled["keys"]![0]!["value"]![0]!.Value<double>());
        Assert.Equal(6.0, scaled["keys"]![1]!["value"]![0]!.Value<double>());

        JToken flattened = AsToken(
            Entry.Keyframe.Flatten(
                new KeyframeOptions
                {
                    Channel = JObject.Parse(
                        "{\"keys\":[{\"time\":0,\"value\":[0,2]},{\"time\":100,\"value\":[2,4]}]}"
                    ),
                    Mode = "mean",
                }
            )
        );
        Assert.Equal(1.0, flattened["keys"]![0]!["value"]![0]!.Value<double>());

        List<StoryboardCommand> commands = JArray
            .Parse(
                "[{\"kind\":\"fade\",\"startTime\":0,\"endTime\":100,\"easing\":\"None\","
                    + "\"start\":{\"kind\":\"scalar\",\"value\":0},"
                    + "\"end\":{\"kind\":\"scalar\",\"value\":1}}]"
            )
            .ToObject<List<StoryboardCommand>>()!;
        JToken shifted = AsToken(
            Entry.Command.ShiftCommands(
                new CommandHelperOptions { Commands = commands, Delta = 100 }
            )
        );
        Assert.Equal(100.0, shifted[0]!["startTime"]!.Value<double>());
        Assert.Equal(200.0, shifted[0]!["endTime"]!.Value<double>());

        JToken lightened = AsToken(
            Entry.Color.Lighten(
                new ColorOptions
                {
                    Color = new Color4(1, 0.5, 0.5, 0.5),
                    Amount = 0.1,
                }
            )
        );
        Assert.True(lightened["r"]!.Value<double>() > 0.5);

        JToken anchor = AsToken(
            Entry.Origin.ResolveAnchor(
                new OriginHelperOptions
                {
                    Origin = OsbOrigin.Centre,
                    Anchor = new Vector3 { X = 10, Y = -5, Z = 0 },
                    Width = 100,
                    Height = 100,
                }
            )
        );
        Assert.Equal(60.0, anchor["x"]!.Value<double>());
        Assert.Equal(45.0, anchor["y"]!.Value<double>());

        JToken eased = AsToken(
            Entry.EasingHelpers.StretchEasing(
                new EasingHelperOptions
                {
                    Easing = Easing.InQuad,
                    T = 50,
                    From = 0,
                    To = 100,
                }
            )
        );
        Assert.Equal(0.25, eased.Value<double>(), 6);

        JToken timeline = AsToken(
            Entry.Timeline.Shift(
                new TimelineOptions
                {
                    Timeline = JObject.Parse(
                        "{\"clips\":[{\"start\":0,\"channel\":{\"keys\":[{\"time\":0,\"value\":[0]}]}}]}"
                    ),
                    Delta = 100,
                }
            )
        );
        Assert.Equal(100.0, timeline["clips"]![0]!["start"]!.Value<double>());
    }

    [Fact]
    public void EditsSpriteCommandsStatsBoundsAndState()
    {
        using Entry.Storyboarding.Runtime runtime = new();
        Client.Runtime.Sprite sprite = runtime
            .Layer(OsbLayer.Foreground)
            .CreateSprite("sb/dot.png", OsbOrigin.Centre, new Vector2 { X = 320, Y = 240 });
        sprite.Move(0, 1000, new Vector2 { X = 0, Y = 0 }, new Vector2 { X = 100, Y = 0 });
        sprite.Command(
            new CommandOptions
            {
                Kind = "fade",
                StartTime = 0,
                EndTime = 1000,
                Easing = Easing.OutQuad,
                Start = 0.0,
                End = 1.0,
                CubicBezier = new List<double> { 0.42, 0.0, 0.58, 1.0 },
            }
        );
        Assert.Equal(50.0, sprite.PositionAt(500).X, 4);
        SpriteCommandsResult commands = sprite.Commands();
        Assert.Equal(2, commands.Commands.Count);
        StoryboardCommand fade = commands.Commands.Single(command => command.Kind == StoryboardCommandKind.Fade);
        Assert.Equal(new List<double> { 0.42, 0.0, 0.58, 1.0 }, fade.CubicBezier);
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
        using Entry.Storyboarding.Runtime runtime = new();
        Animation sprite = runtime
            .Layer(OsbLayer.Foreground)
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
        Assert.Equal(4, runtime.Layer(OsbLayer.Foreground).Sprites().Sprites[0].Animation!.Frames);

        Client.Runtime.Sample sample = runtime
            .Layer(OsbLayer.Pass)
            .CreateSample("audio/hit.wav", 100, 80);
        sample.SetExclude(true);
        SampleInfo sampleInfo = sample.Info();
        Assert.Equal("audio/hit.wav", sampleInfo.Path);
        Assert.Equal(80.0, sampleInfo.Volume);
        Assert.True(sampleInfo.Exclude);
        Assert.True(runtime.Layer(OsbLayer.Pass).Samples().Samples[0].Exclude);
    }

    [Fact]
    public void LoadsAndQueriesABeatmap()
    {
        using Entry.Storyboarding.Runtime runtime = new();
        runtime.LoadBeatmap(
            "osu file format v14\n\n[General]\nAudioFilename: song.mp3\nMode: 0\n"
                + "[TimingPoints]\n0,500,4,2,1,100,1,0\n"
                + "[HitObjects]\n256,192,1000,1,0\n"
        );
        Assert.Equal("song.mp3", runtime.Beatmap!.AudioFilename);
        Assert.Equal(120.0, runtime.TimingPointAt(1500).Bpm);
    }

    [Fact]
    public void SurfacesNativeErrorsAsSdkExceptions()
    {
        osbTKException error = Assert.Throws<osbTKException>(() =>
            Entry.Audio.Fft("does-not-exist.wav")
        );
        Assert.IsAssignableFrom<TochiResException>(error);
        Assert.Equal(ErrorCodes.NativeCallFailed, error.Code);
        Assert.Equal("native", error.Category);
    }

    [Fact]
    public void ExposesTheStoryboardFacade()
    {
        using Entry.Storyboarding.Runtime runtime = new();
        Layer layer = runtime.GetLayer(OsbLayer.Foreground);
        Sprite sprite = layer
            .CreateSprite("sb/dot.png", OsbOrigin.Centre)
            .Move(Easing.None, 0, 1000, new Vector2 { X = 0, Y = 0 }, new Vector2 { X = 100, Y = 0 })
            .Fade(0, 1.0);
        Assert.Equal(50.0, sprite.PositionAt(500).X, 4);

        layer.CreateSample("sb/hit.ogg", 1000, 80);

        FftResult fft = runtime.GetFft(0, 8);
        Assert.Equal(8, fft.Magnitudes.Count);
    }

    [Fact]
    public void NestsSegmentsThroughTheFacade()
    {
        using Entry.Storyboarding.Runtime runtime = new();
        Layer group = runtime.GetLayer("Group");
        group.CreateSprite("sb/group.png", OsbOrigin.Centre);
        Layer child = group.CreateSegment();
        child.CreateSprite("sb/child.png", OsbOrigin.Centre);
        child.ReverseDepth(true).AddIndex(3).AddIndex(-1);

        SegmentIndexesResult indexes = child.Indexes();
        Assert.Equal(3.0, indexes.Highest);
        Assert.Equal(-1.0, indexes.Lowest);
        Assert.Equal(2, runtime.SpriteCount);

        child.Discard();
        Assert.Equal(1, runtime.SpriteCount);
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

        using Entry.Storyboarding3d.Runtime runtime = new();
        Sprite sprite = runtime
            .Layer("Foreground")
            .CreateSprite("sb/dot.png", OsbOrigin.Centre);
        sprite.Move(0, 1000, new Vector2 { X = 0, Y = 0 }, new Vector2 { X = 100, Y = 0 });

        Assert.Equal(50.0, sprite.PositionAt(500).X, 4);
        Assert.Equal(1, runtime.SpriteCount);
    }

    [Fact]
    public void BakesATyped2dScene()
    {
        Node2dInput root = Entry.Scene2d.CreateNode(new Scene2dCreateNodeOptions { Name = "root" });
        Node2dInput sprite = Entry.Scene2d.CreateSprite(
            new Scene2dCreateSpriteOptions
            {
                Origin = OsbOrigin.Centre,
                TexturePath = "sb/dot.png",
            }
        );
        Scene2dInput withSprite = Entry.Scene2d.AddChild(sprite, new Scene2dInput(root: root));
        Node2dInput line = Entry.Line2d.Create(
            new Line2dCreateOptions
            {
                TexturePath = "sb/line.png",
                Origin = OsbOrigin.CentreLeft,
                BitmapSize = [100, 100],
            }
        );
        Assert.NotNull(line.Line);
        Node2dInput triangle = Entry.Triangle2d.Create(
            new Triangle2dCreateOptions
            {
                TexturePath = "sb/tri.png",
                Origin = OsbOrigin.TopLeft,
                BitmapSize = [100, 100],
            }
        );
        Assert.NotNull(triangle.Triangle);
        Node2dInput mesh = Entry.Mesh2d.Create(
            new Mesh2dCreateOptions
            {
                TexturePath = "sb/mesh.png",
                Origin = OsbOrigin.TopLeft,
                BitmapSize = [100, 100],
            }
        );
        mesh.Mesh.Vertices =
        [
            new Vector2 { X = 0, Y = 0 },
            new Vector2 { X = 100, Y = 0 },
            new Vector2 { X = 0, Y = 100 },
        ];
        mesh.Mesh.Faces = [new MeshFaceInput { Indices = [0, 1, 2] }];
        Scene2dInput withLine = Entry.Scene2d.AddChild(line, withSprite);
        Scene2dInput withTriangle = Entry.Scene2d.AddChild(triangle, withLine);
        Scene2dInput scene = Entry.Scene2d.AddChild(mesh, withTriangle);
        Scene2dTimeRangeResult range = Entry.Scene2d.TimeRange(scene);
        Assert.NotNull(range);
        Storyboard storyboard = Entry.Scene2d.Generate(scene);
        Assert.Equal(6, storyboard.Layers.SelectMany(layer => layer.Sprites).Count());
    }

    [Fact]
    public void BakesTheSharedGoldenCorpus()
    {
        JObject corpus = JObject.Parse(File.ReadAllText(GoldenCorpusPath()));
        int cases = 0;
        foreach (JToken testCase in (JArray)corpus["cases"]!)
        {
            Scene3dInput scene = testCase["input"]!.ToObject<Scene3dInput>()!;
            BakedStoryboard baked = Entry.Scene3d.Generate(scene);
            IReadOnlyList<BakedSprite> sprites = baked.Sprites;
            JToken expect = testCase["expect"]!;

            if (expect["spriteCount"] is not null)
            {
                Assert.Equal(expect["spriteCount"]!.Value<int>(), sprites.Count);
            }
            if (expect["firstSpritePath"] is not null)
            {
                Assert.Equal(expect["firstSpritePath"]!.Value<string>(), sprites[0].SpritePath);
            }
            cases++;
        }

        Assert.True(cases > 0, "the golden corpus must have cases");
    }

    [Fact]
    public void BakesATypedSceneAndEvaluatesCustomEasing()
    {
        Node3dInput node = Entry.Scene3d.CreateNode();
        Node3dInput sprite = Entry.Scene3d.CreateSprite(
            new Scene3dCreateSpriteOptions { TexturePath = "sb/dot.png", Origin = 4 }
        );
        Scene3dInput scene = new(
            nodes: [sprite],
            camera: new Camera3dInput(position: [new Keyframe3(time: 0, value: [0, 0, 5])]),
            options: new BakeOptionsInput(endTime: 0)
        );
        Assert.NotNull(node);
        Assert.Single(Entry.Scene3d.AddChild(sprite, new Scene3dInput(nodes: [])).Nodes);
        Assert.NotNull(Entry.Scene3d.TimeRange(scene));
        BakedStoryboard baked = Entry.Scene3d.Generate(scene);
        Assert.Single(baked.Sprites);
        Assert.Equal("sb/dot.png", baked.Sprites[0].SpritePath);
        Assert.NotEmpty(baked.Sprites[0].Commands);

        Assert.Equal(0.0, Entry.Core.EasingValue(0.0, null, [0.42, 0.0, 0.58, 1.0]), 6);
        Assert.Equal(1.0, Entry.Core.EasingValue(1.0, null, [0.42, 0.0, 0.58, 1.0]), 6);
    }

    [Fact]
    public void DrivesTheCurveLibrary()
    {
        CurveSpec curve = new(
            kind: CurveKind.Linear,
            points: [new Vector2 { X = 0, Y = 0 }, new Vector2 { X = 100, Y = 0 }]
        );
        Assert.Equal(100.0, Entry.Curve.Length(curve), 6);
        Assert.Equal(50.0, Entry.Curve.Point(curve, 0.5).X, 6);
        Assert.Equal(3, Entry.Curve.Sample(3, curve).Points.Count);
        Assert.Equal(100.0, Entry.Curve.BoundingBox(curve).Max.X, 6);
        Assert.Equal(0.0, Entry.Curve.Normal(curve, 0.5).X, 6);
        Assert.Equal(0.0, Entry.Curve.Curvature(curve, 0.5), 6);
        Assert.Equal(10.0, Entry.Curve.DistanceTo(curve, new Vector2 { X = 50, Y = 10 }), 6);
        Assert.Equal(2, Entry.Curve.Offset(curve, 5.0).Points.Count);

        PointListResult simplified = Entry.Parsing.Simplify(
            [
                new Vector2 { X = 0, Y = 0 },
                new Vector2 { X = 1, Y = 0.05 },
                new Vector2 { X = 2, Y = 0 },
                new Vector2 { X = 3, Y = 0 },
            ],
            0.1
        );
        Assert.Equal(2, simplified.Points.Count);

        Assert.Equal(3, Entry.Curve.Arc(new Vector2 { X = 0, Y = 0 }, 10, 0, 180, 3).Points.Count);
        Assert.Equal(4, Entry.Curve.Ellipse(new Vector2 { X = 0, Y = 0 }, 4, 2, 4).Points.Count);
        Vector2 hit = Entry.Curve.LineIntersect(
            new Vector2 { X = 0, Y = 0 },
            new Vector2 { X = 10, Y = 10 },
            new Vector2 { X = 0, Y = 10 },
            new Vector2 { X = 10, Y = 0 }
        );
        Assert.Equal(5.0, hit.X, 6);
    }

    [Fact]
    public void DiagnosesArtifacts()
    {
        DiagnosticReport report = Entry.Diagnostics.DiagnoseOsu(
            "osu file format v14\n\n[General]\nAudioFilename: song.mp3\nMode: 0\n"
        );
        Assert.True(report.ErrorCount >= 1);

        DiagnosticReport osb = Entry.Diagnostics.DiagnoseOsb(
            "[Events]\nSprite,Foreground,Centre,\"sb/dot.png\",320,240\n F,0,0,100,0,1\n"
        );
        Assert.Empty(osb.Diagnostics);
    }

    [Fact]
    public void OptimizesStoryboards()
    {
        OptimizeResult result = Entry.Optimize.OptimizeOsb(
            new OptimizeOptionsInput(deduplicate: true),
            "[Events]\nSprite,Foreground,Centre,\"sb/dot.png\",320,240\n F,0,0,100,0,1\n F,0,0,100,0,1\n"
        );
        Assert.Equal(1, result.Stats.Deduplicated);
        Assert.Contains("Sprite", result.Osb);
    }

    [Fact]
    public void SurfacesImageErrors() =>
        Assert.Throws<osbTKException>(() => Entry.Image.Info("does-not-exist.png"));

    [Fact]
    public void RendersShapes()
    {
        string output = Path.Combine(Path.GetTempPath(), "osbtk-csharp-render.png");
        ImageInfo info = Entry.ImageGen.RenderShapes(
            32,
            32,
            [
                new Shape(
                    kind: ShapeKind.Rect,
                    center: new Vector2 { X = 16, Y = 16 },
                    size: new Vector2 { X = 20, Y = 20 },
                    fill: new RgbaColor { R = 10, G = 20, B = 30, A = 255 }
                ),
            ],
            output
        );
        Assert.Equal(32, info.Width);
        Assert.True(File.Exists(output));
    }

    [Fact]
    public void SurfacesMediaErrors() =>
        Assert.Throws<osbTKException>(() => Entry.Media.Info("does-not-exist.mp4"));

    [Fact]
    public void RunsAnEffectScript()
    {
        Pulse effect = new();
        effect.Generate();
        Assert.Equal(1, effect.SpriteCount);
    }

    private sealed class Pulse : Generator
    {
        public override void Generate()
        {
            Layer layer = GetLayer(OsbLayer.Foreground);
            Sprite sprite = layer.CreateSprite("sb/dot.png", OsbOrigin.Centre);
            sprite.Fade(0, 1.0);
        }
    }

    [Fact]
    public void RunsTheMotionGraphicsHelpers()
    {
        var channel = new Entry.Storyboarding3d.Helpers.Channel
        {
            Keys =
            {
                new() { Time = 0, Value = [1, 2] },
                new() { Time = 100, Value = [3, 4] },
            },
        };
        var scaled = Entry.Storyboarding3d.Helpers.ScaleKeyframes(channel, 2);
        Assert.Equal(6.0, scaled.Keys[1].Value[0], 6);
        Assert.Equal(8.0, scaled.Keys[1].Value[1], 6);

        var orbit = Entry.Storyboarding3d.Helpers.Orbit(radiusX: 10, radiusY: 10, count: 5);
        Assert.Equal(5, orbit.Keys.Count);

        var points = Entry.Storyboarding3d.Helpers.Scatter(seed: 1, count: 3);
        Assert.Equal(3, points.Count);

        Assert.Equal(300.0, Entry.Storyboarding3d.Helpers.Stagger(3, 100), 6);

        var scene = JObject.Parse(
            """
            {
              "nodes": [{
                "sprite": "sb/dot.png",
                "position": [{ "time": 0, "value": [0, 0, 0] }, { "time": 100, "value": [100, 0, 0] }],
                "children": [{ "sprite": "sb/child.png",
                  "zDepth": [{ "time": 0, "value": 0 }, { "time": 100, "value": 10 }] }]
              }],
              "camera": { "position": [{ "time": 0, "value": [0, 0, 5] }, { "time": 100, "value": [0, 0, 10] }] }
            }
            """
        );
        var eased = Entry.Storyboarding3d.Helpers.ApplyEasing(scene, "InQuad", 4);
        Assert.True(((JArray)eased.SelectToken("nodes[0].children[0].zDepth")!).Count > 2);
        var retimed = Entry.Storyboarding3d.Helpers.Retime(eased, 2);
        Assert.Equal(
            200.0,
            ((JArray)retimed.SelectToken("nodes[0].position")!).Last()["time"]!.Value<double>(),
            6
        );
        var bezier = Entry.Storyboarding3d.Helpers.ApplyBezier(scene, samples: 4);
        Assert.True(((JArray)bezier.SelectToken("camera.position")!).Count > 2);

        var look = Entry.Storyboarding3d.Helpers.LookAt([0, 0, 0], [0, 0, 10]);
        Assert.All(look, component => Assert.True(Math.Abs(component) < 1e-6));
        var positions = new Entry.Storyboarding3d.Helpers.Channel
        {
            Keys =
            {
                new() { Time = 0, Value = [0, 0, 0] },
                new() { Time = 100, Value = [10, 0, 0] },
            },
        };
        var facing = Entry.Storyboarding3d.Helpers.LookAtChannel(positions, [0, 0, 10]);
        Assert.Equal(2, facing.Keys.Count);
        var trails = Entry.Storyboarding3d.Helpers.Trail(positions, 3, 100);
        Assert.Equal(3, trails.Count);
        Assert.Equal(200.0, trails[2].Keys[0].Time, 6);
        var billboard = Entry.Storyboarding3d.Helpers.Billboard([0, 0, 0], [0, 0, 5]);
        Assert.All(billboard, component => Assert.True(Math.Abs(component) < 1e-6));
        var text = Entry.Storyboarding3d.Helpers.Text(
            "AB",
            JObject.Parse(
                """
                { "lineHeight": 16, "glyphs": {
                  "A": { "sprite": "sb/a.png", "advance": 10, "width": 8, "height": 12 },
                  "B": { "sprite": "sb/b.png", "advance": 9, "width": 8, "height": 12 } } }
                """
            )
        );
        Assert.Equal(2, ((JArray)text["glyphs"]!).Count);
    }

    [Fact]
    public void RunsTheCommandHelpers()
    {
        var commands = JArray
            .Parse(
                """
                [
                  { "kind": "fade", "startTime": 0, "endTime": 100, "easing": "None",
                    "start": { "kind": "scalar", "value": 0 }, "end": { "kind": "scalar", "value": 1 } },
                  { "kind": "fade", "startTime": 200, "endTime": 300, "easing": "None",
                    "start": { "kind": "scalar", "value": 1 }, "end": { "kind": "scalar", "value": 0 } }
                ]
                """
            )
            .ToObject<List<StoryboardCommand>>()!;

        var shifted = Entry.Storyboarding.Commands.ShiftCommands(commands, 50);
        Assert.Equal(50.0, shifted[0].StartTime, 6);

        var selected = Entry.Storyboarding.Commands.SelectCommands(commands, start: 150);
        Assert.Single(selected);
        Assert.Equal(200.0, selected[0].StartTime, 6);

        var merged = Entry.Storyboarding.Commands.MergeCommands(commands);
        Assert.Equal(2, merged.Count);

        var duplicated = Entry.Storyboarding.Commands.DuplicateCommands(commands, offset: 1000, count: 2);
        Assert.Equal(4, duplicated.Count);
    }

    [Fact]
    public void SharesTheMotionGraphicsHelpers()
    {
        // A 2D channel (no Z): the Z axis is optional.
        var scaled = Entry.Helpers.Call(
            "keyframe.scaleKeyframes",
            new JObject
            {
                ["channel"] = JObject.Parse(
                    """{"keys":[{"time":0,"value":[1,2]},{"time":100,"value":[3,4]}]}"""
                ),
                ["factor"] = 2,
            }
        );
        Assert.Equal(6.0, scaled["keys"]![1]!["value"]![0]!.Value<double>(), 6);
        Assert.Equal(8.0, scaled["keys"]![1]!["value"]![1]!.Value<double>(), 6);

        // The shared origin/anchor helper.
        Vector2 resolved = Entry.Helpers.ResolveAnchor(
            OsbOrigin.Centre,
            new Vector2 { X = 10, Y = -5 },
            100,
            100
        );
        Assert.Equal(60.0, resolved.X, 6);
        Assert.Equal(45.0, resolved.Y, 6);

        // The same keyframe helper applied to a 2D command channel.
        var commands = JArray
            .Parse(
                """
                [
                  { "kind": "fade", "startTime": 0, "endTime": 100, "easing": "None",
                    "start": { "kind": "scalar", "value": 0 }, "end": { "kind": "scalar", "value": 1 } },
                  { "kind": "fade", "startTime": 100, "endTime": 200, "easing": "None",
                    "start": { "kind": "scalar", "value": 1 }, "end": { "kind": "scalar", "value": 0 } }
                ]
                """
            )
            .ToObject<List<StoryboardCommand>>()!;
        var flattened = Entry.Helpers.TransformCommands(
            commands,
            StoryboardCommandKind.Fade,
            "keyframe.flatten",
            new JObject { ["mode"] = "mean" }
        );
        Assert.Single(flattened);
        Assert.Equal(0.0, flattened[0].StartTime, 6);
        Assert.Equal(200.0, flattened[0].EndTime, 6);
    }

    [Fact]
    public void ManipulatesEasingsTimelinesAndDepthAnchors()
    {
        // InQuad at 0.5 is 0.25; amplifying about linear gives 0.5 + (0.25-0.5)*2.
        Assert.Equal(0.0, Entry.Helpers.AmplifyEasing(Easing.InQuad, 0.5, 2.0), 6);

        var timeline = JObject.Parse(
            """
            {"clips":[
              {"start":0,"channel":{"keys":[{"time":0,"value":[0]},{"time":100,"value":[1]}]}},
              {"start":200,"channel":{"keys":[{"time":0,"value":[0]},{"time":100,"value":[1]}]}}]}
            """
        );
        Assert.Equal(300.0, Entry.Helpers.TimelineDuration(timeline), 6);
        var flushed = Entry.Helpers.FlushTimeline(timeline);
        Assert.Equal(
            200.0,
            flushed["clips"]![1]!["channel"]!["keys"]![0]!["time"]!.Value<double>(),
            6
        );
        Assert.Equal(4, ((JArray)Entry.Helpers.MergeTimelines(timeline, timeline)["clips"]!).Count);

        Vector3 anchor = Entry.Helpers.ResolveAnchor3d(
            OsbOrigin.Centre,
            new Vector3 { X = 10, Y = -5, Z = 42 },
            100,
            100
        );
        Assert.Equal(42.0, anchor.Z, 6);
    }

    [Fact]
    public void CleanHelpersAcceptStructuredInput()
    {
        var options = new HelperOptions
        {
            Name = "keyframe.scaleKeyframes",
            Input = JObject.Parse(
                """{"channel":{"keys":[{"time":0,"value":[1,2]},{"time":100,"value":[3,4]}]},"factor":2}"""
            ),
        };
        JObject result = JObject.FromObject(Entry.HelpersClient.Call(options));
        Assert.Equal(6.0, result["keys"]![1]!["value"]![0]!.Value<double>(), 6);
        Assert.Equal(8.0, result["keys"]![1]!["value"]![1]!.Value<double>(), 6);
    }

    [Fact]
    public void ComputesOriginVectorsAndScreenBounds()
    {
        Vector2 origin = Entry.Core.GetOriginVector(OsbOrigin.Centre, 100, 100);
        Assert.Equal(50.0, origin.X, 6);
        Assert.True(
            Entry.Core.InScreenBounds(
                new Vector2 { X = 427, Y = 240 },
                new Vector2 { X = 100, Y = 100 },
                0,
                new Vector2 { X = 50, Y = 50 }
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

    private static string GoldenPath(params string[] parts)
    {
        string? directory = AppContext.BaseDirectory;
        for (int depth = 0; depth < 8 && directory is not null; depth++)
        {
            string candidate = Path.Combine(
                new[] { directory, "crates", "osb-runtime", "tests", "golden" }
                    .Concat(parts)
                    .ToArray()
            );
            if (File.Exists(candidate))
            {
                return candidate;
            }
            directory = Path.GetDirectoryName(directory);
        }
        throw new FileNotFoundException($"golden corpus not found: {string.Join('/', parts)}");
    }

    private static string GoldenCorpusPath()
    {
        string? directory = AppContext.BaseDirectory;
        for (int depth = 0; depth < 8 && directory is not null; depth++)
        {
            string candidate = Path.Combine(
                directory,
                "crates",
                "osb-runtime",
                "tests",
                "golden",
                "storyboarding3d",
                "basic.json"
            );
            if (File.Exists(candidate))
            {
                return candidate;
            }
            directory = Path.GetDirectoryName(directory);
        }
        throw new FileNotFoundException("golden corpus not found");
    }
}
