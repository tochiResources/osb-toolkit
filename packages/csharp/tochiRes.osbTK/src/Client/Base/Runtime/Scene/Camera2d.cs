#nullable disable
#pragma warning disable CS0108, CS0109, CS0114
using System;
using tochiRes.osbTK.Api;
using tochiRes.osbTK.Client;
using tochiRes.osbTK.Model;
using Model = tochiRes.osbTK.Model;


namespace tochiRes.osbTK.Client.Base.Runtime;

/// <summary>
/// The abstract OsbClient `Camera2d` base client.
/// </summary>
public abstract class Camera2d : Node2d
{
    private readonly Camera2dAPI api;

    /// <summary>
    /// Creates a new abstract `Camera2d` base client.
    /// </summary>
    protected Camera2d(Configuration configuration, Camera2dAPI api, object value = null) : base(configuration, null, value)
    {
        ClientConfiguration = configuration;
        this.api = api;
        RawValue = value ?? new Model.Camera2d();
    }

    /// <summary>
    /// Sample a 2D camera's position, zoom and rotation at a time.
    /// </summary>
    /// <param name="Time">The sample time in milliseconds.</param>
    /// <returns>The sampled 2D camera</returns>
    public Model.Camera2dState StateAt(double Time) =>
        this.StateAt(new Camera2dStateOptions { Time = Time });

    /// <summary>
    /// Sample a 2D camera's position, zoom and rotation at a time.
    /// </summary>
    /// <param name="options">A request to sample a 2D camera.</param>
    /// <returns>The sampled 2D camera</returns>
    public Model.Camera2dState StateAt(Camera2dStateOptions options) => (new Camera2dAPI(ClientSessions.Transport(ClientConfiguration), ClientSessions.Transport(ClientConfiguration), ClientConfiguration)).StateAt(new Model.Camera2dStateRequest(BindModel<Model.Camera2d>(this.RawValue), options.Time));

    /// <summary>
    /// Sample the 2d camera's anchor at a time.
    /// </summary>
    /// <param name="Time">The sample time in milliseconds.</param>
    /// <returns>Sample the 2d camera's anchor at a time.</returns>
    public Model.Vector2 AnchorAt(double Time) =>
        this.AnchorAt(new Camera2dTimeOptions { Time = Time });

    /// <summary>
    /// Sample the 2d camera's anchor at a time.
    /// </summary>
    /// <param name="options">A 2D camera time request.</param>
    /// <returns>Sample the 2d camera's anchor at a time.</returns>
    public Model.Vector2 AnchorAt(Camera2dTimeOptions options) => (new Camera2dAPI(ClientSessions.Transport(ClientConfiguration), ClientSessions.Transport(ClientConfiguration), ClientConfiguration)).AnchorAt(new Model.Camera2dTimeRequest(BindModel<Model.Camera2d>(this.RawValue), options.Time)).Value;

    /// <summary>
    /// Sample the 2d camera's color at a time.
    /// </summary>
    /// <param name="Time">The sample time in milliseconds.</param>
    /// <returns>Sample the 2d camera's color at a time.</returns>
    public Model.Color4 ColorAt(double Time) =>
        this.ColorAt(new Camera2dTimeOptions { Time = Time });

    /// <summary>
    /// Sample the 2d camera's color at a time.
    /// </summary>
    /// <param name="options">A 2D camera time request.</param>
    /// <returns>Sample the 2d camera's color at a time.</returns>
    public Model.Color4 ColorAt(Camera2dTimeOptions options) => (new Camera2dAPI(ClientSessions.Transport(ClientConfiguration), ClientSessions.Transport(ClientConfiguration), ClientConfiguration)).ColorAt(new Model.Camera2dTimeRequest(BindModel<Model.Camera2d>(this.RawValue), options.Time)).Value;

    /// <summary>
    /// Configure the 2d camera's state and return its information.
    /// </summary>
    /// <param name="options">Update a 2D object's initial state and flags.</param>
    /// <returns>Configure the 2d camera's state and return its information.</returns>
    public new Model.Camera2dInfo Configure(Object2dConfigureOptions options) => (new Camera2dAPI(ClientSessions.Transport(ClientConfiguration), ClientSessions.Transport(ClientConfiguration), ClientConfiguration)).Configure(new Model.Object2dConfigureRequest(options.Additive, options.Anchor, options.BitmapSize, options.Color, options.CommandSplitThreshold, options.DofDisabled, options.DofLevel, options.End, options.Exclude, options.Faces, options.FlipH, options.FlipV, options.Layer, options.LodDisabled, options.LodLevel, options.Materials, options.Name, BindModel<Model.Object2d>(this.RawValue), options.Opacity, options.Origin, options.Points, options.Position, options.Rotation, options.Scale, options.Start, options.TexturePath, options.Thickness, options.Vertices));

    /// <summary>
    /// Sample depth-of-field opacity and blur for a 2d camera distance.
    /// </summary>
    /// <param name="Distance">The distance in world units.</param>
    /// <returns>Sample depth-of-field opacity and blur for a 2d camera distance.</returns>
    public Model.WorldDofResult DofAt(double Distance) =>
        this.DofAt(new Camera2dDistanceOptions { Distance = Distance });

    /// <summary>
    /// Sample depth-of-field opacity and blur for a 2d camera distance.
    /// </summary>
    /// <param name="options">A 2D camera distance query for DOF/LOD sampling.</param>
    /// <returns>Sample depth-of-field opacity and blur for a 2d camera distance.</returns>
    public Model.WorldDofResult DofAt(Camera2dDistanceOptions options) => (new Camera2dAPI(ClientSessions.Transport(ClientConfiguration), ClientSessions.Transport(ClientConfiguration), ClientConfiguration)).DofAt(new Model.Camera2dDistanceRequest(BindModel<Model.Camera2d>(this.RawValue), options.Distance));

    /// <summary>
    /// Return the 2d camera's identity, transform and projection information.
    /// </summary>
    /// <returns>Return the 2d camera's identity, transform and projection information.</returns>
    public Model.Camera2dInfo Info() => (new Camera2dAPI(ClientSessions.Transport(ClientConfiguration), ClientSessions.Transport(ClientConfiguration), ClientConfiguration)).Info(new Model.Camera2dRequest(BindModel<Model.Camera2d>(this.RawValue)));

    /// <summary>
    /// Select the 2d camera LOD level for a distance.
    /// </summary>
    /// <param name="Distance">The distance in world units.</param>
    /// <returns>Select the 2d camera LOD level for a distance.</returns>
    public Model.LodSampleResult LodAt(double Distance) =>
        this.LodAt(new Camera2dDistanceOptions { Distance = Distance });

    /// <summary>
    /// Select the 2d camera LOD level for a distance.
    /// </summary>
    /// <param name="options">A 2D camera distance query for DOF/LOD sampling.</param>
    /// <returns>Select the 2d camera LOD level for a distance.</returns>
    public Model.LodSampleResult LodAt(Camera2dDistanceOptions options) => (new Camera2dAPI(ClientSessions.Transport(ClientConfiguration), ClientSessions.Transport(ClientConfiguration), ClientConfiguration)).LodAt(new Model.Camera2dDistanceRequest(BindModel<Model.Camera2d>(this.RawValue), options.Distance));

    /// <summary>
    /// Sample the 2d camera's opacity at a time.
    /// </summary>
    /// <param name="Time">The sample time in milliseconds.</param>
    /// <returns>Sample the 2d camera's opacity at a time.</returns>
    public double OpacityAt(double Time) =>
        this.OpacityAt(new Camera2dTimeOptions { Time = Time });

    /// <summary>
    /// Sample the 2d camera's opacity at a time.
    /// </summary>
    /// <param name="options">A 2D camera time request.</param>
    /// <returns>Sample the 2d camera's opacity at a time.</returns>
    public double OpacityAt(Camera2dTimeOptions options) => (new Camera2dAPI(ClientSessions.Transport(ClientConfiguration), ClientSessions.Transport(ClientConfiguration), ClientConfiguration)).OpacityAt(new Model.Camera2dTimeRequest(BindModel<Model.Camera2d>(this.RawValue), options.Time)).Value;

