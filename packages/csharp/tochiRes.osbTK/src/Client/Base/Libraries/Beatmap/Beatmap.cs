#nullable disable
using System;
using tochiRes.osbTK.Api;
using tochiRes.osbTK.Client;
using tochiRes.osbTK.Model;
using Model = tochiRes.osbTK.Model;


namespace tochiRes.osbTK.Client.Base.Libraries;

/// <summary>
/// The abstract stateless OsbClient `Beatmap` base client.
/// </summary>
public abstract class Beatmap
{
    /// <summary>The shared stateless native bridge configuration.</summary>
    protected static Configuration Configuration => ClientSessions.StatelessConfiguration;

    /// <summary>The generated `Beatmap` API client bound to the stateless native bridge.</summary>
    protected static BeatmapAPI Api =>
        new BeatmapAPI(ClientSessions.StatelessTransport, ClientSessions.StatelessTransport, Configuration);

    /// <summary>
    /// Return the beat duration in milliseconds from the timing point active at a time.
    /// </summary>
    /// <param name="Beatmap">The beatmap model whose timing is queried.</param>
    /// <param name="Time">The query time in milliseconds.</param>
    /// <returns>The beat duration at the time</returns>
    public static double BeatDurationAt(Model.Beatmap Beatmap, double Time) =>
        BeatDurationAt(new BeatmapTimeOptions { Beatmap = Beatmap, Time = Time });

    /// <summary>
    /// Return the beat duration in milliseconds from the timing point active at a time.
    /// </summary>
    /// <param name="options">A timing query against a beatmap model.</param>
    /// <returns>The beat duration at the time</returns>
    public static double BeatDurationAt(BeatmapTimeOptions options) => Api.BeatDurationAt(new Model.BeatmapTimeRequest(options.Beatmap, options.Time)).Value;

    /// <summary>
    /// Return the beats per minute from the timing point active at a time.
    /// </summary>
    /// <param name="Beatmap">The beatmap model whose timing is queried.</param>
    /// <param name="Time">The query time in milliseconds.</param>
    /// <returns>The BPM at the time</returns>
    public static double BpmAt(Model.Beatmap Beatmap, double Time) =>
        BpmAt(new BeatmapTimeOptions { Beatmap = Beatmap, Time = Time });

    /// <summary>
    /// Return the beats per minute from the timing point active at a time.
    /// </summary>
    /// <param name="options">A timing query against a beatmap model.</param>
    /// <returns>The BPM at the time</returns>
    public static double BpmAt(BeatmapTimeOptions options) => Api.BpmAt(new Model.BeatmapTimeRequest(options.Beatmap, options.Time)).Value;

    /// <summary>
    /// Return the control point active at a time, or no result when none applies.
    /// </summary>
    /// <param name="Beatmap">The beatmap model whose timing is queried.</param>
    /// <param name="Time">The query time in milliseconds.</param>
    /// <returns>The active control point, if any</returns>
    public static Model.OptionalControlPointResult ControlPointAt(Model.Beatmap Beatmap, double Time) =>
        ControlPointAt(new BeatmapTimeOptions { Beatmap = Beatmap, Time = Time });

    /// <summary>
    /// Return the control point active at a time, or no result when none applies.
    /// </summary>
    /// <param name="options">A timing query against a beatmap model.</param>
    /// <returns>The active control point, if any</returns>
    public static Model.OptionalControlPointResult ControlPointAt(BeatmapTimeOptions options) => Api.ControlPointAt(new Model.BeatmapTimeRequest(options.Beatmap, options.Time));

    /// <summary>
    /// Return every timing and inherited control point in playback order.
    /// </summary>
    /// <param name="Beatmap">The beatmap model.</param>
    /// <returns>The beatmap's control points</returns>
    public static Model.ControlPointsResult ControlPoints(Model.Beatmap Beatmap) =>
        ControlPoints(new BeatmapValueOptions { Beatmap = Beatmap });

    /// <summary>
    /// Return every timing and inherited control point in playback order.
    /// </summary>
    /// <param name="options">A request that carries a beatmap model for property inspection.</param>
    /// <returns>The beatmap's control points</returns>
    public static Model.ControlPointsResult ControlPoints(BeatmapValueOptions options) => Api.ControlPoints(new Model.BeatmapValueRequest(options.Beatmap));

    /// <summary>
    /// Scale a difficulty setting between min, mid and max across difficulty 0..10.
    /// </summary>
    /// <param name="Difficulty">The difficulty setting value in `0..=10`.</param>
    /// <param name="Max">The output value at difficulty `10`.</param>
    /// <param name="Mid">The output value at difficulty `5`.</param>
    /// <param name="Min">The output value at difficulty `0`.</param>
    /// <returns>The scaled difficulty value</returns>
    public static double DifficultyRange(double Difficulty, double Max, double Mid, double Min) =>
        DifficultyRange(new DifficultyRangeOptions { Difficulty = Difficulty, Max = Max, Mid = Mid, Min = Min });

    /// <summary>
    /// Scale a difficulty setting between min, mid and max across difficulty 0..10.
    /// </summary>
    /// <param name="options">Scale a difficulty setting between min, mid and max across difficulty 0..10.</param>
    /// <returns>The scaled difficulty value</returns>
    public static double DifficultyRange(DifficultyRangeOptions options) => Api.DifficultyRange(new Model.DifficultyRangeRequest(options.Difficulty, options.Max, options.Mid, options.Min)).Value;

