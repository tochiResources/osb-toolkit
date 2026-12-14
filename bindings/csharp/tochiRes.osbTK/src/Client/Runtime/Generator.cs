#nullable disable
using tochiRes.osbTK.Api;
using tochiRes.osbTK.Client;
using tochiRes.osbTK.Model;
using Model = tochiRes.osbTK.Model;

namespace tochiRes.osbTK.Client.Runtime;

/// <summary>
/// The clean `Generator` client.
/// </summary>
public sealed class Generator
{
    private readonly GeneratorAPI api;

    public Generator(GeneratorAPI api)
    {
        this.api = api;
    }

    public static bool InstanceOf(object value) => value is Generator;

    /// <summary>
    /// Calls the Generator.beatmap bridge operation.
    /// </summary>
    /// <returns>The loaded beatmap, or null</returns>
    public Model.Beatmap Beatmap() => api.Beatmap();

    /// <summary>
    /// Calls the Generator.beginTransaction bridge operation.
    /// </summary>
    public void BeginTransaction()
    {
        api.BeginTransaction();
    }

    /// <summary>
    /// Calls the Generator.commitTransaction bridge operation.
    /// </summary>
    /// <returns>Whether a transaction was committed</returns>
    public bool CommitTransaction() => api.CommitTransaction().Value;

    /// <summary>
    /// A time query.
    /// </summary>
    /// <param name="Time">The time in milliseconds.</param>
    /// <returns>The active control point, or null</returns>
    public Model.ControlPoint ControlPointAt(double Time) =>
        ControlPointAt(new TimeOptions { Time = Time });

    /// <summary>
    /// A time query.
    /// </summary>
    /// <param name="options">A time query.</param>
    /// <returns>The active control point, or null</returns>
    public Model.ControlPoint ControlPointAt(TimeOptions options) => api.ControlPointAt(new Model.TimeRequest(options.Time));

    /// <summary>
    /// A `Generator.createCamera` request.
    /// </summary>
    /// <param name="Dimension">The scene dimension.</param>
    /// <returns>A new 2D or 3D camera value</returns>
    public Model.SceneCameraValue CreateCamera(Model.SceneKind Dimension) =>
        CreateCamera(new GeneratorCameraCreateOptions { Dimension = Dimension });

    /// <summary>
    /// A `Generator.createCamera` request.
    /// </summary>
    /// <param name="Dimension">The scene dimension.</param>
    /// <param name="Kind">The 3D projection kind (ignored for 2D cameras).</param>
    /// <returns>A new 2D or 3D camera value</returns>
    public Model.SceneCameraValue CreateCamera(Model.SceneKind Dimension, Model.Camera3dKind? Kind) =>
        CreateCamera(new GeneratorCameraCreateOptions { Dimension = Dimension, Kind = Kind });

    /// <summary>
    /// A `Generator.createCamera` request.
    /// </summary>
    /// <param name="options">A `Generator.createCamera` request.</param>
    /// <returns>A new 2D or 3D camera value</returns>
    public Model.SceneCameraValue CreateCamera(GeneratorCameraCreateOptions options) => api.CreateCamera(new Model.GeneratorCameraCreateRequest(options.Dimension, options.Kind));

    /// <summary>
    /// Resolve (or create) a layer by name.
    /// </summary>
    /// <param name="Name">The layer name.</param>
    /// <returns>The layer handle</returns>
    public int CreateLayer(string Name) =>
        CreateLayer(new LayerHandleOptions { Name = Name });

    /// <summary>
    /// Resolve (or create) a layer by name.
    /// </summary>
    /// <param name="options">Resolve (or create) a layer by name.</param>
    /// <returns>The layer handle</returns>
    public int CreateLayer(LayerHandleOptions options) => api.CreateLayer(new Model.LayerHandleRequest(options.Name)).Layer;

    /// <summary>
    /// A `Line3d.create` request.
    /// </summary>
    /// <param name="TexturePath">The line texture path.</param>
    /// <returns>A new 3D line node</returns>
    public Model.Node3dInput CreateLine(string TexturePath) =>
        CreateLine(new Line3dCreateOptions { TexturePath = TexturePath });

