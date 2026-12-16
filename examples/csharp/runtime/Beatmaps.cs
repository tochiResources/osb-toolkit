// Runtime beatmap loading, mapset context queries and the Beatmap/ControlPoint clients.

using tochiRes.osbTK;
using tochiRes.osbTK.Client;
using tochiRes.osbTK.Model;

using static tochiRes.osbTK.osb;

using BeatmapRuntime = tochiRes.osbTK.Client.Libraries.Beatmap;
using BeatmapModel = tochiRes.osbTK.Model.Beatmap;
using ControlPointRuntime = tochiRes.osbTK.Client.Libraries.ControlPoint;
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
                    LoadBeatmapResult loaded = sb.LoadBeatmap(ExampleHelpers.Osu);
                    object loadedFile = ExampleHelpers.Attempt(
                        "Generator.loadBeatmapFile",
                        () => sb.LoadBeatmapFile(osuPath)
                    );
                    double beatmapCount = sb.BeatmapCount();
                    BeatmapsResult beatmaps = sb.Beatmaps();
                    bool selected = sb.SelectBeatmap("Normal");
                    BeatmapModel beatmap = sb.GetBeatmap("Normal");
                    BeatmapModel activeBeatmap = sb.Beatmap()!;
                    HitObjectsResult hitObjects = sb.HitObjects();
                    ControlPointsResult controlPoints = sb.ControlPoints();
                    TimingPointsResult timingPoints = sb.TimingPoints();
                    TimingTicksResult timingTicks = sb.TimingTicks(
                        new TimingTickSpanOptions
                        {
                            StartTime = 0,
                            EndTime = 2000,
                            SnapDivisor = 4,
                        }
                    );
                    ControlPointModel timingPointAt = sb.TimingPointAt(1000);
                    ControlPointModel? controlPointAt = sb.ControlPointAt(1000);

                    BeatmapModel beatmapInfo = BeatmapRuntime.Info(beatmap);
                    double beatmapDifficulty = BeatmapRuntime.DifficultyRange(
                        new DifficultyRangeOptions
                        {
                            Difficulty = 5,
                            Max = 10,
                            Mid = 6,
                            Min = 4,
                        }
                    );
                    double bpmAt = BeatmapRuntime.BpmAt(beatmap, 1000);
                    double beatDurationAt = BeatmapRuntime.BeatDurationAt(beatmap, 1000);
                    OptionalControlPointResult beatmapControlPoint = BeatmapRuntime.ControlPointAt(
                        beatmap,
                        1000
                    );
                    ControlPointsResult beatmapControlPoints = BeatmapRuntime.ControlPoints(beatmap);
                    ControlPointModel beatmapTimingPoint = BeatmapRuntime.TimingPointAt(beatmap, 1000);
                    TimingPointsResult beatmapTimingPoints = BeatmapRuntime.TimingPoints(beatmap);
                    HitObjectsResult beatmapHitObjects = BeatmapRuntime.HitObjects(beatmap);
                    double beatmapHitObjectCount = BeatmapRuntime.HitObjectCount(beatmap);
                    TimingTicksResult beatmapTicks = BeatmapRuntime.TimingTicks(
                        new TimingTickOptions
                        {
                            Beatmap = beatmap,
                            StartTime = 0,
                            EndTime = 1000,
                            SnapDivisor = 4,
                        }
                    );

                    ControlPointModel controlPoint = beatmap.TimingPoints[0];
                    double cpBpm = ControlPointRuntime.Bpm(controlPoint);
                    bool cpInherited = ControlPointRuntime.IsInherited(controlPoint);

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
