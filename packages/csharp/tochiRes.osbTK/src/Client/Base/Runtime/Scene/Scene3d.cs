#nullable disable
#pragma warning disable CS0108, CS0109, CS0114
using System;
using tochiRes.osbTK.Api;
using tochiRes.osbTK.Client;
using tochiRes.osbTK.Model;
using Model = tochiRes.osbTK.Model;
using Animation3dRuntime = global::tochiRes.osbTK.Client.Runtime.Animation3d;
using Camera2dRuntime = global::tochiRes.osbTK.Client.Runtime.Camera2d;
using Camera3dRuntime = global::tochiRes.osbTK.Client.Runtime.Camera3d;
using Line3dRuntime = global::tochiRes.osbTK.Client.Runtime.Line3d;
using Mesh3dRuntime = global::tochiRes.osbTK.Client.Runtime.Mesh3d;
using Node3dRuntime = global::tochiRes.osbTK.Client.Runtime.Node3d;
using Scene3dRuntime = global::tochiRes.osbTK.Client.Runtime.Scene3d;
using Sprite3dRuntime = global::tochiRes.osbTK.Client.Runtime.Sprite3d;
using Triangle3dRuntime = global::tochiRes.osbTK.Client.Runtime.Triangle3d;

namespace tochiRes.osbTK.Client.Base.Runtime;

/// <summary>
/// The abstract OsbClient `Scene3d` base client.
/// </summary>
public abstract class Scene3d : Object3d
{
    private readonly Scene3dAPI api;

    /// <summary>
    /// Creates a new abstract `Scene3d` base client.
    /// </summary>
    protected Scene3d(Configuration configuration, Scene3dAPI api, object value = null) : base(configuration, null, value)
    {
        ClientConfiguration = configuration;
        this.api = api;
        RawValue = value ?? new Model.Scene3d(nodes: new global::System.Collections.Generic.List<Model.Node3d>());
    }

    /// <summary>
    /// Add a timeline context to a 3D scene and return the updated scene.
    /// </summary>
    /// <param name="Timeline">The timeline to add.</param>
    /// <returns>The scene with the timeline added</returns>
    public Scene3dRuntime AddTimeline(Model.TimelineContext Timeline) =>
        this.AddTimeline(new Scene3dAddTimelineOptions { Timeline = Timeline });

    /// <summary>
    /// Add a timeline context to a 3D scene and return the updated scene.
    /// </summary>
    /// <param name="options">Wire request for `Scene3d.addTimeline` with its payload fields.</param>
    /// <returns>The scene with the timeline added</returns>
    public Scene3dRuntime AddTimeline(Scene3dAddTimelineOptions options) => (Scene3dRuntime)CreateValueClient("Scene3d", (new Scene3dAPI(ClientSessions.Transport(ClientConfiguration), ClientSessions.Transport(ClientConfiguration), ClientConfiguration)).AddTimeline(new Model.Scene3dAddTimelineRequest(BindModel<Model.Scene3d>(this.RawValue), options.Timeline)));

    /// <summary>
    /// Sample the 3d scene's color at a time.
    /// </summary>
    /// <param name="Time">The sample time in milliseconds.</param>
    /// <returns>Sample the 3d scene's color at a time.</returns>
    public Model.Color4 ColorAt(double Time) =>
        this.ColorAt(new Scene3dStateOptions { Time = Time });

    /// <summary>
    /// Sample the 3d scene's color at a time.
    /// </summary>
    /// <param name="options">A 3D scene sampling request.</param>
    /// <returns>Sample the 3d scene's color at a time.</returns>
    public Model.Color4 ColorAt(Scene3dStateOptions options) => (new Scene3dAPI(ClientSessions.Transport(ClientConfiguration), ClientSessions.Transport(ClientConfiguration), ClientConfiguration)).ColorAt(new Model.Scene3dStateRequest(BindModel<Model.Scene3d>(this.RawValue), options.Time)).Value;

    /// <summary>
    /// Configure the 3d scene's state and return its information.
    /// </summary>
    /// <param name="options">Update a 3D scene's state and flags.</param>
    /// <returns>Configure the 3d scene's state and return its information.</returns>
    public Model.Scene3dInfo Configure(Scene3dConfigureOptions options) => (new Scene3dAPI(ClientSessions.Transport(ClientConfiguration), ClientSessions.Transport(ClientConfiguration), ClientConfiguration)).Configure(new Model.Scene3dConfigureRequest(options.CommandSplitThreshold, options.DofDisabled, options.DofLevel, options.Exclude, options.Layer, options.LodDisabled, options.LodLevel, options.Name, BindModel<Model.Scene3d>(this.RawValue)));

    /// <summary>
    /// Create an animation object in the 3d scene.
    /// </summary>
    /// <param name="TexturePath">The sprite texture path.</param>
    /// <returns>Create an animation object in the 3d scene.</returns>
    public Animation3dRuntime CreateAnimation(string TexturePath) =>
        this.CreateAnimation(new Sprite3dCreateOptions { TexturePath = TexturePath });

    /// <summary>
    /// Create an animation object in the 3d scene.
    /// </summary>
    /// <param name="TexturePath">The sprite texture path.</param>
    /// <param name="Additive">Whether the sprite composites additively.</param>
    /// <returns>Create an animation object in the 3d scene.</returns>
    public Animation3dRuntime CreateAnimation(string TexturePath, bool? Additive) =>
        this.CreateAnimation(new Sprite3dCreateOptions { TexturePath = TexturePath, Additive = Additive });

    /// <summary>
    /// Create an animation object in the 3d scene.
    /// </summary>
    /// <param name="TexturePath">The sprite texture path.</param>
    /// <param name="Additive">Whether the sprite composites additively.</param>
    /// <param name="FrameDelay">Optional animation frame delay in milliseconds.</param>
    /// <returns>Create an animation object in the 3d scene.</returns>
    public Animation3dRuntime CreateAnimation(string TexturePath, bool? Additive, double? FrameDelay) =>
        this.CreateAnimation(new Sprite3dCreateOptions { TexturePath = TexturePath, Additive = Additive, FrameDelay = FrameDelay });

    /// <summary>
    /// Create an animation object in the 3d scene.
    /// </summary>
    /// <param name="TexturePath">The sprite texture path.</param>
    /// <param name="Additive">Whether the sprite composites additively.</param>
    /// <param name="FrameDelay">Optional animation frame delay in milliseconds.</param>
    /// <param name="Frames">Optional animation frame count.</param>
    /// <returns>Create an animation object in the 3d scene.</returns>
    public Animation3dRuntime CreateAnimation(string TexturePath, bool? Additive, double? FrameDelay, int? Frames) =>
        this.CreateAnimation(new Sprite3dCreateOptions { TexturePath = TexturePath, Additive = Additive, FrameDelay = FrameDelay, Frames = Frames });

