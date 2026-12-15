#nullable disable
using tochiRes.osbTK.Api;
using tochiRes.osbTK.Client;
using tochiRes.osbTK.Model;
using Model = tochiRes.osbTK.Model;

namespace tochiRes.osbTK.Client.Runtime;

/// <summary>
/// The OsbClient `Beatmap` client.
/// </summary>
public sealed class Beatmap
{
    private readonly BeatmapAPI api;

    /// <summary>
    /// Creates a new `Beatmap` client.
    /// </summary>
    public Beatmap(BeatmapAPI api)
    {
        this.api = api;
    }

    /// <summary>
    /// Returns whether `value` is a `Beatmap` instance.
    /// </summary>
    public static bool InstanceOf(object value) => value is Beatmap;

    /// <summary>
    /// The beat duration at the time
    /// </summary>
    /// <param name="Beatmap">The beatmap value.</param>
    /// <param name="Time">The query time in milliseconds.</param>
    /// <returns>The beat duration at the time</returns>
    public double BeatDurationAt(Model.Beatmap Beatmap, double Time) =>
        this.BeatDurationAt(new BeatmapTimeOptions { Beatmap = Beatmap, Time = Time });

    /// <summary>
    /// The beat duration at the time
    /// </summary>
    /// <param name="options">A `Beatmap.*` value query.</param>
    /// <returns>The beat duration at the time</returns>
    public double BeatDurationAt(BeatmapTimeOptions options) => api.BeatDurationAt(new Model.BeatmapTimeRequest(options.Beatmap, options.Time)).Value;

    /// <summary>
    /// The BPM at the time
    /// </summary>
    /// <param name="Beatmap">The beatmap value.</param>
    /// <param name="Time">The query time in milliseconds.</param>
    /// <returns>The BPM at the time</returns>
    public double BpmAt(Model.Beatmap Beatmap, double Time) =>
        this.BpmAt(new BeatmapTimeOptions { Beatmap = Beatmap, Time = Time });

    /// <summary>
    /// The BPM at the time
    /// </summary>
    /// <param name="options">A `Beatmap.*` value query.</param>
    /// <returns>The BPM at the time</returns>
    public double BpmAt(BeatmapTimeOptions options) => api.BpmAt(new Model.BeatmapTimeRequest(options.Beatmap, options.Time)).Value;

    /// <summary>
    /// The active control point, if any
    /// </summary>
    /// <param name="Beatmap">The beatmap value.</param>
    /// <param name="Time">The query time in milliseconds.</param>
    /// <returns>The active control point, if any</returns>
    public Model.OptionalControlPointResult ControlPointAt(Model.Beatmap Beatmap, double Time) =>
        this.ControlPointAt(new BeatmapTimeOptions { Beatmap = Beatmap, Time = Time });

    /// <summary>
    /// The active control point, if any
    /// </summary>
    /// <param name="options">A `Beatmap.*` value query.</param>
    /// <returns>The active control point, if any</returns>
    public Model.OptionalControlPointResult ControlPointAt(BeatmapTimeOptions options) => api.ControlPointAt(new Model.BeatmapTimeRequest(options.Beatmap, options.Time));

    /// <summary>
    /// The beatmap's control points
    /// </summary>
    /// <param name="Beatmap">The beatmap model.</param>
    /// <returns>The beatmap's control points</returns>
    public Model.ControlPointsResult ControlPoints(Model.Beatmap Beatmap) =>
        this.ControlPoints(new BeatmapValueOptions { Beatmap = Beatmap });

    /// <summary>
    /// The beatmap's control points
    /// </summary>
    /// <param name="options">A value request carrying a beatmap.</param>
    /// <returns>The beatmap's control points</returns>
    public Model.ControlPointsResult ControlPoints(BeatmapValueOptions options) => api.ControlPoints(new Model.BeatmapValueRequest(options.Beatmap));

    /// <summary>
    /// The scaled difficulty value
    /// </summary>
    /// <param name="Difficulty">The difficulty setting value in `0..=10`.</param>
    /// <param name="Max">The output value at difficulty `10`.</param>
    /// <param name="Mid">The output value at difficulty `5`.</param>
    /// <param name="Min">The output value at difficulty `0`.</param>
    /// <returns>The scaled difficulty value</returns>
    public double DifficultyRange(double Difficulty, double Max, double Mid, double Min) =>
        this.DifficultyRange(new DifficultyRangeOptions { Difficulty = Difficulty, Max = Max, Mid = Mid, Min = Min });

    /// <summary>
    /// The scaled difficulty value
    /// </summary>
    /// <param name="options">A `Beatmap.difficultyRange` request.</param>
    /// <returns>The scaled difficulty value</returns>
    public double DifficultyRange(DifficultyRangeOptions options) => api.DifficultyRange(new Model.DifficultyRangeRequest(options.Difficulty, options.Max, options.Mid, options.Min)).Value;

