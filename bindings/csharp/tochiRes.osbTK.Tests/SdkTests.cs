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
public class SdkTests
{
    [Fact]
    public void ExposesTheNativeVersion() => Assert.False(string.IsNullOrEmpty(Entry.Version));

    [Fact]
    public void ExposesTheGeneratedSceneObjectAndTextSurfaces()
    {
        SceneNodeValue sprite = Entry.GeneratorClient.CreateSprite(SceneKind.Scene3d, "sb/dot.png");
        Assert.Equal(Node3dKind.Sprite, sprite.Node3d.Kind);
        var scene = new Scene
        {
            Scene3d = new Scene3d(
                nodes: new List<Node3d> { sprite.Node3d }
            ),
        };
        Storyboard storyboard = Entry.GeneratorClient.GenerateScene(scene);
        Assert.NotEmpty(storyboard.Layers);

        Node3d mesh = tochiRes.osbTK.Client.Runtime.Object3d.ParseObj(
            "v 0 0 0\nv 1 0 0\nv 0 1 0\nf 1 2 3\n"
        );
        Assert.Equal(Node3dKind.Mesh, mesh.Kind);
        Assert.Equal(3, mesh.Vertices.Count);

        var atlas = new GlyphAtlas(
            glyphs: new Dictionary<string, Glyph>
            {
                ["a"] = new Glyph(sprite: "sb/a.png", width: 10, height: 10),
            },
            lineHeight: 10
        );
        TextLayoutResult layout = tochiRes.osbTK.Client.Libraries.Text.Layout(atlas, "a");
        Assert.Single(layout.Glyphs);
    }

    [Fact]
    public void ParsesABeatmapIntoTheTypedModel()
    {
        Beatmap beatmap = tochiRes.osbTK.Client.Core.Parsing.ParseOsu(
            "osu file format v14\n\n[General]\nAudioFilename: song.mp3\nMode: 0\n"
                + "[TimingPoints]\n0,500,4,2,1,100,1,0\n"
                + "[HitObjects]\n256,192,1000,1,0\n"
        );
        Assert.Equal("song.mp3", beatmap.AudioFilename);
        Assert.Equal(120.0, beatmap.TimingPoints[0].Bpm);
        Assert.Equal(HitObjectKind.Circle, beatmap.HitObjects[0].Kind);
    }

    [Fact]
    public void AppliesEasing() => Assert.Equal(0.25, tochiRes.osbTK.Client.Core.Core.ApplyEasing(Easing.InQuad, 0.5), 6);

    [Fact]
    public void DrivesTheStoryboardThroughTheGeneratedClient()
    {
        using Client.Runtime.Generator sb = new();
        Sprite sprite = sb
            .GetLayer("Foreground")
            .CreateSprite("sb/dot.png", OsbOrigin.Centre);
        sprite.Move(0, 1000, new Vector2 { X = 0, Y = 0 }, new Vector2 { X = 100, Y = 0 });
        sprite.FlipH(0, 1000);
        sprite.FlipV(0, 1000);

        Assert.Equal(50.0, sprite.PositionAt(500).X, 4);
        Assert.True(sprite.FlipHAt(500));
        Assert.True(sprite.FlipVAt(500));
        Assert.Equal(1, sb.SpriteCount());
    }

