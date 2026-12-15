#nullable disable
using System;
using tochiRes.osbTK.Api;
using tochiRes.osbTK.Client;
using tochiRes.osbTK.Model;
using Model = tochiRes.osbTK.Model;


namespace tochiRes.osbTK.Client.Base.Runtime;

/// <summary>
/// The abstract OsbClient `Beatmap` base client.
/// </summary>
public abstract class Beatmap : IDisposable
{
    private readonly BeatmapAPI api;

    /// <summary>
    /// Creates a new abstract `Beatmap` base client.
    /// </summary>
    protected Beatmap(BeatmapAPI api)
    {
        this.api = api;
    }
    private IDisposable _clientLifetime;

    /// <summary>
    /// The client configuration used to construct child clients.
    /// </summary>
    protected Configuration ClientConfiguration { get; private set; }

    /// <summary>
    /// Whether <see cref="Dispose"/> has released this client's native bridge.
    /// </summary>
    public bool IsDisposed { get; private set; }

    /// <summary>
    /// Registers the bridge session owned by this client.
    /// </summary>
    protected void InitializeClient(Configuration configuration, IDisposable lifetime)
    {
        ClientConfiguration = configuration;
        _clientLifetime = lifetime;
    }

    /// <summary>
    /// Releases the client's native bridge.
    /// </summary>
    public void Dispose()
    {
        if (IsDisposed)
        {
            return;
        }
        IsDisposed = true;
        _clientLifetime?.Dispose();
        _clientLifetime = null!;
        GC.SuppressFinalize(this);
    }

    /// <summary>
    /// Return the beat duration in milliseconds from the timing point active at a time.
    /// </summary>
    /// <param name="Beatmap">The beatmap model whose timing is queried.</param>
    /// <param name="Time">The query time in milliseconds.</param>
    /// <returns>The beat duration at the time</returns>
    public double BeatDurationAt(Model.Beatmap Beatmap, double Time) =>
        this.BeatDurationAt(new BeatmapTimeOptions { Beatmap = Beatmap, Time = Time });

    /// <summary>
    /// Return the beat duration in milliseconds from the timing point active at a time.
    /// </summary>
    /// <param name="options">A timing query against a beatmap model.</param>
    /// <returns>The beat duration at the time</returns>
    public double BeatDurationAt(BeatmapTimeOptions options) => api.BeatDurationAt(new Model.BeatmapTimeRequest(options.Beatmap, options.Time)).Value;

    /// <summary>
    /// Return the beats per minute from the timing point active at a time.
    /// </summary>
    /// <param name="Beatmap">The beatmap model whose timing is queried.</param>
    /// <param name="Time">The query time in milliseconds.</param>
    /// <returns>The BPM at the time</returns>
    public double BpmAt(Model.Beatmap Beatmap, double Time) =>
        this.BpmAt(new BeatmapTimeOptions { Beatmap = Beatmap, Time = Time });

    /// <summary>
    /// Return the beats per minute from the timing point active at a time.
    /// </summary>
    /// <param name="options">A timing query against a beatmap model.</param>
    /// <returns>The BPM at the time</returns>
    public double BpmAt(BeatmapTimeOptions options) => api.BpmAt(new Model.BeatmapTimeRequest(options.Beatmap, options.Time)).Value;

    /// <summary>
    /// Return the control point active at a time, or no result when none applies.
    /// </summary>
    /// <param name="Beatmap">The beatmap model whose timing is queried.</param>
    /// <param name="Time">The query time in milliseconds.</param>
    /// <returns>The active control point, if any</returns>
    public Model.OptionalControlPointResult ControlPointAt(Model.Beatmap Beatmap, double Time) =>
        this.ControlPointAt(new BeatmapTimeOptions { Beatmap = Beatmap, Time = Time });

    /// <summary>
    /// Return the control point active at a time, or no result when none applies.
    /// </summary>
    /// <param name="options">A timing query against a beatmap model.</param>
    /// <returns>The active control point, if any</returns>
    public Model.OptionalControlPointResult ControlPointAt(BeatmapTimeOptions options) => api.ControlPointAt(new Model.BeatmapTimeRequest(options.Beatmap, options.Time));

    /// <summary>
    /// Return every timing and inherited control point in playback order.
    /// </summary>
    /// <param name="Beatmap">The beatmap model.</param>
    /// <returns>The beatmap's control points</returns>
    public Model.ControlPointsResult ControlPoints(Model.Beatmap Beatmap) =>
        this.ControlPoints(new BeatmapValueOptions { Beatmap = Beatmap });

    /// <summary>
    /// Return every timing and inherited control point in playback order.
    /// </summary>
    /// <param name="options">A request that carries a beatmap model for property inspection.</param>
    /// <returns>The beatmap's control points</returns>
    public Model.ControlPointsResult ControlPoints(BeatmapValueOptions options) => api.ControlPoints(new Model.BeatmapValueRequest(options.Beatmap));

    /// <summary>
    /// Scale a difficulty setting between min, mid and max across difficulty 0..10.
    /// </summary>
    /// <param name="Difficulty">The difficulty setting value in `0..=10`.</param>
    /// <param name="Max">The output value at difficulty `10`.</param>
    /// <param name="Mid">The output value at difficulty `5`.</param>
    /// <param name="Min">The output value at difficulty `0`.</param>
    /// <returns>The scaled difficulty value</returns>
    public double DifficultyRange(double Difficulty, double Max, double Mid, double Min) =>
        this.DifficultyRange(new DifficultyRangeOptions { Difficulty = Difficulty, Max = Max, Mid = Mid, Min = Min });