    /// <summary>
    /// Create an animation object in the 3d scene.
    /// </summary>
    /// <param name="TexturePath">The sprite texture path.</param>
    /// <param name="Additive">Whether the sprite composites additively.</param>
    /// <param name="FrameDelay">Optional animation frame delay in milliseconds.</param>
    /// <param name="Frames">Optional animation frame count.</param>
    /// <param name="LoopType">Optional animation loop mode.</param>
    /// <returns>Create an animation object in the 3d scene.</returns>
    public Animation3dRuntime CreateAnimation(string TexturePath, bool? Additive, double? FrameDelay, int? Frames, Model.OsbLoopType? LoopType) =>
        this.CreateAnimation(new Sprite3dCreateOptions { TexturePath = TexturePath, Additive = Additive, FrameDelay = FrameDelay, Frames = Frames, LoopType = LoopType });

    /// <summary>
    /// Create an animation object in the 3d scene.
    /// </summary>
    /// <param name="TexturePath">The sprite texture path.</param>
    /// <param name="Additive">Whether the sprite composites additively.</param>
    /// <param name="FrameDelay">Optional animation frame delay in milliseconds.</param>
    /// <param name="Frames">Optional animation frame count.</param>
    /// <param name="LoopType">Optional animation loop mode.</param>
    /// <param name="Name">An optional sprite node name for generator lookups.</param>
    /// <returns>Create an animation object in the 3d scene.</returns>
    public Animation3dRuntime CreateAnimation(string TexturePath, bool? Additive, double? FrameDelay, int? Frames, Model.OsbLoopType? LoopType, string Name) =>
        this.CreateAnimation(new Sprite3dCreateOptions { TexturePath = TexturePath, Additive = Additive, FrameDelay = FrameDelay, Frames = Frames, LoopType = LoopType, Name = Name });

    /// <summary>
    /// Create an animation object in the 3d scene.
    /// </summary>
    /// <param name="TexturePath">The sprite texture path.</param>
    /// <param name="Additive">Whether the sprite composites additively.</param>
    /// <param name="FrameDelay">Optional animation frame delay in milliseconds.</param>
    /// <param name="Frames">Optional animation frame count.</param>
    /// <param name="LoopType">Optional animation loop mode.</param>
    /// <param name="Name">An optional sprite node name for generator lookups.</param>
    /// <param name="Origin">The 3D anchor origin id (`0..8`).</param>
    /// <returns>Create an animation object in the 3d scene.</returns>
    public Animation3dRuntime CreateAnimation(string TexturePath, bool? Additive, double? FrameDelay, int? Frames, Model.OsbLoopType? LoopType, string Name, int? Origin) =>
        this.CreateAnimation(new Sprite3dCreateOptions { TexturePath = TexturePath, Additive = Additive, FrameDelay = FrameDelay, Frames = Frames, LoopType = LoopType, Name = Name, Origin = Origin });

    /// <summary>
    /// Create an animation object in the 3d scene.
    /// </summary>
    /// <param name="options">Create a 3D sprite node value.</param>
    /// <returns>Create an animation object in the 3d scene.</returns>
    public Animation3dRuntime CreateAnimation(Sprite3dCreateOptions options) => (Animation3dRuntime)CreateValueClient("Animation3d", (new Scene3dAPI(ClientSessions.Transport(ClientConfiguration), ClientSessions.Transport(ClientConfiguration), ClientConfiguration)).CreateAnimation(new Model.Sprite3dCreateRequest(options.Additive, options.FrameDelay, options.Frames, options.LoopType, options.Name, options.Origin, options.TexturePath)));

    /// <summary>
    /// Create a 2D camera value for the 3d scene.
    /// </summary>
    /// <returns>Create a 2D camera value for the 3d scene.</returns>
    public Camera2dRuntime CreateCamera2d() =>
        this.CreateCamera2d(new SceneCameraCreateOptions {  });

    /// <summary>
    /// Create a 2D camera value for the 3d scene.
    /// </summary>
    /// <param name="Index">An optional camera selection index.</param>
    /// <returns>Create a 2D camera value for the 3d scene.</returns>
    public Camera2dRuntime CreateCamera2d(int? Index) =>
        this.CreateCamera2d(new SceneCameraCreateOptions { Index = Index });

    /// <summary>
    /// Create a 2D camera value for the 3d scene.
    /// </summary>
    /// <param name="Index">An optional camera selection index.</param>
    /// <param name="Name">An optional camera name.</param>
    /// <returns>Create a 2D camera value for the 3d scene.</returns>
    public Camera2dRuntime CreateCamera2d(int? Index, string Name) =>
        this.CreateCamera2d(new SceneCameraCreateOptions { Index = Index, Name = Name });

    /// <summary>
    /// Create a 2D camera value for the 3d scene.
    /// </summary>
    /// <param name="options">A 2D scene camera factory request.</param>
    /// <returns>Create a 2D camera value for the 3d scene.</returns>
    public Camera2dRuntime CreateCamera2d(SceneCameraCreateOptions options) => (Camera2dRuntime)CreateValueClient("Camera2d", (new Scene3dAPI(ClientSessions.Transport(ClientConfiguration), ClientSessions.Transport(ClientConfiguration), ClientConfiguration)).CreateCamera2d(new Model.SceneCameraCreateRequest(options.Index, options.Name)));

    /// <summary>
    /// Create a 3D camera value for the 3d scene.
    /// </summary>
    /// <returns>Create a 3D camera value for the 3d scene.</returns>
    public Camera3dRuntime CreateCamera3d() =>
        this.CreateCamera3d(new SceneCamera3dCreateOptions {  });

    /// <summary>
    /// Create a 3D camera value for the 3d scene.
    /// </summary>
    /// <param name="Index">An optional camera selection index.</param>
    /// <returns>Create a 3D camera value for the 3d scene.</returns>
    public Camera3dRuntime CreateCamera3d(int? Index) =>
        this.CreateCamera3d(new SceneCamera3dCreateOptions { Index = Index });

    /// <summary>
    /// Create a 3D camera value for the 3d scene.
    /// </summary>
    /// <param name="Index">An optional camera selection index.</param>
    /// <param name="Kind">The 3D projection kind.</param>
    /// <returns>Create a 3D camera value for the 3d scene.</returns>
    public Camera3dRuntime CreateCamera3d(int? Index, Model.Camera3dKind? Kind) =>
        this.CreateCamera3d(new SceneCamera3dCreateOptions { Index = Index, Kind = Kind });

    /// <summary>
    /// Create a 3D camera value for the 3d scene.
    /// </summary>
    /// <param name="Index">An optional camera selection index.</param>
    /// <param name="Kind">The 3D projection kind.</param>
    /// <param name="Name">An optional camera name.</param>
    /// <returns>Create a 3D camera value for the 3d scene.</returns>
    public Camera3dRuntime CreateCamera3d(int? Index, Model.Camera3dKind? Kind, string Name) =>
        this.CreateCamera3d(new SceneCamera3dCreateOptions { Index = Index, Kind = Kind, Name = Name });

