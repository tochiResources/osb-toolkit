#nullable disable
using System;
using tochiRes.osbTK.Api;
using tochiRes.osbTK.Client;
using tochiRes.osbTK.Model;
using Model = tochiRes.osbTK.Model;


namespace tochiRes.osbTK.Client.Base.Runtime;

/// <summary>
/// The abstract OsbClient `Camera2d` base client.
/// </summary>
public abstract class Camera2d : IDisposable
{
    private readonly Camera2dAPI api;

    /// <summary>
    /// Creates a new abstract `Camera2d` base client.
    /// </summary>
    protected Camera2d(Camera2dAPI api)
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
    /// Create an empty 2D camera value to keyframe in a scene.
    /// </summary>
    /// <returns>A new 2D camera value</returns>
    public Model.Camera2dInput Create() => api.Create();

    /// <summary>
    /// Sample a 2D camera's position, zoom and rotation at a time.
    /// </summary>
    /// <param name="Camera">The camera to sample.</param>
    /// <param name="Time">The sample time in milliseconds.</param>
    /// <returns>The sampled 2D camera</returns>
    public Model.Camera2dState StateAt(Model.Camera2dInput Camera, double Time) =>
        this.StateAt(new Camera2dStateOptions { Camera = Camera, Time = Time });

    /// <summary>
    /// Sample a 2D camera's position, zoom and rotation at a time.
    /// </summary>
    /// <param name="options">A request to sample a 2D camera.</param>
    /// <returns>The sampled 2D camera</returns>
    public Model.Camera2dState StateAt(Camera2dStateOptions options) => api.StateAt(new Model.Camera2dStateRequest(options.Camera, options.Time));
}