    /// <summary>
    /// Sample the 2d camera's position at a time.
    /// </summary>
    /// <param name="Time">The sample time in milliseconds.</param>
    /// <returns>Sample the 2d camera's position at a time.</returns>
    public Model.Vector2 PositionAt(double Time) =>
        this.PositionAt(new Camera2dTimeOptions { Time = Time });

    /// <summary>
    /// Sample the 2d camera's position at a time.
    /// </summary>
    /// <param name="options">A 2D camera time request.</param>
    /// <returns>Sample the 2d camera's position at a time.</returns>
    public Model.Vector2 PositionAt(Camera2dTimeOptions options) => (new Camera2dAPI(ClientSessions.Transport(ClientConfiguration), ClientSessions.Transport(ClientConfiguration), ClientConfiguration)).PositionAt(new Model.Camera2dTimeRequest(BindModel<Model.Camera2d>(this.RawValue), options.Time)).Value;

    /// <summary>
    /// Sample the 2d camera's rotation at a time.
    /// </summary>
    /// <param name="Time">The sample time in milliseconds.</param>
    /// <returns>Sample the 2d camera's rotation at a time.</returns>
    public double RotationAt(double Time) =>
        this.RotationAt(new Camera2dTimeOptions { Time = Time });

    /// <summary>
    /// Sample the 2d camera's rotation at a time.
    /// </summary>
    /// <param name="options">A 2D camera time request.</param>
    /// <returns>Sample the 2d camera's rotation at a time.</returns>
    public double RotationAt(Camera2dTimeOptions options) => (new Camera2dAPI(ClientSessions.Transport(ClientConfiguration), ClientSessions.Transport(ClientConfiguration), ClientConfiguration)).RotationAt(new Model.Camera2dTimeRequest(BindModel<Model.Camera2d>(this.RawValue), options.Time)).Value;

    /// <summary>
    /// Update the 2d camera's initial state and return its information.
    /// </summary>
    /// <returns>Update the 2d camera's initial state and return its information.</returns>
    public new Model.Camera2dInfo SetInitialState() =>
        this.SetInitialState(new Object2dConfigureOptions {  });

    /// <summary>
    /// Update the 2d camera's initial state and return its information.
    /// </summary>
    /// <param name="Additive">Whether the sprite starts additive.</param>
    /// <returns>Update the 2d camera's initial state and return its information.</returns>
    public new Model.Camera2dInfo SetInitialState(bool? Additive) =>
        this.SetInitialState(new Object2dConfigureOptions { Additive = Additive });

    /// <summary>
    /// Update the 2d camera's initial state and return its information.
    /// </summary>
    /// <param name="Additive">Whether the sprite starts additive.</param>
    /// <param name="Anchor">The initial anchor offset.</param>
    /// <returns>Update the 2d camera's initial state and return its information.</returns>
    public new Model.Camera2dInfo SetInitialState(bool? Additive, Model.Vector2 Anchor) =>
        this.SetInitialState(new Object2dConfigureOptions { Additive = Additive, Anchor = Anchor });

    /// <summary>
    /// Update the 2d camera's initial state and return its information.
    /// </summary>
    /// <param name="Additive">Whether the sprite starts additive.</param>
    /// <param name="Anchor">The initial anchor offset.</param>
    /// <param name="BitmapSize">The texture size used for scale conversion.</param>
    /// <returns>Update the 2d camera's initial state and return its information.</returns>
    public new Model.Camera2dInfo SetInitialState(bool? Additive, Model.Vector2 Anchor, List<double> BitmapSize) =>
        this.SetInitialState(new Object2dConfigureOptions { Additive = Additive, Anchor = Anchor, BitmapSize = BitmapSize });

    /// <summary>
    /// Update the 2d camera's initial state and return its information.
    /// </summary>
    /// <param name="Additive">Whether the sprite starts additive.</param>
    /// <param name="Anchor">The initial anchor offset.</param>
    /// <param name="BitmapSize">The texture size used for scale conversion.</param>
    /// <param name="Color">The initial tint color.</param>
    /// <returns>Update the 2d camera's initial state and return its information.</returns>
    public new Model.Camera2dInfo SetInitialState(bool? Additive, Model.Vector2 Anchor, List<double> BitmapSize, Model.Color4 Color) =>
        this.SetInitialState(new Object2dConfigureOptions { Additive = Additive, Anchor = Anchor, BitmapSize = BitmapSize, Color = Color });

    /// <summary>
    /// Update the 2d camera's initial state and return its information.
    /// </summary>
    /// <param name="Additive">Whether the sprite starts additive.</param>
    /// <param name="Anchor">The initial anchor offset.</param>
    /// <param name="BitmapSize">The texture size used for scale conversion.</param>
    /// <param name="Color">The initial tint color.</param>
    /// <param name="CommandSplitThreshold">The command split threshold for `.osb` export.</param>
    /// <returns>Update the 2d camera's initial state and return its information.</returns>
    public new Model.Camera2dInfo SetInitialState(bool? Additive, Model.Vector2 Anchor, List<double> BitmapSize, Model.Color4 Color, double? CommandSplitThreshold) =>
        this.SetInitialState(new Object2dConfigureOptions { Additive = Additive, Anchor = Anchor, BitmapSize = BitmapSize, Color = Color, CommandSplitThreshold = CommandSplitThreshold });

    /// <summary>
    /// Update the 2d camera's initial state and return its information.
    /// </summary>
    /// <param name="Additive">Whether the sprite starts additive.</param>
    /// <param name="Anchor">The initial anchor offset.</param>
    /// <param name="BitmapSize">The texture size used for scale conversion.</param>
    /// <param name="Color">The initial tint color.</param>
    /// <param name="CommandSplitThreshold">The command split threshold for `.osb` export.</param>
    /// <param name="DofDisabled">Whether depth-of-field processing is disabled.</param>
    /// <returns>Update the 2d camera's initial state and return its information.</returns>
    public new Model.Camera2dInfo SetInitialState(bool? Additive, Model.Vector2 Anchor, List<double> BitmapSize, Model.Color4 Color, double? CommandSplitThreshold, bool? DofDisabled) =>
        this.SetInitialState(new Object2dConfigureOptions { Additive = Additive, Anchor = Anchor, BitmapSize = BitmapSize, Color = Color, CommandSplitThreshold = CommandSplitThreshold, DofDisabled = DofDisabled });

    /// <summary>
    /// Update the 2d camera's initial state and return its information.
    /// </summary>
    /// <param name="Additive">Whether the sprite starts additive.</param>
    /// <param name="Anchor">The initial anchor offset.</param>
    /// <param name="BitmapSize">The texture size used for scale conversion.</param>
    /// <param name="Color">The initial tint color.</param>
    /// <param name="CommandSplitThreshold">The command split threshold for `.osb` export.</param>
    /// <param name="DofDisabled">Whether depth-of-field processing is disabled.</param>
    /// <param name="DofLevel">The active depth-of-field level.</param>
    /// <returns>Update the 2d camera's initial state and return its information.</returns>
    public new Model.Camera2dInfo SetInitialState(bool? Additive, Model.Vector2 Anchor, List<double> BitmapSize, Model.Color4 Color, double? CommandSplitThreshold, bool? DofDisabled, int? DofLevel) =>
        this.SetInitialState(new Object2dConfigureOptions { Additive = Additive, Anchor = Anchor, BitmapSize = BitmapSize, Color = Color, CommandSplitThreshold = CommandSplitThreshold, DofDisabled = DofDisabled, DofLevel = DofLevel });

    /// <summary>
    /// Update the 2d camera's initial state and return its information.
    /// </summary>
    /// <param name="Additive">Whether the sprite starts additive.</param>
    /// <param name="Anchor">The initial anchor offset.</param>
    /// <param name="BitmapSize">The texture size used for scale conversion.</param>
    /// <param name="Color">The initial tint color.</param>
    /// <param name="CommandSplitThreshold">The command split threshold for `.osb` export.</param>
    /// <param name="DofDisabled">Whether depth-of-field processing is disabled.</param>
    /// <param name="DofLevel">The active depth-of-field level.</param>
    /// <param name="End">The line end channel.</param>
    /// <returns>Update the 2d camera's initial state and return its information.</returns>
    public new Model.Camera2dInfo SetInitialState(bool? Additive, Model.Vector2 Anchor, List<double> BitmapSize, Model.Color4 Color, double? CommandSplitThreshold, bool? DofDisabled, int? DofLevel, Model.Channel2d End) =>
        this.SetInitialState(new Object2dConfigureOptions { Additive = Additive, Anchor = Anchor, BitmapSize = BitmapSize, Color = Color, CommandSplitThreshold = CommandSplitThreshold, DofDisabled = DofDisabled, DofLevel = DofLevel, End = End });

