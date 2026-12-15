#nullable disable
using System;
using tochiRes.osbTK.Api;
using tochiRes.osbTK.Client;
using tochiRes.osbTK.Model;
using Model = tochiRes.osbTK.Model;


namespace tochiRes.osbTK.Client.Base.Runtime;

/// <summary>
/// The abstract OsbClient `Scene2d` base client.
/// </summary>
public abstract class Scene2d : IDisposable
{
    private readonly Scene2dAPI api;

    /// <summary>
    /// Creates a new abstract `Scene2d` base client.
    /// </summary>
    protected Scene2d(Scene2dAPI api)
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
    /// Select a 2D scene's active camera: the active-command camera with the largest index.
    /// </summary>
    /// <param name="Scene">The scene to inspect.</param>
    /// <returns>The active 2D scene camera selection</returns>
    public Model.ActiveItemResult ActiveCamera(Model.Scene2dInput Scene) =>
        this.ActiveCamera(new Scene2dActiveCameraOptions { Scene = Scene });

    /// <summary>
    /// Select a 2D scene's active camera: the active-command camera with the largest index.
    /// </summary>
    /// <param name="Scene">The scene to inspect.</param>
    /// <param name="Time">The query time in milliseconds (any time when omitted).</param>
    /// <returns>The active 2D scene camera selection</returns>
    public Model.ActiveItemResult ActiveCamera(Model.Scene2dInput Scene, double? Time) =>
        this.ActiveCamera(new Scene2dActiveCameraOptions { Scene = Scene, Time = Time });

    /// <summary>
    /// Select a 2D scene's active camera: the active-command camera with the largest index.
    /// </summary>
    /// <param name="options">Wire request for `Scene2d.activeCamera` with its payload fields.</param>
    /// <returns>The active 2D scene camera selection</returns>
    public Model.ActiveItemResult ActiveCamera(Scene2dActiveCameraOptions options) => api.ActiveCamera(new Model.Scene2dActiveCameraRequest(options.Scene, options.Time));

    /// <summary>
    /// Add a 2D camera node to a scene and return the updated scene.
    /// </summary>
    /// <param name="Camera">The camera to add.</param>
    /// <param name="Scene">The scene to update.</param>
    /// <returns>The scene with the camera added</returns>
    public Model.Scene2dInput AddCamera(Model.Camera2dInput Camera, Model.Scene2dInput Scene) =>
        this.AddCamera(new Scene2dAddCameraOptions { Camera = Camera, Scene = Scene });

    /// <summary>
    /// Add a 2D camera node to a scene and return the updated scene.
    /// </summary>
    /// <param name="options">Wire request for `Scene2d.addCamera` with its payload fields.</param>
    /// <returns>The scene with the camera added</returns>
    public Model.Scene2dInput AddCamera(Scene2dAddCameraOptions options) => api.AddCamera(new Model.Scene2dAddCameraRequest(options.Camera, options.Scene));

    /// <summary>
    /// Append a child node to a 2D scene and return the updated scene.
    /// </summary>
    /// <param name="Child">The node to append.</param>
    /// <param name="Scene">The scene to update.</param>
    /// <returns>The updated scene</returns>
    public Model.Scene2dInput AddChild(Model.Node2dInput Child, Model.Scene2dInput Scene) =>
        this.AddChild(new Scene2dAddChildOptions { Child = Child, Scene = Scene });

    /// <summary>
    /// Append a child node to a 2D scene and return the updated scene.
    /// </summary>
    /// <param name="options">A `Scene2d.addChild` request: append a node to a scene's root.</param>
    /// <returns>The updated scene</returns>
    public Model.Scene2dInput AddChild(Scene2dAddChildOptions options) => api.AddChild(new Model.Scene2dAddChildRequest(options.Child, options.Scene));

    /// <summary>
    /// Add a timeline context to a 2D scene and return the updated scene.
    /// </summary>
    /// <param name="Scene">The scene to update.</param>
    /// <param name="Timeline">The timeline to add.</param>
    /// <returns>The scene with the timeline added</returns>
    public Model.Scene2dInput AddTimeline(Model.Scene2dInput Scene, Model.TimelineContextInput Timeline) =>
        this.AddTimeline(new Scene2dAddTimelineOptions { Scene = Scene, Timeline = Timeline });

