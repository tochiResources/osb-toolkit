#nullable disable
#pragma warning disable CS0108, CS0109, CS0114
using System;
using tochiRes.osbTK.Api;
using tochiRes.osbTK.Client;
using tochiRes.osbTK.Model;
using Model = tochiRes.osbTK.Model;
using Animation2dRuntime = global::tochiRes.osbTK.Client.Runtime.Animation2d;
using Camera2dRuntime = global::tochiRes.osbTK.Client.Runtime.Camera2d;
using Camera3dRuntime = global::tochiRes.osbTK.Client.Runtime.Camera3d;
using Line2dRuntime = global::tochiRes.osbTK.Client.Runtime.Line2d;
using Mesh2dRuntime = global::tochiRes.osbTK.Client.Runtime.Mesh2d;
using Node2dRuntime = global::tochiRes.osbTK.Client.Runtime.Node2d;
using Scene2dRuntime = global::tochiRes.osbTK.Client.Runtime.Scene2d;
using Sprite2dRuntime = global::tochiRes.osbTK.Client.Runtime.Sprite2d;
using Triangle2dRuntime = global::tochiRes.osbTK.Client.Runtime.Triangle2d;

namespace tochiRes.osbTK.Client.Base.Runtime;

/// <summary>
/// The abstract OsbClient `Scene2d` base client.
/// </summary>
public abstract class Scene2d : Object2d
{
    private readonly Scene2dAPI api;

    /// <summary>
    /// Creates a new abstract `Scene2d` base client.
    /// </summary>
    protected Scene2d(Configuration configuration, Scene2dAPI api, object value = null) : base(configuration, null, value)
    {
        ClientConfiguration = configuration;
        this.api = api;
        RawValue = value ?? new Model.Scene2d();
    }

    /// <summary>
    /// Add a timeline context to a 2D scene and return the updated scene.
    /// </summary>
    /// <param name="Timeline">The timeline to add.</param>
    /// <returns>The scene with the timeline added</returns>
    public Scene2dRuntime AddTimeline(Model.TimelineContext Timeline) =>
        this.AddTimeline(new Scene2dAddTimelineOptions { Timeline = Timeline });

    /// <summary>
    /// Add a timeline context to a 2D scene and return the updated scene.
    /// </summary>
    /// <param name="options">Wire request for `Scene2d.addTimeline` with its payload fields.</param>
    /// <returns>The scene with the timeline added</returns>
    public Scene2dRuntime AddTimeline(Scene2dAddTimelineOptions options) => (Scene2dRuntime)CreateValueClient("Scene2d", (new Scene2dAPI(ClientSessions.Transport(ClientConfiguration), ClientSessions.Transport(ClientConfiguration), ClientConfiguration)).AddTimeline(new Model.Scene2dAddTimelineRequest(BindModel<Model.Scene2d>(this.RawValue), options.Timeline)));

    /// <summary>
    /// Sample the 2d scene's color at a time.
    /// </summary>
    /// <param name="Time">The sample time in milliseconds.</param>
    /// <returns>Sample the 2d scene's color at a time.</returns>
    public Model.Color4 ColorAt(double Time) =>
        this.ColorAt(new Scene2dStateOptions { Time = Time });

    /// <summary>
    /// Sample the 2d scene's color at a time.
    /// </summary>
    /// <param name="options">A 2D scene sampling request.</param>
    /// <returns>Sample the 2d scene's color at a time.</returns>
    public Model.Color4 ColorAt(Scene2dStateOptions options) => (new Scene2dAPI(ClientSessions.Transport(ClientConfiguration), ClientSessions.Transport(ClientConfiguration), ClientConfiguration)).ColorAt(new Model.Scene2dStateRequest(BindModel<Model.Scene2d>(this.RawValue), options.Time)).Value;

    /// <summary>
    /// Configure the 2d scene's state and return its information.
    /// </summary>
    /// <param name="options">Update a 2D object's initial state and flags.</param>
    /// <returns>Configure the 2d scene's state and return its information.</returns>
    public new Model.Scene2dInfo Configure(Object2dConfigureOptions options) => (new Scene2dAPI(ClientSessions.Transport(ClientConfiguration), ClientSessions.Transport(ClientConfiguration), ClientConfiguration)).Configure(new Model.Object2dConfigureRequest(options.Additive, options.Anchor, options.BitmapSize, options.Color, options.CommandSplitThreshold, options.DofDisabled, options.DofLevel, options.End, options.Exclude, options.Faces, options.FlipH, options.FlipV, options.Layer, options.LodDisabled, options.LodLevel, options.Materials, options.Name, BindModel<Model.Object2d>(this.RawValue), options.Opacity, options.Origin, options.Points, options.Position, options.Rotation, options.Scale, options.Start, options.TexturePath, options.Thickness, options.Vertices));

    /// <summary>
    /// Create an animation object in the 2d scene.
    /// </summary>
    /// <param name="TexturePath">The sprite texture path.</param>
    /// <returns>Create an animation object in the 2d scene.</returns>
    public Animation2dRuntime CreateAnimation(string TexturePath) =>
        this.CreateAnimation(new Sprite2dCreateOptions { TexturePath = TexturePath });

    /// <summary>
    /// Create an animation object in the 2d scene.
    /// </summary>
    /// <param name="TexturePath">The sprite texture path.</param>
    /// <param name="Additive">Whether the sprite composites additively.</param>
    /// <returns>Create an animation object in the 2d scene.</returns>
    public Animation2dRuntime CreateAnimation(string TexturePath, bool? Additive) =>
        this.CreateAnimation(new Sprite2dCreateOptions { TexturePath = TexturePath, Additive = Additive });

    /// <summary>
    /// Create an animation object in the 2d scene.
    /// </summary>
    /// <param name="TexturePath">The sprite texture path.</param>
    /// <param name="Additive">Whether the sprite composites additively.</param>
    /// <param name="FrameDelay">Optional animation frame delay in milliseconds.</param>
    /// <returns>Create an animation object in the 2d scene.</returns>
    public Animation2dRuntime CreateAnimation(string TexturePath, bool? Additive, double? FrameDelay) =>
        this.CreateAnimation(new Sprite2dCreateOptions { TexturePath = TexturePath, Additive = Additive, FrameDelay = FrameDelay });

    /// <summary>
    /// Create an animation object in the 2d scene.
    /// </summary>
    /// <param name="TexturePath">The sprite texture path.</param>
    /// <param name="Additive">Whether the sprite composites additively.</param>
    /// <param name="FrameDelay">Optional animation frame delay in milliseconds.</param>
    /// <param name="Frames">Optional animation frame count.</param>
    /// <returns>Create an animation object in the 2d scene.</returns>
    public Animation2dRuntime CreateAnimation(string TexturePath, bool? Additive, double? FrameDelay, int? Frames) =>
        this.CreateAnimation(new Sprite2dCreateOptions { TexturePath = TexturePath, Additive = Additive, FrameDelay = FrameDelay, Frames = Frames });

    /// <summary>
    /// Create an animation object in the 2d scene.
    /// </summary>
    /// <param name="TexturePath">The sprite texture path.</param>
    /// <param name="Additive">Whether the sprite composites additively.</param>
    /// <param name="FrameDelay">Optional animation frame delay in milliseconds.</param>
    /// <param name="Frames">Optional animation frame count.</param>
    /// <param name="LoopType">Optional animation loop mode.</param>
    /// <returns>Create an animation object in the 2d scene.</returns>
    public Animation2dRuntime CreateAnimation(string TexturePath, bool? Additive, double? FrameDelay, int? Frames, Model.OsbLoopType? LoopType) =>
        this.CreateAnimation(new Sprite2dCreateOptions { TexturePath = TexturePath, Additive = Additive, FrameDelay = FrameDelay, Frames = Frames, LoopType = LoopType });

    /// <summary>
    /// Create an animation object in the 2d scene.
    /// </summary>
    /// <param name="TexturePath">The sprite texture path.</param>
    /// <param name="Additive">Whether the sprite composites additively.</param>
    /// <param name="FrameDelay">Optional animation frame delay in milliseconds.</param>
    /// <param name="Frames">Optional animation frame count.</param>
    /// <param name="LoopType">Optional animation loop mode.</param>
    /// <param name="Name">An optional sprite node name for generator lookups.</param>
    /// <returns>Create an animation object in the 2d scene.</returns>
    public Animation2dRuntime CreateAnimation(string TexturePath, bool? Additive, double? FrameDelay, int? Frames, Model.OsbLoopType? LoopType, string Name) =>
        this.CreateAnimation(new Sprite2dCreateOptions { TexturePath = TexturePath, Additive = Additive, FrameDelay = FrameDelay, Frames = Frames, LoopType = LoopType, Name = Name });

    /// <summary>
    /// Create an animation object in the 2d scene.
    /// </summary>
    /// <param name="TexturePath">The sprite texture path.</param>
    /// <param name="Additive">Whether the sprite composites additively.</param>
    /// <param name="FrameDelay">Optional animation frame delay in milliseconds.</param>
    /// <param name="Frames">Optional animation frame count.</param>
    /// <param name="LoopType">Optional animation loop mode.</param>
    /// <param name="Name">An optional sprite node name for generator lookups.</param>
    /// <param name="Origin">The 2D anchor origin.</param>
    /// <returns>Create an animation object in the 2d scene.</returns>
    public Animation2dRuntime CreateAnimation(string TexturePath, bool? Additive, double? FrameDelay, int? Frames, Model.OsbLoopType? LoopType, string Name, Model.OsbOrigin? Origin) =>
        this.CreateAnimation(new Sprite2dCreateOptions { TexturePath = TexturePath, Additive = Additive, FrameDelay = FrameDelay, Frames = Frames, LoopType = LoopType, Name = Name, Origin = Origin });

    /// <summary>
    /// Create an animation object in the 2d scene.
    /// </summary>
    /// <param name="options">Create a 2D sprite node value.</param>
    /// <returns>Create an animation object in the 2d scene.</returns>
    public Animation2dRuntime CreateAnimation(Sprite2dCreateOptions options) => (Animation2dRuntime)CreateValueClient("Animation2d", (new Scene2dAPI(ClientSessions.Transport(ClientConfiguration), ClientSessions.Transport(ClientConfiguration), ClientConfiguration)).CreateAnimation(new Model.Sprite2dCreateRequest(options.Additive, options.FrameDelay, options.Frames, options.LoopType, options.Name, options.Origin, options.TexturePath)));

    /// <summary>
    /// Create a 2D camera value for the 2d scene.
    /// </summary>
    /// <returns>Create a 2D camera value for the 2d scene.</returns>
    public Camera2dRuntime CreateCamera2d() =>
        this.CreateCamera2d(new SceneCameraCreateOptions {  });