    /// <summary>
    /// Update the 2d camera's initial state and return its information.
    /// </summary>
    /// <param name="Additive">Whether the sprite starts additive.</param>
    /// <param name="Anchor">The initial anchor offset.</param>
    /// <param name="BitmapSize">The texture size used for scale conversion.</param>
    /// <param name="Color">The initial tint color.</param>
    /// <param name="CommandSplitThreshold">The command split threshold for `.osb` export.</param>
    /// <param name="DofDisabled">Whether depth-of-field processing is disabled.</param>
    /// <param name="DofLevel">The active depth-of-field level.</param>
    /// <param name="End">The line end channel.</param>
    /// <param name="Exclude">Whether the object is excluded from output.</param>
    /// <returns>Update the 2d camera's initial state and return its information.</returns>
    public new Model.Camera2dInfo SetInitialState(bool? Additive, Model.Vector2 Anchor, List<double> BitmapSize, Model.Color4 Color, double? CommandSplitThreshold, bool? DofDisabled, int? DofLevel, Model.Channel2d End, bool? Exclude) =>
        this.SetInitialState(new Object2dConfigureOptions { Additive = Additive, Anchor = Anchor, BitmapSize = BitmapSize, Color = Color, CommandSplitThreshold = CommandSplitThreshold, DofDisabled = DofDisabled, DofLevel = DofLevel, End = End, Exclude = Exclude });

    /// <summary>
    /// Update the 2d camera's initial state and return its information.
    /// </summary>
    /// <param name="Additive">Whether the sprite starts additive.</param>
    /// <param name="Anchor">The initial anchor offset.</param>
    /// <param name="BitmapSize">The texture size used for scale conversion.</param>
    /// <param name="Color">The initial tint color.</param>
    /// <param name="CommandSplitThreshold">The command split threshold for `.osb` export.</param>
    /// <param name="DofDisabled">Whether depth-of-field processing is disabled.</param>
    /// <param name="DofLevel">The active depth-of-field level.</param>
    /// <param name="End">The line end channel.</param>
    /// <param name="Exclude">Whether the object is excluded from output.</param>
    /// <param name="Faces">The mesh faces.</param>
    /// <returns>Update the 2d camera's initial state and return its information.</returns>
    public new Model.Camera2dInfo SetInitialState(bool? Additive, Model.Vector2 Anchor, List<double> BitmapSize, Model.Color4 Color, double? CommandSplitThreshold, bool? DofDisabled, int? DofLevel, Model.Channel2d End, bool? Exclude, List<Model.MeshFace> Faces) =>
        this.SetInitialState(new Object2dConfigureOptions { Additive = Additive, Anchor = Anchor, BitmapSize = BitmapSize, Color = Color, CommandSplitThreshold = CommandSplitThreshold, DofDisabled = DofDisabled, DofLevel = DofLevel, End = End, Exclude = Exclude, Faces = Faces });

    /// <summary>
    /// Update the 2d camera's initial state and return its information.
    /// </summary>
    /// <param name="Additive">Whether the sprite starts additive.</param>
    /// <param name="Anchor">The initial anchor offset.</param>
    /// <param name="BitmapSize">The texture size used for scale conversion.</param>
    /// <param name="Color">The initial tint color.</param>
    /// <param name="CommandSplitThreshold">The command split threshold for `.osb` export.</param>
    /// <param name="DofDisabled">Whether depth-of-field processing is disabled.</param>
    /// <param name="DofLevel">The active depth-of-field level.</param>
    /// <param name="End">The line end channel.</param>
    /// <param name="Exclude">Whether the object is excluded from output.</param>
    /// <param name="Faces">The mesh faces.</param>
    /// <param name="FlipH">Whether the object starts horizontally flipped.</param>
    /// <returns>Update the 2d camera's initial state and return its information.</returns>
    public new Model.Camera2dInfo SetInitialState(bool? Additive, Model.Vector2 Anchor, List<double> BitmapSize, Model.Color4 Color, double? CommandSplitThreshold, bool? DofDisabled, int? DofLevel, Model.Channel2d End, bool? Exclude, List<Model.MeshFace> Faces, bool? FlipH) =>
        this.SetInitialState(new Object2dConfigureOptions { Additive = Additive, Anchor = Anchor, BitmapSize = BitmapSize, Color = Color, CommandSplitThreshold = CommandSplitThreshold, DofDisabled = DofDisabled, DofLevel = DofLevel, End = End, Exclude = Exclude, Faces = Faces, FlipH = FlipH });

    /// <summary>
    /// Update the 2d camera's initial state and return its information.
    /// </summary>
    /// <param name="Additive">Whether the sprite starts additive.</param>
    /// <param name="Anchor">The initial anchor offset.</param>
    /// <param name="BitmapSize">The texture size used for scale conversion.</param>
    /// <param name="Color">The initial tint color.</param>
    /// <param name="CommandSplitThreshold">The command split threshold for `.osb` export.</param>
    /// <param name="DofDisabled">Whether depth-of-field processing is disabled.</param>
    /// <param name="DofLevel">The active depth-of-field level.</param>
    /// <param name="End">The line end channel.</param>
    /// <param name="Exclude">Whether the object is excluded from output.</param>
    /// <param name="Faces">The mesh faces.</param>
    /// <param name="FlipH">Whether the object starts horizontally flipped.</param>
    /// <param name="FlipV">Whether the object starts vertically flipped.</param>
    /// <returns>Update the 2d camera's initial state and return its information.</returns>
    public new Model.Camera2dInfo SetInitialState(bool? Additive, Model.Vector2 Anchor, List<double> BitmapSize, Model.Color4 Color, double? CommandSplitThreshold, bool? DofDisabled, int? DofLevel, Model.Channel2d End, bool? Exclude, List<Model.MeshFace> Faces, bool? FlipH, bool? FlipV) =>
        this.SetInitialState(new Object2dConfigureOptions { Additive = Additive, Anchor = Anchor, BitmapSize = BitmapSize, Color = Color, CommandSplitThreshold = CommandSplitThreshold, DofDisabled = DofDisabled, DofLevel = DofLevel, End = End, Exclude = Exclude, Faces = Faces, FlipH = FlipH, FlipV = FlipV });

    /// <summary>
    /// Update the 2d camera's initial state and return its information.
    /// </summary>
    /// <param name="Additive">Whether the sprite starts additive.</param>
    /// <param name="Anchor">The initial anchor offset.</param>
    /// <param name="BitmapSize">The texture size used for scale conversion.</param>
    /// <param name="Color">The initial tint color.</param>
    /// <param name="CommandSplitThreshold">The command split threshold for `.osb` export.</param>
    /// <param name="DofDisabled">Whether depth-of-field processing is disabled.</param>
    /// <param name="DofLevel">The active depth-of-field level.</param>
    /// <param name="End">The line end channel.</param>
    /// <param name="Exclude">Whether the object is excluded from output.</param>
    /// <param name="Faces">The mesh faces.</param>
    /// <param name="FlipH">Whether the object starts horizontally flipped.</param>
    /// <param name="FlipV">Whether the object starts vertically flipped.</param>
    /// <param name="Layer">The osu! layer assignment.</param>
    /// <returns>Update the 2d camera's initial state and return its information.</returns>
    public new Model.Camera2dInfo SetInitialState(bool? Additive, Model.Vector2 Anchor, List<double> BitmapSize, Model.Color4 Color, double? CommandSplitThreshold, bool? DofDisabled, int? DofLevel, Model.Channel2d End, bool? Exclude, List<Model.MeshFace> Faces, bool? FlipH, bool? FlipV, Model.OsbLayer? Layer) =>
        this.SetInitialState(new Object2dConfigureOptions { Additive = Additive, Anchor = Anchor, BitmapSize = BitmapSize, Color = Color, CommandSplitThreshold = CommandSplitThreshold, DofDisabled = DofDisabled, DofLevel = DofLevel, End = End, Exclude = Exclude, Faces = Faces, FlipH = FlipH, FlipV = FlipV, Layer = Layer });