    /// <summary>
    /// Add a timeline context to a 2D scene and return the updated scene.
    /// </summary>
    /// <param name="options">Wire request for `Scene2d.addTimeline` with its payload fields.</param>
    /// <returns>The scene with the timeline added</returns>
    public Model.Scene2dInput AddTimeline(Scene2dAddTimelineOptions options) => api.AddTimeline(new Model.Scene2dAddTimelineRequest(options.Scene, options.Timeline));

    /// <summary>
    /// Create an empty 2D camera value for a 2D scene.
    /// </summary>
    /// <returns>A new 2D camera value</returns>
    public Model.Camera2dInput CreateCamera() => api.CreateCamera();

    /// <summary>
    /// Create a 2D group node for a scene with an optional layer and name.
    /// </summary>
    /// <returns>A new group node</returns>
    public Model.Node2dInput CreateNode() =>
        this.CreateNode(new Scene2dCreateNodeOptions {  });

    /// <summary>
    /// Create a 2D group node for a scene with an optional layer and name.
    /// </summary>
    /// <param name="Layer">The osu! layer this node writes to.</param>
    /// <returns>A new group node</returns>
    public Model.Node2dInput CreateNode(Model.OsbLayer? Layer) =>
        this.CreateNode(new Scene2dCreateNodeOptions { Layer = Layer });

    /// <summary>
    /// Create a 2D group node for a scene with an optional layer and name.
    /// </summary>
    /// <param name="Layer">The osu! layer this node writes to.</param>
    /// <param name="Name">A label for debugging.</param>
    /// <returns>A new group node</returns>
    public Model.Node2dInput CreateNode(Model.OsbLayer? Layer, string Name) =>
        this.CreateNode(new Scene2dCreateNodeOptions { Layer = Layer, Name = Name });

    /// <summary>
    /// Create a 2D group node for a scene with an optional layer and name.
    /// </summary>
    /// <param name="options">A `Scene2d.createNode` request: an empty group node.</param>
    /// <returns>A new group node</returns>
    public Model.Node2dInput CreateNode(Scene2dCreateNodeOptions options) => api.CreateNode(new Model.Scene2dCreateNodeRequest(options.Layer, options.Name));

    /// <summary>
    /// Bake a 2D scene of animated nodes into a storyboard model.
    /// </summary>
    /// <param name="Input">The 2D scene.</param>
    /// <returns>The baked 2D storyboard</returns>
    public Model.Storyboard Generate(Model.Scene2dInput Input) =>
        this.Generate(new Scene2dGenerateOptions { Input = Input });

    /// <summary>
    /// Bake a 2D scene of animated nodes into a storyboard model.
    /// </summary>
    /// <param name="options">A `Scene2d.generate` request: a plain 2D scene.</param>
    /// <returns>The baked 2D storyboard</returns>
    public Model.Storyboard Generate(Scene2dGenerateOptions options) => api.Generate(new Model.Scene2dGenerateRequest(options.Input));

    /// <summary>
    /// Return the 2D scene's keyframed time span.
    /// </summary>
    /// <param name="Scene">The scene to inspect.</param>
    /// <returns>The scene's keyframed span</returns>
    public Model.Scene2dTimeRangeResult TimeRange(Model.Scene2dInput Scene) =>
        this.TimeRange(new Scene2dTimeRangeOptions { Scene = Scene });

    /// <summary>
    /// Return the 2D scene's keyframed time span.
    /// </summary>
    /// <param name="options">A `Scene2d.timeRange` request: read a scene's keyframed span.</param>
    /// <returns>The scene's keyframed span</returns>
    public Model.Scene2dTimeRangeResult TimeRange(Scene2dTimeRangeOptions options) => api.TimeRange(new Model.Scene2dTimeRangeRequest(options.Scene));
}
