#nullable disable
#pragma warning disable CS0108, CS0109, CS0114
using System;
using tochiRes.osbTK.Api;
using tochiRes.osbTK.Client;
using tochiRes.osbTK.Model;
using Model = tochiRes.osbTK.Model;


namespace tochiRes.osbTK.Client.Base.Runtime;

/// <summary>
/// The abstract OsbClient `Mesh3d` base client.
/// </summary>
public abstract class Mesh3d : Sprite3d
{
    private readonly Mesh3dAPI api;

    /// <summary>
    /// Creates a new abstract `Mesh3d` base client.
    /// </summary>
    protected Mesh3d(Configuration configuration, Mesh3dAPI api, object value = null) : base(configuration, null, value)
    {
        ClientConfiguration = configuration;
        this.api = api;
        RawValue = value ?? new Model.Node3d();
    }

    /// <summary>
    /// Configure the 3d mesh's state and geometry and return its information.
    /// </summary>
    /// <param name="options">Update a 3D mesh's state, flags and geometry.</param>
    /// <returns>Configure the 3d mesh's state and geometry and return its information.</returns>
    public Model.Mesh3dInfo Configure(Mesh3dConfigureOptions options) => (new Mesh3dAPI(ClientSessions.Transport(ClientConfiguration), ClientSessions.Transport(ClientConfiguration), ClientConfiguration)).Configure(new Model.Mesh3dConfigureRequest(options.Additive, options.BitmapSize, options.Color, options.CommandSplitThreshold, options.Dimensions, options.DofDisabled, options.DofLevel, options.Exclude, options.Faces, options.Layer, options.LodDisabled, options.LodLevel, options.Materials, options.Name, BindModel<Model.Object3d>(this.RawValue), options.Opacity, options.Orientation, options.Origin, options.Pivot, options.Points, options.Position, options.Rotation, options.RotationX, options.RotationY, options.RotationZ, options.Scale, options.SortIndex, options.Sorter, options.TexturePath, options.Vertices, options.ZDepth));

    /// <summary>
    /// Return the 3d mesh's faces at a time.
    /// </summary>
    /// <param name="Time">The sample time in milliseconds.</param>
    /// <returns>Return the 3d mesh's faces at a time.</returns>
    public Model.MeshFacesResult FacesAt(double Time) =>
        this.FacesAt(new Object3dTimeOptions { Time = Time });

    /// <summary>
    /// Return the 3d mesh's faces at a time.
    /// </summary>
    /// <param name="options">An active-state query for a 3D object.</param>
    /// <returns>Return the 3d mesh's faces at a time.</returns>
    public Model.MeshFacesResult FacesAt(Object3dTimeOptions options) => (new Mesh3dAPI(ClientSessions.Transport(ClientConfiguration), ClientSessions.Transport(ClientConfiguration), ClientConfiguration)).FacesAt(new Model.Object3dTimeRequest(BindModel<Model.Object3d>(this.RawValue), options.Time));

    /// <summary>
    /// Return the 3d mesh's identity, transform and geometry information.
    /// </summary>
    /// <returns>Return the 3d mesh's identity, transform and geometry information.</returns>
    public new Model.Mesh3dInfo Info() => (new Mesh3dAPI(ClientSessions.Transport(ClientConfiguration), ClientSessions.Transport(ClientConfiguration), ClientConfiguration)).Info(new Model.Object3dRequest(BindModel<Model.Object3d>(this.RawValue)));

    /// <summary>
    /// Return the 3d mesh's material map at a time.
    /// </summary>
    /// <param name="Time">The sample time in milliseconds.</param>
    /// <returns>Return the 3d mesh's material map at a time.</returns>
    public Model.MeshMaterialsResult MaterialsAt(double Time) =>
        this.MaterialsAt(new Object3dTimeOptions { Time = Time });

    /// <summary>
    /// Return the 3d mesh's material map at a time.
    /// </summary>
    /// <param name="options">An active-state query for a 3D object.</param>
    /// <returns>Return the 3d mesh's material map at a time.</returns>
    public Model.MeshMaterialsResult MaterialsAt(Object3dTimeOptions options) => (new Mesh3dAPI(ClientSessions.Transport(ClientConfiguration), ClientSessions.Transport(ClientConfiguration), ClientConfiguration)).MaterialsAt(new Model.Object3dTimeRequest(BindModel<Model.Object3d>(this.RawValue), options.Time));