    /// <summary>
    /// Update the 2d camera's initial state and return its information.
    /// </summary>
    /// <param name="Additive">Whether the sprite starts additive.</param>
    /// <param name="Anchor">The initial anchor offset.</param>
    /// <param name="BitmapSize">The texture size used for scale conversion.</param>
    /// <param name="Color">The initial tint color.</param>
    /// <param name="CommandSplitThreshold">The command split threshold for `.osb` export.</param>
    /// <param name="DofDisabled">Whether depth-of-field processing is disabled.</param>
    /// <param name="DofLevel">The active depth-of-field level.</param>
    /// <param name="End">The line end channel.</param>
    /// <param name="Exclude">Whether the object is excluded from output.</param>
    /// <param name="Faces">The mesh faces.</param>
    /// <param name="FlipH">Whether the object starts horizontally flipped.</param>
    /// <param name="FlipV">Whether the object starts vertically flipped.</param>
    /// <param name="Layer">The osu! layer assignment.</param>
    /// <param name="LodDisabled">Whether level-of-detail processing is disabled.</param>
    /// <returns>Update the 2d camera's initial state and return its information.</returns>
    public new Model.Camera2dInfo SetInitialState(bool? Additive, Model.Vector2 Anchor, List<double> BitmapSize, Model.Color4 Color, double? CommandSplitThreshold, bool? DofDisabled, int? DofLevel, Model.Channel2d End, bool? Exclude, List<Model.MeshFace> Faces, bool? FlipH, bool? FlipV, Model.OsbLayer? Layer, bool? LodDisabled) =>
        this.SetInitialState(new Object2dConfigureOptions { Additive = Additive, Anchor = Anchor, BitmapSize = BitmapSize, Color = Color, CommandSplitThreshold = CommandSplitThreshold, DofDisabled = DofDisabled, DofLevel = DofLevel, End = End, Exclude = Exclude, Faces = Faces, FlipH = FlipH, FlipV = FlipV, Layer = Layer, LodDisabled = LodDisabled });

    /// <summary>
    /// Update the 2d camera's initial state and return its information.
    /// </summary>
    /// <param name="Additive">Whether the sprite starts additive.</param>
    /// <param name="Anchor">The initial anchor offset.</param>
    /// <param name="BitmapSize">The texture size used for scale conversion.</param>
    /// <param name="Color">The initial tint color.</param>
    /// <param name="CommandSplitThreshold">The command split threshold for `.osb` export.</param>
    /// <param name="DofDisabled">Whether depth-of-field processing is disabled.</param>
    /// <param name="DofLevel">The active depth-of-field level.</param>
    /// <param name="End">The line end channel.</param>
    /// <param name="Exclude">Whether the object is excluded from output.</param>
    /// <param name="Faces">The mesh faces.</param>
    /// <param name="FlipH">Whether the object starts horizontally flipped.</param>
    /// <param name="FlipV">Whether the object starts vertically flipped.</param>
    /// <param name="Layer">The osu! layer assignment.</param>
    /// <param name="LodDisabled">Whether level-of-detail processing is disabled.</param>
    /// <param name="LodLevel">The active level-of-detail level.</param>
    /// <returns>Update the 2d camera's initial state and return its information.</returns>
    public new Model.Camera2dInfo SetInitialState(bool? Additive, Model.Vector2 Anchor, List<double> BitmapSize, Model.Color4 Color, double? CommandSplitThreshold, bool? DofDisabled, int? DofLevel, Model.Channel2d End, bool? Exclude, List<Model.MeshFace> Faces, bool? FlipH, bool? FlipV, Model.OsbLayer? Layer, bool? LodDisabled, int? LodLevel) =>
        this.SetInitialState(new Object2dConfigureOptions { Additive = Additive, Anchor = Anchor, BitmapSize = BitmapSize, Color = Color, CommandSplitThreshold = CommandSplitThreshold, DofDisabled = DofDisabled, DofLevel = DofLevel, End = End, Exclude = Exclude, Faces = Faces, FlipH = FlipH, FlipV = FlipV, Layer = Layer, LodDisabled = LodDisabled, LodLevel = LodLevel });

    /// <summary>
    /// Update the 2d camera's initial state and return its information.
    /// </summary>
    /// <param name="Additive">Whether the sprite starts additive.</param>
    /// <param name="Anchor">The initial anchor offset.</param>
    /// <param name="BitmapSize">The texture size used for scale conversion.</param>
    /// <param name="Color">The initial tint color.</param>
    /// <param name="CommandSplitThreshold">The command split threshold for `.osb` export.</param>
    /// <param name="DofDisabled">Whether depth-of-field processing is disabled.</param>
    /// <param name="DofLevel">The active depth-of-field level.</param>
    /// <param name="End">The line end channel.</param>
    /// <param name="Exclude">Whether the object is excluded from output.</param>
    /// <param name="Faces">The mesh faces.</param>
    /// <param name="FlipH">Whether the object starts horizontally flipped.</param>
    /// <param name="FlipV">Whether the object starts vertically flipped.</param>
    /// <param name="Layer">The osu! layer assignment.</param>
    /// <param name="LodDisabled">Whether level-of-detail processing is disabled.</param>
    /// <param name="LodLevel">The active level-of-detail level.</param>
    /// <param name="Materials">Material name to sprite path.</param>
    /// <returns>Update the 2d camera's initial state and return its information.</returns>
    public new Model.Camera2dInfo SetInitialState(bool? Additive, Model.Vector2 Anchor, List<double> BitmapSize, Model.Color4 Color, double? CommandSplitThreshold, bool? DofDisabled, int? DofLevel, Model.Channel2d End, bool? Exclude, List<Model.MeshFace> Faces, bool? FlipH, bool? FlipV, Model.OsbLayer? Layer, bool? LodDisabled, int? LodLevel, Dictionary<string, string> Materials) =>
        this.SetInitialState(new Object2dConfigureOptions { Additive = Additive, Anchor = Anchor, BitmapSize = BitmapSize, Color = Color, CommandSplitThreshold = CommandSplitThreshold, DofDisabled = DofDisabled, DofLevel = DofLevel, End = End, Exclude = Exclude, Faces = Faces, FlipH = FlipH, FlipV = FlipV, Layer = Layer, LodDisabled = LodDisabled, LodLevel = LodLevel, Materials = Materials });

    /// <summary>
    /// Update the 2d camera's initial state and return its information.
    /// </summary>
    /// <param name="Additive">Whether the sprite starts additive.</param>
    /// <param name="Anchor">The initial anchor offset.</param>
    /// <param name="BitmapSize">The texture size used for scale conversion.</param>
    /// <param name="Color">The initial tint color.</param>
    /// <param name="CommandSplitThreshold">The command split threshold for `.osb` export.</param>
    /// <param name="DofDisabled">Whether depth-of-field processing is disabled.</param>
    /// <param name="DofLevel">The active depth-of-field level.</param>
    /// <param name="End">The line end channel.</param>
    /// <param name="Exclude">Whether the object is excluded from output.</param>
    /// <param name="Faces">The mesh faces.</param>
    /// <param name="FlipH">Whether the object starts horizontally flipped.</param>
    /// <param name="FlipV">Whether the object starts vertically flipped.</param>
    /// <param name="Layer">The osu! layer assignment.</param>
    /// <param name="LodDisabled">Whether level-of-detail processing is disabled.</param>
    /// <param name="LodLevel">The active level-of-detail level.</param>
    /// <param name="Materials">Material name to sprite path.</param>
    /// <param name="Name">A label for debugging.</param>
    /// <returns>Update the 2d camera's initial state and return its information.</returns>
    public new Model.Camera2dInfo SetInitialState(bool? Additive, Model.Vector2 Anchor, List<double> BitmapSize, Model.Color4 Color, double? CommandSplitThreshold, bool? DofDisabled, int? DofLevel, Model.Channel2d End, bool? Exclude, List<Model.MeshFace> Faces, bool? FlipH, bool? FlipV, Model.OsbLayer? Layer, bool? LodDisabled, int? LodLevel, Dictionary<string, string> Materials, string Name) =>
        this.SetInitialState(new Object2dConfigureOptions { Additive = Additive, Anchor = Anchor, BitmapSize = BitmapSize, Color = Color, CommandSplitThreshold = CommandSplitThreshold, DofDisabled = DofDisabled, DofLevel = DofLevel, End = End, Exclude = Exclude, Faces = Faces, FlipH = FlipH, FlipV = FlipV, Layer = Layer, LodDisabled = LodDisabled, LodLevel = LodLevel, Materials = Materials, Name = Name });