    /// <summary>
    /// A `Line3d.create` request.
    /// </summary>
    /// <param name="TexturePath">The line texture path.</param>
    /// <param name="BitmapSize">The texture size used for scale conversion.</param>
    /// <returns>A new 3D line node</returns>
    public Model.Node3dInput CreateLine(string TexturePath, List<double> BitmapSize) =>
        CreateLine(new Line3dCreateOptions { TexturePath = TexturePath, BitmapSize = BitmapSize });

    /// <summary>
    /// A `Line3d.create` request.
    /// </summary>
    /// <param name="TexturePath">The line texture path.</param>
    /// <param name="BitmapSize">The texture size used for scale conversion.</param>
    /// <param name="Origin">The line anchor origin id (`0..8`).</param>
    /// <returns>A new 3D line node</returns>
    public Model.Node3dInput CreateLine(string TexturePath, List<double> BitmapSize, int? Origin) =>
        CreateLine(new Line3dCreateOptions { TexturePath = TexturePath, BitmapSize = BitmapSize, Origin = Origin });

    /// <summary>
    /// A `Line3d.create` request.
    /// </summary>
    /// <param name="options">A `Line3d.create` request.</param>
    /// <returns>A new 3D line node</returns>
    public Model.Node3dInput CreateLine(Line3dCreateOptions options) => api.CreateLine(new Model.Line3dCreateRequest(options.BitmapSize, options.Origin, options.TexturePath));

    /// <summary>
    /// A `Mesh3d.create` request.
    /// </summary>
    /// <returns>A new 3D mesh node</returns>
    public Model.Node3dInput CreateMesh() =>
        CreateMesh(new Mesh3dCreateOptions {  });

    /// <summary>
    /// A `Mesh3d.create` request.
    /// </summary>
    /// <param name="Name">A label for debugging.</param>
    /// <returns>A new 3D mesh node</returns>
    public Model.Node3dInput CreateMesh(string Name) =>
        CreateMesh(new Mesh3dCreateOptions { Name = Name });

    /// <summary>
    /// A `Mesh3d.create` request.
    /// </summary>
    /// <param name="options">A `Mesh3d.create` request.</param>
    /// <returns>A new 3D mesh node</returns>
    public Model.Node3dInput CreateMesh(Mesh3dCreateOptions options) => api.CreateMesh(new Model.Mesh3dCreateRequest(options.Name));

    /// <summary>
    /// A `Generator.createNode` request.
    /// </summary>
    /// <param name="Dimension">The scene dimension.</param>
    /// <returns>A new 2D or 3D node value</returns>
    public Model.SceneNodeValue CreateNode(Model.SceneKind Dimension) =>
        CreateNode(new GeneratorNodeCreateOptions { Dimension = Dimension });

    /// <summary>
    /// A `Generator.createNode` request.
    /// </summary>
    /// <param name="Dimension">The scene dimension.</param>
    /// <param name="Layer">The osu! layer.</param>
    /// <returns>A new 2D or 3D node value</returns>
    public Model.SceneNodeValue CreateNode(Model.SceneKind Dimension, Model.OsbLayer? Layer) =>
        CreateNode(new GeneratorNodeCreateOptions { Dimension = Dimension, Layer = Layer });

    /// <summary>
    /// A `Generator.createNode` request.
    /// </summary>
    /// <param name="Dimension">The scene dimension.</param>
    /// <param name="Layer">The osu! layer.</param>
    /// <param name="Name">A label for debugging.</param>
    /// <returns>A new 2D or 3D node value</returns>
    public Model.SceneNodeValue CreateNode(Model.SceneKind Dimension, Model.OsbLayer? Layer, string Name) =>
        CreateNode(new GeneratorNodeCreateOptions { Dimension = Dimension, Layer = Layer, Name = Name });

    /// <summary>
    /// A `Generator.createNode` request.
    /// </summary>
    /// <param name="options">A `Generator.createNode` request.</param>
    /// <returns>A new 2D or 3D node value</returns>
    public Model.SceneNodeValue CreateNode(GeneratorNodeCreateOptions options) => api.CreateNode(new Model.GeneratorNodeCreateRequest(options.Dimension, options.Layer, options.Name));