    /// <summary>
    /// Create a 2D camera value for the 2d scene.
    /// </summary>
    /// <param name="Index">An optional camera selection index.</param>
    /// <returns>Create a 2D camera value for the 2d scene.</returns>
    public Camera2dRuntime CreateCamera2d(int? Index) =>
        this.CreateCamera2d(new SceneCameraCreateOptions { Index = Index });

    /// <summary>
    /// Create a 2D camera value for the 2d scene.
    /// </summary>
    /// <param name="Index">An optional camera selection index.</param>
    /// <param name="Name">An optional camera name.</param>
    /// <returns>Create a 2D camera value for the 2d scene.</returns>
    public Camera2dRuntime CreateCamera2d(int? Index, string Name) =>
        this.CreateCamera2d(new SceneCameraCreateOptions { Index = Index, Name = Name });

    /// <summary>
    /// Create a 2D camera value for the 2d scene.
    /// </summary>
    /// <param name="options">A 2D scene camera factory request.</param>
    /// <returns>Create a 2D camera value for the 2d scene.</returns>
    public Camera2dRuntime CreateCamera2d(SceneCameraCreateOptions options) => (Camera2dRuntime)CreateValueClient("Camera2d", (new Scene2dAPI(ClientSessions.Transport(ClientConfiguration), ClientSessions.Transport(ClientConfiguration), ClientConfiguration)).CreateCamera2d(new Model.SceneCameraCreateRequest(options.Index, options.Name)));

    /// <summary>
    /// Create a 3D camera value for the 2d scene.
    /// </summary>
    /// <returns>Create a 3D camera value for the 2d scene.</returns>
    public Camera3dRuntime CreateCamera3d() =>
        this.CreateCamera3d(new SceneCamera3dCreateOptions {  });

    /// <summary>
    /// Create a 3D camera value for the 2d scene.
    /// </summary>
    /// <param name="Index">An optional camera selection index.</param>
    /// <returns>Create a 3D camera value for the 2d scene.</returns>
    public Camera3dRuntime CreateCamera3d(int? Index) =>
        this.CreateCamera3d(new SceneCamera3dCreateOptions { Index = Index });

    /// <summary>
    /// Create a 3D camera value for the 2d scene.
    /// </summary>
    /// <param name="Index">An optional camera selection index.</param>
    /// <param name="Kind">The 3D projection kind.</param>
    /// <returns>Create a 3D camera value for the 2d scene.</returns>
    public Camera3dRuntime CreateCamera3d(int? Index, Model.Camera3dKind? Kind) =>
        this.CreateCamera3d(new SceneCamera3dCreateOptions { Index = Index, Kind = Kind });

    /// <summary>
    /// Create a 3D camera value for the 2d scene.
    /// </summary>
    /// <param name="Index">An optional camera selection index.</param>
    /// <param name="Kind">The 3D projection kind.</param>
    /// <param name="Name">An optional camera name.</param>
    /// <returns>Create a 3D camera value for the 2d scene.</returns>
    public Camera3dRuntime CreateCamera3d(int? Index, Model.Camera3dKind? Kind, string Name) =>
        this.CreateCamera3d(new SceneCamera3dCreateOptions { Index = Index, Kind = Kind, Name = Name });

    /// <summary>
    /// Create a 3D camera value for the 2d scene.
    /// </summary>
    /// <param name="options">A 3D scene camera factory request.</param>
    /// <returns>Create a 3D camera value for the 2d scene.</returns>
    public Camera3dRuntime CreateCamera3d(SceneCamera3dCreateOptions options) => (Camera3dRuntime)CreateValueClient("Camera3d", (new Scene2dAPI(ClientSessions.Transport(ClientConfiguration), ClientSessions.Transport(ClientConfiguration), ClientConfiguration)).CreateCamera3d(new Model.SceneCamera3dCreateRequest(options.Index, options.Kind, options.Name)));

    /// <summary>
    /// Create a line object in the 2d scene.
    /// </summary>
    /// <param name="TexturePath">The line texture path.</param>
    /// <returns>Create a line object in the 2d scene.</returns>
    public Line2dRuntime CreateLine(string TexturePath) =>
        this.CreateLine(new Line2dCreateOptions { TexturePath = TexturePath });

    /// <summary>
    /// Create a line object in the 2d scene.
    /// </summary>
    /// <param name="TexturePath">The line texture path.</param>
    /// <param name="BitmapSize">The texture size used for scale conversion.</param>
    /// <returns>Create a line object in the 2d scene.</returns>
    public Line2dRuntime CreateLine(string TexturePath, List<double> BitmapSize) =>
        this.CreateLine(new Line2dCreateOptions { TexturePath = TexturePath, BitmapSize = BitmapSize });

    /// <summary>
    /// Create a line object in the 2d scene.
    /// </summary>
    /// <param name="TexturePath">The line texture path.</param>
    /// <param name="BitmapSize">The texture size used for scale conversion.</param>
    /// <param name="Origin">The line anchor origin.</param>
    /// <returns>Create a line object in the 2d scene.</returns>
    public Line2dRuntime CreateLine(string TexturePath, List<double> BitmapSize, Model.OsbOrigin? Origin) =>
        this.CreateLine(new Line2dCreateOptions { TexturePath = TexturePath, BitmapSize = BitmapSize, Origin = Origin });

    /// <summary>
    /// Create a line object in the 2d scene.
    /// </summary>
    /// <param name="TexturePath">The line texture path.</param>
    /// <param name="BitmapSize">The texture size used for scale conversion.</param>
    /// <param name="Origin">The line anchor origin.</param>
    /// <param name="Name">An optional line node name for generator lookups.</param>
    /// <returns>Create a line object in the 2d scene.</returns>
    public Line2dRuntime CreateLine(string TexturePath, List<double> BitmapSize, Model.OsbOrigin? Origin, string Name) =>
        this.CreateLine(new Line2dCreateOptions { TexturePath = TexturePath, BitmapSize = BitmapSize, Origin = Origin, Name = Name });

    /// <summary>
    /// Create a line object in the 2d scene.
    /// </summary>
    /// <param name="options">Create a 2D line node referencing a line texture with optional origin and bitmap size.</param>
    /// <returns>Create a line object in the 2d scene.</returns>
    public Line2dRuntime CreateLine(Line2dCreateOptions options) => (Line2dRuntime)CreateValueClient("Line2d", (new Scene2dAPI(ClientSessions.Transport(ClientConfiguration), ClientSessions.Transport(ClientConfiguration), ClientConfiguration)).CreateLine(new Model.Line2dCreateRequest(options.BitmapSize, options.Name, options.Origin, options.TexturePath)));

    /// <summary>
    /// Create a mesh object in the 2d scene.
    /// </summary>
    /// <returns>Create a mesh object in the 2d scene.</returns>
    public Mesh2dRuntime CreateMesh() =>
        this.CreateMesh(new Mesh2dCreateOptions {  });

    /// <summary>
    /// Create a mesh object in the 2d scene.
    /// </summary>
    /// <param name="BitmapSize">The texture size used for scale conversion.</param>
    /// <returns>Create a mesh object in the 2d scene.</returns>
    public Mesh2dRuntime CreateMesh(List<double> BitmapSize) =>
        this.CreateMesh(new Mesh2dCreateOptions { BitmapSize = BitmapSize });

    /// <summary>
    /// Create a mesh object in the 2d scene.
    /// </summary>
    /// <param name="BitmapSize">The texture size used for scale conversion.</param>
    /// <param name="Name">A label for debugging.</param>
    /// <returns>Create a mesh object in the 2d scene.</returns>
    public Mesh2dRuntime CreateMesh(List<double> BitmapSize, string Name) =>
        this.CreateMesh(new Mesh2dCreateOptions { BitmapSize = BitmapSize, Name = Name });

    /// <summary>
    /// Create a mesh object in the 2d scene.
    /// </summary>
    /// <param name="BitmapSize">The texture size used for scale conversion.</param>
    /// <param name="Name">A label for debugging.</param>
    /// <param name="Origin">The texture anchor origin.</param>
    /// <returns>Create a mesh object in the 2d scene.</returns>
    public Mesh2dRuntime CreateMesh(List<double> BitmapSize, string Name, Model.OsbOrigin? Origin) =>
        this.CreateMesh(new Mesh2dCreateOptions { BitmapSize = BitmapSize, Name = Name, Origin = Origin });

    /// <summary>
    /// Create a mesh object in the 2d scene.
    /// </summary>
    /// <param name="BitmapSize">The texture size used for scale conversion.</param>
    /// <param name="Name">A label for debugging.</param>
    /// <param name="Origin">The texture anchor origin.</param>
    /// <param name="TexturePath">The default texture path.</param>
    /// <returns>Create a mesh object in the 2d scene.</returns>
    public Mesh2dRuntime CreateMesh(List<double> BitmapSize, string Name, Model.OsbOrigin? Origin, string TexturePath) =>
        this.CreateMesh(new Mesh2dCreateOptions { BitmapSize = BitmapSize, Name = Name, Origin = Origin, TexturePath = TexturePath });

    /// <summary>
    /// Create a mesh object in the 2d scene.
    /// </summary>
    /// <param name="options">Create a 2D mesh node with optional texture, origin and bitmap size.</param>
    /// <returns>Create a mesh object in the 2d scene.</returns>
    public Mesh2dRuntime CreateMesh(Mesh2dCreateOptions options) => (Mesh2dRuntime)CreateValueClient("Mesh2d", (new Scene2dAPI(ClientSessions.Transport(ClientConfiguration), ClientSessions.Transport(ClientConfiguration), ClientConfiguration)).CreateMesh(new Model.Mesh2dCreateRequest(options.BitmapSize, options.Name, options.Origin, options.TexturePath)));

    /// <summary>
    /// Create a group node in the 2d scene.
    /// </summary>
    /// <returns>Create a group node in the 2d scene.</returns>
    public Node2dRuntime CreateNode() =>
        this.CreateNode(new Node2dCreateOptions {  });

    /// <summary>
    /// Create a group node in the 2d scene.
    /// </summary>
    /// <param name="Layer">The target layer: an osu! layer assignment or a storyboard layer handle.</param>
    /// <returns>Create a group node in the 2d scene.</returns>
    public Node2dRuntime CreateNode(Model.OsbLayer? Layer) =>
        this.CreateNode(new Node2dCreateOptions { Layer = Layer });

    /// <summary>
    /// Create a group node in the 2d scene.
    /// </summary>
    /// <param name="Layer">The target layer: an osu! layer assignment or a storyboard layer handle.</param>
    /// <param name="Name">A label for debugging.</param>
    /// <returns>Create a group node in the 2d scene.</returns>
    public Node2dRuntime CreateNode(Model.OsbLayer? Layer, string Name) =>
        this.CreateNode(new Node2dCreateOptions { Layer = Layer, Name = Name });

