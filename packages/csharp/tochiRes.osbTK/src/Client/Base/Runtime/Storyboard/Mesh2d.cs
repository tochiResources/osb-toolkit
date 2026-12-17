#nullable disable
#pragma warning disable CS0108, CS0109, CS0114
using System;
using tochiRes.osbTK.Api;
using tochiRes.osbTK.Client;
using tochiRes.osbTK.Model;
using Model = tochiRes.osbTK.Model;


namespace tochiRes.osbTK.Client.Base.Runtime;

/// <summary>
/// The abstract OsbClient `Mesh2d` base client.
/// </summary>
public abstract class Mesh2d : Sprite2d
{
    private readonly Mesh2dAPI api;

    /// <summary>
    /// Creates a new abstract `Mesh2d` base client.
    /// </summary>
    protected Mesh2d(Configuration configuration, Mesh2dAPI api, object value = null) : base(configuration, null, value)
    {
        ClientConfiguration = configuration;
        this.api = api;
        RawValue = value ?? new Model.Object2d();
    }

    /// <summary>
    /// Configure the 2d mesh's state and geometry and return its information.
    /// </summary>
    /// <param name="options">Update a 2D mesh's state, flags and geometry.</param>
    /// <returns>Configure the 2d mesh's state and geometry and return its information.</returns>
    public Model.Mesh2dInfo Configure(Mesh2dConfigureOptions options) => (new Mesh2dAPI(ClientSessions.Transport(ClientConfiguration), ClientSessions.Transport(ClientConfiguration), ClientConfiguration)).Configure(new Model.Mesh2dConfigureRequest(options.Additive, options.Anchor, options.BitmapSize, options.Color, options.CommandSplitThreshold, options.DofDisabled, options.DofLevel, options.Exclude, options.Faces, options.FlipH, options.FlipV, options.Layer, options.LodDisabled, options.LodLevel, options.Materials, options.Name, BindModel<Model.Object2d>(this.RawValue), options.Opacity, options.Origin, options.Points, options.Position, options.Rotation, options.Scale, options.TexturePath, options.Vertices));

    /// <summary>
    /// Return the 2d mesh's faces at a time.
    /// </summary>
    /// <param name="Time">The sample time in milliseconds.</param>
    /// <returns>Return the 2d mesh's faces at a time.</returns>
    public Model.MeshFacesResult FacesAt(double Time) =>
        this.FacesAt(new Object2dTimeOptions { Time = Time });

    /// <summary>
    /// Return the 2d mesh's faces at a time.
    /// </summary>
    /// <param name="options">An active-state query for a 2D object.</param>
    /// <returns>Return the 2d mesh's faces at a time.</returns>
    public Model.MeshFacesResult FacesAt(Object2dTimeOptions options) => (new Mesh2dAPI(ClientSessions.Transport(ClientConfiguration), ClientSessions.Transport(ClientConfiguration), ClientConfiguration)).FacesAt(new Model.Object2dTimeRequest(BindModel<Model.Object2d>(this.RawValue), options.Time));

    /// <summary>
    /// Return the 2d mesh's identity, transform and geometry information.
    /// </summary>
    /// <returns>Return the 2d mesh's identity, transform and geometry information.</returns>
    public new Model.Mesh2dInfo Info() => (new Mesh2dAPI(ClientSessions.Transport(ClientConfiguration), ClientSessions.Transport(ClientConfiguration), ClientConfiguration)).Info(new Model.Object2dRequest(BindModel<Model.Object2d>(this.RawValue)));

    /// <summary>
    /// Return the 2d mesh's material map at a time.
    /// </summary>
    /// <param name="Time">The sample time in milliseconds.</param>
    /// <returns>Return the 2d mesh's material map at a time.</returns>
    public Model.MeshMaterialsResult MaterialsAt(double Time) =>
        this.MaterialsAt(new Object2dTimeOptions { Time = Time });

    /// <summary>
    /// Return the 2d mesh's material map at a time.
    /// </summary>
    /// <param name="options">An active-state query for a 2D object.</param>
    /// <returns>Return the 2d mesh's material map at a time.</returns>
    public Model.MeshMaterialsResult MaterialsAt(Object2dTimeOptions options) => (new Mesh2dAPI(ClientSessions.Transport(ClientConfiguration), ClientSessions.Transport(ClientConfiguration), ClientConfiguration)).MaterialsAt(new Model.Object2dTimeRequest(BindModel<Model.Object2d>(this.RawValue), options.Time));

