#nullable disable
#pragma warning disable CS0108, CS0109, CS0114
using System;
using tochiRes.osbTK.Api;
using tochiRes.osbTK.Client;
using tochiRes.osbTK.Model;
using Model = tochiRes.osbTK.Model;


namespace tochiRes.osbTK.Client.Base.Runtime;

/// <summary>
/// The abstract OsbClient `Camera2d` base client.
/// </summary>
public abstract class Camera2d : Node2d
{
    private readonly Camera2dAPI api;

    /// <summary>
    /// Creates a new abstract `Camera2d` base client.
    /// </summary>
    protected Camera2d(Configuration configuration, Camera2dAPI api, object value = null) : base(configuration, null, value)
    {
        ClientConfiguration = configuration;
        this.api = api;
        RawValue = value ?? new Model.Camera2d();
    }

    /// <summary>
    /// Sample a 2D camera's position, zoom and rotation at a time.
    /// </summary>
    /// <param name="Time">The sample time in milliseconds.</param>
    /// <returns>The sampled 2D camera</returns>
    public Model.Camera2dState StateAt(double Time) =>
        this.StateAt(new Camera2dStateOptions { Time = Time });

    /// <summary>
    /// Sample a 2D camera's position, zoom and rotation at a time.
    /// </summary>
    /// <param name="options">A request to sample a 2D camera.</param>
    /// <returns>The sampled 2D camera</returns>
    public Model.Camera2dState StateAt(Camera2dStateOptions options) => (new Camera2dAPI(ClientSessions.Transport(ClientConfiguration), ClientSessions.Transport(ClientConfiguration), ClientConfiguration)).StateAt(new Model.Camera2dStateRequest(BindModel<Model.Camera2d>(this.RawValue), options.Time));

    /// <summary>
    /// Sample the 2d camera's anchor at a time.
    /// </summary>
    /// <param name="Time">The sample time in milliseconds.</param>
    /// <returns>Sample the 2d camera's anchor at a time.</returns>
    public Model.Vector2 AnchorAt(double Time) =>
        this.AnchorAt(new Camera2dTimeOptions { Time = Time });

    /// <summary>
    /// Sample the 2d camera's anchor at a time.
    /// </summary>
    /// <param name="options">A 2D camera time request.</param>
    /// <returns>Sample the 2d camera's anchor at a time.</returns>
    public Model.Vector2 AnchorAt(Camera2dTimeOptions options) => (new Camera2dAPI(ClientSessions.Transport(ClientConfiguration), ClientSessions.Transport(ClientConfiguration), ClientConfiguration)).AnchorAt(new Model.Camera2dTimeRequest(BindModel<Model.Camera2d>(this.RawValue), options.Time)).Value;

    /// <summary>
    /// Sample the 2d camera's color at a time.
    /// </summary>
    /// <param name="Time">The sample time in milliseconds.</param>
    /// <returns>Sample the 2d camera's color at a time.</returns>
    public Model.Color4 ColorAt(double Time) =>
        this.ColorAt(new Camera2dTimeOptions { Time = Time });

    /// <summary>
    /// Sample the 2d camera's color at a time.
    /// </summary>
    /// <param name="options">A 2D camera time request.</param>
    /// <returns>Sample the 2d camera's color at a time.</returns>
    public Model.Color4 ColorAt(Camera2dTimeOptions options) => (new Camera2dAPI(ClientSessions.Transport(ClientConfiguration), ClientSessions.Transport(ClientConfiguration), ClientConfiguration)).ColorAt(new Model.Camera2dTimeRequest(BindModel<Model.Camera2d>(this.RawValue), options.Time)).Value;

    /// <summary>
    /// Configure the 2d camera's state and return its information.
    /// </summary>
    /// <param name="options">Update a 2D camera node's state and flags.</param>
    /// <returns>Configure the 2d camera's state and return its information.</returns>
    public Model.Camera2dInfo Configure(Camera2dConfigureOptions options) => (new Camera2dAPI(ClientSessions.Transport(ClientConfiguration), ClientSessions.Transport(ClientConfiguration), ClientConfiguration)).Configure(new Model.Camera2dConfigureRequest(options.Anchor, options.CommandSplitThreshold, options.DofDisabled, options.DofLevel, options.Exclude, options.FlipH, options.FlipV, options.Layer, options.LodDisabled, options.LodLevel, options.Name, BindModel<Model.Object2d>(this.RawValue), options.Opacity, options.Origin, options.Position, options.Rotation, options.Scale));