    /// <summary>
    /// Create a 3D camera value for the 3d scene.
    /// </summary>
    /// <param name="options">A 3D scene camera factory request.</param>
    /// <returns>Create a 3D camera value for the 3d scene.</returns>
    public Camera3dRuntime CreateCamera3d(SceneCamera3dCreateOptions options) => (Camera3dRuntime)CreateValueClient("Camera3d", (new Scene3dAPI(ClientSessions.Transport(ClientConfiguration), ClientSessions.Transport(ClientConfiguration), ClientConfiguration)).CreateCamera3d(new Model.SceneCamera3dCreateRequest(options.Index, options.Kind, options.Name)));

    /// <summary>
    /// Create a line object in the 3d scene.
    /// </summary>
    /// <param name="TexturePath">The line texture path.</param>
    /// <returns>Create a line object in the 3d scene.</returns>
    public Line3dRuntime CreateLine(string TexturePath) =>
        this.CreateLine(new Line3dCreateOptions { TexturePath = TexturePath });

    /// <summary>
    /// Create a line object in the 3d scene.
    /// </summary>
    /// <param name="TexturePath">The line texture path.</param>
    /// <param name="BitmapSize">The texture size used for scale conversion.</param>
    /// <returns>Create a line object in the 3d scene.</returns>
    public Line3dRuntime CreateLine(string TexturePath, List<double> BitmapSize) =>
        this.CreateLine(new Line3dCreateOptions { TexturePath = TexturePath, BitmapSize = BitmapSize });

    /// <summary>
    /// Create a line object in the 3d scene.
    /// </summary>
    /// <param name="TexturePath">The line texture path.</param>
    /// <param name="BitmapSize">The texture size used for scale conversion.</param>
    /// <param name="Name">An optional line node name for generator lookups.</param>
    /// <returns>Create a line object in the 3d scene.</returns>
    public Line3dRuntime CreateLine(string TexturePath, List<double> BitmapSize, string Name) =>
        this.CreateLine(new Line3dCreateOptions { TexturePath = TexturePath, BitmapSize = BitmapSize, Name = Name });

    /// <summary>
    /// Create a line object in the 3d scene.
    /// </summary>
    /// <param name="TexturePath">The line texture path.</param>
    /// <param name="BitmapSize">The texture size used for scale conversion.</param>
    /// <param name="Name">An optional line node name for generator lookups.</param>
    /// <param name="Origin">The line anchor origin id (`0..8`).</param>
    /// <returns>Create a line object in the 3d scene.</returns>
    public Line3dRuntime CreateLine(string TexturePath, List<double> BitmapSize, string Name, int? Origin) =>
        this.CreateLine(new Line3dCreateOptions { TexturePath = TexturePath, BitmapSize = BitmapSize, Name = Name, Origin = Origin });

    /// <summary>
    /// Create a line object in the 3d scene.
    /// </summary>
    /// <param name="options">Create a 3D line node referencing a line texture with optional origin and bitmap size.</param>
    /// <returns>Create a line object in the 3d scene.</returns>
    public Line3dRuntime CreateLine(Line3dCreateOptions options) => (Line3dRuntime)CreateValueClient("Line3d", (new Scene3dAPI(ClientSessions.Transport(ClientConfiguration), ClientSessions.Transport(ClientConfiguration), ClientConfiguration)).CreateLine(new Model.Line3dCreateRequest(options.BitmapSize, options.Name, options.Origin, options.TexturePath)));

    /// <summary>
    /// Create a mesh object in the 3d scene.
    /// </summary>
    /// <returns>Create a mesh object in the 3d scene.</returns>
    public Mesh3dRuntime CreateMesh() =>
        this.CreateMesh(new Mesh3dCreateOptions {  });

    /// <summary>
    /// Create a mesh object in the 3d scene.
    /// </summary>
    /// <param name="Name">A label for debugging.</param>
    /// <returns>Create a mesh object in the 3d scene.</returns>
    public Mesh3dRuntime CreateMesh(string Name) =>
        this.CreateMesh(new Mesh3dCreateOptions { Name = Name });

    /// <summary>
    /// Create a mesh object in the 3d scene.
    /// </summary>
    /// <param name="options">Create a 3D mesh node with optional name, texture, origin and bitmap size.</param>
    /// <returns>Create a mesh object in the 3d scene.</returns>
    public Mesh3dRuntime CreateMesh(Mesh3dCreateOptions options) => (Mesh3dRuntime)CreateValueClient("Mesh3d", (new Scene3dAPI(ClientSessions.Transport(ClientConfiguration), ClientSessions.Transport(ClientConfiguration), ClientConfiguration)).CreateMesh(new Model.Mesh3dCreateRequest(options.Name)));

    /// <summary>
    /// Create a group node in the 3d scene.
    /// </summary>
    /// <returns>Create a group node in the 3d scene.</returns>
    public Node3dRuntime CreateNode() =>
        this.CreateNode(new Node3dCreateOptions {  });

    /// <summary>
    /// Create a group node in the 3d scene.
    /// </summary>
    /// <param name="Layer">The target layer: an osu! layer assignment or a storyboard layer handle.</param>
    /// <returns>Create a group node in the 3d scene.</returns>
    public Node3dRuntime CreateNode(Model.OsbLayer? Layer) =>
        this.CreateNode(new Node3dCreateOptions { Layer = Layer });

    /// <summary>
    /// Create a group node in the 3d scene.
    /// </summary>
    /// <param name="Layer">The target layer: an osu! layer assignment or a storyboard layer handle.</param>
    /// <param name="Name">A label for debugging.</param>
    /// <returns>Create a group node in the 3d scene.</returns>
    public Node3dRuntime CreateNode(Model.OsbLayer? Layer, string Name) =>
        this.CreateNode(new Node3dCreateOptions { Layer = Layer, Name = Name });

    /// <summary>
    /// Create a group node in the 3d scene.
    /// </summary>
    /// <param name="options">A `Node3d.create` request: an empty group node.</param>
    /// <returns>Create a group node in the 3d scene.</returns>
    public Node3dRuntime CreateNode(Node3dCreateOptions options) => (Node3dRuntime)CreateValueClient("Node3d", (new Scene3dAPI(ClientSessions.Transport(ClientConfiguration), ClientSessions.Transport(ClientConfiguration), ClientConfiguration)).CreateNode(new Model.Node3dCreateRequest(options.Layer, null, options.Name)));

    /// <summary>
    /// Create a sprite object in the 3d scene.
    /// </summary>
    /// <param name="TexturePath">The sprite texture path.</param>
    /// <returns>Create a sprite object in the 3d scene.</returns>
    public Sprite3dRuntime CreateSprite(string TexturePath) =>
        this.CreateSprite(new Sprite3dCreateOptions { TexturePath = TexturePath });

