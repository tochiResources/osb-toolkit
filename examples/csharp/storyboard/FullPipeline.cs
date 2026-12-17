// End-to-end storyboard pipeline: beatmap parsing -> timeline context ->
// scene graph -> world bake -> diagnostics -> optimized `.osb` export ->
// parser round-trip -> host file output.

using tochiRes.osbTK.Client;
using tochiRes.osbTK.Client.Runtime;
using tochiRes.osbTK.Model;

using OsbExamples.Shared;

using Diagnostics = tochiRes.osbTK.Client.Libraries.Diagnostics;
using Optimize = tochiRes.osbTK.Client.Libraries.Optimize;
using Parsing = tochiRes.osbTK.Client.Core.Parsing;
using Object2dModel = tochiRes.osbTK.Model.Object2d;
using Object2dRuntime = tochiRes.osbTK.Client.Runtime.Object2d;
using Scene2dModel = tochiRes.osbTK.Model.Scene2d;
using Scene2dRuntime = tochiRes.osbTK.Client.Runtime.Scene2d;
using Node2dModel = tochiRes.osbTK.Model.Node2d;
using StoryboardModel = tochiRes.osbTK.Model.Storyboard;
using TimelineContextClient = tochiRes.osbTK.Client.Libraries.TimelineContext;
using TimelineContextModel = tochiRes.osbTK.Model.TimelineContext;
using Generator = tochiRes.osbTK.Client.Runtime.Generator;

namespace OsbExamples.Storyboard;

public static class FullPipeline
{
    public static void Main()
    {
        tochiRes.osbTK.Model.Beatmap easy = Parsing.ParseOsu(ExampleHelpers.Osu.Replace("Version:Normal", "Version:Easy"));
        tochiRes.osbTK.Model.Beatmap hard = Parsing.ParseOsu(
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

        Scene2dModel scene;
        using (Scene2dRuntime sceneClient = new())
        {
            var root = sceneClient.CreateNode(
                new Node2dCreateOptions { Name = "root", Layer = OsbLayer.Foreground }
            );
            var backdropClient = sceneClient.CreateSprite(
                new Sprite2dCreateOptions
                {
                    TexturePath = "sb/bg.png",
                    Name = "backdrop",
                    Origin = OsbOrigin.Centre,
                }
            );
            Node2dModel backdrop = ExampleHelpers.AsModel<Node2dModel>(backdropClient.Value);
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
            var titleClient = sceneClient.CreateSprite(
                new Sprite2dCreateOptions
                {
                    TexturePath = "sb/title.png",
                    Name = "title",
                    Origin = OsbOrigin.Centre,
                }
            );
            Node2dModel title = ExampleHelpers.AsModel<Node2dModel>(titleClient.Value);
            title.Transform = new Transform2d(
                position: new Channel2d([new ChannelKeyframe(0, [427, 220])]),
                opacity: new Channel2d(
                    [
                        new ChannelKeyframe(0, [0]),
                        new ChannelKeyframe(500, [1]),
                    ]
                )
            );
            using var rootObject = new Object2dRuntime(
                ExampleHelpers.AsModel<Object2dModel>(root.Value)
            );
            var withChildren = rootObject.AddChildren(
                [new Node2dChild(backdrop), new Node2dChild(title)]
            );
            scene = new Scene2dModel(
                root: ExampleHelpers.AsModel<Node2dModel>(withChildren.Value)
            );
        }
        timeline = TimelineContextClient.AddScene(
            new TimelineContextAddSceneOptions
            {
                Timeline = timeline,
                Scene = new Scene(scene2d: scene),
            }
        );

        using Generator generator = new();
        using var world = generator.CreateWorld(new WorldCreateOptions { Name = "pipeline-world" });
        using var withTimeline = world.AddTimeline(
            new WorldAddTimelineOptions { Timeline = timeline }
        );
        StoryboardModel storyboard = withTimeline.Generate(
            new WorldGenerateOptions
            {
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
