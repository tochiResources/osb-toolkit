#nullable disable
#pragma warning disable CS0108, CS0109, CS0114
using System;
using tochiRes.osbTK.Api;
using tochiRes.osbTK.Client;
using tochiRes.osbTK.Model;
using Model = tochiRes.osbTK.Model;
using BeatmapRuntime = global::tochiRes.osbTK.Client.Runtime.Beatmap;
using ControlPointRuntime = global::tochiRes.osbTK.Client.Runtime.ControlPoint;

namespace tochiRes.osbTK.Client.Base.Runtime;

/// <summary>
/// The abstract OsbClient `Beatmap` base client.
/// </summary>
public abstract class Beatmap : IDisposable
{
    private readonly BeatmapAPI api;
    /// <summary>The bound runtime value model.</summary>
    protected object RawValue { get; set; }

    /// <summary>
    /// Creates a new abstract `Beatmap` base client.
    /// </summary>
    protected Beatmap(Configuration configuration, BeatmapAPI api, object value = null)
    {
        ClientConfiguration = configuration;
        this.api = api;
        RawValue = value ?? new Model.Beatmap(artist: string.Empty, audioFilename: string.Empty, bookmarks: new global::System.Collections.Generic.List<double>(), breaks: new global::System.Collections.Generic.List<Model.BeatmapBreak>(), comboColors: new global::System.Collections.Generic.List<Model.Color4>(), creator: string.Empty, hitObjects: new global::System.Collections.Generic.List<Model.HitObject>(), timingPoints: new global::System.Collections.Generic.List<Model.ControlPoint>(), title: string.Empty, varVersion: string.Empty);
    }
    private IDisposable _clientLifetime;

    /// <summary>
    /// The client configuration used to construct child clients.
    /// </summary>
    protected Configuration ClientConfiguration { get; set; }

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
    public virtual void Dispose()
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

    /// <summary>Wraps a runtime value factory result as its public client.</summary>
    protected virtual object CreateValueClient(string tag, object value) => value;

    /// <summary>Coerces the bound value model to a generated request property model.</summary>
    protected static T BindModel<T>(object value)
    {
        if (value is T model)
        {
            return model;
        }
        return global::Newtonsoft.Json.JsonConvert.DeserializeObject<T>(
            global::Newtonsoft.Json.JsonConvert.SerializeObject(value),
            new global::Newtonsoft.Json.JsonSerializerSettings
            {
                NullValueHandling = global::Newtonsoft.Json.NullValueHandling.Ignore,
            });
    }

    /// <summary>
    /// Return the beat duration in milliseconds from the timing point active at a time.
    /// </summary>
    /// <param name="time">The query time in milliseconds.</param>
    /// <returns>The beat duration at the time</returns>
    public double BeatDurationAt(double time) =>
        this.BeatDurationAt(new BeatmapTimeOptions { Time = time });

    /// <summary>
    /// Return the beat duration in milliseconds from the timing point active at a time.
    /// </summary>
    /// <param name="options">A timing query against a beatmap model.</param>
    /// <returns>The beat duration at the time</returns>
    public double BeatDurationAt(BeatmapTimeOptions options) => (new BeatmapAPI(ClientSessions.Transport(ClientConfiguration), ClientSessions.Transport(ClientConfiguration), ClientConfiguration)).BeatDurationAt(new Model.BeatmapTimeRequest(beatmap: BindModel<Model.Beatmap>(this.RawValue), time: options.Time)).Value;

    /// <summary>
    /// Return the beats per minute from the timing point active at a time.
    /// </summary>
    /// <param name="time">The query time in milliseconds.</param>
    /// <returns>The BPM at the time</returns>
    public double BpmAt(double time) =>
        this.BpmAt(new BeatmapTimeOptions { Time = time });

    /// <summary>
    /// Return the beats per minute from the timing point active at a time.
    /// </summary>
    /// <param name="options">A timing query against a beatmap model.</param>
    /// <returns>The BPM at the time</returns>
    public double BpmAt(BeatmapTimeOptions options) => (new BeatmapAPI(ClientSessions.Transport(ClientConfiguration), ClientSessions.Transport(ClientConfiguration), ClientConfiguration)).BpmAt(new Model.BeatmapTimeRequest(beatmap: BindModel<Model.Beatmap>(this.RawValue), time: options.Time)).Value;

