#nullable disable
using System;
using tochiRes.osbTK.Api;
using tochiRes.osbTK.Client;
using tochiRes.osbTK.Model;
using Model = tochiRes.osbTK.Model;


namespace tochiRes.osbTK.Client.Base.Runtime;

/// <summary>
/// The stateless OsbClient `Scene3d` base client.
/// </summary>
public class Scene3d
{
    /// <summary>The shared stateless native bridge configuration.</summary>
    protected static Configuration Configuration => ClientSessions.StatelessConfiguration;

    /// <summary>The generated `Scene3d` API client bound to the stateless native bridge.</summary>
    protected static Scene3dAPI Api =>
        new Scene3dAPI(ClientSessions.StatelessTransport, ClientSessions.StatelessTransport, Configuration);

    /// <summary>
    /// Select a 3D scene's active camera: the active-command camera with the largest index.
    /// </summary>
    /// <param name="Scene">The scene to inspect.</param>
    /// <returns>The active 3D scene camera selection</returns>
    public static Model.ActiveItemResult ActiveCamera(Model.Scene3d Scene) =>
        ActiveCamera(new Scene3dActiveCameraOptions { Scene = Scene });

    /// <summary>
    /// Select a 3D scene's active camera: the active-command camera with the largest index.
    /// </summary>
    /// <param name="Scene">The scene to inspect.</param>
    /// <param name="Time">The query time in milliseconds (any time when omitted).</param>
    /// <returns>The active 3D scene camera selection</returns>
    public static Model.ActiveItemResult ActiveCamera(Model.Scene3d Scene, double? Time) =>
        ActiveCamera(new Scene3dActiveCameraOptions { Scene = Scene, Time = Time });

    /// <summary>
    /// Select a 3D scene's active camera: the active-command camera with the largest index.
    /// </summary>
    /// <param name="options">Wire request for `Scene3d.activeCamera` with its payload fields.</param>
    /// <returns>The active 3D scene camera selection</returns>
    public static Model.ActiveItemResult ActiveCamera(Scene3dActiveCameraOptions options) => Api.ActiveCamera(new Model.Scene3dActiveCameraRequest(options.Scene, options.Time));

    /// <summary>
    /// Add a 3D camera node to a scene and return the updated scene.
    /// </summary>
    /// <param name="Camera">The camera to add.</param>
    /// <param name="Scene">The scene to update.</param>
    /// <returns>The scene with the camera added</returns>
    public static Model.Scene3d AddCamera(Model.Camera3d Camera, Model.Scene3d Scene) =>
        AddCamera(new Scene3dAddCameraOptions { Camera = Camera, Scene = Scene });

    /// <summary>
    /// Add a 3D camera node to a scene and return the updated scene.
    /// </summary>
    /// <param name="options">Wire request for `Scene3d.addCamera` with its payload fields.</param>
    /// <returns>The scene with the camera added</returns>
    public static Model.Scene3d AddCamera(Scene3dAddCameraOptions options) => Api.AddCamera(new Model.Scene3dAddCameraRequest(options.Camera, options.Scene));

    /// <summary>
    /// Append a child node to a 3D scene and return the updated scene.
    /// </summary>
    /// <param name="Child">The node to append.</param>
    /// <param name="Scene">The scene to update.</param>
    /// <returns>The updated scene</returns>
    public static Model.Scene3d AddChild(Model.Node3d Child, Model.Scene3d Scene) =>
        AddChild(new Scene3dAddChildOptions { Child = Child, Scene = Scene });

    /// <summary>
    /// Append a child node to a 3D scene and return the updated scene.
    /// </summary>
    /// <param name="options">A `Scene3d.addChild` request: append a node to a scene's root list.</param>
    /// <returns>The updated scene</returns>
    public static Model.Scene3d AddChild(Scene3dAddChildOptions options) => Api.AddChild(new Model.Scene3dAddChildRequest(options.Child, options.Scene));

    /// <summary>
    /// Add a timeline context to a 3D scene and return the updated scene.
    /// </summary>
    /// <param name="Scene">The scene to update.</param>
    /// <param name="Timeline">The timeline to add.</param>
    /// <returns>The scene with the timeline added</returns>
    public static Model.Scene3d AddTimeline(Model.Scene3d Scene, Model.TimelineContext Timeline) =>
        AddTimeline(new Scene3dAddTimelineOptions { Scene = Scene, Timeline = Timeline });

