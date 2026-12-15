#nullable disable
using System;
using tochiRes.osbTK.Api;
using tochiRes.osbTK.Client;
using tochiRes.osbTK.Model;
using Model = tochiRes.osbTK.Model;


namespace tochiRes.osbTK.Client.Base.Runtime;

/// <summary>
/// The abstract OsbClient `Camera3d` base client.
/// </summary>
public abstract class Camera3d : IDisposable
{
    private readonly Camera3dAPI api;

    /// <summary>
    /// Creates a new abstract `Camera3d` base client.
    /// </summary>
    protected Camera3d(Camera3dAPI api)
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
    /// Create an empty 3D camera value of the requested kind.
    /// </summary>
    /// <returns>A new 3D camera value</returns>
    public Model.Camera3dInput Create() =>
        this.Create(new Camera3dCreateOptions {  });

    /// <summary>
    /// Create an empty 3D camera value of the requested kind.
    /// </summary>
    /// <param name="Kind">The camera projection (default perspective).</param>
    /// <returns>A new 3D camera value</returns>
    public Model.Camera3dInput Create(Model.Camera3dKind? Kind) =>
        this.Create(new Camera3dCreateOptions { Kind = Kind });

    /// <summary>
    /// Create an empty 3D camera value of the requested kind.
    /// </summary>
    /// <param name="options">Create an empty 3D camera value of the requested kind.</param>
    /// <returns>A new 3D camera value</returns>
    public Model.Camera3dInput Create(Camera3dCreateOptions options) => api.Create(new Model.Camera3dCreateRequest(options.Kind));

    /// <summary>
    /// Linearize a normalized device depth value through the camera's clip planes.
    /// </summary>
    /// <param name="Camera">The sampled camera state.</param>
    /// <param name="Z">The normalized device depth.</param>
    /// <returns>The linearized depth</returns>
    public double LinearizeZ(Model.Camera3dState Camera, double Z) =>
        this.LinearizeZ(new Camera3dLinearizeZOptions { Camera = Camera, Z = Z });

    /// <summary>
    /// Linearize a normalized device depth value through the camera's clip planes.
    /// </summary>
    /// <param name="options">Linearize a normalized device depth value through the camera's clip planes.</param>
    /// <returns>The linearized depth</returns>
    public double LinearizeZ(Camera3dLinearizeZOptions options) => api.LinearizeZ(new Model.Camera3dLinearizeZRequest(options.Camera, options.Z)).Value;

    /// <summary>
    /// Evaluate the camera's near/far distance fade opacity at a depth.
    /// </summary>
    /// <param name="Camera">The sampled camera state.</param>
    /// <param name="Distance">The projected `w` distance.</param>
    /// <returns>The distance fade opacity</returns>
    public double OpacityAt(Model.Camera3dState Camera, double Distance) =>
        this.OpacityAt(new Camera3dOpacityAtOptions { Camera = Camera, Distance = Distance });

    /// <summary>
    /// Evaluate the camera's near/far distance fade opacity at a depth.
    /// </summary>
    /// <param name="options">Evaluate the camera's near/far distance fade opacity at a depth.</param>
    /// <returns>The distance fade opacity</returns>
    public double OpacityAt(Camera3dOpacityAtOptions options) => api.OpacityAt(new Model.Camera3dOpacityAtRequest(options.Camera, options.Distance)).Value;

    /// <summary>
    /// Sample a 3D camera's projection and view state at a time.
    /// </summary>
    /// <param name="Camera">The camera to sample.</param>
    /// <param name="Time">The sample time in milliseconds.</param>
    /// <returns>The sampled 3D camera</returns>
    public Model.Camera3dState StateAt(Model.Camera3dInput Camera, double Time) =>
        this.StateAt(new Camera3dStateOptions { Camera = Camera, Time = Time });

    /// <summary>
    /// Sample a 3D camera's projection and view state at a time.
    /// </summary>
    /// <param name="options">A request to sample a 3D camera.</param>
    /// <returns>The sampled 3D camera</returns>
    public Model.Camera3dState StateAt(Camera3dStateOptions options) => api.StateAt(new Model.Camera3dStateRequest(options.Camera, options.Time));

    /// <summary>
    /// Project a 3D point through the camera into screen-space x, y, depth and w.
    /// </summary>
    /// <param name="Camera">The sampled camera state.</param>
    /// <param name="Point">The world-space point to project.</param>
    /// <param name="Transform">The world-view-projection transform.</param>
    /// <returns>The projected screen-space point `(x, y, depth, w)`</returns>
    public Model.Vector4 ToScreenSpace(Model.Camera3dState Camera, Model.Vector3 Point, Model.Matrix4 Transform) =>
        this.ToScreenSpace(new Camera3dToScreenSpaceOptions { Camera = Camera, Point = Point, Transform = Transform });

    /// <summary>
    /// Project a 3D point through the camera into screen-space x, y, depth and w.
    /// </summary>
    /// <param name="options">Project a 3D point through the camera into screen-space x, y, depth and w.</param>
    /// <returns>The projected screen-space point `(x, y, depth, w)`</returns>
    public Model.Vector4 ToScreenSpace(Camera3dToScreenSpaceOptions options) => api.ToScreenSpace(new Model.Camera3dToScreenSpaceRequest(options.Camera, options.Point, options.Transform));
}