    /// <summary>
    /// A `Generator.createScene` request: the scene dimension.
    /// </summary>
    /// <param name="Kind">The dimension of the empty scene.</param>
    /// <returns>An empty scene value</returns>
    public Model.SceneInput CreateScene(Model.SceneKind Kind) =>
        CreateScene(new SceneCreateOptions { Kind = Kind });

    /// <summary>
    /// A `Generator.createScene` request: the scene dimension.
    /// </summary>
    /// <param name="options">A `Generator.createScene` request: the scene dimension.</param>
    /// <returns>An empty scene value</returns>
    public Model.SceneInput CreateScene(SceneCreateOptions options) => api.CreateScene(new Model.SceneCreateRequest(options.Kind));

    /// <summary>
    /// A `Generator.createSegment` request.
    /// </summary>
    /// <param name="Parent">The parent layer handle.</param>
    /// <returns>The new segment handle</returns>
    public int CreateSegment(Model.LayerHandle Parent) =>
        CreateSegment(new GeneratorSegmentOptions { Parent = Parent });

    /// <summary>
    /// A `Generator.createSegment` request.
    /// </summary>
    /// <param name="options">A `Generator.createSegment` request.</param>
    /// <returns>The new segment handle</returns>
    public int CreateSegment(GeneratorSegmentOptions options) => api.CreateSegment(new Model.GeneratorSegmentRequest(options.Parent)).Layer;

    /// <summary>
    /// A `Generator.createSprite` request.
    /// </summary>
    /// <param name="Dimension">The scene dimension.</param>
    /// <param name="TexturePath">The sprite texture path.</param>
    /// <returns>A new 2D or 3D sprite node value</returns>
    public Model.SceneNodeValue CreateSprite(Model.SceneKind Dimension, string TexturePath) =>
        CreateSprite(new GeneratorSpriteCreateOptions { Dimension = Dimension, TexturePath = TexturePath });

    /// <summary>
    /// A `Generator.createSprite` request.
    /// </summary>
    /// <param name="Dimension">The scene dimension.</param>
    /// <param name="TexturePath">The sprite texture path.</param>
    /// <param name="Additive">Whether the sprite composites additively.</param>
    /// <returns>A new 2D or 3D sprite node value</returns>
    public Model.SceneNodeValue CreateSprite(Model.SceneKind Dimension, string TexturePath, bool? Additive) =>
        CreateSprite(new GeneratorSpriteCreateOptions { Dimension = Dimension, TexturePath = TexturePath, Additive = Additive });

    /// <summary>
    /// A `Generator.createSprite` request.
    /// </summary>
    /// <param name="Dimension">The scene dimension.</param>
    /// <param name="TexturePath">The sprite texture path.</param>
    /// <param name="Additive">Whether the sprite composites additively.</param>
    /// <param name="Origin">The 2D anchor origin (used for `scene2d`).</param>
    /// <returns>A new 2D or 3D sprite node value</returns>
    public Model.SceneNodeValue CreateSprite(Model.SceneKind Dimension, string TexturePath, bool? Additive, Model.OsbOrigin? Origin) =>
        CreateSprite(new GeneratorSpriteCreateOptions { Dimension = Dimension, TexturePath = TexturePath, Additive = Additive, Origin = Origin });

    /// <summary>
    /// A `Generator.createSprite` request.
    /// </summary>
    /// <param name="Dimension">The scene dimension.</param>
    /// <param name="TexturePath">The sprite texture path.</param>
    /// <param name="Additive">Whether the sprite composites additively.</param>
    /// <param name="Origin">The 2D anchor origin (used for `scene2d`).</param>
    /// <param name="Origin3d">The 3D anchor origin id (used for `scene3d`).</param>
    /// <returns>A new 2D or 3D sprite node value</returns>
    public Model.SceneNodeValue CreateSprite(Model.SceneKind Dimension, string TexturePath, bool? Additive, Model.OsbOrigin? Origin, int? Origin3d) =>
        CreateSprite(new GeneratorSpriteCreateOptions { Dimension = Dimension, TexturePath = TexturePath, Additive = Additive, Origin = Origin, Origin3d = Origin3d });

