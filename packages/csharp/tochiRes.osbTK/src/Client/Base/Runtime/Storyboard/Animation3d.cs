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
    /// <param name="time">The sample time in milliseconds.</param>
    /// <returns>Return the 3d animation's active frame index at a time.</returns>
    public Model.IntResult AnimationFrameAt(double time) =>
        this.AnimationFrameAt(new Object3dTimeOptions { Time = time });

    /// <summary>
    /// Return the 3d animation's active frame index at a time.
    /// </summary>
    /// <param name="options">An active-state query for a 3D object.</param>
    /// <returns>Return the 3d animation's active frame index at a time.</returns>
    public Model.IntResult AnimationFrameAt(Object3dTimeOptions options) => (new Animation3dAPI(ClientSessions.Transport(ClientConfiguration), ClientSessions.Transport(ClientConfiguration), ClientConfiguration)).AnimationFrameAt(new Model.Object3dTimeRequest(varObject: BindModel<Model.Object3d>(this.RawValue), time: options.Time));

    /// <summary>
    /// Return the 3d animation's active frame texture path at a time.
    /// </summary>
    /// <param name="time">The sample time in milliseconds.</param>
    /// <returns>Return the 3d animation's active frame texture path at a time.</returns>
    public Model.OptionalStringResult AnimationFrameTexturePathAt(double time) =>
        this.AnimationFrameTexturePathAt(new Object3dTimeOptions { Time = time });

    /// <summary>
    /// Return the 3d animation's active frame texture path at a time.
    /// </summary>
    /// <param name="options">An active-state query for a 3D object.</param>
    /// <returns>Return the 3d animation's active frame texture path at a time.</returns>
    public Model.OptionalStringResult AnimationFrameTexturePathAt(Object3dTimeOptions options) => (new Animation3dAPI(ClientSessions.Transport(ClientConfiguration), ClientSessions.Transport(ClientConfiguration), ClientConfiguration)).AnimationFrameTexturePathAt(new Model.Object3dTimeRequest(varObject: BindModel<Model.Object3d>(this.RawValue), time: options.Time));

    /// <summary>
    /// Set the 3d animation sprite's static configuration (name, layer, export flags, texture) and return its information. Animated state (position, scale, rotation, opacity, color, flips, additive) is not configurable here: use the command operations.
    /// </summary>
    /// <param name="options">Set a 3D animation's static configuration.</param>
    /// <returns>Set the 3d animation sprite's static configuration (name, layer, export flags, texture) and return its information. Animated state (position, scale, rotation, opacity, color, flips, additive) is not configurable here: use the command operations.</returns>
    public Model.Animation3dInfo Configure(Animation3dConfigureOptions options) => (new Animation3dAPI(ClientSessions.Transport(ClientConfiguration), ClientSessions.Transport(ClientConfiguration), ClientConfiguration)).Configure(new Model.Animation3dConfigureRequest(activeSpans: options.ActiveSpans, commandSplitThreshold: options.CommandSplitThreshold, dofDisabled: options.DofDisabled, dofLevel: options.DofLevel, dofSprites: options.DofSprites, effects: options.Effects, exclude: options.Exclude, layer: options.Layer, lodDisabled: options.LodDisabled, lodLevel: options.LodLevel, lodSprites: options.LodSprites, name: options.Name, varObject: BindModel<Model.Object3d>(this.RawValue), origin: options.Origin, pivot: options.Pivot, sortIndex: options.SortIndex, sorter: options.Sorter, texturePath: options.TexturePath, zDepth: options.ZDepth));

    /// <summary>
    /// Return the effective end time of the 3d animation sprite.
    /// </summary>
    /// <returns>Return the effective end time of the 3d animation sprite.</returns>
    public double EndTime() => (new Animation3dAPI(ClientSessions.Transport(ClientConfiguration), ClientSessions.Transport(ClientConfiguration), ClientConfiguration)).EndTime(new Model.Object3dRequest(varObject: BindModel<Model.Object3d>(this.RawValue))).Value;

    /// <summary>
    /// Return the 3d animation frame active at a time.
    /// </summary>
    /// <param name="time">The sample time in milliseconds.</param>
    /// <returns>Return the 3d animation frame active at a time.</returns>
    public Model.IntResult FrameAt(double time) =>
        this.FrameAt(new Object3dTimeOptions { Time = time });

    /// <summary>
    /// Return the 3d animation frame active at a time.
    /// </summary>
    /// <param name="options">An active-state query for a 3D object.</param>
    /// <returns>Return the 3d animation frame active at a time.</returns>
    public Model.IntResult FrameAt(Object3dTimeOptions options) => (new Animation3dAPI(ClientSessions.Transport(ClientConfiguration), ClientSessions.Transport(ClientConfiguration), ClientConfiguration)).FrameAt(new Model.Object3dTimeRequest(varObject: BindModel<Model.Object3d>(this.RawValue), time: options.Time));

    /// <summary>
    /// Return the 3d animation sprite's identity, animation and frame information.
    /// </summary>
    /// <returns>Return the 3d animation sprite's identity, animation and frame information.</returns>
    public new Model.Animation3dInfo Info() => (new Animation3dAPI(ClientSessions.Transport(ClientConfiguration), ClientSessions.Transport(ClientConfiguration), ClientConfiguration)).Info(new Model.Object3dRequest(varObject: BindModel<Model.Object3d>(this.RawValue)));

    /// <summary>
    /// Return one 3d animation loop duration in milliseconds.
    /// </summary>
    /// <returns>Return one 3d animation loop duration in milliseconds.</returns>
    public double LoopDuration() => (new Animation3dAPI(ClientSessions.Transport(ClientConfiguration), ClientSessions.Transport(ClientConfiguration), ClientConfiguration)).LoopDuration(new Model.Object3dRequest(varObject: BindModel<Model.Object3d>(this.RawValue))).Value;

    /// <summary>
    /// Sample the 3d animation sprite's state at a time.
    /// </summary>
    /// <param name="time">The sample time in milliseconds.</param>
    /// <returns>Sample the 3d animation sprite's state at a time.</returns>
    public new Model.Animation3dState StateAt(double time) =>
        this.StateAt(new Object3dStateOptions { Time = time });

    /// <summary>
    /// Sample the 3d animation sprite's state at a time.
    /// </summary>
    /// <param name="options">A request to sample a 3D node.</param>
    /// <returns>Sample the 3d animation sprite's state at a time.</returns>
    public new Model.Animation3dState StateAt(Object3dStateOptions options) => (new Animation3dAPI(ClientSessions.Transport(ClientConfiguration), ClientSessions.Transport(ClientConfiguration), ClientConfiguration)).StateAt(new Model.Object3dStateRequest(node: BindModel<Model.Node3d>(this.RawValue), time: options.Time));
}
