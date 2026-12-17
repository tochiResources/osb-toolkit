#nullable disable
#pragma warning disable CS0108, CS0109, CS0114
using System;
using tochiRes.osbTK.Api;
using tochiRes.osbTK.Client;
using tochiRes.osbTK.Model;
using Model = tochiRes.osbTK.Model;


namespace tochiRes.osbTK.Client.Base.Runtime;

/// <summary>
/// The abstract OsbClient `Camera3d` base client.
/// </summary>
public abstract class Camera3d : Node3d
{
    private readonly Camera3dAPI api;

    /// <summary>
    /// Creates a new abstract `Camera3d` base client.
    /// </summary>
    protected Camera3d(Configuration configuration, Camera3dAPI api, object value = null) : base(configuration, null, value)
    {
        ClientConfiguration = configuration;
        this.api = api;
        RawValue = value ?? new Model.Camera3d();
    }

    /// <summary>
    /// Linearize a normalized device depth value through the camera's clip planes.
    /// </summary>
    /// <param name="Camera">The sampled camera state.</param>
    /// <param name="Z">The normalized device depth.</param>
    /// <returns>The linearized depth</returns>
    public double LinearizeZ(Model.Camera3dState Camera, double Z) =>
        this.LinearizeZ(new Camera3dLinearizeZOptions { Camera = Camera, Z = Z });

    /// <summary>
    /// Linearize a normalized device depth value through the camera's clip planes.
    /// </summary>
    /// <param name="options">Linearize a normalized device depth value through the camera's clip planes.</param>
    /// <returns>The linearized depth</returns>
    public double LinearizeZ(Camera3dLinearizeZOptions options) => (new Camera3dAPI(ClientSessions.Transport(ClientConfiguration), ClientSessions.Transport(ClientConfiguration), ClientConfiguration)).LinearizeZ(new Model.Camera3dLinearizeZRequest(options.Camera, options.Z)).Value;

    /// <summary>
    /// Sample a 3D camera's projection and view state at a time.
    /// </summary>
    /// <param name="Time">The sample time in milliseconds.</param>
    /// <returns>The sampled 3D camera</returns>
    public Model.Camera3dState StateAt(double Time) =>
        this.StateAt(new Camera3dStateOptions { Time = Time });

    /// <summary>
    /// Sample a 3D camera's projection and view state at a time.
    /// </summary>
    /// <param name="options">A request to sample a 3D camera.</param>
    /// <returns>The sampled 3D camera</returns>
    public Model.Camera3dState StateAt(Camera3dStateOptions options) => (new Camera3dAPI(ClientSessions.Transport(ClientConfiguration), ClientSessions.Transport(ClientConfiguration), ClientConfiguration)).StateAt(new Model.Camera3dStateRequest(BindModel<Model.Camera3d>(this.RawValue), options.Time));

    /// <summary>
    /// Project a 3D point through the camera into screen-space x, y, depth and w.
    /// </summary>
    /// <param name="Camera">The sampled camera state.</param>
    /// <param name="Point">The world-space point to project.</param>
    /// <param name="Transform">The world-view-projection transform.</param>
    /// <returns>The projected screen-space point `(x, y, depth, w)`</returns>
    public Model.Vector4 ToScreenSpace(Model.Camera3dState Camera, Model.Vector3 Point, Model.Matrix4 Transform) =>
        this.ToScreenSpace(new Camera3dToScreenSpaceOptions { Camera = Camera, Point = Point, Transform = Transform });

    /// <summary>
    /// Project a 3D point through the camera into screen-space x, y, depth and w.
    /// </summary>
    /// <param name="options">Project a 3D point through the camera into screen-space x, y, depth and w.</param>
    /// <returns>The projected screen-space point `(x, y, depth, w)`</returns>
    public Model.Vector4 ToScreenSpace(Camera3dToScreenSpaceOptions options) => (new Camera3dAPI(ClientSessions.Transport(ClientConfiguration), ClientSessions.Transport(ClientConfiguration), ClientConfiguration)).ToScreenSpace(new Model.Camera3dToScreenSpaceRequest(options.Camera, options.Point, options.Transform));

    /// <summary>
    /// Sample the 3d camera's anchor at a time.
    /// </summary>
    /// <param name="Time">The sample time in milliseconds.</param>
    /// <returns>Sample the 3d camera's anchor at a time.</returns>
    public Model.Vector3 AnchorAt(double Time) =>
        this.AnchorAt(new Camera3dTimeOptions { Time = Time });

    /// <summary>
    /// Sample the 3d camera's anchor at a time.
    /// </summary>
    /// <param name="options">A 3D camera time request.</param>
    /// <returns>Sample the 3d camera's anchor at a time.</returns>
    public Model.Vector3 AnchorAt(Camera3dTimeOptions options) => (new Camera3dAPI(ClientSessions.Transport(ClientConfiguration), ClientSessions.Transport(ClientConfiguration), ClientConfiguration)).AnchorAt(new Model.Camera3dTimeRequest(BindModel<Model.Camera3d>(this.RawValue), options.Time)).Value;

