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
    /// Set the 3d mesh's static configuration (name, layer, export flags, texture and geometry) and return its information. Animated state (position, scale, rotation, opacity, color, flips, additive) is not configurable here: use the command operations.
    /// </summary>
    /// <param name="options">Set a 3D mesh's static configuration and geometry.</param>
    /// <returns>Set the 3d mesh's static configuration (name, layer, export flags, texture and geometry) and return its information. Animated state (position, scale, rotation, opacity, color, flips, additive) is not configurable here: use the command operations.</returns>
    public Model.Mesh3dInfo Configure(Mesh3dConfigureOptions options) => (new Mesh3dAPI(ClientSessions.Transport(ClientConfiguration), ClientSessions.Transport(ClientConfiguration), ClientConfiguration)).Configure(new Model.Mesh3dConfigureRequest(activeSpans: options.ActiveSpans, bitmapSize: options.BitmapSize, commandSplitThreshold: options.CommandSplitThreshold, dofDisabled: options.DofDisabled, dofLevel: options.DofLevel, dofSprites: options.DofSprites, effects: options.Effects, exclude: options.Exclude, faces: options.Faces, layer: options.Layer, lodDisabled: options.LodDisabled, lodLevel: options.LodLevel, lodSprites: options.LodSprites, materials: options.Materials, name: options.Name, varObject: BindModel<Model.Object3d>(this.RawValue), origin: options.Origin, pivot: options.Pivot, points: options.Points, sortIndex: options.SortIndex, sorter: options.Sorter, texturePath: options.TexturePath, vertices: options.Vertices, zDepth: options.ZDepth));

    /// <summary>
    /// Return the 3d mesh's faces at a time.
    /// </summary>
    /// <param name="time">The sample time in milliseconds.</param>
    /// <returns>Return the 3d mesh's faces at a time.</returns>
    public Model.MeshFacesResult FacesAt(double time) =>
        this.FacesAt(new Object3dTimeOptions { Time = time });

    /// <summary>
    /// Return the 3d mesh's faces at a time.
    /// </summary>
    /// <param name="options">An active-state query for a 3D object.</param>
    /// <returns>Return the 3d mesh's faces at a time.</returns>
    public Model.MeshFacesResult FacesAt(Object3dTimeOptions options) => (new Mesh3dAPI(ClientSessions.Transport(ClientConfiguration), ClientSessions.Transport(ClientConfiguration), ClientConfiguration)).FacesAt(new Model.Object3dTimeRequest(varObject: BindModel<Model.Object3d>(this.RawValue), time: options.Time));

    /// <summary>
    /// Return the 3d mesh's identity, transform and geometry information.
    /// </summary>
    /// <returns>Return the 3d mesh's identity, transform and geometry information.</returns>
    public new Model.Mesh3dInfo Info() => (new Mesh3dAPI(ClientSessions.Transport(ClientConfiguration), ClientSessions.Transport(ClientConfiguration), ClientConfiguration)).Info(new Model.Object3dRequest(varObject: BindModel<Model.Object3d>(this.RawValue)));

    /// <summary>
    /// Return the 3d mesh's material map at a time.
    /// </summary>
    /// <param name="time">The sample time in milliseconds.</param>
    /// <returns>Return the 3d mesh's material map at a time.</returns>
    public Model.MeshMaterialsResult MaterialsAt(double time) =>
        this.MaterialsAt(new Object3dTimeOptions { Time = time });

    /// <summary>
    /// Return the 3d mesh's material map at a time.
    /// </summary>
    /// <param name="options">An active-state query for a 3D object.</param>
    /// <returns>Return the 3d mesh's material map at a time.</returns>
    public Model.MeshMaterialsResult MaterialsAt(Object3dTimeOptions options) => (new Mesh3dAPI(ClientSessions.Transport(ClientConfiguration), ClientSessions.Transport(ClientConfiguration), ClientConfiguration)).MaterialsAt(new Model.Object3dTimeRequest(varObject: BindModel<Model.Object3d>(this.RawValue), time: options.Time));

    /// <summary>
    /// Sample the 3d mesh's points at a time.
    /// </summary>
    /// <param name="time">The sample time in milliseconds.</param>
    /// <returns>Sample the 3d mesh's points at a time.</returns>
    public Model.PointListResult PointsAt(double time) =>
        this.PointsAt(new Object3dTimeOptions { Time = time });

    /// <summary>
    /// Sample the 3d mesh's points at a time.
    /// </summary>
    /// <param name="options">An active-state query for a 3D object.</param>
    /// <returns>Sample the 3d mesh's points at a time.</returns>
    public Model.PointListResult PointsAt(Object3dTimeOptions options) => (new Mesh3dAPI(ClientSessions.Transport(ClientConfiguration), ClientSessions.Transport(ClientConfiguration), ClientConfiguration)).PointsAt(new Model.Object3dTimeRequest(varObject: BindModel<Model.Object3d>(this.RawValue), time: options.Time));

    /// <summary>
    /// Flip the rotation of a 3d mesh state.
    /// </summary>
    /// <param name="state">The state to update.</param>
    /// <returns>Flip the rotation of a 3d mesh state.</returns>
    public Model.Object3dState RotationFlip(Model.Object3dState state) =>
        this.RotationFlip(new Mesh3dRotationFlipOptions { State = state });

    /// <summary>
    /// Flip the rotation of a 3d mesh state.
    /// </summary>
    /// <param name="state">The state to update.</param>
    /// <param name="options">The remaining options; the positional values above take precedence.</param>
    /// <returns>Flip the rotation of a 3d mesh state.</returns>
    public Model.Object3dState RotationFlip(Model.Object3dState state, Mesh3dRotationFlipOptions options)
    {
        options.State = state;
        return this.RotationFlip(options);
    }

    /// <summary>
    /// Flip the rotation of a 3d mesh state.
    /// </summary>
    /// <param name="options">A request to reflect a 3D mesh state across its local axes.</param>
    /// <returns>Flip the rotation of a 3d mesh state.</returns>
    public Model.Object3dState RotationFlip(Mesh3dRotationFlipOptions options) => (new Mesh3dAPI(ClientSessions.Transport(ClientConfiguration), ClientSessions.Transport(ClientConfiguration), ClientConfiguration)).RotationFlip(new Model.Mesh3dRotationFlipRequest(flip: options.Flip, state: options.State));

    /// <summary>
    /// Sample the 3d mesh's full sprite and mesh state at a time.
    /// </summary>
    /// <param name="time">The sample time in milliseconds.</param>
    /// <returns>Sample the 3d mesh's full sprite and mesh state at a time.</returns>
    public new Model.Mesh3dState StateAt(double time) =>
        this.StateAt(new Object3dStateOptions { Time = time });

    /// <summary>
    /// Sample the 3d mesh's full sprite and mesh state at a time.
    /// </summary>
    /// <param name="options">A request to sample a 3D node.</param>
    /// <returns>Sample the 3d mesh's full sprite and mesh state at a time.</returns>
    public new Model.Mesh3dState StateAt(Object3dStateOptions options) => (new Mesh3dAPI(ClientSessions.Transport(ClientConfiguration), ClientSessions.Transport(ClientConfiguration), ClientConfiguration)).StateAt(new Model.Object3dStateRequest(node: BindModel<Model.Node3d>(this.RawValue), time: options.Time));

    /// <summary>
    /// Sample the 3d mesh's vertices at a time.
    /// </summary>
    /// <param name="time">The sample time in milliseconds.</param>
    /// <returns>Sample the 3d mesh's vertices at a time.</returns>
    public List<Model.Vector3> VerticesAt(double time) =>
        this.VerticesAt(new Object3dTimeOptions { Time = time });

    /// <summary>
    /// Sample the 3d mesh's vertices at a time.
    /// </summary>
    /// <param name="options">An active-state query for a 3D object.</param>
    /// <returns>Sample the 3d mesh's vertices at a time.</returns>
    public List<Model.Vector3> VerticesAt(Object3dTimeOptions options) => (new Mesh3dAPI(ClientSessions.Transport(ClientConfiguration), ClientSessions.Transport(ClientConfiguration), ClientConfiguration)).VerticesAt(new Model.Object3dTimeRequest(varObject: BindModel<Model.Object3d>(this.RawValue), time: options.Time)).Value;
}
