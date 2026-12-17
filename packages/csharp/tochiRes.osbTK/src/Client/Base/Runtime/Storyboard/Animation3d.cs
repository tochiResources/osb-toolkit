#nullable disable
#pragma warning disable CS0108, CS0109, CS0114
using System;
using tochiRes.osbTK.Api;
using tochiRes.osbTK.Client;
using tochiRes.osbTK.Model;
using Model = tochiRes.osbTK.Model;


namespace tochiRes.osbTK.Client.Base.Runtime;

/// <summary>
/// The abstract OsbClient `Animation3d` base client.
/// </summary>
public abstract class Animation3d : Sprite3d
{
    private readonly Animation3dAPI api;

    /// <summary>
    /// Creates a new abstract `Animation3d` base client.
    /// </summary>
    protected Animation3d(Configuration configuration, Animation3dAPI api, object value = null) : base(configuration, null, value)
    {
        ClientConfiguration = configuration;
        this.api = api;
        RawValue = value ?? new Model.Node3d();
    }

    /// <summary>
    /// Return the 3d animation's active frame index at a time.
    /// </summary>
    /// <param name="Time">The sample time in milliseconds.</param>
    /// <returns>Return the 3d animation's active frame index at a time.</returns>
    public Model.IntResult AnimationFrameAt(double Time) =>
        this.AnimationFrameAt(new Object3dTimeOptions { Time = Time });

    /// <summary>
    /// Return the 3d animation's active frame index at a time.
    /// </summary>
    /// <param name="options">An active-state query for a 3D object.</param>
    /// <returns>Return the 3d animation's active frame index at a time.</returns>
    public Model.IntResult AnimationFrameAt(Object3dTimeOptions options) => (new Animation3dAPI(ClientSessions.Transport(ClientConfiguration), ClientSessions.Transport(ClientConfiguration), ClientConfiguration)).AnimationFrameAt(new Model.Object3dTimeRequest(BindModel<Model.Object3d>(this.RawValue), options.Time));

    /// <summary>
    /// Return the 3d animation's active frame texture path at a time.
    /// </summary>
    /// <param name="Time">The sample time in milliseconds.</param>
    /// <returns>Return the 3d animation's active frame texture path at a time.</returns>
    public Model.OptionalStringResult AnimationFrameTexturePathAt(double Time) =>
        this.AnimationFrameTexturePathAt(new Object3dTimeOptions { Time = Time });

    /// <summary>
    /// Return the 3d animation's active frame texture path at a time.
    /// </summary>
    /// <param name="options">An active-state query for a 3D object.</param>
    /// <returns>Return the 3d animation's active frame texture path at a time.</returns>
    public Model.OptionalStringResult AnimationFrameTexturePathAt(Object3dTimeOptions options) => (new Animation3dAPI(ClientSessions.Transport(ClientConfiguration), ClientSessions.Transport(ClientConfiguration), ClientConfiguration)).AnimationFrameTexturePathAt(new Model.Object3dTimeRequest(BindModel<Model.Object3d>(this.RawValue), options.Time));

    /// <summary>
    /// Configure the 3d animation sprite's state and return its information.
    /// </summary>
    /// <param name="options">Update a 3D object's initial state and flags.</param>
    /// <returns>Configure the 3d animation sprite's state and return its information.</returns>
    public new Model.Animation3dInfo Configure(Object3dConfigureOptions options) => (new Animation3dAPI(ClientSessions.Transport(ClientConfiguration), ClientSessions.Transport(ClientConfiguration), ClientConfiguration)).Configure(new Model.Object3dConfigureRequest(options.Additive, options.BitmapSize, options.Color, options.CommandSplitThreshold, options.Dimensions, options.DofDisabled, options.DofLevel, options.End, options.Exclude, options.Faces, options.Layer, options.LodDisabled, options.LodLevel, options.Materials, options.Name, BindModel<Model.Object3d>(this.RawValue), options.Opacity, options.Orientation, options.Origin, options.Pivot, options.Points, options.Position, options.Rotation, options.RotationX, options.RotationY, options.RotationZ, options.Scale, options.Start, options.TexturePath, options.Thickness, options.Vertices, options.ZDepth));

    /// <summary>
    /// Return the effective end time of the 3d animation sprite.
    /// </summary>
    /// <returns>Return the effective end time of the 3d animation sprite.</returns>
    public double EndTime() => (new Animation3dAPI(ClientSessions.Transport(ClientConfiguration), ClientSessions.Transport(ClientConfiguration), ClientConfiguration)).EndTime(new Model.Object3dRequest(BindModel<Model.Object3d>(this.RawValue))).Value;

    /// <summary>
    /// Return the 3d animation frame active at a time.
    /// </summary>
    /// <param name="Time">The sample time in milliseconds.</param>
    /// <returns>Return the 3d animation frame active at a time.</returns>
    public Model.IntResult FrameAt(double Time) =>
        this.FrameAt(new Object3dTimeOptions { Time = Time });

    /// <summary>
    /// Return the 3d animation frame active at a time.
    /// </summary>
    /// <param name="options">An active-state query for a 3D object.</param>
    /// <returns>Return the 3d animation frame active at a time.</returns>
    public Model.IntResult FrameAt(Object3dTimeOptions options) => (new Animation3dAPI(ClientSessions.Transport(ClientConfiguration), ClientSessions.Transport(ClientConfiguration), ClientConfiguration)).FrameAt(new Model.Object3dTimeRequest(BindModel<Model.Object3d>(this.RawValue), options.Time));

    /// <summary>
    /// Return the 3d animation sprite's identity, animation and frame information.
    /// </summary>
    /// <returns>Return the 3d animation sprite's identity, animation and frame information.</returns>
    public new Model.Animation3dInfo Info() => (new Animation3dAPI(ClientSessions.Transport(ClientConfiguration), ClientSessions.Transport(ClientConfiguration), ClientConfiguration)).Info(new Model.Object3dRequest(BindModel<Model.Object3d>(this.RawValue)));