    /// <summary>
    /// Sample the 3d camera's color at a time.
    /// </summary>
    /// <param name="Time">The sample time in milliseconds.</param>
    /// <returns>Sample the 3d camera's color at a time.</returns>
    public Model.Color4 ColorAt(double Time) =>
        this.ColorAt(new Camera3dTimeOptions { Time = Time });

    /// <summary>
    /// Sample the 3d camera's color at a time.
    /// </summary>
    /// <param name="options">A 3D camera time request.</param>
    /// <returns>Sample the 3d camera's color at a time.</returns>
    public Model.Color4 ColorAt(Camera3dTimeOptions options) => (new Camera3dAPI(ClientSessions.Transport(ClientConfiguration), ClientSessions.Transport(ClientConfiguration), ClientConfiguration)).ColorAt(new Model.Camera3dTimeRequest(BindModel<Model.Camera3d>(this.RawValue), options.Time)).Value;

    /// <summary>
    /// Configure the 3d camera's state and return its information.
    /// </summary>
    /// <param name="options">Update a 3D camera node's state and flags.</param>
    /// <returns>Configure the 3d camera's state and return its information.</returns>
    public Model.Camera3dInfo Configure(Camera3dConfigureOptions options) => (new Camera3dAPI(ClientSessions.Transport(ClientConfiguration), ClientSessions.Transport(ClientConfiguration), ClientConfiguration)).Configure(new Model.Camera3dConfigureRequest(options.CommandSplitThreshold, options.Dimensions, options.DofDisabled, options.DofLevel, options.Exclude, options.Layer, options.LodDisabled, options.LodLevel, options.Name, BindModel<Model.Object3d>(this.RawValue), options.Opacity, options.Orientation, options.Origin, options.Pivot, options.Position, options.Rotation, options.RotationX, options.RotationY, options.RotationZ, options.Scale, options.SortIndex, options.Sorter, options.TexturePath, options.ZDepth));

    /// <summary>
    /// Sample depth-of-field opacity and blur for a 3d camera distance.
    /// </summary>
    /// <param name="Distance">The distance in world units.</param>
    /// <returns>Sample depth-of-field opacity and blur for a 3d camera distance.</returns>
    public Model.WorldDofResult DofAt(double Distance) =>
        this.DofAt(new Camera3dDistanceOptions { Distance = Distance });

    /// <summary>
    /// Sample depth-of-field opacity and blur for a 3d camera distance.
    /// </summary>
    /// <param name="options">A 3D camera distance query for DOF/LOD sampling.</param>
    /// <returns>Sample depth-of-field opacity and blur for a 3d camera distance.</returns>
    public Model.WorldDofResult DofAt(Camera3dDistanceOptions options) => (new Camera3dAPI(ClientSessions.Transport(ClientConfiguration), ClientSessions.Transport(ClientConfiguration), ClientConfiguration)).DofAt(new Model.Camera3dDistanceRequest(BindModel<Model.Camera3d>(this.RawValue), options.Distance));

    /// <summary>
    /// Return the 3d camera's identity, transform and projection information.
    /// </summary>
    /// <returns>Return the 3d camera's identity, transform and projection information.</returns>
    public Model.Camera3dInfo Info() => (new Camera3dAPI(ClientSessions.Transport(ClientConfiguration), ClientSessions.Transport(ClientConfiguration), ClientConfiguration)).Info(new Model.Camera3dRequest(BindModel<Model.Camera3d>(this.RawValue)));

    /// <summary>
    /// Select the 3d camera LOD level for a distance.
    /// </summary>
    /// <param name="Distance">The distance in world units.</param>
    /// <returns>Select the 3d camera LOD level for a distance.</returns>
    public Model.LodSampleResult LodAt(double Distance) =>
        this.LodAt(new Camera3dDistanceOptions { Distance = Distance });

    /// <summary>
    /// Select the 3d camera LOD level for a distance.
    /// </summary>
    /// <param name="options">A 3D camera distance query for DOF/LOD sampling.</param>
    /// <returns>Select the 3d camera LOD level for a distance.</returns>
    public Model.LodSampleResult LodAt(Camera3dDistanceOptions options) => (new Camera3dAPI(ClientSessions.Transport(ClientConfiguration), ClientSessions.Transport(ClientConfiguration), ClientConfiguration)).LodAt(new Model.Camera3dDistanceRequest(BindModel<Model.Camera3d>(this.RawValue), options.Distance));

    /// <summary>
    /// Sample the 3d camera's opacity at a time.
    /// </summary>
    /// <param name="Time">The sample time in milliseconds.</param>
    /// <returns>Sample the 3d camera's opacity at a time.</returns>
    public double OpacityAt(double Time) =>
        this.OpacityAt(new Camera3dTimeOptions { Time = Time });