    /// <summary>
    /// Sample depth-of-field opacity and blur for a 2d camera distance.
    /// </summary>
    /// <param name="Distance">The distance in world units.</param>
    /// <returns>Sample depth-of-field opacity and blur for a 2d camera distance.</returns>
    public Model.WorldDofResult DofAt(double Distance) =>
        this.DofAt(new Camera2dDistanceOptions { Distance = Distance });

    /// <summary>
    /// Sample depth-of-field opacity and blur for a 2d camera distance.
    /// </summary>
    /// <param name="options">A 2D camera distance query for DOF/LOD sampling.</param>
    /// <returns>Sample depth-of-field opacity and blur for a 2d camera distance.</returns>
    public Model.WorldDofResult DofAt(Camera2dDistanceOptions options) => (new Camera2dAPI(ClientSessions.Transport(ClientConfiguration), ClientSessions.Transport(ClientConfiguration), ClientConfiguration)).DofAt(new Model.Camera2dDistanceRequest(BindModel<Model.Camera2d>(this.RawValue), options.Distance));

    /// <summary>
    /// Return the 2d camera's identity, transform and projection information.
    /// </summary>
    /// <returns>Return the 2d camera's identity, transform and projection information.</returns>
    public Model.Camera2dInfo Info() => (new Camera2dAPI(ClientSessions.Transport(ClientConfiguration), ClientSessions.Transport(ClientConfiguration), ClientConfiguration)).Info(new Model.Camera2dRequest(BindModel<Model.Camera2d>(this.RawValue)));

    /// <summary>
    /// Select the 2d camera LOD level for a distance.
    /// </summary>
    /// <param name="Distance">The distance in world units.</param>
    /// <returns>Select the 2d camera LOD level for a distance.</returns>
    public Model.LodSampleResult LodAt(double Distance) =>
        this.LodAt(new Camera2dDistanceOptions { Distance = Distance });

    /// <summary>
    /// Select the 2d camera LOD level for a distance.
    /// </summary>
    /// <param name="options">A 2D camera distance query for DOF/LOD sampling.</param>
    /// <returns>Select the 2d camera LOD level for a distance.</returns>
    public Model.LodSampleResult LodAt(Camera2dDistanceOptions options) => (new Camera2dAPI(ClientSessions.Transport(ClientConfiguration), ClientSessions.Transport(ClientConfiguration), ClientConfiguration)).LodAt(new Model.Camera2dDistanceRequest(BindModel<Model.Camera2d>(this.RawValue), options.Distance));

    /// <summary>
    /// Sample the 2d camera's opacity at a time.
    /// </summary>
    /// <param name="Time">The sample time in milliseconds.</param>
    /// <returns>Sample the 2d camera's opacity at a time.</returns>
    public double OpacityAt(double Time) =>
        this.OpacityAt(new Camera2dTimeOptions { Time = Time });

    /// <summary>
    /// Sample the 2d camera's opacity at a time.
    /// </summary>
    /// <param name="options">A 2D camera time request.</param>
    /// <returns>Sample the 2d camera's opacity at a time.</returns>
    public double OpacityAt(Camera2dTimeOptions options) => (new Camera2dAPI(ClientSessions.Transport(ClientConfiguration), ClientSessions.Transport(ClientConfiguration), ClientConfiguration)).OpacityAt(new Model.Camera2dTimeRequest(BindModel<Model.Camera2d>(this.RawValue), options.Time)).Value;

    /// <summary>
    /// Sample the 2d camera's position at a time.
    /// </summary>
    /// <param name="Time">The sample time in milliseconds.</param>
    /// <returns>Sample the 2d camera's position at a time.</returns>
    public Model.Vector2 PositionAt(double Time) =>
        this.PositionAt(new Camera2dTimeOptions { Time = Time });