    /// <summary>
    /// Return the control point active at a time, or no result when none applies.
    /// </summary>
    /// <param name="time">The query time in milliseconds.</param>
    /// <returns>The active control point, if any</returns>
    public Model.OptionalControlPointResult ControlPointAt(double time) =>
        this.ControlPointAt(new BeatmapTimeOptions { Time = time });

    /// <summary>
    /// Return the control point active at a time, or no result when none applies.
    /// </summary>
    /// <param name="options">A timing query against a beatmap model.</param>
    /// <returns>The active control point, if any</returns>
    public Model.OptionalControlPointResult ControlPointAt(BeatmapTimeOptions options) => (new BeatmapAPI(ClientSessions.Transport(ClientConfiguration), ClientSessions.Transport(ClientConfiguration), ClientConfiguration)).ControlPointAt(new Model.BeatmapTimeRequest(beatmap: BindModel<Model.Beatmap>(this.RawValue), time: options.Time));

    /// <summary>
    /// Return every timing and inherited control point in playback order.
    /// </summary>
    /// <returns>The beatmap's control points</returns>
    public Model.ControlPointsResult ControlPoints() => (new BeatmapAPI(ClientSessions.Transport(ClientConfiguration), ClientSessions.Transport(ClientConfiguration), ClientConfiguration)).ControlPoints(new Model.BeatmapValueRequest(beatmap: BindModel<Model.Beatmap>(this.RawValue)));

    /// <summary>
    /// Scale a difficulty setting between min, mid and max across difficulty 0..10.
    /// </summary>
    /// <param name="difficulty">The difficulty setting value in `0..=10`.</param>
    /// <param name="min">The output value at difficulty `0`.</param>
    /// <param name="mid">The output value at difficulty `5`.</param>
    /// <param name="max">The output value at difficulty `10`.</param>
    /// <returns>The scaled difficulty value</returns>
    public double DifficultyRange(double difficulty, double min, double mid, double max) =>
        this.DifficultyRange(new DifficultyRangeOptions { Difficulty = difficulty, Min = min, Mid = mid, Max = max });

    /// <summary>
    /// Scale a difficulty setting between min, mid and max across difficulty 0..10.
    /// </summary>
    /// <param name="options">Scale a difficulty setting between min, mid and max across difficulty 0..10.</param>
    /// <returns>The scaled difficulty value</returns>
    public double DifficultyRange(DifficultyRangeOptions options) => (new BeatmapAPI(ClientSessions.Transport(ClientConfiguration), ClientSessions.Transport(ClientConfiguration), ClientConfiguration)).DifficultyRange(new Model.DifficultyRangeRequest(difficulty: options.Difficulty, max: options.Max, mid: options.Mid, min: options.Min)).Value;

    /// <summary>
    /// Return the number of hit objects in the beatmap.
    /// </summary>
    /// <returns>The number of hit objects</returns>
    public double HitObjectCount() => (new BeatmapAPI(ClientSessions.Transport(ClientConfiguration), ClientSessions.Transport(ClientConfiguration), ClientConfiguration)).HitObjectCount(new Model.BeatmapValueRequest(beatmap: BindModel<Model.Beatmap>(this.RawValue))).Value;

    /// <summary>
    /// Return the position of a beatmap's hit object at a time, following slider paths and repeats.
    /// </summary>
    /// <param name="index">The zero-based index in the beatmap's hit-object list.</param>
    /// <param name="time">The query time in milliseconds.</param>
    /// <returns>The hit object's position</returns>
    public Model.Vector2 HitObjectPositionAt(int index, double time) =>
        this.HitObjectPositionAt(new HitObjectPositionOptions { Index = index, Time = time });

    /// <summary>
    /// Return the position of a beatmap's hit object at a time, following slider paths and repeats.
    /// </summary>
    /// <param name="options">A position query against a beatmap's hit objects.</param>
    /// <returns>The hit object's position</returns>
    public Model.Vector2 HitObjectPositionAt(HitObjectPositionOptions options) => (new BeatmapAPI(ClientSessions.Transport(ClientConfiguration), ClientSessions.Transport(ClientConfiguration), ClientConfiguration)).HitObjectPositionAt(new Model.HitObjectPositionRequest(beatmap: BindModel<Model.Beatmap>(this.RawValue), index: options.Index, time: options.Time));

