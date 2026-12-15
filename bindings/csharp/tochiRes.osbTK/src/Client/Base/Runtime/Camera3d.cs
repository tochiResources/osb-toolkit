#nullable disable
using System;
using tochiRes.osbTK.Api;
using tochiRes.osbTK.Client;
using tochiRes.osbTK.Model;
using Model = tochiRes.osbTK.Model;


namespace tochiRes.osbTK.Client.Base.Runtime;

/// <summary>
/// The stateless OsbClient `Camera3d` base client.
/// </summary>
public class Camera3d
{
    /// <summary>The shared stateless native bridge configuration.</summary>
    protected static Configuration Configuration => ClientSessions.StatelessConfiguration;

    /// <summary>The generated `Camera3d` API client bound to the stateless native bridge.</summary>
    protected static Camera3dAPI Api =>
        new Camera3dAPI(ClientSessions.StatelessTransport, ClientSessions.StatelessTransport, Configuration);

    /// <summary>
    /// Create an empty 3D camera value of the requested kind.
    /// </summary>
    /// <returns>A new 3D camera value</returns>
    public static Model.Camera3dInput Create() =>
        Create(new Camera3dCreateOptions {  });

    /// <summary>
    /// Create an empty 3D camera value of the requested kind.
    /// </summary>
    /// <param name="Kind">The camera projection (default perspective).</param>
    /// <returns>A new 3D camera value</returns>
    public static Model.Camera3dInput Create(Model.Camera3dKind? Kind) =>
        Create(new Camera3dCreateOptions { Kind = Kind });

    /// <summary>
    /// Create an empty 3D camera value of the requested kind.
    /// </summary>
    /// <param name="options">Create an empty 3D camera value of the requested kind.</param>
    /// <returns>A new 3D camera value</returns>
    public static Model.Camera3dInput Create(Camera3dCreateOptions options) => Api.Create(new Model.Camera3dCreateRequest(options.Kind));

    /// <summary>
    /// Linearize a normalized device depth value through the camera's clip planes.
    /// </summary>
    /// <param name="Camera">The sampled camera state.</param>
    /// <param name="Z">The normalized device depth.</param>
    /// <returns>The linearized depth</returns>
    public static double LinearizeZ(Model.Camera3dState Camera, double Z) =>
        LinearizeZ(new Camera3dLinearizeZOptions { Camera = Camera, Z = Z });

    /// <summary>
    /// Linearize a normalized device depth value through the camera's clip planes.
    /// </summary>
    /// <param name="options">Linearize a normalized device depth value through the camera's clip planes.</param>
    /// <returns>The linearized depth</returns>
    public static double LinearizeZ(Camera3dLinearizeZOptions options) => Api.LinearizeZ(new Model.Camera3dLinearizeZRequest(options.Camera, options.Z)).Value;

    /// <summary>
    /// Evaluate the camera's near/far distance fade opacity at a depth.
    /// </summary>
    /// <param name="Camera">The sampled camera state.</param>
    /// <param name="Distance">The projected `w` distance.</param>
    /// <returns>The distance fade opacity</returns>
    public static double OpacityAt(Model.Camera3dState Camera, double Distance) =>
        OpacityAt(new Camera3dOpacityAtOptions { Camera = Camera, Distance = Distance });

    /// <summary>
    /// Evaluate the camera's near/far distance fade opacity at a depth.
    /// </summary>
    /// <param name="options">Evaluate the camera's near/far distance fade opacity at a depth.</param>
    /// <returns>The distance fade opacity</returns>
    public static double OpacityAt(Camera3dOpacityAtOptions options) => Api.OpacityAt(new Model.Camera3dOpacityAtRequest(options.Camera, options.Distance)).Value;

    /// <summary>
    /// Sample a 3D camera's projection and view state at a time.
    /// </summary>
    /// <param name="Camera">The camera to sample.</param>
    /// <param name="Time">The sample time in milliseconds.</param>
    /// <returns>The sampled 3D camera</returns>
    public static Model.Camera3dState StateAt(Model.Camera3dInput Camera, double Time) =>
        StateAt(new Camera3dStateOptions { Camera = Camera, Time = Time });

    /// <summary>
    /// Sample a 3D camera's projection and view state at a time.
    /// </summary>
    /// <param name="options">A request to sample a 3D camera.</param>
    /// <returns>The sampled 3D camera</returns>
    public static Model.Camera3dState StateAt(Camera3dStateOptions options) => Api.StateAt(new Model.Camera3dStateRequest(options.Camera, options.Time));

    /// <summary>
    /// Project a 3D point through the camera into screen-space x, y, depth and w.
    /// </summary>
    /// <param name="Camera">The sampled camera state.</param>
    /// <param name="Point">The world-space point to project.</param>
    /// <param name="Transform">The world-view-projection transform.</param>
    /// <returns>The projected screen-space point `(x, y, depth, w)`</returns>
    public static Model.Vector4 ToScreenSpace(Model.Camera3dState Camera, Model.Vector3 Point, Model.Matrix4 Transform) =>
        ToScreenSpace(new Camera3dToScreenSpaceOptions { Camera = Camera, Point = Point, Transform = Transform });

    /// <summary>
    /// Project a 3D point through the camera into screen-space x, y, depth and w.
    /// </summary>
    /// <param name="options">Project a 3D point through the camera into screen-space x, y, depth and w.</param>
    /// <returns>The projected screen-space point `(x, y, depth, w)`</returns>
    public static Model.Vector4 ToScreenSpace(Camera3dToScreenSpaceOptions options) => Api.ToScreenSpace(new Model.Camera3dToScreenSpaceRequest(options.Camera, options.Point, options.Transform));
}
