#nullable disable
using System;
using tochiRes.osbTK.Api;
using tochiRes.osbTK.Client;
using tochiRes.osbTK.Model;
using Model = tochiRes.osbTK.Model;


namespace tochiRes.osbTK.Client.Base.Runtime;

/// <summary>
/// The abstract OsbClient `Scene3d` base client.
/// </summary>
public abstract class Scene3d : IDisposable
{
    private readonly Scene3dAPI api;

    /// <summary>
    /// Creates a new abstract `Scene3d` base client.
    /// </summary>
    protected Scene3d(Scene3dAPI api)
    {
        this.api = api;
    }
    private IDisposable _clientLifetime;

    /// <summary>
    /// The client configuration used to construct child clients.
    /// </summary>
    protected Configuration ClientConfiguration { get; private set; }

    /// <summary>
    /// Whether <see cref="Dispose"/> has released this client's native bridge.
    /// </summary>
    public bool IsDisposed { get; private set; }

    /// <summary>
    /// Registers the bridge session owned by this client.
    /// </summary>
    protected void InitializeClient(Configuration configuration, IDisposable lifetime)
    {
        ClientConfiguration = configuration;
        _clientLifetime = lifetime;
    }

    /// <summary>
    /// Releases the client's native bridge.
    /// </summary>
    public void Dispose()
    {
        if (IsDisposed)
        {
            return;
        }
        IsDisposed = true;
        _clientLifetime?.Dispose();
        _clientLifetime = null!;
        GC.SuppressFinalize(this);
    }

    /// <summary>
    /// Select a 3D scene's active camera: the active-command camera with the largest index.
    /// </summary>
    /// <param name="Scene">The scene to inspect.</param>
    /// <returns>The active 3D scene camera selection</returns>
    public Model.ActiveItemResult ActiveCamera(Model.Scene3dInput Scene) =>
        this.ActiveCamera(new Scene3dActiveCameraOptions { Scene = Scene });

    /// <summary>
    /// Select a 3D scene's active camera: the active-command camera with the largest index.
    /// </summary>
    /// <param name="Scene">The scene to inspect.</param>
    /// <param name="Time">The query time in milliseconds (any time when omitted).</param>
    /// <returns>The active 3D scene camera selection</returns>
    public Model.ActiveItemResult ActiveCamera(Model.Scene3dInput Scene, double? Time) =>
        this.ActiveCamera(new Scene3dActiveCameraOptions { Scene = Scene, Time = Time });

    /// <summary>
    /// Select a 3D scene's active camera: the active-command camera with the largest index.
    /// </summary>
    /// <param name="options">Wire request for `Scene3d.activeCamera` with its payload fields.</param>
    /// <returns>The active 3D scene camera selection</returns>
    public Model.ActiveItemResult ActiveCamera(Scene3dActiveCameraOptions options) => api.ActiveCamera(new Model.Scene3dActiveCameraRequest(options.Scene, options.Time));

    /// <summary>
    /// Add a 3D camera node to a scene and return the updated scene.
    /// </summary>
    /// <param name="Camera">The camera to add.</param>
    /// <param name="Scene">The scene to update.</param>
    /// <returns>The scene with the camera added</returns>
    public Model.Scene3dInput AddCamera(Model.Camera3dInput Camera, Model.Scene3dInput Scene) =>
        this.AddCamera(new Scene3dAddCameraOptions { Camera = Camera, Scene = Scene });

    /// <summary>
    /// Add a 3D camera node to a scene and return the updated scene.
    /// </summary>
    /// <param name="options">Wire request for `Scene3d.addCamera` with its payload fields.</param>
    /// <returns>The scene with the camera added</returns>
    public Model.Scene3dInput AddCamera(Scene3dAddCameraOptions options) => api.AddCamera(new Model.Scene3dAddCameraRequest(options.Camera, options.Scene));

    /// <summary>
    /// Append a child node to a 3D scene and return the updated scene.
    /// </summary>
    /// <param name="Child">The node to append.</param>
    /// <param name="Scene">The scene to update.</param>
    /// <returns>The updated scene</returns>
    public Model.Scene3dInput AddChild(Model.Node3dInput Child, Model.Scene3dInput Scene) =>
        this.AddChild(new Scene3dAddChildOptions { Child = Child, Scene = Scene });

