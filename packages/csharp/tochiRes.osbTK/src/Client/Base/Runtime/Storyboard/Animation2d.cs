#nullable disable
#pragma warning disable CS0108, CS0109, CS0114
using System;
using tochiRes.osbTK.Api;
using tochiRes.osbTK.Client;
using tochiRes.osbTK.Model;
using Model = tochiRes.osbTK.Model;


namespace tochiRes.osbTK.Client.Base.Runtime;

/// <summary>
/// The abstract OsbClient `Animation2d` base client.
/// </summary>
public abstract class Animation2d : Sprite2d
{
    private readonly Animation2dAPI api;

    /// <summary>
    /// Creates a new abstract `Animation2d` base client.
    /// </summary>
    protected Animation2d(Configuration configuration, Animation2dAPI api, object value = null) : base(configuration, null, value)
    {
        ClientConfiguration = configuration;
        this.api = api;
        RawValue = value ?? new Model.Object2d();
    }

    /// <summary>
    /// Return the 2d animation's active frame index at a time.
    /// </summary>
    /// <param name="Time">The sample time in milliseconds.</param>
    /// <returns>Return the 2d animation's active frame index at a time.</returns>
    public Model.IntResult AnimationFrameAt(double Time) =>
        this.AnimationFrameAt(new Object2dTimeOptions { Time = Time });

    /// <summary>
    /// Return the 2d animation's active frame index at a time.
    /// </summary>
    /// <param name="options">An active-state query for a 2D object.</param>
    /// <returns>Return the 2d animation's active frame index at a time.</returns>
    public Model.IntResult AnimationFrameAt(Object2dTimeOptions options) => (new Animation2dAPI(ClientSessions.Transport(ClientConfiguration), ClientSessions.Transport(ClientConfiguration), ClientConfiguration)).AnimationFrameAt(new Model.Object2dTimeRequest(BindModel<Model.Object2d>(this.RawValue), options.Time));

    /// <summary>
    /// Return the 2d animation's active frame texture path at a time.
    /// </summary>
    /// <param name="Time">The sample time in milliseconds.</param>
    /// <returns>Return the 2d animation's active frame texture path at a time.</returns>
    public Model.OptionalStringResult AnimationFrameTexturePathAt(double Time) =>
        this.AnimationFrameTexturePathAt(new Object2dTimeOptions { Time = Time });

    /// <summary>
    /// Return the 2d animation's active frame texture path at a time.
    /// </summary>
    /// <param name="options">An active-state query for a 2D object.</param>
    /// <returns>Return the 2d animation's active frame texture path at a time.</returns>
    public Model.OptionalStringResult AnimationFrameTexturePathAt(Object2dTimeOptions options) => (new Animation2dAPI(ClientSessions.Transport(ClientConfiguration), ClientSessions.Transport(ClientConfiguration), ClientConfiguration)).AnimationFrameTexturePathAt(new Model.Object2dTimeRequest(BindModel<Model.Object2d>(this.RawValue), options.Time));

    /// <summary>
    /// Configure the 2d animation sprite's state and return its information.
    /// </summary>
    /// <param name="options">Update a 2D animation sprite's state, flags and texture.</param>
    /// <returns>Configure the 2d animation sprite's state and return its information.</returns>
    public Model.Animation2dInfo Configure(Animation2dConfigureOptions options) => (new Animation2dAPI(ClientSessions.Transport(ClientConfiguration), ClientSessions.Transport(ClientConfiguration), ClientConfiguration)).Configure(new Model.Animation2dConfigureRequest(options.Additive, options.Anchor, options.Color, options.CommandSplitThreshold, options.DofDisabled, options.DofLevel, options.Exclude, options.FlipH, options.FlipV, options.Layer, options.LodDisabled, options.LodLevel, options.Name, BindModel<Model.Object2d>(this.RawValue), options.Opacity, options.Origin, options.Position, options.Rotation, options.Scale, options.TexturePath));

    /// <summary>
    /// Return the effective end time of the 2d animation sprite.
    /// </summary>
    /// <returns>Return the effective end time of the 2d animation sprite.</returns>
    public double EndTime() => (new Animation2dAPI(ClientSessions.Transport(ClientConfiguration), ClientSessions.Transport(ClientConfiguration), ClientConfiguration)).EndTime(new Model.Object2dRequest(BindModel<Model.Object2d>(this.RawValue))).Value;

    /// <summary>
    /// Return the 2d animation frame active at a time.
    /// </summary>
    /// <param name="Time">The sample time in milliseconds.</param>
    /// <returns>Return the 2d animation frame active at a time.</returns>
    public Model.IntResult FrameAt(double Time) =>
        this.FrameAt(new Object2dTimeOptions { Time = Time });

    /// <summary>
    /// Return the 2d animation frame active at a time.
    /// </summary>
    /// <param name="options">An active-state query for a 2D object.</param>
    /// <returns>Return the 2d animation frame active at a time.</returns>
    public Model.IntResult FrameAt(Object2dTimeOptions options) => (new Animation2dAPI(ClientSessions.Transport(ClientConfiguration), ClientSessions.Transport(ClientConfiguration), ClientConfiguration)).FrameAt(new Model.Object2dTimeRequest(BindModel<Model.Object2d>(this.RawValue), options.Time));

    /// <summary>
    /// Return the 2d animation sprite's identity, animation and frame information.
    /// </summary>
    /// <returns>Return the 2d animation sprite's identity, animation and frame information.</returns>
    public new Model.Animation2dInfo Info() => (new Animation2dAPI(ClientSessions.Transport(ClientConfiguration), ClientSessions.Transport(ClientConfiguration), ClientConfiguration)).Info(new Model.Object2dRequest(BindModel<Model.Object2d>(this.RawValue)));

    /// <summary>
    /// Return one 2d animation loop duration in milliseconds.
    /// </summary>
    /// <returns>Return one 2d animation loop duration in milliseconds.</returns>
    public double LoopDuration() => (new Animation2dAPI(ClientSessions.Transport(ClientConfiguration), ClientSessions.Transport(ClientConfiguration), ClientConfiguration)).LoopDuration(new Model.Object2dRequest(BindModel<Model.Object2d>(this.RawValue))).Value;

    /// <summary>
    /// Sample the 2d animation sprite's state at a time.
    /// </summary>
    /// <param name="Time">The sample time in milliseconds.</param>
    /// <returns>Sample the 2d animation sprite's state at a time.</returns>
    public new Model.Animation2dState StateAt(double Time) =>
        this.StateAt(new Object2dStateOptions { Time = Time });

    /// <summary>
    /// Sample the 2d animation sprite's state at a time.
    /// </summary>
    /// <param name="options">A request to sample a 2D node.</param>
    /// <returns>Sample the 2d animation sprite's state at a time.</returns>
    public new Model.Animation2dState StateAt(Object2dStateOptions options) => (new Animation2dAPI(ClientSessions.Transport(ClientConfiguration), ClientSessions.Transport(ClientConfiguration), ClientConfiguration)).StateAt(new Model.Object2dStateRequest(BindModel<Model.Node2d>(this.RawValue), options.Time));
}