    /// <summary>
    /// Return one 3d animation loop duration in milliseconds.
    /// </summary>
    /// <returns>Return one 3d animation loop duration in milliseconds.</returns>
    public double LoopDuration() => (new Animation3dAPI(ClientSessions.Transport(ClientConfiguration), ClientSessions.Transport(ClientConfiguration), ClientConfiguration)).LoopDuration(new Model.Object3dRequest(BindModel<Model.Object3d>(this.RawValue))).Value;

    /// <summary>
    /// Update the 3d animation sprite's initial state and return its information.
    /// </summary>
    /// <returns>Update the 3d animation sprite's initial state and return its information.</returns>
    public new Model.Animation3dInfo SetInitialState() =>
        this.SetInitialState(new Object3dConfigureOptions {  });

    /// <summary>
    /// Update the 3d animation sprite's initial state and return its information.
    /// </summary>
    /// <param name="Additive">Whether the object starts additive.</param>
    /// <returns>Update the 3d animation sprite's initial state and return its information.</returns>
    public new Model.Animation3dInfo SetInitialState(bool? Additive) =>
        this.SetInitialState(new Object3dConfigureOptions { Additive = Additive });

    /// <summary>
    /// Update the 3d animation sprite's initial state and return its information.
    /// </summary>
    /// <param name="Additive">Whether the object starts additive.</param>
    /// <param name="BitmapSize">The texture size used for scale conversion.</param>
    /// <returns>Update the 3d animation sprite's initial state and return its information.</returns>
    public new Model.Animation3dInfo SetInitialState(bool? Additive, List<double> BitmapSize) =>
        this.SetInitialState(new Object3dConfigureOptions { Additive = Additive, BitmapSize = BitmapSize });

    /// <summary>
    /// Update the 3d animation sprite's initial state and return its information.
    /// </summary>
    /// <param name="Additive">Whether the object starts additive.</param>
    /// <param name="BitmapSize">The texture size used for scale conversion.</param>
    /// <param name="Color">The initial tint color.</param>
    /// <returns>Update the 3d animation sprite's initial state and return its information.</returns>
    public new Model.Animation3dInfo SetInitialState(bool? Additive, List<double> BitmapSize, Model.Color4 Color) =>
        this.SetInitialState(new Object3dConfigureOptions { Additive = Additive, BitmapSize = BitmapSize, Color = Color });

    /// <summary>
    /// Update the 3d animation sprite's initial state and return its information.
    /// </summary>
    /// <param name="Additive">Whether the object starts additive.</param>
    /// <param name="BitmapSize">The texture size used for scale conversion.</param>
    /// <param name="Color">The initial tint color.</param>
    /// <param name="CommandSplitThreshold">The command split threshold for `.osb` export.</param>
    /// <returns>Update the 3d animation sprite's initial state and return its information.</returns>
    public new Model.Animation3dInfo SetInitialState(bool? Additive, List<double> BitmapSize, Model.Color4 Color, double? CommandSplitThreshold) =>
        this.SetInitialState(new Object3dConfigureOptions { Additive = Additive, BitmapSize = BitmapSize, Color = Color, CommandSplitThreshold = CommandSplitThreshold });

    /// <summary>
    /// Update the 3d animation sprite's initial state and return its information.
    /// </summary>
    /// <param name="Additive">Whether the object starts additive.</param>
    /// <param name="BitmapSize">The texture size used for scale conversion.</param>
    /// <param name="Color">The initial tint color.</param>
    /// <param name="CommandSplitThreshold">The command split threshold for `.osb` export.</param>
    /// <param name="Dimensions">The object dimensions.</param>
    /// <returns>Update the 3d animation sprite's initial state and return its information.</returns>
    public new Model.Animation3dInfo SetInitialState(bool? Additive, List<double> BitmapSize, Model.Color4 Color, double? CommandSplitThreshold, Model.Vector3 Dimensions) =>
        this.SetInitialState(new Object3dConfigureOptions { Additive = Additive, BitmapSize = BitmapSize, Color = Color, CommandSplitThreshold = CommandSplitThreshold, Dimensions = Dimensions });

    /// <summary>
    /// Update the 3d animation sprite's initial state and return its information.
    /// </summary>
    /// <param name="Additive">Whether the object starts additive.</param>
    /// <param name="BitmapSize">The texture size used for scale conversion.</param>
    /// <param name="Color">The initial tint color.</param>
    /// <param name="CommandSplitThreshold">The command split threshold for `.osb` export.</param>
    /// <param name="Dimensions">The object dimensions.</param>
    /// <param name="DofDisabled">Whether depth-of-field processing is disabled.</param>
    /// <returns>Update the 3d animation sprite's initial state and return its information.</returns>
    public new Model.Animation3dInfo SetInitialState(bool? Additive, List<double> BitmapSize, Model.Color4 Color, double? CommandSplitThreshold, Model.Vector3 Dimensions, bool? DofDisabled) =>
        this.SetInitialState(new Object3dConfigureOptions { Additive = Additive, BitmapSize = BitmapSize, Color = Color, CommandSplitThreshold = CommandSplitThreshold, Dimensions = Dimensions, DofDisabled = DofDisabled });