    /// <summary>
    /// Add a timeline context to a 3D scene and return the updated scene.
    /// </summary>
    /// <param name="options">Wire request for `Scene3d.addTimeline` with its payload fields.</param>
    /// <returns>The scene with the timeline added</returns>
    public static Model.Scene3d AddTimeline(Scene3dAddTimelineOptions options) => Api.AddTimeline(new Model.Scene3dAddTimelineRequest(options.Scene, options.Timeline));

    /// <summary>
    /// Create an empty 3D camera value of the requested kind.
    /// </summary>
    /// <returns>A new 3D camera value</returns>
    public static Model.Camera3d CreateCamera() =>
        CreateCamera(new Camera3dCreateOptions {  });

    /// <summary>
    /// Create an empty 3D camera value of the requested kind.
    /// </summary>
    /// <param name="Kind">The camera projection (default perspective).</param>
    /// <returns>A new 3D camera value</returns>
    public static Model.Camera3d CreateCamera(Model.Camera3dKind? Kind) =>
        CreateCamera(new Camera3dCreateOptions { Kind = Kind });

    /// <summary>
    /// Create an empty 3D camera value of the requested kind.
    /// </summary>
    /// <param name="options">Create an empty 3D camera value of the requested kind.</param>
    /// <returns>A new 3D camera value</returns>
    public static Model.Camera3d CreateCamera(Camera3dCreateOptions options) => Api.CreateCamera(new Model.Camera3dCreateRequest(options.Kind));

    /// <summary>
    /// Create a 3D line node for a scene with optional thickness and bitmap size.
    /// </summary>
    /// <param name="TexturePath">The line texture path.</param>
    /// <returns>A new 3D line node</returns>
    public static Model.Node3d CreateLine(string TexturePath) =>
        CreateLine(new Line3dCreateOptions { TexturePath = TexturePath });

    /// <summary>
    /// Create a 3D line node for a scene with optional thickness and bitmap size.
    /// </summary>
    /// <param name="TexturePath">The line texture path.</param>
    /// <param name="BitmapSize">The texture size used for scale conversion.</param>
    /// <returns>A new 3D line node</returns>
    public static Model.Node3d CreateLine(string TexturePath, List<double> BitmapSize) =>
        CreateLine(new Line3dCreateOptions { TexturePath = TexturePath, BitmapSize = BitmapSize });

    /// <summary>
    /// Create a 3D line node for a scene with optional thickness and bitmap size.
    /// </summary>
    /// <param name="TexturePath">The line texture path.</param>
    /// <param name="BitmapSize">The texture size used for scale conversion.</param>
    /// <param name="Name">An optional line node name for generator lookups.</param>
    /// <returns>A new 3D line node</returns>
    public static Model.Node3d CreateLine(string TexturePath, List<double> BitmapSize, string Name) =>
        CreateLine(new Line3dCreateOptions { TexturePath = TexturePath, BitmapSize = BitmapSize, Name = Name });

    /// <summary>
    /// Create a 3D line node for a scene with optional thickness and bitmap size.
    /// </summary>
    /// <param name="TexturePath">The line texture path.</param>
    /// <param name="BitmapSize">The texture size used for scale conversion.</param>
    /// <param name="Name">An optional line node name for generator lookups.</param>
    /// <param name="Origin">The line anchor origin id (`0..8`).</param>
    /// <returns>A new 3D line node</returns>
    public static Model.Node3d CreateLine(string TexturePath, List<double> BitmapSize, string Name, int? Origin) =>
        CreateLine(new Line3dCreateOptions { TexturePath = TexturePath, BitmapSize = BitmapSize, Name = Name, Origin = Origin });

    /// <summary>
    /// Create a 3D line node for a scene with optional thickness and bitmap size.
    /// </summary>
    /// <param name="options">Create a 3D line node referencing a line texture with optional origin and bitmap size.</param>
    /// <returns>A new 3D line node</returns>
    public static Model.Node3d CreateLine(Line3dCreateOptions options) => Api.CreateLine(new Model.Line3dCreateRequest(options.BitmapSize, options.Name, options.Origin, options.TexturePath));

    /// <summary>
    /// Create a 3D mesh node for a scene with optional texture and bitmap size.
    /// </summary>
    /// <returns>A new 3D mesh node</returns>
    public static Model.Node3d CreateMesh() =>
        CreateMesh(new Mesh3dCreateOptions {  });

    /// <summary>
    /// Create a 3D mesh node for a scene with optional texture and bitmap size.
    /// </summary>
    /// <param name="Name">A label for debugging.</param>
    /// <returns>A new 3D mesh node</returns>
    public static Model.Node3d CreateMesh(string Name) =>
        CreateMesh(new Mesh3dCreateOptions { Name = Name });

