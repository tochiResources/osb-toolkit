#nullable disable
#pragma warning disable CS0108, CS0109, CS0114
using System;
using tochiRes.osbTK.Api;
using tochiRes.osbTK.Client;
using tochiRes.osbTK.Model;
using Model = tochiRes.osbTK.Model;


namespace tochiRes.osbTK.Client.Base.Runtime;

/// <summary>
/// The abstract OsbClient `Triangle2d` base client.
/// </summary>
public abstract class Triangle2d : Sprite2d
{
    private readonly Triangle2dAPI api;

    /// <summary>
    /// Creates a new abstract `Triangle2d` base client.
    /// </summary>
    protected Triangle2d(Configuration configuration, Triangle2dAPI api, object value = null) : base(configuration, null, value)
    {
        ClientConfiguration = configuration;
        this.api = api;
        RawValue = value ?? new Model.Object2d();
    }

    /// <summary>
    /// Set the 2d triangle's static configuration (name, layer, export flags, texture and geometry) and return its information. Animated state (position, scale, rotation, opacity, color, flips, additive) is not configurable here: use the command operations.
    /// </summary>
    /// <param name="options">Set a 2D triangle's static configuration and geometry.</param>
    /// <returns>Set the 2d triangle's static configuration (name, layer, export flags, texture and geometry) and return its information. Animated state (position, scale, rotation, opacity, color, flips, additive) is not configurable here: use the command operations.</returns>
    public Model.Triangle2dInfo Configure(Triangle2dConfigureOptions options) => (new Triangle2dAPI(ClientSessions.Transport(ClientConfiguration), ClientSessions.Transport(ClientConfiguration), ClientConfiguration)).Configure(new Model.Triangle2dConfigureRequest(activeSpans: options.ActiveSpans, bitmapSize: options.BitmapSize, commandSplitThreshold: options.CommandSplitThreshold, dofDisabled: options.DofDisabled, dofLevel: options.DofLevel, dofSprites: options.DofSprites, effects: options.Effects, exclude: options.Exclude, layer: options.Layer, lodDisabled: options.LodDisabled, lodLevel: options.LodLevel, lodSprites: options.LodSprites, name: options.Name, varObject: BindModel<Model.Object2d>(this.RawValue), origin: options.Origin, points: options.Points, texturePath: options.TexturePath));

    /// <summary>
    /// Return the 2d triangle's identity, sprite, points and bitmap-size information.
    /// </summary>
    /// <returns>Return the 2d triangle's identity, sprite, points and bitmap-size information.</returns>
    public new Model.Triangle2dInfo Info() => (new Triangle2dAPI(ClientSessions.Transport(ClientConfiguration), ClientSessions.Transport(ClientConfiguration), ClientConfiguration)).Info(new Model.Object2dRequest(varObject: BindModel<Model.Object2d>(this.RawValue)));

    /// <summary>
    /// Sample the 2d triangle's points at a time.
    /// </summary>
    /// <param name="time">The sample time in milliseconds.</param>
    /// <returns>Sample the 2d triangle's points at a time.</returns>
    public Model.PointListResult PointsAt(double time) =>
        this.PointsAt(new Object2dTimeOptions { Time = time });

    /// <summary>
    /// Sample the 2d triangle's points at a time.
    /// </summary>
    /// <param name="options">An active-state query for a 2D object.</param>
    /// <returns>Sample the 2d triangle's points at a time.</returns>
    public Model.PointListResult PointsAt(Object2dTimeOptions options) => (new Triangle2dAPI(ClientSessions.Transport(ClientConfiguration), ClientSessions.Transport(ClientConfiguration), ClientConfiguration)).PointsAt(new Model.Object2dTimeRequest(varObject: BindModel<Model.Object2d>(this.RawValue), time: options.Time));

    /// <summary>
    /// Sample the 2d triangle's full sprite and triangle state at a time.
    /// </summary>
    /// <param name="time">The sample time in milliseconds.</param>
    /// <returns>Sample the 2d triangle's full sprite and triangle state at a time.</returns>
    public new Model.Triangle2dState StateAt(double time) =>
        this.StateAt(new Object2dStateOptions { Time = time });

    /// <summary>
    /// Sample the 2d triangle's full sprite and triangle state at a time.
    /// </summary>
    /// <param name="options">A request to sample a 2D node.</param>
    /// <returns>Sample the 2d triangle's full sprite and triangle state at a time.</returns>
    public new Model.Triangle2dState StateAt(Object2dStateOptions options) => (new Triangle2dAPI(ClientSessions.Transport(ClientConfiguration), ClientSessions.Transport(ClientConfiguration), ClientConfiguration)).StateAt(new Model.Object2dStateRequest(node: BindModel<Model.Node2d>(this.RawValue), time: options.Time));
}