    /// <summary>
    /// Update the 3d animation sprite's initial state and return its information.
    /// </summary>
    /// <param name="Additive">Whether the object starts additive.</param>
    /// <param name="BitmapSize">The texture size used for scale conversion.</param>
    /// <param name="Color">The initial tint color.</param>
    /// <param name="CommandSplitThreshold">The command split threshold for `.osb` export.</param>
    /// <param name="Dimensions">The object dimensions.</param>
    /// <param name="DofDisabled">Whether depth-of-field processing is disabled.</param>
    /// <param name="DofLevel">The active depth-of-field level.</param>
    /// <returns>Update the 3d animation sprite's initial state and return its information.</returns>
    public new Model.Animation3dInfo SetInitialState(bool? Additive, List<double> BitmapSize, Model.Color4 Color, double? CommandSplitThreshold, Model.Vector3 Dimensions, bool? DofDisabled, int? DofLevel) =>
        this.SetInitialState(new Object3dConfigureOptions { Additive = Additive, BitmapSize = BitmapSize, Color = Color, CommandSplitThreshold = CommandSplitThreshold, Dimensions = Dimensions, DofDisabled = DofDisabled, DofLevel = DofLevel });

    /// <summary>
    /// Update the 3d animation sprite's initial state and return its information.
    /// </summary>
    /// <param name="Additive">Whether the object starts additive.</param>
    /// <param name="BitmapSize">The texture size used for scale conversion.</param>
    /// <param name="Color">The initial tint color.</param>
    /// <param name="CommandSplitThreshold">The command split threshold for `.osb` export.</param>
    /// <param name="Dimensions">The object dimensions.</param>
    /// <param name="DofDisabled">Whether depth-of-field processing is disabled.</param>
    /// <param name="DofLevel">The active depth-of-field level.</param>
    /// <param name="End">The line end keyframes.</param>
    /// <returns>Update the 3d animation sprite's initial state and return its information.</returns>
    public new Model.Animation3dInfo SetInitialState(bool? Additive, List<double> BitmapSize, Model.Color4 Color, double? CommandSplitThreshold, Model.Vector3 Dimensions, bool? DofDisabled, int? DofLevel, List<Model.Keyframe3> End) =>
        this.SetInitialState(new Object3dConfigureOptions { Additive = Additive, BitmapSize = BitmapSize, Color = Color, CommandSplitThreshold = CommandSplitThreshold, Dimensions = Dimensions, DofDisabled = DofDisabled, DofLevel = DofLevel, End = End });

    /// <summary>
    /// Update the 3d animation sprite's initial state and return its information.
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
    /// <returns>Update the 3d animation sprite's initial state and return its information.</returns>
    public new Model.Animation3dInfo SetInitialState(bool? Additive, List<double> BitmapSize, Model.Color4 Color, double? CommandSplitThreshold, Model.Vector3 Dimensions, bool? DofDisabled, int? DofLevel, List<Model.Keyframe3> End, bool? Exclude) =>
        this.SetInitialState(new Object3dConfigureOptions { Additive = Additive, BitmapSize = BitmapSize, Color = Color, CommandSplitThreshold = CommandSplitThreshold, Dimensions = Dimensions, DofDisabled = DofDisabled, DofLevel = DofLevel, End = End, Exclude = Exclude });

    /// <summary>
    /// Update the 3d animation sprite's initial state and return its information.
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
    /// <returns>Update the 3d animation sprite's initial state and return its information.</returns>
    public new Model.Animation3dInfo SetInitialState(bool? Additive, List<double> BitmapSize, Model.Color4 Color, double? CommandSplitThreshold, Model.Vector3 Dimensions, bool? DofDisabled, int? DofLevel, List<Model.Keyframe3> End, bool? Exclude, List<Model.MeshFace> Faces) =>
        this.SetInitialState(new Object3dConfigureOptions { Additive = Additive, BitmapSize = BitmapSize, Color = Color, CommandSplitThreshold = CommandSplitThreshold, Dimensions = Dimensions, DofDisabled = DofDisabled, DofLevel = DofLevel, End = End, Exclude = Exclude, Faces = Faces });

    /// <summary>
    /// Update the 3d animation sprite's initial state and return its information.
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
    /// <returns>Update the 3d animation sprite's initial state and return its information.</returns>
    public new Model.Animation3dInfo SetInitialState(bool? Additive, List<double> BitmapSize, Model.Color4 Color, double? CommandSplitThreshold, Model.Vector3 Dimensions, bool? DofDisabled, int? DofLevel, List<Model.Keyframe3> End, bool? Exclude, List<Model.MeshFace> Faces, Model.OsbLayer? Layer) =>
        this.SetInitialState(new Object3dConfigureOptions { Additive = Additive, BitmapSize = BitmapSize, Color = Color, CommandSplitThreshold = CommandSplitThreshold, Dimensions = Dimensions, DofDisabled = DofDisabled, DofLevel = DofLevel, End = End, Exclude = Exclude, Faces = Faces, Layer = Layer });

    /// <summary>
    /// Update the 3d animation sprite's initial state and return its information.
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
    /// <returns>Update the 3d animation sprite's initial state and return its information.</returns>
    public new Model.Animation3dInfo SetInitialState(bool? Additive, List<double> BitmapSize, Model.Color4 Color, double? CommandSplitThreshold, Model.Vector3 Dimensions, bool? DofDisabled, int? DofLevel, List<Model.Keyframe3> End, bool? Exclude, List<Model.MeshFace> Faces, Model.OsbLayer? Layer, bool? LodDisabled) =>
        this.SetInitialState(new Object3dConfigureOptions { Additive = Additive, BitmapSize = BitmapSize, Color = Color, CommandSplitThreshold = CommandSplitThreshold, Dimensions = Dimensions, DofDisabled = DofDisabled, DofLevel = DofLevel, End = End, Exclude = Exclude, Faces = Faces, Layer = Layer, LodDisabled = LodDisabled });