    /// <summary>
    /// Sample the 2d mesh's points at a time.
    /// </summary>
    /// <param name="Time">The sample time in milliseconds.</param>
    /// <returns>Sample the 2d mesh's points at a time.</returns>
    public Model.PointListResult PointsAt(double Time) =>
        this.PointsAt(new Object2dTimeOptions { Time = Time });

    /// <summary>
    /// Sample the 2d mesh's points at a time.
    /// </summary>
    /// <param name="options">An active-state query for a 2D object.</param>
    /// <returns>Sample the 2d mesh's points at a time.</returns>
    public Model.PointListResult PointsAt(Object2dTimeOptions options) => (new Mesh2dAPI(ClientSessions.Transport(ClientConfiguration), ClientSessions.Transport(ClientConfiguration), ClientConfiguration)).PointsAt(new Model.Object2dTimeRequest(BindModel<Model.Object2d>(this.RawValue), options.Time));

    /// <summary>
    /// Flip the rotation of a 2d mesh state.
    /// </summary>
    /// <param name="State">The state to update.</param>
    /// <returns>Flip the rotation of a 2d mesh state.</returns>
    public Model.Object2dState RotationFlip(Model.Object2dState State) =>
        this.RotationFlip(new Mesh2dRotationFlipOptions { State = State });

    /// <summary>
    /// Flip the rotation of a 2d mesh state.
    /// </summary>
    /// <param name="State">The state to update.</param>
    /// <param name="Flip">Whether to negate the rotation.</param>
    /// <returns>Flip the rotation of a 2d mesh state.</returns>
    public Model.Object2dState RotationFlip(Model.Object2dState State, bool? Flip) =>
        this.RotationFlip(new Mesh2dRotationFlipOptions { State = State, Flip = Flip });

    /// <summary>
    /// Flip the rotation of a 2d mesh state.
    /// </summary>
    /// <param name="options">A request to reflect a 2D mesh state across its local axes.</param>
    /// <returns>Flip the rotation of a 2d mesh state.</returns>
    public Model.Object2dState RotationFlip(Mesh2dRotationFlipOptions options) => (new Mesh2dAPI(ClientSessions.Transport(ClientConfiguration), ClientSessions.Transport(ClientConfiguration), ClientConfiguration)).RotationFlip(new Model.Mesh2dRotationFlipRequest(options.Flip, options.State));

    /// <summary>
    /// Sample the 2d mesh's full sprite and mesh state at a time.
    /// </summary>
    /// <param name="Time">The sample time in milliseconds.</param>
    /// <returns>Sample the 2d mesh's full sprite and mesh state at a time.</returns>
    public new Model.Mesh2dState StateAt(double Time) =>
        this.StateAt(new Object2dStateOptions { Time = Time });

    /// <summary>
    /// Sample the 2d mesh's full sprite and mesh state at a time.
    /// </summary>
    /// <param name="options">A request to sample a 2D node.</param>
    /// <returns>Sample the 2d mesh's full sprite and mesh state at a time.</returns>
    public new Model.Mesh2dState StateAt(Object2dStateOptions options) => (new Mesh2dAPI(ClientSessions.Transport(ClientConfiguration), ClientSessions.Transport(ClientConfiguration), ClientConfiguration)).StateAt(new Model.Object2dStateRequest(BindModel<Model.Node2d>(this.RawValue), options.Time));

    /// <summary>
    /// Sample the 2d mesh's vertices at a time.
    /// </summary>
    /// <param name="Time">The sample time in milliseconds.</param>
    /// <returns>Sample the 2d mesh's vertices at a time.</returns>
    public Model.PointListResult VerticesAt(double Time) =>
        this.VerticesAt(new Object2dTimeOptions { Time = Time });

    /// <summary>
    /// Sample the 2d mesh's vertices at a time.
    /// </summary>
    /// <param name="options">An active-state query for a 2D object.</param>
    /// <returns>Sample the 2d mesh's vertices at a time.</returns>
    public Model.PointListResult VerticesAt(Object2dTimeOptions options) => (new Mesh2dAPI(ClientSessions.Transport(ClientConfiguration), ClientSessions.Transport(ClientConfiguration), ClientConfiguration)).VerticesAt(new Model.Object2dTimeRequest(BindModel<Model.Object2d>(this.RawValue), options.Time));
}