    /// <summary>
    /// A `Generator.createSprite` request.
    /// </summary>
    /// <param name="options">A `Generator.createSprite` request.</param>
    /// <returns>A new 2D or 3D sprite node value</returns>
    public Model.SceneNodeValue CreateSprite(GeneratorSpriteCreateOptions options) => api.CreateSprite(new Model.GeneratorSpriteCreateRequest(options.Additive, options.Dimension, options.Origin, options.Origin3d, options.TexturePath));

    /// <summary>
    /// A `Triangle3d.create` request.
    /// </summary>
    /// <param name="TexturePath">The triangle texture path.</param>
    /// <returns>A new 3D triangle node</returns>
    public Model.Node3dInput CreateTriangle(string TexturePath) =>
        CreateTriangle(new Triangle3dCreateOptions { TexturePath = TexturePath });

    /// <summary>
    /// A `Triangle3d.create` request.
    /// </summary>
    /// <param name="TexturePath">The triangle texture path.</param>
    /// <param name="BitmapSize">The texture size used for scale conversion.</param>
    /// <returns>A new 3D triangle node</returns>
    public Model.Node3dInput CreateTriangle(string TexturePath, List<double> BitmapSize) =>
        CreateTriangle(new Triangle3dCreateOptions { TexturePath = TexturePath, BitmapSize = BitmapSize });

    /// <summary>
    /// A `Triangle3d.create` request.
    /// </summary>
    /// <param name="TexturePath">The triangle texture path.</param>
    /// <param name="BitmapSize">The texture size used for scale conversion.</param>
    /// <param name="Origin">The triangle anchor origin id (`0..8`).</param>
    /// <returns>A new 3D triangle node</returns>
    public Model.Node3dInput CreateTriangle(string TexturePath, List<double> BitmapSize, int? Origin) =>
        CreateTriangle(new Triangle3dCreateOptions { TexturePath = TexturePath, BitmapSize = BitmapSize, Origin = Origin });

    /// <summary>
    /// A `Triangle3d.create` request.
    /// </summary>
    /// <param name="options">A `Triangle3d.create` request.</param>
    /// <returns>A new 3D triangle node</returns>
    public Model.Node3dInput CreateTriangle(Triangle3dCreateOptions options) => api.CreateTriangle(new Model.Triangle3dCreateRequest(options.BitmapSize, options.Origin, options.TexturePath));

    /// <summary>
    /// A `Generator.createScene` request: the scene dimension.
    /// </summary>
    /// <param name="Kind">The dimension of the empty scene.</param>
    /// <returns>An empty world value</returns>
    public Model.SceneInput CreateWorld(Model.SceneKind Kind) =>
        CreateWorld(new SceneCreateOptions { Kind = Kind });

    /// <summary>
    /// A `Generator.createScene` request: the scene dimension.
    /// </summary>
    /// <param name="options">A `Generator.createScene` request: the scene dimension.</param>
    /// <returns>An empty world value</returns>
    public Model.SceneInput CreateWorld(SceneCreateOptions options) => api.CreateWorld(new Model.SceneCreateRequest(options.Kind));

    /// <summary>
    /// Calls the Generator.generate bridge operation.
    /// </summary>
    /// <returns>The built storyboard model</returns>
    public Model.Storyboard Generate() => api.Generate();

    /// <summary>
    /// A `Generator.generateScene` request: the scene to bake.
    /// </summary>
    /// <param name="Scene">The 2D or 3D scene.</param>
    /// <returns>The baked storyboard model</returns>
    public Model.Storyboard GenerateScene(Model.SceneInput Scene) =>
        GenerateScene(new SceneGenerateOptions { Scene = Scene });

    /// <summary>
    /// A `Generator.generateScene` request: the scene to bake.
    /// </summary>
    /// <param name="options">A `Generator.generateScene` request: the scene to bake.</param>
    /// <returns>The baked storyboard model</returns>
    public Model.Storyboard GenerateScene(SceneGenerateOptions options) => api.GenerateScene(new Model.SceneGenerateRequest(options.Scene));

    /// <summary>
    /// Resolve (or create) a layer by name.
    /// </summary>
    /// <param name="Name">The layer name.</param>
    /// <returns>The layer handle</returns>
    public int GetLayer(string Name) =>
        GetLayer(new LayerHandleOptions { Name = Name });