    /// <summary>
    /// Create a sprite object in the 3d scene.
    /// </summary>
    /// <param name="TexturePath">The sprite texture path.</param>
    /// <param name="Additive">Whether the sprite composites additively.</param>
    /// <returns>Create a sprite object in the 3d scene.</returns>
    public Sprite3dRuntime CreateSprite(string TexturePath, bool? Additive) =>
        this.CreateSprite(new Sprite3dCreateOptions { TexturePath = TexturePath, Additive = Additive });

    /// <summary>
    /// Create a sprite object in the 3d scene.
    /// </summary>
    /// <param name="TexturePath">The sprite texture path.</param>
    /// <param name="Additive">Whether the sprite composites additively.</param>
    /// <param name="FrameDelay">Optional animation frame delay in milliseconds.</param>
    /// <returns>Create a sprite object in the 3d scene.</returns>
    public Sprite3dRuntime CreateSprite(string TexturePath, bool? Additive, double? FrameDelay) =>
        this.CreateSprite(new Sprite3dCreateOptions { TexturePath = TexturePath, Additive = Additive, FrameDelay = FrameDelay });

    /// <summary>
    /// Create a sprite object in the 3d scene.
    /// </summary>
    /// <param name="TexturePath">The sprite texture path.</param>
    /// <param name="Additive">Whether the sprite composites additively.</param>
    /// <param name="FrameDelay">Optional animation frame delay in milliseconds.</param>
    /// <param name="Frames">Optional animation frame count.</param>
    /// <returns>Create a sprite object in the 3d scene.</returns>
    public Sprite3dRuntime CreateSprite(string TexturePath, bool? Additive, double? FrameDelay, int? Frames) =>
        this.CreateSprite(new Sprite3dCreateOptions { TexturePath = TexturePath, Additive = Additive, FrameDelay = FrameDelay, Frames = Frames });

    /// <summary>
    /// Create a sprite object in the 3d scene.
    /// </summary>
    /// <param name="TexturePath">The sprite texture path.</param>
    /// <param name="Additive">Whether the sprite composites additively.</param>
    /// <param name="FrameDelay">Optional animation frame delay in milliseconds.</param>
    /// <param name="Frames">Optional animation frame count.</param>
    /// <param name="LoopType">Optional animation loop mode.</param>
    /// <returns>Create a sprite object in the 3d scene.</returns>
    public Sprite3dRuntime CreateSprite(string TexturePath, bool? Additive, double? FrameDelay, int? Frames, Model.OsbLoopType? LoopType) =>
        this.CreateSprite(new Sprite3dCreateOptions { TexturePath = TexturePath, Additive = Additive, FrameDelay = FrameDelay, Frames = Frames, LoopType = LoopType });

    /// <summary>
    /// Create a sprite object in the 3d scene.
    /// </summary>
    /// <param name="TexturePath">The sprite texture path.</param>
    /// <param name="Additive">Whether the sprite composites additively.</param>
    /// <param name="FrameDelay">Optional animation frame delay in milliseconds.</param>
    /// <param name="Frames">Optional animation frame count.</param>
    /// <param name="LoopType">Optional animation loop mode.</param>
    /// <param name="Name">An optional sprite node name for generator lookups.</param>
    /// <returns>Create a sprite object in the 3d scene.</returns>
    public Sprite3dRuntime CreateSprite(string TexturePath, bool? Additive, double? FrameDelay, int? Frames, Model.OsbLoopType? LoopType, string Name) =>
        this.CreateSprite(new Sprite3dCreateOptions { TexturePath = TexturePath, Additive = Additive, FrameDelay = FrameDelay, Frames = Frames, LoopType = LoopType, Name = Name });

    /// <summary>
    /// Create a sprite object in the 3d scene.
    /// </summary>
    /// <param name="TexturePath">The sprite texture path.</param>
    /// <param name="Additive">Whether the sprite composites additively.</param>
    /// <param name="FrameDelay">Optional animation frame delay in milliseconds.</param>
    /// <param name="Frames">Optional animation frame count.</param>
    /// <param name="LoopType">Optional animation loop mode.</param>
    /// <param name="Name">An optional sprite node name for generator lookups.</param>
    /// <param name="Origin">The 3D anchor origin id (`0..8`).</param>
    /// <returns>Create a sprite object in the 3d scene.</returns>
    public Sprite3dRuntime CreateSprite(string TexturePath, bool? Additive, double? FrameDelay, int? Frames, Model.OsbLoopType? LoopType, string Name, int? Origin) =>
        this.CreateSprite(new Sprite3dCreateOptions { TexturePath = TexturePath, Additive = Additive, FrameDelay = FrameDelay, Frames = Frames, LoopType = LoopType, Name = Name, Origin = Origin });

    /// <summary>
    /// Create a sprite object in the 3d scene.
    /// </summary>
    /// <param name="options">Create a 3D sprite node value.</param>
    /// <returns>Create a sprite object in the 3d scene.</returns>
    public Sprite3dRuntime CreateSprite(Sprite3dCreateOptions options) => (Sprite3dRuntime)CreateValueClient("Sprite3d", (new Scene3dAPI(ClientSessions.Transport(ClientConfiguration), ClientSessions.Transport(ClientConfiguration), ClientConfiguration)).CreateSprite(new Model.Sprite3dCreateRequest(options.Additive, options.FrameDelay, options.Frames, options.LoopType, options.Name, options.Origin, options.TexturePath)));

    /// <summary>
    /// Create a triangle object in the 3d scene.
    /// </summary>
    /// <param name="TexturePath">The triangle texture path.</param>
    /// <returns>Create a triangle object in the 3d scene.</returns>
    public Triangle3dRuntime CreateTriangle(string TexturePath) =>
        this.CreateTriangle(new Triangle3dCreateOptions { TexturePath = TexturePath });

    /// <summary>
    /// Create a triangle object in the 3d scene.
    /// </summary>
    /// <param name="TexturePath">The triangle texture path.</param>
    /// <param name="BitmapSize">The texture size used for scale conversion.</param>
    /// <returns>Create a triangle object in the 3d scene.</returns>
    public Triangle3dRuntime CreateTriangle(string TexturePath, List<double> BitmapSize) =>
        this.CreateTriangle(new Triangle3dCreateOptions { TexturePath = TexturePath, BitmapSize = BitmapSize });

    /// <summary>
    /// Create a triangle object in the 3d scene.
    /// </summary>
    /// <param name="TexturePath">The triangle texture path.</param>
    /// <param name="BitmapSize">The texture size used for scale conversion.</param>
    /// <param name="Name">An optional triangle node name for generator lookups.</param>
    /// <returns>Create a triangle object in the 3d scene.</returns>
    public Triangle3dRuntime CreateTriangle(string TexturePath, List<double> BitmapSize, string Name) =>
        this.CreateTriangle(new Triangle3dCreateOptions { TexturePath = TexturePath, BitmapSize = BitmapSize, Name = Name });

