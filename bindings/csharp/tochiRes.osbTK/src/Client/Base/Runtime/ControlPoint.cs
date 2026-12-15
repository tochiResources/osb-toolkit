#nullable disable
using System;
using tochiRes.osbTK.Api;
using tochiRes.osbTK.Client;
using tochiRes.osbTK.Model;
using Model = tochiRes.osbTK.Model;


namespace tochiRes.osbTK.Client.Base.Runtime;

/// <summary>
/// The abstract OsbClient `ControlPoint` base client.
/// </summary>
public abstract class ControlPoint : IDisposable
{
    private readonly ControlPointAPI api;

    /// <summary>
    /// Creates a new abstract `ControlPoint` base client.
    /// </summary>
    protected ControlPoint(ControlPointAPI api)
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
    /// Return the control point's effective beats per minute.
    /// </summary>
    /// <param name="ControlPoint">The control point whose properties are queried.</param>
    /// <returns>The BPM for the control point</returns>
    public double Bpm(Model.ControlPoint ControlPoint) =>
        this.Bpm(new ControlPointValueOptions { ControlPoint = ControlPoint });

    /// <summary>
    /// Return the control point's effective beats per minute.
    /// </summary>
    /// <param name="options">A property query against a control point.</param>
    /// <returns>The BPM for the control point</returns>
    public double Bpm(ControlPointValueOptions options) => api.Bpm(new Model.ControlPointValueRequest(options.ControlPoint)).Value;

    /// <summary>
    /// Return whether the control point is inherited rather than a red timing point.
    /// </summary>
    /// <param name="ControlPoint">The control point whose properties are queried.</param>
    /// <returns>Whether the control point is inherited</returns>
    public bool IsInherited(Model.ControlPoint ControlPoint) =>
        this.IsInherited(new ControlPointValueOptions { ControlPoint = ControlPoint });

    /// <summary>
    /// Return whether the control point is inherited rather than a red timing point.
    /// </summary>
    /// <param name="options">A property query against a control point.</param>
    /// <returns>Whether the control point is inherited</returns>
    public bool IsInherited(ControlPointValueOptions options) => api.IsInherited(new Model.ControlPointValueRequest(options.ControlPoint)).Value;
}
