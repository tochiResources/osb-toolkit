#nullable disable
#pragma warning disable CS0108, CS0109, CS0114
using System;
using tochiRes.osbTK.Api;
using tochiRes.osbTK.Client;
using tochiRes.osbTK.Model;
using Model = tochiRes.osbTK.Model;


namespace tochiRes.osbTK.Client.Base.Runtime;

/// <summary>
/// The abstract OsbClient `Triangle3d` base client.
/// </summary>
public abstract class Triangle3d : Sprite3d
{
    private readonly Triangle3dAPI api;

    /// <summary>
    /// Creates a new abstract `Triangle3d` base client.
    /// </summary>
    protected Triangle3d(Configuration configuration, Triangle3dAPI api, object value = null) : base(configuration, null, value)
    {
        ClientConfiguration = configuration;
        this.api = api;
        RawValue = value ?? new Model.Node3d();
    }

    /// <summary>
    /// Set the 3d triangle's static configuration (name, layer, export flags, texture and geometry) and return its information. Animated state (position, scale, rotation, opacity, color, flips, additive) is not configurable here: use the command operations.
    /// </summary>
    /// <param name="options">Set a 3D triangle's static configuration and geometry.</param>
    /// <returns>Set the 3d triangle's static configuration (name, layer, export flags, texture and geometry) and return its information. Animated state (position, scale, rotation, opacity, color, flips, additive) is not configurable here: use the command operations.</returns>
    public Model.Triangle3dInfo Configure(Triangle3dConfigureOptions options) => (new Triangle3dAPI(ClientSessions.Transport(ClientConfiguration), ClientSessions.Transport(ClientConfiguration), ClientConfiguration)).Configure(new Model.Triangle3dConfigureRequest(activeSpans: options.ActiveSpans, bitmapSize: options.BitmapSize, commandSplitThreshold: options.CommandSplitThreshold, dofDisabled: options.DofDisabled, dofLevel: options.DofLevel, dofSprites: options.DofSprites, effects: options.Effects, exclude: options.Exclude, layer: options.Layer, lodDisabled: options.LodDisabled, lodLevel: options.LodLevel, lodSprites: options.LodSprites, name: options.Name, varObject: BindModel<Model.Object3d>(this.RawValue), origin: options.Origin, pivot: options.Pivot, points: options.Points, sortIndex: options.SortIndex, sorter: options.Sorter, texturePath: options.TexturePath, zDepth: options.ZDepth));

    /// <summary>
    /// Return the 3d triangle's identity, sprite, points and bitmap-size information.
    /// </summary>
    /// <returns>Return the 3d triangle's identity, sprite, points and bitmap-size information.</returns>
    public new Model.Triangle3dInfo Info() => (new Triangle3dAPI(ClientSessions.Transport(ClientConfiguration), ClientSessions.Transport(ClientConfiguration), ClientConfiguration)).Info(new Model.Object3dRequest(varObject: BindModel<Model.Object3d>(this.RawValue)));

    /// <summary>
    /// Sample the 3d triangle's points at a time.
    /// </summary>
    /// <param name="time">The sample time in milliseconds.</param>
    /// <returns>Sample the 3d triangle's points at a time.</returns>
    public Model.PointListResult PointsAt(double time) =>
        this.PointsAt(new Object3dTimeOptions { Time = time });

    /// <summary>
    /// Sample the 3d triangle's points at a time.
    /// </summary>
    /// <param name="options">An active-state query for a 3D object.</param>
    /// <returns>Sample the 3d triangle's points at a time.</returns>
    public Model.PointListResult PointsAt(Object3dTimeOptions options) => (new Triangle3dAPI(ClientSessions.Transport(ClientConfiguration), ClientSessions.Transport(ClientConfiguration), ClientConfiguration)).PointsAt(new Model.Object3dTimeRequest(varObject: BindModel<Model.Object3d>(this.RawValue), time: options.Time));

    /// <summary>
    /// Sample the 3d triangle's full sprite and triangle state at a time.
    /// </summary>
    /// <param name="time">The sample time in milliseconds.</param>
    /// <returns>Sample the 3d triangle's full sprite and triangle state at a time.</returns>
    public new Model.Triangle3dState StateAt(double time) =>
        this.StateAt(new Object3dStateOptions { Time = time });

    /// <summary>
    /// Sample the 3d triangle's full sprite and triangle state at a time.
    /// </summary>
    /// <param name="options">A request to sample a 3D node.</param>
    /// <returns>Sample the 3d triangle's full sprite and triangle state at a time.</returns>
    public new Model.Triangle3dState StateAt(Object3dStateOptions options) => (new Triangle3dAPI(ClientSessions.Transport(ClientConfiguration), ClientSessions.Transport(ClientConfiguration), ClientConfiguration)).StateAt(new Model.Object3dStateRequest(node: BindModel<Model.Node3d>(this.RawValue), time: options.Time));
}
