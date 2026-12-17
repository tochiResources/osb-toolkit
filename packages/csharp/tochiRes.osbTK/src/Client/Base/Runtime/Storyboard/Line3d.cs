#nullable disable
#pragma warning disable CS0108, CS0109, CS0114
using System;
using tochiRes.osbTK.Api;
using tochiRes.osbTK.Client;
using tochiRes.osbTK.Model;
using Model = tochiRes.osbTK.Model;


namespace tochiRes.osbTK.Client.Base.Runtime;

/// <summary>
/// The abstract OsbClient `Line3d` base client.
/// </summary>
public abstract class Line3d : Sprite3d
{
    private readonly Line3dAPI api;

    /// <summary>
    /// Creates a new abstract `Line3d` base client.
    /// </summary>
    protected Line3d(Configuration configuration, Line3dAPI api, object value = null) : base(configuration, null, value)
    {
        ClientConfiguration = configuration;
        this.api = api;
        RawValue = value ?? new Model.Node3d();
    }

    /// <summary>
    /// Configure the 3d line's state and geometry and return its information.
    /// </summary>
    /// <param name="options">Update a 3D line's state, flags and geometry.</param>
    /// <returns>Configure the 3d line's state and geometry and return its information.</returns>
    public Model.Line3dInfo Configure(Line3dConfigureOptions options) => (new Line3dAPI(ClientSessions.Transport(ClientConfiguration), ClientSessions.Transport(ClientConfiguration), ClientConfiguration)).Configure(new Model.Line3dConfigureRequest(options.Additive, options.BitmapSize, options.CapOverlap, options.CapSprite, options.Color, options.CommandSplitThreshold, options.Dimensions, options.DofDisabled, options.DofLevel, options.EdgeOverlap, options.EdgeSprite, options.EnableEndCap, options.EnableStartCap, options.End, options.EndThickness, options.Exclude, options.Layer, options.LodDisabled, options.LodLevel, options.Name, BindModel<Model.Object3d>(this.RawValue), options.Opacity, options.Orientation, options.OrientedCaps, options.Origin, options.Pivot, options.Position, options.Rotation, options.RotationX, options.RotationY, options.RotationZ, options.Scale, options.SortIndex, options.Sorter, options.Start, options.StartThickness, options.TexturePath, options.Thickness, options.ZDepth));

    /// <summary>
    /// Sample the 3d line's end point at a time.
    /// </summary>
    /// <param name="Time">The sample time in milliseconds.</param>
    /// <returns>Sample the 3d line's end point at a time.</returns>
    public Model.Vector3 EndAt(double Time) =>
        this.EndAt(new Object3dTimeOptions { Time = Time });

    /// <summary>
    /// Sample the 3d line's end point at a time.
    /// </summary>
    /// <param name="options">An active-state query for a 3D object.</param>
    /// <returns>Sample the 3d line's end point at a time.</returns>
    public Model.Vector3 EndAt(Object3dTimeOptions options) => (new Line3dAPI(ClientSessions.Transport(ClientConfiguration), ClientSessions.Transport(ClientConfiguration), ClientConfiguration)).EndAt(new Model.Object3dTimeRequest(BindModel<Model.Object3d>(this.RawValue), options.Time)).Value;

    /// <summary>
    /// Return the 3d line's identity, sprite, endpoint and thickness information.
    /// </summary>
    /// <returns>Return the 3d line's identity, sprite, endpoint and thickness information.</returns>
    public new Model.Line3dInfo Info() => (new Line3dAPI(ClientSessions.Transport(ClientConfiguration), ClientSessions.Transport(ClientConfiguration), ClientConfiguration)).Info(new Model.Object3dRequest(BindModel<Model.Object3d>(this.RawValue)));

    /// <summary>
    /// Sample the 3d line's start point at a time.
    /// </summary>
    /// <param name="Time">The sample time in milliseconds.</param>
    /// <returns>Sample the 3d line's start point at a time.</returns>
    public Model.Vector3 StartAt(double Time) =>
        this.StartAt(new Object3dTimeOptions { Time = Time });

    /// <summary>
    /// Sample the 3d line's start point at a time.
    /// </summary>
    /// <param name="options">An active-state query for a 3D object.</param>
    /// <returns>Sample the 3d line's start point at a time.</returns>
    public Model.Vector3 StartAt(Object3dTimeOptions options) => (new Line3dAPI(ClientSessions.Transport(ClientConfiguration), ClientSessions.Transport(ClientConfiguration), ClientConfiguration)).StartAt(new Model.Object3dTimeRequest(BindModel<Model.Object3d>(this.RawValue), options.Time)).Value;

    /// <summary>
    /// Sample the 3d line's full sprite and line state at a time.
    /// </summary>
    /// <param name="Time">The sample time in milliseconds.</param>
    /// <returns>Sample the 3d line's full sprite and line state at a time.</returns>
    public new Model.Line3dState StateAt(double Time) =>
        this.StateAt(new Object3dStateOptions { Time = Time });

    /// <summary>
    /// Sample the 3d line's full sprite and line state at a time.
    /// </summary>
    /// <param name="options">A request to sample a 3D node.</param>
    /// <returns>Sample the 3d line's full sprite and line state at a time.</returns>
    public new Model.Line3dState StateAt(Object3dStateOptions options) => (new Line3dAPI(ClientSessions.Transport(ClientConfiguration), ClientSessions.Transport(ClientConfiguration), ClientConfiguration)).StateAt(new Model.Object3dStateRequest(BindModel<Model.Node3d>(this.RawValue), options.Time));

    /// <summary>
    /// Sample the 3d line's thickness at a time.
    /// </summary>
    /// <param name="Time">The sample time in milliseconds.</param>
    /// <returns>Sample the 3d line's thickness at a time.</returns>
    public double ThicknessAt(double Time) =>
        this.ThicknessAt(new Object3dTimeOptions { Time = Time });

    /// <summary>
    /// Sample the 3d line's thickness at a time.
    /// </summary>
    /// <param name="options">An active-state query for a 3D object.</param>
    /// <returns>Sample the 3d line's thickness at a time.</returns>
    public double ThicknessAt(Object3dTimeOptions options) => (new Line3dAPI(ClientSessions.Transport(ClientConfiguration), ClientSessions.Transport(ClientConfiguration), ClientConfiguration)).ThicknessAt(new Model.Object3dTimeRequest(BindModel<Model.Object3d>(this.RawValue), options.Time)).Value;
}
