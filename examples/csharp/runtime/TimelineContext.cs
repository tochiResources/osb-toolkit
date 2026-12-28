// Runtime timeline context: mapset assignment, difficulty selection,
// timeline-hosted scenes and world baking.

using tochiRes.osbTK.Client;
using tochiRes.osbTK.Client.Runtime;
using tochiRes.osbTK.Model;

using Parsing = tochiRes.osbTK.Client.Core.Parsing;
using OsbExamples;

using Object2dModel = tochiRes.osbTK.Model.Object2d;
using Object2dRuntime = tochiRes.osbTK.Client.Runtime.Object2d;
using Scene2dModel = tochiRes.osbTK.Model.Scene2d;
using Scene2dRuntime = tochiRes.osbTK.Client.Runtime.Scene2d;
using Node2dModel = tochiRes.osbTK.Model.Node2d;
using StoryboardModel = tochiRes.osbTK.Model.Storyboard;
using TimelineContextClient = tochiRes.osbTK.Client.Libraries.TimelineContext;
using TimelineContextModel = tochiRes.osbTK.Model.TimelineContext;
using Generator = tochiRes.osbTK.Client.Runtime.Generator;

namespace OsbExamples.Runtime;

public static class TimelineContext
{
    public static void Main()
    {
        tochiRes.osbTK.Model.Beatmap easy = Parsing.ParseOsu(
            ExampleHelpers.Osu.Replace("Version:Normal", "Version:Easy")
        );

        tochiRes.osbTK.Model.Beatmap hard = Parsing.ParseOsu(
            ExampleHelpers.Osu.Replace(
                "Version:Normal",
                "Version:Hard"
            ).Replace("0,500,4", "0,400,4")
        );

        TimelineContextModel timeline = TimelineContextClient.Create(
            new TimelineContextCreateOptions
            {
                Name = "runtime-timeline",
                StartTime = 0,
                EndTime = 4000,
            }
        );

        // Assign a mapset to the timeline and select the difficulty its queries read.
        timeline = TimelineContextClient.AssignMapset(
            new TimelineContextAssignMapsetOptions
            {
                Timeline = timeline,
                Mapset = new Mapset(name: "demo-mapset", beatmaps: [easy, hard]),
                Select = true,
            }
        );

        timeline = TimelineContextClient.SelectDifficulty(
            new TimelineContextSelectDifficultyOptions { Timeline = timeline, Difficulty = "Hard" }
        );

        OptionalBeatmapResult active = TimelineContextClient.ActiveBeatmap(timeline);

        TimelineContextInfo info = TimelineContextClient.ContextInfo(
            new TimelineContextTimeOptions { Timeline = timeline, Time = 1000 }
        );

        Scene2dModel scene;
        using (Scene2dRuntime sceneClient = new())
        {
            var root = sceneClient.CreateNode(new Node2dCreateOptions());

            var sprite = sceneClient.GetLayer2d(
                "main"
            ).CreateSprite("sb/dot.png", OsbOrigin.Centre, "dot");

            using var rootObject = new Object2dRuntime(
                ExampleHelpers.AsModel<Object2dModel>(root.Value)
            );

            var withChild = rootObject.AddChild(
                ExampleHelpers.AsModel<Node2dModel>(sprite.Value)
            );

            scene = new Scene2dModel(
                name: "timeline-scene",
                root: ExampleHelpers.AsModel<Node2dModel>(withChild.Value)
            );
        }

        // Timelines host scenes, and worlds host timelines.
        timeline = TimelineContextClient.AddScene(
            new TimelineContextAddSceneOptions
            {
                Timeline = timeline,
                Scene = new Scene(scene2d: scene),
            }
        );

        using Generator generator = new();
        using var world = generator.CreateWorld(new WorldCreateOptions { Name = "timeline-world" });

        using var withTimeline = world.AddTimeline(
            new WorldAddTimelineOptions { Timeline = timeline }
        );

        ActiveItemResult activeTimeline = withTimeline.ActiveTimeline(
            new WorldTimeOptions { Time = 1000 }
        );

        // Generate the world, then reduce the generated commands.
        StoryboardModel baked = withTimeline.Generate(
            new WorldGenerateOptions
            {
                Options = new BakeOptions(startTime: 0, endTime: 0),
            }
        );

        ExampleHelpers.Print(
            new
            {
                timeline = timeline.Name,
                mapset = info.ActiveMapset,
                difficulty = info.ActiveDifficulty,
                activeBeatmap = active.Beatmap?.VarVersion,
                bpm = info.Bpm,
                activeTimeline = new { found = activeTimeline.Found, name = activeTimeline.Name },
                sprites = baked.Layers.Sum(layer => layer.Sprites.Count),
            }
        );
    }
}