    /// <summary>
    /// Append a child node to a 3D scene and return the updated scene.
    /// </summary>
    /// <param name="options">A `Scene3d.addChild` request: append a node to a scene's root list.</param>
    /// <returns>The updated scene</returns>
    public Model.Scene3dInput AddChild(Scene3dAddChildOptions options) => api.AddChild(new Model.Scene3dAddChildRequest(options.Child, options.Scene));

    /// <summary>
    /// Add a timeline context to a 3D scene and return the updated scene.
    /// </summary>
    /// <param name="Scene">The scene to update.</param>
    /// <param name="Timeline">The timeline to add.</param>
    /// <returns>The scene with the timeline added</returns>
    public Model.Scene3dInput AddTimeline(Model.Scene3dInput Scene, Model.TimelineContextInput Timeline) =>
        this.AddTimeline(new Scene3dAddTimelineOptions { Scene = Scene, Timeline = Timeline });

    /// <summary>
    /// Add a timeline context to a 3D scene and return the updated scene.
    /// </summary>
    /// <param name="options">Wire request for `Scene3d.addTimeline` with its payload fields.</param>
    /// <returns>The scene with the timeline added</returns>
    public Model.Scene3dInput AddTimeline(Scene3dAddTimelineOptions options) => api.AddTimeline(new Model.Scene3dAddTimelineRequest(options.Scene, options.Timeline));

    /// <summary>
    /// Create an empty 3D camera value of the requested kind.
    /// </summary>
    /// <returns>A new 3D camera value</returns>
    public Model.Camera3dInput CreateCamera() =>
        this.CreateCamera(new Camera3dCreateOptions {  });

    /// <summary>
    /// Create an empty 3D camera value of the requested kind.
    /// </summary>
    /// <param name="Kind">The camera projection (default perspective).</param>
    /// <returns>A new 3D camera value</returns>
    public Model.Camera3dInput CreateCamera(Model.Camera3dKind? Kind) =>
        this.CreateCamera(new Camera3dCreateOptions { Kind = Kind });

    /// <summary>
    /// Create an empty 3D camera value of the requested kind.
    /// </summary>
    /// <param name="options">Create an empty 3D camera value of the requested kind.</param>
    /// <returns>A new 3D camera value</returns>
    public Model.Camera3dInput CreateCamera(Camera3dCreateOptions options) => api.CreateCamera(new Model.Camera3dCreateRequest(options.Kind));

    /// <summary>
    /// Create a 3D line node for a scene with optional thickness and bitmap size.
    /// </summary>
    /// <param name="TexturePath">The line texture path.</param>
    /// <returns>A new 3D line node</returns>
    public Model.Node3dInput CreateLine(string TexturePath) =>
        this.CreateLine(new Line3dCreateOptions { TexturePath = TexturePath });

    /// <summary>
    /// Create a 3D line node for a scene with optional thickness and bitmap size.
    /// </summary>
    /// <param name="TexturePath">The line texture path.</param>
    /// <param name="BitmapSize">The texture size used for scale conversion.</param>
    /// <returns>A new 3D line node</returns>
    public Model.Node3dInput CreateLine(string TexturePath, List<double> BitmapSize) =>
        this.CreateLine(new Line3dCreateOptions { TexturePath = TexturePath, BitmapSize = BitmapSize });

    /// <summary>
    /// Create a 3D line node for a scene with optional thickness and bitmap size.
    /// </summary>
    /// <param name="TexturePath">The line texture path.</param>
    /// <param name="BitmapSize">The texture size used for scale conversion.</param>
    /// <param name="Name">An optional line node name for generator lookups.</param>
    /// <returns>A new 3D line node</returns>
    public Model.Node3dInput CreateLine(string TexturePath, List<double> BitmapSize, string Name) =>
        this.CreateLine(new Line3dCreateOptions { TexturePath = TexturePath, BitmapSize = BitmapSize, Name = Name });

