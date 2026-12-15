#nullable disable
using tochiRes.osbTK.Api;
using tochiRes.osbTK.Client;
using tochiRes.osbTK.Model;
using Model = tochiRes.osbTK.Model;

namespace tochiRes.osbTK.Client.Runtime;

/// <summary>
/// The OsbClient `Scene3d` client.
/// </summary>
public sealed class Scene3d
{
    private readonly Scene3dAPI api;

    /// <summary>
    /// Creates a new `Scene3d` client.
    /// </summary>
    public Scene3d(Scene3dAPI api)
    {
        this.api = api;
    }

    /// <summary>
    /// Returns whether `value` is a `Scene3d` instance.
    /// </summary>
    public static bool InstanceOf(object value) => value is Scene3d;

    /// <summary>
    /// The updated scene
    /// </summary>
    /// <param name="Child">The node to append.</param>
    /// <param name="Scene">The scene to update.</param>
    /// <returns>The updated scene</returns>
    public Model.Scene3dInput AddChild(Model.Node3dInput Child, Model.Scene3dInput Scene) =>
        this.AddChild(new Scene3dAddChildOptions { Child = Child, Scene = Scene });

    /// <summary>
    /// The updated scene
    /// </summary>
    /// <param name="options">A `Scene3d.addChild` request: append a node to a scene's root list.</param>
    /// <returns>The updated scene</returns>
    public Model.Scene3dInput AddChild(Scene3dAddChildOptions options) => api.AddChild(new Model.Scene3dAddChildRequest(options.Child, options.Scene));

    /// <summary>
    /// A new 3D camera value
    /// </summary>
    /// <returns>A new 3D camera value</returns>
    public Model.Camera3dInput CreateCamera() =>
        this.CreateCamera(new Camera3dCreateOptions {  });

    /// <summary>
    /// A new 3D camera value
    /// </summary>
    /// <param name="Kind">The `kind` value.</param>
    /// <returns>A new 3D camera value</returns>
    public Model.Camera3dInput CreateCamera(Model.Camera3dKind? Kind) =>
        this.CreateCamera(new Camera3dCreateOptions { Kind = Kind });

    /// <summary>
    /// A new 3D camera value
    /// </summary>
    /// <param name="options">A `Camera3d.create` request.</param>
    /// <returns>A new 3D camera value</returns>
    public Model.Camera3dInput CreateCamera(Camera3dCreateOptions options) => api.CreateCamera(new Model.Camera3dCreateRequest(options.Kind));

    /// <summary>
    /// A new 3D line node
    /// </summary>
    /// <param name="TexturePath">The line texture path.</param>
    /// <returns>A new 3D line node</returns>
    public Model.Node3dInput CreateLine(string TexturePath) =>
        this.CreateLine(new Line3dCreateOptions { TexturePath = TexturePath });

    /// <summary>
    /// A new 3D line node
    /// </summary>
    /// <param name="TexturePath">The line texture path.</param>
    /// <param name="BitmapSize">The texture size used for scale conversion.</param>
    /// <returns>A new 3D line node</returns>
    public Model.Node3dInput CreateLine(string TexturePath, List<double> BitmapSize) =>
        this.CreateLine(new Line3dCreateOptions { TexturePath = TexturePath, BitmapSize = BitmapSize });

    /// <summary>
    /// A new 3D line node
    /// </summary>
    /// <param name="TexturePath">The line texture path.</param>
    /// <param name="BitmapSize">The texture size used for scale conversion.</param>
    /// <param name="Origin">The line anchor origin id (`0..8`).</param>
    /// <returns>A new 3D line node</returns>
    public Model.Node3dInput CreateLine(string TexturePath, List<double> BitmapSize, int? Origin) =>
        this.CreateLine(new Line3dCreateOptions { TexturePath = TexturePath, BitmapSize = BitmapSize, Origin = Origin });

