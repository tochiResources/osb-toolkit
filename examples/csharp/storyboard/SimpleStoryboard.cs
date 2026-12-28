// A minimal, runnable storyboard authored entirely through the osbClient
// generated runtime client. No texture/audio files are required to author the
// model; the storyboard is read back, exported to `.osb` text, diagnosed, and
// round-tripped through the parser.

using tochiRes.osbTK;
using tochiRes.osbTK.Client;
using tochiRes.osbTK.Model;

using Animation = tochiRes.osbTK.Client.Runtime.Animation;
using Group = tochiRes.osbTK.Client.Runtime.Group;
using Layer = tochiRes.osbTK.Client.Runtime.Layer;
using Sprite = tochiRes.osbTK.Client.Runtime.Sprite;
using StoryboardModel = tochiRes.osbTK.Model.Storyboard;
using Diagnostics = tochiRes.osbTK.Client.Libraries.Diagnostics;
using Optimize = tochiRes.osbTK.Client.Libraries.Optimize;
using Parsing = tochiRes.osbTK.Client.Core.Parsing;

using static tochiRes.osbTK.osb;

using OsbExamples;

namespace OsbExamples.Storyboard;

public static class SimpleStoryboard
{
    public static void Main()
    {
        Storyboarding.CreateStoryboard(
            new Storyboarding.StoryboardOptions { Width = 640, Height = 480 },
            sb =>
            {
                // The background sprite fades in and slowly zooms and drifts.
                Layer background = sb.GetLayer("Background");

                Sprite backdrop = background.CreateSprite(
                    "sb/bg.png",
                    OsbOrigin.Centre,
                    new Vector2(320, 240)
                );

                backdrop.Fade(OsbEasing.OutQuad, 0, 800, 0, 1);
                backdrop.Scale(OsbEasing.OutSine, 0, 4000, 1.05, 1.0);

                backdrop.Move(
                    OsbEasing.OutQuad,
                    0,
                    4000,
                    new Vector2(320, 245),
                    new Vector2(320, 235)
                );

                // The title pops in on the foreground layer.
                Layer foreground = sb.GetLayer("Foreground");

                Sprite title = foreground.CreateSprite(
                    "sb/title.png",
                    OsbOrigin.Centre,
                    new Vector2(320, 220)
                );

                title.Fade(OsbEasing.OutBack, 500, 1200, 0, 1);
                title.ScaleVec(0, new Vector2(0.8, 0.8));

                title.Anchor(
                    OsbEasing.OutQuad,
                    500,
                    1200,
                    new Vector2(0, 0),
                    new Vector2(12, 6)
                );

                // A looping pulse, then a trigger-group flash.
                title.StartLoopGroup(1500, 3);
                title.Fade(OsbEasing.OutQuad, 0, 250, 1, 0.35);
                title.Fade(OsbEasing.InQuad, 250, 500, 0.35, 1);
                title.EndGroup();

                title.StartTriggerGroup("Passing", 2500, 3200, 1);
                title.Fade(OsbEasing.None, 0, 150, 1, 0);
                title.Fade(OsbEasing.None, 150, 300, 0, 1);
                title.EndGroup();

                // A typed animation handle plus a typed sound sample.
                Animation particle = foreground.CreateAnimation(
                    "sb/particle.png",
                    4,
                    50,
                    OsbLoopType.LoopForever,
                    OsbOrigin.Centre,
                    new Vector2(160, 320)
                );

                particle.Move(
                    OsbEasing.OutExpo,
                    0,
                    3000,
                    new Vector2(160, 320),
                    new Vector2(500, 120)
                );

                particle.Scale(OsbEasing.InQuad, 0, 3000, 1, 0);
                particle.Additive(0, 3000);
                foreground.CreateSample("audio/hit.wav", 2500, 80);

                // A nested group with a transform, reversed depth and custom indices.
                Layer group = sb.GetLayer("Group");
                Group child = group.CreateGroup();
                child.Rotate(OsbEasing.InOutSine, 0, 1500, 0, 0.35);
                child.Fade(OsbEasing.OutQuad, 0, 1500, 1, 0.8);
                child.ReverseDepth(true);
                child.AddIndex(3);
                child.AddIndex(-1);

                Sprite accent = child.CreateSprite(
                    "sb/accent.png",
                    OsbOrigin.Centre,
                    new Vector2(320, 360)
                );

                accent.Command(
                    new CommandOptions
                    {
                        Kind = CommandRequestKind.Move,
                        StartTime = 0,
                        EndTime = 1500,
                        Easing = new CubicBezierEasing(0.42, 0, 0.58, 1),
                        Start = new Vector2(320, 360),
                        End = new Vector2(320, 300),
                    }
                );

                // Inspect the live model and helper-created handles.
                StoryboardModel storyboard = sb.Storyboard();
                int spriteCount = sb.SpriteCount();
                DiagnosticReport report = Diagnostics.DiagnoseStoryboard(storyboard);

                // Lossless `.osb` export from the live model.
                OptimizeResult exported = Optimize.OptimizeStoryboard(
                    new OptimizeStoryboardOptions
                    {
                        Storyboard = storyboard,
                        Options = new OptimizeOptions(),
                        ExportSettings = new ExportSettings(
                            useFloatForTime: false,
                            numberPrecision: 3
                        ),
                    }
                );

                ParseOsbResult parsed = Parsing.ParseOsb(exported.Osb);

                // Round-trip `.osu` text through the parser/exporter, and load it
                // into the live generator context.
                Beatmap beatmap = Parsing.ParseOsu(ExampleHelpers.Osu);
                LoadBeatmapResult loaded = sb.LoadBeatmap(ExampleHelpers.Osu);
                double beatmapCount = sb.BeatmapCount();

                // Write the generated `.osb` with the host filesystem.
                string outputPath = Path.Combine(
                    Path.GetTempPath(),
                    "osbtk-cs-simple-storyboard.osb"
                );

                File.WriteAllText(outputPath, exported.Osb);
                long bytes = new FileInfo(outputPath).Length;

                ExampleHelpers.Print(
                    new
                    {
                        outputPath,
                        sprites = spriteCount,
                        parsedSprites = parsed.SpriteCount,
                        parsedBeatmap = beatmap.AudioFilename,
                        loadedHitObjects = loaded.HitObjects,
                        beatmapCount,
                        diagnostics = new
                        {
                            errors = report.ErrorCount,
                            warnings = report.WarningCount,
                        },

                        stats = exported.Stats,
                        bytes,
                    }
                );
            }
        );
    }
}
