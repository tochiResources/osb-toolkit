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
    /// <param name="options">Update a 2D object's initial state and flags.</param>
    /// <returns>Configure the 2d mesh's state and geometry and return its information.</returns>
    public new Model.Mesh2dInfo Configure(Object2dConfigureOptions options) => (new Mesh2dAPI(ClientSessions.Transport(ClientConfiguration), ClientSessions.Transport(ClientConfiguration), ClientConfiguration)).Configure(new Model.Object2dConfigureRequest(options.Additive, options.Anchor, options.BitmapSize, options.Color, options.CommandSplitThreshold, options.DofDisabled, options.DofLevel, options.End, options.Exclude, options.Faces, options.FlipH, options.FlipV, options.Layer, options.LodDisabled, options.LodLevel, options.Materials, options.Name, BindModel<Model.Object2d>(this.RawValue), options.Opacity, options.Origin, options.Points, options.Position, options.Rotation, options.Scale, options.Start, options.TexturePath, options.Thickness, options.Vertices));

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
    /// Return the 2d mesh's identity, sprite, vertices, faces, materials, textures, shaders, maps and file-type information.
    /// </summary>
    /// <returns>Return the 2d mesh's identity, sprite, vertices, faces, materials, textures, shaders, maps and file-type information.</returns>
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
    /// Update the 2d mesh's initial state and return its information.
    /// </summary>
    /// <returns>Update the 2d mesh's initial state and return its information.</returns>
    public new Model.Mesh2dInfo SetInitialState() =>
        this.SetInitialState(new Object2dConfigureOptions {  });

    /// <summary>
    /// Update the 2d mesh's initial state and return its information.
    /// </summary>
    /// <param name="Additive">Whether the sprite starts additive.</param>
    /// <returns>Update the 2d mesh's initial state and return its information.</returns>
    public new Model.Mesh2dInfo SetInitialState(bool? Additive) =>
        this.SetInitialState(new Object2dConfigureOptions { Additive = Additive });

    /// <summary>
    /// Update the 2d mesh's initial state and return its information.
    /// </summary>
    /// <param name="Additive">Whether the sprite starts additive.</param>
    /// <param name="Anchor">The initial anchor offset.</param>
    /// <returns>Update the 2d mesh's initial state and return its information.</returns>
    public new Model.Mesh2dInfo SetInitialState(bool? Additive, Model.Vector2 Anchor) =>
        this.SetInitialState(new Object2dConfigureOptions { Additive = Additive, Anchor = Anchor });

    /// <summary>
    /// Update the 2d mesh's initial state and return its information.
    /// </summary>
    /// <param name="Additive">Whether the sprite starts additive.</param>
    /// <param name="Anchor">The initial anchor offset.</param>
    /// <param name="BitmapSize">The texture size used for scale conversion.</param>
    /// <returns>Update the 2d mesh's initial state and return its information.</returns>
    public new Model.Mesh2dInfo SetInitialState(bool? Additive, Model.Vector2 Anchor, List<double> BitmapSize) =>
        this.SetInitialState(new Object2dConfigureOptions { Additive = Additive, Anchor = Anchor, BitmapSize = BitmapSize });

    /// <summary>
    /// Update the 2d mesh's initial state and return its information.
    /// </summary>
    /// <param name="Additive">Whether the sprite starts additive.</param>
    /// <param name="Anchor">The initial anchor offset.</param>
    /// <param name="BitmapSize">The texture size used for scale conversion.</param>
    /// <param name="Color">The initial tint color.</param>
    /// <returns>Update the 2d mesh's initial state and return its information.</returns>
    public new Model.Mesh2dInfo SetInitialState(bool? Additive, Model.Vector2 Anchor, List<double> BitmapSize, Model.Color4 Color) =>
        this.SetInitialState(new Object2dConfigureOptions { Additive = Additive, Anchor = Anchor, BitmapSize = BitmapSize, Color = Color });

    /// <summary>
    /// Update the 2d mesh's initial state and return its information.
    /// </summary>
    /// <param name="Additive">Whether the sprite starts additive.</param>
    /// <param name="Anchor">The initial anchor offset.</param>
    /// <param name="BitmapSize">The texture size used for scale conversion.</param>
    /// <param name="Color">The initial tint color.</param>
    /// <param name="CommandSplitThreshold">The command split threshold for `.osb` export.</param>
    /// <returns>Update the 2d mesh's initial state and return its information.</returns>
    public new Model.Mesh2dInfo SetInitialState(bool? Additive, Model.Vector2 Anchor, List<double> BitmapSize, Model.Color4 Color, double? CommandSplitThreshold) =>
        this.SetInitialState(new Object2dConfigureOptions { Additive = Additive, Anchor = Anchor, BitmapSize = BitmapSize, Color = Color, CommandSplitThreshold = CommandSplitThreshold });

    /// <summary>
    /// Update the 2d mesh's initial state and return its information.
    /// </summary>
    /// <param name="Additive">Whether the sprite starts additive.</param>
    /// <param name="Anchor">The initial anchor offset.</param>
    /// <param name="BitmapSize">The texture size used for scale conversion.</param>
    /// <param name="Color">The initial tint color.</param>
    /// <param name="CommandSplitThreshold">The command split threshold for `.osb` export.</param>
    /// <param name="DofDisabled">Whether depth-of-field processing is disabled.</param>
    /// <returns>Update the 2d mesh's initial state and return its information.</returns>
    public new Model.Mesh2dInfo SetInitialState(bool? Additive, Model.Vector2 Anchor, List<double> BitmapSize, Model.Color4 Color, double? CommandSplitThreshold, bool? DofDisabled) =>
        this.SetInitialState(new Object2dConfigureOptions { Additive = Additive, Anchor = Anchor, BitmapSize = BitmapSize, Color = Color, CommandSplitThreshold = CommandSplitThreshold, DofDisabled = DofDisabled });

    /// <summary>
    /// Update the 2d mesh's initial state and return its information.
    /// </summary>
    /// <param name="Additive">Whether the sprite starts additive.</param>
    /// <param name="Anchor">The initial anchor offset.</param>
    /// <param name="BitmapSize">The texture size used for scale conversion.</param>
    /// <param name="Color">The initial tint color.</param>
    /// <param name="CommandSplitThreshold">The command split threshold for `.osb` export.</param>
    /// <param name="DofDisabled">Whether depth-of-field processing is disabled.</param>
    /// <param name="DofLevel">The active depth-of-field level.</param>
    /// <returns>Update the 2d mesh's initial state and return its information.</returns>
    public new Model.Mesh2dInfo SetInitialState(bool? Additive, Model.Vector2 Anchor, List<double> BitmapSize, Model.Color4 Color, double? CommandSplitThreshold, bool? DofDisabled, int? DofLevel) =>
        this.SetInitialState(new Object2dConfigureOptions { Additive = Additive, Anchor = Anchor, BitmapSize = BitmapSize, Color = Color, CommandSplitThreshold = CommandSplitThreshold, DofDisabled = DofDisabled, DofLevel = DofLevel });

    /// <summary>
    /// Update the 2d mesh's initial state and return its information.
    /// </summary>
    /// <param name="Additive">Whether the sprite starts additive.</param>
    /// <param name="Anchor">The initial anchor offset.</param>
    /// <param name="BitmapSize">The texture size used for scale conversion.</param>
    /// <param name="Color">The initial tint color.</param>
    /// <param name="CommandSplitThreshold">The command split threshold for `.osb` export.</param>
    /// <param name="DofDisabled">Whether depth-of-field processing is disabled.</param>
    /// <param name="DofLevel">The active depth-of-field level.</param>
    /// <param name="End">The line end channel.</param>
    /// <returns>Update the 2d mesh's initial state and return its information.</returns>
    public new Model.Mesh2dInfo SetInitialState(bool? Additive, Model.Vector2 Anchor, List<double> BitmapSize, Model.Color4 Color, double? CommandSplitThreshold, bool? DofDisabled, int? DofLevel, Model.Channel2d End) =>
        this.SetInitialState(new Object2dConfigureOptions { Additive = Additive, Anchor = Anchor, BitmapSize = BitmapSize, Color = Color, CommandSplitThreshold = CommandSplitThreshold, DofDisabled = DofDisabled, DofLevel = DofLevel, End = End });

    /// <summary>
    /// Update the 2d mesh's initial state and return its information.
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
    /// <returns>Update the 2d mesh's initial state and return its information.</returns>
    public new Model.Mesh2dInfo SetInitialState(bool? Additive, Model.Vector2 Anchor, List<double> BitmapSize, Model.Color4 Color, double? CommandSplitThreshold, bool? DofDisabled, int? DofLevel, Model.Channel2d End, bool? Exclude) =>
        this.SetInitialState(new Object2dConfigureOptions { Additive = Additive, Anchor = Anchor, BitmapSize = BitmapSize, Color = Color, CommandSplitThreshold = CommandSplitThreshold, DofDisabled = DofDisabled, DofLevel = DofLevel, End = End, Exclude = Exclude });

    /// <summary>
    /// Update the 2d mesh's initial state and return its information.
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
    /// <returns>Update the 2d mesh's initial state and return its information.</returns>
    public new Model.Mesh2dInfo SetInitialState(bool? Additive, Model.Vector2 Anchor, List<double> BitmapSize, Model.Color4 Color, double? CommandSplitThreshold, bool? DofDisabled, int? DofLevel, Model.Channel2d End, bool? Exclude, List<Model.MeshFace> Faces) =>
        this.SetInitialState(new Object2dConfigureOptions { Additive = Additive, Anchor = Anchor, BitmapSize = BitmapSize, Color = Color, CommandSplitThreshold = CommandSplitThreshold, DofDisabled = DofDisabled, DofLevel = DofLevel, End = End, Exclude = Exclude, Faces = Faces });

    /// <summary>
    /// Update the 2d mesh's initial state and return its information.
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
    /// <returns>Update the 2d mesh's initial state and return its information.</returns>
    public new Model.Mesh2dInfo SetInitialState(bool? Additive, Model.Vector2 Anchor, List<double> BitmapSize, Model.Color4 Color, double? CommandSplitThreshold, bool? DofDisabled, int? DofLevel, Model.Channel2d End, bool? Exclude, List<Model.MeshFace> Faces, bool? FlipH) =>
        this.SetInitialState(new Object2dConfigureOptions { Additive = Additive, Anchor = Anchor, BitmapSize = BitmapSize, Color = Color, CommandSplitThreshold = CommandSplitThreshold, DofDisabled = DofDisabled, DofLevel = DofLevel, End = End, Exclude = Exclude, Faces = Faces, FlipH = FlipH });

    /// <summary>
    /// Update the 2d mesh's initial state and return its information.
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
    /// <returns>Update the 2d mesh's initial state and return its information.</returns>
    public new Model.Mesh2dInfo SetInitialState(bool? Additive, Model.Vector2 Anchor, List<double> BitmapSize, Model.Color4 Color, double? CommandSplitThreshold, bool? DofDisabled, int? DofLevel, Model.Channel2d End, bool? Exclude, List<Model.MeshFace> Faces, bool? FlipH, bool? FlipV) =>
        this.SetInitialState(new Object2dConfigureOptions { Additive = Additive, Anchor = Anchor, BitmapSize = BitmapSize, Color = Color, CommandSplitThreshold = CommandSplitThreshold, DofDisabled = DofDisabled, DofLevel = DofLevel, End = End, Exclude = Exclude, Faces = Faces, FlipH = FlipH, FlipV = FlipV });

    /// <summary>
    /// Update the 2d mesh's initial state and return its information.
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
    /// <returns>Update the 2d mesh's initial state and return its information.</returns>
    public new Model.Mesh2dInfo SetInitialState(bool? Additive, Model.Vector2 Anchor, List<double> BitmapSize, Model.Color4 Color, double? CommandSplitThreshold, bool? DofDisabled, int? DofLevel, Model.Channel2d End, bool? Exclude, List<Model.MeshFace> Faces, bool? FlipH, bool? FlipV, Model.OsbLayer? Layer) =>
        this.SetInitialState(new Object2dConfigureOptions { Additive = Additive, Anchor = Anchor, BitmapSize = BitmapSize, Color = Color, CommandSplitThreshold = CommandSplitThreshold, DofDisabled = DofDisabled, DofLevel = DofLevel, End = End, Exclude = Exclude, Faces = Faces, FlipH = FlipH, FlipV = FlipV, Layer = Layer });

    /// <summary>
    /// Update the 2d mesh's initial state and return its information.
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
    /// <returns>Update the 2d mesh's initial state and return its information.</returns>
    public new Model.Mesh2dInfo SetInitialState(bool? Additive, Model.Vector2 Anchor, List<double> BitmapSize, Model.Color4 Color, double? CommandSplitThreshold, bool? DofDisabled, int? DofLevel, Model.Channel2d End, bool? Exclude, List<Model.MeshFace> Faces, bool? FlipH, bool? FlipV, Model.OsbLayer? Layer, bool? LodDisabled) =>
        this.SetInitialState(new Object2dConfigureOptions { Additive = Additive, Anchor = Anchor, BitmapSize = BitmapSize, Color = Color, CommandSplitThreshold = CommandSplitThreshold, DofDisabled = DofDisabled, DofLevel = DofLevel, End = End, Exclude = Exclude, Faces = Faces, FlipH = FlipH, FlipV = FlipV, Layer = Layer, LodDisabled = LodDisabled });

    /// <summary>
    /// Update the 2d mesh's initial state and return its information.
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
    /// <returns>Update the 2d mesh's initial state and return its information.</returns>
    public new Model.Mesh2dInfo SetInitialState(bool? Additive, Model.Vector2 Anchor, List<double> BitmapSize, Model.Color4 Color, double? CommandSplitThreshold, bool? DofDisabled, int? DofLevel, Model.Channel2d End, bool? Exclude, List<Model.MeshFace> Faces, bool? FlipH, bool? FlipV, Model.OsbLayer? Layer, bool? LodDisabled, int? LodLevel) =>
        this.SetInitialState(new Object2dConfigureOptions { Additive = Additive, Anchor = Anchor, BitmapSize = BitmapSize, Color = Color, CommandSplitThreshold = CommandSplitThreshold, DofDisabled = DofDisabled, DofLevel = DofLevel, End = End, Exclude = Exclude, Faces = Faces, FlipH = FlipH, FlipV = FlipV, Layer = Layer, LodDisabled = LodDisabled, LodLevel = LodLevel });

    /// <summary>
    /// Update the 2d mesh's initial state and return its information.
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
    /// <returns>Update the 2d mesh's initial state and return its information.</returns>
    public new Model.Mesh2dInfo SetInitialState(bool? Additive, Model.Vector2 Anchor, List<double> BitmapSize, Model.Color4 Color, double? CommandSplitThreshold, bool? DofDisabled, int? DofLevel, Model.Channel2d End, bool? Exclude, List<Model.MeshFace> Faces, bool? FlipH, bool? FlipV, Model.OsbLayer? Layer, bool? LodDisabled, int? LodLevel, Dictionary<string, string> Materials) =>
        this.SetInitialState(new Object2dConfigureOptions { Additive = Additive, Anchor = Anchor, BitmapSize = BitmapSize, Color = Color, CommandSplitThreshold = CommandSplitThreshold, DofDisabled = DofDisabled, DofLevel = DofLevel, End = End, Exclude = Exclude, Faces = Faces, FlipH = FlipH, FlipV = FlipV, Layer = Layer, LodDisabled = LodDisabled, LodLevel = LodLevel, Materials = Materials });

    /// <summary>
    /// Update the 2d mesh's initial state and return its information.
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
    /// <returns>Update the 2d mesh's initial state and return its information.</returns>
    public new Model.Mesh2dInfo SetInitialState(bool? Additive, Model.Vector2 Anchor, List<double> BitmapSize, Model.Color4 Color, double? CommandSplitThreshold, bool? DofDisabled, int? DofLevel, Model.Channel2d End, bool? Exclude, List<Model.MeshFace> Faces, bool? FlipH, bool? FlipV, Model.OsbLayer? Layer, bool? LodDisabled, int? LodLevel, Dictionary<string, string> Materials, string Name) =>
        this.SetInitialState(new Object2dConfigureOptions { Additive = Additive, Anchor = Anchor, BitmapSize = BitmapSize, Color = Color, CommandSplitThreshold = CommandSplitThreshold, DofDisabled = DofDisabled, DofLevel = DofLevel, End = End, Exclude = Exclude, Faces = Faces, FlipH = FlipH, FlipV = FlipV, Layer = Layer, LodDisabled = LodDisabled, LodLevel = LodLevel, Materials = Materials, Name = Name });

    /// <summary>
    /// Update the 2d mesh's initial state and return its information.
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
    /// <returns>Update the 2d mesh's initial state and return its information.</returns>
    public new Model.Mesh2dInfo SetInitialState(bool? Additive, Model.Vector2 Anchor, List<double> BitmapSize, Model.Color4 Color, double? CommandSplitThreshold, bool? DofDisabled, int? DofLevel, Model.Channel2d End, bool? Exclude, List<Model.MeshFace> Faces, bool? FlipH, bool? FlipV, Model.OsbLayer? Layer, bool? LodDisabled, int? LodLevel, Dictionary<string, string> Materials, string Name, double? Opacity) =>
        this.SetInitialState(new Object2dConfigureOptions { Additive = Additive, Anchor = Anchor, BitmapSize = BitmapSize, Color = Color, CommandSplitThreshold = CommandSplitThreshold, DofDisabled = DofDisabled, DofLevel = DofLevel, End = End, Exclude = Exclude, Faces = Faces, FlipH = FlipH, FlipV = FlipV, Layer = Layer, LodDisabled = LodDisabled, LodLevel = LodLevel, Materials = Materials, Name = Name, Opacity = Opacity });

    /// <summary>
    /// Update the 2d mesh's initial state and return its information.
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
    /// <returns>Update the 2d mesh's initial state and return its information.</returns>
    public new Model.Mesh2dInfo SetInitialState(bool? Additive, Model.Vector2 Anchor, List<double> BitmapSize, Model.Color4 Color, double? CommandSplitThreshold, bool? DofDisabled, int? DofLevel, Model.Channel2d End, bool? Exclude, List<Model.MeshFace> Faces, bool? FlipH, bool? FlipV, Model.OsbLayer? Layer, bool? LodDisabled, int? LodLevel, Dictionary<string, string> Materials, string Name, double? Opacity, Model.OsbOrigin? Origin) =>
        this.SetInitialState(new Object2dConfigureOptions { Additive = Additive, Anchor = Anchor, BitmapSize = BitmapSize, Color = Color, CommandSplitThreshold = CommandSplitThreshold, DofDisabled = DofDisabled, DofLevel = DofLevel, End = End, Exclude = Exclude, Faces = Faces, FlipH = FlipH, FlipV = FlipV, Layer = Layer, LodDisabled = LodDisabled, LodLevel = LodLevel, Materials = Materials, Name = Name, Opacity = Opacity, Origin = Origin });

    /// <summary>
    /// Update the 2d mesh's initial state and return its information.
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
    /// <returns>Update the 2d mesh's initial state and return its information.</returns>
    public new Model.Mesh2dInfo SetInitialState(bool? Additive, Model.Vector2 Anchor, List<double> BitmapSize, Model.Color4 Color, double? CommandSplitThreshold, bool? DofDisabled, int? DofLevel, Model.Channel2d End, bool? Exclude, List<Model.MeshFace> Faces, bool? FlipH, bool? FlipV, Model.OsbLayer? Layer, bool? LodDisabled, int? LodLevel, Dictionary<string, string> Materials, string Name, double? Opacity, Model.OsbOrigin? Origin, List<Model.Channel2d> Points) =>
        this.SetInitialState(new Object2dConfigureOptions { Additive = Additive, Anchor = Anchor, BitmapSize = BitmapSize, Color = Color, CommandSplitThreshold = CommandSplitThreshold, DofDisabled = DofDisabled, DofLevel = DofLevel, End = End, Exclude = Exclude, Faces = Faces, FlipH = FlipH, FlipV = FlipV, Layer = Layer, LodDisabled = LodDisabled, LodLevel = LodLevel, Materials = Materials, Name = Name, Opacity = Opacity, Origin = Origin, Points = Points });

    /// <summary>
    /// Update the 2d mesh's initial state and return its information.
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
    /// <returns>Update the 2d mesh's initial state and return its information.</returns>
    public new Model.Mesh2dInfo SetInitialState(bool? Additive, Model.Vector2 Anchor, List<double> BitmapSize, Model.Color4 Color, double? CommandSplitThreshold, bool? DofDisabled, int? DofLevel, Model.Channel2d End, bool? Exclude, List<Model.MeshFace> Faces, bool? FlipH, bool? FlipV, Model.OsbLayer? Layer, bool? LodDisabled, int? LodLevel, Dictionary<string, string> Materials, string Name, double? Opacity, Model.OsbOrigin? Origin, List<Model.Channel2d> Points, Model.Vector2 Position) =>
        this.SetInitialState(new Object2dConfigureOptions { Additive = Additive, Anchor = Anchor, BitmapSize = BitmapSize, Color = Color, CommandSplitThreshold = CommandSplitThreshold, DofDisabled = DofDisabled, DofLevel = DofLevel, End = End, Exclude = Exclude, Faces = Faces, FlipH = FlipH, FlipV = FlipV, Layer = Layer, LodDisabled = LodDisabled, LodLevel = LodLevel, Materials = Materials, Name = Name, Opacity = Opacity, Origin = Origin, Points = Points, Position = Position });

    /// <summary>
    /// Update the 2d mesh's initial state and return its information.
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
    /// <returns>Update the 2d mesh's initial state and return its information.</returns>
    public new Model.Mesh2dInfo SetInitialState(bool? Additive, Model.Vector2 Anchor, List<double> BitmapSize, Model.Color4 Color, double? CommandSplitThreshold, bool? DofDisabled, int? DofLevel, Model.Channel2d End, bool? Exclude, List<Model.MeshFace> Faces, bool? FlipH, bool? FlipV, Model.OsbLayer? Layer, bool? LodDisabled, int? LodLevel, Dictionary<string, string> Materials, string Name, double? Opacity, Model.OsbOrigin? Origin, List<Model.Channel2d> Points, Model.Vector2 Position, double? Rotation) =>
        this.SetInitialState(new Object2dConfigureOptions { Additive = Additive, Anchor = Anchor, BitmapSize = BitmapSize, Color = Color, CommandSplitThreshold = CommandSplitThreshold, DofDisabled = DofDisabled, DofLevel = DofLevel, End = End, Exclude = Exclude, Faces = Faces, FlipH = FlipH, FlipV = FlipV, Layer = Layer, LodDisabled = LodDisabled, LodLevel = LodLevel, Materials = Materials, Name = Name, Opacity = Opacity, Origin = Origin, Points = Points, Position = Position, Rotation = Rotation });

    /// <summary>
    /// Update the 2d mesh's initial state and return its information.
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
    /// <returns>Update the 2d mesh's initial state and return its information.</returns>
    public new Model.Mesh2dInfo SetInitialState(bool? Additive, Model.Vector2 Anchor, List<double> BitmapSize, Model.Color4 Color, double? CommandSplitThreshold, bool? DofDisabled, int? DofLevel, Model.Channel2d End, bool? Exclude, List<Model.MeshFace> Faces, bool? FlipH, bool? FlipV, Model.OsbLayer? Layer, bool? LodDisabled, int? LodLevel, Dictionary<string, string> Materials, string Name, double? Opacity, Model.OsbOrigin? Origin, List<Model.Channel2d> Points, Model.Vector2 Position, double? Rotation, Model.Vector2 Scale) =>
        this.SetInitialState(new Object2dConfigureOptions { Additive = Additive, Anchor = Anchor, BitmapSize = BitmapSize, Color = Color, CommandSplitThreshold = CommandSplitThreshold, DofDisabled = DofDisabled, DofLevel = DofLevel, End = End, Exclude = Exclude, Faces = Faces, FlipH = FlipH, FlipV = FlipV, Layer = Layer, LodDisabled = LodDisabled, LodLevel = LodLevel, Materials = Materials, Name = Name, Opacity = Opacity, Origin = Origin, Points = Points, Position = Position, Rotation = Rotation, Scale = Scale });

    /// <summary>
    /// Update the 2d mesh's initial state and return its information.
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
    /// <returns>Update the 2d mesh's initial state and return its information.</returns>
    public new Model.Mesh2dInfo SetInitialState(bool? Additive, Model.Vector2 Anchor, List<double> BitmapSize, Model.Color4 Color, double? CommandSplitThreshold, bool? DofDisabled, int? DofLevel, Model.Channel2d End, bool? Exclude, List<Model.MeshFace> Faces, bool? FlipH, bool? FlipV, Model.OsbLayer? Layer, bool? LodDisabled, int? LodLevel, Dictionary<string, string> Materials, string Name, double? Opacity, Model.OsbOrigin? Origin, List<Model.Channel2d> Points, Model.Vector2 Position, double? Rotation, Model.Vector2 Scale, Model.Channel2d Start) =>
        this.SetInitialState(new Object2dConfigureOptions { Additive = Additive, Anchor = Anchor, BitmapSize = BitmapSize, Color = Color, CommandSplitThreshold = CommandSplitThreshold, DofDisabled = DofDisabled, DofLevel = DofLevel, End = End, Exclude = Exclude, Faces = Faces, FlipH = FlipH, FlipV = FlipV, Layer = Layer, LodDisabled = LodDisabled, LodLevel = LodLevel, Materials = Materials, Name = Name, Opacity = Opacity, Origin = Origin, Points = Points, Position = Position, Rotation = Rotation, Scale = Scale, Start = Start });

    /// <summary>
    /// Update the 2d mesh's initial state and return its information.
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
    /// <returns>Update the 2d mesh's initial state and return its information.</returns>
    public new Model.Mesh2dInfo SetInitialState(bool? Additive, Model.Vector2 Anchor, List<double> BitmapSize, Model.Color4 Color, double? CommandSplitThreshold, bool? DofDisabled, int? DofLevel, Model.Channel2d End, bool? Exclude, List<Model.MeshFace> Faces, bool? FlipH, bool? FlipV, Model.OsbLayer? Layer, bool? LodDisabled, int? LodLevel, Dictionary<string, string> Materials, string Name, double? Opacity, Model.OsbOrigin? Origin, List<Model.Channel2d> Points, Model.Vector2 Position, double? Rotation, Model.Vector2 Scale, Model.Channel2d Start, string TexturePath) =>
        this.SetInitialState(new Object2dConfigureOptions { Additive = Additive, Anchor = Anchor, BitmapSize = BitmapSize, Color = Color, CommandSplitThreshold = CommandSplitThreshold, DofDisabled = DofDisabled, DofLevel = DofLevel, End = End, Exclude = Exclude, Faces = Faces, FlipH = FlipH, FlipV = FlipV, Layer = Layer, LodDisabled = LodDisabled, LodLevel = LodLevel, Materials = Materials, Name = Name, Opacity = Opacity, Origin = Origin, Points = Points, Position = Position, Rotation = Rotation, Scale = Scale, Start = Start, TexturePath = TexturePath });

    /// <summary>
    /// Update the 2d mesh's initial state and return its information.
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
    /// <returns>Update the 2d mesh's initial state and return its information.</returns>
    public new Model.Mesh2dInfo SetInitialState(bool? Additive, Model.Vector2 Anchor, List<double> BitmapSize, Model.Color4 Color, double? CommandSplitThreshold, bool? DofDisabled, int? DofLevel, Model.Channel2d End, bool? Exclude, List<Model.MeshFace> Faces, bool? FlipH, bool? FlipV, Model.OsbLayer? Layer, bool? LodDisabled, int? LodLevel, Dictionary<string, string> Materials, string Name, double? Opacity, Model.OsbOrigin? Origin, List<Model.Channel2d> Points, Model.Vector2 Position, double? Rotation, Model.Vector2 Scale, Model.Channel2d Start, string TexturePath, Model.Channel2d Thickness) =>
        this.SetInitialState(new Object2dConfigureOptions { Additive = Additive, Anchor = Anchor, BitmapSize = BitmapSize, Color = Color, CommandSplitThreshold = CommandSplitThreshold, DofDisabled = DofDisabled, DofLevel = DofLevel, End = End, Exclude = Exclude, Faces = Faces, FlipH = FlipH, FlipV = FlipV, Layer = Layer, LodDisabled = LodDisabled, LodLevel = LodLevel, Materials = Materials, Name = Name, Opacity = Opacity, Origin = Origin, Points = Points, Position = Position, Rotation = Rotation, Scale = Scale, Start = Start, TexturePath = TexturePath, Thickness = Thickness });

    /// <summary>
    /// Update the 2d mesh's initial state and return its information.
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
    /// <returns>Update the 2d mesh's initial state and return its information.</returns>
    public new Model.Mesh2dInfo SetInitialState(bool? Additive, Model.Vector2 Anchor, List<double> BitmapSize, Model.Color4 Color, double? CommandSplitThreshold, bool? DofDisabled, int? DofLevel, Model.Channel2d End, bool? Exclude, List<Model.MeshFace> Faces, bool? FlipH, bool? FlipV, Model.OsbLayer? Layer, bool? LodDisabled, int? LodLevel, Dictionary<string, string> Materials, string Name, double? Opacity, Model.OsbOrigin? Origin, List<Model.Channel2d> Points, Model.Vector2 Position, double? Rotation, Model.Vector2 Scale, Model.Channel2d Start, string TexturePath, Model.Channel2d Thickness, List<Model.Vector2> Vertices) =>
        this.SetInitialState(new Object2dConfigureOptions { Additive = Additive, Anchor = Anchor, BitmapSize = BitmapSize, Color = Color, CommandSplitThreshold = CommandSplitThreshold, DofDisabled = DofDisabled, DofLevel = DofLevel, End = End, Exclude = Exclude, Faces = Faces, FlipH = FlipH, FlipV = FlipV, Layer = Layer, LodDisabled = LodDisabled, LodLevel = LodLevel, Materials = Materials, Name = Name, Opacity = Opacity, Origin = Origin, Points = Points, Position = Position, Rotation = Rotation, Scale = Scale, Start = Start, TexturePath = TexturePath, Thickness = Thickness, Vertices = Vertices });

    /// <summary>
    /// Update the 2d mesh's initial state and return its information.
    /// </summary>
    /// <param name="options">Update a 2D object's initial state and flags.</param>
    /// <returns>Update the 2d mesh's initial state and return its information.</returns>
    public new Model.Mesh2dInfo SetInitialState(Object2dConfigureOptions options) => (new Mesh2dAPI(ClientSessions.Transport(ClientConfiguration), ClientSessions.Transport(ClientConfiguration), ClientConfiguration)).SetInitialState(new Model.Object2dConfigureRequest(options.Additive, options.Anchor, options.BitmapSize, options.Color, options.CommandSplitThreshold, options.DofDisabled, options.DofLevel, options.End, options.Exclude, options.Faces, options.FlipH, options.FlipV, options.Layer, options.LodDisabled, options.LodLevel, options.Materials, options.Name, BindModel<Model.Object2d>(this.RawValue), options.Opacity, options.Origin, options.Points, options.Position, options.Rotation, options.Scale, options.Start, options.TexturePath, options.Thickness, options.Vertices));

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
