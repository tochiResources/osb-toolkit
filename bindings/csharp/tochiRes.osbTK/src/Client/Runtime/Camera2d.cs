#nullable disable
using tochiRes.osbTK.Api;
using tochiRes.osbTK.Client;
using tochiRes.osbTK.Model;
using Model = tochiRes.osbTK.Model;

namespace tochiRes.osbTK.Client.Runtime;

/// <summary>
/// The OsbClient `Camera2d` client.
/// </summary>
public sealed class Camera2d
{
    private readonly Camera2dAPI api;

    /// <summary>
    /// Creates a new `Camera2d` client.
    /// </summary>
    public Camera2d(Camera2dAPI api)
    {
        this.api = api;
    }

    /// <summary>
    /// Returns whether `value` is a `Camera2d` instance.
    /// </summary>
    public static bool InstanceOf(object value) => value is Camera2d;

    /// <summary>
    /// A new 2D camera value
    /// </summary>
    /// <returns>A new 2D camera value</returns>
    public Model.Camera2dInput Create() => api.Create();

    /// <summary>
    /// The sampled 2D camera
    /// </summary>
    /// <param name="Camera">The camera to sample.</param>
    /// <param name="Time">The sample time in milliseconds.</param>
    /// <returns>The sampled 2D camera</returns>
    public Model.Camera2dState StateAt(Model.Camera2dInput Camera, double Time) =>
        this.StateAt(new Camera2dStateOptions { Camera = Camera, Time = Time });

    /// <summary>
    /// The sampled 2D camera
    /// </summary>
    /// <param name="options">A request to sample a 2D camera.</param>
    /// <returns>The sampled 2D camera</returns>
    public Model.Camera2dState StateAt(Camera2dStateOptions options) => api.StateAt(new Model.Camera2dStateRequest(options.Camera, options.Time));
}
