#nullable disable
using System;
using tochiRes.osbTK.Api;
using tochiRes.osbTK.Client;
using tochiRes.osbTK.Model;
using Model = tochiRes.osbTK.Model;


namespace tochiRes.osbTK.Client.Base.Runtime;

/// <summary>
/// The stateless OsbClient `Scene2d` base client.
/// </summary>
public class Scene2d
{
    /// <summary>The shared stateless native bridge configuration.</summary>
    protected static Configuration Configuration => ClientSessions.StatelessConfiguration;

    /// <summary>The generated `Scene2d` API client bound to the stateless native bridge.</summary>
    protected static Scene2dAPI Api =>
        new Scene2dAPI(ClientSessions.StatelessTransport, ClientSessions.StatelessTransport, Configuration);

    /// <summary>
    /// Select a 2D scene's active camera: the active-command camera with the largest index.
    /// </summary>
    /// <param name="Scene">The scene to inspect.</param>
    /// <returns>The active 2D scene camera selection</returns>
    public static Model.ActiveItemResult ActiveCamera(Model.Scene2d Scene) =>
        ActiveCamera(new Scene2dActiveCameraOptions { Scene = Scene });

    /// <summary>
    /// Select a 2D scene's active camera: the active-command camera with the largest index.
    /// </summary>
    /// <param name="Scene">The scene to inspect.</param>
    /// <param name="Time">The query time in milliseconds (any time when omitted).</param>
    /// <returns>The active 2D scene camera selection</returns>
    public static Model.ActiveItemResult ActiveCamera(Model.Scene2d Scene, double? Time) =>
        ActiveCamera(new Scene2dActiveCameraOptions { Scene = Scene, Time = Time });

    /// <summary>
    /// Select a 2D scene's active camera: the active-command camera with the largest index.
    /// </summary>
    /// <param name="options">Wire request for `Scene2d.activeCamera` with its payload fields.</param>
    /// <returns>The active 2D scene camera selection</returns>
    public static Model.ActiveItemResult ActiveCamera(Scene2dActiveCameraOptions options) => Api.ActiveCamera(new Model.Scene2dActiveCameraRequest(options.Scene, options.Time));

    /// <summary>
    /// Add a 2D camera node to a scene and return the updated scene.
    /// </summary>
    /// <param name="Camera">The camera to add.</param>
    /// <param name="Scene">The scene to update.</param>
    /// <returns>The scene with the camera added</returns>
    public static Model.Scene2d AddCamera(Model.Camera2d Camera, Model.Scene2d Scene) =>
        AddCamera(new Scene2dAddCameraOptions { Camera = Camera, Scene = Scene });

    /// <summary>
    /// Add a 2D camera node to a scene and return the updated scene.
    /// </summary>
    /// <param name="options">Wire request for `Scene2d.addCamera` with its payload fields.</param>
    /// <returns>The scene with the camera added</returns>
    public static Model.Scene2d AddCamera(Scene2dAddCameraOptions options) => Api.AddCamera(new Model.Scene2dAddCameraRequest(options.Camera, options.Scene));

    /// <summary>
    /// Append a child node to a 2D scene and return the updated scene.
    /// </summary>
    /// <param name="Child">The node to append.</param>
    /// <param name="Scene">The scene to update.</param>
    /// <returns>The updated scene</returns>
    public static Model.Scene2d AddChild(Model.Node2d Child, Model.Scene2d Scene) =>
        AddChild(new Scene2dAddChildOptions { Child = Child, Scene = Scene });

    /// <summary>
    /// Append a child node to a 2D scene and return the updated scene.
    /// </summary>
    /// <param name="options">A `Scene2d.addChild` request: append a node to a scene's root.</param>
    /// <returns>The updated scene</returns>
    public static Model.Scene2d AddChild(Scene2dAddChildOptions options) => Api.AddChild(new Model.Scene2dAddChildRequest(options.Child, options.Scene));

    /// <summary>
    /// Add a timeline context to a 2D scene and return the updated scene.
    /// </summary>
    /// <param name="Scene">The scene to update.</param>
    /// <param name="Timeline">The timeline to add.</param>
    /// <returns>The scene with the timeline added</returns>
    public static Model.Scene2d AddTimeline(Model.Scene2d Scene, Model.TimelineContext Timeline) =>
        AddTimeline(new Scene2dAddTimelineOptions { Scene = Scene, Timeline = Timeline });

    /// <summary>
    /// Add a timeline context to a 2D scene and return the updated scene.
    /// </summary>
    /// <param name="options">Wire request for `Scene2d.addTimeline` with its payload fields.</param>
    /// <returns>The scene with the timeline added</returns>
    public static Model.Scene2d AddTimeline(Scene2dAddTimelineOptions options) => Api.AddTimeline(new Model.Scene2dAddTimelineRequest(options.Scene, options.Timeline));