    /// <summary>
    /// Sample the 3d camera's opacity at a time.
    /// </summary>
    /// <param name="options">A 3D camera time request.</param>
    /// <returns>Sample the 3d camera's opacity at a time.</returns>
    public double OpacityAt(Camera3dTimeOptions options) => (new Camera3dAPI(ClientSessions.Transport(ClientConfiguration), ClientSessions.Transport(ClientConfiguration), ClientConfiguration)).OpacityAt(new Model.Camera3dTimeRequest(BindModel<Model.Camera3d>(this.RawValue), options.Time)).Value;

    /// <summary>
    /// Sample the 3d camera's position at a time.
    /// </summary>
    /// <param name="Time">The sample time in milliseconds.</param>
    /// <returns>Sample the 3d camera's position at a time.</returns>
    public Model.Vector3 PositionAt(double Time) =>
        this.PositionAt(new Camera3dTimeOptions { Time = Time });

    /// <summary>
    /// Sample the 3d camera's position at a time.
    /// </summary>
    /// <param name="options">A 3D camera time request.</param>
    /// <returns>Sample the 3d camera's position at a time.</returns>
    public Model.Vector3 PositionAt(Camera3dTimeOptions options) => (new Camera3dAPI(ClientSessions.Transport(ClientConfiguration), ClientSessions.Transport(ClientConfiguration), ClientConfiguration)).PositionAt(new Model.Camera3dTimeRequest(BindModel<Model.Camera3d>(this.RawValue), options.Time)).Value;

    /// <summary>
    /// Sample the 3d camera's rotation at a time.
    /// </summary>
    /// <param name="Time">The sample time in milliseconds.</param>
    /// <returns>Sample the 3d camera's rotation at a time.</returns>
    public Model.Vector3 RotationAt(double Time) =>
        this.RotationAt(new Camera3dTimeOptions { Time = Time });

    /// <summary>
    /// Sample the 3d camera's rotation at a time.
    /// </summary>
    /// <param name="options">A 3D camera time request.</param>
    /// <returns>Sample the 3d camera's rotation at a time.</returns>
    public Model.Vector3 RotationAt(Camera3dTimeOptions options) => (new Camera3dAPI(ClientSessions.Transport(ClientConfiguration), ClientSessions.Transport(ClientConfiguration), ClientConfiguration)).RotationAt(new Model.Camera3dTimeRequest(BindModel<Model.Camera3d>(this.RawValue), options.Time)).Value;

    /// <summary>
    /// Sample the 3d camera's world position at a time.
    /// </summary>
    /// <param name="Time">The sample time in milliseconds.</param>
    /// <returns>Sample the 3d camera's world position at a time.</returns>
    public Model.Vector3 WorldPositionAt(double Time) =>
        this.WorldPositionAt(new Camera3dTimeOptions { Time = Time });

    /// <summary>
    /// Sample the 3d camera's world position at a time.
    /// </summary>
    /// <param name="options">A 3D camera time request.</param>
    /// <returns>Sample the 3d camera's world position at a time.</returns>
    public Model.Vector3 WorldPositionAt(Camera3dTimeOptions options) => (new Camera3dAPI(ClientSessions.Transport(ClientConfiguration), ClientSessions.Transport(ClientConfiguration), ClientConfiguration)).WorldPositionAt(new Model.Camera3dTimeRequest(BindModel<Model.Camera3d>(this.RawValue), options.Time)).Value;

    /// <summary>
    /// Sample the 3d camera's world rotation at a time.
    /// </summary>
    /// <param name="Time">The sample time in milliseconds.</param>
    /// <returns>Sample the 3d camera's world rotation at a time.</returns>
    public Model.Vector3 WorldRotationAt(double Time) =>
        this.WorldRotationAt(new Camera3dTimeOptions { Time = Time });

    /// <summary>
    /// Sample the 3d camera's world rotation at a time.
    /// </summary>
    /// <param name="options">A 3D camera time request.</param>
    /// <returns>Sample the 3d camera's world rotation at a time.</returns>
    public Model.Vector3 WorldRotationAt(Camera3dTimeOptions options) => (new Camera3dAPI(ClientSessions.Transport(ClientConfiguration), ClientSessions.Transport(ClientConfiguration), ClientConfiguration)).WorldRotationAt(new Model.Camera3dTimeRequest(BindModel<Model.Camera3d>(this.RawValue), options.Time)).Value;

    /// <summary>
    /// Sample the 3d camera's depth at a time.
    /// </summary>
    /// <param name="Time">The sample time in milliseconds.</param>
    /// <returns>Sample the 3d camera's depth at a time.</returns>
    public double ZDepthAt(double Time) =>
        this.ZDepthAt(new Camera3dTimeOptions { Time = Time });

    /// <summary>
    /// Sample the 3d camera's depth at a time.
    /// </summary>
    /// <param name="options">A 3D camera time request.</param>
    /// <returns>Sample the 3d camera's depth at a time.</returns>
    public double ZDepthAt(Camera3dTimeOptions options) => (new Camera3dAPI(ClientSessions.Transport(ClientConfiguration), ClientSessions.Transport(ClientConfiguration), ClientConfiguration)).ZDepthAt(new Model.Camera3dTimeRequest(BindModel<Model.Camera3d>(this.RawValue), options.Time)).Value;
}
