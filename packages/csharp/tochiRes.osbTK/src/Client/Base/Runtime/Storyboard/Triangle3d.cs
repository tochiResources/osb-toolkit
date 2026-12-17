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
    /// Configure the 3d triangle's state and geometry and return its information.
    /// </summary>
    /// <param name="options">Update a 3D triangle's state, flags and geometry.</param>
    /// <returns>Configure the 3d triangle's state and geometry and return its information.</returns>
    public Model.Triangle3dInfo Configure(Triangle3dConfigureOptions options) => (new Triangle3dAPI(ClientSessions.Transport(ClientConfiguration), ClientSessions.Transport(ClientConfiguration), ClientConfiguration)).Configure(new Model.Triangle3dConfigureRequest(options.Additive, options.BitmapSize, options.Color, options.CommandSplitThreshold, options.Dimensions, options.DofDisabled, options.DofLevel, options.Exclude, options.Layer, options.LodDisabled, options.LodLevel, options.Name, BindModel<Model.Object3d>(this.RawValue), options.Opacity, options.Orientation, options.Origin, options.Pivot, options.Points, options.Position, options.Rotation, options.RotationX, options.RotationY, options.RotationZ, options.Scale, options.SortIndex, options.Sorter, options.TexturePath, options.ZDepth));

    /// <summary>
    /// Return the 3d triangle's identity, sprite, points and bitmap-size information.
    /// </summary>
    /// <returns>Return the 3d triangle's identity, sprite, points and bitmap-size information.</returns>
    public new Model.Triangle3dInfo Info() => (new Triangle3dAPI(ClientSessions.Transport(ClientConfiguration), ClientSessions.Transport(ClientConfiguration), ClientConfiguration)).Info(new Model.Object3dRequest(BindModel<Model.Object3d>(this.RawValue)));

    /// <summary>
    /// Sample the 3d triangle's points at a time.
    /// </summary>
    /// <param name="Time">The sample time in milliseconds.</param>
    /// <returns>Sample the 3d triangle's points at a time.</returns>
    public Model.PointListResult PointsAt(double Time) =>
        this.PointsAt(new Object3dTimeOptions { Time = Time });

    /// <summary>
    /// Sample the 3d triangle's points at a time.
    /// </summary>
    /// <param name="options">An active-state query for a 3D object.</param>
    /// <returns>Sample the 3d triangle's points at a time.</returns>
    public Model.PointListResult PointsAt(Object3dTimeOptions options) => (new Triangle3dAPI(ClientSessions.Transport(ClientConfiguration), ClientSessions.Transport(ClientConfiguration), ClientConfiguration)).PointsAt(new Model.Object3dTimeRequest(BindModel<Model.Object3d>(this.RawValue), options.Time));

    /// <summary>
    /// Sample the 3d triangle's full sprite and triangle state at a time.
    /// </summary>
    /// <param name="Time">The sample time in milliseconds.</param>
    /// <returns>Sample the 3d triangle's full sprite and triangle state at a time.</returns>
    public new Model.Triangle3dState StateAt(double Time) =>
        this.StateAt(new Object3dStateOptions { Time = Time });

    /// <summary>
    /// Sample the 3d triangle's full sprite and triangle state at a time.
    /// </summary>
    /// <param name="options">A request to sample a 3D node.</param>
    /// <returns>Sample the 3d triangle's full sprite and triangle state at a time.</returns>
    public new Model.Triangle3dState StateAt(Object3dStateOptions options) => (new Triangle3dAPI(ClientSessions.Transport(ClientConfiguration), ClientSessions.Transport(ClientConfiguration), ClientConfiguration)).StateAt(new Model.Object3dStateRequest(BindModel<Model.Node3d>(this.RawValue), options.Time));
}