    /// <summary>
    /// Create a group node in the 2d scene.
    /// </summary>
    /// <param name="options">Create an empty 2D group node with an optional name and layer.</param>
    /// <returns>Create a group node in the 2d scene.</returns>
    public Node2dRuntime CreateNode(Node2dCreateOptions options) => (Node2dRuntime)CreateValueClient("Node2d", (new Scene2dAPI(ClientSessions.Transport(ClientConfiguration), ClientSessions.Transport(ClientConfiguration), ClientConfiguration)).CreateNode(new Model.Node2dCreateRequest(options.Layer, null, options.Name)));

    /// <summary>
    /// Create a sprite object in the 2d scene.
    /// </summary>
    /// <param name="TexturePath">The sprite texture path.</param>
    /// <returns>Create a sprite object in the 2d scene.</returns>
    public Sprite2dRuntime CreateSprite(string TexturePath) =>
        this.CreateSprite(new Sprite2dCreateOptions { TexturePath = TexturePath });

    /// <summary>
    /// Create a sprite object in the 2d scene.
    /// </summary>
    /// <param name="TexturePath">The sprite texture path.</param>
    /// <param name="Additive">Whether the sprite composites additively.</param>
    /// <returns>Create a sprite object in the 2d scene.</returns>
    public Sprite2dRuntime CreateSprite(string TexturePath, bool? Additive) =>
        this.CreateSprite(new Sprite2dCreateOptions { TexturePath = TexturePath, Additive = Additive });

    /// <summary>
    /// Create a sprite object in the 2d scene.
    /// </summary>
    /// <param name="TexturePath">The sprite texture path.</param>
    /// <param name="Additive">Whether the sprite composites additively.</param>
    /// <param name="FrameDelay">Optional animation frame delay in milliseconds.</param>
    /// <returns>Create a sprite object in the 2d scene.</returns>
    public Sprite2dRuntime CreateSprite(string TexturePath, bool? Additive, double? FrameDelay) =>
        this.CreateSprite(new Sprite2dCreateOptions { TexturePath = TexturePath, Additive = Additive, FrameDelay = FrameDelay });

    /// <summary>
    /// Create a sprite object in the 2d scene.
    /// </summary>
    /// <param name="TexturePath">The sprite texture path.</param>
    /// <param name="Additive">Whether the sprite composites additively.</param>
    /// <param name="FrameDelay">Optional animation frame delay in milliseconds.</param>
    /// <param name="Frames">Optional animation frame count.</param>
    /// <returns>Create a sprite object in the 2d scene.</returns>
    public Sprite2dRuntime CreateSprite(string TexturePath, bool? Additive, double? FrameDelay, int? Frames) =>
        this.CreateSprite(new Sprite2dCreateOptions { TexturePath = TexturePath, Additive = Additive, FrameDelay = FrameDelay, Frames = Frames });

    /// <summary>
    /// Create a sprite object in the 2d scene.
    /// </summary>
    /// <param name="TexturePath">The sprite texture path.</param>
    /// <param name="Additive">Whether the sprite composites additively.</param>
    /// <param name="FrameDelay">Optional animation frame delay in milliseconds.</param>
    /// <param name="Frames">Optional animation frame count.</param>
    /// <param name="LoopType">Optional animation loop mode.</param>
    /// <returns>Create a sprite object in the 2d scene.</returns>
    public Sprite2dRuntime CreateSprite(string TexturePath, bool? Additive, double? FrameDelay, int? Frames, Model.OsbLoopType? LoopType) =>
        this.CreateSprite(new Sprite2dCreateOptions { TexturePath = TexturePath, Additive = Additive, FrameDelay = FrameDelay, Frames = Frames, LoopType = LoopType });

    /// <summary>
    /// Create a sprite object in the 2d scene.
    /// </summary>
    /// <param name="TexturePath">The sprite texture path.</param>
    /// <param name="Additive">Whether the sprite composites additively.</param>
    /// <param name="FrameDelay">Optional animation frame delay in milliseconds.</param>
    /// <param name="Frames">Optional animation frame count.</param>
    /// <param name="LoopType">Optional animation loop mode.</param>
    /// <param name="Name">An optional sprite node name for generator lookups.</param>
    /// <returns>Create a sprite object in the 2d scene.</returns>
    public Sprite2dRuntime CreateSprite(string TexturePath, bool? Additive, double? FrameDelay, int? Frames, Model.OsbLoopType? LoopType, string Name) =>
        this.CreateSprite(new Sprite2dCreateOptions { TexturePath = TexturePath, Additive = Additive, FrameDelay = FrameDelay, Frames = Frames, LoopType = LoopType, Name = Name });

    /// <summary>
    /// Create a sprite object in the 2d scene.
    /// </summary>
    /// <param name="TexturePath">The sprite texture path.</param>
    /// <param name="Additive">Whether the sprite composites additively.</param>
    /// <param name="FrameDelay">Optional animation frame delay in milliseconds.</param>
    /// <param name="Frames">Optional animation frame count.</param>
    /// <param name="LoopType">Optional animation loop mode.</param>
    /// <param name="Name">An optional sprite node name for generator lookups.</param>
    /// <param name="Origin">The 2D anchor origin.</param>
    /// <returns>Create a sprite object in the 2d scene.</returns>
    public Sprite2dRuntime CreateSprite(string TexturePath, bool? Additive, double? FrameDelay, int? Frames, Model.OsbLoopType? LoopType, string Name, Model.OsbOrigin? Origin) =>
        this.CreateSprite(new Sprite2dCreateOptions { TexturePath = TexturePath, Additive = Additive, FrameDelay = FrameDelay, Frames = Frames, LoopType = LoopType, Name = Name, Origin = Origin });

    /// <summary>
    /// Create a sprite object in the 2d scene.
    /// </summary>
    /// <param name="options">Create a 2D sprite node value.</param>
    /// <returns>Create a sprite object in the 2d scene.</returns>
    public Sprite2dRuntime CreateSprite(Sprite2dCreateOptions options) => (Sprite2dRuntime)CreateValueClient("Sprite2d", (new Scene2dAPI(ClientSessions.Transport(ClientConfiguration), ClientSessions.Transport(ClientConfiguration), ClientConfiguration)).CreateSprite(new Model.Sprite2dCreateRequest(options.Additive, options.FrameDelay, options.Frames, options.LoopType, options.Name, options.Origin, options.TexturePath)));

    /// <summary>
    /// Create a triangle object in the 2d scene.
    /// </summary>
    /// <param name="TexturePath">The triangle texture path.</param>
    /// <returns>Create a triangle object in the 2d scene.</returns>
    public Triangle2dRuntime CreateTriangle(string TexturePath) =>
        this.CreateTriangle(new Triangle2dCreateOptions { TexturePath = TexturePath });

    /// <summary>
    /// Create a triangle object in the 2d scene.
    /// </summary>
    /// <param name="TexturePath">The triangle texture path.</param>
    /// <param name="BitmapSize">The texture size used for scale conversion.</param>
    /// <returns>Create a triangle object in the 2d scene.</returns>
    public Triangle2dRuntime CreateTriangle(string TexturePath, List<double> BitmapSize) =>
        this.CreateTriangle(new Triangle2dCreateOptions { TexturePath = TexturePath, BitmapSize = BitmapSize });

    /// <summary>
    /// Create a triangle object in the 2d scene.
    /// </summary>
    /// <param name="TexturePath">The triangle texture path.</param>
    /// <param name="BitmapSize">The texture size used for scale conversion.</param>
    /// <param name="Origin">The triangle anchor origin.</param>
    /// <returns>Create a triangle object in the 2d scene.</returns>
    public Triangle2dRuntime CreateTriangle(string TexturePath, List<double> BitmapSize, Model.OsbOrigin? Origin) =>
        this.CreateTriangle(new Triangle2dCreateOptions { TexturePath = TexturePath, BitmapSize = BitmapSize, Origin = Origin });

    /// <summary>
    /// Create a triangle object in the 2d scene.
    /// </summary>
    /// <param name="TexturePath">The triangle texture path.</param>
    /// <param name="BitmapSize">The texture size used for scale conversion.</param>
    /// <param name="Origin">The triangle anchor origin.</param>
    /// <param name="Name">An optional triangle node name for generator lookups.</param>
    /// <returns>Create a triangle object in the 2d scene.</returns>
    public Triangle2dRuntime CreateTriangle(string TexturePath, List<double> BitmapSize, Model.OsbOrigin? Origin, string Name) =>
        this.CreateTriangle(new Triangle2dCreateOptions { TexturePath = TexturePath, BitmapSize = BitmapSize, Origin = Origin, Name = Name });

    /// <summary>
    /// Create a triangle object in the 2d scene.
    /// </summary>
    /// <param name="options">Create a 2D triangle node with optional texture, origin and bitmap size.</param>
    /// <returns>Create a triangle object in the 2d scene.</returns>
    public Triangle2dRuntime CreateTriangle(Triangle2dCreateOptions options) => (Triangle2dRuntime)CreateValueClient("Triangle2d", (new Scene2dAPI(ClientSessions.Transport(ClientConfiguration), ClientSessions.Transport(ClientConfiguration), ClientConfiguration)).CreateTriangle(new Model.Triangle2dCreateRequest(options.BitmapSize, options.Name, options.Origin, options.TexturePath)));

    /// <summary>
    /// Find an animation node in the 2d scene by index or name.
    /// </summary>
    /// <returns>Find an animation node in the 2d scene by index or name.</returns>
    public Animation2dRuntime GetAnimation() =>
        this.GetAnimation(new RuntimeObjectLookupOptions {  });

    /// <summary>
    /// Find an animation node in the 2d scene by index or name.
    /// </summary>
    /// <param name="Index">The object index to look up.</param>
    /// <returns>Find an animation node in the 2d scene by index or name.</returns>
    public Animation2dRuntime GetAnimation(int? Index) =>
        this.GetAnimation(new RuntimeObjectLookupOptions { Index = Index });

    /// <summary>
    /// Find an animation node in the 2d scene by index or name.
    /// </summary>
    /// <param name="Index">The object index to look up.</param>
    /// <param name="Name">The object name to look up.</param>
    /// <returns>Find an animation node in the 2d scene by index or name.</returns>
    public Animation2dRuntime GetAnimation(int? Index, string Name) =>
        this.GetAnimation(new RuntimeObjectLookupOptions { Index = Index, Name = Name });

    /// <summary>
    /// Find an animation node in the 2d scene by index or name.
    /// </summary>
    /// <param name="options">A generic object lookup request against a scene or the generator runtime.</param>
    /// <returns>Find an animation node in the 2d scene by index or name.</returns>
    public Animation2dRuntime GetAnimation(RuntimeObjectLookupOptions options) => (Animation2dRuntime)CreateValueClient("Animation2d", (new Scene2dAPI(ClientSessions.Transport(ClientConfiguration), ClientSessions.Transport(ClientConfiguration), ClientConfiguration)).GetAnimation(new Model.RuntimeObjectLookupRequest(options.Index, options.Name, BindModel<Model.Scene2d>(this.RawValue), null)));