    /// <summary>
    /// A new 3D line node
    /// </summary>
    /// <param name="options">A `Line3d.create` request.</param>
    /// <returns>A new 3D line node</returns>
    public Model.Node3dInput CreateLine(Line3dCreateOptions options) => api.CreateLine(new Model.Line3dCreateRequest(options.BitmapSize, options.Origin, options.TexturePath));

    /// <summary>
    /// A new 3D mesh node
    /// </summary>
    /// <returns>A new 3D mesh node</returns>
    public Model.Node3dInput CreateMesh() =>
        this.CreateMesh(new Mesh3dCreateOptions {  });

    /// <summary>
    /// A new 3D mesh node
    /// </summary>
    /// <param name="Name">A label for debugging.</param>
    /// <returns>A new 3D mesh node</returns>
    public Model.Node3dInput CreateMesh(string Name) =>
        this.CreateMesh(new Mesh3dCreateOptions { Name = Name });

    /// <summary>
    /// A new 3D mesh node
    /// </summary>
    /// <param name="options">A `Mesh3d.create` request.</param>
    /// <returns>A new 3D mesh node</returns>
    public Model.Node3dInput CreateMesh(Mesh3dCreateOptions options) => api.CreateMesh(new Model.Mesh3dCreateRequest(options.Name));

    /// <summary>
    /// A new 3D node
    /// </summary>
    /// <returns>A new 3D node</returns>
    public Model.Node3dInput CreateNode() =>
        this.CreateNode(new Node3dCreateOptions {  });

    /// <summary>
    /// A new 3D node
    /// </summary>
    /// <param name="Layer">The `layer` value.</param>
    /// <returns>A new 3D node</returns>
    public Model.Node3dInput CreateNode(Model.OsbLayer? Layer) =>
        this.CreateNode(new Node3dCreateOptions { Layer = Layer });

    /// <summary>
    /// A new 3D node
    /// </summary>
    /// <param name="Layer">The `layer` value.</param>
    /// <param name="Name">A label for debugging.</param>
    /// <returns>A new 3D node</returns>
    public Model.Node3dInput CreateNode(Model.OsbLayer? Layer, string Name) =>
        this.CreateNode(new Node3dCreateOptions { Layer = Layer, Name = Name });

    /// <summary>
    /// A new 3D node
    /// </summary>
    /// <param name="options">A `Node3d.create` request: an empty group node.</param>
    /// <returns>A new 3D node</returns>
    public Model.Node3dInput CreateNode(Node3dCreateOptions options) => api.CreateNode(new Model.Node3dCreateRequest(options.Layer, options.Name));

    /// <summary>
    /// A new 3D sprite node
    /// </summary>
    /// <param name="TexturePath">The sprite texture path.</param>
    /// <returns>A new 3D sprite node</returns>
    public Model.Node3dInput CreateSprite(string TexturePath) =>
        this.CreateSprite(new Scene3dCreateSpriteOptions { TexturePath = TexturePath });

    /// <summary>
    /// A new 3D sprite node
    /// </summary>
    /// <param name="TexturePath">The sprite texture path.</param>
    /// <param name="Additive">Whether the sprite composites additively.</param>
    /// <returns>A new 3D sprite node</returns>
    public Model.Node3dInput CreateSprite(string TexturePath, bool? Additive) =>
        this.CreateSprite(new Scene3dCreateSpriteOptions { TexturePath = TexturePath, Additive = Additive });

    /// <summary>
    /// A new 3D sprite node
    /// </summary>
    /// <param name="TexturePath">The sprite texture path.</param>
    /// <param name="Additive">Whether the sprite composites additively.</param>
    /// <param name="Origin">The sprite anchor origin id (`0..8`).</param>
    /// <returns>A new 3D sprite node</returns>
    public Model.Node3dInput CreateSprite(string TexturePath, bool? Additive, int? Origin) =>
        this.CreateSprite(new Scene3dCreateSpriteOptions { TexturePath = TexturePath, Additive = Additive, Origin = Origin });