    /// <summary>
    /// Create an empty 2D camera value for a 2D scene.
    /// </summary>
    /// <returns>A new 2D camera value</returns>
    public static Model.Camera2d CreateCamera() => Api.CreateCamera();

    /// <summary>
    /// Create a 2D line node value referencing a line texture.
    /// </summary>
    /// <param name="TexturePath">The line texture path.</param>
    /// <returns>A new 2D line node</returns>
    public static Model.Node2d CreateLine(string TexturePath) =>
        CreateLine(new Line2dCreateOptions { TexturePath = TexturePath });

    /// <summary>
    /// Create a 2D line node value referencing a line texture.
    /// </summary>
    /// <param name="TexturePath">The line texture path.</param>
    /// <param name="BitmapSize">The texture size used for scale conversion.</param>
    /// <returns>A new 2D line node</returns>
    public static Model.Node2d CreateLine(string TexturePath, List<double> BitmapSize) =>
        CreateLine(new Line2dCreateOptions { TexturePath = TexturePath, BitmapSize = BitmapSize });

    /// <summary>
    /// Create a 2D line node value referencing a line texture.
    /// </summary>
    /// <param name="TexturePath">The line texture path.</param>
    /// <param name="BitmapSize">The texture size used for scale conversion.</param>
    /// <param name="Origin">The line anchor origin.</param>
    /// <returns>A new 2D line node</returns>
    public static Model.Node2d CreateLine(string TexturePath, List<double> BitmapSize, Model.OsbOrigin? Origin) =>
        CreateLine(new Line2dCreateOptions { TexturePath = TexturePath, BitmapSize = BitmapSize, Origin = Origin });

    /// <summary>
    /// Create a 2D line node value referencing a line texture.
    /// </summary>
    /// <param name="TexturePath">The line texture path.</param>
    /// <param name="BitmapSize">The texture size used for scale conversion.</param>
    /// <param name="Origin">The line anchor origin.</param>
    /// <param name="Name">An optional line node name for generator lookups.</param>
    /// <returns>A new 2D line node</returns>
    public static Model.Node2d CreateLine(string TexturePath, List<double> BitmapSize, Model.OsbOrigin? Origin, string Name) =>
        CreateLine(new Line2dCreateOptions { TexturePath = TexturePath, BitmapSize = BitmapSize, Origin = Origin, Name = Name });

    /// <summary>
    /// Create a 2D line node value referencing a line texture.
    /// </summary>
    /// <param name="options">Create a 2D line node referencing a line texture with optional origin and bitmap size.</param>
    /// <returns>A new 2D line node</returns>
    public static Model.Node2d CreateLine(Line2dCreateOptions options) => Api.CreateLine(new Model.Line2dCreateRequest(options.BitmapSize, options.Name, options.Origin, options.TexturePath));

    /// <summary>
    /// Create a 2D mesh node value with an optional texture, origin and bitmap size.
    /// </summary>
    /// <returns>A new 2D mesh node</returns>
    public static Model.Node2d CreateMesh() =>
        CreateMesh(new Mesh2dCreateOptions {  });

    /// <summary>
    /// Create a 2D mesh node value with an optional texture, origin and bitmap size.
    /// </summary>
    /// <param name="BitmapSize">The texture size used for scale conversion.</param>
    /// <returns>A new 2D mesh node</returns>
    public static Model.Node2d CreateMesh(List<double> BitmapSize) =>
        CreateMesh(new Mesh2dCreateOptions { BitmapSize = BitmapSize });

    /// <summary>
    /// Create a 2D mesh node value with an optional texture, origin and bitmap size.
    /// </summary>
    /// <param name="BitmapSize">The texture size used for scale conversion.</param>
    /// <param name="Name">A label for debugging.</param>
    /// <returns>A new 2D mesh node</returns>
    public static Model.Node2d CreateMesh(List<double> BitmapSize, string Name) =>
        CreateMesh(new Mesh2dCreateOptions { BitmapSize = BitmapSize, Name = Name });

    /// <summary>
    /// Create a 2D mesh node value with an optional texture, origin and bitmap size.
    /// </summary>
    /// <param name="BitmapSize">The texture size used for scale conversion.</param>
    /// <param name="Name">A label for debugging.</param>
    /// <param name="Origin">The texture anchor origin.</param>
    /// <returns>A new 2D mesh node</returns>
    public static Model.Node2d CreateMesh(List<double> BitmapSize, string Name, Model.OsbOrigin? Origin) =>
        CreateMesh(new Mesh2dCreateOptions { BitmapSize = BitmapSize, Name = Name, Origin = Origin });

