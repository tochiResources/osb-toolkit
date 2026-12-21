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
            "[Events]\nSprite,Foreground,Centre,\"sb/dot.png\",320,240\n F,0,0,100,0,1\n F,0,0,100,0,1\n",
            new OptimizeOptions(deduplicate: true)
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
        string output = Path.Combine(
            Path.GetTempPath(),
            $"osbtk-csharp-render-{Guid.NewGuid():N}.png"
        );
        try
        {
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
        finally
        {
            File.Delete(output);
        }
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
        Storyboard storyboard = effect.Generate();
        Assert.Equal(1, effect.SpriteCount());
        Assert.Single(storyboard.Layers.Single(layer => layer.Identifier == "Foreground").Sprites);
    }

    private sealed class Pulse : Generator
    {
        public override Storyboard Generate()
        {
            Layer layer = GetLayer("Foreground");
            Sprite sprite = layer.CreateSprite("sb/dot.png", OsbOrigin.Centre);
            sprite.Fade(0, 1.0);
            return base.Generate();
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
        Assert.Equal(0.0, Entry.Helpers.AmplifyEasing(OsbEasing.InQuad, 0.5, 2.0), 6);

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
        JObject result = JObject.FromObject(tochiRes.osbTK.Client.Libraries.Helpers.Call(options));
        Assert.Equal(6.0, result["keys"]![1]!["value"]![0]!.Value<double>(), 6);
        Assert.Equal(8.0, result["keys"]![1]!["value"]![1]!.Value<double>(), 6);
    }

}
