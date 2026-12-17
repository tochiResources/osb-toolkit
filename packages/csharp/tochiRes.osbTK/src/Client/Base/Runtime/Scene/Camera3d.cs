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
    /// <param name="options">Update a 3D object's initial state and flags.</param>
    /// <returns>Configure the 3d camera's state and return its information.</returns>
    public new Model.Camera3dInfo Configure(Object3dConfigureOptions options) => (new Camera3dAPI(ClientSessions.Transport(ClientConfiguration), ClientSessions.Transport(ClientConfiguration), ClientConfiguration)).Configure(new Model.Object3dConfigureRequest(options.Additive, options.BitmapSize, options.Color, options.CommandSplitThreshold, options.Dimensions, options.DofDisabled, options.DofLevel, options.End, options.Exclude, options.Faces, options.Layer, options.LodDisabled, options.LodLevel, options.Materials, options.Name, BindModel<Model.Object3d>(this.RawValue), options.Opacity, options.Orientation, options.Origin, options.Pivot, options.Points, options.Position, options.Rotation, options.RotationX, options.RotationY, options.RotationZ, options.Scale, options.Start, options.TexturePath, options.Thickness, options.Vertices, options.ZDepth));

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
    public double RotationAt(double Time) =>
        this.RotationAt(new Camera3dTimeOptions { Time = Time });

    /// <summary>
    /// Sample the 3d camera's rotation at a time.
    /// </summary>
    /// <param name="options">A 3D camera time request.</param>
    /// <returns>Sample the 3d camera's rotation at a time.</returns>
    public double RotationAt(Camera3dTimeOptions options) => (new Camera3dAPI(ClientSessions.Transport(ClientConfiguration), ClientSessions.Transport(ClientConfiguration), ClientConfiguration)).RotationAt(new Model.Camera3dTimeRequest(BindModel<Model.Camera3d>(this.RawValue), options.Time)).Value;

    /// <summary>
    /// Sample the 3d camera's X rotation at a time.
    /// </summary>
    /// <param name="Time">The sample time in milliseconds.</param>
    /// <returns>Sample the 3d camera's X rotation at a time.</returns>
    public double RotationXAt(double Time) =>
        this.RotationXAt(new Camera3dTimeOptions { Time = Time });

    /// <summary>
    /// Sample the 3d camera's X rotation at a time.
    /// </summary>
    /// <param name="options">A 3D camera time request.</param>
    /// <returns>Sample the 3d camera's X rotation at a time.</returns>
    public double RotationXAt(Camera3dTimeOptions options) => (new Camera3dAPI(ClientSessions.Transport(ClientConfiguration), ClientSessions.Transport(ClientConfiguration), ClientConfiguration)).RotationXAt(new Model.Camera3dTimeRequest(BindModel<Model.Camera3d>(this.RawValue), options.Time)).Value;

    /// <summary>
    /// Sample the 3d camera's Y rotation at a time.
    /// </summary>
    /// <param name="Time">The sample time in milliseconds.</param>
    /// <returns>Sample the 3d camera's Y rotation at a time.</returns>
    public double RotationYAt(double Time) =>
        this.RotationYAt(new Camera3dTimeOptions { Time = Time });

    /// <summary>
    /// Sample the 3d camera's Y rotation at a time.
    /// </summary>
    /// <param name="options">A 3D camera time request.</param>
    /// <returns>Sample the 3d camera's Y rotation at a time.</returns>
    public double RotationYAt(Camera3dTimeOptions options) => (new Camera3dAPI(ClientSessions.Transport(ClientConfiguration), ClientSessions.Transport(ClientConfiguration), ClientConfiguration)).RotationYAt(new Model.Camera3dTimeRequest(BindModel<Model.Camera3d>(this.RawValue), options.Time)).Value;

    /// <summary>
    /// Sample the 3d camera's Z rotation at a time.
    /// </summary>
    /// <param name="Time">The sample time in milliseconds.</param>
    /// <returns>Sample the 3d camera's Z rotation at a time.</returns>
    public double RotationZAt(double Time) =>
        this.RotationZAt(new Camera3dTimeOptions { Time = Time });

    /// <summary>
    /// Sample the 3d camera's Z rotation at a time.
    /// </summary>
    /// <param name="options">A 3D camera time request.</param>
    /// <returns>Sample the 3d camera's Z rotation at a time.</returns>
    public double RotationZAt(Camera3dTimeOptions options) => (new Camera3dAPI(ClientSessions.Transport(ClientConfiguration), ClientSessions.Transport(ClientConfiguration), ClientConfiguration)).RotationZAt(new Model.Camera3dTimeRequest(BindModel<Model.Camera3d>(this.RawValue), options.Time)).Value;

    /// <summary>
    /// Update the 3d camera's initial state and return its information.
    /// </summary>
    /// <returns>Update the 3d camera's initial state and return its information.</returns>
    public new Model.Camera3dInfo SetInitialState() =>
        this.SetInitialState(new Object3dConfigureOptions {  });

    /// <summary>
    /// Update the 3d camera's initial state and return its information.
    /// </summary>
    /// <param name="Additive">Whether the object starts additive.</param>
    /// <returns>Update the 3d camera's initial state and return its information.</returns>
    public new Model.Camera3dInfo SetInitialState(bool? Additive) =>
        this.SetInitialState(new Object3dConfigureOptions { Additive = Additive });

    /// <summary>
    /// Update the 3d camera's initial state and return its information.
    /// </summary>
    /// <param name="Additive">Whether the object starts additive.</param>
    /// <param name="BitmapSize">The texture size used for scale conversion.</param>
    /// <returns>Update the 3d camera's initial state and return its information.</returns>
    public new Model.Camera3dInfo SetInitialState(bool? Additive, List<double> BitmapSize) =>
        this.SetInitialState(new Object3dConfigureOptions { Additive = Additive, BitmapSize = BitmapSize });

    /// <summary>
    /// Update the 3d camera's initial state and return its information.
    /// </summary>
    /// <param name="Additive">Whether the object starts additive.</param>
    /// <param name="BitmapSize">The texture size used for scale conversion.</param>
    /// <param name="Color">The initial tint color.</param>
    /// <returns>Update the 3d camera's initial state and return its information.</returns>
    public new Model.Camera3dInfo SetInitialState(bool? Additive, List<double> BitmapSize, Model.Color4 Color) =>
        this.SetInitialState(new Object3dConfigureOptions { Additive = Additive, BitmapSize = BitmapSize, Color = Color });

    /// <summary>
    /// Update the 3d camera's initial state and return its information.
    /// </summary>
    /// <param name="Additive">Whether the object starts additive.</param>
    /// <param name="BitmapSize">The texture size used for scale conversion.</param>
    /// <param name="Color">The initial tint color.</param>
    /// <param name="CommandSplitThreshold">The command split threshold for `.osb` export.</param>
    /// <returns>Update the 3d camera's initial state and return its information.</returns>
    public new Model.Camera3dInfo SetInitialState(bool? Additive, List<double> BitmapSize, Model.Color4 Color, double? CommandSplitThreshold) =>
        this.SetInitialState(new Object3dConfigureOptions { Additive = Additive, BitmapSize = BitmapSize, Color = Color, CommandSplitThreshold = CommandSplitThreshold });

    /// <summary>
    /// Update the 3d camera's initial state and return its information.
    /// </summary>
    /// <param name="Additive">Whether the object starts additive.</param>
    /// <param name="BitmapSize">The texture size used for scale conversion.</param>
    /// <param name="Color">The initial tint color.</param>
    /// <param name="CommandSplitThreshold">The command split threshold for `.osb` export.</param>
    /// <param name="Dimensions">The object dimensions.</param>
    /// <returns>Update the 3d camera's initial state and return its information.</returns>
    public new Model.Camera3dInfo SetInitialState(bool? Additive, List<double> BitmapSize, Model.Color4 Color, double? CommandSplitThreshold, Model.Vector3 Dimensions) =>
        this.SetInitialState(new Object3dConfigureOptions { Additive = Additive, BitmapSize = BitmapSize, Color = Color, CommandSplitThreshold = CommandSplitThreshold, Dimensions = Dimensions });

    /// <summary>
    /// Update the 3d camera's initial state and return its information.
    /// </summary>
    /// <param name="Additive">Whether the object starts additive.</param>
    /// <param name="BitmapSize">The texture size used for scale conversion.</param>
    /// <param name="Color">The initial tint color.</param>
    /// <param name="CommandSplitThreshold">The command split threshold for `.osb` export.</param>
    /// <param name="Dimensions">The object dimensions.</param>
    /// <param name="DofDisabled">Whether depth-of-field processing is disabled.</param>
    /// <returns>Update the 3d camera's initial state and return its information.</returns>
    public new Model.Camera3dInfo SetInitialState(bool? Additive, List<double> BitmapSize, Model.Color4 Color, double? CommandSplitThreshold, Model.Vector3 Dimensions, bool? DofDisabled) =>
        this.SetInitialState(new Object3dConfigureOptions { Additive = Additive, BitmapSize = BitmapSize, Color = Color, CommandSplitThreshold = CommandSplitThreshold, Dimensions = Dimensions, DofDisabled = DofDisabled });

    /// <summary>
    /// Update the 3d camera's initial state and return its information.
    /// </summary>
    /// <param name="Additive">Whether the object starts additive.</param>
    /// <param name="BitmapSize">The texture size used for scale conversion.</param>
    /// <param name="Color">The initial tint color.</param>
    /// <param name="CommandSplitThreshold">The command split threshold for `.osb` export.</param>
    /// <param name="Dimensions">The object dimensions.</param>
    /// <param name="DofDisabled">Whether depth-of-field processing is disabled.</param>
    /// <param name="DofLevel">The active depth-of-field level.</param>
    /// <returns>Update the 3d camera's initial state and return its information.</returns>
    public new Model.Camera3dInfo SetInitialState(bool? Additive, List<double> BitmapSize, Model.Color4 Color, double? CommandSplitThreshold, Model.Vector3 Dimensions, bool? DofDisabled, int? DofLevel) =>
        this.SetInitialState(new Object3dConfigureOptions { Additive = Additive, BitmapSize = BitmapSize, Color = Color, CommandSplitThreshold = CommandSplitThreshold, Dimensions = Dimensions, DofDisabled = DofDisabled, DofLevel = DofLevel });

    /// <summary>
    /// Update the 3d camera's initial state and return its information.
    /// </summary>
    /// <param name="Additive">Whether the object starts additive.</param>
    /// <param name="BitmapSize">The texture size used for scale conversion.</param>
    /// <param name="Color">The initial tint color.</param>
    /// <param name="CommandSplitThreshold">The command split threshold for `.osb` export.</param>
    /// <param name="Dimensions">The object dimensions.</param>
    /// <param name="DofDisabled">Whether depth-of-field processing is disabled.</param>
    /// <param name="DofLevel">The active depth-of-field level.</param>
    /// <param name="End">The line end keyframes.</param>
    /// <returns>Update the 3d camera's initial state and return its information.</returns>
    public new Model.Camera3dInfo SetInitialState(bool? Additive, List<double> BitmapSize, Model.Color4 Color, double? CommandSplitThreshold, Model.Vector3 Dimensions, bool? DofDisabled, int? DofLevel, List<Model.Keyframe3> End) =>
        this.SetInitialState(new Object3dConfigureOptions { Additive = Additive, BitmapSize = BitmapSize, Color = Color, CommandSplitThreshold = CommandSplitThreshold, Dimensions = Dimensions, DofDisabled = DofDisabled, DofLevel = DofLevel, End = End });

    /// <summary>
    /// Update the 3d camera's initial state and return its information.
    /// </summary>
    /// <param name="Additive">Whether the object starts additive.</param>
    /// <param name="BitmapSize">The texture size used for scale conversion.</param>
    /// <param name="Color">The initial tint color.</param>
    /// <param name="CommandSplitThreshold">The command split threshold for `.osb` export.</param>
    /// <param name="Dimensions">The object dimensions.</param>
    /// <param name="DofDisabled">Whether depth-of-field processing is disabled.</param>
    /// <param name="DofLevel">The active depth-of-field level.</param>
    /// <param name="End">The line end keyframes.</param>
    /// <param name="Exclude">Whether the object is excluded from output.</param>
    /// <returns>Update the 3d camera's initial state and return its information.</returns>
    public new Model.Camera3dInfo SetInitialState(bool? Additive, List<double> BitmapSize, Model.Color4 Color, double? CommandSplitThreshold, Model.Vector3 Dimensions, bool? DofDisabled, int? DofLevel, List<Model.Keyframe3> End, bool? Exclude) =>
        this.SetInitialState(new Object3dConfigureOptions { Additive = Additive, BitmapSize = BitmapSize, Color = Color, CommandSplitThreshold = CommandSplitThreshold, Dimensions = Dimensions, DofDisabled = DofDisabled, DofLevel = DofLevel, End = End, Exclude = Exclude });

    /// <summary>
    /// Update the 3d camera's initial state and return its information.
    /// </summary>
    /// <param name="Additive">Whether the object starts additive.</param>
    /// <param name="BitmapSize">The texture size used for scale conversion.</param>
    /// <param name="Color">The initial tint color.</param>
    /// <param name="CommandSplitThreshold">The command split threshold for `.osb` export.</param>
    /// <param name="Dimensions">The object dimensions.</param>
    /// <param name="DofDisabled">Whether depth-of-field processing is disabled.</param>
    /// <param name="DofLevel">The active depth-of-field level.</param>
    /// <param name="End">The line end keyframes.</param>
    /// <param name="Exclude">Whether the object is excluded from output.</param>
    /// <param name="Faces">The mesh faces.</param>
    /// <returns>Update the 3d camera's initial state and return its information.</returns>
    public new Model.Camera3dInfo SetInitialState(bool? Additive, List<double> BitmapSize, Model.Color4 Color, double? CommandSplitThreshold, Model.Vector3 Dimensions, bool? DofDisabled, int? DofLevel, List<Model.Keyframe3> End, bool? Exclude, List<Model.MeshFace> Faces) =>
        this.SetInitialState(new Object3dConfigureOptions { Additive = Additive, BitmapSize = BitmapSize, Color = Color, CommandSplitThreshold = CommandSplitThreshold, Dimensions = Dimensions, DofDisabled = DofDisabled, DofLevel = DofLevel, End = End, Exclude = Exclude, Faces = Faces });

    /// <summary>
    /// Update the 3d camera's initial state and return its information.
    /// </summary>
    /// <param name="Additive">Whether the object starts additive.</param>
    /// <param name="BitmapSize">The texture size used for scale conversion.</param>
    /// <param name="Color">The initial tint color.</param>
    /// <param name="CommandSplitThreshold">The command split threshold for `.osb` export.</param>
    /// <param name="Dimensions">The object dimensions.</param>
    /// <param name="DofDisabled">Whether depth-of-field processing is disabled.</param>
    /// <param name="DofLevel">The active depth-of-field level.</param>
    /// <param name="End">The line end keyframes.</param>
    /// <param name="Exclude">Whether the object is excluded from output.</param>
    /// <param name="Faces">The mesh faces.</param>
    /// <param name="Layer">The osu! layer assignment.</param>
    /// <returns>Update the 3d camera's initial state and return its information.</returns>
    public new Model.Camera3dInfo SetInitialState(bool? Additive, List<double> BitmapSize, Model.Color4 Color, double? CommandSplitThreshold, Model.Vector3 Dimensions, bool? DofDisabled, int? DofLevel, List<Model.Keyframe3> End, bool? Exclude, List<Model.MeshFace> Faces, Model.OsbLayer? Layer) =>
        this.SetInitialState(new Object3dConfigureOptions { Additive = Additive, BitmapSize = BitmapSize, Color = Color, CommandSplitThreshold = CommandSplitThreshold, Dimensions = Dimensions, DofDisabled = DofDisabled, DofLevel = DofLevel, End = End, Exclude = Exclude, Faces = Faces, Layer = Layer });

    /// <summary>
    /// Update the 3d camera's initial state and return its information.
    /// </summary>
    /// <param name="Additive">Whether the object starts additive.</param>
    /// <param name="BitmapSize">The texture size used for scale conversion.</param>
    /// <param name="Color">The initial tint color.</param>
    /// <param name="CommandSplitThreshold">The command split threshold for `.osb` export.</param>
    /// <param name="Dimensions">The object dimensions.</param>
    /// <param name="DofDisabled">Whether depth-of-field processing is disabled.</param>
    /// <param name="DofLevel">The active depth-of-field level.</param>
    /// <param name="End">The line end keyframes.</param>
    /// <param name="Exclude">Whether the object is excluded from output.</param>
    /// <param name="Faces">The mesh faces.</param>
    /// <param name="Layer">The osu! layer assignment.</param>
    /// <param name="LodDisabled">Whether level-of-detail processing is disabled.</param>
    /// <returns>Update the 3d camera's initial state and return its information.</returns>
    public new Model.Camera3dInfo SetInitialState(bool? Additive, List<double> BitmapSize, Model.Color4 Color, double? CommandSplitThreshold, Model.Vector3 Dimensions, bool? DofDisabled, int? DofLevel, List<Model.Keyframe3> End, bool? Exclude, List<Model.MeshFace> Faces, Model.OsbLayer? Layer, bool? LodDisabled) =>
        this.SetInitialState(new Object3dConfigureOptions { Additive = Additive, BitmapSize = BitmapSize, Color = Color, CommandSplitThreshold = CommandSplitThreshold, Dimensions = Dimensions, DofDisabled = DofDisabled, DofLevel = DofLevel, End = End, Exclude = Exclude, Faces = Faces, Layer = Layer, LodDisabled = LodDisabled });

    /// <summary>
    /// Update the 3d camera's initial state and return its information.
    /// </summary>
    /// <param name="Additive">Whether the object starts additive.</param>
    /// <param name="BitmapSize">The texture size used for scale conversion.</param>
    /// <param name="Color">The initial tint color.</param>
    /// <param name="CommandSplitThreshold">The command split threshold for `.osb` export.</param>
    /// <param name="Dimensions">The object dimensions.</param>
    /// <param name="DofDisabled">Whether depth-of-field processing is disabled.</param>
    /// <param name="DofLevel">The active depth-of-field level.</param>
    /// <param name="End">The line end keyframes.</param>
    /// <param name="Exclude">Whether the object is excluded from output.</param>
    /// <param name="Faces">The mesh faces.</param>
    /// <param name="Layer">The osu! layer assignment.</param>
    /// <param name="LodDisabled">Whether level-of-detail processing is disabled.</param>
    /// <param name="LodLevel">The active level-of-detail level.</param>
    /// <returns>Update the 3d camera's initial state and return its information.</returns>
    public new Model.Camera3dInfo SetInitialState(bool? Additive, List<double> BitmapSize, Model.Color4 Color, double? CommandSplitThreshold, Model.Vector3 Dimensions, bool? DofDisabled, int? DofLevel, List<Model.Keyframe3> End, bool? Exclude, List<Model.MeshFace> Faces, Model.OsbLayer? Layer, bool? LodDisabled, int? LodLevel) =>
        this.SetInitialState(new Object3dConfigureOptions { Additive = Additive, BitmapSize = BitmapSize, Color = Color, CommandSplitThreshold = CommandSplitThreshold, Dimensions = Dimensions, DofDisabled = DofDisabled, DofLevel = DofLevel, End = End, Exclude = Exclude, Faces = Faces, Layer = Layer, LodDisabled = LodDisabled, LodLevel = LodLevel });

    /// <summary>
    /// Update the 3d camera's initial state and return its information.
    /// </summary>
    /// <param name="Additive">Whether the object starts additive.</param>
    /// <param name="BitmapSize">The texture size used for scale conversion.</param>
    /// <param name="Color">The initial tint color.</param>
    /// <param name="CommandSplitThreshold">The command split threshold for `.osb` export.</param>
    /// <param name="Dimensions">The object dimensions.</param>
    /// <param name="DofDisabled">Whether depth-of-field processing is disabled.</param>
    /// <param name="DofLevel">The active depth-of-field level.</param>
    /// <param name="End">The line end keyframes.</param>
    /// <param name="Exclude">Whether the object is excluded from output.</param>
    /// <param name="Faces">The mesh faces.</param>
    /// <param name="Layer">The osu! layer assignment.</param>
    /// <param name="LodDisabled">Whether level-of-detail processing is disabled.</param>
    /// <param name="LodLevel">The active level-of-detail level.</param>
    /// <param name="Materials">Material name to sprite path.</param>
    /// <returns>Update the 3d camera's initial state and return its information.</returns>
    public new Model.Camera3dInfo SetInitialState(bool? Additive, List<double> BitmapSize, Model.Color4 Color, double? CommandSplitThreshold, Model.Vector3 Dimensions, bool? DofDisabled, int? DofLevel, List<Model.Keyframe3> End, bool? Exclude, List<Model.MeshFace> Faces, Model.OsbLayer? Layer, bool? LodDisabled, int? LodLevel, Dictionary<string, string> Materials) =>
        this.SetInitialState(new Object3dConfigureOptions { Additive = Additive, BitmapSize = BitmapSize, Color = Color, CommandSplitThreshold = CommandSplitThreshold, Dimensions = Dimensions, DofDisabled = DofDisabled, DofLevel = DofLevel, End = End, Exclude = Exclude, Faces = Faces, Layer = Layer, LodDisabled = LodDisabled, LodLevel = LodLevel, Materials = Materials });

    /// <summary>
    /// Update the 3d camera's initial state and return its information.
    /// </summary>
    /// <param name="Additive">Whether the object starts additive.</param>
    /// <param name="BitmapSize">The texture size used for scale conversion.</param>
    /// <param name="Color">The initial tint color.</param>
    /// <param name="CommandSplitThreshold">The command split threshold for `.osb` export.</param>
    /// <param name="Dimensions">The object dimensions.</param>
    /// <param name="DofDisabled">Whether depth-of-field processing is disabled.</param>
    /// <param name="DofLevel">The active depth-of-field level.</param>
    /// <param name="End">The line end keyframes.</param>
    /// <param name="Exclude">Whether the object is excluded from output.</param>
    /// <param name="Faces">The mesh faces.</param>
    /// <param name="Layer">The osu! layer assignment.</param>
    /// <param name="LodDisabled">Whether level-of-detail processing is disabled.</param>
    /// <param name="LodLevel">The active level-of-detail level.</param>
    /// <param name="Materials">Material name to sprite path.</param>
    /// <param name="Name">A label for debugging.</param>
    /// <returns>Update the 3d camera's initial state and return its information.</returns>
    public new Model.Camera3dInfo SetInitialState(bool? Additive, List<double> BitmapSize, Model.Color4 Color, double? CommandSplitThreshold, Model.Vector3 Dimensions, bool? DofDisabled, int? DofLevel, List<Model.Keyframe3> End, bool? Exclude, List<Model.MeshFace> Faces, Model.OsbLayer? Layer, bool? LodDisabled, int? LodLevel, Dictionary<string, string> Materials, string Name) =>
        this.SetInitialState(new Object3dConfigureOptions { Additive = Additive, BitmapSize = BitmapSize, Color = Color, CommandSplitThreshold = CommandSplitThreshold, Dimensions = Dimensions, DofDisabled = DofDisabled, DofLevel = DofLevel, End = End, Exclude = Exclude, Faces = Faces, Layer = Layer, LodDisabled = LodDisabled, LodLevel = LodLevel, Materials = Materials, Name = Name });

    /// <summary>
    /// Update the 3d camera's initial state and return its information.
    /// </summary>
    /// <param name="Additive">Whether the object starts additive.</param>
    /// <param name="BitmapSize">The texture size used for scale conversion.</param>
    /// <param name="Color">The initial tint color.</param>
    /// <param name="CommandSplitThreshold">The command split threshold for `.osb` export.</param>
    /// <param name="Dimensions">The object dimensions.</param>
    /// <param name="DofDisabled">Whether depth-of-field processing is disabled.</param>
    /// <param name="DofLevel">The active depth-of-field level.</param>
    /// <param name="End">The line end keyframes.</param>
    /// <param name="Exclude">Whether the object is excluded from output.</param>
    /// <param name="Faces">The mesh faces.</param>
    /// <param name="Layer">The osu! layer assignment.</param>
    /// <param name="LodDisabled">Whether level-of-detail processing is disabled.</param>
    /// <param name="LodLevel">The active level-of-detail level.</param>
    /// <param name="Materials">Material name to sprite path.</param>
    /// <param name="Name">A label for debugging.</param>
    /// <param name="Opacity">The initial opacity in `0..=1`.</param>
    /// <returns>Update the 3d camera's initial state and return its information.</returns>
    public new Model.Camera3dInfo SetInitialState(bool? Additive, List<double> BitmapSize, Model.Color4 Color, double? CommandSplitThreshold, Model.Vector3 Dimensions, bool? DofDisabled, int? DofLevel, List<Model.Keyframe3> End, bool? Exclude, List<Model.MeshFace> Faces, Model.OsbLayer? Layer, bool? LodDisabled, int? LodLevel, Dictionary<string, string> Materials, string Name, double? Opacity) =>
        this.SetInitialState(new Object3dConfigureOptions { Additive = Additive, BitmapSize = BitmapSize, Color = Color, CommandSplitThreshold = CommandSplitThreshold, Dimensions = Dimensions, DofDisabled = DofDisabled, DofLevel = DofLevel, End = End, Exclude = Exclude, Faces = Faces, Layer = Layer, LodDisabled = LodDisabled, LodLevel = LodLevel, Materials = Materials, Name = Name, Opacity = Opacity });

    /// <summary>
    /// Update the 3d camera's initial state and return its information.
    /// </summary>
    /// <param name="Additive">Whether the object starts additive.</param>
    /// <param name="BitmapSize">The texture size used for scale conversion.</param>
    /// <param name="Color">The initial tint color.</param>
    /// <param name="CommandSplitThreshold">The command split threshold for `.osb` export.</param>
    /// <param name="Dimensions">The object dimensions.</param>
    /// <param name="DofDisabled">Whether depth-of-field processing is disabled.</param>
    /// <param name="DofLevel">The active depth-of-field level.</param>
    /// <param name="End">The line end keyframes.</param>
    /// <param name="Exclude">Whether the object is excluded from output.</param>
    /// <param name="Faces">The mesh faces.</param>
    /// <param name="Layer">The osu! layer assignment.</param>
    /// <param name="LodDisabled">Whether level-of-detail processing is disabled.</param>
    /// <param name="LodLevel">The active level-of-detail level.</param>
    /// <param name="Materials">Material name to sprite path.</param>
    /// <param name="Name">A label for debugging.</param>
    /// <param name="Opacity">The initial opacity in `0..=1`.</param>
    /// <param name="Orientation">The orientation quaternion.</param>
    /// <returns>Update the 3d camera's initial state and return its information.</returns>
    public new Model.Camera3dInfo SetInitialState(bool? Additive, List<double> BitmapSize, Model.Color4 Color, double? CommandSplitThreshold, Model.Vector3 Dimensions, bool? DofDisabled, int? DofLevel, List<Model.Keyframe3> End, bool? Exclude, List<Model.MeshFace> Faces, Model.OsbLayer? Layer, bool? LodDisabled, int? LodLevel, Dictionary<string, string> Materials, string Name, double? Opacity, Model.Vector4 Orientation) =>
        this.SetInitialState(new Object3dConfigureOptions { Additive = Additive, BitmapSize = BitmapSize, Color = Color, CommandSplitThreshold = CommandSplitThreshold, Dimensions = Dimensions, DofDisabled = DofDisabled, DofLevel = DofLevel, End = End, Exclude = Exclude, Faces = Faces, Layer = Layer, LodDisabled = LodDisabled, LodLevel = LodLevel, Materials = Materials, Name = Name, Opacity = Opacity, Orientation = Orientation });

    /// <summary>
    /// Update the 3d camera's initial state and return its information.
    /// </summary>
    /// <param name="Additive">Whether the object starts additive.</param>
    /// <param name="BitmapSize">The texture size used for scale conversion.</param>
    /// <param name="Color">The initial tint color.</param>
    /// <param name="CommandSplitThreshold">The command split threshold for `.osb` export.</param>
    /// <param name="Dimensions">The object dimensions.</param>
    /// <param name="DofDisabled">Whether depth-of-field processing is disabled.</param>
    /// <param name="DofLevel">The active depth-of-field level.</param>
    /// <param name="End">The line end keyframes.</param>
    /// <param name="Exclude">Whether the object is excluded from output.</param>
    /// <param name="Faces">The mesh faces.</param>
    /// <param name="Layer">The osu! layer assignment.</param>
    /// <param name="LodDisabled">Whether level-of-detail processing is disabled.</param>
    /// <param name="LodLevel">The active level-of-detail level.</param>
    /// <param name="Materials">Material name to sprite path.</param>
    /// <param name="Name">A label for debugging.</param>
    /// <param name="Opacity">The initial opacity in `0..=1`.</param>
    /// <param name="Orientation">The orientation quaternion.</param>
    /// <param name="Origin">The sprite anchor origin id (`0..8`).</param>
    /// <returns>Update the 3d camera's initial state and return its information.</returns>
    public new Model.Camera3dInfo SetInitialState(bool? Additive, List<double> BitmapSize, Model.Color4 Color, double? CommandSplitThreshold, Model.Vector3 Dimensions, bool? DofDisabled, int? DofLevel, List<Model.Keyframe3> End, bool? Exclude, List<Model.MeshFace> Faces, Model.OsbLayer? Layer, bool? LodDisabled, int? LodLevel, Dictionary<string, string> Materials, string Name, double? Opacity, Model.Vector4 Orientation, int? Origin) =>
        this.SetInitialState(new Object3dConfigureOptions { Additive = Additive, BitmapSize = BitmapSize, Color = Color, CommandSplitThreshold = CommandSplitThreshold, Dimensions = Dimensions, DofDisabled = DofDisabled, DofLevel = DofLevel, End = End, Exclude = Exclude, Faces = Faces, Layer = Layer, LodDisabled = LodDisabled, LodLevel = LodLevel, Materials = Materials, Name = Name, Opacity = Opacity, Orientation = Orientation, Origin = Origin });

    /// <summary>
    /// Update the 3d camera's initial state and return its information.
    /// </summary>
    /// <param name="Additive">Whether the object starts additive.</param>
    /// <param name="BitmapSize">The texture size used for scale conversion.</param>
    /// <param name="Color">The initial tint color.</param>
    /// <param name="CommandSplitThreshold">The command split threshold for `.osb` export.</param>
    /// <param name="Dimensions">The object dimensions.</param>
    /// <param name="DofDisabled">Whether depth-of-field processing is disabled.</param>
    /// <param name="DofLevel">The active depth-of-field level.</param>
    /// <param name="End">The line end keyframes.</param>
    /// <param name="Exclude">Whether the object is excluded from output.</param>
    /// <param name="Faces">The mesh faces.</param>
    /// <param name="Layer">The osu! layer assignment.</param>
    /// <param name="LodDisabled">Whether level-of-detail processing is disabled.</param>
    /// <param name="LodLevel">The active level-of-detail level.</param>
    /// <param name="Materials">Material name to sprite path.</param>
    /// <param name="Name">A label for debugging.</param>
    /// <param name="Opacity">The initial opacity in `0..=1`.</param>
    /// <param name="Orientation">The orientation quaternion.</param>
    /// <param name="Origin">The sprite anchor origin id (`0..8`).</param>
    /// <param name="Pivot">The local pivot.</param>
    /// <returns>Update the 3d camera's initial state and return its information.</returns>
    public new Model.Camera3dInfo SetInitialState(bool? Additive, List<double> BitmapSize, Model.Color4 Color, double? CommandSplitThreshold, Model.Vector3 Dimensions, bool? DofDisabled, int? DofLevel, List<Model.Keyframe3> End, bool? Exclude, List<Model.MeshFace> Faces, Model.OsbLayer? Layer, bool? LodDisabled, int? LodLevel, Dictionary<string, string> Materials, string Name, double? Opacity, Model.Vector4 Orientation, int? Origin, Model.Vector3 Pivot) =>
        this.SetInitialState(new Object3dConfigureOptions { Additive = Additive, BitmapSize = BitmapSize, Color = Color, CommandSplitThreshold = CommandSplitThreshold, Dimensions = Dimensions, DofDisabled = DofDisabled, DofLevel = DofLevel, End = End, Exclude = Exclude, Faces = Faces, Layer = Layer, LodDisabled = LodDisabled, LodLevel = LodLevel, Materials = Materials, Name = Name, Opacity = Opacity, Orientation = Orientation, Origin = Origin, Pivot = Pivot });

    /// <summary>
    /// Update the 3d camera's initial state and return its information.
    /// </summary>
    /// <param name="Additive">Whether the object starts additive.</param>
    /// <param name="BitmapSize">The texture size used for scale conversion.</param>
    /// <param name="Color">The initial tint color.</param>
    /// <param name="CommandSplitThreshold">The command split threshold for `.osb` export.</param>
    /// <param name="Dimensions">The object dimensions.</param>
    /// <param name="DofDisabled">Whether depth-of-field processing is disabled.</param>
    /// <param name="DofLevel">The active depth-of-field level.</param>
    /// <param name="End">The line end keyframes.</param>
    /// <param name="Exclude">Whether the object is excluded from output.</param>
    /// <param name="Faces">The mesh faces.</param>
    /// <param name="Layer">The osu! layer assignment.</param>
    /// <param name="LodDisabled">Whether level-of-detail processing is disabled.</param>
    /// <param name="LodLevel">The active level-of-detail level.</param>
    /// <param name="Materials">Material name to sprite path.</param>
    /// <param name="Name">A label for debugging.</param>
    /// <param name="Opacity">The initial opacity in `0..=1`.</param>
    /// <param name="Orientation">The orientation quaternion.</param>
    /// <param name="Origin">The sprite anchor origin id (`0..8`).</param>
    /// <param name="Pivot">The local pivot.</param>
    /// <param name="Points">The triangle point channels.</param>
    /// <returns>Update the 3d camera's initial state and return its information.</returns>
    public new Model.Camera3dInfo SetInitialState(bool? Additive, List<double> BitmapSize, Model.Color4 Color, double? CommandSplitThreshold, Model.Vector3 Dimensions, bool? DofDisabled, int? DofLevel, List<Model.Keyframe3> End, bool? Exclude, List<Model.MeshFace> Faces, Model.OsbLayer? Layer, bool? LodDisabled, int? LodLevel, Dictionary<string, string> Materials, string Name, double? Opacity, Model.Vector4 Orientation, int? Origin, Model.Vector3 Pivot, List<List<Model.Keyframe3>> Points) =>
        this.SetInitialState(new Object3dConfigureOptions { Additive = Additive, BitmapSize = BitmapSize, Color = Color, CommandSplitThreshold = CommandSplitThreshold, Dimensions = Dimensions, DofDisabled = DofDisabled, DofLevel = DofLevel, End = End, Exclude = Exclude, Faces = Faces, Layer = Layer, LodDisabled = LodDisabled, LodLevel = LodLevel, Materials = Materials, Name = Name, Opacity = Opacity, Orientation = Orientation, Origin = Origin, Pivot = Pivot, Points = Points });

    /// <summary>
    /// Update the 3d camera's initial state and return its information.
    /// </summary>
    /// <param name="Additive">Whether the object starts additive.</param>
    /// <param name="BitmapSize">The texture size used for scale conversion.</param>
    /// <param name="Color">The initial tint color.</param>
    /// <param name="CommandSplitThreshold">The command split threshold for `.osb` export.</param>
    /// <param name="Dimensions">The object dimensions.</param>
    /// <param name="DofDisabled">Whether depth-of-field processing is disabled.</param>
    /// <param name="DofLevel">The active depth-of-field level.</param>
    /// <param name="End">The line end keyframes.</param>
    /// <param name="Exclude">Whether the object is excluded from output.</param>
    /// <param name="Faces">The mesh faces.</param>
    /// <param name="Layer">The osu! layer assignment.</param>
    /// <param name="LodDisabled">Whether level-of-detail processing is disabled.</param>
    /// <param name="LodLevel">The active level-of-detail level.</param>
    /// <param name="Materials">Material name to sprite path.</param>
    /// <param name="Name">A label for debugging.</param>
    /// <param name="Opacity">The initial opacity in `0..=1`.</param>
    /// <param name="Orientation">The orientation quaternion.</param>
    /// <param name="Origin">The sprite anchor origin id (`0..8`).</param>
    /// <param name="Pivot">The local pivot.</param>
    /// <param name="Points">The triangle point channels.</param>
    /// <param name="Position">The initial position.</param>
    /// <returns>Update the 3d camera's initial state and return its information.</returns>
    public new Model.Camera3dInfo SetInitialState(bool? Additive, List<double> BitmapSize, Model.Color4 Color, double? CommandSplitThreshold, Model.Vector3 Dimensions, bool? DofDisabled, int? DofLevel, List<Model.Keyframe3> End, bool? Exclude, List<Model.MeshFace> Faces, Model.OsbLayer? Layer, bool? LodDisabled, int? LodLevel, Dictionary<string, string> Materials, string Name, double? Opacity, Model.Vector4 Orientation, int? Origin, Model.Vector3 Pivot, List<List<Model.Keyframe3>> Points, Model.Vector3 Position) =>
        this.SetInitialState(new Object3dConfigureOptions { Additive = Additive, BitmapSize = BitmapSize, Color = Color, CommandSplitThreshold = CommandSplitThreshold, Dimensions = Dimensions, DofDisabled = DofDisabled, DofLevel = DofLevel, End = End, Exclude = Exclude, Faces = Faces, Layer = Layer, LodDisabled = LodDisabled, LodLevel = LodLevel, Materials = Materials, Name = Name, Opacity = Opacity, Orientation = Orientation, Origin = Origin, Pivot = Pivot, Points = Points, Position = Position });

    /// <summary>
    /// Update the 3d camera's initial state and return its information.
    /// </summary>
    /// <param name="Additive">Whether the object starts additive.</param>
    /// <param name="BitmapSize">The texture size used for scale conversion.</param>
    /// <param name="Color">The initial tint color.</param>
    /// <param name="CommandSplitThreshold">The command split threshold for `.osb` export.</param>
    /// <param name="Dimensions">The object dimensions.</param>
    /// <param name="DofDisabled">Whether depth-of-field processing is disabled.</param>
    /// <param name="DofLevel">The active depth-of-field level.</param>
    /// <param name="End">The line end keyframes.</param>
    /// <param name="Exclude">Whether the object is excluded from output.</param>
    /// <param name="Faces">The mesh faces.</param>
    /// <param name="Layer">The osu! layer assignment.</param>
    /// <param name="LodDisabled">Whether level-of-detail processing is disabled.</param>
    /// <param name="LodLevel">The active level-of-detail level.</param>
    /// <param name="Materials">Material name to sprite path.</param>
    /// <param name="Name">A label for debugging.</param>
    /// <param name="Opacity">The initial opacity in `0..=1`.</param>
    /// <param name="Orientation">The orientation quaternion.</param>
    /// <param name="Origin">The sprite anchor origin id (`0..8`).</param>
    /// <param name="Pivot">The local pivot.</param>
    /// <param name="Points">The triangle point channels.</param>
    /// <param name="Position">The initial position.</param>
    /// <param name="Rotation">The initial rotation.</param>
    /// <returns>Update the 3d camera's initial state and return its information.</returns>
    public new Model.Camera3dInfo SetInitialState(bool? Additive, List<double> BitmapSize, Model.Color4 Color, double? CommandSplitThreshold, Model.Vector3 Dimensions, bool? DofDisabled, int? DofLevel, List<Model.Keyframe3> End, bool? Exclude, List<Model.MeshFace> Faces, Model.OsbLayer? Layer, bool? LodDisabled, int? LodLevel, Dictionary<string, string> Materials, string Name, double? Opacity, Model.Vector4 Orientation, int? Origin, Model.Vector3 Pivot, List<List<Model.Keyframe3>> Points, Model.Vector3 Position, Model.Vector3 Rotation) =>
        this.SetInitialState(new Object3dConfigureOptions { Additive = Additive, BitmapSize = BitmapSize, Color = Color, CommandSplitThreshold = CommandSplitThreshold, Dimensions = Dimensions, DofDisabled = DofDisabled, DofLevel = DofLevel, End = End, Exclude = Exclude, Faces = Faces, Layer = Layer, LodDisabled = LodDisabled, LodLevel = LodLevel, Materials = Materials, Name = Name, Opacity = Opacity, Orientation = Orientation, Origin = Origin, Pivot = Pivot, Points = Points, Position = Position, Rotation = Rotation });

    /// <summary>
    /// Update the 3d camera's initial state and return its information.
    /// </summary>
    /// <param name="Additive">Whether the object starts additive.</param>
    /// <param name="BitmapSize">The texture size used for scale conversion.</param>
    /// <param name="Color">The initial tint color.</param>
    /// <param name="CommandSplitThreshold">The command split threshold for `.osb` export.</param>
    /// <param name="Dimensions">The object dimensions.</param>
    /// <param name="DofDisabled">Whether depth-of-field processing is disabled.</param>
    /// <param name="DofLevel">The active depth-of-field level.</param>
    /// <param name="End">The line end keyframes.</param>
    /// <param name="Exclude">Whether the object is excluded from output.</param>
    /// <param name="Faces">The mesh faces.</param>
    /// <param name="Layer">The osu! layer assignment.</param>
    /// <param name="LodDisabled">Whether level-of-detail processing is disabled.</param>
    /// <param name="LodLevel">The active level-of-detail level.</param>
    /// <param name="Materials">Material name to sprite path.</param>
    /// <param name="Name">A label for debugging.</param>
    /// <param name="Opacity">The initial opacity in `0..=1`.</param>
    /// <param name="Orientation">The orientation quaternion.</param>
    /// <param name="Origin">The sprite anchor origin id (`0..8`).</param>
    /// <param name="Pivot">The local pivot.</param>
    /// <param name="Points">The triangle point channels.</param>
    /// <param name="Position">The initial position.</param>
    /// <param name="Rotation">The initial rotation.</param>
    /// <param name="RotationX">The independent X rotation.</param>
    /// <returns>Update the 3d camera's initial state and return its information.</returns>
    public new Model.Camera3dInfo SetInitialState(bool? Additive, List<double> BitmapSize, Model.Color4 Color, double? CommandSplitThreshold, Model.Vector3 Dimensions, bool? DofDisabled, int? DofLevel, List<Model.Keyframe3> End, bool? Exclude, List<Model.MeshFace> Faces, Model.OsbLayer? Layer, bool? LodDisabled, int? LodLevel, Dictionary<string, string> Materials, string Name, double? Opacity, Model.Vector4 Orientation, int? Origin, Model.Vector3 Pivot, List<List<Model.Keyframe3>> Points, Model.Vector3 Position, Model.Vector3 Rotation, double? RotationX) =>
        this.SetInitialState(new Object3dConfigureOptions { Additive = Additive, BitmapSize = BitmapSize, Color = Color, CommandSplitThreshold = CommandSplitThreshold, Dimensions = Dimensions, DofDisabled = DofDisabled, DofLevel = DofLevel, End = End, Exclude = Exclude, Faces = Faces, Layer = Layer, LodDisabled = LodDisabled, LodLevel = LodLevel, Materials = Materials, Name = Name, Opacity = Opacity, Orientation = Orientation, Origin = Origin, Pivot = Pivot, Points = Points, Position = Position, Rotation = Rotation, RotationX = RotationX });

    /// <summary>
    /// Update the 3d camera's initial state and return its information.
    /// </summary>
    /// <param name="Additive">Whether the object starts additive.</param>
    /// <param name="BitmapSize">The texture size used for scale conversion.</param>
    /// <param name="Color">The initial tint color.</param>
    /// <param name="CommandSplitThreshold">The command split threshold for `.osb` export.</param>
    /// <param name="Dimensions">The object dimensions.</param>
    /// <param name="DofDisabled">Whether depth-of-field processing is disabled.</param>
    /// <param name="DofLevel">The active depth-of-field level.</param>
    /// <param name="End">The line end keyframes.</param>
    /// <param name="Exclude">Whether the object is excluded from output.</param>
    /// <param name="Faces">The mesh faces.</param>
    /// <param name="Layer">The osu! layer assignment.</param>
    /// <param name="LodDisabled">Whether level-of-detail processing is disabled.</param>
    /// <param name="LodLevel">The active level-of-detail level.</param>
    /// <param name="Materials">Material name to sprite path.</param>
    /// <param name="Name">A label for debugging.</param>
    /// <param name="Opacity">The initial opacity in `0..=1`.</param>
    /// <param name="Orientation">The orientation quaternion.</param>
    /// <param name="Origin">The sprite anchor origin id (`0..8`).</param>
    /// <param name="Pivot">The local pivot.</param>
    /// <param name="Points">The triangle point channels.</param>
    /// <param name="Position">The initial position.</param>
    /// <param name="Rotation">The initial rotation.</param>
    /// <param name="RotationX">The independent X rotation.</param>
    /// <param name="RotationY">The independent Y rotation.</param>
    /// <returns>Update the 3d camera's initial state and return its information.</returns>
    public new Model.Camera3dInfo SetInitialState(bool? Additive, List<double> BitmapSize, Model.Color4 Color, double? CommandSplitThreshold, Model.Vector3 Dimensions, bool? DofDisabled, int? DofLevel, List<Model.Keyframe3> End, bool? Exclude, List<Model.MeshFace> Faces, Model.OsbLayer? Layer, bool? LodDisabled, int? LodLevel, Dictionary<string, string> Materials, string Name, double? Opacity, Model.Vector4 Orientation, int? Origin, Model.Vector3 Pivot, List<List<Model.Keyframe3>> Points, Model.Vector3 Position, Model.Vector3 Rotation, double? RotationX, double? RotationY) =>
        this.SetInitialState(new Object3dConfigureOptions { Additive = Additive, BitmapSize = BitmapSize, Color = Color, CommandSplitThreshold = CommandSplitThreshold, Dimensions = Dimensions, DofDisabled = DofDisabled, DofLevel = DofLevel, End = End, Exclude = Exclude, Faces = Faces, Layer = Layer, LodDisabled = LodDisabled, LodLevel = LodLevel, Materials = Materials, Name = Name, Opacity = Opacity, Orientation = Orientation, Origin = Origin, Pivot = Pivot, Points = Points, Position = Position, Rotation = Rotation, RotationX = RotationX, RotationY = RotationY });

    /// <summary>
    /// Update the 3d camera's initial state and return its information.
    /// </summary>
    /// <param name="Additive">Whether the object starts additive.</param>
    /// <param name="BitmapSize">The texture size used for scale conversion.</param>
    /// <param name="Color">The initial tint color.</param>
    /// <param name="CommandSplitThreshold">The command split threshold for `.osb` export.</param>
    /// <param name="Dimensions">The object dimensions.</param>
    /// <param name="DofDisabled">Whether depth-of-field processing is disabled.</param>
    /// <param name="DofLevel">The active depth-of-field level.</param>
    /// <param name="End">The line end keyframes.</param>
    /// <param name="Exclude">Whether the object is excluded from output.</param>
    /// <param name="Faces">The mesh faces.</param>
    /// <param name="Layer">The osu! layer assignment.</param>
    /// <param name="LodDisabled">Whether level-of-detail processing is disabled.</param>
    /// <param name="LodLevel">The active level-of-detail level.</param>
    /// <param name="Materials">Material name to sprite path.</param>
    /// <param name="Name">A label for debugging.</param>
    /// <param name="Opacity">The initial opacity in `0..=1`.</param>
    /// <param name="Orientation">The orientation quaternion.</param>
    /// <param name="Origin">The sprite anchor origin id (`0..8`).</param>
    /// <param name="Pivot">The local pivot.</param>
    /// <param name="Points">The triangle point channels.</param>
    /// <param name="Position">The initial position.</param>
    /// <param name="Rotation">The initial rotation.</param>
    /// <param name="RotationX">The independent X rotation.</param>
    /// <param name="RotationY">The independent Y rotation.</param>
    /// <param name="RotationZ">The independent Z rotation.</param>
    /// <returns>Update the 3d camera's initial state and return its information.</returns>
    public new Model.Camera3dInfo SetInitialState(bool? Additive, List<double> BitmapSize, Model.Color4 Color, double? CommandSplitThreshold, Model.Vector3 Dimensions, bool? DofDisabled, int? DofLevel, List<Model.Keyframe3> End, bool? Exclude, List<Model.MeshFace> Faces, Model.OsbLayer? Layer, bool? LodDisabled, int? LodLevel, Dictionary<string, string> Materials, string Name, double? Opacity, Model.Vector4 Orientation, int? Origin, Model.Vector3 Pivot, List<List<Model.Keyframe3>> Points, Model.Vector3 Position, Model.Vector3 Rotation, double? RotationX, double? RotationY, double? RotationZ) =>
        this.SetInitialState(new Object3dConfigureOptions { Additive = Additive, BitmapSize = BitmapSize, Color = Color, CommandSplitThreshold = CommandSplitThreshold, Dimensions = Dimensions, DofDisabled = DofDisabled, DofLevel = DofLevel, End = End, Exclude = Exclude, Faces = Faces, Layer = Layer, LodDisabled = LodDisabled, LodLevel = LodLevel, Materials = Materials, Name = Name, Opacity = Opacity, Orientation = Orientation, Origin = Origin, Pivot = Pivot, Points = Points, Position = Position, Rotation = Rotation, RotationX = RotationX, RotationY = RotationY, RotationZ = RotationZ });

    /// <summary>
    /// Update the 3d camera's initial state and return its information.
    /// </summary>
    /// <param name="Additive">Whether the object starts additive.</param>
    /// <param name="BitmapSize">The texture size used for scale conversion.</param>
    /// <param name="Color">The initial tint color.</param>
    /// <param name="CommandSplitThreshold">The command split threshold for `.osb` export.</param>
    /// <param name="Dimensions">The object dimensions.</param>
    /// <param name="DofDisabled">Whether depth-of-field processing is disabled.</param>
    /// <param name="DofLevel">The active depth-of-field level.</param>
    /// <param name="End">The line end keyframes.</param>
    /// <param name="Exclude">Whether the object is excluded from output.</param>
    /// <param name="Faces">The mesh faces.</param>
    /// <param name="Layer">The osu! layer assignment.</param>
    /// <param name="LodDisabled">Whether level-of-detail processing is disabled.</param>
    /// <param name="LodLevel">The active level-of-detail level.</param>
    /// <param name="Materials">Material name to sprite path.</param>
    /// <param name="Name">A label for debugging.</param>
    /// <param name="Opacity">The initial opacity in `0..=1`.</param>
    /// <param name="Orientation">The orientation quaternion.</param>
    /// <param name="Origin">The sprite anchor origin id (`0..8`).</param>
    /// <param name="Pivot">The local pivot.</param>
    /// <param name="Points">The triangle point channels.</param>
    /// <param name="Position">The initial position.</param>
    /// <param name="Rotation">The initial rotation.</param>
    /// <param name="RotationX">The independent X rotation.</param>
    /// <param name="RotationY">The independent Y rotation.</param>
    /// <param name="RotationZ">The independent Z rotation.</param>
    /// <param name="Scale">The initial scale.</param>
    /// <returns>Update the 3d camera's initial state and return its information.</returns>
    public new Model.Camera3dInfo SetInitialState(bool? Additive, List<double> BitmapSize, Model.Color4 Color, double? CommandSplitThreshold, Model.Vector3 Dimensions, bool? DofDisabled, int? DofLevel, List<Model.Keyframe3> End, bool? Exclude, List<Model.MeshFace> Faces, Model.OsbLayer? Layer, bool? LodDisabled, int? LodLevel, Dictionary<string, string> Materials, string Name, double? Opacity, Model.Vector4 Orientation, int? Origin, Model.Vector3 Pivot, List<List<Model.Keyframe3>> Points, Model.Vector3 Position, Model.Vector3 Rotation, double? RotationX, double? RotationY, double? RotationZ, Model.Vector3 Scale) =>
        this.SetInitialState(new Object3dConfigureOptions { Additive = Additive, BitmapSize = BitmapSize, Color = Color, CommandSplitThreshold = CommandSplitThreshold, Dimensions = Dimensions, DofDisabled = DofDisabled, DofLevel = DofLevel, End = End, Exclude = Exclude, Faces = Faces, Layer = Layer, LodDisabled = LodDisabled, LodLevel = LodLevel, Materials = Materials, Name = Name, Opacity = Opacity, Orientation = Orientation, Origin = Origin, Pivot = Pivot, Points = Points, Position = Position, Rotation = Rotation, RotationX = RotationX, RotationY = RotationY, RotationZ = RotationZ, Scale = Scale });

    /// <summary>
    /// Update the 3d camera's initial state and return its information.
    /// </summary>
    /// <param name="Additive">Whether the object starts additive.</param>
    /// <param name="BitmapSize">The texture size used for scale conversion.</param>
    /// <param name="Color">The initial tint color.</param>
    /// <param name="CommandSplitThreshold">The command split threshold for `.osb` export.</param>
    /// <param name="Dimensions">The object dimensions.</param>
    /// <param name="DofDisabled">Whether depth-of-field processing is disabled.</param>
    /// <param name="DofLevel">The active depth-of-field level.</param>
    /// <param name="End">The line end keyframes.</param>
    /// <param name="Exclude">Whether the object is excluded from output.</param>
    /// <param name="Faces">The mesh faces.</param>
    /// <param name="Layer">The osu! layer assignment.</param>
    /// <param name="LodDisabled">Whether level-of-detail processing is disabled.</param>
    /// <param name="LodLevel">The active level-of-detail level.</param>
    /// <param name="Materials">Material name to sprite path.</param>
    /// <param name="Name">A label for debugging.</param>
    /// <param name="Opacity">The initial opacity in `0..=1`.</param>
    /// <param name="Orientation">The orientation quaternion.</param>
    /// <param name="Origin">The sprite anchor origin id (`0..8`).</param>
    /// <param name="Pivot">The local pivot.</param>
    /// <param name="Points">The triangle point channels.</param>
    /// <param name="Position">The initial position.</param>
    /// <param name="Rotation">The initial rotation.</param>
    /// <param name="RotationX">The independent X rotation.</param>
    /// <param name="RotationY">The independent Y rotation.</param>
    /// <param name="RotationZ">The independent Z rotation.</param>
    /// <param name="Scale">The initial scale.</param>
    /// <param name="Start">The line start keyframes.</param>
    /// <returns>Update the 3d camera's initial state and return its information.</returns>
    public new Model.Camera3dInfo SetInitialState(bool? Additive, List<double> BitmapSize, Model.Color4 Color, double? CommandSplitThreshold, Model.Vector3 Dimensions, bool? DofDisabled, int? DofLevel, List<Model.Keyframe3> End, bool? Exclude, List<Model.MeshFace> Faces, Model.OsbLayer? Layer, bool? LodDisabled, int? LodLevel, Dictionary<string, string> Materials, string Name, double? Opacity, Model.Vector4 Orientation, int? Origin, Model.Vector3 Pivot, List<List<Model.Keyframe3>> Points, Model.Vector3 Position, Model.Vector3 Rotation, double? RotationX, double? RotationY, double? RotationZ, Model.Vector3 Scale, List<Model.Keyframe3> Start) =>
        this.SetInitialState(new Object3dConfigureOptions { Additive = Additive, BitmapSize = BitmapSize, Color = Color, CommandSplitThreshold = CommandSplitThreshold, Dimensions = Dimensions, DofDisabled = DofDisabled, DofLevel = DofLevel, End = End, Exclude = Exclude, Faces = Faces, Layer = Layer, LodDisabled = LodDisabled, LodLevel = LodLevel, Materials = Materials, Name = Name, Opacity = Opacity, Orientation = Orientation, Origin = Origin, Pivot = Pivot, Points = Points, Position = Position, Rotation = Rotation, RotationX = RotationX, RotationY = RotationY, RotationZ = RotationZ, Scale = Scale, Start = Start });

    /// <summary>
    /// Update the 3d camera's initial state and return its information.
    /// </summary>
    /// <param name="Additive">Whether the object starts additive.</param>
    /// <param name="BitmapSize">The texture size used for scale conversion.</param>
    /// <param name="Color">The initial tint color.</param>
    /// <param name="CommandSplitThreshold">The command split threshold for `.osb` export.</param>
    /// <param name="Dimensions">The object dimensions.</param>
    /// <param name="DofDisabled">Whether depth-of-field processing is disabled.</param>
    /// <param name="DofLevel">The active depth-of-field level.</param>
    /// <param name="End">The line end keyframes.</param>
    /// <param name="Exclude">Whether the object is excluded from output.</param>
    /// <param name="Faces">The mesh faces.</param>
    /// <param name="Layer">The osu! layer assignment.</param>
    /// <param name="LodDisabled">Whether level-of-detail processing is disabled.</param>
    /// <param name="LodLevel">The active level-of-detail level.</param>
    /// <param name="Materials">Material name to sprite path.</param>
    /// <param name="Name">A label for debugging.</param>
    /// <param name="Opacity">The initial opacity in `0..=1`.</param>
    /// <param name="Orientation">The orientation quaternion.</param>
    /// <param name="Origin">The sprite anchor origin id (`0..8`).</param>
    /// <param name="Pivot">The local pivot.</param>
    /// <param name="Points">The triangle point channels.</param>
    /// <param name="Position">The initial position.</param>
    /// <param name="Rotation">The initial rotation.</param>
    /// <param name="RotationX">The independent X rotation.</param>
    /// <param name="RotationY">The independent Y rotation.</param>
    /// <param name="RotationZ">The independent Z rotation.</param>
    /// <param name="Scale">The initial scale.</param>
    /// <param name="Start">The line start keyframes.</param>
    /// <param name="TexturePath">The texture path.</param>
    /// <returns>Update the 3d camera's initial state and return its information.</returns>
    public new Model.Camera3dInfo SetInitialState(bool? Additive, List<double> BitmapSize, Model.Color4 Color, double? CommandSplitThreshold, Model.Vector3 Dimensions, bool? DofDisabled, int? DofLevel, List<Model.Keyframe3> End, bool? Exclude, List<Model.MeshFace> Faces, Model.OsbLayer? Layer, bool? LodDisabled, int? LodLevel, Dictionary<string, string> Materials, string Name, double? Opacity, Model.Vector4 Orientation, int? Origin, Model.Vector3 Pivot, List<List<Model.Keyframe3>> Points, Model.Vector3 Position, Model.Vector3 Rotation, double? RotationX, double? RotationY, double? RotationZ, Model.Vector3 Scale, List<Model.Keyframe3> Start, string TexturePath) =>
        this.SetInitialState(new Object3dConfigureOptions { Additive = Additive, BitmapSize = BitmapSize, Color = Color, CommandSplitThreshold = CommandSplitThreshold, Dimensions = Dimensions, DofDisabled = DofDisabled, DofLevel = DofLevel, End = End, Exclude = Exclude, Faces = Faces, Layer = Layer, LodDisabled = LodDisabled, LodLevel = LodLevel, Materials = Materials, Name = Name, Opacity = Opacity, Orientation = Orientation, Origin = Origin, Pivot = Pivot, Points = Points, Position = Position, Rotation = Rotation, RotationX = RotationX, RotationY = RotationY, RotationZ = RotationZ, Scale = Scale, Start = Start, TexturePath = TexturePath });

    /// <summary>
    /// Update the 3d camera's initial state and return its information.
    /// </summary>
    /// <param name="Additive">Whether the object starts additive.</param>
    /// <param name="BitmapSize">The texture size used for scale conversion.</param>
    /// <param name="Color">The initial tint color.</param>
    /// <param name="CommandSplitThreshold">The command split threshold for `.osb` export.</param>
    /// <param name="Dimensions">The object dimensions.</param>
    /// <param name="DofDisabled">Whether depth-of-field processing is disabled.</param>
    /// <param name="DofLevel">The active depth-of-field level.</param>
    /// <param name="End">The line end keyframes.</param>
    /// <param name="Exclude">Whether the object is excluded from output.</param>
    /// <param name="Faces">The mesh faces.</param>
    /// <param name="Layer">The osu! layer assignment.</param>
    /// <param name="LodDisabled">Whether level-of-detail processing is disabled.</param>
    /// <param name="LodLevel">The active level-of-detail level.</param>
    /// <param name="Materials">Material name to sprite path.</param>
    /// <param name="Name">A label for debugging.</param>
    /// <param name="Opacity">The initial opacity in `0..=1`.</param>
    /// <param name="Orientation">The orientation quaternion.</param>
    /// <param name="Origin">The sprite anchor origin id (`0..8`).</param>
    /// <param name="Pivot">The local pivot.</param>
    /// <param name="Points">The triangle point channels.</param>
    /// <param name="Position">The initial position.</param>
    /// <param name="Rotation">The initial rotation.</param>
    /// <param name="RotationX">The independent X rotation.</param>
    /// <param name="RotationY">The independent Y rotation.</param>
    /// <param name="RotationZ">The independent Z rotation.</param>
    /// <param name="Scale">The initial scale.</param>
    /// <param name="Start">The line start keyframes.</param>
    /// <param name="TexturePath">The texture path.</param>
    /// <param name="Thickness">The line thickness keyframes.</param>
    /// <returns>Update the 3d camera's initial state and return its information.</returns>
    public new Model.Camera3dInfo SetInitialState(bool? Additive, List<double> BitmapSize, Model.Color4 Color, double? CommandSplitThreshold, Model.Vector3 Dimensions, bool? DofDisabled, int? DofLevel, List<Model.Keyframe3> End, bool? Exclude, List<Model.MeshFace> Faces, Model.OsbLayer? Layer, bool? LodDisabled, int? LodLevel, Dictionary<string, string> Materials, string Name, double? Opacity, Model.Vector4 Orientation, int? Origin, Model.Vector3 Pivot, List<List<Model.Keyframe3>> Points, Model.Vector3 Position, Model.Vector3 Rotation, double? RotationX, double? RotationY, double? RotationZ, Model.Vector3 Scale, List<Model.Keyframe3> Start, string TexturePath, List<Model.Keyframe1> Thickness) =>
        this.SetInitialState(new Object3dConfigureOptions { Additive = Additive, BitmapSize = BitmapSize, Color = Color, CommandSplitThreshold = CommandSplitThreshold, Dimensions = Dimensions, DofDisabled = DofDisabled, DofLevel = DofLevel, End = End, Exclude = Exclude, Faces = Faces, Layer = Layer, LodDisabled = LodDisabled, LodLevel = LodLevel, Materials = Materials, Name = Name, Opacity = Opacity, Orientation = Orientation, Origin = Origin, Pivot = Pivot, Points = Points, Position = Position, Rotation = Rotation, RotationX = RotationX, RotationY = RotationY, RotationZ = RotationZ, Scale = Scale, Start = Start, TexturePath = TexturePath, Thickness = Thickness });

    /// <summary>
    /// Update the 3d camera's initial state and return its information.
    /// </summary>
    /// <param name="Additive">Whether the object starts additive.</param>
    /// <param name="BitmapSize">The texture size used for scale conversion.</param>
    /// <param name="Color">The initial tint color.</param>
    /// <param name="CommandSplitThreshold">The command split threshold for `.osb` export.</param>
    /// <param name="Dimensions">The object dimensions.</param>
    /// <param name="DofDisabled">Whether depth-of-field processing is disabled.</param>
    /// <param name="DofLevel">The active depth-of-field level.</param>
    /// <param name="End">The line end keyframes.</param>
    /// <param name="Exclude">Whether the object is excluded from output.</param>
    /// <param name="Faces">The mesh faces.</param>
    /// <param name="Layer">The osu! layer assignment.</param>
    /// <param name="LodDisabled">Whether level-of-detail processing is disabled.</param>
    /// <param name="LodLevel">The active level-of-detail level.</param>
    /// <param name="Materials">Material name to sprite path.</param>
    /// <param name="Name">A label for debugging.</param>
    /// <param name="Opacity">The initial opacity in `0..=1`.</param>
    /// <param name="Orientation">The orientation quaternion.</param>
    /// <param name="Origin">The sprite anchor origin id (`0..8`).</param>
    /// <param name="Pivot">The local pivot.</param>
    /// <param name="Points">The triangle point channels.</param>
    /// <param name="Position">The initial position.</param>
    /// <param name="Rotation">The initial rotation.</param>
    /// <param name="RotationX">The independent X rotation.</param>
    /// <param name="RotationY">The independent Y rotation.</param>
    /// <param name="RotationZ">The independent Z rotation.</param>
    /// <param name="Scale">The initial scale.</param>
    /// <param name="Start">The line start keyframes.</param>
    /// <param name="TexturePath">The texture path.</param>
    /// <param name="Thickness">The line thickness keyframes.</param>
    /// <param name="Vertices">The mesh vertices.</param>
    /// <returns>Update the 3d camera's initial state and return its information.</returns>
    public new Model.Camera3dInfo SetInitialState(bool? Additive, List<double> BitmapSize, Model.Color4 Color, double? CommandSplitThreshold, Model.Vector3 Dimensions, bool? DofDisabled, int? DofLevel, List<Model.Keyframe3> End, bool? Exclude, List<Model.MeshFace> Faces, Model.OsbLayer? Layer, bool? LodDisabled, int? LodLevel, Dictionary<string, string> Materials, string Name, double? Opacity, Model.Vector4 Orientation, int? Origin, Model.Vector3 Pivot, List<List<Model.Keyframe3>> Points, Model.Vector3 Position, Model.Vector3 Rotation, double? RotationX, double? RotationY, double? RotationZ, Model.Vector3 Scale, List<Model.Keyframe3> Start, string TexturePath, List<Model.Keyframe1> Thickness, List<Model.Vector3> Vertices) =>
        this.SetInitialState(new Object3dConfigureOptions { Additive = Additive, BitmapSize = BitmapSize, Color = Color, CommandSplitThreshold = CommandSplitThreshold, Dimensions = Dimensions, DofDisabled = DofDisabled, DofLevel = DofLevel, End = End, Exclude = Exclude, Faces = Faces, Layer = Layer, LodDisabled = LodDisabled, LodLevel = LodLevel, Materials = Materials, Name = Name, Opacity = Opacity, Orientation = Orientation, Origin = Origin, Pivot = Pivot, Points = Points, Position = Position, Rotation = Rotation, RotationX = RotationX, RotationY = RotationY, RotationZ = RotationZ, Scale = Scale, Start = Start, TexturePath = TexturePath, Thickness = Thickness, Vertices = Vertices });

    /// <summary>
    /// Update the 3d camera's initial state and return its information.
    /// </summary>
    /// <param name="Additive">Whether the object starts additive.</param>
    /// <param name="BitmapSize">The texture size used for scale conversion.</param>
    /// <param name="Color">The initial tint color.</param>
    /// <param name="CommandSplitThreshold">The command split threshold for `.osb` export.</param>
    /// <param name="Dimensions">The object dimensions.</param>
    /// <param name="DofDisabled">Whether depth-of-field processing is disabled.</param>
    /// <param name="DofLevel">The active depth-of-field level.</param>
    /// <param name="End">The line end keyframes.</param>
    /// <param name="Exclude">Whether the object is excluded from output.</param>
    /// <param name="Faces">The mesh faces.</param>
    /// <param name="Layer">The osu! layer assignment.</param>
    /// <param name="LodDisabled">Whether level-of-detail processing is disabled.</param>
    /// <param name="LodLevel">The active level-of-detail level.</param>
    /// <param name="Materials">Material name to sprite path.</param>
    /// <param name="Name">A label for debugging.</param>
    /// <param name="Opacity">The initial opacity in `0..=1`.</param>
    /// <param name="Orientation">The orientation quaternion.</param>
    /// <param name="Origin">The sprite anchor origin id (`0..8`).</param>
    /// <param name="Pivot">The local pivot.</param>
    /// <param name="Points">The triangle point channels.</param>
    /// <param name="Position">The initial position.</param>
    /// <param name="Rotation">The initial rotation.</param>
    /// <param name="RotationX">The independent X rotation.</param>
    /// <param name="RotationY">The independent Y rotation.</param>
    /// <param name="RotationZ">The independent Z rotation.</param>
    /// <param name="Scale">The initial scale.</param>
    /// <param name="Start">The line start keyframes.</param>
    /// <param name="TexturePath">The texture path.</param>
    /// <param name="Thickness">The line thickness keyframes.</param>
    /// <param name="Vertices">The mesh vertices.</param>
    /// <param name="ZDepth">The painter's-algorithm depth.</param>
    /// <returns>Update the 3d camera's initial state and return its information.</returns>
    public new Model.Camera3dInfo SetInitialState(bool? Additive, List<double> BitmapSize, Model.Color4 Color, double? CommandSplitThreshold, Model.Vector3 Dimensions, bool? DofDisabled, int? DofLevel, List<Model.Keyframe3> End, bool? Exclude, List<Model.MeshFace> Faces, Model.OsbLayer? Layer, bool? LodDisabled, int? LodLevel, Dictionary<string, string> Materials, string Name, double? Opacity, Model.Vector4 Orientation, int? Origin, Model.Vector3 Pivot, List<List<Model.Keyframe3>> Points, Model.Vector3 Position, Model.Vector3 Rotation, double? RotationX, double? RotationY, double? RotationZ, Model.Vector3 Scale, List<Model.Keyframe3> Start, string TexturePath, List<Model.Keyframe1> Thickness, List<Model.Vector3> Vertices, double? ZDepth) =>
        this.SetInitialState(new Object3dConfigureOptions { Additive = Additive, BitmapSize = BitmapSize, Color = Color, CommandSplitThreshold = CommandSplitThreshold, Dimensions = Dimensions, DofDisabled = DofDisabled, DofLevel = DofLevel, End = End, Exclude = Exclude, Faces = Faces, Layer = Layer, LodDisabled = LodDisabled, LodLevel = LodLevel, Materials = Materials, Name = Name, Opacity = Opacity, Orientation = Orientation, Origin = Origin, Pivot = Pivot, Points = Points, Position = Position, Rotation = Rotation, RotationX = RotationX, RotationY = RotationY, RotationZ = RotationZ, Scale = Scale, Start = Start, TexturePath = TexturePath, Thickness = Thickness, Vertices = Vertices, ZDepth = ZDepth });

    /// <summary>
    /// Update the 3d camera's initial state and return its information.
    /// </summary>
    /// <param name="options">Update a 3D object's initial state and flags.</param>
    /// <returns>Update the 3d camera's initial state and return its information.</returns>
    public new Model.Camera3dInfo SetInitialState(Object3dConfigureOptions options) => (new Camera3dAPI(ClientSessions.Transport(ClientConfiguration), ClientSessions.Transport(ClientConfiguration), ClientConfiguration)).SetInitialState(new Model.Object3dConfigureRequest(options.Additive, options.BitmapSize, options.Color, options.CommandSplitThreshold, options.Dimensions, options.DofDisabled, options.DofLevel, options.End, options.Exclude, options.Faces, options.Layer, options.LodDisabled, options.LodLevel, options.Materials, options.Name, BindModel<Model.Object3d>(this.RawValue), options.Opacity, options.Orientation, options.Origin, options.Pivot, options.Points, options.Position, options.Rotation, options.RotationX, options.RotationY, options.RotationZ, options.Scale, options.Start, options.TexturePath, options.Thickness, options.Vertices, options.ZDepth));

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
    public double WorldRotationAt(double Time) =>
        this.WorldRotationAt(new Camera3dTimeOptions { Time = Time });

    /// <summary>
    /// Sample the 3d camera's world rotation at a time.
    /// </summary>
    /// <param name="options">A 3D camera time request.</param>
    /// <returns>Sample the 3d camera's world rotation at a time.</returns>
    public double WorldRotationAt(Camera3dTimeOptions options) => (new Camera3dAPI(ClientSessions.Transport(ClientConfiguration), ClientSessions.Transport(ClientConfiguration), ClientConfiguration)).WorldRotationAt(new Model.Camera3dTimeRequest(BindModel<Model.Camera3d>(this.RawValue), options.Time)).Value;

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