    /// <summary>
    /// Create a 2D mesh node value with an optional texture, origin and bitmap size.
    /// </summary>
    /// <param name="BitmapSize">The texture size used for scale conversion.</param>
    /// <param name="Name">A label for debugging.</param>
    /// <param name="Origin">The texture anchor origin.</param>
    /// <param name="TexturePath">The default texture path.</param>
    /// <returns>A new 2D mesh node</returns>
    public static Model.Node2d CreateMesh(List<double> BitmapSize, string Name, Model.OsbOrigin? Origin, string TexturePath) =>
        CreateMesh(new Mesh2dCreateOptions { BitmapSize = BitmapSize, Name = Name, Origin = Origin, TexturePath = TexturePath });

    /// <summary>
    /// Create a 2D mesh node value with an optional texture, origin and bitmap size.
    /// </summary>
    /// <param name="options">Create a 2D mesh node with optional texture, origin and bitmap size.</param>
    /// <returns>A new 2D mesh node</returns>
    public static Model.Node2d CreateMesh(Mesh2dCreateOptions options) => Api.CreateMesh(new Model.Mesh2dCreateRequest(options.BitmapSize, options.Name, options.Origin, options.TexturePath));

    /// <summary>
    /// Create a 2D group node for a scene with an optional layer and name.
    /// </summary>
    /// <returns>A new group node</returns>
    public static Model.Node2d CreateNode() =>
        CreateNode(new Scene2dCreateNodeOptions {  });

    /// <summary>
    /// Create a 2D group node for a scene with an optional layer and name.
    /// </summary>
    /// <param name="Layer">The target layer: an osu! layer assignment or a storyboard layer handle.</param>
    /// <returns>A new group node</returns>
    public static Model.Node2d CreateNode(Model.OsbLayer? Layer) =>
        CreateNode(new Scene2dCreateNodeOptions { Layer = Layer });

    /// <summary>
    /// Create a 2D group node for a scene with an optional layer and name.
    /// </summary>
    /// <param name="Layer">The target layer: an osu! layer assignment or a storyboard layer handle.</param>
    /// <param name="Name">A label for debugging.</param>
    /// <returns>A new group node</returns>
    public static Model.Node2d CreateNode(Model.OsbLayer? Layer, string Name) =>
        CreateNode(new Scene2dCreateNodeOptions { Layer = Layer, Name = Name });

    /// <summary>
    /// Create a 2D group node for a scene with an optional layer and name.
    /// </summary>
    /// <param name="options">A `Scene2d.createNode` request: an empty group node.</param>
    /// <returns>A new group node</returns>
    public static Model.Node2d CreateNode(Scene2dCreateNodeOptions options) => Api.CreateNode(new Model.Scene2dCreateNodeRequest(options.Layer, null, options.Name));

    /// <summary>
    /// Create a 2D sprite node value with a texture path, origin and optional name.
    /// </summary>
    /// <param name="TexturePath">The sprite texture path.</param>
    /// <returns>A new 2D sprite node</returns>
    public static Model.Node2d CreateSprite(string TexturePath) =>
        CreateSprite(new Sprite2dCreateOptions { TexturePath = TexturePath });

    /// <summary>
    /// Create a 2D sprite node value with a texture path, origin and optional name.
    /// </summary>
    /// <param name="TexturePath">The sprite texture path.</param>
    /// <param name="Additive">Whether the sprite composites additively.</param>
    /// <returns>A new 2D sprite node</returns>
    public static Model.Node2d CreateSprite(string TexturePath, bool? Additive) =>
        CreateSprite(new Sprite2dCreateOptions { TexturePath = TexturePath, Additive = Additive });

    /// <summary>
    /// Create a 2D sprite node value with a texture path, origin and optional name.
    /// </summary>
    /// <param name="TexturePath">The sprite texture path.</param>
    /// <param name="Additive">Whether the sprite composites additively.</param>
    /// <param name="Name">An optional sprite node name for generator lookups.</param>
    /// <returns>A new 2D sprite node</returns>
    public static Model.Node2d CreateSprite(string TexturePath, bool? Additive, string Name) =>
        CreateSprite(new Sprite2dCreateOptions { TexturePath = TexturePath, Additive = Additive, Name = Name });

    /// <summary>
    /// Create a 2D sprite node value with a texture path, origin and optional name.
    /// </summary>
    /// <param name="TexturePath">The sprite texture path.</param>
    /// <param name="Additive">Whether the sprite composites additively.</param>
    /// <param name="Name">An optional sprite node name for generator lookups.</param>
    /// <param name="Origin">The 2D anchor origin.</param>
    /// <returns>A new 2D sprite node</returns>
    public static Model.Node2d CreateSprite(string TexturePath, bool? Additive, string Name, Model.OsbOrigin? Origin) =>
        CreateSprite(new Sprite2dCreateOptions { TexturePath = TexturePath, Additive = Additive, Name = Name, Origin = Origin });