    /// <summary>
    /// Create a triangle object in the 3d scene.
    /// </summary>
    /// <param name="TexturePath">The triangle texture path.</param>
    /// <param name="BitmapSize">The texture size used for scale conversion.</param>
    /// <param name="Name">An optional triangle node name for generator lookups.</param>
    /// <param name="Origin">The triangle anchor origin id (`0..8`).</param>
    /// <returns>Create a triangle object in the 3d scene.</returns>
    public Triangle3dRuntime CreateTriangle(string TexturePath, List<double> BitmapSize, string Name, int? Origin) =>
        this.CreateTriangle(new Triangle3dCreateOptions { TexturePath = TexturePath, BitmapSize = BitmapSize, Name = Name, Origin = Origin });

    /// <summary>
    /// Create a triangle object in the 3d scene.
    /// </summary>
    /// <param name="options">Create a 3D triangle node with optional texture, origin and bitmap size.</param>
    /// <returns>Create a triangle object in the 3d scene.</returns>
    public Triangle3dRuntime CreateTriangle(Triangle3dCreateOptions options) => (Triangle3dRuntime)CreateValueClient("Triangle3d", (new Scene3dAPI(ClientSessions.Transport(ClientConfiguration), ClientSessions.Transport(ClientConfiguration), ClientConfiguration)).CreateTriangle(new Model.Triangle3dCreateRequest(options.BitmapSize, options.Name, options.Origin, options.TexturePath)));

    /// <summary>
    /// Find an animation node in the 3d scene by index or name.
    /// </summary>
    /// <returns>Find an animation node in the 3d scene by index or name.</returns>
    public Animation3dRuntime GetAnimation() =>
        this.GetAnimation(new RuntimeObjectLookupOptions {  });

    /// <summary>
    /// Find an animation node in the 3d scene by index or name.
    /// </summary>
    /// <param name="Index">The object index to look up.</param>
    /// <returns>Find an animation node in the 3d scene by index or name.</returns>
    public Animation3dRuntime GetAnimation(int? Index) =>
        this.GetAnimation(new RuntimeObjectLookupOptions { Index = Index });

    /// <summary>
    /// Find an animation node in the 3d scene by index or name.
    /// </summary>
    /// <param name="Index">The object index to look up.</param>
    /// <param name="Name">The object name to look up.</param>
    /// <returns>Find an animation node in the 3d scene by index or name.</returns>
    public Animation3dRuntime GetAnimation(int? Index, string Name) =>
        this.GetAnimation(new RuntimeObjectLookupOptions { Index = Index, Name = Name });

    /// <summary>
    /// Find an animation node in the 3d scene by index or name.
    /// </summary>
    /// <param name="options">A generic object lookup request against a scene or the generator runtime.</param>
    /// <returns>Find an animation node in the 3d scene by index or name.</returns>
    public Animation3dRuntime GetAnimation(RuntimeObjectLookupOptions options) => (Animation3dRuntime)CreateValueClient("Animation3d", (new Scene3dAPI(ClientSessions.Transport(ClientConfiguration), ClientSessions.Transport(ClientConfiguration), ClientConfiguration)).GetAnimation(new Model.RuntimeObjectLookupRequest(options.Index, options.Name, null, BindModel<Model.Scene3d>(this.RawValue))));

    /// <summary>
    /// Find a camera attached to the 3d scene by index or name.
    /// </summary>
    /// <returns>Find a camera attached to the 3d scene by index or name.</returns>
    public object GetCamera() =>
        this.GetCamera(new SceneCameraLookupOptions {  });

    /// <summary>
    /// Find a camera attached to the 3d scene by index or name.
    /// </summary>
    /// <param name="Index">The camera index to look up.</param>
    /// <returns>Find a camera attached to the 3d scene by index or name.</returns>
    public object GetCamera(int? Index) =>
        this.GetCamera(new SceneCameraLookupOptions { Index = Index });

    /// <summary>
    /// Find a camera attached to the 3d scene by index or name.
    /// </summary>
    /// <param name="Index">The camera index to look up.</param>
    /// <param name="Name">The camera name to look up.</param>
    /// <returns>Find a camera attached to the 3d scene by index or name.</returns>
    public object GetCamera(int? Index, string Name) =>
        this.GetCamera(new SceneCameraLookupOptions { Index = Index, Name = Name });

    /// <summary>
    /// Find a camera attached to the 3d scene by index or name.
    /// </summary>
    /// <param name="options">A scene camera lookup request.</param>
    /// <returns>Find a camera attached to the 3d scene by index or name.</returns>
    public object GetCamera(SceneCameraLookupOptions options) { var value = (new Scene3dAPI(ClientSessions.Transport(ClientConfiguration), ClientSessions.Transport(ClientConfiguration), ClientConfiguration)).GetCamera(new Model.SceneCameraLookupRequest(options.Index, options.Name, null, BindModel<Model.Scene3d>(this.RawValue))); return value.Camera2d is not null ? CreateValueClient("Camera2d", value.Camera2d) : CreateValueClient("Camera3d", (object)value.Camera3d ?? value); }

    /// <summary>
    /// Find a 2D camera attached to the 3d scene by index or name.
    /// </summary>
    /// <returns>Find a 2D camera attached to the 3d scene by index or name.</returns>
    public Camera2dRuntime GetCamera2d() =>
        this.GetCamera2d(new SceneCameraLookupOptions {  });

    /// <summary>
    /// Find a 2D camera attached to the 3d scene by index or name.
    /// </summary>
    /// <param name="Index">The camera index to look up.</param>
    /// <returns>Find a 2D camera attached to the 3d scene by index or name.</returns>
    public Camera2dRuntime GetCamera2d(int? Index) =>
        this.GetCamera2d(new SceneCameraLookupOptions { Index = Index });

    /// <summary>
    /// Find a 2D camera attached to the 3d scene by index or name.
    /// </summary>
    /// <param name="Index">The camera index to look up.</param>
    /// <param name="Name">The camera name to look up.</param>
    /// <returns>Find a 2D camera attached to the 3d scene by index or name.</returns>
    public Camera2dRuntime GetCamera2d(int? Index, string Name) =>
        this.GetCamera2d(new SceneCameraLookupOptions { Index = Index, Name = Name });

    /// <summary>
    /// Find a 2D camera attached to the 3d scene by index or name.
    /// </summary>
    /// <param name="options">A scene camera lookup request.</param>
    /// <returns>Find a 2D camera attached to the 3d scene by index or name.</returns>
    public Camera2dRuntime GetCamera2d(SceneCameraLookupOptions options) => (Camera2dRuntime)CreateValueClient("Camera2d", (new Scene3dAPI(ClientSessions.Transport(ClientConfiguration), ClientSessions.Transport(ClientConfiguration), ClientConfiguration)).GetCamera2d(new Model.SceneCameraLookupRequest(options.Index, options.Name, null, BindModel<Model.Scene3d>(this.RawValue))));