    /// <summary>
    /// Return the number of hit objects in the beatmap.
    /// </summary>
    /// <param name="Beatmap">The beatmap model.</param>
    /// <returns>The number of hit objects</returns>
    public static double HitObjectCount(Model.Beatmap Beatmap) =>
        HitObjectCount(new BeatmapValueOptions { Beatmap = Beatmap });

    /// <summary>
    /// Return the number of hit objects in the beatmap.
    /// </summary>
    /// <param name="options">A request that carries a beatmap model for property inspection.</param>
    /// <returns>The number of hit objects</returns>
    public static double HitObjectCount(BeatmapValueOptions options) => Api.HitObjectCount(new Model.BeatmapValueRequest(options.Beatmap)).Value;

    /// <summary>
    /// Return the beatmap's hit objects with their geometry, timing and sample data.
    /// </summary>
    /// <param name="Beatmap">The beatmap model.</param>
    /// <returns>The beatmap's hit objects</returns>
    public static Model.HitObjectsResult HitObjects(Model.Beatmap Beatmap) =>
        HitObjects(new BeatmapValueOptions { Beatmap = Beatmap });

    /// <summary>
    /// Return the beatmap's hit objects with their geometry, timing and sample data.
    /// </summary>
    /// <param name="options">A request that carries a beatmap model for property inspection.</param>
    /// <returns>The beatmap's hit objects</returns>
    public static Model.HitObjectsResult HitObjects(BeatmapValueOptions options) => Api.HitObjects(new Model.BeatmapValueRequest(options.Beatmap));

    /// <summary>
    /// Return the beatmap's metadata, timing points and hit objects.
    /// </summary>
    /// <param name="Beatmap">The beatmap model.</param>
    /// <returns>The beatmap model</returns>
    public static Model.Beatmap Info(Model.Beatmap Beatmap) =>
        Info(new BeatmapValueOptions { Beatmap = Beatmap });

    /// <summary>
    /// Return the beatmap's metadata, timing points and hit objects.
    /// </summary>
    /// <param name="options">A request that carries a beatmap model for property inspection.</param>
    /// <returns>The beatmap model</returns>
    public static Model.Beatmap Info(BeatmapValueOptions options) => Api.Info(new Model.BeatmapValueRequest(options.Beatmap));

    /// <summary>
    /// Return the red (uninherited) timing point active at a time.
    /// </summary>
    /// <param name="Beatmap">The beatmap model whose timing is queried.</param>
    /// <param name="Time">The query time in milliseconds.</param>
    /// <returns>The active red timing point</returns>
    public static Model.ControlPoint TimingPointAt(Model.Beatmap Beatmap, double Time) =>
        TimingPointAt(new BeatmapTimeOptions { Beatmap = Beatmap, Time = Time });

    /// <summary>
    /// Return the red (uninherited) timing point active at a time.
    /// </summary>
    /// <param name="options">A timing query against a beatmap model.</param>
    /// <returns>The active red timing point</returns>
    public static Model.ControlPoint TimingPointAt(BeatmapTimeOptions options) => Api.TimingPointAt(new Model.BeatmapTimeRequest(options.Beatmap, options.Time));

    /// <summary>
    /// Return all red timing points in the beatmap.
    /// </summary>
    /// <param name="Beatmap">The beatmap model.</param>
    /// <returns>The beatmap's red timing points</returns>
    public static Model.TimingPointsResult TimingPoints(Model.Beatmap Beatmap) =>
        TimingPoints(new BeatmapValueOptions { Beatmap = Beatmap });

    /// <summary>
    /// Return all red timing points in the beatmap.
    /// </summary>
    /// <param name="options">A request that carries a beatmap model for property inspection.</param>
    /// <returns>The beatmap's red timing points</returns>
    public static Model.TimingPointsResult TimingPoints(BeatmapValueOptions options) => Api.TimingPoints(new Model.BeatmapValueRequest(options.Beatmap));

    /// <summary>
    /// Generate snap ticks across a time range using the beatmap's timing points.
    /// </summary>
    /// <param name="Beatmap">The beatmap model.</param>
    /// <param name="EndTime">The range end time in milliseconds.</param>
    /// <param name="SnapDivisor">The subdivision count per beat (for example `4` for quarter beats).</param>
    /// <param name="StartTime">The range start time in milliseconds.</param>
    /// <returns>The timing ticks in the requested range</returns>
    public static Model.TimingTicksResult TimingTicks(Model.Beatmap Beatmap, double EndTime, int SnapDivisor, double StartTime) =>
        TimingTicks(new TimingTickOptions { Beatmap = Beatmap, EndTime = EndTime, SnapDivisor = SnapDivisor, StartTime = StartTime });

    /// <summary>
    /// Generate snap ticks across a time range using the beatmap's timing points.
    /// </summary>
    /// <param name="options">A stateless `Beatmap.timingTicks` request.</param>
    /// <returns>The timing ticks in the requested range</returns>
    public static Model.TimingTicksResult TimingTicks(TimingTickOptions options) => Api.TimingTicks(new Model.TimingTickRequest(options.Beatmap, options.EndTime, options.SnapDivisor, options.StartTime));
}