    /// <summary>
    /// A new 3D sprite node
    /// </summary>
    /// <param name="options">A `Scene3d.createSprite` request: a sprite node.</param>
    /// <returns>A new 3D sprite node</returns>
    public Model.Node3dInput CreateSprite(Scene3dCreateSpriteOptions options) => api.CreateSprite(new Model.Scene3dCreateSpriteRequest(options.Additive, options.Origin, options.TexturePath));

    /// <summary>
    /// A new 3D triangle node
    /// </summary>
    /// <param name="TexturePath">The triangle texture path.</param>
    /// <returns>A new 3D triangle node</returns>
    public Model.Node3dInput CreateTriangle(string TexturePath) =>
        this.CreateTriangle(new Triangle3dCreateOptions { TexturePath = TexturePath });

    /// <summary>
    /// A new 3D triangle node
    /// </summary>
    /// <param name="TexturePath">The triangle texture path.</param>
    /// <param name="BitmapSize">The texture size used for scale conversion.</param>
    /// <returns>A new 3D triangle node</returns>
    public Model.Node3dInput CreateTriangle(string TexturePath, List<double> BitmapSize) =>
        this.CreateTriangle(new Triangle3dCreateOptions { TexturePath = TexturePath, BitmapSize = BitmapSize });

    /// <summary>
    /// A new 3D triangle node
    /// </summary>
    /// <param name="TexturePath">The triangle texture path.</param>
    /// <param name="BitmapSize">The texture size used for scale conversion.</param>
    /// <param name="Origin">The triangle anchor origin id (`0..8`).</param>
    /// <returns>A new 3D triangle node</returns>
    public Model.Node3dInput CreateTriangle(string TexturePath, List<double> BitmapSize, int? Origin) =>
        this.CreateTriangle(new Triangle3dCreateOptions { TexturePath = TexturePath, BitmapSize = BitmapSize, Origin = Origin });

    /// <summary>
    /// A new 3D triangle node
    /// </summary>
    /// <param name="options">A `Triangle3d.create` request.</param>
    /// <returns>A new 3D triangle node</returns>
    public Model.Node3dInput CreateTriangle(Triangle3dCreateOptions options) => api.CreateTriangle(new Model.Triangle3dCreateRequest(options.BitmapSize, options.Origin, options.TexturePath));

    /// <summary>
    /// Baked command spans
    /// </summary>
    /// <param name="Input">The 3D scene.</param>
    /// <returns>Baked command spans</returns>
    public Model.BakedStoryboard Generate(Model.Scene3dInput Input) =>
        this.Generate(new Scene3dGenerateOptions { Input = Input });

    /// <summary>
    /// Baked command spans
    /// </summary>
    /// <param name="options">A `Scene3d.generate` request: a plain 3D scene.</param>
    /// <returns>Baked command spans</returns>
    public Model.BakedStoryboard Generate(Scene3dGenerateOptions options) => api.Generate(new Model.Scene3dGenerateRequest(options.Input));

    /// <summary>
    /// The scene's keyframed span
    /// </summary>
    /// <param name="Scene">The scene to inspect.</param>
    /// <returns>The scene's keyframed span</returns>
    public Model.Scene3dTimeRangeResult TimeRange(Model.Scene3dInput Scene) =>
        this.TimeRange(new Scene3dTimeRangeOptions { Scene = Scene });

    /// <summary>
    /// The scene's keyframed span
    /// </summary>
    /// <param name="options">A `Scene3d.timeRange` request: read a scene's keyframed span.</param>
    /// <returns>The scene's keyframed span</returns>
    public Model.Scene3dTimeRangeResult TimeRange(Scene3dTimeRangeOptions options) => api.TimeRange(new Model.Scene3dTimeRangeRequest(options.Scene));
}