    /// <summary>
    /// Find a camera attached to the 2d scene by index or name.
    /// </summary>
    /// <returns>Find a camera attached to the 2d scene by index or name.</returns>
    public object GetCamera() =>
        this.GetCamera(new SceneCameraLookupOptions {  });

    /// <summary>
    /// Find a camera attached to the 2d scene by index or name.
    /// </summary>
    /// <param name="Index">The camera index to look up.</param>
    /// <returns>Find a camera attached to the 2d scene by index or name.</returns>
    public object GetCamera(int? Index) =>
        this.GetCamera(new SceneCameraLookupOptions { Index = Index });

    /// <summary>
    /// Find a camera attached to the 2d scene by index or name.
    /// </summary>
    /// <param name="Index">The camera index to look up.</param>
    /// <param name="Name">The camera name to look up.</param>
    /// <returns>Find a camera attached to the 2d scene by index or name.</returns>
    public object GetCamera(int? Index, string Name) =>
        this.GetCamera(new SceneCameraLookupOptions { Index = Index, Name = Name });

    /// <summary>
    /// Find a camera attached to the 2d scene by index or name.
    /// </summary>
    /// <param name="options">A scene camera lookup request.</param>
    /// <returns>Find a camera attached to the 2d scene by index or name.</returns>
    public object GetCamera(SceneCameraLookupOptions options) { var value = (new Scene2dAPI(ClientSessions.Transport(ClientConfiguration), ClientSessions.Transport(ClientConfiguration), ClientConfiguration)).GetCamera(new Model.SceneCameraLookupRequest(options.Index, options.Name, BindModel<Model.Scene2d>(this.RawValue), null)); return value.Camera2d is not null ? CreateValueClient("Camera2d", value.Camera2d) : CreateValueClient("Camera3d", (object)value.Camera3d ?? value); }

    /// <summary>
    /// Find a 2D camera attached to the 2d scene by index or name.
    /// </summary>
    /// <returns>Find a 2D camera attached to the 2d scene by index or name.</returns>
    public Camera2dRuntime GetCamera2d() =>
        this.GetCamera2d(new SceneCameraLookupOptions {  });

    /// <summary>
    /// Find a 2D camera attached to the 2d scene by index or name.
    /// </summary>
    /// <param name="Index">The camera index to look up.</param>
    /// <returns>Find a 2D camera attached to the 2d scene by index or name.</returns>
    public Camera2dRuntime GetCamera2d(int? Index) =>
        this.GetCamera2d(new SceneCameraLookupOptions { Index = Index });

    /// <summary>
    /// Find a 2D camera attached to the 2d scene by index or name.
    /// </summary>
    /// <param name="Index">The camera index to look up.</param>
    /// <param name="Name">The camera name to look up.</param>
    /// <returns>Find a 2D camera attached to the 2d scene by index or name.</returns>
    public Camera2dRuntime GetCamera2d(int? Index, string Name) =>
        this.GetCamera2d(new SceneCameraLookupOptions { Index = Index, Name = Name });

    /// <summary>
    /// Find a 2D camera attached to the 2d scene by index or name.
    /// </summary>
    /// <param name="options">A scene camera lookup request.</param>
    /// <returns>Find a 2D camera attached to the 2d scene by index or name.</returns>
    public Camera2dRuntime GetCamera2d(SceneCameraLookupOptions options) => (Camera2dRuntime)CreateValueClient("Camera2d", (new Scene2dAPI(ClientSessions.Transport(ClientConfiguration), ClientSessions.Transport(ClientConfiguration), ClientConfiguration)).GetCamera2d(new Model.SceneCameraLookupRequest(options.Index, options.Name, BindModel<Model.Scene2d>(this.RawValue), null)));

    /// <summary>
    /// Find a 3D camera attached to the 2d scene by index or name.
    /// </summary>
    /// <returns>Find a 3D camera attached to the 2d scene by index or name.</returns>
    public Camera3dRuntime GetCamera3d() =>
        this.GetCamera3d(new SceneCameraLookupOptions {  });

    /// <summary>
    /// Find a 3D camera attached to the 2d scene by index or name.
    /// </summary>
    /// <param name="Index">The camera index to look up.</param>
    /// <returns>Find a 3D camera attached to the 2d scene by index or name.</returns>
    public Camera3dRuntime GetCamera3d(int? Index) =>
        this.GetCamera3d(new SceneCameraLookupOptions { Index = Index });

    /// <summary>
    /// Find a 3D camera attached to the 2d scene by index or name.
    /// </summary>
    /// <param name="Index">The camera index to look up.</param>
    /// <param name="Name">The camera name to look up.</param>
    /// <returns>Find a 3D camera attached to the 2d scene by index or name.</returns>
    public Camera3dRuntime GetCamera3d(int? Index, string Name) =>
        this.GetCamera3d(new SceneCameraLookupOptions { Index = Index, Name = Name });

    /// <summary>
    /// Find a 3D camera attached to the 2d scene by index or name.
    /// </summary>
    /// <param name="options">A scene camera lookup request.</param>
    /// <returns>Find a 3D camera attached to the 2d scene by index or name.</returns>
    public Camera3dRuntime GetCamera3d(SceneCameraLookupOptions options) => (Camera3dRuntime)CreateValueClient("Camera3d", (new Scene2dAPI(ClientSessions.Transport(ClientConfiguration), ClientSessions.Transport(ClientConfiguration), ClientConfiguration)).GetCamera3d(new Model.SceneCameraLookupRequest(options.Index, options.Name, BindModel<Model.Scene2d>(this.RawValue), null)));

    /// <summary>
    /// Find a line node in the 2d scene by index or name.
    /// </summary>
    /// <returns>Find a line node in the 2d scene by index or name.</returns>
    public Line2dRuntime GetLine() =>
        this.GetLine(new RuntimeObjectLookupOptions {  });

    /// <summary>
    /// Find a line node in the 2d scene by index or name.
    /// </summary>
    /// <param name="Index">The object index to look up.</param>
    /// <returns>Find a line node in the 2d scene by index or name.</returns>
    public Line2dRuntime GetLine(int? Index) =>
        this.GetLine(new RuntimeObjectLookupOptions { Index = Index });

    /// <summary>
    /// Find a line node in the 2d scene by index or name.
    /// </summary>
    /// <param name="Index">The object index to look up.</param>
    /// <param name="Name">The object name to look up.</param>
    /// <returns>Find a line node in the 2d scene by index or name.</returns>
    public Line2dRuntime GetLine(int? Index, string Name) =>
        this.GetLine(new RuntimeObjectLookupOptions { Index = Index, Name = Name });

    /// <summary>
    /// Find a line node in the 2d scene by index or name.
    /// </summary>
    /// <param name="options">A generic object lookup request against a scene or the generator runtime.</param>
    /// <returns>Find a line node in the 2d scene by index or name.</returns>
    public Line2dRuntime GetLine(RuntimeObjectLookupOptions options) => (Line2dRuntime)CreateValueClient("Line2d", (new Scene2dAPI(ClientSessions.Transport(ClientConfiguration), ClientSessions.Transport(ClientConfiguration), ClientConfiguration)).GetLine(new Model.RuntimeObjectLookupRequest(options.Index, options.Name, BindModel<Model.Scene2d>(this.RawValue), null)));

    /// <summary>
    /// Find a mesh node in the 2d scene by index or name.
    /// </summary>
    /// <returns>Find a mesh node in the 2d scene by index or name.</returns>
    public Mesh2dRuntime GetMesh() =>
        this.GetMesh(new RuntimeObjectLookupOptions {  });

    /// <summary>
    /// Find a mesh node in the 2d scene by index or name.
    /// </summary>
    /// <param name="Index">The object index to look up.</param>
    /// <returns>Find a mesh node in the 2d scene by index or name.</returns>
    public Mesh2dRuntime GetMesh(int? Index) =>
        this.GetMesh(new RuntimeObjectLookupOptions { Index = Index });

    /// <summary>
    /// Find a mesh node in the 2d scene by index or name.
    /// </summary>
    /// <param name="Index">The object index to look up.</param>
    /// <param name="Name">The object name to look up.</param>
    /// <returns>Find a mesh node in the 2d scene by index or name.</returns>
    public Mesh2dRuntime GetMesh(int? Index, string Name) =>
        this.GetMesh(new RuntimeObjectLookupOptions { Index = Index, Name = Name });

    /// <summary>
    /// Find a mesh node in the 2d scene by index or name.
    /// </summary>
    /// <param name="options">A generic object lookup request against a scene or the generator runtime.</param>
    /// <returns>Find a mesh node in the 2d scene by index or name.</returns>
    public Mesh2dRuntime GetMesh(RuntimeObjectLookupOptions options) => (Mesh2dRuntime)CreateValueClient("Mesh2d", (new Scene2dAPI(ClientSessions.Transport(ClientConfiguration), ClientSessions.Transport(ClientConfiguration), ClientConfiguration)).GetMesh(new Model.RuntimeObjectLookupRequest(options.Index, options.Name, BindModel<Model.Scene2d>(this.RawValue), null)));

    /// <summary>
    /// Find a node in the 2d scene by index or name.
    /// </summary>
    /// <returns>Find a node in the 2d scene by index or name.</returns>
    public Node2dRuntime GetNode() =>
        this.GetNode(new RuntimeObjectLookupOptions {  });

    /// <summary>
    /// Find a node in the 2d scene by index or name.
    /// </summary>
    /// <param name="Index">The object index to look up.</param>
    /// <returns>Find a node in the 2d scene by index or name.</returns>
    public Node2dRuntime GetNode(int? Index) =>
        this.GetNode(new RuntimeObjectLookupOptions { Index = Index });

    /// <summary>
    /// Find a node in the 2d scene by index or name.
    /// </summary>
    /// <param name="Index">The object index to look up.</param>
    /// <param name="Name">The object name to look up.</param>
    /// <returns>Find a node in the 2d scene by index or name.</returns>
    public Node2dRuntime GetNode(int? Index, string Name) =>
        this.GetNode(new RuntimeObjectLookupOptions { Index = Index, Name = Name });

    /// <summary>
    /// Find a node in the 2d scene by index or name.
    /// </summary>
    /// <param name="options">A generic object lookup request against a scene or the generator runtime.</param>
    /// <returns>Find a node in the 2d scene by index or name.</returns>
    public Node2dRuntime GetNode(RuntimeObjectLookupOptions options) => (Node2dRuntime)CreateValueClient("Node2d", (new Scene2dAPI(ClientSessions.Transport(ClientConfiguration), ClientSessions.Transport(ClientConfiguration), ClientConfiguration)).GetNode(new Model.RuntimeObjectLookupRequest(options.Index, options.Name, BindModel<Model.Scene2d>(this.RawValue), null)));

