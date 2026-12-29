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
    /// <param name="time">The sample time in milliseconds.</param>
    /// <returns>The sampled 2D camera</returns>
    public Model.Camera2dState StateAt(double time) =>
        this.StateAt(new Camera2dStateOptions { Time = time });

    /// <summary>
    /// Sample a 2D camera's position, zoom and rotation at a time.
    /// </summary>
    /// <param name="options">A request to sample a 2D camera.</param>
    /// <returns>The sampled 2D camera</returns>
    public Model.Camera2dState StateAt(Camera2dStateOptions options) => (new Camera2dAPI(ClientSessions.Transport(ClientConfiguration), ClientSessions.Transport(ClientConfiguration), ClientConfiguration)).StateAt(new Model.Camera2dStateRequest(camera: BindModel<Model.Camera2d>(this.RawValue), time: options.Time));

    /// <summary>
    /// Sample the 2d camera's anchor at a time.
    /// </summary>
    /// <param name="time">The sample time in milliseconds.</param>
    /// <returns>Sample the 2d camera's anchor at a time.</returns>
    public Model.Vector2 AnchorAt(double time) =>
        this.AnchorAt(new Camera2dTimeOptions { Time = time });

    /// <summary>
    /// Sample the 2d camera's anchor at a time.
    /// </summary>
    /// <param name="options">A 2D camera time request.</param>
    /// <returns>Sample the 2d camera's anchor at a time.</returns>
    public Model.Vector2 AnchorAt(Camera2dTimeOptions options) => (new Camera2dAPI(ClientSessions.Transport(ClientConfiguration), ClientSessions.Transport(ClientConfiguration), ClientConfiguration)).AnchorAt(new Model.Camera2dTimeRequest(camera: BindModel<Model.Camera2d>(this.RawValue), time: options.Time)).Value;

    /// <summary>
    /// Sample the 2d camera's color at a time.
    /// </summary>
    /// <param name="time">The sample time in milliseconds.</param>
    /// <returns>Sample the 2d camera's color at a time.</returns>
    public Model.Color4 ColorAt(double time) =>
        this.ColorAt(new Camera2dTimeOptions { Time = time });

    /// <summary>
    /// Sample the 2d camera's color at a time.
    /// </summary>
    /// <param name="options">A 2D camera time request.</param>
    /// <returns>Sample the 2d camera's color at a time.</returns>
    public Model.Color4 ColorAt(Camera2dTimeOptions options) => (new Camera2dAPI(ClientSessions.Transport(ClientConfiguration), ClientSessions.Transport(ClientConfiguration), ClientConfiguration)).ColorAt(new Model.Camera2dTimeRequest(camera: BindModel<Model.Camera2d>(this.RawValue), time: options.Time)).Value;

    /// <summary>
    /// Set the 2d camera's static configuration (name, layer, export flags) and return its information. Animated state (position, scale, rotation, opacity, color, flips, additive) is not configurable here: use the command operations.
    /// </summary>
    /// <param name="options">Set a 2D camera's static configuration.</param>
    /// <returns>Set the 2d camera's static configuration (name, layer, export flags) and return its information. Animated state (position, scale, rotation, opacity, color, flips, additive) is not configurable here: use the command operations.</returns>
    public Model.Camera2dInfo Configure(Camera2dConfigureOptions options) => (new Camera2dAPI(ClientSessions.Transport(ClientConfiguration), ClientSessions.Transport(ClientConfiguration), ClientConfiguration)).Configure(new Model.Camera2dConfigureRequest(activeSpans: options.ActiveSpans, commandSplitThreshold: options.CommandSplitThreshold, dofDisabled: options.DofDisabled, dofLevel: options.DofLevel, dofSprites: options.DofSprites, effects: options.Effects, exclude: options.Exclude, layer: options.Layer, lodDisabled: options.LodDisabled, lodLevel: options.LodLevel, lodSprites: options.LodSprites, name: options.Name, varObject: BindModel<Model.Object2d>(this.RawValue), origin: options.Origin));

    /// <summary>
    /// Sample depth-of-field opacity and blur for a 2d camera distance.
    /// </summary>
    /// <param name="distance">The distance in world units.</param>
    /// <returns>Sample depth-of-field opacity and blur for a 2d camera distance.</returns>
    public Model.WorldDofResult DofAt(double distance) =>
        this.DofAt(new Camera2dDistanceOptions { Distance = distance });

    /// <summary>
    /// Sample depth-of-field opacity and blur for a 2d camera distance.
    /// </summary>
    /// <param name="options">A 2D camera distance query for DOF/LOD sampling.</param>
    /// <returns>Sample depth-of-field opacity and blur for a 2d camera distance.</returns>
    public Model.WorldDofResult DofAt(Camera2dDistanceOptions options) => (new Camera2dAPI(ClientSessions.Transport(ClientConfiguration), ClientSessions.Transport(ClientConfiguration), ClientConfiguration)).DofAt(new Model.Camera2dDistanceRequest(camera: BindModel<Model.Camera2d>(this.RawValue), distance: options.Distance));

    /// <summary>
    /// Return the 2d camera's identity, transform and projection information.
    /// </summary>
    /// <returns>Return the 2d camera's identity, transform and projection information.</returns>
    public Model.Camera2dInfo Info() => (new Camera2dAPI(ClientSessions.Transport(ClientConfiguration), ClientSessions.Transport(ClientConfiguration), ClientConfiguration)).Info(new Model.Camera2dRequest(camera: BindModel<Model.Camera2d>(this.RawValue)));

    /// <summary>
    /// Select the 2d camera LOD level for a distance.
    /// </summary>
    /// <param name="distance">The distance in world units.</param>
    /// <returns>Select the 2d camera LOD level for a distance.</returns>
    public Model.LodSampleResult LodAt(double distance) =>
        this.LodAt(new Camera2dDistanceOptions { Distance = distance });

    /// <summary>
    /// Select the 2d camera LOD level for a distance.
    /// </summary>
    /// <param name="options">A 2D camera distance query for DOF/LOD sampling.</param>
    /// <returns>Select the 2d camera LOD level for a distance.</returns>
    public Model.LodSampleResult LodAt(Camera2dDistanceOptions options) => (new Camera2dAPI(ClientSessions.Transport(ClientConfiguration), ClientSessions.Transport(ClientConfiguration), ClientConfiguration)).LodAt(new Model.Camera2dDistanceRequest(camera: BindModel<Model.Camera2d>(this.RawValue), distance: options.Distance));

    /// <summary>
    /// Sample the 2d camera's opacity at a time.
    /// </summary>
    /// <param name="time">The sample time in milliseconds.</param>
    /// <returns>Sample the 2d camera's opacity at a time.</returns>
    public double OpacityAt(double time) =>
        this.OpacityAt(new Camera2dTimeOptions { Time = time });

    /// <summary>
    /// Sample the 2d camera's opacity at a time.
    /// </summary>
    /// <param name="options">A 2D camera time request.</param>
    /// <returns>Sample the 2d camera's opacity at a time.</returns>
    public double OpacityAt(Camera2dTimeOptions options) => (new Camera2dAPI(ClientSessions.Transport(ClientConfiguration), ClientSessions.Transport(ClientConfiguration), ClientConfiguration)).OpacityAt(new Model.Camera2dTimeRequest(camera: BindModel<Model.Camera2d>(this.RawValue), time: options.Time)).Value;

    /// <summary>
    /// Sample the 2d camera's position at a time.
    /// </summary>
    /// <param name="time">The sample time in milliseconds.</param>
    /// <returns>Sample the 2d camera's position at a time.</returns>
    public Model.Vector2 PositionAt(double time) =>
        this.PositionAt(new Camera2dTimeOptions { Time = time });

    /// <summary>
    /// Sample the 2d camera's position at a time.
    /// </summary>
    /// <param name="options">A 2D camera time request.</param>
    /// <returns>Sample the 2d camera's position at a time.</returns>
    public Model.Vector2 PositionAt(Camera2dTimeOptions options) => (new Camera2dAPI(ClientSessions.Transport(ClientConfiguration), ClientSessions.Transport(ClientConfiguration), ClientConfiguration)).PositionAt(new Model.Camera2dTimeRequest(camera: BindModel<Model.Camera2d>(this.RawValue), time: options.Time)).Value;

    /// <summary>
    /// Sample the 2d camera's rotation at a time.
    /// </summary>
    /// <param name="time">The sample time in milliseconds.</param>
    /// <returns>Sample the 2d camera's rotation at a time.</returns>
    public double RotationAt(double time) =>
        this.RotationAt(new Camera2dTimeOptions { Time = time });

    /// <summary>
    /// Sample the 2d camera's rotation at a time.
    /// </summary>
    /// <param name="options">A 2D camera time request.</param>
    /// <returns>Sample the 2d camera's rotation at a time.</returns>
    public double RotationAt(Camera2dTimeOptions options) => (new Camera2dAPI(ClientSessions.Transport(ClientConfiguration), ClientSessions.Transport(ClientConfiguration), ClientConfiguration)).RotationAt(new Model.Camera2dTimeRequest(camera: BindModel<Model.Camera2d>(this.RawValue), time: options.Time)).Value;

    /// <summary>
    /// Sample the 2d camera's world position at a time.
    /// </summary>
    /// <param name="time">The sample time in milliseconds.</param>
    /// <returns>Sample the 2d camera's world position at a time.</returns>
    public Model.Vector2 WorldPositionAt(double time) =>
        this.WorldPositionAt(new Camera2dTimeOptions { Time = time });

    /// <summary>
    /// Sample the 2d camera's world position at a time.
    /// </summary>
    /// <param name="options">A 2D camera time request.</param>
    /// <returns>Sample the 2d camera's world position at a time.</returns>
    public Model.Vector2 WorldPositionAt(Camera2dTimeOptions options) => (new Camera2dAPI(ClientSessions.Transport(ClientConfiguration), ClientSessions.Transport(ClientConfiguration), ClientConfiguration)).WorldPositionAt(new Model.Camera2dTimeRequest(camera: BindModel<Model.Camera2d>(this.RawValue), time: options.Time)).Value;

    /// <summary>
    /// Sample the 2d camera's world rotation at a time.
    /// </summary>
    /// <param name="time">The sample time in milliseconds.</param>
    /// <returns>Sample the 2d camera's world rotation at a time.</returns>
    public double WorldRotationAt(double time) =>
        this.WorldRotationAt(new Camera2dTimeOptions { Time = time });

    /// <summary>
    /// Sample the 2d camera's world rotation at a time.
    /// </summary>
    /// <param name="options">A 2D camera time request.</param>
    /// <returns>Sample the 2d camera's world rotation at a time.</returns>
    public double WorldRotationAt(Camera2dTimeOptions options) => (new Camera2dAPI(ClientSessions.Transport(ClientConfiguration), ClientSessions.Transport(ClientConfiguration), ClientConfiguration)).WorldRotationAt(new Model.Camera2dTimeRequest(camera: BindModel<Model.Camera2d>(this.RawValue), time: options.Time)).Value;

    /// <summary>
    /// Sample the 2d camera's zoom at a time.
    /// </summary>
    /// <param name="time">The sample time in milliseconds.</param>
    /// <returns>Sample the 2d camera's zoom at a time.</returns>
    public Model.Vector2 ZoomAt(double time) =>
        this.ZoomAt(new Camera2dTimeOptions { Time = time });

    /// <summary>
    /// Sample the 2d camera's zoom at a time.
    /// </summary>
    /// <param name="options">A 2D camera time request.</param>
    /// <returns>Sample the 2d camera's zoom at a time.</returns>
    public Model.Vector2 ZoomAt(Camera2dTimeOptions options) => (new Camera2dAPI(ClientSessions.Transport(ClientConfiguration), ClientSessions.Transport(ClientConfiguration), ClientConfiguration)).ZoomAt(new Model.Camera2dTimeRequest(camera: BindModel<Model.Camera2d>(this.RawValue), time: options.Time)).Value;
}