    /// <summary>
    /// Update the 2d camera's initial state and return its information.
    /// </summary>
    /// <param name="Additive">Whether the sprite starts additive.</param>
    /// <param name="Anchor">The initial anchor offset.</param>
    /// <param name="BitmapSize">The texture size used for scale conversion.</param>
    /// <param name="Color">The initial tint color.</param>
    /// <param name="CommandSplitThreshold">The command split threshold for `.osb` export.</param>
    /// <param name="DofDisabled">Whether depth-of-field processing is disabled.</param>
    /// <param name="DofLevel">The active depth-of-field level.</param>
    /// <param name="End">The line end channel.</param>
    /// <param name="Exclude">Whether the object is excluded from output.</param>
    /// <param name="Faces">The mesh faces.</param>
    /// <param name="FlipH">Whether the object starts horizontally flipped.</param>
    /// <param name="FlipV">Whether the object starts vertically flipped.</param>
    /// <param name="Layer">The osu! layer assignment.</param>
    /// <param name="LodDisabled">Whether level-of-detail processing is disabled.</param>
    /// <param name="LodLevel">The active level-of-detail level.</param>
    /// <param name="Materials">Material name to sprite path.</param>
    /// <param name="Name">A label for debugging.</param>
    /// <param name="Opacity">The initial opacity in `0..=1`.</param>
    /// <returns>Update the 2d camera's initial state and return its information.</returns>
    public new Model.Camera2dInfo SetInitialState(bool? Additive, Model.Vector2 Anchor, List<double> BitmapSize, Model.Color4 Color, double? CommandSplitThreshold, bool? DofDisabled, int? DofLevel, Model.Channel2d End, bool? Exclude, List<Model.MeshFace> Faces, bool? FlipH, bool? FlipV, Model.OsbLayer? Layer, bool? LodDisabled, int? LodLevel, Dictionary<string, string> Materials, string Name, double? Opacity) =>
        this.SetInitialState(new Object2dConfigureOptions { Additive = Additive, Anchor = Anchor, BitmapSize = BitmapSize, Color = Color, CommandSplitThreshold = CommandSplitThreshold, DofDisabled = DofDisabled, DofLevel = DofLevel, End = End, Exclude = Exclude, Faces = Faces, FlipH = FlipH, FlipV = FlipV, Layer = Layer, LodDisabled = LodDisabled, LodLevel = LodLevel, Materials = Materials, Name = Name, Opacity = Opacity });

    /// <summary>
    /// Update the 2d camera's initial state and return its information.
    /// </summary>
    /// <param name="Additive">Whether the sprite starts additive.</param>
    /// <param name="Anchor">The initial anchor offset.</param>
    /// <param name="BitmapSize">The texture size used for scale conversion.</param>
    /// <param name="Color">The initial tint color.</param>
    /// <param name="CommandSplitThreshold">The command split threshold for `.osb` export.</param>
    /// <param name="DofDisabled">Whether depth-of-field processing is disabled.</param>
    /// <param name="DofLevel">The active depth-of-field level.</param>
    /// <param name="End">The line end channel.</param>
    /// <param name="Exclude">Whether the object is excluded from output.</param>
    /// <param name="Faces">The mesh faces.</param>
    /// <param name="FlipH">Whether the object starts horizontally flipped.</param>
    /// <param name="FlipV">Whether the object starts vertically flipped.</param>
    /// <param name="Layer">The osu! layer assignment.</param>
    /// <param name="LodDisabled">Whether level-of-detail processing is disabled.</param>
    /// <param name="LodLevel">The active level-of-detail level.</param>
    /// <param name="Materials">Material name to sprite path.</param>
    /// <param name="Name">A label for debugging.</param>
    /// <param name="Opacity">The initial opacity in `0..=1`.</param>
    /// <param name="Origin">The sprite anchor origin.</param>
    /// <returns>Update the 2d camera's initial state and return its information.</returns>
    public new Model.Camera2dInfo SetInitialState(bool? Additive, Model.Vector2 Anchor, List<double> BitmapSize, Model.Color4 Color, double? CommandSplitThreshold, bool? DofDisabled, int? DofLevel, Model.Channel2d End, bool? Exclude, List<Model.MeshFace> Faces, bool? FlipH, bool? FlipV, Model.OsbLayer? Layer, bool? LodDisabled, int? LodLevel, Dictionary<string, string> Materials, string Name, double? Opacity, Model.OsbOrigin? Origin) =>
        this.SetInitialState(new Object2dConfigureOptions { Additive = Additive, Anchor = Anchor, BitmapSize = BitmapSize, Color = Color, CommandSplitThreshold = CommandSplitThreshold, DofDisabled = DofDisabled, DofLevel = DofLevel, End = End, Exclude = Exclude, Faces = Faces, FlipH = FlipH, FlipV = FlipV, Layer = Layer, LodDisabled = LodDisabled, LodLevel = LodLevel, Materials = Materials, Name = Name, Opacity = Opacity, Origin = Origin });

    /// <summary>
    /// Update the 2d camera's initial state and return its information.
    /// </summary>
    /// <param name="Additive">Whether the sprite starts additive.</param>
    /// <param name="Anchor">The initial anchor offset.</param>
    /// <param name="BitmapSize">The texture size used for scale conversion.</param>
    /// <param name="Color">The initial tint color.</param>
    /// <param name="CommandSplitThreshold">The command split threshold for `.osb` export.</param>
    /// <param name="DofDisabled">Whether depth-of-field processing is disabled.</param>
    /// <param name="DofLevel">The active depth-of-field level.</param>
    /// <param name="End">The line end channel.</param>
    /// <param name="Exclude">Whether the object is excluded from output.</param>
    /// <param name="Faces">The mesh faces.</param>
    /// <param name="FlipH">Whether the object starts horizontally flipped.</param>
    /// <param name="FlipV">Whether the object starts vertically flipped.</param>
    /// <param name="Layer">The osu! layer assignment.</param>
    /// <param name="LodDisabled">Whether level-of-detail processing is disabled.</param>
    /// <param name="LodLevel">The active level-of-detail level.</param>
    /// <param name="Materials">Material name to sprite path.</param>
    /// <param name="Name">A label for debugging.</param>
    /// <param name="Opacity">The initial opacity in `0..=1`.</param>
    /// <param name="Origin">The sprite anchor origin.</param>
    /// <param name="Points">The triangle point channels.</param>
    /// <returns>Update the 2d camera's initial state and return its information.</returns>
    public new Model.Camera2dInfo SetInitialState(bool? Additive, Model.Vector2 Anchor, List<double> BitmapSize, Model.Color4 Color, double? CommandSplitThreshold, bool? DofDisabled, int? DofLevel, Model.Channel2d End, bool? Exclude, List<Model.MeshFace> Faces, bool? FlipH, bool? FlipV, Model.OsbLayer? Layer, bool? LodDisabled, int? LodLevel, Dictionary<string, string> Materials, string Name, double? Opacity, Model.OsbOrigin? Origin, List<Model.Channel2d> Points) =>
        this.SetInitialState(new Object2dConfigureOptions { Additive = Additive, Anchor = Anchor, BitmapSize = BitmapSize, Color = Color, CommandSplitThreshold = CommandSplitThreshold, DofDisabled = DofDisabled, DofLevel = DofLevel, End = End, Exclude = Exclude, Faces = Faces, FlipH = FlipH, FlipV = FlipV, Layer = Layer, LodDisabled = LodDisabled, LodLevel = LodLevel, Materials = Materials, Name = Name, Opacity = Opacity, Origin = Origin, Points = Points });