    /// <summary>
    /// Update the 3d animation sprite's initial state and return its information.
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
    /// <returns>Update the 3d animation sprite's initial state and return its information.</returns>
    public new Model.Animation3dInfo SetInitialState(bool? Additive, List<double> BitmapSize, Model.Color4 Color, double? CommandSplitThreshold, Model.Vector3 Dimensions, bool? DofDisabled, int? DofLevel, List<Model.Keyframe3> End, bool? Exclude, List<Model.MeshFace> Faces, Model.OsbLayer? Layer, bool? LodDisabled, int? LodLevel) =>
        this.SetInitialState(new Object3dConfigureOptions { Additive = Additive, BitmapSize = BitmapSize, Color = Color, CommandSplitThreshold = CommandSplitThreshold, Dimensions = Dimensions, DofDisabled = DofDisabled, DofLevel = DofLevel, End = End, Exclude = Exclude, Faces = Faces, Layer = Layer, LodDisabled = LodDisabled, LodLevel = LodLevel });

    /// <summary>
    /// Update the 3d animation sprite's initial state and return its information.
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
    /// <returns>Update the 3d animation sprite's initial state and return its information.</returns>
    public new Model.Animation3dInfo SetInitialState(bool? Additive, List<double> BitmapSize, Model.Color4 Color, double? CommandSplitThreshold, Model.Vector3 Dimensions, bool? DofDisabled, int? DofLevel, List<Model.Keyframe3> End, bool? Exclude, List<Model.MeshFace> Faces, Model.OsbLayer? Layer, bool? LodDisabled, int? LodLevel, Dictionary<string, string> Materials) =>
        this.SetInitialState(new Object3dConfigureOptions { Additive = Additive, BitmapSize = BitmapSize, Color = Color, CommandSplitThreshold = CommandSplitThreshold, Dimensions = Dimensions, DofDisabled = DofDisabled, DofLevel = DofLevel, End = End, Exclude = Exclude, Faces = Faces, Layer = Layer, LodDisabled = LodDisabled, LodLevel = LodLevel, Materials = Materials });

    /// <summary>
    /// Update the 3d animation sprite's initial state and return its information.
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
    /// <returns>Update the 3d animation sprite's initial state and return its information.</returns>
    public new Model.Animation3dInfo SetInitialState(bool? Additive, List<double> BitmapSize, Model.Color4 Color, double? CommandSplitThreshold, Model.Vector3 Dimensions, bool? DofDisabled, int? DofLevel, List<Model.Keyframe3> End, bool? Exclude, List<Model.MeshFace> Faces, Model.OsbLayer? Layer, bool? LodDisabled, int? LodLevel, Dictionary<string, string> Materials, string Name) =>
        this.SetInitialState(new Object3dConfigureOptions { Additive = Additive, BitmapSize = BitmapSize, Color = Color, CommandSplitThreshold = CommandSplitThreshold, Dimensions = Dimensions, DofDisabled = DofDisabled, DofLevel = DofLevel, End = End, Exclude = Exclude, Faces = Faces, Layer = Layer, LodDisabled = LodDisabled, LodLevel = LodLevel, Materials = Materials, Name = Name });

    /// <summary>
    /// Update the 3d animation sprite's initial state and return its information.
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
    /// <returns>Update the 3d animation sprite's initial state and return its information.</returns>
    public new Model.Animation3dInfo SetInitialState(bool? Additive, List<double> BitmapSize, Model.Color4 Color, double? CommandSplitThreshold, Model.Vector3 Dimensions, bool? DofDisabled, int? DofLevel, List<Model.Keyframe3> End, bool? Exclude, List<Model.MeshFace> Faces, Model.OsbLayer? Layer, bool? LodDisabled, int? LodLevel, Dictionary<string, string> Materials, string Name, double? Opacity) =>
        this.SetInitialState(new Object3dConfigureOptions { Additive = Additive, BitmapSize = BitmapSize, Color = Color, CommandSplitThreshold = CommandSplitThreshold, Dimensions = Dimensions, DofDisabled = DofDisabled, DofLevel = DofLevel, End = End, Exclude = Exclude, Faces = Faces, Layer = Layer, LodDisabled = LodDisabled, LodLevel = LodLevel, Materials = Materials, Name = Name, Opacity = Opacity });

    /// <summary>
    /// Update the 3d animation sprite's initial state and return its information.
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
    /// <returns>Update the 3d animation sprite's initial state and return its information.</returns>
    public new Model.Animation3dInfo SetInitialState(bool? Additive, List<double> BitmapSize, Model.Color4 Color, double? CommandSplitThreshold, Model.Vector3 Dimensions, bool? DofDisabled, int? DofLevel, List<Model.Keyframe3> End, bool? Exclude, List<Model.MeshFace> Faces, Model.OsbLayer? Layer, bool? LodDisabled, int? LodLevel, Dictionary<string, string> Materials, string Name, double? Opacity, Model.Vector4 Orientation) =>
        this.SetInitialState(new Object3dConfigureOptions { Additive = Additive, BitmapSize = BitmapSize, Color = Color, CommandSplitThreshold = CommandSplitThreshold, Dimensions = Dimensions, DofDisabled = DofDisabled, DofLevel = DofLevel, End = End, Exclude = Exclude, Faces = Faces, Layer = Layer, LodDisabled = LodDisabled, LodLevel = LodLevel, Materials = Materials, Name = Name, Opacity = Opacity, Orientation = Orientation });

    /// <summary>
    /// Update the 3d animation sprite's initial state and return its information.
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
    /// <returns>Update the 3d animation sprite's initial state and return its information.</returns>
    public new Model.Animation3dInfo SetInitialState(bool? Additive, List<double> BitmapSize, Model.Color4 Color, double? CommandSplitThreshold, Model.Vector3 Dimensions, bool? DofDisabled, int? DofLevel, List<Model.Keyframe3> End, bool? Exclude, List<Model.MeshFace> Faces, Model.OsbLayer? Layer, bool? LodDisabled, int? LodLevel, Dictionary<string, string> Materials, string Name, double? Opacity, Model.Vector4 Orientation, int? Origin) =>
        this.SetInitialState(new Object3dConfigureOptions { Additive = Additive, BitmapSize = BitmapSize, Color = Color, CommandSplitThreshold = CommandSplitThreshold, Dimensions = Dimensions, DofDisabled = DofDisabled, DofLevel = DofLevel, End = End, Exclude = Exclude, Faces = Faces, Layer = Layer, LodDisabled = LodDisabled, LodLevel = LodLevel, Materials = Materials, Name = Name, Opacity = Opacity, Orientation = Orientation, Origin = Origin });