    /// <summary>
    /// Find a sprite node in the 2d scene by index or name.
    /// </summary>
    /// <returns>Find a sprite node in the 2d scene by index or name.</returns>
    public Sprite2dRuntime GetSprite() =>
        this.GetSprite(new RuntimeObjectLookupOptions {  });

    /// <summary>
    /// Find a sprite node in the 2d scene by index or name.
    /// </summary>
    /// <param name="Index">The object index to look up.</param>
    /// <returns>Find a sprite node in the 2d scene by index or name.</returns>
    public Sprite2dRuntime GetSprite(int? Index) =>
        this.GetSprite(new RuntimeObjectLookupOptions { Index = Index });

    /// <summary>
    /// Find a sprite node in the 2d scene by index or name.
    /// </summary>
    /// <param name="Index">The object index to look up.</param>
    /// <param name="Name">The object name to look up.</param>
    /// <returns>Find a sprite node in the 2d scene by index or name.</returns>
    public Sprite2dRuntime GetSprite(int? Index, string Name) =>
        this.GetSprite(new RuntimeObjectLookupOptions { Index = Index, Name = Name });

    /// <summary>
    /// Find a sprite node in the 2d scene by index or name.
    /// </summary>
    /// <param name="options">A generic object lookup request against a scene or the generator runtime.</param>
    /// <returns>Find a sprite node in the 2d scene by index or name.</returns>
    public Sprite2dRuntime GetSprite(RuntimeObjectLookupOptions options) => (Sprite2dRuntime)CreateValueClient("Sprite2d", (new Scene2dAPI(ClientSessions.Transport(ClientConfiguration), ClientSessions.Transport(ClientConfiguration), ClientConfiguration)).GetSprite(new Model.RuntimeObjectLookupRequest(options.Index, options.Name, BindModel<Model.Scene2d>(this.RawValue), null)));

    /// <summary>
    /// Find a triangle node in the 2d scene by index or name.
    /// </summary>
    /// <returns>Find a triangle node in the 2d scene by index or name.</returns>
    public Triangle2dRuntime GetTriangle() =>
        this.GetTriangle(new RuntimeObjectLookupOptions {  });

    /// <summary>
    /// Find a triangle node in the 2d scene by index or name.
    /// </summary>
    /// <param name="Index">The object index to look up.</param>
    /// <returns>Find a triangle node in the 2d scene by index or name.</returns>
    public Triangle2dRuntime GetTriangle(int? Index) =>
        this.GetTriangle(new RuntimeObjectLookupOptions { Index = Index });

    /// <summary>
    /// Find a triangle node in the 2d scene by index or name.
    /// </summary>
    /// <param name="Index">The object index to look up.</param>
    /// <param name="Name">The object name to look up.</param>
    /// <returns>Find a triangle node in the 2d scene by index or name.</returns>
    public Triangle2dRuntime GetTriangle(int? Index, string Name) =>
        this.GetTriangle(new RuntimeObjectLookupOptions { Index = Index, Name = Name });

    /// <summary>
    /// Find a triangle node in the 2d scene by index or name.
    /// </summary>
    /// <param name="options">A generic object lookup request against a scene or the generator runtime.</param>
    /// <returns>Find a triangle node in the 2d scene by index or name.</returns>
    public Triangle2dRuntime GetTriangle(RuntimeObjectLookupOptions options) => (Triangle2dRuntime)CreateValueClient("Triangle2d", (new Scene2dAPI(ClientSessions.Transport(ClientConfiguration), ClientSessions.Transport(ClientConfiguration), ClientConfiguration)).GetTriangle(new Model.RuntimeObjectLookupRequest(options.Index, options.Name, BindModel<Model.Scene2d>(this.RawValue), null)));

    /// <summary>
    /// Return the 2d scene's identity, root, timeline and bake information.
    /// </summary>
    /// <returns>Return the 2d scene's identity, root, timeline and bake information.</returns>
    public Model.Scene2dInfo Info() => (new Scene2dAPI(ClientSessions.Transport(ClientConfiguration), ClientSessions.Transport(ClientConfiguration), ClientConfiguration)).Info(new Model.Scene2dRequest(BindModel<Model.Scene2d>(this.RawValue)));

    /// <summary>
    /// Sample the 2d scene's opacity at a time.
    /// </summary>
    /// <param name="Time">The sample time in milliseconds.</param>
    /// <returns>Sample the 2d scene's opacity at a time.</returns>
    public double OpacityAt(double Time) =>
        this.OpacityAt(new Scene2dStateOptions { Time = Time });

    /// <summary>
    /// Sample the 2d scene's opacity at a time.
    /// </summary>
    /// <param name="options">A 2D scene sampling request.</param>
    /// <returns>Sample the 2d scene's opacity at a time.</returns>
    public double OpacityAt(Scene2dStateOptions options) => (new Scene2dAPI(ClientSessions.Transport(ClientConfiguration), ClientSessions.Transport(ClientConfiguration), ClientConfiguration)).OpacityAt(new Model.Scene2dStateRequest(BindModel<Model.Scene2d>(this.RawValue), options.Time)).Value;

    /// <summary>
    /// Sample the 2d scene's position at a time.
    /// </summary>
    /// <param name="Time">The sample time in milliseconds.</param>
    /// <returns>Sample the 2d scene's position at a time.</returns>
    public Model.Vector2 PositionAt(double Time) =>
        this.PositionAt(new Scene2dStateOptions { Time = Time });

    /// <summary>
    /// Sample the 2d scene's position at a time.
    /// </summary>
    /// <param name="options">A 2D scene sampling request.</param>
    /// <returns>Sample the 2d scene's position at a time.</returns>
    public Model.Vector2 PositionAt(Scene2dStateOptions options) => (new Scene2dAPI(ClientSessions.Transport(ClientConfiguration), ClientSessions.Transport(ClientConfiguration), ClientConfiguration)).PositionAt(new Model.Scene2dStateRequest(BindModel<Model.Scene2d>(this.RawValue), options.Time)).Value;

    /// <summary>
    /// Sample the 2d scene's rotation at a time.
    /// </summary>
    /// <param name="Time">The sample time in milliseconds.</param>
    /// <returns>Sample the 2d scene's rotation at a time.</returns>
    public double RotationAt(double Time) =>
        this.RotationAt(new Scene2dStateOptions { Time = Time });

    /// <summary>
    /// Sample the 2d scene's rotation at a time.
    /// </summary>
    /// <param name="options">A 2D scene sampling request.</param>
    /// <returns>Sample the 2d scene's rotation at a time.</returns>
    public double RotationAt(Scene2dStateOptions options) => (new Scene2dAPI(ClientSessions.Transport(ClientConfiguration), ClientSessions.Transport(ClientConfiguration), ClientConfiguration)).RotationAt(new Model.Scene2dStateRequest(BindModel<Model.Scene2d>(this.RawValue), options.Time)).Value;

    /// <summary>
    /// Sample the 2d scene's scale at a time.
    /// </summary>
    /// <param name="Time">The sample time in milliseconds.</param>
    /// <returns>Sample the 2d scene's scale at a time.</returns>
    public Model.Vector2 ScaleAt(double Time) =>
        this.ScaleAt(new Scene2dStateOptions { Time = Time });

    /// <summary>
    /// Sample the 2d scene's scale at a time.
    /// </summary>
    /// <param name="options">A 2D scene sampling request.</param>
    /// <returns>Sample the 2d scene's scale at a time.</returns>
    public Model.Vector2 ScaleAt(Scene2dStateOptions options) => (new Scene2dAPI(ClientSessions.Transport(ClientConfiguration), ClientSessions.Transport(ClientConfiguration), ClientConfiguration)).ScaleAt(new Model.Scene2dStateRequest(BindModel<Model.Scene2d>(this.RawValue), options.Time)).Value;

    /// <summary>
    /// Update the 2d scene's initial state and return its information.
    /// </summary>
    /// <returns>Update the 2d scene's initial state and return its information.</returns>
    public new Model.Scene2dInfo SetInitialState() =>
        this.SetInitialState(new Object2dConfigureOptions {  });

    /// <summary>
    /// Update the 2d scene's initial state and return its information.
    /// </summary>
    /// <param name="Additive">Whether the sprite starts additive.</param>
    /// <returns>Update the 2d scene's initial state and return its information.</returns>
    public new Model.Scene2dInfo SetInitialState(bool? Additive) =>
        this.SetInitialState(new Object2dConfigureOptions { Additive = Additive });

    /// <summary>
    /// Update the 2d scene's initial state and return its information.
    /// </summary>
    /// <param name="Additive">Whether the sprite starts additive.</param>
    /// <param name="Anchor">The initial anchor offset.</param>
    /// <returns>Update the 2d scene's initial state and return its information.</returns>
    public new Model.Scene2dInfo SetInitialState(bool? Additive, Model.Vector2 Anchor) =>
        this.SetInitialState(new Object2dConfigureOptions { Additive = Additive, Anchor = Anchor });

    /// <summary>
    /// Update the 2d scene's initial state and return its information.
    /// </summary>
    /// <param name="Additive">Whether the sprite starts additive.</param>
    /// <param name="Anchor">The initial anchor offset.</param>
    /// <param name="BitmapSize">The texture size used for scale conversion.</param>
    /// <returns>Update the 2d scene's initial state and return its information.</returns>
    public new Model.Scene2dInfo SetInitialState(bool? Additive, Model.Vector2 Anchor, List<double> BitmapSize) =>
        this.SetInitialState(new Object2dConfigureOptions { Additive = Additive, Anchor = Anchor, BitmapSize = BitmapSize });

    /// <summary>
    /// Update the 2d scene's initial state and return its information.
    /// </summary>
    /// <param name="Additive">Whether the sprite starts additive.</param>
    /// <param name="Anchor">The initial anchor offset.</param>
    /// <param name="BitmapSize">The texture size used for scale conversion.</param>
    /// <param name="Color">The initial tint color.</param>
    /// <returns>Update the 2d scene's initial state and return its information.</returns>
    public new Model.Scene2dInfo SetInitialState(bool? Additive, Model.Vector2 Anchor, List<double> BitmapSize, Model.Color4 Color) =>
        this.SetInitialState(new Object2dConfigureOptions { Additive = Additive, Anchor = Anchor, BitmapSize = BitmapSize, Color = Color });

    /// <summary>
    /// Update the 2d scene's initial state and return its information.
    /// </summary>
    /// <param name="Additive">Whether the sprite starts additive.</param>
    /// <param name="Anchor">The initial anchor offset.</param>
    /// <param name="BitmapSize">The texture size used for scale conversion.</param>
    /// <param name="Color">The initial tint color.</param>
    /// <param name="CommandSplitThreshold">The command split threshold for `.osb` export.</param>
    /// <returns>Update the 2d scene's initial state and return its information.</returns>
    public new Model.Scene2dInfo SetInitialState(bool? Additive, Model.Vector2 Anchor, List<double> BitmapSize, Model.Color4 Color, double? CommandSplitThreshold) =>
        this.SetInitialState(new Object2dConfigureOptions { Additive = Additive, Anchor = Anchor, BitmapSize = BitmapSize, Color = Color, CommandSplitThreshold = CommandSplitThreshold });

