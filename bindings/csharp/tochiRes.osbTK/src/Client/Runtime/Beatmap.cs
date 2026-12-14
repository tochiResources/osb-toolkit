#nullable disable
using tochiRes.osbTK.Api;
using tochiRes.osbTK.Client;
using tochiRes.osbTK.Model;
using Model = tochiRes.osbTK.Model;

namespace tochiRes.osbTK.Client.Runtime;

/// <summary>
/// The clean `Beatmap` client.
/// </summary>
public sealed class Beatmap
{
    private readonly BeatmapAPI api;

    public Beatmap(BeatmapAPI api)
    {
        this.api = api;
    }

    public static bool InstanceOf(object value) => value is Beatmap;

    /// <summary>
    /// A `Beatmap.*` value query.
    /// </summary>
    /// <param name="Beatmap">The beatmap value.</param>
    /// <param name="Time">The query time in milliseconds.</param>
    /// <returns>The beat duration at the time</returns>
    public double BeatDurationAt(Model.Beatmap Beatmap, double Time) =>
        BeatDurationAt(new BeatmapTimeOptions { Beatmap = Beatmap, Time = Time });

    /// <summary>
    /// A `Beatmap.*` value query.
    /// </summary>
    /// <param name="options">A `Beatmap.*` value query.</param>
    /// <returns>The beat duration at the time</returns>
    public double BeatDurationAt(BeatmapTimeOptions options) => api.BeatDurationAt(new Model.BeatmapTimeRequest(options.Beatmap, options.Time)).Value;

    /// <summary>
    /// A `Beatmap.*` value query.
    /// </summary>
    /// <param name="Beatmap">The beatmap value.</param>
    /// <param name="Time">The query time in milliseconds.</param>
    /// <returns>The BPM at the time</returns>
    public double BpmAt(Model.Beatmap Beatmap, double Time) =>
        BpmAt(new BeatmapTimeOptions { Beatmap = Beatmap, Time = Time });

    /// <summary>
    /// A `Beatmap.*` value query.
    /// </summary>
    /// <param name="options">A `Beatmap.*` value query.</param>
    /// <returns>The BPM at the time</returns>
    public double BpmAt(BeatmapTimeOptions options) => api.BpmAt(new Model.BeatmapTimeRequest(options.Beatmap, options.Time)).Value;

    /// <summary>
    /// A `Beatmap.*` value query.
    /// </summary>
    /// <param name="Beatmap">The beatmap value.</param>
    /// <param name="Time">The query time in milliseconds.</param>
    /// <returns>The active control point, if any</returns>
    public Model.OptionalControlPointResult ControlPointAt(Model.Beatmap Beatmap, double Time) =>
        ControlPointAt(new BeatmapTimeOptions { Beatmap = Beatmap, Time = Time });

    /// <summary>
    /// A `Beatmap.*` value query.
    /// </summary>
    /// <param name="options">A `Beatmap.*` value query.</param>
    /// <returns>The active control point, if any</returns>
    public Model.OptionalControlPointResult ControlPointAt(BeatmapTimeOptions options) => api.ControlPointAt(new Model.BeatmapTimeRequest(options.Beatmap, options.Time));

    /// <summary>
    /// A value request carrying a beatmap.
    /// </summary>
    /// <param name="Beatmap">The beatmap model.</param>
    /// <returns>The number of hit objects</returns>
    public double HitObjectCount(Model.Beatmap Beatmap) =>
        HitObjectCount(new BeatmapValueOptions { Beatmap = Beatmap });

    /// <summary>
    /// A value request carrying a beatmap.
    /// </summary>
    /// <param name="options">A value request carrying a beatmap.</param>
    /// <returns>The number of hit objects</returns>
    public double HitObjectCount(BeatmapValueOptions options) => api.HitObjectCount(new Model.BeatmapValueRequest(options.Beatmap)).Value;

    /// <summary>
    /// A `Beatmap.*` value query.
    /// </summary>
    /// <param name="Beatmap">The beatmap value.</param>
    /// <param name="Time">The query time in milliseconds.</param>
    /// <returns>The active red timing point</returns>
    public Model.ControlPoint TimingPointAt(Model.Beatmap Beatmap, double Time) =>
        TimingPointAt(new BeatmapTimeOptions { Beatmap = Beatmap, Time = Time });

    /// <summary>
    /// A `Beatmap.*` value query.
    /// </summary>
    /// <param name="options">A `Beatmap.*` value query.</param>
    /// <returns>The active red timing point</returns>
    public Model.ControlPoint TimingPointAt(BeatmapTimeOptions options) => api.TimingPointAt(new Model.BeatmapTimeRequest(options.Beatmap, options.Time));
}