    /// <summary>
    /// Update the 3d animation sprite's initial state and return its information.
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
    /// <returns>Update the 3d animation sprite's initial state and return its information.</returns>
    public new Model.Animation3dInfo SetInitialState(bool? Additive, List<double> BitmapSize, Model.Color4 Color, double? CommandSplitThreshold, Model.Vector3 Dimensions, bool? DofDisabled, int? DofLevel, List<Model.Keyframe3> End, bool? Exclude, List<Model.MeshFace> Faces, Model.OsbLayer? Layer, bool? LodDisabled, int? LodLevel, Dictionary<string, string> Materials, string Name, double? Opacity, Model.Vector4 Orientation, int? Origin, Model.Vector3 Pivot) =>
        this.SetInitialState(new Object3dConfigureOptions { Additive = Additive, BitmapSize = BitmapSize, Color = Color, CommandSplitThreshold = CommandSplitThreshold, Dimensions = Dimensions, DofDisabled = DofDisabled, DofLevel = DofLevel, End = End, Exclude = Exclude, Faces = Faces, Layer = Layer, LodDisabled = LodDisabled, LodLevel = LodLevel, Materials = Materials, Name = Name, Opacity = Opacity, Orientation = Orientation, Origin = Origin, Pivot = Pivot });

    /// <summary>
    /// Update the 3d animation sprite's initial state and return its information.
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
    /// <returns>Update the 3d animation sprite's initial state and return its information.</returns>
    public new Model.Animation3dInfo SetInitialState(bool? Additive, List<double> BitmapSize, Model.Color4 Color, double? CommandSplitThreshold, Model.Vector3 Dimensions, bool? DofDisabled, int? DofLevel, List<Model.Keyframe3> End, bool? Exclude, List<Model.MeshFace> Faces, Model.OsbLayer? Layer, bool? LodDisabled, int? LodLevel, Dictionary<string, string> Materials, string Name, double? Opacity, Model.Vector4 Orientation, int? Origin, Model.Vector3 Pivot, List<List<Model.Keyframe3>> Points) =>
        this.SetInitialState(new Object3dConfigureOptions { Additive = Additive, BitmapSize = BitmapSize, Color = Color, CommandSplitThreshold = CommandSplitThreshold, Dimensions = Dimensions, DofDisabled = DofDisabled, DofLevel = DofLevel, End = End, Exclude = Exclude, Faces = Faces, Layer = Layer, LodDisabled = LodDisabled, LodLevel = LodLevel, Materials = Materials, Name = Name, Opacity = Opacity, Orientation = Orientation, Origin = Origin, Pivot = Pivot, Points = Points });

    /// <summary>
    /// Update the 3d animation sprite's initial state and return its information.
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
    /// <returns>Update the 3d animation sprite's initial state and return its information.</returns>
    public new Model.Animation3dInfo SetInitialState(bool? Additive, List<double> BitmapSize, Model.Color4 Color, double? CommandSplitThreshold, Model.Vector3 Dimensions, bool? DofDisabled, int? DofLevel, List<Model.Keyframe3> End, bool? Exclude, List<Model.MeshFace> Faces, Model.OsbLayer? Layer, bool? LodDisabled, int? LodLevel, Dictionary<string, string> Materials, string Name, double? Opacity, Model.Vector4 Orientation, int? Origin, Model.Vector3 Pivot, List<List<Model.Keyframe3>> Points, Model.Vector3 Position) =>
        this.SetInitialState(new Object3dConfigureOptions { Additive = Additive, BitmapSize = BitmapSize, Color = Color, CommandSplitThreshold = CommandSplitThreshold, Dimensions = Dimensions, DofDisabled = DofDisabled, DofLevel = DofLevel, End = End, Exclude = Exclude, Faces = Faces, Layer = Layer, LodDisabled = LodDisabled, LodLevel = LodLevel, Materials = Materials, Name = Name, Opacity = Opacity, Orientation = Orientation, Origin = Origin, Pivot = Pivot, Points = Points, Position = Position });

    /// <summary>
    /// Update the 3d animation sprite's initial state and return its information.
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
    /// <returns>Update the 3d animation sprite's initial state and return its information.</returns>
    public new Model.Animation3dInfo SetInitialState(bool? Additive, List<double> BitmapSize, Model.Color4 Color, double? CommandSplitThreshold, Model.Vector3 Dimensions, bool? DofDisabled, int? DofLevel, List<Model.Keyframe3> End, bool? Exclude, List<Model.MeshFace> Faces, Model.OsbLayer? Layer, bool? LodDisabled, int? LodLevel, Dictionary<string, string> Materials, string Name, double? Opacity, Model.Vector4 Orientation, int? Origin, Model.Vector3 Pivot, List<List<Model.Keyframe3>> Points, Model.Vector3 Position, Model.Vector3 Rotation) =>
        this.SetInitialState(new Object3dConfigureOptions { Additive = Additive, BitmapSize = BitmapSize, Color = Color, CommandSplitThreshold = CommandSplitThreshold, Dimensions = Dimensions, DofDisabled = DofDisabled, DofLevel = DofLevel, End = End, Exclude = Exclude, Faces = Faces, Layer = Layer, LodDisabled = LodDisabled, LodLevel = LodLevel, Materials = Materials, Name = Name, Opacity = Opacity, Orientation = Orientation, Origin = Origin, Pivot = Pivot, Points = Points, Position = Position, Rotation = Rotation });