    /// <summary>
    /// Sample the 2d camera's position at a time.
    /// </summary>
    /// <param name="options">A 2D camera time request.</param>
    /// <returns>Sample the 2d camera's position at a time.</returns>
    public Model.Vector2 PositionAt(Camera2dTimeOptions options) => (new Camera2dAPI(ClientSessions.Transport(ClientConfiguration), ClientSessions.Transport(ClientConfiguration), ClientConfiguration)).PositionAt(new Model.Camera2dTimeRequest(BindModel<Model.Camera2d>(this.RawValue), options.Time)).Value;

    /// <summary>
    /// Sample the 2d camera's rotation at a time.
    /// </summary>
    /// <param name="Time">The sample time in milliseconds.</param>
    /// <returns>Sample the 2d camera's rotation at a time.</returns>
    public double RotationAt(double Time) =>
        this.RotationAt(new Camera2dTimeOptions { Time = Time });

    /// <summary>
    /// Sample the 2d camera's rotation at a time.
    /// </summary>
    /// <param name="options">A 2D camera time request.</param>
    /// <returns>Sample the 2d camera's rotation at a time.</returns>
    public double RotationAt(Camera2dTimeOptions options) => (new Camera2dAPI(ClientSessions.Transport(ClientConfiguration), ClientSessions.Transport(ClientConfiguration), ClientConfiguration)).RotationAt(new Model.Camera2dTimeRequest(BindModel<Model.Camera2d>(this.RawValue), options.Time)).Value;

    /// <summary>
    /// Sample the 2d camera's world position at a time.
    /// </summary>
    /// <param name="Time">The sample time in milliseconds.</param>
    /// <returns>Sample the 2d camera's world position at a time.</returns>
    public Model.Vector2 WorldPositionAt(double Time) =>
        this.WorldPositionAt(new Camera2dTimeOptions { Time = Time });

    /// <summary>
    /// Sample the 2d camera's world position at a time.
    /// </summary>
    /// <param name="options">A 2D camera time request.</param>
    /// <returns>Sample the 2d camera's world position at a time.</returns>
    public Model.Vector2 WorldPositionAt(Camera2dTimeOptions options) => (new Camera2dAPI(ClientSessions.Transport(ClientConfiguration), ClientSessions.Transport(ClientConfiguration), ClientConfiguration)).WorldPositionAt(new Model.Camera2dTimeRequest(BindModel<Model.Camera2d>(this.RawValue), options.Time)).Value;

    /// <summary>
    /// Sample the 2d camera's world rotation at a time.
    /// </summary>
    /// <param name="Time">The sample time in milliseconds.</param>
    /// <returns>Sample the 2d camera's world rotation at a time.</returns>
    public double WorldRotationAt(double Time) =>
        this.WorldRotationAt(new Camera2dTimeOptions { Time = Time });

    /// <summary>
    /// Sample the 2d camera's world rotation at a time.
    /// </summary>
    /// <param name="options">A 2D camera time request.</param>
    /// <returns>Sample the 2d camera's world rotation at a time.</returns>
    public double WorldRotationAt(Camera2dTimeOptions options) => (new Camera2dAPI(ClientSessions.Transport(ClientConfiguration), ClientSessions.Transport(ClientConfiguration), ClientConfiguration)).WorldRotationAt(new Model.Camera2dTimeRequest(BindModel<Model.Camera2d>(this.RawValue), options.Time)).Value;

    /// <summary>
    /// Sample the 2d camera's zoom at a time.
    /// </summary>
    /// <param name="Time">The sample time in milliseconds.</param>
    /// <returns>Sample the 2d camera's zoom at a time.</returns>
    public Model.Vector2 ZoomAt(double Time) =>
        this.ZoomAt(new Camera2dTimeOptions { Time = Time });

    /// <summary>
    /// Sample the 2d camera's zoom at a time.
    /// </summary>
    /// <param name="options">A 2D camera time request.</param>
    /// <returns>Sample the 2d camera's zoom at a time.</returns>
    public Model.Vector2 ZoomAt(Camera2dTimeOptions options) => (new Camera2dAPI(ClientSessions.Transport(ClientConfiguration), ClientSessions.Transport(ClientConfiguration), ClientConfiguration)).ZoomAt(new Model.Camera2dTimeRequest(BindModel<Model.Camera2d>(this.RawValue), options.Time)).Value;
}
