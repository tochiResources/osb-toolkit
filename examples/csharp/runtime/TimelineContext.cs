// Runtime timeline context: mapset assignment, difficulty selection,
// timeline-hosted scenes and world baking.

using tochiRes.osbTK.Client;

using Parsing = tochiRes.osbTK.Client.Core.Parsing;
using tochiRes.osbTK.Model;

using OsbExamples.Shared;

using Scene2dModel = tochiRes.osbTK.Model.Scene2d;
using StoryboardModel = tochiRes.osbTK.Model.Storyboard;
using TimelineContextClient = tochiRes.osbTK.Client.Libraries.TimelineContext;
using TimelineContextModel = tochiRes.osbTK.Model.TimelineContext;
using WorldClient = tochiRes.osbTK.Client.Libraries.World;
using WorldModel = tochiRes.osbTK.Model.World;

namespace OsbExamples.Runtime;

public static class TimelineContext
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
                Name = "runtime-timeline",
                StartTime = 0,
                EndTime = 4000,
            }
        );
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

        Node2d sprite = tochiRes.osbTK.Client.Libraries.Scene2d.CreateSprite(
            new Sprite2dCreateOptions
            {
                TexturePath = "sb/dot.png",
                Name = "dot",
                Origin = OsbOrigin.Centre,
            }
        );
        Scene2dModel scene = tochiRes.osbTK.Client.Libraries.Scene2d.AddChild(
            new Scene2dAddChildOptions
            {
                Child = sprite,
                Scene = new Scene2dModel(name: "timeline-scene"),
            }
        );
        timeline = TimelineContextClient.AddScene(
            new TimelineContextAddSceneOptions
            {
                Timeline = timeline,
                Scene = new Scene(scene2d: scene),
            }
        );

        WorldModel world = WorldClient.Create(new WorldCreateOptions { Name = "timeline-world" });
        world = WorldClient.AddTimeline(new WorldAddTimelineOptions { World = world, Timeline = timeline });
        ActiveItemResult activeTimeline = WorldClient.ActiveTimeline(
            new WorldTimeOptions { World = world, Time = 1000 }
        );
        StoryboardModel baked = WorldClient.Generate(
            new WorldGenerateOptions
            {
                World = world,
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
