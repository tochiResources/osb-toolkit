#nullable disable
#pragma warning disable CS0108, CS0109, CS0114
using System;
using tochiRes.osbTK.Api;
using tochiRes.osbTK.Client;
using tochiRes.osbTK.Model;
using Model = tochiRes.osbTK.Model;
using ControlPointRuntime = global::tochiRes.osbTK.Client.Runtime.ControlPoint;

namespace tochiRes.osbTK.Client.Base.Runtime;

/// <summary>
/// The abstract OsbClient `ControlPoint` base client.
/// </summary>
public abstract class ControlPoint : IDisposable
{
    private readonly ControlPointAPI api;
    /// <summary>The bound runtime value model.</summary>
    protected object RawValue { get; set; }

    /// <summary>
    /// Creates a new abstract `ControlPoint` base client.
    /// </summary>
    protected ControlPoint(Configuration configuration, ControlPointAPI api, object value = null)
    {
        ClientConfiguration = configuration;
        this.api = api;
        RawValue = value ?? new Model.ControlPoint();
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
    /// Return the control point's effective beats per minute.
    /// </summary>
    /// <returns>The BPM for the control point</returns>
    public double Bpm() => (new ControlPointAPI(ClientSessions.Transport(ClientConfiguration), ClientSessions.Transport(ClientConfiguration), ClientConfiguration)).Bpm(new Model.ControlPointValueRequest(controlPoint: BindModel<Model.ControlPoint>(this.RawValue))).Value;

    /// <summary>
    /// Return whether the control point is inherited rather than a red timing point.
    /// </summary>
    /// <returns>Whether the control point is inherited</returns>
    public bool IsInherited() => (new ControlPointAPI(ClientSessions.Transport(ClientConfiguration), ClientSessions.Transport(ClientConfiguration), ClientConfiguration)).IsInherited(new Model.ControlPointValueRequest(controlPoint: BindModel<Model.ControlPoint>(this.RawValue))).Value;

    /// <summary>
    /// Update the control point runtime value's fields and return it.
    /// </summary>
    /// <param name="options">A control-point update request.</param>
    /// <returns>Update the control point runtime value's fields and return it.</returns>
    public ControlPointRuntime Configure(ControlPointConfigureOptions options) => (ControlPointRuntime)CreateValueClient("ControlPoint", (new ControlPointAPI(ClientSessions.Transport(ClientConfiguration), ClientSessions.Transport(ClientConfiguration), ClientConfiguration)).Configure(new Model.ControlPointConfigureRequest(controlPoint: BindModel<Model.ControlPoint>(this.RawValue), isKiai: options.IsKiai, time: options.Time, volume: options.Volume)));
}