    /// <summary>
    /// Find a 3D camera attached to the 3d scene by index or name.
    /// </summary>
    /// <returns>Find a 3D camera attached to the 3d scene by index or name.</returns>
    public Camera3dRuntime GetCamera3d() =>
        this.GetCamera3d(new SceneCameraLookupOptions {  });

    /// <summary>
    /// Find a 3D camera attached to the 3d scene by index or name.
    /// </summary>
    /// <param name="Index">The camera index to look up.</param>
    /// <returns>Find a 3D camera attached to the 3d scene by index or name.</returns>
    public Camera3dRuntime GetCamera3d(int? Index) =>
        this.GetCamera3d(new SceneCameraLookupOptions { Index = Index });

    /// <summary>
    /// Find a 3D camera attached to the 3d scene by index or name.
    /// </summary>
    /// <param name="Index">The camera index to look up.</param>
    /// <param name="Name">The camera name to look up.</param>
    /// <returns>Find a 3D camera attached to the 3d scene by index or name.</returns>
    public Camera3dRuntime GetCamera3d(int? Index, string Name) =>
        this.GetCamera3d(new SceneCameraLookupOptions { Index = Index, Name = Name });

    /// <summary>
    /// Find a 3D camera attached to the 3d scene by index or name.
    /// </summary>
    /// <param name="options">A scene camera lookup request.</param>
    /// <returns>Find a 3D camera attached to the 3d scene by index or name.</returns>
    public Camera3dRuntime GetCamera3d(SceneCameraLookupOptions options) => (Camera3dRuntime)CreateValueClient("Camera3d", (new Scene3dAPI(ClientSessions.Transport(ClientConfiguration), ClientSessions.Transport(ClientConfiguration), ClientConfiguration)).GetCamera3d(new Model.SceneCameraLookupRequest(options.Index, options.Name, null, BindModel<Model.Scene3d>(this.RawValue))));

    /// <summary>
    /// Find a line node in the 3d scene by index or name.
    /// </summary>
    /// <returns>Find a line node in the 3d scene by index or name.</returns>
    public Line3dRuntime GetLine() =>
        this.GetLine(new RuntimeObjectLookupOptions {  });

    /// <summary>
    /// Find a line node in the 3d scene by index or name.
    /// </summary>
    /// <param name="Index">The object index to look up.</param>
    /// <returns>Find a line node in the 3d scene by index or name.</returns>
    public Line3dRuntime GetLine(int? Index) =>
        this.GetLine(new RuntimeObjectLookupOptions { Index = Index });

    /// <summary>
    /// Find a line node in the 3d scene by index or name.
    /// </summary>
    /// <param name="Index">The object index to look up.</param>
    /// <param name="Name">The object name to look up.</param>
    /// <returns>Find a line node in the 3d scene by index or name.</returns>
    public Line3dRuntime GetLine(int? Index, string Name) =>
        this.GetLine(new RuntimeObjectLookupOptions { Index = Index, Name = Name });

    /// <summary>
    /// Find a line node in the 3d scene by index or name.
    /// </summary>
    /// <param name="options">A generic object lookup request against a scene or the generator runtime.</param>
    /// <returns>Find a line node in the 3d scene by index or name.</returns>
    public Line3dRuntime GetLine(RuntimeObjectLookupOptions options) => (Line3dRuntime)CreateValueClient("Line3d", (new Scene3dAPI(ClientSessions.Transport(ClientConfiguration), ClientSessions.Transport(ClientConfiguration), ClientConfiguration)).GetLine(new Model.RuntimeObjectLookupRequest(options.Index, options.Name, null, BindModel<Model.Scene3d>(this.RawValue))));

    /// <summary>
    /// Find a mesh node in the 3d scene by index or name.
    /// </summary>
    /// <returns>Find a mesh node in the 3d scene by index or name.</returns>
    public Mesh3dRuntime GetMesh() =>
        this.GetMesh(new RuntimeObjectLookupOptions {  });

    /// <summary>
    /// Find a mesh node in the 3d scene by index or name.
    /// </summary>
    /// <param name="Index">The object index to look up.</param>
    /// <returns>Find a mesh node in the 3d scene by index or name.</returns>
    public Mesh3dRuntime GetMesh(int? Index) =>
        this.GetMesh(new RuntimeObjectLookupOptions { Index = Index });

    /// <summary>
    /// Find a mesh node in the 3d scene by index or name.
    /// </summary>
    /// <param name="Index">The object index to look up.</param>
    /// <param name="Name">The object name to look up.</param>
    /// <returns>Find a mesh node in the 3d scene by index or name.</returns>
    public Mesh3dRuntime GetMesh(int? Index, string Name) =>
        this.GetMesh(new RuntimeObjectLookupOptions { Index = Index, Name = Name });

    /// <summary>
    /// Find a mesh node in the 3d scene by index or name.
    /// </summary>
    /// <param name="options">A generic object lookup request against a scene or the generator runtime.</param>
    /// <returns>Find a mesh node in the 3d scene by index or name.</returns>
    public Mesh3dRuntime GetMesh(RuntimeObjectLookupOptions options) => (Mesh3dRuntime)CreateValueClient("Mesh3d", (new Scene3dAPI(ClientSessions.Transport(ClientConfiguration), ClientSessions.Transport(ClientConfiguration), ClientConfiguration)).GetMesh(new Model.RuntimeObjectLookupRequest(options.Index, options.Name, null, BindModel<Model.Scene3d>(this.RawValue))));

    /// <summary>
    /// Find a node in the 3d scene by index or name.
    /// </summary>
    /// <returns>Find a node in the 3d scene by index or name.</returns>
    public Node3dRuntime GetNode() =>
        this.GetNode(new RuntimeObjectLookupOptions {  });

    /// <summary>
    /// Find a node in the 3d scene by index or name.
    /// </summary>
    /// <param name="Index">The object index to look up.</param>
    /// <returns>Find a node in the 3d scene by index or name.</returns>
    public Node3dRuntime GetNode(int? Index) =>
        this.GetNode(new RuntimeObjectLookupOptions { Index = Index });

    /// <summary>
    /// Find a node in the 3d scene by index or name.
    /// </summary>
    /// <param name="Index">The object index to look up.</param>
    /// <param name="Name">The object name to look up.</param>
    /// <returns>Find a node in the 3d scene by index or name.</returns>
    public Node3dRuntime GetNode(int? Index, string Name) =>
        this.GetNode(new RuntimeObjectLookupOptions { Index = Index, Name = Name });

    /// <summary>
    /// Find a node in the 3d scene by index or name.
    /// </summary>
    /// <param name="options">A generic object lookup request against a scene or the generator runtime.</param>
    /// <returns>Find a node in the 3d scene by index or name.</returns>
    public Node3dRuntime GetNode(RuntimeObjectLookupOptions options) => (Node3dRuntime)CreateValueClient("Node3d", (new Scene3dAPI(ClientSessions.Transport(ClientConfiguration), ClientSessions.Transport(ClientConfiguration), ClientConfiguration)).GetNode(new Model.RuntimeObjectLookupRequest(options.Index, options.Name, null, BindModel<Model.Scene3d>(this.RawValue))));