    /// <summary>
    /// Return the beatmap's hit objects with their geometry, timing and sample data.
    /// </summary>
    /// <returns>The beatmap's hit objects</returns>
    public Model.HitObjectsResult HitObjects() => (new BeatmapAPI(ClientSessions.Transport(ClientConfiguration), ClientSessions.Transport(ClientConfiguration), ClientConfiguration)).HitObjects(new Model.BeatmapValueRequest(beatmap: BindModel<Model.Beatmap>(this.RawValue)));

    /// <summary>
    /// Return the beatmap's metadata, timing points and hit objects.
    /// </summary>
    /// <returns>The beatmap model</returns>
    public BeatmapRuntime Info() => (BeatmapRuntime)CreateValueClient("Beatmap", (new BeatmapAPI(ClientSessions.Transport(ClientConfiguration), ClientSessions.Transport(ClientConfiguration), ClientConfiguration)).Info(new Model.BeatmapValueRequest(beatmap: BindModel<Model.Beatmap>(this.RawValue))));

    /// <summary>
    /// Return the red (uninherited) timing point active at a time.
    /// </summary>
    /// <param name="time">The query time in milliseconds.</param>
    /// <returns>The active red timing point</returns>
    public ControlPointRuntime TimingPointAt(double time) =>
        this.TimingPointAt(new BeatmapTimeOptions { Time = time });

    /// <summary>
    /// Return the red (uninherited) timing point active at a time.
    /// </summary>
    /// <param name="options">A timing query against a beatmap model.</param>
    /// <returns>The active red timing point</returns>
    public ControlPointRuntime TimingPointAt(BeatmapTimeOptions options) => (ControlPointRuntime)CreateValueClient("ControlPoint", (new BeatmapAPI(ClientSessions.Transport(ClientConfiguration), ClientSessions.Transport(ClientConfiguration), ClientConfiguration)).TimingPointAt(new Model.BeatmapTimeRequest(beatmap: BindModel<Model.Beatmap>(this.RawValue), time: options.Time)));

    /// <summary>
    /// Return all red timing points in the beatmap.
    /// </summary>
    /// <returns>The beatmap's red timing points</returns>
    public Model.TimingPointsResult TimingPoints() => (new BeatmapAPI(ClientSessions.Transport(ClientConfiguration), ClientSessions.Transport(ClientConfiguration), ClientConfiguration)).TimingPoints(new Model.BeatmapValueRequest(beatmap: BindModel<Model.Beatmap>(this.RawValue)));

    /// <summary>
    /// Generate snap ticks across a time range using the beatmap's timing points.
    /// </summary>
    /// <param name="startTime">The range start time in milliseconds.</param>
    /// <param name="endTime">The range end time in milliseconds.</param>
    /// <param name="snapDivisor">The subdivision count per beat (for example `4` for quarter beats).</param>
    /// <returns>The timing ticks in the requested range</returns>
    public Model.TimingTicksResult TimingTicks(double startTime, double endTime, int snapDivisor) =>
        this.TimingTicks(new TimingTickOptions { StartTime = startTime, EndTime = endTime, SnapDivisor = snapDivisor });

    /// <summary>
    /// Generate snap ticks across a time range using the beatmap's timing points.
    /// </summary>
    /// <param name="options">A stateless `Beatmap.timingTicks` request.</param>
    /// <returns>The timing ticks in the requested range</returns>
    public Model.TimingTicksResult TimingTicks(TimingTickOptions options) => (new BeatmapAPI(ClientSessions.Transport(ClientConfiguration), ClientSessions.Transport(ClientConfiguration), ClientConfiguration)).TimingTicks(new Model.TimingTickRequest(beatmap: BindModel<Model.Beatmap>(this.RawValue), endTime: options.EndTime, snapDivisor: options.SnapDivisor, startTime: options.StartTime));

    /// <summary>
    /// Update the beatmap runtime value's metadata fields and return it.
    /// </summary>
    /// <param name="options">A beatmap update request.</param>
    /// <returns>Update the beatmap runtime value's metadata fields and return it.</returns>
    public BeatmapRuntime Configure(BeatmapConfigureOptions options) => (BeatmapRuntime)CreateValueClient("Beatmap", (new BeatmapAPI(ClientSessions.Transport(ClientConfiguration), ClientSessions.Transport(ClientConfiguration), ClientConfiguration)).Configure(new Model.BeatmapConfigureRequest(artist: options.Artist, audioFilename: options.AudioFilename, beatmap: BindModel<Model.Beatmap>(this.RawValue), creator: options.Creator, title: options.Title, varVersion: options.Version)));
}