    /// <summary>
    /// Resolve (or create) a layer by name.
    /// </summary>
    /// <param name="options">Resolve (or create) a layer by name.</param>
    /// <returns>The layer handle</returns>
    public int GetLayer(LayerHandleOptions options) => api.GetLayer(new Model.LayerHandleRequest(options.Name)).Layer;

    /// <summary>
    /// A request carrying a block of text (an effect script, `.osu` or `.osb`).
    /// </summary>
    /// <param name="Text">The text payload.</param>
    /// <returns>The sprite count after import</returns>
    public int ImportOsb(string Text) =>
        ImportOsb(new TextOptions { Text = Text });

    /// <summary>
    /// A request carrying a block of text (an effect script, `.osu` or `.osb`).
    /// </summary>
    /// <param name="options">A request carrying a block of text (an effect script, `.osu` or `.osb`).</param>
    /// <returns>The sprite count after import</returns>
    public int ImportOsb(TextOptions options) => api.ImportOsb(new Model.TextRequest(options.Text)).SpriteCount;

    /// <summary>
    /// Resolve (or create) a layer by name.
    /// </summary>
    /// <param name="Name">The layer name.</param>
    /// <returns>The layer handle</returns>
    public int LayerHandle(string Name) =>
        LayerHandle(new LayerHandleOptions { Name = Name });

    /// <summary>
    /// Resolve (or create) a layer by name.
    /// </summary>
    /// <param name="options">Resolve (or create) a layer by name.</param>
    /// <returns>The layer handle</returns>
    public int LayerHandle(LayerHandleOptions options) => api.LayerHandle(new Model.LayerHandleRequest(options.Name)).Layer;

    /// <summary>
    /// A request carrying a block of text (an effect script, `.osu` or `.osb`).
    /// </summary>
    /// <param name="Text">The text payload.</param>
    /// <returns>A summary of the loaded beatmap</returns>
    public Model.LoadBeatmapResult LoadBeatmap(string Text) =>
        LoadBeatmap(new TextOptions { Text = Text });

    /// <summary>
    /// A request carrying a block of text (an effect script, `.osu` or `.osb`).
    /// </summary>
    /// <param name="options">A request carrying a block of text (an effect script, `.osu` or `.osb`).</param>
    /// <returns>A summary of the loaded beatmap</returns>
    public Model.LoadBeatmapResult LoadBeatmap(TextOptions options) => api.LoadBeatmap(new Model.TextRequest(options.Text));

    /// <summary>
    /// A deterministic random request.
    /// </summary>
    /// <param name="Max">The exclusive upper bound.</param>
    /// <param name="Min">The inclusive lower bound.</param>
    /// <returns>A deterministic random value</returns>
    public double Random(double Max, double Min) =>
        Random(new RandomOptions { Max = Max, Min = Min });

    /// <summary>
    /// A deterministic random request.
    /// </summary>
    /// <param name="options">A deterministic random request.</param>
    /// <returns>A deterministic random value</returns>
    public double Random(RandomOptions options) => api.Random(new Model.RandomRequest(options.Max, options.Min)).Value;

    /// <summary>
    /// Calls the Generator.rollbackTransaction bridge operation.
    /// </summary>
    /// <returns>Whether a transaction was rolled back</returns>
    public bool RollbackTransaction() => api.RollbackTransaction().Value;

    /// <summary>
    /// Calls the Generator.spriteCount bridge operation.
    /// </summary>
    /// <returns>The storyboard sprite count</returns>
    public int SpriteCount() => api.SpriteCount().SpriteCount;

    /// <summary>
    /// Calls the Generator.storyboard bridge operation.
    /// </summary>
    /// <returns>The built storyboard model</returns>
    public Model.Storyboard Storyboard() => api.Storyboard();

    /// <summary>
    /// A time query.
    /// </summary>
    /// <param name="Time">The time in milliseconds.</param>
    /// <returns>The active red timing point</returns>
    public Model.ControlPoint TimingPointAt(double Time) =>
        TimingPointAt(new TimeOptions { Time = Time });

    /// <summary>
    /// A time query.
    /// </summary>
    /// <param name="options">A time query.</param>
    /// <returns>The active red timing point</returns>
    public Model.ControlPoint TimingPointAt(TimeOptions options) => api.TimingPointAt(new Model.TimeRequest(options.Time));
}