    /// <summary>
    /// Update the 2d camera's initial state and return its information.
    /// </summary>
    /// <param name="Additive">Whether the sprite starts additive.</param>
    /// <param name="Anchor">The initial anchor offset.</param>
    /// <param name="BitmapSize">The texture size used for scale conversion.</param>
    /// <param name="Color">The initial tint color.</param>
    /// <param name="CommandSplitThreshold">The command split threshold for `.osb` export.</param>
    /// <param name="DofDisabled">Whether depth-of-field processing is disabled.</param>
    /// <param name="DofLevel">The active depth-of-field level.</param>
    /// <param name="End">The line end channel.</param>
    /// <param name="Exclude">Whether the object is excluded from output.</param>
    /// <param name="Faces">The mesh faces.</param>
    /// <param name="FlipH">Whether the object starts horizontally flipped.</param>
    /// <param name="FlipV">Whether the object starts vertically flipped.</param>
    /// <param name="Layer">The osu! layer assignment.</param>
    /// <param name="LodDisabled">Whether level-of-detail processing is disabled.</param>
    /// <param name="LodLevel">The active level-of-detail level.</param>
    /// <param name="Materials">Material name to sprite path.</param>
    /// <param name="Name">A label for debugging.</param>
    /// <param name="Opacity">The initial opacity in `0..=1`.</param>
    /// <param name="Origin">The sprite anchor origin.</param>
    /// <param name="Points">The triangle point channels.</param>
    /// <param name="Position">The initial position.</param>
    /// <returns>Update the 2d camera's initial state and return its information.</returns>
    public new Model.Camera2dInfo SetInitialState(bool? Additive, Model.Vector2 Anchor, List<double> BitmapSize, Model.Color4 Color, double? CommandSplitThreshold, bool? DofDisabled, int? DofLevel, Model.Channel2d End, bool? Exclude, List<Model.MeshFace> Faces, bool? FlipH, bool? FlipV, Model.OsbLayer? Layer, bool? LodDisabled, int? LodLevel, Dictionary<string, string> Materials, string Name, double? Opacity, Model.OsbOrigin? Origin, List<Model.Channel2d> Points, Model.Vector2 Position) =>
        this.SetInitialState(new Object2dConfigureOptions { Additive = Additive, Anchor = Anchor, BitmapSize = BitmapSize, Color = Color, CommandSplitThreshold = CommandSplitThreshold, DofDisabled = DofDisabled, DofLevel = DofLevel, End = End, Exclude = Exclude, Faces = Faces, FlipH = FlipH, FlipV = FlipV, Layer = Layer, LodDisabled = LodDisabled, LodLevel = LodLevel, Materials = Materials, Name = Name, Opacity = Opacity, Origin = Origin, Points = Points, Position = Position });

    /// <summary>
    /// Update the 2d camera's initial state and return its information.
    /// </summary>
    /// <param name="Additive">Whether the sprite starts additive.</param>
    /// <param name="Anchor">The initial anchor offset.</param>
    /// <param name="BitmapSize">The texture size used for scale conversion.</param>
    /// <param name="Color">The initial tint color.</param>
    /// <param name="CommandSplitThreshold">The command split threshold for `.osb` export.</param>
    /// <param name="DofDisabled">Whether depth-of-field processing is disabled.</param>
    /// <param name="DofLevel">The active depth-of-field level.</param>
    /// <param name="End">The line end channel.</param>
    /// <param name="Exclude">Whether the object is excluded from output.</param>
    /// <param name="Faces">The mesh faces.</param>
    /// <param name="FlipH">Whether the object starts horizontally flipped.</param>
    /// <param name="FlipV">Whether the object starts vertically flipped.</param>
    /// <param name="Layer">The osu! layer assignment.</param>
    /// <param name="LodDisabled">Whether level-of-detail processing is disabled.</param>
    /// <param name="LodLevel">The active level-of-detail level.</param>
    /// <param name="Materials">Material name to sprite path.</param>
    /// <param name="Name">A label for debugging.</param>
    /// <param name="Opacity">The initial opacity in `0..=1`.</param>
    /// <param name="Origin">The sprite anchor origin.</param>
    /// <param name="Points">The triangle point channels.</param>
    /// <param name="Position">The initial position.</param>
    /// <param name="Rotation">The initial rotation in radians.</param>
    /// <returns>Update the 2d camera's initial state and return its information.</returns>
    public new Model.Camera2dInfo SetInitialState(bool? Additive, Model.Vector2 Anchor, List<double> BitmapSize, Model.Color4 Color, double? CommandSplitThreshold, bool? DofDisabled, int? DofLevel, Model.Channel2d End, bool? Exclude, List<Model.MeshFace> Faces, bool? FlipH, bool? FlipV, Model.OsbLayer? Layer, bool? LodDisabled, int? LodLevel, Dictionary<string, string> Materials, string Name, double? Opacity, Model.OsbOrigin? Origin, List<Model.Channel2d> Points, Model.Vector2 Position, double? Rotation) =>
        this.SetInitialState(new Object2dConfigureOptions { Additive = Additive, Anchor = Anchor, BitmapSize = BitmapSize, Color = Color, CommandSplitThreshold = CommandSplitThreshold, DofDisabled = DofDisabled, DofLevel = DofLevel, End = End, Exclude = Exclude, Faces = Faces, FlipH = FlipH, FlipV = FlipV, Layer = Layer, LodDisabled = LodDisabled, LodLevel = LodLevel, Materials = Materials, Name = Name, Opacity = Opacity, Origin = Origin, Points = Points, Position = Position, Rotation = Rotation });

    /// <summary>
    /// Update the 2d camera's initial state and return its information.
    /// </summary>
    /// <param name="Additive">Whether the sprite starts additive.</param>
    /// <param name="Anchor">The initial anchor offset.</param>
    /// <param name="BitmapSize">The texture size used for scale conversion.</param>
    /// <param name="Color">The initial tint color.</param>
    /// <param name="CommandSplitThreshold">The command split threshold for `.osb` export.</param>
    /// <param name="DofDisabled">Whether depth-of-field processing is disabled.</param>
    /// <param name="DofLevel">The active depth-of-field level.</param>
    /// <param name="End">The line end channel.</param>
    /// <param name="Exclude">Whether the object is excluded from output.</param>
    /// <param name="Faces">The mesh faces.</param>
    /// <param name="FlipH">Whether the object starts horizontally flipped.</param>
    /// <param name="FlipV">Whether the object starts vertically flipped.</param>
    /// <param name="Layer">The osu! layer assignment.</param>
    /// <param name="LodDisabled">Whether level-of-detail processing is disabled.</param>
    /// <param name="LodLevel">The active level-of-detail level.</param>
    /// <param name="Materials">Material name to sprite path.</param>
    /// <param name="Name">A label for debugging.</param>
    /// <param name="Opacity">The initial opacity in `0..=1`.</param>
    /// <param name="Origin">The sprite anchor origin.</param>
    /// <param name="Points">The triangle point channels.</param>
    /// <param name="Position">The initial position.</param>
    /// <param name="Rotation">The initial rotation in radians.</param>
    /// <param name="Scale">The initial scale.</param>
    /// <returns>Update the 2d camera's initial state and return its information.</returns>
    public new Model.Camera2dInfo SetInitialState(bool? Additive, Model.Vector2 Anchor, List<double> BitmapSize, Model.Color4 Color, double? CommandSplitThreshold, bool? DofDisabled, int? DofLevel, Model.Channel2d End, bool? Exclude, List<Model.MeshFace> Faces, bool? FlipH, bool? FlipV, Model.OsbLayer? Layer, bool? LodDisabled, int? LodLevel, Dictionary<string, string> Materials, string Name, double? Opacity, Model.OsbOrigin? Origin, List<Model.Channel2d> Points, Model.Vector2 Position, double? Rotation, Model.Vector2 Scale) =>
        this.SetInitialState(new Object2dConfigureOptions { Additive = Additive, Anchor = Anchor, BitmapSize = BitmapSize, Color = Color, CommandSplitThreshold = CommandSplitThreshold, DofDisabled = DofDisabled, DofLevel = DofLevel, End = End, Exclude = Exclude, Faces = Faces, FlipH = FlipH, FlipV = FlipV, Layer = Layer, LodDisabled = LodDisabled, LodLevel = LodLevel, Materials = Materials, Name = Name, Opacity = Opacity, Origin = Origin, Points = Points, Position = Position, Rotation = Rotation, Scale = Scale });