    [Fact]
    public void ResolvesLayersThroughGetLayer()
    {
        using Client.Runtime.Generator sb = new();
        sb.GetLayer("Lyrics", OsbLayer.Overlay).CreateSprite(
            "sb/lyrics.png",
            OsbOrigin.Centre
        );
        Storyboard storyboard = sb.Storyboard();
        StoryboardLayer lyrics = storyboard.Layers.Single(layer => layer.Identifier == "Lyrics");
        Assert.Equal(OsbLayer.Overlay, lyrics.OsbLayer);
        Assert.Single(lyrics.Sprites);

        Assert.Equal(
            sb.GetLayer("Lyrics").Handle,
            sb.GetLayer("Lyrics", OsbLayer.Pass).Handle
        );
        Storyboard unchanged = sb.Storyboard();
        Assert.Equal(
            OsbLayer.Overlay,
            unchanged.Layers.Single(layer => layer.Identifier == "Lyrics").OsbLayer
        );

        int hud = sb.GetLayer("Hud", OsbLayer.Pass).Handle;
        int hudAgain = sb.GetLayer("Hud", OsbLayer.Fail).Handle;
        Assert.Equal(hud, hudAgain);
        StoryboardLayer hudLayer = sb.Storyboard().Layers.Single(layer => layer.Identifier == "Hud");
        Assert.Equal(OsbLayer.Pass, hudLayer.OsbLayer);

        Assert.Equal(sb.GetLayer(0).Handle, sb.GetLayer("Background").Handle);
        Assert.Equal(
            sb.GetLayer(0, OsbLayer.Foreground).Handle,
            sb.GetLayer("Foreground").Handle
        );
        Client.Runtime.Layer foreground = sb.GetLayer(0, OsbLayer.Foreground);
        Client.Runtime.Sprite indexed = foreground.CreateSprite("sb/indexed.png", OsbOrigin.Centre);
        Client.Runtime.Sprite named = foreground.CreateSprite("sb/named.png", OsbOrigin.Centre);
        Assert.NotNull(indexed);
        Assert.NotNull(named);
        named.SetName("named-dot");
        Client.Runtime.Sprite foundSprite = sb.GetSprite("named-dot");
        Assert.Equal(1, foundSprite.SpriteIndex);
        Assert.Equal(0, sb.GetSprite(0).SpriteIndex);
    }

    [Fact]
    public void ReadsBackTheBuiltStoryboard()
    {
        using Client.Runtime.Generator sb = new();
        Sprite sprite = sb
            .GetLayer("Foreground")
            .CreateSprite("sb/dot.png", OsbOrigin.Centre);
        sprite.Fade(0, 1000, 0, 1);

        Storyboard storyboard = sb.Storyboard();
        StoryboardLayer foreground = storyboard.Layers.Single(layer => layer.Identifier == "Foreground");
        Assert.Equal("sb/dot.png", foreground.Sprites[0].TexturePath);
        Assert.Equal(StoryboardCommandKind.Fade, foreground.Sprites[0].Commands[0].Kind);
    }