    /// <summary>
    /// The number of hit objects
    /// </summary>
    /// <param name="Beatmap">The beatmap model.</param>
    /// <returns>The number of hit objects</returns>
    public double HitObjectCount(Model.Beatmap Beatmap) =>
        this.HitObjectCount(new BeatmapValueOptions { Beatmap = Beatmap });

    /// <summary>
    /// The number of hit objects
    /// </summary>
    /// <param name="options">A value request carrying a beatmap.</param>
    /// <returns>The number of hit objects</returns>
    public double HitObjectCount(BeatmapValueOptions options) => api.HitObjectCount(new Model.BeatmapValueRequest(options.Beatmap)).Value;

    /// <summary>
    /// The beatmap's hit objects
    /// </summary>
    /// <param name="Beatmap">The beatmap model.</param>
    /// <returns>The beatmap's hit objects</returns>
    public Model.HitObjectsResult HitObjects(Model.Beatmap Beatmap) =>
        this.HitObjects(new BeatmapValueOptions { Beatmap = Beatmap });

    /// <summary>
    /// The beatmap's hit objects
    /// </summary>
    /// <param name="options">A value request carrying a beatmap.</param>
    /// <returns>The beatmap's hit objects</returns>
    public Model.HitObjectsResult HitObjects(BeatmapValueOptions options) => api.HitObjects(new Model.BeatmapValueRequest(options.Beatmap));

    /// <summary>
    /// The beatmap model
    /// </summary>
    /// <param name="Beatmap">The beatmap model.</param>
    /// <returns>The beatmap model</returns>
    public Model.Beatmap Info(Model.Beatmap Beatmap) =>
        this.Info(new BeatmapValueOptions { Beatmap = Beatmap });

    /// <summary>
    /// The beatmap model
    /// </summary>
    /// <param name="options">A value request carrying a beatmap.</param>
    /// <returns>The beatmap model</returns>
    public Model.Beatmap Info(BeatmapValueOptions options) => api.Info(new Model.BeatmapValueRequest(options.Beatmap));

    /// <summary>
    /// The active red timing point
    /// </summary>
    /// <param name="Beatmap">The beatmap value.</param>
    /// <param name="Time">The query time in milliseconds.</param>
    /// <returns>The active red timing point</returns>
    public Model.ControlPoint TimingPointAt(Model.Beatmap Beatmap, double Time) =>
        this.TimingPointAt(new BeatmapTimeOptions { Beatmap = Beatmap, Time = Time });

    /// <summary>
    /// The active red timing point
    /// </summary>
    /// <param name="options">A `Beatmap.*` value query.</param>
    /// <returns>The active red timing point</returns>
    public Model.ControlPoint TimingPointAt(BeatmapTimeOptions options) => api.TimingPointAt(new Model.BeatmapTimeRequest(options.Beatmap, options.Time));

    /// <summary>
    /// The beatmap's red timing points
    /// </summary>
    /// <param name="Beatmap">The beatmap model.</param>
    /// <returns>The beatmap's red timing points</returns>
    public Model.TimingPointsResult TimingPoints(Model.Beatmap Beatmap) =>
        this.TimingPoints(new BeatmapValueOptions { Beatmap = Beatmap });

    /// <summary>
    /// The beatmap's red timing points
    /// </summary>
    /// <param name="options">A value request carrying a beatmap.</param>
    /// <returns>The beatmap's red timing points</returns>
    public Model.TimingPointsResult TimingPoints(BeatmapValueOptions options) => api.TimingPoints(new Model.BeatmapValueRequest(options.Beatmap));

    /// <summary>
    /// The timing ticks in the requested range
    /// </summary>
    /// <param name="Beatmap">The beatmap model.</param>
    /// <param name="EndTime">The range end time in milliseconds.</param>
    /// <param name="SnapDivisor">The subdivision count per beat (for example `4` for quarter beats).</param>
    /// <param name="StartTime">The range start time in milliseconds.</param>
    /// <returns>The timing ticks in the requested range</returns>
    public Model.TimingTicksResult TimingTicks(Model.Beatmap Beatmap, double EndTime, int SnapDivisor, double StartTime) =>
        this.TimingTicks(new TimingTickOptions { Beatmap = Beatmap, EndTime = EndTime, SnapDivisor = SnapDivisor, StartTime = StartTime });

    /// <summary>
    /// The timing ticks in the requested range
    /// </summary>
    /// <param name="options">A stateless `Beatmap.timingTicks` request.</param>
    /// <returns>The timing ticks in the requested range</returns>
    public Model.TimingTicksResult TimingTicks(TimingTickOptions options) => api.TimingTicks(new Model.TimingTickRequest(options.Beatmap, options.EndTime, options.SnapDivisor, options.StartTime));
}
