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
    /// Set the 3d line's static configuration (name, layer, export flags, texture and geometry) and return its information. Animated state (position, scale, rotation, opacity, color, flips, additive) is not configurable here: use the command operations.
    /// </summary>
    /// <param name="options">Set a 3D line's static configuration and geometry.</param>
    /// <returns>Set the 3d line's static configuration (name, layer, export flags, texture and geometry) and return its information. Animated state (position, scale, rotation, opacity, color, flips, additive) is not configurable here: use the command operations.</returns>
    public Model.Line3dInfo Configure(Line3dConfigureOptions options) => (new Line3dAPI(ClientSessions.Transport(ClientConfiguration), ClientSessions.Transport(ClientConfiguration), ClientConfiguration)).Configure(new Model.Line3dConfigureRequest(activeSpans: options.ActiveSpans, bitmapSize: options.BitmapSize, capOverlap: options.CapOverlap, capSprite: options.CapSprite, commandSplitThreshold: options.CommandSplitThreshold, dofDisabled: options.DofDisabled, dofLevel: options.DofLevel, dofSprites: options.DofSprites, edgeOverlap: options.EdgeOverlap, edgeSprite: options.EdgeSprite, effects: options.Effects, enableEndCap: options.EnableEndCap, enableStartCap: options.EnableStartCap, end: options.End, endThickness: options.EndThickness, exclude: options.Exclude, layer: options.Layer, lodDisabled: options.LodDisabled, lodLevel: options.LodLevel, lodSprites: options.LodSprites, name: options.Name, varObject: BindModel<Model.Object3d>(this.RawValue), orientedCaps: options.OrientedCaps, origin: options.Origin, pivot: options.Pivot, sortIndex: options.SortIndex, sorter: options.Sorter, start: options.Start, startThickness: options.StartThickness, texturePath: options.TexturePath, thickness: options.Thickness, zDepth: options.ZDepth));

    /// <summary>
    /// Sample the 3d line's end point at a time.
    /// </summary>
    /// <param name="time">The sample time in milliseconds.</param>
    /// <returns>Sample the 3d line's end point at a time.</returns>
    public Model.Vector3 EndAt(double time) =>
        this.EndAt(new Object3dTimeOptions { Time = time });

    /// <summary>
    /// Sample the 3d line's end point at a time.
    /// </summary>
    /// <param name="options">An active-state query for a 3D object.</param>
    /// <returns>Sample the 3d line's end point at a time.</returns>
    public Model.Vector3 EndAt(Object3dTimeOptions options) => (new Line3dAPI(ClientSessions.Transport(ClientConfiguration), ClientSessions.Transport(ClientConfiguration), ClientConfiguration)).EndAt(new Model.Object3dTimeRequest(varObject: BindModel<Model.Object3d>(this.RawValue), time: options.Time)).Value;

    /// <summary>
    /// Return the 3d line's identity, sprite, endpoint and thickness information.
    /// </summary>
    /// <returns>Return the 3d line's identity, sprite, endpoint and thickness information.</returns>
    public new Model.Line3dInfo Info() => (new Line3dAPI(ClientSessions.Transport(ClientConfiguration), ClientSessions.Transport(ClientConfiguration), ClientConfiguration)).Info(new Model.Object3dRequest(varObject: BindModel<Model.Object3d>(this.RawValue)));

    /// <summary>
    /// Sample the 3d line's start point at a time.
    /// </summary>
    /// <param name="time">The sample time in milliseconds.</param>
    /// <returns>Sample the 3d line's start point at a time.</returns>
    public Model.Vector3 StartAt(double time) =>
        this.StartAt(new Object3dTimeOptions { Time = time });

    /// <summary>
    /// Sample the 3d line's start point at a time.
    /// </summary>
    /// <param name="options">An active-state query for a 3D object.</param>
    /// <returns>Sample the 3d line's start point at a time.</returns>
    public Model.Vector3 StartAt(Object3dTimeOptions options) => (new Line3dAPI(ClientSessions.Transport(ClientConfiguration), ClientSessions.Transport(ClientConfiguration), ClientConfiguration)).StartAt(new Model.Object3dTimeRequest(varObject: BindModel<Model.Object3d>(this.RawValue), time: options.Time)).Value;

    /// <summary>
    /// Sample the 3d line's full sprite and line state at a time.
    /// </summary>
    /// <param name="time">The sample time in milliseconds.</param>
    /// <returns>Sample the 3d line's full sprite and line state at a time.</returns>
    public new Model.Line3dState StateAt(double time) =>
        this.StateAt(new Object3dStateOptions { Time = time });

    /// <summary>
    /// Sample the 3d line's full sprite and line state at a time.
    /// </summary>
    /// <param name="options">A request to sample a 3D node.</param>
    /// <returns>Sample the 3d line's full sprite and line state at a time.</returns>
    public new Model.Line3dState StateAt(Object3dStateOptions options) => (new Line3dAPI(ClientSessions.Transport(ClientConfiguration), ClientSessions.Transport(ClientConfiguration), ClientConfiguration)).StateAt(new Model.Object3dStateRequest(node: BindModel<Model.Node3d>(this.RawValue), time: options.Time));

    /// <summary>
    /// Sample the 3d line's thickness at a time.
    /// </summary>
    /// <param name="time">The sample time in milliseconds.</param>
    /// <returns>Sample the 3d line's thickness at a time.</returns>
    public double ThicknessAt(double time) =>
        this.ThicknessAt(new Object3dTimeOptions { Time = time });

    /// <summary>
    /// Sample the 3d line's thickness at a time.
    /// </summary>
    /// <param name="options">An active-state query for a 3D object.</param>
    /// <returns>Sample the 3d line's thickness at a time.</returns>
    public double ThicknessAt(Object3dTimeOptions options) => (new Line3dAPI(ClientSessions.Transport(ClientConfiguration), ClientSessions.Transport(ClientConfiguration), ClientConfiguration)).ThicknessAt(new Model.Object3dTimeRequest(varObject: BindModel<Model.Object3d>(this.RawValue), time: options.Time)).Value;
}
