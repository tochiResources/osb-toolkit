#nullable disable
#pragma warning disable CS0108, CS0109, CS0114
using System;
using tochiRes.osbTK.Api;
using tochiRes.osbTK.Client;
using tochiRes.osbTK.Model;
using Model = tochiRes.osbTK.Model;


namespace tochiRes.osbTK.Client.Base.Runtime;

/// <summary>
/// The abstract OsbClient `Animation3d` base client.
/// </summary>
public abstract class Animation3d : Sprite3d
{
    private readonly Animation3dAPI api;

    /// <summary>
    /// Creates a new abstract `Animation3d` base client.
    /// </summary>
    protected Animation3d(Configuration configuration, Animation3dAPI api, object value = null) : base(configuration, null, value)
    {
        ClientConfiguration = configuration;
        this.api = api;
        RawValue = value ?? new Model.Node3d();
    }

    /// <summary>
    /// Return the 3d animation's active frame index at a time.
    /// </summary>
    /// <param name="Time">The sample time in milliseconds.</param>
    /// <returns>Return the 3d animation's active frame index at a time.</returns>
    public Model.IntResult AnimationFrameAt(double Time) =>
        this.AnimationFrameAt(new Object3dTimeOptions { Time = Time });

    /// <summary>
    /// Return the 3d animation's active frame index at a time.
    /// </summary>
    /// <param name="options">An active-state query for a 3D object.</param>
    /// <returns>Return the 3d animation's active frame index at a time.</returns>
    public Model.IntResult AnimationFrameAt(Object3dTimeOptions options) => (new Animation3dAPI(ClientSessions.Transport(ClientConfiguration), ClientSessions.Transport(ClientConfiguration), ClientConfiguration)).AnimationFrameAt(new Model.Object3dTimeRequest(BindModel<Model.Object3d>(this.RawValue), options.Time));

    /// <summary>
    /// Return the 3d animation's active frame texture path at a time.
    /// </summary>
    /// <param name="Time">The sample time in milliseconds.</param>
    /// <returns>Return the 3d animation's active frame texture path at a time.</returns>
    public Model.OptionalStringResult AnimationFrameTexturePathAt(double Time) =>
        this.AnimationFrameTexturePathAt(new Object3dTimeOptions { Time = Time });

    /// <summary>
    /// Return the 3d animation's active frame texture path at a time.
    /// </summary>
    /// <param name="options">An active-state query for a 3D object.</param>
    /// <returns>Return the 3d animation's active frame texture path at a time.</returns>
    public Model.OptionalStringResult AnimationFrameTexturePathAt(Object3dTimeOptions options) => (new Animation3dAPI(ClientSessions.Transport(ClientConfiguration), ClientSessions.Transport(ClientConfiguration), ClientConfiguration)).AnimationFrameTexturePathAt(new Model.Object3dTimeRequest(BindModel<Model.Object3d>(this.RawValue), options.Time));

    /// <summary>
    /// Configure the 3d animation sprite's state and return its information.
    /// </summary>
    /// <param name="options">Update a 3D animation sprite's state, flags and texture.</param>
    /// <returns>Configure the 3d animation sprite's state and return its information.</returns>
    public Model.Animation3dInfo Configure(Animation3dConfigureOptions options) => (new Animation3dAPI(ClientSessions.Transport(ClientConfiguration), ClientSessions.Transport(ClientConfiguration), ClientConfiguration)).Configure(new Model.Animation3dConfigureRequest(options.Additive, options.Color, options.CommandSplitThreshold, options.Dimensions, options.DofDisabled, options.DofLevel, options.Exclude, options.Layer, options.LodDisabled, options.LodLevel, options.Name, BindModel<Model.Object3d>(this.RawValue), options.Opacity, options.Orientation, options.Origin, options.Pivot, options.Position, options.Rotation, options.RotationX, options.RotationY, options.RotationZ, options.Scale, options.SortIndex, options.Sorter, options.TexturePath, options.ZDepth));

    /// <summary>
    /// Return the effective end time of the 3d animation sprite.
    /// </summary>
    /// <returns>Return the effective end time of the 3d animation sprite.</returns>
    public double EndTime() => (new Animation3dAPI(ClientSessions.Transport(ClientConfiguration), ClientSessions.Transport(ClientConfiguration), ClientConfiguration)).EndTime(new Model.Object3dRequest(BindModel<Model.Object3d>(this.RawValue))).Value;

    /// <summary>
    /// Return the 3d animation frame active at a time.
    /// </summary>
    /// <param name="Time">The sample time in milliseconds.</param>
    /// <returns>Return the 3d animation frame active at a time.</returns>
    public Model.IntResult FrameAt(double Time) =>
        this.FrameAt(new Object3dTimeOptions { Time = Time });

    /// <summary>
    /// Return the 3d animation frame active at a time.
    /// </summary>
    /// <param name="options">An active-state query for a 3D object.</param>
    /// <returns>Return the 3d animation frame active at a time.</returns>
    public Model.IntResult FrameAt(Object3dTimeOptions options) => (new Animation3dAPI(ClientSessions.Transport(ClientConfiguration), ClientSessions.Transport(ClientConfiguration), ClientConfiguration)).FrameAt(new Model.Object3dTimeRequest(BindModel<Model.Object3d>(this.RawValue), options.Time));

    /// <summary>
    /// Return the 3d animation sprite's identity, animation and frame information.
    /// </summary>
    /// <returns>Return the 3d animation sprite's identity, animation and frame information.</returns>
    public new Model.Animation3dInfo Info() => (new Animation3dAPI(ClientSessions.Transport(ClientConfiguration), ClientSessions.Transport(ClientConfiguration), ClientConfiguration)).Info(new Model.Object3dRequest(BindModel<Model.Object3d>(this.RawValue)));

    /// <summary>
    /// Return one 3d animation loop duration in milliseconds.
    /// </summary>
    /// <returns>Return one 3d animation loop duration in milliseconds.</returns>
    public double LoopDuration() => (new Animation3dAPI(ClientSessions.Transport(ClientConfiguration), ClientSessions.Transport(ClientConfiguration), ClientConfiguration)).LoopDuration(new Model.Object3dRequest(BindModel<Model.Object3d>(this.RawValue))).Value;

    /// <summary>
    /// Sample the 3d animation sprite's state at a time.
    /// </summary>
    /// <param name="Time">The sample time in milliseconds.</param>
    /// <returns>Sample the 3d animation sprite's state at a time.</returns>
    public new Model.Animation3dState StateAt(double Time) =>
        this.StateAt(new Object3dStateOptions { Time = Time });

    /// <summary>
    /// Sample the 3d animation sprite's state at a time.
    /// </summary>
    /// <param name="options">A request to sample a 3D node.</param>
    /// <returns>Sample the 3d animation sprite's state at a time.</returns>
    public new Model.Animation3dState StateAt(Object3dStateOptions options) => (new Animation3dAPI(ClientSessions.Transport(ClientConfiguration), ClientSessions.Transport(ClientConfiguration), ClientConfiguration)).StateAt(new Model.Object3dStateRequest(BindModel<Model.Node3d>(this.RawValue), options.Time));
}