    [Fact]
    public void AnimatesAndSamplesASpriteAnchor()
    {
        using Client.Runtime.Generator sb = new();
        Sprite sprite = sb
            .GetLayer("Foreground")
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
        using Client.Runtime.Generator sb = new();
        GeneratorContextInfo configured = sb.ConfigureContext(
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

        Assert.Equal(99, sb.Seed(99).Seed);
        Assert.Equal(99, sb.RandomSeed().Seed);
        long first = sb.RandomInt(new RandomIntOptions { Min = 0, Max = 1000 }).Value;
        sb.Seed(99);
        long second = sb.RandomInt(new RandomIntOptions { Min = 0, Max = 1000 }).Value;
        Assert.Equal(first, second);

        Assert.Equal(1000.0, sb.GetFftFrequency(new FftFrequencyOptions { CustomFrequency = 1000 }));
        using Client.Runtime.Audio audio = sb.CreateAudio();
        Assert.Equal(2000.0, audio.GetFftFrequency(new FftFrequencyOptions { CustomFrequency = 2000 }));
        FftResult fft = sb.GetFft(
            new GetFftOptions
            {
                Time = 0,
                Magnitudes = 4,
                FloatingPointValues = 16,
                LengthMultiplier = 2,
            }
        );
        Assert.Equal(8, fft.Magnitudes.Count);

        sb.AddDependency("dep.txt");
        Assert.True(sb.IsWatched("dep.txt"));
        sb.Log("one");
        sb.Log(new TextRequestOptions { Text = "two" });
        Assert.Equal("one\ntwo\n", sb.LogText());
        sb.SetLog(new TextRequestOptions { Text = "reset" });
        Assert.Equal("reset\n", sb.LogText());
        GeneratorContextInfo info = sb.ContextInfo();
        Assert.Contains("dep.txt", info.Dependencies);
        Assert.Equal("reset\n", info.Log);
    }

    [Fact]
    public void AcceptsInlineAndAmplifiedCubicBezierCommandEasings()
    {
        using Client.Runtime.Generator sb = new();
        Client.Runtime.Sprite sprite = sb
            .GetLayer("Foreground")
            .CreateSprite("sb/dot.png", OsbOrigin.Centre);
        CubicBezierEasing amplified = new(0.42, 0.0, 0.58, 1.0, 2.0);
        Assert.Equal(0.42, amplified.X1);
        Assert.Equal(2.0, amplified.Amplify);
        sprite.Fade(amplified, 0, 1000, 0, 1);
        sprite.MoveX([0.42, 0.0, 0.58, 1.0], 0, 1000, 0, 1);
        SpriteState early = sprite.StateAt(250);
        Assert.True(early.Opacity < 0.05);
        Assert.InRange(early.Position.X, 0.1, 0.16);
        StoryboardCommand fade = sprite
            .Commands()
            .Commands.Single(command => command.Kind == StoryboardCommandKind.Fade);
        Assert.Equal(2.0, fade.CubicBezier.Amplify);
    }

    [Fact]
    public void RunsTypedKeyframeAndHelperClients()
    {
        Channel2d channel = new(
            new List<Keyframe2d>
            {
                new(time: 0, value: new List<double> { 1 }),
                new(time: 100, value: new List<double> { 2 }),
            }
        );
        KeyframeTransformValue scaled = tochiRes.osbTK.Client.Core.Keyframe.ScaleKeyframes(
            new KeyframeScaleKeyframesOptions { Channel = channel, Factor = 3 }
        );
        Channel2d scaledChannel = (Channel2d)scaled.ActualInstance;
        Assert.Equal(3.0, scaledChannel.Keys[0].Value[0]);
        Assert.Equal(6.0, scaledChannel.Keys[1].Value[0]);

        KeyframeTransformValue flattened = tochiRes.osbTK.Client.Core.Keyframe.Flatten(
            new KeyframeFlattenOptions
            {
                Channel = new Channel2d(
                    new List<Keyframe2d>
                    {
                        new(time: 0, value: new List<double> { 0, 2 }),
                        new(time: 100, value: new List<double> { 2, 4 }),
                    }
                ),
                Mode = "mean",
            }
        );
        Channel2d flattenedChannel = (Channel2d)flattened.ActualInstance;
        Assert.Equal(1.0, flattenedChannel.Keys[0].Value[0]);

        List<StoryboardCommand> commands = JArray
            .Parse(
                "[{\"kind\":\"fade\",\"startTime\":0,\"endTime\":100,\"easing\":\"None\","
                    + "\"start\":{\"kind\":\"scalar\",\"value\":0},"
                    + "\"end\":{\"kind\":\"scalar\",\"value\":1}}]"
            )
            .ToObject<List<StoryboardCommand>>()!;
        List<StoryboardCommand> shifted = tochiRes.osbTK.Client.Core.Command.ShiftCommands(
            new CommandShiftCommandsOptions { Commands = commands, Delta = 100 }
        );
        Assert.Equal(100.0, shifted[0].StartTime);
        Assert.Equal(200.0, shifted[0].EndTime);

        Color4 lightened = tochiRes.osbTK.Client.Core.Color.Lighten(
            new ColorLightenOptions
            {
                Color = new Color4(1, 0.5, 0.5, 0.5),
                Amount = 0.1,
            }
        );
        Assert.True(lightened.R > 0.5);

        Vector2 anchor = tochiRes.osbTK.Client.Core.Origin.ResolveAnchor(
            new OriginResolveAnchorOptions
            {
                Origin = OsbOrigin.Centre,
                Anchor = new Vector2 { X = 10, Y = -5 },
                Width = 100,
                Height = 100,
            }
        );
        Assert.Equal(60.0, anchor.X);
        Assert.Equal(45.0, anchor.Y);

        double eased = tochiRes.osbTK.Client.Core.Easing.StretchEasing(
            new EasingStretchEasingOptions
            {
                Easing = Easing.InQuad,
                T = 50,
                From = 0,
                To = 100,
            }
        );
        Assert.Equal(0.25, eased, 6);

        TimelineTree timeline = tochiRes.osbTK.Client.Core.Timeline.Shift(
            new TimelineShiftOptions
            {
                Timeline = new TimelineTree(
                    clips: new List<TimelineClipItem>
                    {
                        new(
                            channel: new Channel2d(
                                new List<Keyframe2d> { new(time: 0, value: new List<double> { 0 }) }
                            ),
                            start: 0
                        ),
                    }
                ),
                Delta = 100,
            }
        );
        Assert.Equal(100.0, timeline.Clips[0].Start);
    }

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
                Kind = "fade",
                StartTime = 0,
                EndTime = 1000,
                Easing = Easing.OutQuad,
                Start = 0.0,
                End = 1.0,
                CubicBezier = new CubicBezierEasing { X1 = 0.42, Y1 = 0.0, X2 = 0.58, Y2 = 1.0 },
            }
        );
        Assert.Equal(50.0, sprite.PositionAt(500).X, 4);
        SpriteCommandsResult commands = sprite.Commands();
        Assert.Equal(2, commands.Commands.Count);
        StoryboardCommand fade = commands.Commands.Single(command => command.Kind == StoryboardCommandKind.Fade);
        Assert.Equal(0.42, fade.CubicBezier.X1);
        Assert.Equal(1.0, fade.CubicBezier.Y2);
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
            Entry.Audio.Fft("does-not-exist.wav")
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
            .Move(Easing.None, 0, 1000, new Vector2 { X = 0, Y = 0 }, new Vector2 { X = 100, Y = 0 })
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
        Node2d root = tochiRes.osbTK.Client.Runtime.Scene2d.CreateNode(new Scene2dCreateNodeOptions { Name = "root" });
        Node2d sprite = Entry.GeneratorClient
            .CreateSprite(
                new GeneratorSpriteCreateOptions
                {
                    Dimension = SceneKind.Scene2d,
                    Origin = OsbOrigin.Centre,
                    TexturePath = "sb/dot.png",
                }
            )
            .Node2d!;
        Scene2d withSprite = tochiRes.osbTK.Client.Runtime.Scene2d.AddChild(sprite, new Scene2d(root: root));
        Node2d line = tochiRes.osbTK.Client.Runtime.Line2d.Create(
            new Line2dCreateOptions
            {
                TexturePath = "sb/line.png",
                Origin = OsbOrigin.CentreLeft,
                BitmapSize = [100, 100],
            }
        );
        Assert.NotNull(line.Line);
        Node2d triangle = tochiRes.osbTK.Client.Runtime.Triangle2d.Create(
            new Triangle2dCreateOptions
            {
                TexturePath = "sb/tri.png",
                Origin = OsbOrigin.TopLeft,
                BitmapSize = [100, 100],
            }
        );
        Assert.NotNull(triangle.Triangle);
        Node2d mesh = tochiRes.osbTK.Client.Runtime.Mesh2d.Create(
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
        mesh.Mesh.Faces = [new MeshFace { Indices = [0, 1, 2] }];
        Scene2d withLine = tochiRes.osbTK.Client.Runtime.Scene2d.AddChild(line, withSprite);
        Scene2d withTriangle = tochiRes.osbTK.Client.Runtime.Scene2d.AddChild(triangle, withLine);
        Scene2d scene = tochiRes.osbTK.Client.Runtime.Scene2d.AddChild(mesh, withTriangle);
        Scene2dTimeRangeResult range = tochiRes.osbTK.Client.Runtime.Scene2d.TimeRange(scene);
        Assert.NotNull(range);
        Storyboard storyboard = tochiRes.osbTK.Client.Runtime.Scene2d.Generate(scene);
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
            BakedStoryboard baked = tochiRes.osbTK.Client.Runtime.Scene3d.Generate(scene);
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
        Node3d node = tochiRes.osbTK.Client.Runtime.Scene3d.CreateNode();
        Node3d sprite = Entry.GeneratorClient
            .CreateSprite(
                new GeneratorSpriteCreateOptions
                {
                    Dimension = SceneKind.Scene3d,
                    TexturePath = "sb/dot.png",
                    Origin3d = 4,
                }
            )
            .Node3d!;
        Scene3d scene = new(
            nodes: [sprite],
            camera: new Camera3d(position: [new Keyframe3(time: 0, value: [0, 0, 5])]),
            options: new BakeOptions(endTime: 0)
        );
        Assert.NotNull(node);
        Assert.Single(tochiRes.osbTK.Client.Runtime.Scene3d.AddChild(sprite, new Scene3d(nodes: [])).Nodes);
        Assert.NotNull(tochiRes.osbTK.Client.Runtime.Scene3d.TimeRange(scene));
        BakedStoryboard baked = tochiRes.osbTK.Client.Runtime.Scene3d.Generate(scene);
        Assert.Single(baked.Sprites);
        Assert.Equal("sb/dot.png", baked.Sprites[0].SpritePath);
        Assert.NotEmpty(baked.Sprites[0].Commands);

        CubicBezierEasing ease = new() { X1 = 0.42, Y1 = 0.0, X2 = 0.58, Y2 = 1.0 };
        Assert.Equal(0.0, tochiRes.osbTK.Client.Core.Core.EasingValue(0.0, null, ease), 6);
        Assert.Equal(1.0, tochiRes.osbTK.Client.Core.Core.EasingValue(1.0, null, ease), 6);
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
        Assert.Equal(3, tochiRes.osbTK.Client.Core.Curve.Sample(3, curve).Points.Count);
        Assert.Equal(100.0, tochiRes.osbTK.Client.Core.Curve.BoundingBox(curve).Max.X, 6);
        Assert.Equal(0.0, tochiRes.osbTK.Client.Core.Curve.Normal(curve, 0.5).X, 6);
        Assert.Equal(0.0, tochiRes.osbTK.Client.Core.Curve.Curvature(curve, 0.5), 6);
        Assert.Equal(10.0, tochiRes.osbTK.Client.Core.Curve.DistanceTo(curve, new Vector2 { X = 50, Y = 10 }), 6);
        Assert.Equal(2, tochiRes.osbTK.Client.Core.Curve.Offset(curve, 5.0).Points.Count);

        PointListResult simplified = tochiRes.osbTK.Client.Core.Parsing.Simplify(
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

    [Fact]
    public void DiagnosesArtifacts()
    {
        DiagnosticReport report = tochiRes.osbTK.Client.Libraries.Diagnostics.DiagnoseOsu(
            "osu file format v14\n\n[General]\nAudioFilename: song.mp3\nMode: 0\n"
        );
        Assert.True(report.ErrorCount >= 1);

        DiagnosticReport osb = tochiRes.osbTK.Client.Libraries.Diagnostics.DiagnoseOsb(
            "[Events]\nSprite,Foreground,Centre,\"sb/dot.png\",320,240\n F,0,0,100,0,1\n"
        );
        Assert.Empty(osb.Diagnostics);
    }

    [Fact]
    public void OptimizesStoryboards()
    {
        OptimizeResult result = tochiRes.osbTK.Client.Libraries.Optimize.OptimizeOsb(
            new OptimizeOptions(deduplicate: true),
            "[Events]\nSprite,Foreground,Centre,\"sb/dot.png\",320,240\n F,0,0,100,0,1\n F,0,0,100,0,1\n"
        );
        Assert.Equal(1, result.Stats.Deduplicated);
        Assert.Contains("Sprite", result.Osb);
    }

    [Fact]
    public void SurfacesImageErrors() =>
        Assert.Throws<osbTKException>(() => tochiRes.osbTK.Client.Libraries.Image.Info("does-not-exist.png"));

    [Fact]
    public void RendersShapes()
    {
        string output = Path.Combine(Path.GetTempPath(), "osbtk-csharp-render.png");
        ImageInfo info = tochiRes.osbTK.Client.Libraries.ImageGen.RenderShapes(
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
        Assert.Throws<osbTKException>(() => tochiRes.osbTK.Client.Libraries.Media.Info("does-not-exist.mp4"));

    [Fact]
    public void ScopesAndDisposesTheRuntimeWithCreateStoryboard()
    {
        Client.Runtime.Generator? captured = null;
        Storyboard storyboard = Entry.Storyboarding.CreateStoryboard(sb =>
        {
            captured = sb;
            sb.GetLayer("Foreground").CreateSprite("sb/dot.png", OsbOrigin.Centre);
            return sb.Storyboard();
        });
        Assert.Single(storyboard.Layers.Single(layer => layer.Identifier == "Foreground").Sprites);
        Assert.NotNull(captured);
        Assert.True(captured!.IsDisposed);

        Client.Runtime.Generator? actionSb = null;
        Entry.Storyboarding.CreateStoryboard(
            new Entry.Storyboarding.StoryboardOptions { Width = 800, Height = 600 },
            sb =>
            {
                actionSb = sb;
                sb.GetLayer("Foreground").CreateSprite("sb/custom.png", OsbOrigin.Centre);
            }
        );
        Assert.NotNull(actionSb);
        Assert.True(actionSb!.IsDisposed);

        Client.Runtime.Generator? throwingSb = null;
        Assert.Throws<InvalidOperationException>(() =>
            Entry.Storyboarding.CreateStoryboard(
                new Entry.Storyboarding.StoryboardOptions(),
                sb =>
                {
                    throwingSb = sb;
                    throw new InvalidOperationException("callback failure");
                }
            )
        );
        Assert.NotNull(throwingSb);
        Assert.True(throwingSb!.IsDisposed);
    }

    [Fact]
    public void CreateStoryboardCanLeaveTheRuntimeOpen()
    {
        Client.Runtime.Generator? kept = null;
        Storyboard storyboard = Entry.Storyboarding.CreateStoryboard(
            new Entry.Storyboarding.StoryboardOptions
            {
                Width = 640,
                Height = 480,
                Dispose = false,
            },
            sb =>
            {
                kept = sb;
                sb.GetLayer("Foreground").CreateSprite("sb/kept.png", OsbOrigin.Centre);
                return sb.Storyboard();
            }
        );
        Assert.NotNull(kept);
        Assert.False(kept!.IsDisposed);
        Assert.Single(storyboard.Layers.Single(layer => layer.Identifier == "Foreground").Sprites);
        kept.Dispose();
        Assert.True(kept.IsDisposed);

        Client.Runtime.Generator? throwingSb = null;
        Assert.Throws<InvalidOperationException>(() =>
            Entry.Storyboarding.CreateStoryboard(
                new Entry.Storyboarding.StoryboardOptions { Dispose = false },
                sb =>
                {
                    throwingSb = sb;
                    throw new InvalidOperationException("kept failure");
                }
            )
        );
        Assert.NotNull(throwingSb);
        Assert.False(throwingSb!.IsDisposed);
        throwingSb.Dispose();
    }

    [Fact]
    public void RunsAnEffectScript()
    {
        using Pulse effect = new();
        Assert.IsAssignableFrom<IDisposable>(effect);
        Assert.IsAssignableFrom<IGenerator>(effect);
        effect.Generate();
        Assert.Equal(1, effect.SpriteCount);
    }

    private sealed class Pulse : Generator
    {
        public override void Generate()
        {
            Layer layer = GetLayer("Foreground");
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
    public void OsbClientHelpersAcceptStructuredInput()
    {
        var options = new HelperOptions
        {
            Name = "keyframe.scaleKeyframes",
            Input = JObject.Parse(
                """{"channel":{"keys":[{"time":0,"value":[1,2]},{"time":100,"value":[3,4]}]},"factor":2}"""
            ),
        };
        JObject result = JObject.FromObject(tochiRes.osbTK.Client.Runtime.Helpers.Call(options));
        Assert.Equal(6.0, result["keys"]![1]!["value"]![0]!.Value<double>(), 6);
        Assert.Equal(8.0, result["keys"]![1]!["value"]![1]!.Value<double>(), 6);
    }

    [Fact]
    public void ComputesOriginVectorsAndScreenBounds()
    {
        Vector2 origin = tochiRes.osbTK.Client.Core.Core.GetOriginVector(OsbOrigin.Centre, 100, 100);
        Assert.Equal(50.0, origin.X, 6);
        Assert.True(
            tochiRes.osbTK.Client.Core.Core.InScreenBounds(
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
            Beatmap beatmap = tochiRes.osbTK.Client.Core.Parsing.ParseOsuFile(path);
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
            new SpriteOrientationOneOf(
                axis: LegacyAxis.UnitX,
                mode: SpriteOrientationOneOf.ModeEnum.Legacy
            )
        );
        ResolvedSpriteOutput resolved = tochiRes.osbTK.Client.Libraries.Orientation.Resolve(context, orientation);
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
        Assert.Equal(6.0, tochiRes.osbTK.Client.Runtime.Beatmap.DifficultyRange(5, 10, 6, 4), 6);
        Assert.Equal(120.0, tochiRes.osbTK.Client.Runtime.Beatmap.BpmAt(beatmap, 100), 6);
        Assert.Equal(500.0, tochiRes.osbTK.Client.Runtime.Beatmap.BeatDurationAt(beatmap, 100), 6);
        Assert.Equal("Test", tochiRes.osbTK.Client.Runtime.Beatmap.Info(beatmap).Title);
        Assert.Single(tochiRes.osbTK.Client.Runtime.Beatmap.HitObjects(beatmap).HitObjects);
        Assert.Equal(2, tochiRes.osbTK.Client.Runtime.Beatmap.ControlPoints(beatmap).ControlPoints.Count);
        Assert.Single(tochiRes.osbTK.Client.Runtime.Beatmap.TimingPoints(beatmap).TimingPoints);
        Assert.True(tochiRes.osbTK.Client.Runtime.Beatmap.TimingTicks(beatmap, 1000, 4, 0).Ticks.Count >= 5);

        string dir = Path.Combine(Path.GetTempPath(), $"osbtk-mapset-{Guid.NewGuid():N}");
        using Client.Runtime.Generator sb = new();
        try
        {
            LoadBeatmapResult loaded = sb.LoadBeatmap(RichOsu);
            Assert.Equal(1, loaded.HitObjects);
            Assert.Equal(1, sb.BeatmapCount());
            Assert.Equal(1, sb.Beatmaps().Count);
            Assert.Equal(42, sb.GetBeatmap("Hard").Id);
            Assert.Single(sb.HitObjects().HitObjects);
            Assert.Equal(2, sb.ControlPoints().ControlPoints.Count);
            Assert.Single(sb.TimingPoints().TimingPoints);
            Assert.True(sb.TimingTicks(1000, 4, 0).Ticks.Count >= 5);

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
        Camera3dState state = tochiRes.osbTK.Client.Runtime.Camera3d.StateAt(cameraInput, 0);
        Vector4 projected = tochiRes.osbTK.Client.Runtime.Camera3d.ToScreenSpace(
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
        Assert.Equal(expected, tochiRes.osbTK.Client.Runtime.Camera3d.LinearizeZ(state, 0.5), 6);
        Assert.Equal(1.0, tochiRes.osbTK.Client.Runtime.Camera3d.OpacityAt(state, 5), 6);

        Node3d extended = tochiRes.osbTK.Client.Runtime.Line3d.CreateEx(
            new Line3dExCreateOptions
            {
                TexturePath = "sb/body.png",
                EdgeSprite = "sb/edge.png",
                CapSprite = "sb/cap.png",
                StartThickness = 1,
                EndThickness = 3,
                OrientedCaps = true,
            }
        );
        Assert.Equal(Node3dKind.LineEx, extended.Kind);
        Assert.Equal("sb/edge.png", extended.EdgeSprite);
        Assert.Equal(3, extended.EndThickness[0].Value);

        var node = new Node3d(
            drawBelowParent: true,
            rotationQuaternion: new List<Keyframe4>
            {
                new(0, new List<double> { 0, 0, 0, 1 }),
            },
            rotationX: new List<Keyframe1> { new(0, 0), new(1000, 1) },
            sorter: SorterType.ByIndex,
            sprite: "sb/dot.png"
        );
        Object3dState objectState = tochiRes.osbTK.Client.Runtime.Object3d.StateAt(node, 500);
        Assert.Equal(500, objectState.Time);
        Assert.Equal(0.5, objectState.RotationXyz.X, 6);
        Assert.Equal(0.4667, objectState.RotationBefore.X, 3);
        Object3dState flipped = tochiRes.osbTK.Client.Runtime.Object3d.RotationFlip(objectState, true);
        Assert.Equal(-0.5, flipped.RotationXyz.X, 6);
    }

    [Fact]
    public void SupportsWriterSettingsSplittingAndWriteOsb()
    {
        using Client.Runtime.Generator sb = new();
        Layer layer = sb.GetLayer("Foreground");
        Sprite sprite = layer.CreateSprite(
            "sb/dot.png",
            OsbOrigin.Centre,
            new Vector2 { X = 10.26, Y = 40.74 }
        );
        sprite.Move(
            Easing.None,
            0.7,
            100.2,
            new Vector2 { X = 10.55, Y = 20.45 },
            new Vector2 { X = 30.25, Y = 40.75 }
        );
        var settings = new ExportSettings(
            numberPrecision: 1,
            useFloatForMove: false,
            useFloatForTime: false
        );
        string written = sprite.WriteOsb(new ExportSettings(
            numberPrecision: 1,
            useFloatForMove: false,
            useFloatForTime: false
        ));
        Assert.Contains("Sprite,Foreground,Centre,\"sb/dot.png\",10.3,40.7", written);
        Assert.Contains("M,0,0,100,11,20,30,41", written);

        Client.Runtime.Sample sample = layer.CreateSample("audio/hit.wav", 50.8, 80.6);
        string sampleText = sample.WriteOsb(
            new SampleWriteOsbOptions
            {
                ExportSettings = new ExportSettings(useFloatForTime: false),
            }
        );
        Assert.Equal("Sample,50,Foreground,\"audio/hit.wav\",80.6\n", sampleText);

        Sprite split = layer.CreateSprite("sb/split.png", OsbOrigin.Centre);
        split.SetInitialState(new SpriteInitialStateOptions { CommandSplitThreshold = 2 });
        for (int index = 0; index < 5; index++)
        {
            split.Fade(Easing.None, index * 100, (index + 1) * 100, 0, 1);
        }
        string splitText = split.WriteOsb();
        Assert.Equal(
            3,
            splitText.Split('\n').Count(line => line.StartsWith("Sprite,"))
        );

        string exported = tochiRes.osbTK.Client.Libraries.Optimize.ExportOsb(
            new ExportOsbOptions
            {
                Text = "osu file format v14\n\n[Events]\nSprite,Foreground,Centre,\"sb/dot.png\",10.26,40.74\n M,0,0,100.4,10.55,20.45,30.25,40.75\n",
                ExportSettings = settings,
            }
        );
        Assert.Contains("M,0,0,100,11,20,30,41", exported);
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