    /// <summary>
    /// Create a 2D sprite node value with a texture path, origin and optional name.
    /// </summary>
    /// <param name="options">Create a 2D sprite node value.</param>
    /// <returns>A new 2D sprite node</returns>
    public static Model.Node2d CreateSprite(Sprite2dCreateOptions options) => Api.CreateSprite(new Model.Sprite2dCreateRequest(options.Additive, options.Name, options.Origin, options.TexturePath));

    /// <summary>
    /// Create a 2D triangle node value referencing a triangle texture.
    /// </summary>
    /// <param name="TexturePath">The triangle texture path.</param>
    /// <returns>A new 2D triangle node</returns>
    public static Model.Node2d CreateTriangle(string TexturePath) =>
        CreateTriangle(new Triangle2dCreateOptions { TexturePath = TexturePath });

    /// <summary>
    /// Create a 2D triangle node value referencing a triangle texture.
    /// </summary>
    /// <param name="TexturePath">The triangle texture path.</param>
    /// <param name="BitmapSize">The texture size used for scale conversion.</param>
    /// <returns>A new 2D triangle node</returns>
    public static Model.Node2d CreateTriangle(string TexturePath, List<double> BitmapSize) =>
        CreateTriangle(new Triangle2dCreateOptions { TexturePath = TexturePath, BitmapSize = BitmapSize });

    /// <summary>
    /// Create a 2D triangle node value referencing a triangle texture.
    /// </summary>
    /// <param name="TexturePath">The triangle texture path.</param>
    /// <param name="BitmapSize">The texture size used for scale conversion.</param>
    /// <param name="Origin">The triangle anchor origin.</param>
    /// <returns>A new 2D triangle node</returns>
    public static Model.Node2d CreateTriangle(string TexturePath, List<double> BitmapSize, Model.OsbOrigin? Origin) =>
        CreateTriangle(new Triangle2dCreateOptions { TexturePath = TexturePath, BitmapSize = BitmapSize, Origin = Origin });

    /// <summary>
    /// Create a 2D triangle node value referencing a triangle texture.
    /// </summary>
    /// <param name="TexturePath">The triangle texture path.</param>
    /// <param name="BitmapSize">The texture size used for scale conversion.</param>
    /// <param name="Origin">The triangle anchor origin.</param>
    /// <param name="Name">An optional triangle node name for generator lookups.</param>
    /// <returns>A new 2D triangle node</returns>
    public static Model.Node2d CreateTriangle(string TexturePath, List<double> BitmapSize, Model.OsbOrigin? Origin, string Name) =>
        CreateTriangle(new Triangle2dCreateOptions { TexturePath = TexturePath, BitmapSize = BitmapSize, Origin = Origin, Name = Name });

    /// <summary>
    /// Create a 2D triangle node value referencing a triangle texture.
    /// </summary>
    /// <param name="options">Create a 2D triangle node with optional texture, origin and bitmap size.</param>
    /// <returns>A new 2D triangle node</returns>
    public static Model.Node2d CreateTriangle(Triangle2dCreateOptions options) => Api.CreateTriangle(new Model.Triangle2dCreateRequest(options.BitmapSize, options.Name, options.Origin, options.TexturePath));

    /// <summary>
    /// Bake a 2D scene of animated nodes into a storyboard model.
    /// </summary>
    /// <param name="Input">The 2D scene.</param>
    /// <returns>The baked 2D storyboard</returns>
    public static Model.Storyboard Generate(Model.Scene2d Input) =>
        Generate(new Scene2dGenerateOptions { Input = Input });

    /// <summary>
    /// Bake a 2D scene of animated nodes into a storyboard model.
    /// </summary>
    /// <param name="options">A `Scene2d.generate` request: a plain 2D scene.</param>
    /// <returns>The baked 2D storyboard</returns>
    public static Model.Storyboard Generate(Scene2dGenerateOptions options) => Api.Generate(new Model.Scene2dGenerateRequest(options.Input));

    /// <summary>
    /// Return the 2D scene's keyframed time span.
    /// </summary>
    /// <param name="Scene">The scene to inspect.</param>
    /// <returns>The scene's keyframed span</returns>
    public static Model.Scene2dTimeRangeResult TimeRange(Model.Scene2d Scene) =>
        TimeRange(new Scene2dTimeRangeOptions { Scene = Scene });

    /// <summary>
    /// Return the 2D scene's keyframed time span.
    /// </summary>
    /// <param name="options">A `Scene2d.timeRange` request: read a scene's keyframed span.</param>
    /// <returns>The scene's keyframed span</returns>
    public static Model.Scene2dTimeRangeResult TimeRange(Scene2dTimeRangeOptions options) => Api.TimeRange(new Model.Scene2dTimeRangeRequest(options.Scene));
}
