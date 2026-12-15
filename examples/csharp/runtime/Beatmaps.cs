// Runtime beatmap loading, mapset context queries and the Beatmap/ControlPoint clients.

using tochiRes.osbTK;
using tochiRes.osbTK.Client;
using tochiRes.osbTK.Model;

using static tochiRes.osbTK.osb;

using BeatmapClient = tochiRes.osbTK.Client.Runtime.Beatmap;
using BeatmapModel = tochiRes.osbTK.Model.Beatmap;
using ControlPointClient = tochiRes.osbTK.Client.Runtime.ControlPoint;
using ControlPointModel = tochiRes.osbTK.Model.ControlPoint;

using OsbExamples.Shared;

namespace OsbExamples.Runtime;

public static class Beatmaps
{
    public static void Main()
    {
        string root = ExampleHelpers.CreateTempRoot("runtime-beatmaps");
        string osuPath = Path.Combine(root, "map.osu");
        File.WriteAllText(osuPath, ExampleHelpers.Osu);
        try
        {
            Storyboarding.CreateStoryboard(
                new Storyboarding.StoryboardOptions { Width = 640, Height = 480 },
                sb =>
                {
                    LoadBeatmapResult loaded = sb.Generator.LoadBeatmap(ExampleHelpers.Osu);
                    object loadedFile = ExampleHelpers.Attempt(
                        "Generator.loadBeatmapFile",
                        () => sb.Generator.LoadBeatmapFile(osuPath)
                    );
                    double beatmapCount = sb.Generator.BeatmapCount();
                    BeatmapsResult beatmaps = sb.Generator.Beatmaps();
                    bool selected = sb.Generator.SelectBeatmap("Normal");
                    BeatmapModel beatmap = sb.Generator.GetBeatmap("Normal");
                    BeatmapModel activeBeatmap = sb.Beatmap!;
                    HitObjectsResult hitObjects = sb.Generator.HitObjects();
                    ControlPointsResult controlPoints = sb.Generator.ControlPoints();
                    TimingPointsResult timingPoints = sb.Generator.TimingPoints();
                    TimingTicksResult timingTicks = sb.Generator.TimingTicks(
                        new TimingTickSpanOptions
                        {
                            StartTime = 0,
                            EndTime = 2000,
                            SnapDivisor = 4,
                        }
                    );
                    ControlPointModel timingPointAt = sb.Generator.TimingPointAt(1000);
                    ControlPointModel? controlPointAt = sb.Generator.ControlPointAt(1000);

                    BeatmapClient beatmapClient = osb.BeatmapClient;
                    BeatmapModel beatmapInfo = beatmapClient.Info(beatmap);
                    double beatmapDifficulty = beatmapClient.DifficultyRange(
                        new DifficultyRangeOptions
                        {
                            Difficulty = 5,
                            Max = 10,
                            Mid = 6,
                            Min = 4,
                        }
                    );
                    double bpmAt = beatmapClient.BpmAt(beatmap, 1000);
                    double beatDurationAt = beatmapClient.BeatDurationAt(beatmap, 1000);
                    OptionalControlPointResult beatmapControlPoint = beatmapClient.ControlPointAt(
                        beatmap,
                        1000
                    );
                    ControlPointsResult beatmapControlPoints = beatmapClient.ControlPoints(beatmap);
                    ControlPointModel beatmapTimingPoint = beatmapClient.TimingPointAt(beatmap, 1000);
                    TimingPointsResult beatmapTimingPoints = beatmapClient.TimingPoints(beatmap);
                    HitObjectsResult beatmapHitObjects = beatmapClient.HitObjects(beatmap);
                    double beatmapHitObjectCount = beatmapClient.HitObjectCount(beatmap);
                    TimingTicksResult beatmapTicks = beatmapClient.TimingTicks(
                        new TimingTickOptions
                        {
                            Beatmap = beatmap,
                            StartTime = 0,
                            EndTime = 1000,
                            SnapDivisor = 4,
                        }
                    );

                    ControlPointClient controlPointClient = osb.ControlPointClient;
                    ControlPointModel controlPoint = beatmap.TimingPoints[0];
                    double cpBpm = controlPointClient.Bpm(controlPoint);
                    bool cpInherited = controlPointClient.IsInherited(controlPoint);

                    ExampleHelpers.Print(
                        new
                        {
                            loaded = loaded.HitObjects,
                            loadedFile,
                            beatmapCount,
                            beatmaps = beatmaps.Count,
                            selected,
                            title = beatmapInfo.Title,
                            active = activeBeatmap.VarVersion,
                            hitObjects = hitObjects.HitObjects.Count,
                            controlPoints = controlPoints.ControlPoints.Count,
                            timingPoints = timingPoints.TimingPoints.Count,
                            timingTicks = timingTicks.Ticks.Count,
                            timingPointAt = timingPointAt.Time,
                            controlPointAt = controlPointAt?.Time,
                            difficulty = beatmapDifficulty,
                            bpmAt,
                            beatDurationAt,
                            cp = beatmapControlPoint.ControlPoint?.Time,
                            cpCount = beatmapControlPoints.ControlPoints.Count,
                            timingPoint = beatmapTimingPoint.Time,
                            timingPointCount = beatmapTimingPoints.TimingPoints.Count,
                            beatmapHitObjects = beatmapHitObjects.HitObjects.Count,
                            hitObjectCount = beatmapHitObjectCount,
                            ticks = beatmapTicks.Ticks.Count,
                            cpBpm,
                            cpInherited,
                        }
                    );
                }
            );
        }
        finally
        {
            ExampleHelpers.RemoveTempRoot(root);
        }
    }
}