    /// <summary>
    /// Create a 3D line node for a scene with optional thickness and bitmap size.
    /// </summary>
    /// <param name="TexturePath">The line texture path.</param>
    /// <param name="BitmapSize">The texture size used for scale conversion.</param>
    /// <param name="Name">An optional line node name for generator lookups.</param>
    /// <param name="Origin">The line anchor origin id (`0..8`).</param>
    /// <returns>A new 3D line node</returns>
    public Model.Node3dInput CreateLine(string TexturePath, List<double> BitmapSize, string Name, int? Origin) =>
        this.CreateLine(new Line3dCreateOptions { TexturePath = TexturePath, BitmapSize = BitmapSize, Name = Name, Origin = Origin });

    /// <summary>
    /// Create a 3D line node for a scene with optional thickness and bitmap size.
    /// </summary>
    /// <param name="options">Create a 3D line node referencing a line texture with optional origin and bitmap size.</param>
    /// <returns>A new 3D line node</returns>
    public Model.Node3dInput CreateLine(Line3dCreateOptions options) => api.CreateLine(new Model.Line3dCreateRequest(options.BitmapSize, options.Name, options.Origin, options.TexturePath));

    /// <summary>
    /// Create a 3D mesh node for a scene with optional texture and bitmap size.
    /// </summary>
    /// <returns>A new 3D mesh node</returns>
    public Model.Node3dInput CreateMesh() =>
        this.CreateMesh(new Mesh3dCreateOptions {  });

    /// <summary>
    /// Create a 3D mesh node for a scene with optional texture and bitmap size.
    /// </summary>
    /// <param name="Name">A label for debugging.</param>
    /// <returns>A new 3D mesh node</returns>
    public Model.Node3dInput CreateMesh(string Name) =>
        this.CreateMesh(new Mesh3dCreateOptions { Name = Name });

    /// <summary>
    /// Create a 3D mesh node for a scene with optional texture and bitmap size.
    /// </summary>
    /// <param name="options">Create a 3D mesh node with optional name, texture, origin and bitmap size.</param>
    /// <returns>A new 3D mesh node</returns>
    public Model.Node3dInput CreateMesh(Mesh3dCreateOptions options) => api.CreateMesh(new Model.Mesh3dCreateRequest(options.Name));

    /// <summary>
    /// Create an empty 3D group node for a scene with optional layer and name.
    /// </summary>
    /// <returns>A new 3D node</returns>
    public Model.Node3dInput CreateNode() =>
        this.CreateNode(new Node3dCreateOptions {  });

    /// <summary>
    /// Create an empty 3D group node for a scene with optional layer and name.
    /// </summary>
    /// <param name="Layer">The osu! layer this node writes to.</param>
    /// <returns>A new 3D node</returns>
    public Model.Node3dInput CreateNode(Model.OsbLayer? Layer) =>
        this.CreateNode(new Node3dCreateOptions { Layer = Layer });

    /// <summary>
    /// Create an empty 3D group node for a scene with optional layer and name.
    /// </summary>
    /// <param name="Layer">The osu! layer this node writes to.</param>
    /// <param name="Name">A label for debugging.</param>
    /// <returns>A new 3D node</returns>
    public Model.Node3dInput CreateNode(Model.OsbLayer? Layer, string Name) =>
        this.CreateNode(new Node3dCreateOptions { Layer = Layer, Name = Name });

    /// <summary>
    /// Create an empty 3D group node for a scene with optional layer and name.
    /// </summary>
    /// <param name="options">A `Node3d.create` request: an empty group node.</param>
    /// <returns>A new 3D node</returns>
    public Model.Node3dInput CreateNode(Node3dCreateOptions options) => api.CreateNode(new Model.Node3dCreateRequest(options.Layer, options.Name));

    /// <summary>
    /// Create a 3D triangle node for a scene with a texture path and optional origin.
    /// </summary>
    /// <param name="TexturePath">The triangle texture path.</param>
    /// <returns>A new 3D triangle node</returns>
    public Model.Node3dInput CreateTriangle(string TexturePath) =>
        this.CreateTriangle(new Triangle3dCreateOptions { TexturePath = TexturePath });

