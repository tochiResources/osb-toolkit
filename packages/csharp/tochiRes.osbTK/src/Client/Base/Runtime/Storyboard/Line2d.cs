#nullable disable
#pragma warning disable CS0108, CS0109, CS0114
using System;
using tochiRes.osbTK.Api;
using tochiRes.osbTK.Client;
using tochiRes.osbTK.Model;
using Model = tochiRes.osbTK.Model;


namespace tochiRes.osbTK.Client.Base.Runtime;

/// <summary>
/// The abstract OsbClient `Line2d` base client.
/// </summary>
public abstract class Line2d : Sprite2d
{
    private readonly Line2dAPI api;

    /// <summary>
    /// Creates a new abstract `Line2d` base client.
    /// </summary>
    protected Line2d(Configuration configuration, Line2dAPI api, object value = null) : base(configuration, null, value)
    {
        ClientConfiguration = configuration;
        this.api = api;
        RawValue = value ?? new Model.Object2d();
    }

    /// <summary>
    /// Set the 2d line's static configuration (name, layer, export flags, texture and geometry) and return its information. Animated state (position, scale, rotation, opacity, color, flips, additive) is not configurable here: use the command operations.
    /// </summary>
    /// <param name="options">Set a 2D line's static configuration and geometry.</param>
    /// <returns>Set the 2d line's static configuration (name, layer, export flags, texture and geometry) and return its information. Animated state (position, scale, rotation, opacity, color, flips, additive) is not configurable here: use the command operations.</returns>
    public Model.Line2dInfo Configure(Line2dConfigureOptions options) => (new Line2dAPI(ClientSessions.Transport(ClientConfiguration), ClientSessions.Transport(ClientConfiguration), ClientConfiguration)).Configure(new Model.Line2dConfigureRequest(activeSpans: options.ActiveSpans, bitmapSize: options.BitmapSize, commandSplitThreshold: options.CommandSplitThreshold, dofDisabled: options.DofDisabled, dofLevel: options.DofLevel, dofSprites: options.DofSprites, effects: options.Effects, end: options.End, exclude: options.Exclude, layer: options.Layer, lodDisabled: options.LodDisabled, lodLevel: options.LodLevel, lodSprites: options.LodSprites, name: options.Name, varObject: BindModel<Model.Object2d>(this.RawValue), origin: options.Origin, start: options.Start, texturePath: options.TexturePath, thickness: options.Thickness));

    /// <summary>
    /// Sample the 2d line's end point at a time.
    /// </summary>
    /// <param name="time">The sample time in milliseconds.</param>
    /// <returns>Sample the 2d line's end point at a time.</returns>
    public Model.Vector2 EndAt(double time) =>
        this.EndAt(new Object2dTimeOptions { Time = time });

    /// <summary>
    /// Sample the 2d line's end point at a time.
    /// </summary>
    /// <param name="options">An active-state query for a 2D object.</param>
    /// <returns>Sample the 2d line's end point at a time.</returns>
    public Model.Vector2 EndAt(Object2dTimeOptions options) => (new Line2dAPI(ClientSessions.Transport(ClientConfiguration), ClientSessions.Transport(ClientConfiguration), ClientConfiguration)).EndAt(new Model.Object2dTimeRequest(varObject: BindModel<Model.Object2d>(this.RawValue), time: options.Time)).Value;

    /// <summary>
    /// Return the 2d line's identity, sprite, endpoint and thickness information.
    /// </summary>
    /// <returns>Return the 2d line's identity, sprite, endpoint and thickness information.</returns>
    public new Model.Line2dInfo Info() => (new Line2dAPI(ClientSessions.Transport(ClientConfiguration), ClientSessions.Transport(ClientConfiguration), ClientConfiguration)).Info(new Model.Object2dRequest(varObject: BindModel<Model.Object2d>(this.RawValue)));

    /// <summary>
    /// Sample the 2d line's start point at a time.
    /// </summary>
    /// <param name="time">The sample time in milliseconds.</param>
    /// <returns>Sample the 2d line's start point at a time.</returns>
    public Model.Vector2 StartAt(double time) =>
        this.StartAt(new Object2dTimeOptions { Time = time });

    /// <summary>
    /// Sample the 2d line's start point at a time.
    /// </summary>
    /// <param name="options">An active-state query for a 2D object.</param>
    /// <returns>Sample the 2d line's start point at a time.</returns>
    public Model.Vector2 StartAt(Object2dTimeOptions options) => (new Line2dAPI(ClientSessions.Transport(ClientConfiguration), ClientSessions.Transport(ClientConfiguration), ClientConfiguration)).StartAt(new Model.Object2dTimeRequest(varObject: BindModel<Model.Object2d>(this.RawValue), time: options.Time)).Value;

    /// <summary>
    /// Sample the 2d line's full sprite and line state at a time.
    /// </summary>
    /// <param name="time">The sample time in milliseconds.</param>
    /// <returns>Sample the 2d line's full sprite and line state at a time.</returns>
    public new Model.Line2dState StateAt(double time) =>
        this.StateAt(new Object2dStateOptions { Time = time });

    /// <summary>
    /// Sample the 2d line's full sprite and line state at a time.
    /// </summary>
    /// <param name="options">A request to sample a 2D node.</param>
    /// <returns>Sample the 2d line's full sprite and line state at a time.</returns>
    public new Model.Line2dState StateAt(Object2dStateOptions options) => (new Line2dAPI(ClientSessions.Transport(ClientConfiguration), ClientSessions.Transport(ClientConfiguration), ClientConfiguration)).StateAt(new Model.Object2dStateRequest(node: BindModel<Model.Node2d>(this.RawValue), time: options.Time));

    /// <summary>
    /// Sample the 2d line's thickness at a time.
    /// </summary>
    /// <param name="time">The sample time in milliseconds.</param>
    /// <returns>Sample the 2d line's thickness at a time.</returns>
    public double ThicknessAt(double time) =>
        this.ThicknessAt(new Object2dTimeOptions { Time = time });

    /// <summary>
    /// Sample the 2d line's thickness at a time.
    /// </summary>
    /// <param name="options">An active-state query for a 2D object.</param>
    /// <returns>Sample the 2d line's thickness at a time.</returns>
    public double ThicknessAt(Object2dTimeOptions options) => (new Line2dAPI(ClientSessions.Transport(ClientConfiguration), ClientSessions.Transport(ClientConfiguration), ClientConfiguration)).ThicknessAt(new Model.Object2dTimeRequest(varObject: BindModel<Model.Object2d>(this.RawValue), time: options.Time)).Value;
}