    /// <summary>
    /// Update the 3d animation sprite's initial state and return its information.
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
    /// <returns>Update the 3d animation sprite's initial state and return its information.</returns>
    public new Model.Animation3dInfo SetInitialState(bool? Additive, List<double> BitmapSize, Model.Color4 Color, double? CommandSplitThreshold, Model.Vector3 Dimensions, bool? DofDisabled, int? DofLevel, List<Model.Keyframe3> End, bool? Exclude, List<Model.MeshFace> Faces, Model.OsbLayer? Layer, bool? LodDisabled, int? LodLevel, Dictionary<string, string> Materials, string Name, double? Opacity, Model.Vector4 Orientation, int? Origin, Model.Vector3 Pivot, List<List<Model.Keyframe3>> Points, Model.Vector3 Position, Model.Vector3 Rotation, double? RotationX) =>
        this.SetInitialState(new Object3dConfigureOptions { Additive = Additive, BitmapSize = BitmapSize, Color = Color, CommandSplitThreshold = CommandSplitThreshold, Dimensions = Dimensions, DofDisabled = DofDisabled, DofLevel = DofLevel, End = End, Exclude = Exclude, Faces = Faces, Layer = Layer, LodDisabled = LodDisabled, LodLevel = LodLevel, Materials = Materials, Name = Name, Opacity = Opacity, Orientation = Orientation, Origin = Origin, Pivot = Pivot, Points = Points, Position = Position, Rotation = Rotation, RotationX = RotationX });

    /// <summary>
    /// Update the 3d animation sprite's initial state and return its information.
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
    /// <returns>Update the 3d animation sprite's initial state and return its information.</returns>
    public new Model.Animation3dInfo SetInitialState(bool? Additive, List<double> BitmapSize, Model.Color4 Color, double? CommandSplitThreshold, Model.Vector3 Dimensions, bool? DofDisabled, int? DofLevel, List<Model.Keyframe3> End, bool? Exclude, List<Model.MeshFace> Faces, Model.OsbLayer? Layer, bool? LodDisabled, int? LodLevel, Dictionary<string, string> Materials, string Name, double? Opacity, Model.Vector4 Orientation, int? Origin, Model.Vector3 Pivot, List<List<Model.Keyframe3>> Points, Model.Vector3 Position, Model.Vector3 Rotation, double? RotationX, double? RotationY) =>
        this.SetInitialState(new Object3dConfigureOptions { Additive = Additive, BitmapSize = BitmapSize, Color = Color, CommandSplitThreshold = CommandSplitThreshold, Dimensions = Dimensions, DofDisabled = DofDisabled, DofLevel = DofLevel, End = End, Exclude = Exclude, Faces = Faces, Layer = Layer, LodDisabled = LodDisabled, LodLevel = LodLevel, Materials = Materials, Name = Name, Opacity = Opacity, Orientation = Orientation, Origin = Origin, Pivot = Pivot, Points = Points, Position = Position, Rotation = Rotation, RotationX = RotationX, RotationY = RotationY });

    /// <summary>
    /// Update the 3d animation sprite's initial state and return its information.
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
    /// <returns>Update the 3d animation sprite's initial state and return its information.</returns>
    public new Model.Animation3dInfo SetInitialState(bool? Additive, List<double> BitmapSize, Model.Color4 Color, double? CommandSplitThreshold, Model.Vector3 Dimensions, bool? DofDisabled, int? DofLevel, List<Model.Keyframe3> End, bool? Exclude, List<Model.MeshFace> Faces, Model.OsbLayer? Layer, bool? LodDisabled, int? LodLevel, Dictionary<string, string> Materials, string Name, double? Opacity, Model.Vector4 Orientation, int? Origin, Model.Vector3 Pivot, List<List<Model.Keyframe3>> Points, Model.Vector3 Position, Model.Vector3 Rotation, double? RotationX, double? RotationY, double? RotationZ) =>
        this.SetInitialState(new Object3dConfigureOptions { Additive = Additive, BitmapSize = BitmapSize, Color = Color, CommandSplitThreshold = CommandSplitThreshold, Dimensions = Dimensions, DofDisabled = DofDisabled, DofLevel = DofLevel, End = End, Exclude = Exclude, Faces = Faces, Layer = Layer, LodDisabled = LodDisabled, LodLevel = LodLevel, Materials = Materials, Name = Name, Opacity = Opacity, Orientation = Orientation, Origin = Origin, Pivot = Pivot, Points = Points, Position = Position, Rotation = Rotation, RotationX = RotationX, RotationY = RotationY, RotationZ = RotationZ });

    /// <summary>
    /// Update the 3d animation sprite's initial state and return its information.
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
    /// <returns>Update the 3d animation sprite's initial state and return its information.</returns>
    public new Model.Animation3dInfo SetInitialState(bool? Additive, List<double> BitmapSize, Model.Color4 Color, double? CommandSplitThreshold, Model.Vector3 Dimensions, bool? DofDisabled, int? DofLevel, List<Model.Keyframe3> End, bool? Exclude, List<Model.MeshFace> Faces, Model.OsbLayer? Layer, bool? LodDisabled, int? LodLevel, Dictionary<string, string> Materials, string Name, double? Opacity, Model.Vector4 Orientation, int? Origin, Model.Vector3 Pivot, List<List<Model.Keyframe3>> Points, Model.Vector3 Position, Model.Vector3 Rotation, double? RotationX, double? RotationY, double? RotationZ, Model.Vector3 Scale) =>
        this.SetInitialState(new Object3dConfigureOptions { Additive = Additive, BitmapSize = BitmapSize, Color = Color, CommandSplitThreshold = CommandSplitThreshold, Dimensions = Dimensions, DofDisabled = DofDisabled, DofLevel = DofLevel, End = End, Exclude = Exclude, Faces = Faces, Layer = Layer, LodDisabled = LodDisabled, LodLevel = LodLevel, Materials = Materials, Name = Name, Opacity = Opacity, Orientation = Orientation, Origin = Origin, Pivot = Pivot, Points = Points, Position = Position, Rotation = Rotation, RotationX = RotationX, RotationY = RotationY, RotationZ = RotationZ, Scale = Scale });

