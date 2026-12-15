#nullable disable
using tochiRes.osbTK.Api;
using tochiRes.osbTK.Client;
using tochiRes.osbTK.Model;
using Model = tochiRes.osbTK.Model;

namespace tochiRes.osbTK.Client.Libraries;

/// <summary>
/// The OsbClient `Loop` client.
/// </summary>
public sealed class Loop
{
    private readonly LoopAPI api;

    /// <summary>
    /// Creates a new `Loop` client.
    /// </summary>
    public Loop(LoopAPI api)
    {
        this.api = api;
    }

    /// <summary>
    /// Returns whether `value` is a `Loop` instance.
    /// </summary>
    public static bool InstanceOf(object value) => value is Loop;

    /// <summary>
    /// Detect a repeating loop period in a channel or sample sequence.
    /// </summary>
    /// <param name="MaxPeriod">Maximum candidate period.</param>
    /// <param name="MinPeriod">Minimum candidate period.</param>
    /// <param name="Samples">The sampled signal.</param>
    /// <param name="Tolerance">Maximum allowed mismatch.</param>
    /// <returns>The detected loop period, if any</returns>
    public Model.LoopDetectResult Detect(double MaxPeriod, double MinPeriod, List<Model.LoopSampleInput> Samples, double Tolerance) =>
        this.Detect(new LoopDetectOptions { MaxPeriod = MaxPeriod, MinPeriod = MinPeriod, Samples = Samples, Tolerance = Tolerance });

    /// <summary>
    /// Detect a repeating loop period in a channel or sample sequence.
    /// </summary>
    /// <param name="options">Detect a repeating loop period in a channel or sample sequence.</param>
    /// <returns>The detected loop period, if any</returns>
    public Model.LoopDetectResult Detect(LoopDetectOptions options) => api.Detect(new Model.LoopDetectRequest(options.MaxPeriod, options.MinPeriod, options.Samples, options.Tolerance));
}