    /// <summary>
    /// Scale a difficulty setting between min, mid and max across difficulty 0..10.
    /// </summary>
    /// <param name="options">Scale a difficulty setting between min, mid and max across difficulty 0..10.</param>
    /// <returns>The scaled difficulty value</returns>
    public double DifficultyRange(DifficultyRangeOptions options) => api.DifficultyRange(new Model.DifficultyRangeRequest(options.Difficulty, options.Max, options.Mid, options.Min)).Value;

    /// <summary>
    /// Return the number of hit objects in the beatmap.
    /// </summary>
    /// <param name="Beatmap">The beatmap model.</param>
    /// <returns>The number of hit objects</returns>
    public double HitObjectCount(Model.Beatmap Beatmap) =>
        this.HitObjectCount(new BeatmapValueOptions { Beatmap = Beatmap });

    /// <summary>
    /// Return the number of hit objects in the beatmap.
    /// </summary>
    /// <param name="options">A request that carries a beatmap model for property inspection.</param>
    /// <returns>The number of hit objects</returns>
    public double HitObjectCount(BeatmapValueOptions options) => api.HitObjectCount(new Model.BeatmapValueRequest(options.Beatmap)).Value;

    /// <summary>
    /// Return the beatmap's hit objects with their geometry, timing and sample data.
    /// </summary>
    /// <param name="Beatmap">The beatmap model.</param>
    /// <returns>The beatmap's hit objects</returns>
    public Model.HitObjectsResult HitObjects(Model.Beatmap Beatmap) =>
        this.HitObjects(new BeatmapValueOptions { Beatmap = Beatmap });

    /// <summary>
    /// Return the beatmap's hit objects with their geometry, timing and sample data.
    /// </summary>
    /// <param name="options">A request that carries a beatmap model for property inspection.</param>
    /// <returns>The beatmap's hit objects</returns>
    public Model.HitObjectsResult HitObjects(BeatmapValueOptions options) => api.HitObjects(new Model.BeatmapValueRequest(options.Beatmap));

    /// <summary>
    /// Return the beatmap's metadata, timing points and hit objects.
    /// </summary>
    /// <param name="Beatmap">The beatmap model.</param>
    /// <returns>The beatmap model</returns>
    public Model.Beatmap Info(Model.Beatmap Beatmap) =>
        this.Info(new BeatmapValueOptions { Beatmap = Beatmap });

    /// <summary>
    /// Return the beatmap's metadata, timing points and hit objects.
    /// </summary>
    /// <param name="options">A request that carries a beatmap model for property inspection.</param>
    /// <returns>The beatmap model</returns>
    public Model.Beatmap Info(BeatmapValueOptions options) => api.Info(new Model.BeatmapValueRequest(options.Beatmap));

    /// <summary>
    /// Return the red (uninherited) timing point active at a time.
    /// </summary>
    /// <param name="Beatmap">The beatmap model whose timing is queried.</param>
    /// <param name="Time">The query time in milliseconds.</param>
    /// <returns>The active red timing point</returns>
    public Model.ControlPoint TimingPointAt(Model.Beatmap Beatmap, double Time) =>
        this.TimingPointAt(new BeatmapTimeOptions { Beatmap = Beatmap, Time = Time });

    /// <summary>
    /// Return the red (uninherited) timing point active at a time.
    /// </summary>
    /// <param name="options">A timing query against a beatmap model.</param>
    /// <returns>The active red timing point</returns>
    public Model.ControlPoint TimingPointAt(BeatmapTimeOptions options) => api.TimingPointAt(new Model.BeatmapTimeRequest(options.Beatmap, options.Time));

    /// <summary>
    /// Return all red timing points in the beatmap.
    /// </summary>
    /// <param name="Beatmap">The beatmap model.</param>
    /// <returns>The beatmap's red timing points</returns>
    public Model.TimingPointsResult TimingPoints(Model.Beatmap Beatmap) =>
        this.TimingPoints(new BeatmapValueOptions { Beatmap = Beatmap });

    /// <summary>
    /// Return all red timing points in the beatmap.
    /// </summary>
    /// <param name="options">A request that carries a beatmap model for property inspection.</param>
    /// <returns>The beatmap's red timing points</returns>
    public Model.TimingPointsResult TimingPoints(BeatmapValueOptions options) => api.TimingPoints(new Model.BeatmapValueRequest(options.Beatmap));

    /// <summary>
    /// Generate snap ticks across a time range using the beatmap's timing points.
    /// </summary>
    /// <param name="Beatmap">The beatmap model.</param>
    /// <param name="EndTime">The range end time in milliseconds.</param>
    /// <param name="SnapDivisor">The subdivision count per beat (for example `4` for quarter beats).</param>
    /// <param name="StartTime">The range start time in milliseconds.</param>
    /// <returns>The timing ticks in the requested range</returns>
    public Model.TimingTicksResult TimingTicks(Model.Beatmap Beatmap, double EndTime, int SnapDivisor, double StartTime) =>
        this.TimingTicks(new TimingTickOptions { Beatmap = Beatmap, EndTime = EndTime, SnapDivisor = SnapDivisor, StartTime = StartTime });

    /// <summary>
    /// Generate snap ticks across a time range using the beatmap's timing points.
    /// </summary>
    /// <param name="options">A stateless `Beatmap.timingTicks` request.</param>
    /// <returns>The timing ticks in the requested range</returns>
    public Model.TimingTicksResult TimingTicks(TimingTickOptions options) => api.TimingTicks(new Model.TimingTickRequest(options.Beatmap, options.EndTime, options.SnapDivisor, options.StartTime));
}