    /// <summary>
    /// Update the 2d scene's initial state and return its information.
    /// </summary>
    /// <param name="Additive">Whether the sprite starts additive.</param>
    /// <param name="Anchor">The initial anchor offset.</param>
    /// <param name="BitmapSize">The texture size used for scale conversion.</param>
    /// <param name="Color">The initial tint color.</param>
    /// <param name="CommandSplitThreshold">The command split threshold for `.osb` export.</param>
    /// <param name="DofDisabled">Whether depth-of-field processing is disabled.</param>
    /// <returns>Update the 2d scene's initial state and return its information.</returns>
    public new Model.Scene2dInfo SetInitialState(bool? Additive, Model.Vector2 Anchor, List<double> BitmapSize, Model.Color4 Color, double? CommandSplitThreshold, bool? DofDisabled) =>
        this.SetInitialState(new Object2dConfigureOptions { Additive = Additive, Anchor = Anchor, BitmapSize = BitmapSize, Color = Color, CommandSplitThreshold = CommandSplitThreshold, DofDisabled = DofDisabled });

    /// <summary>
    /// Update the 2d scene's initial state and return its information.
    /// </summary>
    /// <param name="Additive">Whether the sprite starts additive.</param>
    /// <param name="Anchor">The initial anchor offset.</param>
    /// <param name="BitmapSize">The texture size used for scale conversion.</param>
    /// <param name="Color">The initial tint color.</param>
    /// <param name="CommandSplitThreshold">The command split threshold for `.osb` export.</param>
    /// <param name="DofDisabled">Whether depth-of-field processing is disabled.</param>
    /// <param name="DofLevel">The active depth-of-field level.</param>
    /// <returns>Update the 2d scene's initial state and return its information.</returns>
    public new Model.Scene2dInfo SetInitialState(bool? Additive, Model.Vector2 Anchor, List<double> BitmapSize, Model.Color4 Color, double? CommandSplitThreshold, bool? DofDisabled, int? DofLevel) =>
        this.SetInitialState(new Object2dConfigureOptions { Additive = Additive, Anchor = Anchor, BitmapSize = BitmapSize, Color = Color, CommandSplitThreshold = CommandSplitThreshold, DofDisabled = DofDisabled, DofLevel = DofLevel });

    /// <summary>
    /// Update the 2d scene's initial state and return its information.
    /// </summary>
    /// <param name="Additive">Whether the sprite starts additive.</param>
    /// <param name="Anchor">The initial anchor offset.</param>
    /// <param name="BitmapSize">The texture size used for scale conversion.</param>
    /// <param name="Color">The initial tint color.</param>
    /// <param name="CommandSplitThreshold">The command split threshold for `.osb` export.</param>
    /// <param name="DofDisabled">Whether depth-of-field processing is disabled.</param>
    /// <param name="DofLevel">The active depth-of-field level.</param>
    /// <param name="End">The line end channel.</param>
    /// <returns>Update the 2d scene's initial state and return its information.</returns>
    public new Model.Scene2dInfo SetInitialState(bool? Additive, Model.Vector2 Anchor, List<double> BitmapSize, Model.Color4 Color, double? CommandSplitThreshold, bool? DofDisabled, int? DofLevel, Model.Channel2d End) =>
        this.SetInitialState(new Object2dConfigureOptions { Additive = Additive, Anchor = Anchor, BitmapSize = BitmapSize, Color = Color, CommandSplitThreshold = CommandSplitThreshold, DofDisabled = DofDisabled, DofLevel = DofLevel, End = End });

    /// <summary>
    /// Update the 2d scene's initial state and return its information.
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
    /// <returns>Update the 2d scene's initial state and return its information.</returns>
    public new Model.Scene2dInfo SetInitialState(bool? Additive, Model.Vector2 Anchor, List<double> BitmapSize, Model.Color4 Color, double? CommandSplitThreshold, bool? DofDisabled, int? DofLevel, Model.Channel2d End, bool? Exclude) =>
        this.SetInitialState(new Object2dConfigureOptions { Additive = Additive, Anchor = Anchor, BitmapSize = BitmapSize, Color = Color, CommandSplitThreshold = CommandSplitThreshold, DofDisabled = DofDisabled, DofLevel = DofLevel, End = End, Exclude = Exclude });

    /// <summary>
    /// Update the 2d scene's initial state and return its information.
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
    /// <returns>Update the 2d scene's initial state and return its information.</returns>
    public new Model.Scene2dInfo SetInitialState(bool? Additive, Model.Vector2 Anchor, List<double> BitmapSize, Model.Color4 Color, double? CommandSplitThreshold, bool? DofDisabled, int? DofLevel, Model.Channel2d End, bool? Exclude, List<Model.MeshFace> Faces) =>
        this.SetInitialState(new Object2dConfigureOptions { Additive = Additive, Anchor = Anchor, BitmapSize = BitmapSize, Color = Color, CommandSplitThreshold = CommandSplitThreshold, DofDisabled = DofDisabled, DofLevel = DofLevel, End = End, Exclude = Exclude, Faces = Faces });

    /// <summary>
    /// Update the 2d scene's initial state and return its information.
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
    /// <returns>Update the 2d scene's initial state and return its information.</returns>
    public new Model.Scene2dInfo SetInitialState(bool? Additive, Model.Vector2 Anchor, List<double> BitmapSize, Model.Color4 Color, double? CommandSplitThreshold, bool? DofDisabled, int? DofLevel, Model.Channel2d End, bool? Exclude, List<Model.MeshFace> Faces, bool? FlipH) =>
        this.SetInitialState(new Object2dConfigureOptions { Additive = Additive, Anchor = Anchor, BitmapSize = BitmapSize, Color = Color, CommandSplitThreshold = CommandSplitThreshold, DofDisabled = DofDisabled, DofLevel = DofLevel, End = End, Exclude = Exclude, Faces = Faces, FlipH = FlipH });

    /// <summary>
    /// Update the 2d scene's initial state and return its information.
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
    /// <returns>Update the 2d scene's initial state and return its information.</returns>
    public new Model.Scene2dInfo SetInitialState(bool? Additive, Model.Vector2 Anchor, List<double> BitmapSize, Model.Color4 Color, double? CommandSplitThreshold, bool? DofDisabled, int? DofLevel, Model.Channel2d End, bool? Exclude, List<Model.MeshFace> Faces, bool? FlipH, bool? FlipV) =>
        this.SetInitialState(new Object2dConfigureOptions { Additive = Additive, Anchor = Anchor, BitmapSize = BitmapSize, Color = Color, CommandSplitThreshold = CommandSplitThreshold, DofDisabled = DofDisabled, DofLevel = DofLevel, End = End, Exclude = Exclude, Faces = Faces, FlipH = FlipH, FlipV = FlipV });

    /// <summary>
    /// Update the 2d scene's initial state and return its information.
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
    /// <returns>Update the 2d scene's initial state and return its information.</returns>
    public new Model.Scene2dInfo SetInitialState(bool? Additive, Model.Vector2 Anchor, List<double> BitmapSize, Model.Color4 Color, double? CommandSplitThreshold, bool? DofDisabled, int? DofLevel, Model.Channel2d End, bool? Exclude, List<Model.MeshFace> Faces, bool? FlipH, bool? FlipV, Model.OsbLayer? Layer) =>
        this.SetInitialState(new Object2dConfigureOptions { Additive = Additive, Anchor = Anchor, BitmapSize = BitmapSize, Color = Color, CommandSplitThreshold = CommandSplitThreshold, DofDisabled = DofDisabled, DofLevel = DofLevel, End = End, Exclude = Exclude, Faces = Faces, FlipH = FlipH, FlipV = FlipV, Layer = Layer });

    /// <summary>
    /// Update the 2d scene's initial state and return its information.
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
    /// <returns>Update the 2d scene's initial state and return its information.</returns>
    public new Model.Scene2dInfo SetInitialState(bool? Additive, Model.Vector2 Anchor, List<double> BitmapSize, Model.Color4 Color, double? CommandSplitThreshold, bool? DofDisabled, int? DofLevel, Model.Channel2d End, bool? Exclude, List<Model.MeshFace> Faces, bool? FlipH, bool? FlipV, Model.OsbLayer? Layer, bool? LodDisabled) =>
        this.SetInitialState(new Object2dConfigureOptions { Additive = Additive, Anchor = Anchor, BitmapSize = BitmapSize, Color = Color, CommandSplitThreshold = CommandSplitThreshold, DofDisabled = DofDisabled, DofLevel = DofLevel, End = End, Exclude = Exclude, Faces = Faces, FlipH = FlipH, FlipV = FlipV, Layer = Layer, LodDisabled = LodDisabled });

    /// <summary>
    /// Update the 2d scene's initial state and return its information.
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
    /// <returns>Update the 2d scene's initial state and return its information.</returns>
    public new Model.Scene2dInfo SetInitialState(bool? Additive, Model.Vector2 Anchor, List<double> BitmapSize, Model.Color4 Color, double? CommandSplitThreshold, bool? DofDisabled, int? DofLevel, Model.Channel2d End, bool? Exclude, List<Model.MeshFace> Faces, bool? FlipH, bool? FlipV, Model.OsbLayer? Layer, bool? LodDisabled, int? LodLevel) =>
        this.SetInitialState(new Object2dConfigureOptions { Additive = Additive, Anchor = Anchor, BitmapSize = BitmapSize, Color = Color, CommandSplitThreshold = CommandSplitThreshold, DofDisabled = DofDisabled, DofLevel = DofLevel, End = End, Exclude = Exclude, Faces = Faces, FlipH = FlipH, FlipV = FlipV, Layer = Layer, LodDisabled = LodDisabled, LodLevel = LodLevel });

    /// <summary>
    /// Update the 2d scene's initial state and return its information.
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
    /// <returns>Update the 2d scene's initial state and return its information.</returns>
    public new Model.Scene2dInfo SetInitialState(bool? Additive, Model.Vector2 Anchor, List<double> BitmapSize, Model.Color4 Color, double? CommandSplitThreshold, bool? DofDisabled, int? DofLevel, Model.Channel2d End, bool? Exclude, List<Model.MeshFace> Faces, bool? FlipH, bool? FlipV, Model.OsbLayer? Layer, bool? LodDisabled, int? LodLevel, Dictionary<string, string> Materials) =>
        this.SetInitialState(new Object2dConfigureOptions { Additive = Additive, Anchor = Anchor, BitmapSize = BitmapSize, Color = Color, CommandSplitThreshold = CommandSplitThreshold, DofDisabled = DofDisabled, DofLevel = DofLevel, End = End, Exclude = Exclude, Faces = Faces, FlipH = FlipH, FlipV = FlipV, Layer = Layer, LodDisabled = LodDisabled, LodLevel = LodLevel, Materials = Materials });

