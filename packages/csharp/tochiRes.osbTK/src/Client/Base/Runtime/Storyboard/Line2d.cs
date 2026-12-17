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
    /// Configure the 2d line's state and geometry and return its information.
    /// </summary>
    /// <param name="options">Update a 2D line's state, flags and geometry.</param>
    /// <returns>Configure the 2d line's state and geometry and return its information.</returns>
    public Model.Line2dInfo Configure(Line2dConfigureOptions options) => (new Line2dAPI(ClientSessions.Transport(ClientConfiguration), ClientSessions.Transport(ClientConfiguration), ClientConfiguration)).Configure(new Model.Line2dConfigureRequest(options.Additive, options.Anchor, options.BitmapSize, options.Color, options.CommandSplitThreshold, options.DofDisabled, options.DofLevel, options.End, options.Exclude, options.FlipH, options.FlipV, options.Layer, options.LodDisabled, options.LodLevel, options.Name, BindModel<Model.Object2d>(this.RawValue), options.Opacity, options.Origin, options.Position, options.Rotation, options.Scale, options.Start, options.TexturePath, options.Thickness));

    /// <summary>
    /// Sample the 2d line's end point at a time.
    /// </summary>
    /// <param name="Time">The sample time in milliseconds.</param>
    /// <returns>Sample the 2d line's end point at a time.</returns>
    public Model.Vector2 EndAt(double Time) =>
        this.EndAt(new Object2dTimeOptions { Time = Time });

    /// <summary>
    /// Sample the 2d line's end point at a time.
    /// </summary>
    /// <param name="options">An active-state query for a 2D object.</param>
    /// <returns>Sample the 2d line's end point at a time.</returns>
    public Model.Vector2 EndAt(Object2dTimeOptions options) => (new Line2dAPI(ClientSessions.Transport(ClientConfiguration), ClientSessions.Transport(ClientConfiguration), ClientConfiguration)).EndAt(new Model.Object2dTimeRequest(BindModel<Model.Object2d>(this.RawValue), options.Time)).Value;

    /// <summary>
    /// Return the 2d line's identity, sprite, endpoint and thickness information.
    /// </summary>
    /// <returns>Return the 2d line's identity, sprite, endpoint and thickness information.</returns>
    public new Model.Line2dInfo Info() => (new Line2dAPI(ClientSessions.Transport(ClientConfiguration), ClientSessions.Transport(ClientConfiguration), ClientConfiguration)).Info(new Model.Object2dRequest(BindModel<Model.Object2d>(this.RawValue)));

    /// <summary>
    /// Sample the 2d line's start point at a time.
    /// </summary>
    /// <param name="Time">The sample time in milliseconds.</param>
    /// <returns>Sample the 2d line's start point at a time.</returns>
    public Model.Vector2 StartAt(double Time) =>
        this.StartAt(new Object2dTimeOptions { Time = Time });

    /// <summary>
    /// Sample the 2d line's start point at a time.
    /// </summary>
    /// <param name="options">An active-state query for a 2D object.</param>
    /// <returns>Sample the 2d line's start point at a time.</returns>
    public Model.Vector2 StartAt(Object2dTimeOptions options) => (new Line2dAPI(ClientSessions.Transport(ClientConfiguration), ClientSessions.Transport(ClientConfiguration), ClientConfiguration)).StartAt(new Model.Object2dTimeRequest(BindModel<Model.Object2d>(this.RawValue), options.Time)).Value;

    /// <summary>
    /// Sample the 2d line's full sprite and line state at a time.
    /// </summary>
    /// <param name="Time">The sample time in milliseconds.</param>
    /// <returns>Sample the 2d line's full sprite and line state at a time.</returns>
    public new Model.Line2dState StateAt(double Time) =>
        this.StateAt(new Object2dStateOptions { Time = Time });

    /// <summary>
    /// Sample the 2d line's full sprite and line state at a time.
    /// </summary>
    /// <param name="options">A request to sample a 2D node.</param>
    /// <returns>Sample the 2d line's full sprite and line state at a time.</returns>
    public new Model.Line2dState StateAt(Object2dStateOptions options) => (new Line2dAPI(ClientSessions.Transport(ClientConfiguration), ClientSessions.Transport(ClientConfiguration), ClientConfiguration)).StateAt(new Model.Object2dStateRequest(BindModel<Model.Node2d>(this.RawValue), options.Time));

    /// <summary>
    /// Sample the 2d line's thickness at a time.
    /// </summary>
    /// <param name="Time">The sample time in milliseconds.</param>
    /// <returns>Sample the 2d line's thickness at a time.</returns>
    public double ThicknessAt(double Time) =>
        this.ThicknessAt(new Object2dTimeOptions { Time = Time });

    /// <summary>
    /// Sample the 2d line's thickness at a time.
    /// </summary>
    /// <param name="options">An active-state query for a 2D object.</param>
    /// <returns>Sample the 2d line's thickness at a time.</returns>
    public double ThicknessAt(Object2dTimeOptions options) => (new Line2dAPI(ClientSessions.Transport(ClientConfiguration), ClientSessions.Transport(ClientConfiguration), ClientConfiguration)).ThicknessAt(new Model.Object2dTimeRequest(BindModel<Model.Object2d>(this.RawValue), options.Time)).Value;
}
