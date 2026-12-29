#nullable disable
using System;
using tochiRes.osbTK.Api;
using tochiRes.osbTK.Client;
using tochiRes.osbTK.Model;
using Model = tochiRes.osbTK.Model;


namespace tochiRes.osbTK.Client.Base.Libraries;

/// <summary>
/// The abstract stateless OsbClient `Loop` base client.
/// </summary>
public abstract class Loop
{
    /// <summary>The shared stateless native bridge configuration.</summary>
    protected static Configuration Configuration => ClientSessions.StatelessConfiguration;

    /// <summary>The generated `Loop` API client bound to the stateless native bridge.</summary>
    protected static LoopAPI Api =>
        new LoopAPI(ClientSessions.StatelessTransport, ClientSessions.StatelessTransport, Configuration);

    /// <summary>
    /// Detect a repeating loop period in a channel or sample sequence.
    /// </summary>
    /// <param name="samples">The sampled signal.</param>
    /// <param name="minPeriod">Minimum candidate period.</param>
    /// <param name="maxPeriod">Maximum candidate period.</param>
    /// <param name="tolerance">Maximum allowed mismatch.</param>
    /// <returns>The detected loop period, if any</returns>
    public static Model.LoopDetectResult Detect(List<Model.LoopSample> samples, double minPeriod, double maxPeriod, double tolerance) =>
        Detect(new LoopDetectOptions { Samples = samples, MinPeriod = minPeriod, MaxPeriod = maxPeriod, Tolerance = tolerance });

    /// <summary>
    /// Detect a repeating loop period in a channel or sample sequence.
    /// </summary>
    /// <param name="options">Detect a repeating loop period in a channel or sample sequence.</param>
    /// <returns>The detected loop period, if any</returns>
    public static Model.LoopDetectResult Detect(LoopDetectOptions options) => Api.Detect(new Model.LoopDetectRequest(maxPeriod: options.MaxPeriod, minPeriod: options.MinPeriod, samples: options.Samples, tolerance: options.Tolerance));
}
