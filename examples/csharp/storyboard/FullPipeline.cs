// End-to-end storyboard pipeline: beatmap parsing -> timeline context ->
// scene graph -> world bake -> diagnostics -> optimized `.osb` export ->
// parser round-trip -> host file output.

using tochiRes.osbTK.Client;
using tochiRes.osbTK.Model;

using OsbExamples.Shared;

using Diagnostics = tochiRes.osbTK.Client.Libraries.Diagnostics;
using Optimize = tochiRes.osbTK.Client.Libraries.Optimize;
using Parsing = tochiRes.osbTK.Client.Core.Parsing;
using Scene2dClient = tochiRes.osbTK.Client.Libraries.Scene2d;
using Scene2dModel = tochiRes.osbTK.Model.Scene2d;
using StoryboardModel = tochiRes.osbTK.Model.Storyboard;
using TimelineContextClient = tochiRes.osbTK.Client.Libraries.TimelineContext;
using TimelineContextModel = tochiRes.osbTK.Model.TimelineContext;
using WorldClient = tochiRes.osbTK.Client.Libraries.World;
using WorldModel = tochiRes.osbTK.Model.World;

namespace OsbExamples.Storyboard;

public static class FullPipeline
{
    public static void Main()
    {
        Beatmap easy = Parsing.ParseOsu(ExampleHelpers.Osu.Replace("Version:Normal", "Version:Easy"));
        Beatmap hard = Parsing.ParseOsu(
            ExampleHelpers.Osu.Replace("Version:Normal", "Version:Hard").Replace("0,500,4", "0,400,4")
        );

        TimelineContextModel timeline = TimelineContextClient.Create(
            new TimelineContextCreateOptions
            {
                Name = "full-pipeline",
                StartTime = 0,
                EndTime = 1000,
            }
        );
        timeline = TimelineContextClient.AssignMapset(
            new TimelineContextAssignMapsetOptions
            {
                Timeline = timeline,
                Mapset = new Mapset(name: "pipeline-mapset", beatmaps: [easy, hard]),
                Select = true,
            }
        );
        timeline = TimelineContextClient.SelectDifficulty(
            new TimelineContextSelectDifficultyOptions { Timeline = timeline, Difficulty = "Hard" }
        );
        OptionalBeatmapResult activeBeatmap = TimelineContextClient.ActiveBeatmap(timeline);
        TimelineContextInfo info = TimelineContextClient.ContextInfo(
            new TimelineContextTimeOptions { Timeline = timeline, Time = 500 }
        );

        Node2d root = Scene2dClient.CreateNode(
            new Scene2dCreateNodeOptions { Name = "root", Layer = OsbLayer.Foreground }
        );
        Node2d backdrop = Scene2dClient.CreateSprite(
            new Sprite2dCreateOptions
            {
                TexturePath = "sb/bg.png",
                Name = "backdrop",
                Origin = OsbOrigin.Centre,
            }
        );
        backdrop.Transform = new Transform2d(
            position: new Channel2d(
                [
                    new ChannelKeyframe(0, [427, 240]),
                    new ChannelKeyframe(1000, [427, 230]),
                ]
            ),
            scale: new Channel2d(
                [
                    new ChannelKeyframe(0, [1.05, 1.05]),
                    new ChannelKeyframe(1000, [1, 1]),
                ]
            ),
            opacity: new Channel2d([new ChannelKeyframe(0, [1])])
        );
        Node2d title = Scene2dClient.CreateSprite(
            new Sprite2dCreateOptions
            {
                TexturePath = "sb/title.png",
                Name = "title",
                Origin = OsbOrigin.Centre,
            }
        );
        title.Transform = new Transform2d(
            position: new Channel2d([new ChannelKeyframe(0, [427, 220])]),
            opacity: new Channel2d(
                [
                    new ChannelKeyframe(0, [0]),
                    new ChannelKeyframe(500, [1]),
                ]
            )
        );
        Scene2dModel scene = Scene2dClient.AddChildren(
            new Scene2dAddChildrenOptions
            {
                Children = [backdrop, title],
                Scene = new Scene2dModel(root: root),
            }
        );
        timeline = TimelineContextClient.AddScene(
            new TimelineContextAddSceneOptions
            {
                Timeline = timeline,
                Scene = new Scene(scene2d: scene),
            }
        );

        WorldModel world = WorldClient.Create(new WorldCreateOptions { Name = "pipeline-world" });
        world = WorldClient.AddTimeline(new WorldAddTimelineOptions { World = world, Timeline = timeline });
        StoryboardModel storyboard = WorldClient.Generate(
            new WorldGenerateOptions
            {
                World = world,
                Options = new BakeOptions(startTime: 0, endTime: 1000),
            }
        );
        DiagnosticReport report = Diagnostics.DiagnoseStoryboard(storyboard);
        OptimizeResult exported = Optimize.OptimizeStoryboard(
            new OptimizeStoryboardOptions
            {
                Storyboard = storyboard,
                Options = new OptimizeOptions(),
                ExportSettings = new ExportSettings(useFloatForTime: false, numberPrecision: 3),
            }
        );
        ParseOsbResult parsed = Parsing.ParseOsb(exported.Osb);

        string rootDir = ExampleHelpers.CreateTempRoot("full-pipeline");
        try
        {
            string outputPath = Path.Combine(rootDir, "full-pipeline.osb");
            File.WriteAllText(outputPath, exported.Osb);
            long bytes = new FileInfo(outputPath).Length;

            ExampleHelpers.Print(
                new
                {
                    difficulty = info.ActiveDifficulty,
                    activeBeatmap = activeBeatmap.Beatmap?.VarVersion,
                    bpm = info.Bpm,
                    layers = storyboard.Layers.Count,
                    sprites = storyboard.Layers.Sum(layer => layer.Sprites.Count),
                    parsedSprites = parsed.SpriteCount,
                    diagnostics = new { errors = report.ErrorCount, warnings = report.WarningCount },
                    commandsBefore = exported.Stats.CommandsBefore,
                    commandsAfter = exported.Stats.CommandsAfter,
                    bytes,
                }
            );
        }
        finally
        {
            ExampleHelpers.RemoveTempRoot(rootDir);
        }
    }
}
