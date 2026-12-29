// Runtime mapset loading, mapset context queries and the Beatmap/ControlPoint clients.

using tochiRes.osbTK;
using tochiRes.osbTK.Client;
using tochiRes.osbTK.Model;

using static tochiRes.osbTK.osb;

using BeatmapRuntime = tochiRes.osbTK.Client.Runtime.Beatmap;
using BeatmapModel = tochiRes.osbTK.Model.Beatmap;
using ControlPointRuntime = tochiRes.osbTK.Client.Runtime.ControlPoint;
using ControlPointModel = tochiRes.osbTK.Model.ControlPoint;

using OsbExamples;

namespace OsbExamples.Runtime;

public static class Beatmaps
{
    public static void Main()
    {
        string root = ExampleHelpers.CreateTempRoot("runtime-beatmaps");
        // Load the mapset folder and pick a difficulty by name; load a single
        // `.osu` file only when that one file is wanted.
        File.WriteAllText(Path.Combine(root, "map.osu"), ExampleHelpers.Osu);
        try
        {
            Storyboarding.CreateStoryboard(
                new Storyboarding.StoryboardOptions { Width = 640, Height = 480 },
                sb =>
                {
                    // Load the whole mapset folder, then pick a difficulty by name.
                    BeatmapsResult mapset = sb.LoadMapset(root);
                    double beatmapCount = sb.BeatmapCount();
                    BeatmapsResult beatmaps = sb.Beatmaps();
                    bool selected = sb.SelectBeatmap("Normal");
                    BeatmapRuntime beatmap = sb.GetBeatmap("Normal");
                    BeatmapModel activeBeatmap = sb.Beatmap()!;

                    // Read the beatmap: hit objects, control points, timing points and ticks.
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

                    // Timing queries at a time: the active timing point, control point, BPM and
                    // beat length.
                    ControlPointModel timingPointAt = sb.TimingPointAt(1000);
                    ControlPointModel? controlPointAt = sb.ControlPointAt(1000);

                    BeatmapModel beatmapInfo = ExampleHelpers.AsModel<BeatmapModel>(
                        beatmap.Info().Value
                    );

                    double beatmapDifficulty = beatmap.DifficultyRange(
                        new DifficultyRangeOptions
                        {
                            Difficulty = 5,
                            Max = 10,
                            Mid = 6,
                            Min = 4,
                        }
                    );

                    double bpmAt = beatmap.BpmAt(1000);
                    double beatDurationAt = beatmap.BeatDurationAt(1000);
                    OptionalControlPointResult beatmapControlPoint = beatmap.ControlPointAt(1000);
                    ControlPointsResult beatmapControlPoints = beatmap.ControlPoints();
                    ControlPointRuntime beatmapTimingPoint = beatmap.TimingPointAt(1000);
                    TimingPointsResult beatmapTimingPoints = beatmap.TimingPoints();
                    HitObjectsResult beatmapHitObjects = beatmap.HitObjects();
                    double beatmapHitObjectCount = beatmap.HitObjectCount();

                    TimingTicksResult beatmapTicks = beatmap.TimingTicks(
                        new TimingTickOptions
                        {
                            StartTime = 0,
                            EndTime = 1000,
                            SnapDivisor = 4,
                        }
                    );

                    ControlPointModel controlPoint = controlPoints.ControlPoints[0];
                    using ControlPointRuntime cp = new(controlPoint);
                    double cpBpm = cp.Bpm();
                    bool cpInherited = cp.IsInherited();

                    ExampleHelpers.Print(
                        new
                        {
                            mapset = mapset.Beatmaps.Select(map => map.VarVersion).ToList(),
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
                            timingPoint = ExampleHelpers
                                .AsModel<ControlPointModel>(beatmapTimingPoint.Value)
                                .Time,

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