    /// <summary>
    /// Update the 2d scene's initial state and return its information.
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
    /// <returns>Update the 2d scene's initial state and return its information.</returns>
    public new Model.Scene2dInfo SetInitialState(bool? Additive, Model.Vector2 Anchor, List<double> BitmapSize, Model.Color4 Color, double? CommandSplitThreshold, bool? DofDisabled, int? DofLevel, Model.Channel2d End, bool? Exclude, List<Model.MeshFace> Faces, bool? FlipH, bool? FlipV, Model.OsbLayer? Layer, bool? LodDisabled, int? LodLevel, Dictionary<string, string> Materials, string Name) =>
        this.SetInitialState(new Object2dConfigureOptions { Additive = Additive, Anchor = Anchor, BitmapSize = BitmapSize, Color = Color, CommandSplitThreshold = CommandSplitThreshold, DofDisabled = DofDisabled, DofLevel = DofLevel, End = End, Exclude = Exclude, Faces = Faces, FlipH = FlipH, FlipV = FlipV, Layer = Layer, LodDisabled = LodDisabled, LodLevel = LodLevel, Materials = Materials, Name = Name });

    /// <summary>
    /// Update the 2d scene's initial state and return its information.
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
    /// <returns>Update the 2d scene's initial state and return its information.</returns>
    public new Model.Scene2dInfo SetInitialState(bool? Additive, Model.Vector2 Anchor, List<double> BitmapSize, Model.Color4 Color, double? CommandSplitThreshold, bool? DofDisabled, int? DofLevel, Model.Channel2d End, bool? Exclude, List<Model.MeshFace> Faces, bool? FlipH, bool? FlipV, Model.OsbLayer? Layer, bool? LodDisabled, int? LodLevel, Dictionary<string, string> Materials, string Name, double? Opacity) =>
        this.SetInitialState(new Object2dConfigureOptions { Additive = Additive, Anchor = Anchor, BitmapSize = BitmapSize, Color = Color, CommandSplitThreshold = CommandSplitThreshold, DofDisabled = DofDisabled, DofLevel = DofLevel, End = End, Exclude = Exclude, Faces = Faces, FlipH = FlipH, FlipV = FlipV, Layer = Layer, LodDisabled = LodDisabled, LodLevel = LodLevel, Materials = Materials, Name = Name, Opacity = Opacity });

    /// <summary>
    /// Update the 2d scene's initial state and return its information.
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
    /// <returns>Update the 2d scene's initial state and return its information.</returns>
    public new Model.Scene2dInfo SetInitialState(bool? Additive, Model.Vector2 Anchor, List<double> BitmapSize, Model.Color4 Color, double? CommandSplitThreshold, bool? DofDisabled, int? DofLevel, Model.Channel2d End, bool? Exclude, List<Model.MeshFace> Faces, bool? FlipH, bool? FlipV, Model.OsbLayer? Layer, bool? LodDisabled, int? LodLevel, Dictionary<string, string> Materials, string Name, double? Opacity, Model.OsbOrigin? Origin) =>
        this.SetInitialState(new Object2dConfigureOptions { Additive = Additive, Anchor = Anchor, BitmapSize = BitmapSize, Color = Color, CommandSplitThreshold = CommandSplitThreshold, DofDisabled = DofDisabled, DofLevel = DofLevel, End = End, Exclude = Exclude, Faces = Faces, FlipH = FlipH, FlipV = FlipV, Layer = Layer, LodDisabled = LodDisabled, LodLevel = LodLevel, Materials = Materials, Name = Name, Opacity = Opacity, Origin = Origin });

    /// <summary>
    /// Update the 2d scene's initial state and return its information.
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
    /// <returns>Update the 2d scene's initial state and return its information.</returns>
    public new Model.Scene2dInfo SetInitialState(bool? Additive, Model.Vector2 Anchor, List<double> BitmapSize, Model.Color4 Color, double? CommandSplitThreshold, bool? DofDisabled, int? DofLevel, Model.Channel2d End, bool? Exclude, List<Model.MeshFace> Faces, bool? FlipH, bool? FlipV, Model.OsbLayer? Layer, bool? LodDisabled, int? LodLevel, Dictionary<string, string> Materials, string Name, double? Opacity, Model.OsbOrigin? Origin, List<Model.Channel2d> Points) =>
        this.SetInitialState(new Object2dConfigureOptions { Additive = Additive, Anchor = Anchor, BitmapSize = BitmapSize, Color = Color, CommandSplitThreshold = CommandSplitThreshold, DofDisabled = DofDisabled, DofLevel = DofLevel, End = End, Exclude = Exclude, Faces = Faces, FlipH = FlipH, FlipV = FlipV, Layer = Layer, LodDisabled = LodDisabled, LodLevel = LodLevel, Materials = Materials, Name = Name, Opacity = Opacity, Origin = Origin, Points = Points });

    /// <summary>
    /// Update the 2d scene's initial state and return its information.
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
    /// <returns>Update the 2d scene's initial state and return its information.</returns>
    public new Model.Scene2dInfo SetInitialState(bool? Additive, Model.Vector2 Anchor, List<double> BitmapSize, Model.Color4 Color, double? CommandSplitThreshold, bool? DofDisabled, int? DofLevel, Model.Channel2d End, bool? Exclude, List<Model.MeshFace> Faces, bool? FlipH, bool? FlipV, Model.OsbLayer? Layer, bool? LodDisabled, int? LodLevel, Dictionary<string, string> Materials, string Name, double? Opacity, Model.OsbOrigin? Origin, List<Model.Channel2d> Points, Model.Vector2 Position) =>
        this.SetInitialState(new Object2dConfigureOptions { Additive = Additive, Anchor = Anchor, BitmapSize = BitmapSize, Color = Color, CommandSplitThreshold = CommandSplitThreshold, DofDisabled = DofDisabled, DofLevel = DofLevel, End = End, Exclude = Exclude, Faces = Faces, FlipH = FlipH, FlipV = FlipV, Layer = Layer, LodDisabled = LodDisabled, LodLevel = LodLevel, Materials = Materials, Name = Name, Opacity = Opacity, Origin = Origin, Points = Points, Position = Position });

    /// <summary>
    /// Update the 2d scene's initial state and return its information.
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
    /// <returns>Update the 2d scene's initial state and return its information.</returns>
    public new Model.Scene2dInfo SetInitialState(bool? Additive, Model.Vector2 Anchor, List<double> BitmapSize, Model.Color4 Color, double? CommandSplitThreshold, bool? DofDisabled, int? DofLevel, Model.Channel2d End, bool? Exclude, List<Model.MeshFace> Faces, bool? FlipH, bool? FlipV, Model.OsbLayer? Layer, bool? LodDisabled, int? LodLevel, Dictionary<string, string> Materials, string Name, double? Opacity, Model.OsbOrigin? Origin, List<Model.Channel2d> Points, Model.Vector2 Position, double? Rotation) =>
        this.SetInitialState(new Object2dConfigureOptions { Additive = Additive, Anchor = Anchor, BitmapSize = BitmapSize, Color = Color, CommandSplitThreshold = CommandSplitThreshold, DofDisabled = DofDisabled, DofLevel = DofLevel, End = End, Exclude = Exclude, Faces = Faces, FlipH = FlipH, FlipV = FlipV, Layer = Layer, LodDisabled = LodDisabled, LodLevel = LodLevel, Materials = Materials, Name = Name, Opacity = Opacity, Origin = Origin, Points = Points, Position = Position, Rotation = Rotation });

    /// <summary>
    /// Update the 2d scene's initial state and return its information.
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
    /// <returns>Update the 2d scene's initial state and return its information.</returns>
    public new Model.Scene2dInfo SetInitialState(bool? Additive, Model.Vector2 Anchor, List<double> BitmapSize, Model.Color4 Color, double? CommandSplitThreshold, bool? DofDisabled, int? DofLevel, Model.Channel2d End, bool? Exclude, List<Model.MeshFace> Faces, bool? FlipH, bool? FlipV, Model.OsbLayer? Layer, bool? LodDisabled, int? LodLevel, Dictionary<string, string> Materials, string Name, double? Opacity, Model.OsbOrigin? Origin, List<Model.Channel2d> Points, Model.Vector2 Position, double? Rotation, Model.Vector2 Scale) =>
        this.SetInitialState(new Object2dConfigureOptions { Additive = Additive, Anchor = Anchor, BitmapSize = BitmapSize, Color = Color, CommandSplitThreshold = CommandSplitThreshold, DofDisabled = DofDisabled, DofLevel = DofLevel, End = End, Exclude = Exclude, Faces = Faces, FlipH = FlipH, FlipV = FlipV, Layer = Layer, LodDisabled = LodDisabled, LodLevel = LodLevel, Materials = Materials, Name = Name, Opacity = Opacity, Origin = Origin, Points = Points, Position = Position, Rotation = Rotation, Scale = Scale });

    /// <summary>
    /// Update the 2d scene's initial state and return its information.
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
    /// <returns>Update the 2d scene's initial state and return its information.</returns>
    public new Model.Scene2dInfo SetInitialState(bool? Additive, Model.Vector2 Anchor, List<double> BitmapSize, Model.Color4 Color, double? CommandSplitThreshold, bool? DofDisabled, int? DofLevel, Model.Channel2d End, bool? Exclude, List<Model.MeshFace> Faces, bool? FlipH, bool? FlipV, Model.OsbLayer? Layer, bool? LodDisabled, int? LodLevel, Dictionary<string, string> Materials, string Name, double? Opacity, Model.OsbOrigin? Origin, List<Model.Channel2d> Points, Model.Vector2 Position, double? Rotation, Model.Vector2 Scale, Model.Channel2d Start) =>
        this.SetInitialState(new Object2dConfigureOptions { Additive = Additive, Anchor = Anchor, BitmapSize = BitmapSize, Color = Color, CommandSplitThreshold = CommandSplitThreshold, DofDisabled = DofDisabled, DofLevel = DofLevel, End = End, Exclude = Exclude, Faces = Faces, FlipH = FlipH, FlipV = FlipV, Layer = Layer, LodDisabled = LodDisabled, LodLevel = LodLevel, Materials = Materials, Name = Name, Opacity = Opacity, Origin = Origin, Points = Points, Position = Position, Rotation = Rotation, Scale = Scale, Start = Start });