    /// <summary>
    /// Sample the 3d mesh's points at a time.
    /// </summary>
    /// <param name="Time">The sample time in milliseconds.</param>
    /// <returns>Sample the 3d mesh's points at a time.</returns>
    public Model.PointListResult PointsAt(double Time) =>
        this.PointsAt(new Object3dTimeOptions { Time = Time });

    /// <summary>
    /// Sample the 3d mesh's points at a time.
    /// </summary>
    /// <param name="options">An active-state query for a 3D object.</param>
    /// <returns>Sample the 3d mesh's points at a time.</returns>
    public Model.PointListResult PointsAt(Object3dTimeOptions options) => (new Mesh3dAPI(ClientSessions.Transport(ClientConfiguration), ClientSessions.Transport(ClientConfiguration), ClientConfiguration)).PointsAt(new Model.Object3dTimeRequest(BindModel<Model.Object3d>(this.RawValue), options.Time));

    /// <summary>
    /// Flip the rotation of a 3d mesh state.
    /// </summary>
    /// <param name="State">The state to update.</param>
    /// <returns>Flip the rotation of a 3d mesh state.</returns>
    public Model.Object3dState RotationFlip(Model.Object3dState State) =>
        this.RotationFlip(new Mesh3dRotationFlipOptions { State = State });

    /// <summary>
    /// Flip the rotation of a 3d mesh state.
    /// </summary>
    /// <param name="State">The state to update.</param>
    /// <param name="Flip">Whether to negate the rotation.</param>
    /// <returns>Flip the rotation of a 3d mesh state.</returns>
    public Model.Object3dState RotationFlip(Model.Object3dState State, bool? Flip) =>
        this.RotationFlip(new Mesh3dRotationFlipOptions { State = State, Flip = Flip });

    /// <summary>
    /// Flip the rotation of a 3d mesh state.
    /// </summary>
    /// <param name="options">A request to reflect a 3D mesh state across its local axes.</param>
    /// <returns>Flip the rotation of a 3d mesh state.</returns>
    public Model.Object3dState RotationFlip(Mesh3dRotationFlipOptions options) => (new Mesh3dAPI(ClientSessions.Transport(ClientConfiguration), ClientSessions.Transport(ClientConfiguration), ClientConfiguration)).RotationFlip(new Model.Mesh3dRotationFlipRequest(options.Flip, options.State));

    /// <summary>
    /// Sample the 3d mesh's full sprite and mesh state at a time.
    /// </summary>
    /// <param name="Time">The sample time in milliseconds.</param>
    /// <returns>Sample the 3d mesh's full sprite and mesh state at a time.</returns>
    public new Model.Mesh3dState StateAt(double Time) =>
        this.StateAt(new Object3dStateOptions { Time = Time });

    /// <summary>
    /// Sample the 3d mesh's full sprite and mesh state at a time.
    /// </summary>
    /// <param name="options">A request to sample a 3D node.</param>
    /// <returns>Sample the 3d mesh's full sprite and mesh state at a time.</returns>
    public new Model.Mesh3dState StateAt(Object3dStateOptions options) => (new Mesh3dAPI(ClientSessions.Transport(ClientConfiguration), ClientSessions.Transport(ClientConfiguration), ClientConfiguration)).StateAt(new Model.Object3dStateRequest(BindModel<Model.Node3d>(this.RawValue), options.Time));

    /// <summary>
    /// Sample the 3d mesh's vertices at a time.
    /// </summary>
    /// <param name="Time">The sample time in milliseconds.</param>
    /// <returns>Sample the 3d mesh's vertices at a time.</returns>
    public List<Model.Vector3> VerticesAt(double Time) =>
        this.VerticesAt(new Object3dTimeOptions { Time = Time });

    /// <summary>
    /// Sample the 3d mesh's vertices at a time.
    /// </summary>
    /// <param name="options">An active-state query for a 3D object.</param>
    /// <returns>Sample the 3d mesh's vertices at a time.</returns>
    public List<Model.Vector3> VerticesAt(Object3dTimeOptions options) => (new Mesh3dAPI(ClientSessions.Transport(ClientConfiguration), ClientSessions.Transport(ClientConfiguration), ClientConfiguration)).VerticesAt(new Model.Object3dTimeRequest(BindModel<Model.Object3d>(this.RawValue), options.Time)).Value;
}