    /// <summary>
    /// Create a 3D mesh node for a scene with optional texture and bitmap size.
    /// </summary>
    /// <param name="options">Create a 3D mesh node with optional name, texture, origin and bitmap size.</param>
    /// <returns>A new 3D mesh node</returns>
    public static Model.Node3d CreateMesh(Mesh3dCreateOptions options) => Api.CreateMesh(new Model.Mesh3dCreateRequest(options.Name));

    /// <summary>
    /// Create an empty 3D group node for a scene with optional layer and name.
    /// </summary>
    /// <returns>A new 3D node</returns>
    public static Model.Node3d CreateNode() =>
        CreateNode(new Node3dCreateOptions {  });

    /// <summary>
    /// Create an empty 3D group node for a scene with optional layer and name.
    /// </summary>
    /// <param name="Layer">The target layer: an osu! layer assignment or a storyboard layer handle.</param>
    /// <returns>A new 3D node</returns>
    public static Model.Node3d CreateNode(Model.OsbLayer? Layer) =>
        CreateNode(new Node3dCreateOptions { Layer = Layer });

    /// <summary>
    /// Create an empty 3D group node for a scene with optional layer and name.
    /// </summary>
    /// <param name="Layer">The target layer: an osu! layer assignment or a storyboard layer handle.</param>
    /// <param name="Name">A label for debugging.</param>
    /// <returns>A new 3D node</returns>
    public static Model.Node3d CreateNode(Model.OsbLayer? Layer, string Name) =>
        CreateNode(new Node3dCreateOptions { Layer = Layer, Name = Name });

    /// <summary>
    /// Create an empty 3D group node for a scene with optional layer and name.
    /// </summary>
    /// <param name="options">A `Node3d.create` request: an empty group node.</param>
    /// <returns>A new 3D node</returns>
    public static Model.Node3d CreateNode(Node3dCreateOptions options) => Api.CreateNode(new Model.Node3dCreateRequest(options.Layer, null, options.Name));

    /// <summary>
    /// Create a 3D sprite node value with a texture path, origin and optional name.
    /// </summary>
    /// <param name="TexturePath">The sprite texture path.</param>
    /// <returns>A new 3D sprite node</returns>
    public static Model.Node3d CreateSprite(string TexturePath) =>
        CreateSprite(new Sprite3dCreateOptions { TexturePath = TexturePath });

    /// <summary>
    /// Create a 3D sprite node value with a texture path, origin and optional name.
    /// </summary>
    /// <param name="TexturePath">The sprite texture path.</param>
    /// <param name="Additive">Whether the sprite composites additively.</param>
    /// <returns>A new 3D sprite node</returns>
    public static Model.Node3d CreateSprite(string TexturePath, bool? Additive) =>
        CreateSprite(new Sprite3dCreateOptions { TexturePath = TexturePath, Additive = Additive });

    /// <summary>
    /// Create a 3D sprite node value with a texture path, origin and optional name.
    /// </summary>
    /// <param name="TexturePath">The sprite texture path.</param>
    /// <param name="Additive">Whether the sprite composites additively.</param>
    /// <param name="Name">An optional sprite node name for generator lookups.</param>
    /// <returns>A new 3D sprite node</returns>
    public static Model.Node3d CreateSprite(string TexturePath, bool? Additive, string Name) =>
        CreateSprite(new Sprite3dCreateOptions { TexturePath = TexturePath, Additive = Additive, Name = Name });

    /// <summary>
    /// Create a 3D sprite node value with a texture path, origin and optional name.
    /// </summary>
    /// <param name="TexturePath">The sprite texture path.</param>
    /// <param name="Additive">Whether the sprite composites additively.</param>
    /// <param name="Name">An optional sprite node name for generator lookups.</param>
    /// <param name="Origin">The 3D anchor origin id (`0..8`).</param>
    /// <returns>A new 3D sprite node</returns>
    public static Model.Node3d CreateSprite(string TexturePath, bool? Additive, string Name, int? Origin) =>
        CreateSprite(new Sprite3dCreateOptions { TexturePath = TexturePath, Additive = Additive, Name = Name, Origin = Origin });

    /// <summary>
    /// Create a 3D sprite node value with a texture path, origin and optional name.
    /// </summary>
    /// <param name="options">Create a 3D sprite node value.</param>
    /// <returns>A new 3D sprite node</returns>
    public static Model.Node3d CreateSprite(Sprite3dCreateOptions options) => Api.CreateSprite(new Model.Sprite3dCreateRequest(options.Additive, options.Name, options.Origin, options.TexturePath));