    /// <summary>
    /// Update the 2d scene's initial state and return its information.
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
    /// <returns>Update the 2d scene's initial state and return its information.</returns>
    public new Model.Scene2dInfo SetInitialState(bool? Additive, Model.Vector2 Anchor, List<double> BitmapSize, Model.Color4 Color, double? CommandSplitThreshold, bool? DofDisabled, int? DofLevel, Model.Channel2d End, bool? Exclude, List<Model.MeshFace> Faces, bool? FlipH, bool? FlipV, Model.OsbLayer? Layer, bool? LodDisabled, int? LodLevel, Dictionary<string, string> Materials, string Name, double? Opacity, Model.OsbOrigin? Origin, List<Model.Channel2d> Points, Model.Vector2 Position, double? Rotation, Model.Vector2 Scale, Model.Channel2d Start, string TexturePath) =>
        this.SetInitialState(new Object2dConfigureOptions { Additive = Additive, Anchor = Anchor, BitmapSize = BitmapSize, Color = Color, CommandSplitThreshold = CommandSplitThreshold, DofDisabled = DofDisabled, DofLevel = DofLevel, End = End, Exclude = Exclude, Faces = Faces, FlipH = FlipH, FlipV = FlipV, Layer = Layer, LodDisabled = LodDisabled, LodLevel = LodLevel, Materials = Materials, Name = Name, Opacity = Opacity, Origin = Origin, Points = Points, Position = Position, Rotation = Rotation, Scale = Scale, Start = Start, TexturePath = TexturePath });

    /// <summary>
    /// Update the 2d scene's initial state and return its information.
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
    /// <returns>Update the 2d scene's initial state and return its information.</returns>
    public new Model.Scene2dInfo SetInitialState(bool? Additive, Model.Vector2 Anchor, List<double> BitmapSize, Model.Color4 Color, double? CommandSplitThreshold, bool? DofDisabled, int? DofLevel, Model.Channel2d End, bool? Exclude, List<Model.MeshFace> Faces, bool? FlipH, bool? FlipV, Model.OsbLayer? Layer, bool? LodDisabled, int? LodLevel, Dictionary<string, string> Materials, string Name, double? Opacity, Model.OsbOrigin? Origin, List<Model.Channel2d> Points, Model.Vector2 Position, double? Rotation, Model.Vector2 Scale, Model.Channel2d Start, string TexturePath, Model.Channel2d Thickness) =>
        this.SetInitialState(new Object2dConfigureOptions { Additive = Additive, Anchor = Anchor, BitmapSize = BitmapSize, Color = Color, CommandSplitThreshold = CommandSplitThreshold, DofDisabled = DofDisabled, DofLevel = DofLevel, End = End, Exclude = Exclude, Faces = Faces, FlipH = FlipH, FlipV = FlipV, Layer = Layer, LodDisabled = LodDisabled, LodLevel = LodLevel, Materials = Materials, Name = Name, Opacity = Opacity, Origin = Origin, Points = Points, Position = Position, Rotation = Rotation, Scale = Scale, Start = Start, TexturePath = TexturePath, Thickness = Thickness });

    /// <summary>
    /// Update the 2d scene's initial state and return its information.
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
    /// <returns>Update the 2d scene's initial state and return its information.</returns>
    public new Model.Scene2dInfo SetInitialState(bool? Additive, Model.Vector2 Anchor, List<double> BitmapSize, Model.Color4 Color, double? CommandSplitThreshold, bool? DofDisabled, int? DofLevel, Model.Channel2d End, bool? Exclude, List<Model.MeshFace> Faces, bool? FlipH, bool? FlipV, Model.OsbLayer? Layer, bool? LodDisabled, int? LodLevel, Dictionary<string, string> Materials, string Name, double? Opacity, Model.OsbOrigin? Origin, List<Model.Channel2d> Points, Model.Vector2 Position, double? Rotation, Model.Vector2 Scale, Model.Channel2d Start, string TexturePath, Model.Channel2d Thickness, List<Model.Vector2> Vertices) =>
        this.SetInitialState(new Object2dConfigureOptions { Additive = Additive, Anchor = Anchor, BitmapSize = BitmapSize, Color = Color, CommandSplitThreshold = CommandSplitThreshold, DofDisabled = DofDisabled, DofLevel = DofLevel, End = End, Exclude = Exclude, Faces = Faces, FlipH = FlipH, FlipV = FlipV, Layer = Layer, LodDisabled = LodDisabled, LodLevel = LodLevel, Materials = Materials, Name = Name, Opacity = Opacity, Origin = Origin, Points = Points, Position = Position, Rotation = Rotation, Scale = Scale, Start = Start, TexturePath = TexturePath, Thickness = Thickness, Vertices = Vertices });

    /// <summary>
    /// Update the 2d scene's initial state and return its information.
    /// </summary>
    /// <param name="options">Update a 2D object's initial state and flags.</param>
    /// <returns>Update the 2d scene's initial state and return its information.</returns>
    public new Model.Scene2dInfo SetInitialState(Object2dConfigureOptions options) => (new Scene2dAPI(ClientSessions.Transport(ClientConfiguration), ClientSessions.Transport(ClientConfiguration), ClientConfiguration)).SetInitialState(new Model.Object2dConfigureRequest(options.Additive, options.Anchor, options.BitmapSize, options.Color, options.CommandSplitThreshold, options.DofDisabled, options.DofLevel, options.End, options.Exclude, options.Faces, options.FlipH, options.FlipV, options.Layer, options.LodDisabled, options.LodLevel, options.Materials, options.Name, BindModel<Model.Object2d>(this.RawValue), options.Opacity, options.Origin, options.Points, options.Position, options.Rotation, options.Scale, options.Start, options.TexturePath, options.Thickness, options.Vertices));

    /// <summary>
    /// Sample the 2d scene's state at a time.
    /// </summary>
    /// <param name="Time">The sample time in milliseconds.</param>
    /// <returns>Sample the 2d scene's state at a time.</returns>
    public Model.Scene2dState StateAt(double Time) =>
        this.StateAt(new Scene2dStateOptions { Time = Time });

    /// <summary>
    /// Sample the 2d scene's state at a time.
    /// </summary>
    /// <param name="options">A 2D scene sampling request.</param>
    /// <returns>Sample the 2d scene's state at a time.</returns>
    public Model.Scene2dState StateAt(Scene2dStateOptions options) => (new Scene2dAPI(ClientSessions.Transport(ClientConfiguration), ClientSessions.Transport(ClientConfiguration), ClientConfiguration)).StateAt(new Model.Scene2dStateRequest(BindModel<Model.Scene2d>(this.RawValue), options.Time));

    /// <summary>
    /// Sample the 2d scene's world color at a time.
    /// </summary>
    /// <param name="Time">The sample time in milliseconds.</param>
    /// <returns>Sample the 2d scene's world color at a time.</returns>
    public Model.Color4 WorldColorAt(double Time) =>
        this.WorldColorAt(new Scene2dStateOptions { Time = Time });

    /// <summary>
    /// Sample the 2d scene's world color at a time.
    /// </summary>
    /// <param name="options">A 2D scene sampling request.</param>
    /// <returns>Sample the 2d scene's world color at a time.</returns>
    public Model.Color4 WorldColorAt(Scene2dStateOptions options) => (new Scene2dAPI(ClientSessions.Transport(ClientConfiguration), ClientSessions.Transport(ClientConfiguration), ClientConfiguration)).WorldColorAt(new Model.Scene2dStateRequest(BindModel<Model.Scene2d>(this.RawValue), options.Time)).Value;

    /// <summary>
    /// Sample the 2d scene's world opacity at a time.
    /// </summary>
    /// <param name="Time">The sample time in milliseconds.</param>
    /// <returns>Sample the 2d scene's world opacity at a time.</returns>
    public double WorldOpacityAt(double Time) =>
        this.WorldOpacityAt(new Scene2dStateOptions { Time = Time });

    /// <summary>
    /// Sample the 2d scene's world opacity at a time.
    /// </summary>
    /// <param name="options">A 2D scene sampling request.</param>
    /// <returns>Sample the 2d scene's world opacity at a time.</returns>
    public double WorldOpacityAt(Scene2dStateOptions options) => (new Scene2dAPI(ClientSessions.Transport(ClientConfiguration), ClientSessions.Transport(ClientConfiguration), ClientConfiguration)).WorldOpacityAt(new Model.Scene2dStateRequest(BindModel<Model.Scene2d>(this.RawValue), options.Time)).Value;

    /// <summary>
    /// Sample the 2d scene's world position at a time.
    /// </summary>
    /// <param name="Time">The sample time in milliseconds.</param>
    /// <returns>Sample the 2d scene's world position at a time.</returns>
    public Model.Vector2 WorldPositionAt(double Time) =>
        this.WorldPositionAt(new Scene2dStateOptions { Time = Time });

    /// <summary>
    /// Sample the 2d scene's world position at a time.
    /// </summary>
    /// <param name="options">A 2D scene sampling request.</param>
    /// <returns>Sample the 2d scene's world position at a time.</returns>
    public Model.Vector2 WorldPositionAt(Scene2dStateOptions options) => (new Scene2dAPI(ClientSessions.Transport(ClientConfiguration), ClientSessions.Transport(ClientConfiguration), ClientConfiguration)).WorldPositionAt(new Model.Scene2dStateRequest(BindModel<Model.Scene2d>(this.RawValue), options.Time)).Value;

    /// <summary>
    /// Sample the 2d scene's world rotation at a time.
    /// </summary>
    /// <param name="Time">The sample time in milliseconds.</param>
    /// <returns>Sample the 2d scene's world rotation at a time.</returns>
    public double WorldRotationAt(double Time) =>
        this.WorldRotationAt(new Scene2dStateOptions { Time = Time });

    /// <summary>
    /// Sample the 2d scene's world rotation at a time.
    /// </summary>
    /// <param name="options">A 2D scene sampling request.</param>
    /// <returns>Sample the 2d scene's world rotation at a time.</returns>
    public double WorldRotationAt(Scene2dStateOptions options) => (new Scene2dAPI(ClientSessions.Transport(ClientConfiguration), ClientSessions.Transport(ClientConfiguration), ClientConfiguration)).WorldRotationAt(new Model.Scene2dStateRequest(BindModel<Model.Scene2d>(this.RawValue), options.Time)).Value;

    /// <summary>
    /// Sample the 2d scene's world scale at a time.
    /// </summary>
    /// <param name="Time">The sample time in milliseconds.</param>
    /// <returns>Sample the 2d scene's world scale at a time.</returns>
    public Model.Vector2 WorldScaleAt(double Time) =>
        this.WorldScaleAt(new Scene2dStateOptions { Time = Time });

    /// <summary>
    /// Sample the 2d scene's world scale at a time.
    /// </summary>
    /// <param name="options">A 2D scene sampling request.</param>
    /// <returns>Sample the 2d scene's world scale at a time.</returns>
    public Model.Vector2 WorldScaleAt(Scene2dStateOptions options) => (new Scene2dAPI(ClientSessions.Transport(ClientConfiguration), ClientSessions.Transport(ClientConfiguration), ClientConfiguration)).WorldScaleAt(new Model.Scene2dStateRequest(BindModel<Model.Scene2d>(this.RawValue), options.Time)).Value;
}
