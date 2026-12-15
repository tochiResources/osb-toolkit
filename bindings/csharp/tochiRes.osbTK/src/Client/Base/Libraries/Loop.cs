#nullable disable
using System;
using tochiRes.osbTK.Api;
using tochiRes.osbTK.Client;
using tochiRes.osbTK.Model;
using Model = tochiRes.osbTK.Model;


namespace tochiRes.osbTK.Client.Base.Libraries;

/// <summary>
/// The abstract OsbClient `Loop` base client.
/// </summary>
public abstract class Loop : IDisposable
{
    private readonly LoopAPI api;

    /// <summary>
    /// Creates a new abstract `Loop` base client.
    /// </summary>
    protected Loop(LoopAPI api)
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