    /// <summary>
    /// Update the 3d animation sprite's initial state and return its information.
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
    /// <returns>Update the 3d animation sprite's initial state and return its information.</returns>
    public new Model.Animation3dInfo SetInitialState(bool? Additive, List<double> BitmapSize, Model.Color4 Color, double? CommandSplitThreshold, Model.Vector3 Dimensions, bool? DofDisabled, int? DofLevel, List<Model.Keyframe3> End, bool? Exclude, List<Model.MeshFace> Faces, Model.OsbLayer? Layer, bool? LodDisabled, int? LodLevel, Dictionary<string, string> Materials, string Name, double? Opacity, Model.Vector4 Orientation, int? Origin, Model.Vector3 Pivot, List<List<Model.Keyframe3>> Points, Model.Vector3 Position, Model.Vector3 Rotation, double? RotationX, double? RotationY, double? RotationZ, Model.Vector3 Scale, List<Model.Keyframe3> Start) =>
        this.SetInitialState(new Object3dConfigureOptions { Additive = Additive, BitmapSize = BitmapSize, Color = Color, CommandSplitThreshold = CommandSplitThreshold, Dimensions = Dimensions, DofDisabled = DofDisabled, DofLevel = DofLevel, End = End, Exclude = Exclude, Faces = Faces, Layer = Layer, LodDisabled = LodDisabled, LodLevel = LodLevel, Materials = Materials, Name = Name, Opacity = Opacity, Orientation = Orientation, Origin = Origin, Pivot = Pivot, Points = Points, Position = Position, Rotation = Rotation, RotationX = RotationX, RotationY = RotationY, RotationZ = RotationZ, Scale = Scale, Start = Start });

    /// <summary>
    /// Update the 3d animation sprite's initial state and return its information.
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
    /// <returns>Update the 3d animation sprite's initial state and return its information.</returns>
    public new Model.Animation3dInfo SetInitialState(bool? Additive, List<double> BitmapSize, Model.Color4 Color, double? CommandSplitThreshold, Model.Vector3 Dimensions, bool? DofDisabled, int? DofLevel, List<Model.Keyframe3> End, bool? Exclude, List<Model.MeshFace> Faces, Model.OsbLayer? Layer, bool? LodDisabled, int? LodLevel, Dictionary<string, string> Materials, string Name, double? Opacity, Model.Vector4 Orientation, int? Origin, Model.Vector3 Pivot, List<List<Model.Keyframe3>> Points, Model.Vector3 Position, Model.Vector3 Rotation, double? RotationX, double? RotationY, double? RotationZ, Model.Vector3 Scale, List<Model.Keyframe3> Start, string TexturePath) =>
        this.SetInitialState(new Object3dConfigureOptions { Additive = Additive, BitmapSize = BitmapSize, Color = Color, CommandSplitThreshold = CommandSplitThreshold, Dimensions = Dimensions, DofDisabled = DofDisabled, DofLevel = DofLevel, End = End, Exclude = Exclude, Faces = Faces, Layer = Layer, LodDisabled = LodDisabled, LodLevel = LodLevel, Materials = Materials, Name = Name, Opacity = Opacity, Orientation = Orientation, Origin = Origin, Pivot = Pivot, Points = Points, Position = Position, Rotation = Rotation, RotationX = RotationX, RotationY = RotationY, RotationZ = RotationZ, Scale = Scale, Start = Start, TexturePath = TexturePath });

    /// <summary>
    /// Update the 3d animation sprite's initial state and return its information.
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
    /// <returns>Update the 3d animation sprite's initial state and return its information.</returns>
    public new Model.Animation3dInfo SetInitialState(bool? Additive, List<double> BitmapSize, Model.Color4 Color, double? CommandSplitThreshold, Model.Vector3 Dimensions, bool? DofDisabled, int? DofLevel, List<Model.Keyframe3> End, bool? Exclude, List<Model.MeshFace> Faces, Model.OsbLayer? Layer, bool? LodDisabled, int? LodLevel, Dictionary<string, string> Materials, string Name, double? Opacity, Model.Vector4 Orientation, int? Origin, Model.Vector3 Pivot, List<List<Model.Keyframe3>> Points, Model.Vector3 Position, Model.Vector3 Rotation, double? RotationX, double? RotationY, double? RotationZ, Model.Vector3 Scale, List<Model.Keyframe3> Start, string TexturePath, List<Model.Keyframe1> Thickness) =>
        this.SetInitialState(new Object3dConfigureOptions { Additive = Additive, BitmapSize = BitmapSize, Color = Color, CommandSplitThreshold = CommandSplitThreshold, Dimensions = Dimensions, DofDisabled = DofDisabled, DofLevel = DofLevel, End = End, Exclude = Exclude, Faces = Faces, Layer = Layer, LodDisabled = LodDisabled, LodLevel = LodLevel, Materials = Materials, Name = Name, Opacity = Opacity, Orientation = Orientation, Origin = Origin, Pivot = Pivot, Points = Points, Position = Position, Rotation = Rotation, RotationX = RotationX, RotationY = RotationY, RotationZ = RotationZ, Scale = Scale, Start = Start, TexturePath = TexturePath, Thickness = Thickness });