    /// <summary>
    /// Update the 2d camera's initial state and return its information.
    /// </summary>
    /// <param name="Additive">Whether the sprite starts additive.</param>
    /// <param name="Anchor">The initial anchor offset.</param>
    /// <param name="BitmapSize">The texture size used for scale conversion.</param>
    /// <param name="Color">The initial tint color.</param>
    /// <param name="CommandSplitThreshold">The command split threshold for `.osb` export.</param>
    /// <param name="DofDisabled">Whether depth-of-field processing is disabled.</param>
    /// <param name="DofLevel">The active depth-of-field level.</param>
    /// <param name="End">The line end channel.</param>
    /// <param name="Exclude">Whether the object is excluded from output.</param>
    /// <param name="Faces">The mesh faces.</param>
    /// <param name="FlipH">Whether the object starts horizontally flipped.</param>
    /// <param name="FlipV">Whether the object starts vertically flipped.</param>
    /// <param name="Layer">The osu! layer assignment.</param>
    /// <param name="LodDisabled">Whether level-of-detail processing is disabled.</param>
    /// <param name="LodLevel">The active level-of-detail level.</param>
    /// <param name="Materials">Material name to sprite path.</param>
    /// <param name="Name">A label for debugging.</param>
    /// <param name="Opacity">The initial opacity in `0..=1`.</param>
    /// <param name="Origin">The sprite anchor origin.</param>
    /// <param name="Points">The triangle point channels.</param>
    /// <param name="Position">The initial position.</param>
    /// <param name="Rotation">The initial rotation in radians.</param>
    /// <param name="Scale">The initial scale.</param>
    /// <param name="Start">The line start channel.</param>
    /// <returns>Update the 2d camera's initial state and return its information.</returns>
    public new Model.Camera2dInfo SetInitialState(bool? Additive, Model.Vector2 Anchor, List<double> BitmapSize, Model.Color4 Color, double? CommandSplitThreshold, bool? DofDisabled, int? DofLevel, Model.Channel2d End, bool? Exclude, List<Model.MeshFace> Faces, bool? FlipH, bool? FlipV, Model.OsbLayer? Layer, bool? LodDisabled, int? LodLevel, Dictionary<string, string> Materials, string Name, double? Opacity, Model.OsbOrigin? Origin, List<Model.Channel2d> Points, Model.Vector2 Position, double? Rotation, Model.Vector2 Scale, Model.Channel2d Start) =>
        this.SetInitialState(new Object2dConfigureOptions { Additive = Additive, Anchor = Anchor, BitmapSize = BitmapSize, Color = Color, CommandSplitThreshold = CommandSplitThreshold, DofDisabled = DofDisabled, DofLevel = DofLevel, End = End, Exclude = Exclude, Faces = Faces, FlipH = FlipH, FlipV = FlipV, Layer = Layer, LodDisabled = LodDisabled, LodLevel = LodLevel, Materials = Materials, Name = Name, Opacity = Opacity, Origin = Origin, Points = Points, Position = Position, Rotation = Rotation, Scale = Scale, Start = Start });

    /// <summary>
    /// Update the 2d camera's initial state and return its information.
    /// </summary>
    /// <param name="Additive">Whether the sprite starts additive.</param>
    /// <param name="Anchor">The initial anchor offset.</param>
    /// <param name="BitmapSize">The texture size used for scale conversion.</param>
    /// <param name="Color">The initial tint color.</param>
    /// <param name="CommandSplitThreshold">The command split threshold for `.osb` export.</param>
    /// <param name="DofDisabled">Whether depth-of-field processing is disabled.</param>
    /// <param name="DofLevel">The active depth-of-field level.</param>
    /// <param name="End">The line end channel.</param>
    /// <param name="Exclude">Whether the object is excluded from output.</param>
    /// <param name="Faces">The mesh faces.</param>
    /// <param name="FlipH">Whether the object starts horizontally flipped.</param>
    /// <param name="FlipV">Whether the object starts vertically flipped.</param>
    /// <param name="Layer">The osu! layer assignment.</param>
    /// <param name="LodDisabled">Whether level-of-detail processing is disabled.</param>
    /// <param name="LodLevel">The active level-of-detail level.</param>
    /// <param name="Materials">Material name to sprite path.</param>
    /// <param name="Name">A label for debugging.</param>
    /// <param name="Opacity">The initial opacity in `0..=1`.</param>
    /// <param name="Origin">The sprite anchor origin.</param>
    /// <param name="Points">The triangle point channels.</param>
    /// <param name="Position">The initial position.</param>
    /// <param name="Rotation">The initial rotation in radians.</param>
    /// <param name="Scale">The initial scale.</param>
    /// <param name="Start">The line start channel.</param>
    /// <param name="TexturePath">The texture path.</param>
    /// <returns>Update the 2d camera's initial state and return its information.</returns>
    public new Model.Camera2dInfo SetInitialState(bool? Additive, Model.Vector2 Anchor, List<double> BitmapSize, Model.Color4 Color, double? CommandSplitThreshold, bool? DofDisabled, int? DofLevel, Model.Channel2d End, bool? Exclude, List<Model.MeshFace> Faces, bool? FlipH, bool? FlipV, Model.OsbLayer? Layer, bool? LodDisabled, int? LodLevel, Dictionary<string, string> Materials, string Name, double? Opacity, Model.OsbOrigin? Origin, List<Model.Channel2d> Points, Model.Vector2 Position, double? Rotation, Model.Vector2 Scale, Model.Channel2d Start, string TexturePath) =>
        this.SetInitialState(new Object2dConfigureOptions { Additive = Additive, Anchor = Anchor, BitmapSize = BitmapSize, Color = Color, CommandSplitThreshold = CommandSplitThreshold, DofDisabled = DofDisabled, DofLevel = DofLevel, End = End, Exclude = Exclude, Faces = Faces, FlipH = FlipH, FlipV = FlipV, Layer = Layer, LodDisabled = LodDisabled, LodLevel = LodLevel, Materials = Materials, Name = Name, Opacity = Opacity, Origin = Origin, Points = Points, Position = Position, Rotation = Rotation, Scale = Scale, Start = Start, TexturePath = TexturePath });

    /// <summary>
    /// Update the 2d camera's initial state and return its information.
    /// </summary>
    /// <param name="Additive">Whether the sprite starts additive.</param>
    /// <param name="Anchor">The initial anchor offset.</param>
    /// <param name="BitmapSize">The texture size used for scale conversion.</param>
    /// <param name="Color">The initial tint color.</param>
    /// <param name="CommandSplitThreshold">The command split threshold for `.osb` export.</param>
    /// <param name="DofDisabled">Whether depth-of-field processing is disabled.</param>
    /// <param name="DofLevel">The active depth-of-field level.</param>
    /// <param name="End">The line end channel.</param>
    /// <param name="Exclude">Whether the object is excluded from output.</param>
    /// <param name="Faces">The mesh faces.</param>
    /// <param name="FlipH">Whether the object starts horizontally flipped.</param>
    /// <param name="FlipV">Whether the object starts vertically flipped.</param>
    /// <param name="Layer">The osu! layer assignment.</param>
    /// <param name="LodDisabled">Whether level-of-detail processing is disabled.</param>
    /// <param name="LodLevel">The active level-of-detail level.</param>
    /// <param name="Materials">Material name to sprite path.</param>
    /// <param name="Name">A label for debugging.</param>
    /// <param name="Opacity">The initial opacity in `0..=1`.</param>
    /// <param name="Origin">The sprite anchor origin.</param>
    /// <param name="Points">The triangle point channels.</param>
    /// <param name="Position">The initial position.</param>
    /// <param name="Rotation">The initial rotation in radians.</param>
    /// <param name="Scale">The initial scale.</param>
    /// <param name="Start">The line start channel.</param>
    /// <param name="TexturePath">The texture path.</param>
    /// <param name="Thickness">The line thickness channel.</param>
    /// <returns>Update the 2d camera's initial state and return its information.</returns>
    public new Model.Camera2dInfo SetInitialState(bool? Additive, Model.Vector2 Anchor, List<double> BitmapSize, Model.Color4 Color, double? CommandSplitThreshold, bool? DofDisabled, int? DofLevel, Model.Channel2d End, bool? Exclude, List<Model.MeshFace> Faces, bool? FlipH, bool? FlipV, Model.OsbLayer? Layer, bool? LodDisabled, int? LodLevel, Dictionary<string, string> Materials, string Name, double? Opacity, Model.OsbOrigin? Origin, List<Model.Channel2d> Points, Model.Vector2 Position, double? Rotation, Model.Vector2 Scale, Model.Channel2d Start, string TexturePath, Model.Channel2d Thickness) =>
        this.SetInitialState(new Object2dConfigureOptions { Additive = Additive, Anchor = Anchor, BitmapSize = BitmapSize, Color = Color, CommandSplitThreshold = CommandSplitThreshold, DofDisabled = DofDisabled, DofLevel = DofLevel, End = End, Exclude = Exclude, Faces = Faces, FlipH = FlipH, FlipV = FlipV, Layer = Layer, LodDisabled = LodDisabled, LodLevel = LodLevel, Materials = Materials, Name = Name, Opacity = Opacity, Origin = Origin, Points = Points, Position = Position, Rotation = Rotation, Scale = Scale, Start = Start, TexturePath = TexturePath, Thickness = Thickness });

