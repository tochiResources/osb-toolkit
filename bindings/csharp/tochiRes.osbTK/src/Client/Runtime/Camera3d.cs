#nullable disable
using tochiRes.osbTK.Api;
using tochiRes.osbTK.Client;
using tochiRes.osbTK.Model;
using Model = tochiRes.osbTK.Model;

namespace tochiRes.osbTK.Client.Runtime;

/// <summary>
/// The clean `Camera3d` client.
/// </summary>
public sealed class Camera3d
{
    private readonly Camera3dAPI api;

    public Camera3d(Camera3dAPI api)
    {
        this.api = api;
    }

    public static bool InstanceOf(object value) => value is Camera3d;

    /// <summary>
    /// A `Camera3d.create` request.
    /// </summary>
    /// <returns>A new 3D camera value</returns>
    public Model.Camera3dInput Create() =>
        this.Create(new Camera3dCreateOptions {  });

    /// <summary>
    /// A `Camera3d.create` request.
    /// </summary>
    /// <param name="Kind">The camera projection (default perspective).</param>
    /// <returns>A new 3D camera value</returns>
    public Model.Camera3dInput Create(Model.Camera3dKind? Kind) =>
        this.Create(new Camera3dCreateOptions { Kind = Kind });

    /// <summary>
    /// A `Camera3d.create` request.
    /// </summary>
    /// <param name="options">A `Camera3d.create` request.</param>
    /// <returns>A new 3D camera value</returns>
    public Model.Camera3dInput Create(Camera3dCreateOptions options) => api.Create(new Model.Camera3dCreateRequest(options.Kind));

    /// <summary>
    /// A request to sample a 3D camera.
    /// </summary>
    /// <param name="Camera">The camera to sample.</param>
    /// <param name="Time">The sample time in milliseconds.</param>
    /// <returns>The sampled 3D camera</returns>
    public Model.Camera3dState StateAt(Model.Camera3dInput Camera, double Time) =>
        this.StateAt(new Camera3dStateOptions { Camera = Camera, Time = Time });

    /// <summary>
    /// A request to sample a 3D camera.
    /// </summary>
    /// <param name="options">A request to sample a 3D camera.</param>
    /// <returns>The sampled 3D camera</returns>
    public Model.Camera3dState StateAt(Camera3dStateOptions options) => api.StateAt(new Model.Camera3dStateRequest(options.Camera, options.Time));
}