    /// <summary>
    /// Find a sprite node in the 3d scene by index or name.
    /// </summary>
    /// <returns>Find a sprite node in the 3d scene by index or name.</returns>
    public Sprite3dRuntime GetSprite() =>
        this.GetSprite(new RuntimeObjectLookupOptions {  });

    /// <summary>
    /// Find a sprite node in the 3d scene by index or name.
    /// </summary>
    /// <param name="Index">The object index to look up.</param>
    /// <returns>Find a sprite node in the 3d scene by index or name.</returns>
    public Sprite3dRuntime GetSprite(int? Index) =>
        this.GetSprite(new RuntimeObjectLookupOptions { Index = Index });

    /// <summary>
    /// Find a sprite node in the 3d scene by index or name.
    /// </summary>
    /// <param name="Index">The object index to look up.</param>
    /// <param name="Name">The object name to look up.</param>
    /// <returns>Find a sprite node in the 3d scene by index or name.</returns>
    public Sprite3dRuntime GetSprite(int? Index, string Name) =>
        this.GetSprite(new RuntimeObjectLookupOptions { Index = Index, Name = Name });

    /// <summary>
    /// Find a sprite node in the 3d scene by index or name.
    /// </summary>
    /// <param name="options">A generic object lookup request against a scene or the generator runtime.</param>
    /// <returns>Find a sprite node in the 3d scene by index or name.</returns>
    public Sprite3dRuntime GetSprite(RuntimeObjectLookupOptions options) => (Sprite3dRuntime)CreateValueClient("Sprite3d", (new Scene3dAPI(ClientSessions.Transport(ClientConfiguration), ClientSessions.Transport(ClientConfiguration), ClientConfiguration)).GetSprite(new Model.RuntimeObjectLookupRequest(options.Index, options.Name, null, BindModel<Model.Scene3d>(this.RawValue))));

    /// <summary>
    /// Find a triangle node in the 3d scene by index or name.
    /// </summary>
    /// <returns>Find a triangle node in the 3d scene by index or name.</returns>
    public Triangle3dRuntime GetTriangle() =>
        this.GetTriangle(new RuntimeObjectLookupOptions {  });

    /// <summary>
    /// Find a triangle node in the 3d scene by index or name.
    /// </summary>
    /// <param name="Index">The object index to look up.</param>
    /// <returns>Find a triangle node in the 3d scene by index or name.</returns>
    public Triangle3dRuntime GetTriangle(int? Index) =>
        this.GetTriangle(new RuntimeObjectLookupOptions { Index = Index });

    /// <summary>
    /// Find a triangle node in the 3d scene by index or name.
    /// </summary>
    /// <param name="Index">The object index to look up.</param>
    /// <param name="Name">The object name to look up.</param>
    /// <returns>Find a triangle node in the 3d scene by index or name.</returns>
    public Triangle3dRuntime GetTriangle(int? Index, string Name) =>
        this.GetTriangle(new RuntimeObjectLookupOptions { Index = Index, Name = Name });

    /// <summary>
    /// Find a triangle node in the 3d scene by index or name.
    /// </summary>
    /// <param name="options">A generic object lookup request against a scene or the generator runtime.</param>
    /// <returns>Find a triangle node in the 3d scene by index or name.</returns>
    public Triangle3dRuntime GetTriangle(RuntimeObjectLookupOptions options) => (Triangle3dRuntime)CreateValueClient("Triangle3d", (new Scene3dAPI(ClientSessions.Transport(ClientConfiguration), ClientSessions.Transport(ClientConfiguration), ClientConfiguration)).GetTriangle(new Model.RuntimeObjectLookupRequest(options.Index, options.Name, null, BindModel<Model.Scene3d>(this.RawValue))));

    /// <summary>
    /// Return the 3d scene's identity, root, timeline and bake information.
    /// </summary>
    /// <returns>Return the 3d scene's identity, root, timeline and bake information.</returns>
    public Model.Scene3dInfo Info() => (new Scene3dAPI(ClientSessions.Transport(ClientConfiguration), ClientSessions.Transport(ClientConfiguration), ClientConfiguration)).Info(new Model.Scene3dRequest(BindModel<Model.Scene3d>(this.RawValue)));

    /// <summary>
    /// Sample the 3d scene's opacity at a time.
    /// </summary>
    /// <param name="Time">The sample time in milliseconds.</param>
    /// <returns>Sample the 3d scene's opacity at a time.</returns>
    public double OpacityAt(double Time) =>
        this.OpacityAt(new Scene3dStateOptions { Time = Time });

    /// <summary>
    /// Sample the 3d scene's opacity at a time.
    /// </summary>
    /// <param name="options">A 3D scene sampling request.</param>
    /// <returns>Sample the 3d scene's opacity at a time.</returns>
    public double OpacityAt(Scene3dStateOptions options) => (new Scene3dAPI(ClientSessions.Transport(ClientConfiguration), ClientSessions.Transport(ClientConfiguration), ClientConfiguration)).OpacityAt(new Model.Scene3dStateRequest(BindModel<Model.Scene3d>(this.RawValue), options.Time)).Value;

    /// <summary>
    /// Sample the 3d scene's position at a time.
    /// </summary>
    /// <param name="Time">The sample time in milliseconds.</param>
    /// <returns>Sample the 3d scene's position at a time.</returns>
    public Model.Vector3 PositionAt(double Time) =>
        this.PositionAt(new Scene3dStateOptions { Time = Time });

    /// <summary>
    /// Sample the 3d scene's position at a time.
    /// </summary>
    /// <param name="options">A 3D scene sampling request.</param>
    /// <returns>Sample the 3d scene's position at a time.</returns>
    public Model.Vector3 PositionAt(Scene3dStateOptions options) => (new Scene3dAPI(ClientSessions.Transport(ClientConfiguration), ClientSessions.Transport(ClientConfiguration), ClientConfiguration)).PositionAt(new Model.Scene3dStateRequest(BindModel<Model.Scene3d>(this.RawValue), options.Time)).Value;

    /// <summary>
    /// Sample the 3d scene's rotation at a time.
    /// </summary>
    /// <param name="Time">The sample time in milliseconds.</param>
    /// <returns>Sample the 3d scene's rotation at a time.</returns>
    public Model.Vector3 RotationAt(double Time) =>
        this.RotationAt(new Scene3dStateOptions { Time = Time });

    /// <summary>
    /// Sample the 3d scene's rotation at a time.
    /// </summary>
    /// <param name="options">A 3D scene sampling request.</param>
    /// <returns>Sample the 3d scene's rotation at a time.</returns>
    public Model.Vector3 RotationAt(Scene3dStateOptions options) => (new Scene3dAPI(ClientSessions.Transport(ClientConfiguration), ClientSessions.Transport(ClientConfiguration), ClientConfiguration)).RotationAt(new Model.Scene3dStateRequest(BindModel<Model.Scene3d>(this.RawValue), options.Time)).Value;