    /// <summary>
    /// Create a 3D triangle node for a scene with a texture path and optional origin.
    /// </summary>
    /// <param name="TexturePath">The triangle texture path.</param>
    /// <param name="BitmapSize">The texture size used for scale conversion.</param>
    /// <returns>A new 3D triangle node</returns>
    public Model.Node3dInput CreateTriangle(string TexturePath, List<double> BitmapSize) =>
        this.CreateTriangle(new Triangle3dCreateOptions { TexturePath = TexturePath, BitmapSize = BitmapSize });

    /// <summary>
    /// Create a 3D triangle node for a scene with a texture path and optional origin.
    /// </summary>
    /// <param name="TexturePath">The triangle texture path.</param>
    /// <param name="BitmapSize">The texture size used for scale conversion.</param>
    /// <param name="Name">An optional triangle node name for generator lookups.</param>
    /// <returns>A new 3D triangle node</returns>
    public Model.Node3dInput CreateTriangle(string TexturePath, List<double> BitmapSize, string Name) =>
        this.CreateTriangle(new Triangle3dCreateOptions { TexturePath = TexturePath, BitmapSize = BitmapSize, Name = Name });

    /// <summary>
    /// Create a 3D triangle node for a scene with a texture path and optional origin.
    /// </summary>
    /// <param name="TexturePath">The triangle texture path.</param>
    /// <param name="BitmapSize">The texture size used for scale conversion.</param>
    /// <param name="Name">An optional triangle node name for generator lookups.</param>
    /// <param name="Origin">The triangle anchor origin id (`0..8`).</param>
    /// <returns>A new 3D triangle node</returns>
    public Model.Node3dInput CreateTriangle(string TexturePath, List<double> BitmapSize, string Name, int? Origin) =>
        this.CreateTriangle(new Triangle3dCreateOptions { TexturePath = TexturePath, BitmapSize = BitmapSize, Name = Name, Origin = Origin });

    /// <summary>
    /// Create a 3D triangle node for a scene with a texture path and optional origin.
    /// </summary>
    /// <param name="options">Create a 3D triangle node with optional texture, origin and bitmap size.</param>
    /// <returns>A new 3D triangle node</returns>
    public Model.Node3dInput CreateTriangle(Triangle3dCreateOptions options) => api.CreateTriangle(new Model.Triangle3dCreateRequest(options.BitmapSize, options.Name, options.Origin, options.TexturePath));

    /// <summary>
    /// Bake a 3D scene into a storyboard model with resolved command spans.
    /// </summary>
    /// <param name="Input">The 3D scene.</param>
    /// <returns>Baked command spans</returns>
    public Model.BakedStoryboard Generate(Model.Scene3dInput Input) =>
        this.Generate(new Scene3dGenerateOptions { Input = Input });

    /// <summary>
    /// Bake a 3D scene into a storyboard model with resolved command spans.
    /// </summary>
    /// <param name="options">A `Scene3d.generate` request: a plain 3D scene.</param>
    /// <returns>Baked command spans</returns>
    public Model.BakedStoryboard Generate(Scene3dGenerateOptions options) => api.Generate(new Model.Scene3dGenerateRequest(options.Input));

    /// <summary>
    /// Return the 3D scene's keyframed time span.
    /// </summary>
    /// <param name="Scene">The scene to inspect.</param>
    /// <returns>The scene's keyframed span</returns>
    public Model.Scene3dTimeRangeResult TimeRange(Model.Scene3dInput Scene) =>
        this.TimeRange(new Scene3dTimeRangeOptions { Scene = Scene });

    /// <summary>
    /// Return the 3D scene's keyframed time span.
    /// </summary>
    /// <param name="options">A `Scene3d.timeRange` request: read a scene's keyframed span.</param>
    /// <returns>The scene's keyframed span</returns>
    public Model.Scene3dTimeRangeResult TimeRange(Scene3dTimeRangeOptions options) => api.TimeRange(new Model.Scene3dTimeRangeRequest(options.Scene));
}
