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
    /// <param name="MaxPeriod">Maximum candidate period.</param>
    /// <param name="MinPeriod">Minimum candidate period.</param>
    /// <param name="Samples">The sampled signal.</param>
    /// <param name="Tolerance">Maximum allowed mismatch.</param>
    /// <returns>The detected loop period, if any</returns>
    public static Model.LoopDetectResult Detect(double MaxPeriod, double MinPeriod, List<Model.LoopSample> Samples, double Tolerance) =>
        Detect(new LoopDetectOptions { MaxPeriod = MaxPeriod, MinPeriod = MinPeriod, Samples = Samples, Tolerance = Tolerance });

    /// <summary>
    /// Detect a repeating loop period in a channel or sample sequence.
    /// </summary>
    /// <param name="options">Detect a repeating loop period in a channel or sample sequence.</param>
    /// <returns>The detected loop period, if any</returns>
    public static Model.LoopDetectResult Detect(LoopDetectOptions options) => Api.Detect(new Model.LoopDetectRequest(options.MaxPeriod, options.MinPeriod, options.Samples, options.Tolerance));
}
