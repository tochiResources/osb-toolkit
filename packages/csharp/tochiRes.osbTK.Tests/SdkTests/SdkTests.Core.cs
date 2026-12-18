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
    public void ExposesTheNativeVersion() => Assert.False(string.IsNullOrEmpty(Entry.Version));

    [Fact]
    public void ExposesTheGeneratedSceneObjectAndTextSurfaces()
    {
        using var scene3d = new tochiRes.osbTK.Client.Runtime.Scene3d();
        var spriteClient = scene3d.GetLayer3d("Foreground").CreateSprite(new Layer3dSpriteCreateOptions { TexturePath = "sb/dot.png", Origin = 4 }
        );
        Node3d sprite = AsModel<Node3d>(spriteClient.Value);
        Assert.Equal(Node3dKind.Sprite, sprite.Kind);
        var scene = new Scene
        {
            Scene3d = new Scene3d(
                nodes: new List<Node3d> { sprite }
            ),
        };
        Storyboard storyboard = Entry.Storyboarding.CreateStoryboard(sb =>
            sb.GenerateScene(scene)
        );
        Assert.NotEmpty(storyboard.Layers);

        Node3d mesh = tochiRes.osbTK.Client.Core.Parsing.ParseObj(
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
        TextLayoutResult layout = tochiRes.osbTK.Client.Libraries.Text.Layout("a", atlas);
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
    public void AppliesEasing() => Assert.Equal(0.25, tochiRes.osbTK.Client.Core.Easing.ApplyEasing(OsbEasing.InQuad, 0.5), 6);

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
        Assert.Equal(1, named.SpriteIndex);
        Assert.NotNull(sb.CreateGroup("Effects"));
        Assert.False(typeof(Client.Runtime.Generator).GetMethod("GetSprite") is not null);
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
            OsbEasing.None,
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
        Assert.Equal(2.0, amplified.Intensity);
        sprite.Fade(amplified, 0, 1000, 0, 1);
        sprite.MoveX([0.42, 0.0, 0.58, 1.0], 0, 1000, 0, 1);
        SpriteState early = sprite.StateAt(250);
        Assert.True(early.Opacity < 0.05);
        Assert.InRange(early.Position.X, 0.04, 0.05);
        StoryboardCommand fade = sprite
            .Commands()
            .Commands.Single(command => command.Kind == StoryboardCommandKind.Fade);
        Assert.Equal(2.0, fade.Easing.GetCubicBezierEasing().Intensity);
    }

    [Fact]
    public void RunsTypedKeyframeAndHelperClients()
    {
        Channel2d channel = new(
            new List<ChannelKeyframe>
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
                    new List<ChannelKeyframe>
                    {
                        new(time: 0, value: new List<double> { 0, 2 }),
                        new(time: 100, value: new List<double> { 2, 4 }),
                    }
                ),
                Mode = FlattenMode.Mean,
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
                Easing = OsbEasing.InQuad,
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
                                new List<ChannelKeyframe> { new(time: 0, value: new List<double> { 0 }) }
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

}