    /// <summary>
    /// Create a 3D triangle node for a scene with a texture path and optional origin.
    /// </summary>
    /// <param name="TexturePath">The triangle texture path.</param>
    /// <returns>A new 3D triangle node</returns>
    public static Model.Node3d CreateTriangle(string TexturePath) =>
        CreateTriangle(new Triangle3dCreateOptions { TexturePath = TexturePath });

    /// <summary>
    /// Create a 3D triangle node for a scene with a texture path and optional origin.
    /// </summary>
    /// <param name="TexturePath">The triangle texture path.</param>
    /// <param name="BitmapSize">The texture size used for scale conversion.</param>
    /// <returns>A new 3D triangle node</returns>
    public static Model.Node3d CreateTriangle(string TexturePath, List<double> BitmapSize) =>
        CreateTriangle(new Triangle3dCreateOptions { TexturePath = TexturePath, BitmapSize = BitmapSize });

    /// <summary>
    /// Create a 3D triangle node for a scene with a texture path and optional origin.
    /// </summary>
    /// <param name="TexturePath">The triangle texture path.</param>
    /// <param name="BitmapSize">The texture size used for scale conversion.</param>
    /// <param name="Name">An optional triangle node name for generator lookups.</param>
    /// <returns>A new 3D triangle node</returns>
    public static Model.Node3d CreateTriangle(string TexturePath, List<double> BitmapSize, string Name) =>
        CreateTriangle(new Triangle3dCreateOptions { TexturePath = TexturePath, BitmapSize = BitmapSize, Name = Name });

    /// <summary>
    /// Create a 3D triangle node for a scene with a texture path and optional origin.
    /// </summary>
    /// <param name="TexturePath">The triangle texture path.</param>
    /// <param name="BitmapSize">The texture size used for scale conversion.</param>
    /// <param name="Name">An optional triangle node name for generator lookups.</param>
    /// <param name="Origin">The triangle anchor origin id (`0..8`).</param>
    /// <returns>A new 3D triangle node</returns>
    public static Model.Node3d CreateTriangle(string TexturePath, List<double> BitmapSize, string Name, int? Origin) =>
        CreateTriangle(new Triangle3dCreateOptions { TexturePath = TexturePath, BitmapSize = BitmapSize, Name = Name, Origin = Origin });

    /// <summary>
    /// Create a 3D triangle node for a scene with a texture path and optional origin.
    /// </summary>
    /// <param name="options">Create a 3D triangle node with optional texture, origin and bitmap size.</param>
    /// <returns>A new 3D triangle node</returns>
    public static Model.Node3d CreateTriangle(Triangle3dCreateOptions options) => Api.CreateTriangle(new Model.Triangle3dCreateRequest(options.BitmapSize, options.Name, options.Origin, options.TexturePath));

    /// <summary>
    /// Bake a 3D scene into a storyboard model with resolved command spans.
    /// </summary>
    /// <param name="Input">The 3D scene.</param>
    /// <returns>Baked command spans</returns>
    public static Model.BakedStoryboard Generate(Model.Scene3d Input) =>
        Generate(new Scene3dGenerateOptions { Input = Input });

    /// <summary>
    /// Bake a 3D scene into a storyboard model with resolved command spans.
    /// </summary>
    /// <param name="options">A `Scene3d.generate` request: a plain 3D scene.</param>
    /// <returns>Baked command spans</returns>
    public static Model.BakedStoryboard Generate(Scene3dGenerateOptions options) => Api.Generate(new Model.Scene3dGenerateRequest(options.Input));

    /// <summary>
    /// Return the 3D scene's keyframed time span.
    /// </summary>
    /// <param name="Scene">The scene to inspect.</param>
    /// <returns>The scene's keyframed span</returns>
    public static Model.Scene3dTimeRangeResult TimeRange(Model.Scene3d Scene) =>
        TimeRange(new Scene3dTimeRangeOptions { Scene = Scene });

    /// <summary>
    /// Return the 3D scene's keyframed time span.
    /// </summary>
    /// <param name="options">A `Scene3d.timeRange` request: read a scene's keyframed span.</param>
    /// <returns>The scene's keyframed span</returns>
    public static Model.Scene3dTimeRangeResult TimeRange(Scene3dTimeRangeOptions options) => Api.TimeRange(new Model.Scene3dTimeRangeRequest(options.Scene));
}
