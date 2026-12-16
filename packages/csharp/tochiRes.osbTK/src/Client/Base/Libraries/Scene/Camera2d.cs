#nullable disable
using System;
using tochiRes.osbTK.Api;
using tochiRes.osbTK.Client;
using tochiRes.osbTK.Model;
using Model = tochiRes.osbTK.Model;


namespace tochiRes.osbTK.Client.Base.Libraries;

/// <summary>
/// The abstract stateless OsbClient `Camera2d` base client.
/// </summary>
public abstract class Camera2d
{
    /// <summary>The shared stateless native bridge configuration.</summary>
    protected static Configuration Configuration => ClientSessions.StatelessConfiguration;

    /// <summary>The generated `Camera2d` API client bound to the stateless native bridge.</summary>
    protected static Camera2dAPI Api =>
        new Camera2dAPI(ClientSessions.StatelessTransport, ClientSessions.StatelessTransport, Configuration);

    /// <summary>
    /// Create an empty 2D camera value to add to a world.
    /// </summary>
    /// <returns>A new 2D camera value</returns>
    public static Model.Camera2d Create() => Api.Create();

    /// <summary>
    /// Sample a 2D camera's position, zoom and rotation at a time.
    /// </summary>
    /// <param name="Camera">The camera to sample.</param>
    /// <param name="Time">The sample time in milliseconds.</param>
    /// <returns>The sampled 2D camera</returns>
    public static Model.Camera2dState StateAt(Model.Camera2d Camera, double Time) =>
        StateAt(new Camera2dStateOptions { Camera = Camera, Time = Time });

    /// <summary>
    /// Sample a 2D camera's position, zoom and rotation at a time.
    /// </summary>
    /// <param name="options">A request to sample a 2D camera.</param>
    /// <returns>The sampled 2D camera</returns>
    public static Model.Camera2dState StateAt(Camera2dStateOptions options) => Api.StateAt(new Model.Camera2dStateRequest(options.Camera, options.Time));
}