    /// <summary>
    /// Update the 3d animation sprite's initial state and return its information.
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
    /// <returns>Update the 3d animation sprite's initial state and return its information.</returns>
    public new Model.Animation3dInfo SetInitialState(bool? Additive, List<double> BitmapSize, Model.Color4 Color, double? CommandSplitThreshold, Model.Vector3 Dimensions, bool? DofDisabled, int? DofLevel, List<Model.Keyframe3> End, bool? Exclude, List<Model.MeshFace> Faces, Model.OsbLayer? Layer, bool? LodDisabled, int? LodLevel, Dictionary<string, string> Materials, string Name, double? Opacity, Model.Vector4 Orientation, int? Origin, Model.Vector3 Pivot, List<List<Model.Keyframe3>> Points, Model.Vector3 Position, Model.Vector3 Rotation, double? RotationX, double? RotationY, double? RotationZ, Model.Vector3 Scale, List<Model.Keyframe3> Start, string TexturePath, List<Model.Keyframe1> Thickness, List<Model.Vector3> Vertices) =>
        this.SetInitialState(new Object3dConfigureOptions { Additive = Additive, BitmapSize = BitmapSize, Color = Color, CommandSplitThreshold = CommandSplitThreshold, Dimensions = Dimensions, DofDisabled = DofDisabled, DofLevel = DofLevel, End = End, Exclude = Exclude, Faces = Faces, Layer = Layer, LodDisabled = LodDisabled, LodLevel = LodLevel, Materials = Materials, Name = Name, Opacity = Opacity, Orientation = Orientation, Origin = Origin, Pivot = Pivot, Points = Points, Position = Position, Rotation = Rotation, RotationX = RotationX, RotationY = RotationY, RotationZ = RotationZ, Scale = Scale, Start = Start, TexturePath = TexturePath, Thickness = Thickness, Vertices = Vertices });

    /// <summary>
    /// Update the 3d animation sprite's initial state and return its information.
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
    /// <returns>Update the 3d animation sprite's initial state and return its information.</returns>
    public new Model.Animation3dInfo SetInitialState(bool? Additive, List<double> BitmapSize, Model.Color4 Color, double? CommandSplitThreshold, Model.Vector3 Dimensions, bool? DofDisabled, int? DofLevel, List<Model.Keyframe3> End, bool? Exclude, List<Model.MeshFace> Faces, Model.OsbLayer? Layer, bool? LodDisabled, int? LodLevel, Dictionary<string, string> Materials, string Name, double? Opacity, Model.Vector4 Orientation, int? Origin, Model.Vector3 Pivot, List<List<Model.Keyframe3>> Points, Model.Vector3 Position, Model.Vector3 Rotation, double? RotationX, double? RotationY, double? RotationZ, Model.Vector3 Scale, List<Model.Keyframe3> Start, string TexturePath, List<Model.Keyframe1> Thickness, List<Model.Vector3> Vertices, double? ZDepth) =>
        this.SetInitialState(new Object3dConfigureOptions { Additive = Additive, BitmapSize = BitmapSize, Color = Color, CommandSplitThreshold = CommandSplitThreshold, Dimensions = Dimensions, DofDisabled = DofDisabled, DofLevel = DofLevel, End = End, Exclude = Exclude, Faces = Faces, Layer = Layer, LodDisabled = LodDisabled, LodLevel = LodLevel, Materials = Materials, Name = Name, Opacity = Opacity, Orientation = Orientation, Origin = Origin, Pivot = Pivot, Points = Points, Position = Position, Rotation = Rotation, RotationX = RotationX, RotationY = RotationY, RotationZ = RotationZ, Scale = Scale, Start = Start, TexturePath = TexturePath, Thickness = Thickness, Vertices = Vertices, ZDepth = ZDepth });

    /// <summary>
    /// Update the 3d animation sprite's initial state and return its information.
    /// </summary>
    /// <param name="options">Update a 3D object's initial state and flags.</param>
    /// <returns>Update the 3d animation sprite's initial state and return its information.</returns>
    public new Model.Animation3dInfo SetInitialState(Object3dConfigureOptions options) => (new Animation3dAPI(ClientSessions.Transport(ClientConfiguration), ClientSessions.Transport(ClientConfiguration), ClientConfiguration)).SetInitialState(new Model.Object3dConfigureRequest(options.Additive, options.BitmapSize, options.Color, options.CommandSplitThreshold, options.Dimensions, options.DofDisabled, options.DofLevel, options.End, options.Exclude, options.Faces, options.Layer, options.LodDisabled, options.LodLevel, options.Materials, options.Name, BindModel<Model.Object3d>(this.RawValue), options.Opacity, options.Orientation, options.Origin, options.Pivot, options.Points, options.Position, options.Rotation, options.RotationX, options.RotationY, options.RotationZ, options.Scale, options.Start, options.TexturePath, options.Thickness, options.Vertices, options.ZDepth));

    /// <summary>
    /// Sample the 3d animation sprite's state at a time.
    /// </summary>
    /// <param name="Time">The sample time in milliseconds.</param>
    /// <returns>Sample the 3d animation sprite's state at a time.</returns>
    public new Model.Animation3dState StateAt(double Time) =>
        this.StateAt(new Object3dStateOptions { Time = Time });

    /// <summary>
    /// Sample the 3d animation sprite's state at a time.
    /// </summary>
    /// <param name="options">A request to sample a 3D node.</param>
    /// <returns>Sample the 3d animation sprite's state at a time.</returns>
    public new Model.Animation3dState StateAt(Object3dStateOptions options) => (new Animation3dAPI(ClientSessions.Transport(ClientConfiguration), ClientSessions.Transport(ClientConfiguration), ClientConfiguration)).StateAt(new Model.Object3dStateRequest(BindModel<Model.Node3d>(this.RawValue), options.Time));
}