    /// <summary>
    /// Sample the 3d scene's scale at a time.
    /// </summary>
    /// <param name="Time">The sample time in milliseconds.</param>
    /// <returns>Sample the 3d scene's scale at a time.</returns>
    public Model.Vector3 ScaleAt(double Time) =>
        this.ScaleAt(new Scene3dStateOptions { Time = Time });

    /// <summary>
    /// Sample the 3d scene's scale at a time.
    /// </summary>
    /// <param name="options">A 3D scene sampling request.</param>
    /// <returns>Sample the 3d scene's scale at a time.</returns>
    public Model.Vector3 ScaleAt(Scene3dStateOptions options) => (new Scene3dAPI(ClientSessions.Transport(ClientConfiguration), ClientSessions.Transport(ClientConfiguration), ClientConfiguration)).ScaleAt(new Model.Scene3dStateRequest(BindModel<Model.Scene3d>(this.RawValue), options.Time)).Value;

    /// <summary>
    /// Sample the 3d scene's state at a time.
    /// </summary>
    /// <param name="Time">The sample time in milliseconds.</param>
    /// <returns>Sample the 3d scene's state at a time.</returns>
    public Model.Scene3dState StateAt(double Time) =>
        this.StateAt(new Scene3dStateOptions { Time = Time });

    /// <summary>
    /// Sample the 3d scene's state at a time.
    /// </summary>
    /// <param name="options">A 3D scene sampling request.</param>
    /// <returns>Sample the 3d scene's state at a time.</returns>
    public Model.Scene3dState StateAt(Scene3dStateOptions options) => (new Scene3dAPI(ClientSessions.Transport(ClientConfiguration), ClientSessions.Transport(ClientConfiguration), ClientConfiguration)).StateAt(new Model.Scene3dStateRequest(BindModel<Model.Scene3d>(this.RawValue), options.Time));

    /// <summary>
    /// Sample the 3d scene's world color at a time.
    /// </summary>
    /// <param name="Time">The sample time in milliseconds.</param>
    /// <returns>Sample the 3d scene's world color at a time.</returns>
    public Model.Color4 WorldColorAt(double Time) =>
        this.WorldColorAt(new Scene3dStateOptions { Time = Time });

    /// <summary>
    /// Sample the 3d scene's world color at a time.
    /// </summary>
    /// <param name="options">A 3D scene sampling request.</param>
    /// <returns>Sample the 3d scene's world color at a time.</returns>
    public Model.Color4 WorldColorAt(Scene3dStateOptions options) => (new Scene3dAPI(ClientSessions.Transport(ClientConfiguration), ClientSessions.Transport(ClientConfiguration), ClientConfiguration)).WorldColorAt(new Model.Scene3dStateRequest(BindModel<Model.Scene3d>(this.RawValue), options.Time)).Value;

    /// <summary>
    /// Sample the 3d scene's world opacity at a time.
    /// </summary>
    /// <param name="Time">The sample time in milliseconds.</param>
    /// <returns>Sample the 3d scene's world opacity at a time.</returns>
    public double WorldOpacityAt(double Time) =>
        this.WorldOpacityAt(new Scene3dStateOptions { Time = Time });

    /// <summary>
    /// Sample the 3d scene's world opacity at a time.
    /// </summary>
    /// <param name="options">A 3D scene sampling request.</param>
    /// <returns>Sample the 3d scene's world opacity at a time.</returns>
    public double WorldOpacityAt(Scene3dStateOptions options) => (new Scene3dAPI(ClientSessions.Transport(ClientConfiguration), ClientSessions.Transport(ClientConfiguration), ClientConfiguration)).WorldOpacityAt(new Model.Scene3dStateRequest(BindModel<Model.Scene3d>(this.RawValue), options.Time)).Value;

    /// <summary>
    /// Sample the 3d scene's world position at a time.
    /// </summary>
    /// <param name="Time">The sample time in milliseconds.</param>
    /// <returns>Sample the 3d scene's world position at a time.</returns>
    public Model.Vector3 WorldPositionAt(double Time) =>
        this.WorldPositionAt(new Scene3dStateOptions { Time = Time });

    /// <summary>
    /// Sample the 3d scene's world position at a time.
    /// </summary>
    /// <param name="options">A 3D scene sampling request.</param>
    /// <returns>Sample the 3d scene's world position at a time.</returns>
    public Model.Vector3 WorldPositionAt(Scene3dStateOptions options) => (new Scene3dAPI(ClientSessions.Transport(ClientConfiguration), ClientSessions.Transport(ClientConfiguration), ClientConfiguration)).WorldPositionAt(new Model.Scene3dStateRequest(BindModel<Model.Scene3d>(this.RawValue), options.Time)).Value;

    /// <summary>
    /// Sample the 3d scene's world rotation at a time.
    /// </summary>
    /// <param name="Time">The sample time in milliseconds.</param>
    /// <returns>Sample the 3d scene's world rotation at a time.</returns>
    public Model.Vector3 WorldRotationAt(double Time) =>
        this.WorldRotationAt(new Scene3dStateOptions { Time = Time });

    /// <summary>
    /// Sample the 3d scene's world rotation at a time.
    /// </summary>
    /// <param name="options">A 3D scene sampling request.</param>
    /// <returns>Sample the 3d scene's world rotation at a time.</returns>
    public Model.Vector3 WorldRotationAt(Scene3dStateOptions options) => (new Scene3dAPI(ClientSessions.Transport(ClientConfiguration), ClientSessions.Transport(ClientConfiguration), ClientConfiguration)).WorldRotationAt(new Model.Scene3dStateRequest(BindModel<Model.Scene3d>(this.RawValue), options.Time)).Value;

    /// <summary>
    /// Sample the 3d scene's world scale at a time.
    /// </summary>
    /// <param name="Time">The sample time in milliseconds.</param>
    /// <returns>Sample the 3d scene's world scale at a time.</returns>
    public Model.Vector3 WorldScaleAt(double Time) =>
        this.WorldScaleAt(new Scene3dStateOptions { Time = Time });

    /// <summary>
    /// Sample the 3d scene's world scale at a time.
    /// </summary>
    /// <param name="options">A 3D scene sampling request.</param>
    /// <returns>Sample the 3d scene's world scale at a time.</returns>
    public Model.Vector3 WorldScaleAt(Scene3dStateOptions options) => (new Scene3dAPI(ClientSessions.Transport(ClientConfiguration), ClientSessions.Transport(ClientConfiguration), ClientConfiguration)).WorldScaleAt(new Model.Scene3dStateRequest(BindModel<Model.Scene3d>(this.RawValue), options.Time)).Value;
}