    /// <summary>
    /// Update the 2d camera's initial state and return its information.
    /// </summary>
    /// <param name="Additive">Whether the sprite starts additive.</param>
    /// <param name="Anchor">The initial anchor offset.</param>
    /// <param name="BitmapSize">The texture size used for scale conversion.</param>
    /// <param name="Color">The initial tint color.</param>
    /// <param name="CommandSplitThreshold">The command split threshold for `.osb` export.</param>
    /// <param name="DofDisabled">Whether depth-of-field processing is disabled.</param>
    /// <param name="DofLevel">The active depth-of-field level.</param>
    /// <param name="End">The line end channel.</param>
    /// <param name="Exclude">Whether the object is excluded from output.</param>
    /// <param name="Faces">The mesh faces.</param>
    /// <param name="FlipH">Whether the object starts horizontally flipped.</param>
    /// <param name="FlipV">Whether the object starts vertically flipped.</param>
    /// <param name="Layer">The osu! layer assignment.</param>
    /// <param name="LodDisabled">Whether level-of-detail processing is disabled.</param>
    /// <param name="LodLevel">The active level-of-detail level.</param>
    /// <param name="Materials">Material name to sprite path.</param>
    /// <param name="Name">A label for debugging.</param>
    /// <param name="Opacity">The initial opacity in `0..=1`.</param>
    /// <param name="Origin">The sprite anchor origin.</param>
    /// <param name="Points">The triangle point channels.</param>
    /// <param name="Position">The initial position.</param>
    /// <param name="Rotation">The initial rotation in radians.</param>
    /// <param name="Scale">The initial scale.</param>
    /// <param name="Start">The line start channel.</param>
    /// <param name="TexturePath">The texture path.</param>
    /// <param name="Thickness">The line thickness channel.</param>
    /// <param name="Vertices">The mesh vertices.</param>
    /// <returns>Update the 2d camera's initial state and return its information.</returns>
    public new Model.Camera2dInfo SetInitialState(bool? Additive, Model.Vector2 Anchor, List<double> BitmapSize, Model.Color4 Color, double? CommandSplitThreshold, bool? DofDisabled, int? DofLevel, Model.Channel2d End, bool? Exclude, List<Model.MeshFace> Faces, bool? FlipH, bool? FlipV, Model.OsbLayer? Layer, bool? LodDisabled, int? LodLevel, Dictionary<string, string> Materials, string Name, double? Opacity, Model.OsbOrigin? Origin, List<Model.Channel2d> Points, Model.Vector2 Position, double? Rotation, Model.Vector2 Scale, Model.Channel2d Start, string TexturePath, Model.Channel2d Thickness, List<Model.Vector2> Vertices) =>
        this.SetInitialState(new Object2dConfigureOptions { Additive = Additive, Anchor = Anchor, BitmapSize = BitmapSize, Color = Color, CommandSplitThreshold = CommandSplitThreshold, DofDisabled = DofDisabled, DofLevel = DofLevel, End = End, Exclude = Exclude, Faces = Faces, FlipH = FlipH, FlipV = FlipV, Layer = Layer, LodDisabled = LodDisabled, LodLevel = LodLevel, Materials = Materials, Name = Name, Opacity = Opacity, Origin = Origin, Points = Points, Position = Position, Rotation = Rotation, Scale = Scale, Start = Start, TexturePath = TexturePath, Thickness = Thickness, Vertices = Vertices });

    /// <summary>
    /// Update the 2d camera's initial state and return its information.
    /// </summary>
    /// <param name="options">Update a 2D object's initial state and flags.</param>
    /// <returns>Update the 2d camera's initial state and return its information.</returns>
    public new Model.Camera2dInfo SetInitialState(Object2dConfigureOptions options) => (new Camera2dAPI(ClientSessions.Transport(ClientConfiguration), ClientSessions.Transport(ClientConfiguration), ClientConfiguration)).SetInitialState(new Model.Object2dConfigureRequest(options.Additive, options.Anchor, options.BitmapSize, options.Color, options.CommandSplitThreshold, options.DofDisabled, options.DofLevel, options.End, options.Exclude, options.Faces, options.FlipH, options.FlipV, options.Layer, options.LodDisabled, options.LodLevel, options.Materials, options.Name, BindModel<Model.Object2d>(this.RawValue), options.Opacity, options.Origin, options.Points, options.Position, options.Rotation, options.Scale, options.Start, options.TexturePath, options.Thickness, options.Vertices));

    /// <summary>
    /// Sample the 2d camera's world position at a time.
    /// </summary>
    /// <param name="Time">The sample time in milliseconds.</param>
    /// <returns>Sample the 2d camera's world position at a time.</returns>
    public Model.Vector2 WorldPositionAt(double Time) =>
        this.WorldPositionAt(new Camera2dTimeOptions { Time = Time });

    /// <summary>
    /// Sample the 2d camera's world position at a time.
    /// </summary>
    /// <param name="options">A 2D camera time request.</param>
    /// <returns>Sample the 2d camera's world position at a time.</returns>
    public Model.Vector2 WorldPositionAt(Camera2dTimeOptions options) => (new Camera2dAPI(ClientSessions.Transport(ClientConfiguration), ClientSessions.Transport(ClientConfiguration), ClientConfiguration)).WorldPositionAt(new Model.Camera2dTimeRequest(BindModel<Model.Camera2d>(this.RawValue), options.Time)).Value;

    /// <summary>
    /// Sample the 2d camera's world rotation at a time.
    /// </summary>
    /// <param name="Time">The sample time in milliseconds.</param>
    /// <returns>Sample the 2d camera's world rotation at a time.</returns>
    public double WorldRotationAt(double Time) =>
        this.WorldRotationAt(new Camera2dTimeOptions { Time = Time });

    /// <summary>
    /// Sample the 2d camera's world rotation at a time.
    /// </summary>
    /// <param name="options">A 2D camera time request.</param>
    /// <returns>Sample the 2d camera's world rotation at a time.</returns>
    public double WorldRotationAt(Camera2dTimeOptions options) => (new Camera2dAPI(ClientSessions.Transport(ClientConfiguration), ClientSessions.Transport(ClientConfiguration), ClientConfiguration)).WorldRotationAt(new Model.Camera2dTimeRequest(BindModel<Model.Camera2d>(this.RawValue), options.Time)).Value;

    /// <summary>
    /// Sample the 2d camera's zoom at a time.
    /// </summary>
    /// <param name="Time">The sample time in milliseconds.</param>
    /// <returns>Sample the 2d camera's zoom at a time.</returns>
    public Model.Vector2 ZoomAt(double Time) =>
        this.ZoomAt(new Camera2dTimeOptions { Time = Time });

    /// <summary>
    /// Sample the 2d camera's zoom at a time.
    /// </summary>
    /// <param name="options">A 2D camera time request.</param>
    /// <returns>Sample the 2d camera's zoom at a time.</returns>
    public Model.Vector2 ZoomAt(Camera2dTimeOptions options) => (new Camera2dAPI(ClientSessions.Transport(ClientConfiguration), ClientSessions.Transport(ClientConfiguration), ClientConfiguration)).ZoomAt(new Model.Camera2dTimeRequest(BindModel<Model.Camera2d>(this.RawValue), options.Time)).Value;
}
