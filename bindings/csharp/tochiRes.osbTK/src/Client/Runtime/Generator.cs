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
    /// A request carrying a single file path.
    /// </summary>
    /// <param name="Path">The input file path.</param>
    public void AddDependency(string Path) =>
        this.AddDependency(new PathOptions { Path = Path });

    /// <summary>
    /// A request carrying a single file path.
    /// </summary>
    /// <param name="options">A request carrying a single file path.</param>
    public void AddDependency(PathOptions options)
    {
        api.AddDependency(new Model.PathRequest(options.Path));
    }

    /// <summary>
    /// Calls the Generator.audioDuration bridge operation.
    /// </summary>
    /// <returns>The loaded audio duration in milliseconds</returns>
    public double AudioDuration() => api.AudioDuration().AudioDuration;

    /// <summary>
    /// Calls the Generator.beatmap bridge operation.
    /// </summary>
    /// <returns>The loaded beatmap, or null</returns>
    public Model.Beatmap Beatmap() => api.Beatmap();

    /// <summary>
    /// Calls the Generator.beatmapCount bridge operation.
    /// </summary>
    /// <returns>The number of loaded beatmaps</returns>
    public double BeatmapCount() => api.BeatmapCount().Value;

    /// <summary>
    /// Calls the Generator.beatmaps bridge operation.
    /// </summary>
    /// <returns>The loaded beatmaps</returns>
    public Model.BeatmapsResult Beatmaps() => api.Beatmaps();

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
    /// Configure generator context paths and metadata.
    /// </summary>
    /// <returns>The updated generator context metadata</returns>
    public Model.GeneratorContextInfo ConfigureContext() =>
        this.ConfigureContext(new GeneratorContextOptions {  });

    /// <summary>
    /// Configure generator context paths and metadata.
    /// </summary>
    /// <param name="BaseName">The script base identifier.</param>
    /// <returns>The updated generator context metadata</returns>
    public Model.GeneratorContextInfo ConfigureContext(string BaseName) =>
        this.ConfigureContext(new GeneratorContextOptions { BaseName = BaseName });

    /// <summary>
    /// Configure generator context paths and metadata.
    /// </summary>
    /// <param name="BaseName">The script base identifier.</param>
    /// <param name="MapsetPath">The mapset root directory.</param>
    /// <returns>The updated generator context metadata</returns>
    public Model.GeneratorContextInfo ConfigureContext(string BaseName, string MapsetPath) =>
        this.ConfigureContext(new GeneratorContextOptions { BaseName = BaseName, MapsetPath = MapsetPath });

    /// <summary>
    /// Configure generator context paths and metadata.
    /// </summary>
    /// <param name="BaseName">The script base identifier.</param>
    /// <param name="MapsetPath">The mapset root directory.</param>
    /// <param name="Multithreaded">Whether the effect is marked multithreaded.</param>
    /// <returns>The updated generator context metadata</returns>
    public Model.GeneratorContextInfo ConfigureContext(string BaseName, string MapsetPath, bool? Multithreaded) =>
        this.ConfigureContext(new GeneratorContextOptions { BaseName = BaseName, MapsetPath = MapsetPath, Multithreaded = Multithreaded });

    /// <summary>
    /// Configure generator context paths and metadata.
    /// </summary>
    /// <param name="BaseName">The script base identifier.</param>
    /// <param name="MapsetPath">The mapset root directory.</param>
    /// <param name="Multithreaded">Whether the effect is marked multithreaded.</param>
    /// <param name="Name">The script name.</param>
    /// <returns>The updated generator context metadata</returns>
    public Model.GeneratorContextInfo ConfigureContext(string BaseName, string MapsetPath, bool? Multithreaded, string Name) =>
        this.ConfigureContext(new GeneratorContextOptions { BaseName = BaseName, MapsetPath = MapsetPath, Multithreaded = Multithreaded, Name = Name });

    /// <summary>
    /// Configure generator context paths and metadata.
    /// </summary>
    /// <param name="BaseName">The script base identifier.</param>
    /// <param name="MapsetPath">The mapset root directory.</param>
    /// <param name="Multithreaded">Whether the effect is marked multithreaded.</param>
    /// <param name="Name">The script name.</param>
    /// <param name="ProjectPath">The project root directory.</param>
    /// <returns>The updated generator context metadata</returns>
    public Model.GeneratorContextInfo ConfigureContext(string BaseName, string MapsetPath, bool? Multithreaded, string Name, string ProjectPath) =>
        this.ConfigureContext(new GeneratorContextOptions { BaseName = BaseName, MapsetPath = MapsetPath, Multithreaded = Multithreaded, Name = Name, ProjectPath = ProjectPath });

    /// <summary>
    /// Configure generator context paths and metadata.
    /// </summary>
    /// <param name="BaseName">The script base identifier.</param>
    /// <param name="MapsetPath">The mapset root directory.</param>
    /// <param name="Multithreaded">Whether the effect is marked multithreaded.</param>
    /// <param name="Name">The script name.</param>
    /// <param name="ProjectPath">The project root directory.</param>
    /// <param name="RandomSeed">Optionally reseed the deterministic RNG.</param>
    /// <returns>The updated generator context metadata</returns>
    public Model.GeneratorContextInfo ConfigureContext(string BaseName, string MapsetPath, bool? Multithreaded, string Name, string ProjectPath, int? RandomSeed) =>
        this.ConfigureContext(new GeneratorContextOptions { BaseName = BaseName, MapsetPath = MapsetPath, Multithreaded = Multithreaded, Name = Name, ProjectPath = ProjectPath, RandomSeed = RandomSeed });

    /// <summary>
    /// Configure generator context paths and metadata.
    /// </summary>
    /// <param name="BaseName">The script base identifier.</param>
    /// <param name="MapsetPath">The mapset root directory.</param>
    /// <param name="Multithreaded">Whether the effect is marked multithreaded.</param>
    /// <param name="Name">The script name.</param>
    /// <param name="ProjectPath">The project root directory.</param>
    /// <param name="RandomSeed">Optionally reseed the deterministic RNG.</param>
    /// <param name="StoryboardFolder">The storyboard folder name.</param>
    /// <returns>The updated generator context metadata</returns>
    public Model.GeneratorContextInfo ConfigureContext(string BaseName, string MapsetPath, bool? Multithreaded, string Name, string ProjectPath, int? RandomSeed, string StoryboardFolder) =>
        this.ConfigureContext(new GeneratorContextOptions { BaseName = BaseName, MapsetPath = MapsetPath, Multithreaded = Multithreaded, Name = Name, ProjectPath = ProjectPath, RandomSeed = RandomSeed, StoryboardFolder = StoryboardFolder });

    /// <summary>
    /// Configure generator context paths and metadata.
    /// </summary>
    /// <param name="options">Configure generator context paths and metadata.</param>
    /// <returns>The updated generator context metadata</returns>
    public Model.GeneratorContextInfo ConfigureContext(GeneratorContextOptions options) => api.ConfigureContext(new Model.GeneratorContextRequest(options.BaseName, options.MapsetPath, options.Multithreaded, options.Name, options.ProjectPath, options.RandomSeed, options.StoryboardFolder));

    /// <summary>
    /// Calls the Generator.contextInfo bridge operation.
    /// </summary>
    /// <returns>The generator context metadata</returns>
    public Model.GeneratorContextInfo ContextInfo() => api.ContextInfo();

    /// <summary>
    /// A time query.
    /// </summary>
    /// <param name="Time">The time in milliseconds.</param>
    /// <returns>The active control point, or null</returns>
    public Model.ControlPoint ControlPointAt(double Time) =>
        this.ControlPointAt(new TimeOptions { Time = Time });

    /// <summary>
    /// A time query.
    /// </summary>
    /// <param name="options">A time query.</param>
    /// <returns>The active control point, or null</returns>
    public Model.ControlPoint ControlPointAt(TimeOptions options) => api.ControlPointAt(new Model.TimeRequest(options.Time));

    /// <summary>
    /// Calls the Generator.controlPoints bridge operation.
    /// </summary>
    /// <returns>The active beatmap's control points</returns>
    public Model.ControlPointsResult ControlPoints() => api.ControlPoints();

    /// <summary>
    /// A `Generator.createCamera` request.
    /// </summary>
    /// <param name="Dimension">The scene dimension.</param>
    /// <returns>A new 2D or 3D camera value</returns>
    public Model.SceneCameraValue CreateCamera(Model.SceneKind Dimension) =>
        this.CreateCamera(new GeneratorCameraCreateOptions { Dimension = Dimension });

    /// <summary>
    /// A `Generator.createCamera` request.
    /// </summary>
    /// <param name="Dimension">The scene dimension.</param>
    /// <param name="Kind">The 3D projection kind (ignored for 2D cameras).</param>
    /// <returns>A new 2D or 3D camera value</returns>
    public Model.SceneCameraValue CreateCamera(Model.SceneKind Dimension, Model.Camera3dKind? Kind) =>
        this.CreateCamera(new GeneratorCameraCreateOptions { Dimension = Dimension, Kind = Kind });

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
        this.CreateLayer(new LayerHandleOptions { Name = Name });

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
        this.CreateLine(new Line3dCreateOptions { TexturePath = TexturePath });

    /// <summary>
    /// A `Line3d.create` request.
    /// </summary>
    /// <param name="TexturePath">The line texture path.</param>
    /// <param name="BitmapSize">The texture size used for scale conversion.</param>
    /// <returns>A new 3D line node</returns>
    public Model.Node3dInput CreateLine(string TexturePath, List<double> BitmapSize) =>
        this.CreateLine(new Line3dCreateOptions { TexturePath = TexturePath, BitmapSize = BitmapSize });

    /// <summary>
    /// A `Line3d.create` request.
    /// </summary>
    /// <param name="TexturePath">The line texture path.</param>
    /// <param name="BitmapSize">The texture size used for scale conversion.</param>
    /// <param name="Origin">The line anchor origin id (`0..8`).</param>
    /// <returns>A new 3D line node</returns>
    public Model.Node3dInput CreateLine(string TexturePath, List<double> BitmapSize, int? Origin) =>
        this.CreateLine(new Line3dCreateOptions { TexturePath = TexturePath, BitmapSize = BitmapSize, Origin = Origin });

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
        this.CreateMesh(new Mesh3dCreateOptions {  });

    /// <summary>
    /// A `Mesh3d.create` request.
    /// </summary>
    /// <param name="Name">A label for debugging.</param>
    /// <returns>A new 3D mesh node</returns>
    public Model.Node3dInput CreateMesh(string Name) =>
        this.CreateMesh(new Mesh3dCreateOptions { Name = Name });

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
        this.CreateNode(new GeneratorNodeCreateOptions { Dimension = Dimension });

    /// <summary>
    /// A `Generator.createNode` request.
    /// </summary>
    /// <param name="Dimension">The scene dimension.</param>
    /// <param name="Layer">The osu! layer.</param>
    /// <returns>A new 2D or 3D node value</returns>
    public Model.SceneNodeValue CreateNode(Model.SceneKind Dimension, Model.OsbLayer? Layer) =>
        this.CreateNode(new GeneratorNodeCreateOptions { Dimension = Dimension, Layer = Layer });

    /// <summary>
    /// A `Generator.createNode` request.
    /// </summary>
    /// <param name="Dimension">The scene dimension.</param>
    /// <param name="Layer">The osu! layer.</param>
    /// <param name="Name">A label for debugging.</param>
    /// <returns>A new 2D or 3D node value</returns>
    public Model.SceneNodeValue CreateNode(Model.SceneKind Dimension, Model.OsbLayer? Layer, string Name) =>
        this.CreateNode(new GeneratorNodeCreateOptions { Dimension = Dimension, Layer = Layer, Name = Name });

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
        this.CreateScene(new SceneCreateOptions { Kind = Kind });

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
        this.CreateSegment(new GeneratorSegmentOptions { Parent = Parent });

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
        this.CreateSprite(new GeneratorSpriteCreateOptions { Dimension = Dimension, TexturePath = TexturePath });

    /// <summary>
    /// A `Generator.createSprite` request.
    /// </summary>
    /// <param name="Dimension">The scene dimension.</param>
    /// <param name="TexturePath">The sprite texture path.</param>
    /// <param name="Additive">Whether the sprite composites additively.</param>
    /// <returns>A new 2D or 3D sprite node value</returns>
    public Model.SceneNodeValue CreateSprite(Model.SceneKind Dimension, string TexturePath, bool? Additive) =>
        this.CreateSprite(new GeneratorSpriteCreateOptions { Dimension = Dimension, TexturePath = TexturePath, Additive = Additive });

    /// <summary>
    /// A `Generator.createSprite` request.
    /// </summary>
    /// <param name="Dimension">The scene dimension.</param>
    /// <param name="TexturePath">The sprite texture path.</param>
    /// <param name="Additive">Whether the sprite composites additively.</param>
    /// <param name="Origin">The 2D anchor origin (used for `scene2d`).</param>
    /// <returns>A new 2D or 3D sprite node value</returns>
    public Model.SceneNodeValue CreateSprite(Model.SceneKind Dimension, string TexturePath, bool? Additive, Model.OsbOrigin? Origin) =>
        this.CreateSprite(new GeneratorSpriteCreateOptions { Dimension = Dimension, TexturePath = TexturePath, Additive = Additive, Origin = Origin });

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
        this.CreateSprite(new GeneratorSpriteCreateOptions { Dimension = Dimension, TexturePath = TexturePath, Additive = Additive, Origin = Origin, Origin3d = Origin3d });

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
        this.CreateTriangle(new Triangle3dCreateOptions { TexturePath = TexturePath });

    /// <summary>
    /// A `Triangle3d.create` request.
    /// </summary>
    /// <param name="TexturePath">The triangle texture path.</param>
    /// <param name="BitmapSize">The texture size used for scale conversion.</param>
    /// <returns>A new 3D triangle node</returns>
    public Model.Node3dInput CreateTriangle(string TexturePath, List<double> BitmapSize) =>
        this.CreateTriangle(new Triangle3dCreateOptions { TexturePath = TexturePath, BitmapSize = BitmapSize });

    /// <summary>
    /// A `Triangle3d.create` request.
    /// </summary>
    /// <param name="TexturePath">The triangle texture path.</param>
    /// <param name="BitmapSize">The texture size used for scale conversion.</param>
    /// <param name="Origin">The triangle anchor origin id (`0..8`).</param>
    /// <returns>A new 3D triangle node</returns>
    public Model.Node3dInput CreateTriangle(string TexturePath, List<double> BitmapSize, int? Origin) =>
        this.CreateTriangle(new Triangle3dCreateOptions { TexturePath = TexturePath, BitmapSize = BitmapSize, Origin = Origin });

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
        this.CreateWorld(new SceneCreateOptions { Kind = Kind });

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
        this.GenerateScene(new SceneGenerateOptions { Scene = Scene });

    /// <summary>
    /// A `Generator.generateScene` request: the scene to bake.
    /// </summary>
    /// <param name="options">A `Generator.generateScene` request: the scene to bake.</param>
    /// <returns>The baked storyboard model</returns>
    public Model.Storyboard GenerateScene(SceneGenerateOptions options) => api.GenerateScene(new Model.SceneGenerateRequest(options.Scene));

    /// <summary>
    /// A request naming a beatmap difficulty.
    /// </summary>
    /// <param name="Name">The beatmap difficulty name (`version`).</param>
    /// <returns>The named beatmap, or null</returns>
    public Model.Beatmap GetBeatmap(string Name) =>
        this.GetBeatmap(new BeatmapNameOptions { Name = Name });

    /// <summary>
    /// A request naming a beatmap difficulty.
    /// </summary>
    /// <param name="options">A request naming a beatmap difficulty.</param>
    /// <returns>The named beatmap, or null</returns>
    public Model.Beatmap GetBeatmap(BeatmapNameOptions options) => api.GetBeatmap(new Model.BeatmapNameRequest(options.Name));

    /// <summary>
    /// A request carrying a single file path.
    /// </summary>
    /// <param name="Path">The input file path.</param>
    /// <returns>The image dimensions at an arbitrary path</returns>
    public Model.BitmapInfo GetBitmap(string Path) =>
        this.GetBitmap(new PathOptions { Path = Path });

    /// <summary>
    /// A request carrying a single file path.
    /// </summary>
    /// <param name="options">A request carrying a single file path.</param>
    /// <returns>The image dimensions at an arbitrary path</returns>
    public Model.BitmapInfo GetBitmap(PathOptions options) => api.GetBitmap(new Model.PathRequest(options.Path));

    /// <summary>
    /// An FFT request against the runtime's loaded audio.
    /// </summary>
    /// <param name="Time">Sample time in milliseconds.</param>
    /// <param name="Magnitudes">Number of frequency bins.</param>
    /// <returns>The FFT magnitudes</returns>
    public Model.FftResult GetFft(double Time, int Magnitudes) =>
        this.GetFft(new GetFftOptions { Time = Time, Magnitudes = Magnitudes });

    /// <summary>
    /// An FFT request against the runtime's loaded audio.
    /// </summary>
    /// <param name="Time">Sample time in milliseconds.</param>
    /// <param name="Magnitudes">Number of frequency bins.</param>
    /// <param name="Cutoff">A normalization cut-off fraction in `0..=1`.</param>
    /// <returns>The FFT magnitudes</returns>
    public Model.FftResult GetFft(double Time, int Magnitudes, double? Cutoff) =>
        this.GetFft(new GetFftOptions { Time = Time, Magnitudes = Magnitudes, Cutoff = Cutoff });

    /// <summary>
    /// An FFT request against the runtime's loaded audio.
    /// </summary>
    /// <param name="Time">Sample time in milliseconds.</param>
    /// <param name="Magnitudes">Number of frequency bins.</param>
    /// <param name="Cutoff">A normalization cut-off fraction in `0..=1`.</param>
    /// <param name="Easing">The easing applied across the bins.</param>
    /// <returns>The FFT magnitudes</returns>
    public Model.FftResult GetFft(double Time, int Magnitudes, double? Cutoff, Model.Easing? Easing) =>
        this.GetFft(new GetFftOptions { Time = Time, Magnitudes = Magnitudes, Cutoff = Cutoff, Easing = Easing });

    /// <summary>
    /// An FFT request against the runtime's loaded audio.
    /// </summary>
    /// <param name="Time">Sample time in milliseconds.</param>
    /// <param name="Magnitudes">Number of frequency bins.</param>
    /// <param name="Cutoff">A normalization cut-off fraction in `0..=1`.</param>
    /// <param name="Easing">The easing applied across the bins.</param>
    /// <param name="FloatingPointValues">Number of raw FFT floating-point values (default 1024).</param>
    /// <returns>The FFT magnitudes</returns>
    public Model.FftResult GetFft(double Time, int Magnitudes, double? Cutoff, Model.Easing? Easing, int? FloatingPointValues) =>
        this.GetFft(new GetFftOptions { Time = Time, Magnitudes = Magnitudes, Cutoff = Cutoff, Easing = Easing, FloatingPointValues = FloatingPointValues });

    /// <summary>
    /// An FFT request against the runtime's loaded audio.
    /// </summary>
    /// <param name="Time">Sample time in milliseconds.</param>
    /// <param name="Magnitudes">Number of frequency bins.</param>
    /// <param name="Cutoff">A normalization cut-off fraction in `0..=1`.</param>
    /// <param name="Easing">The easing applied across the bins.</param>
    /// <param name="FloatingPointValues">Number of raw FFT floating-point values (default 1024).</param>
    /// <param name="FrequencyCutoff">A frequency cut-off in hertz (enables advanced spectrum sampling).</param>
    /// <returns>The FFT magnitudes</returns>
    public Model.FftResult GetFft(double Time, int Magnitudes, double? Cutoff, Model.Easing? Easing, int? FloatingPointValues, double? FrequencyCutoff) =>
        this.GetFft(new GetFftOptions { Time = Time, Magnitudes = Magnitudes, Cutoff = Cutoff, Easing = Easing, FloatingPointValues = FloatingPointValues, FrequencyCutoff = FrequencyCutoff });

    /// <summary>
    /// An FFT request against the runtime's loaded audio.
    /// </summary>
    /// <param name="Time">Sample time in milliseconds.</param>
    /// <param name="Magnitudes">Number of frequency bins.</param>
    /// <param name="Cutoff">A normalization cut-off fraction in `0..=1`.</param>
    /// <param name="Easing">The easing applied across the bins.</param>
    /// <param name="FloatingPointValues">Number of raw FFT floating-point values (default 1024).</param>
    /// <param name="FrequencyCutoff">A frequency cut-off in hertz (enables advanced spectrum sampling).</param>
    /// <param name="LengthMultiplier">Output length multiplier (source default 10 for advanced sampling).</param>
    /// <returns>The FFT magnitudes</returns>
    public Model.FftResult GetFft(double Time, int Magnitudes, double? Cutoff, Model.Easing? Easing, int? FloatingPointValues, double? FrequencyCutoff, int? LengthMultiplier) =>
        this.GetFft(new GetFftOptions { Time = Time, Magnitudes = Magnitudes, Cutoff = Cutoff, Easing = Easing, FloatingPointValues = FloatingPointValues, FrequencyCutoff = FrequencyCutoff, LengthMultiplier = LengthMultiplier });

    /// <summary>
    /// An FFT request against the runtime's loaded audio.
    /// </summary>
    /// <param name="Time">Sample time in milliseconds.</param>
    /// <param name="Magnitudes">Number of frequency bins.</param>
    /// <param name="Cutoff">A normalization cut-off fraction in `0..=1`.</param>
    /// <param name="Easing">The easing applied across the bins.</param>
    /// <param name="FloatingPointValues">Number of raw FFT floating-point values (default 1024).</param>
    /// <param name="FrequencyCutoff">A frequency cut-off in hertz (enables advanced spectrum sampling).</param>
    /// <param name="LengthMultiplier">Output length multiplier (source default 10 for advanced sampling).</param>
    /// <param name="Path">Optional audio path (relative to the mapset root) to sample instead of the loaded audio.</param>
    /// <returns>The FFT magnitudes</returns>
    public Model.FftResult GetFft(double Time, int Magnitudes, double? Cutoff, Model.Easing? Easing, int? FloatingPointValues, double? FrequencyCutoff, int? LengthMultiplier, string Path) =>
        this.GetFft(new GetFftOptions { Time = Time, Magnitudes = Magnitudes, Cutoff = Cutoff, Easing = Easing, FloatingPointValues = FloatingPointValues, FrequencyCutoff = FrequencyCutoff, LengthMultiplier = LengthMultiplier, Path = Path });

    /// <summary>
    /// An FFT request against the runtime's loaded audio.
    /// </summary>
    /// <param name="Time">Sample time in milliseconds.</param>
    /// <param name="Magnitudes">Number of frequency bins.</param>
    /// <param name="Cutoff">A normalization cut-off fraction in `0..=1`.</param>
    /// <param name="Easing">The easing applied across the bins.</param>
    /// <param name="FloatingPointValues">Number of raw FFT floating-point values (default 1024).</param>
    /// <param name="FrequencyCutoff">A frequency cut-off in hertz (enables advanced spectrum sampling).</param>
    /// <param name="LengthMultiplier">Output length multiplier (source default 10 for advanced sampling).</param>
    /// <param name="Path">Optional audio path (relative to the mapset root) to sample instead of the loaded audio.</param>
    /// <param name="SplitChannels">Whether to duplicate each bin into separate channel values.</param>
    /// <returns>The FFT magnitudes</returns>
    public Model.FftResult GetFft(double Time, int Magnitudes, double? Cutoff, Model.Easing? Easing, int? FloatingPointValues, double? FrequencyCutoff, int? LengthMultiplier, string Path, bool? SplitChannels) =>
        this.GetFft(new GetFftOptions { Time = Time, Magnitudes = Magnitudes, Cutoff = Cutoff, Easing = Easing, FloatingPointValues = FloatingPointValues, FrequencyCutoff = FrequencyCutoff, LengthMultiplier = LengthMultiplier, Path = Path, SplitChannels = SplitChannels });

    /// <summary>
    /// An FFT request against the runtime's loaded audio.
    /// </summary>
    /// <param name="Time">Sample time in milliseconds.</param>
    /// <param name="Magnitudes">Number of frequency bins.</param>
    /// <param name="Cutoff">A normalization cut-off fraction in `0..=1`.</param>
    /// <param name="Easing">The easing applied across the bins.</param>
    /// <param name="FloatingPointValues">Number of raw FFT floating-point values (default 1024).</param>
    /// <param name="FrequencyCutoff">A frequency cut-off in hertz (enables advanced spectrum sampling).</param>
    /// <param name="LengthMultiplier">Output length multiplier (source default 10 for advanced sampling).</param>
    /// <param name="Path">Optional audio path (relative to the mapset root) to sample instead of the loaded audio.</param>
    /// <param name="SplitChannels">Whether to duplicate each bin into separate channel values.</param>
    /// <param name="Stretch">Spectrum stretch factor (1.0 by default).</param>
    /// <returns>The FFT magnitudes</returns>
    public Model.FftResult GetFft(double Time, int Magnitudes, double? Cutoff, Model.Easing? Easing, int? FloatingPointValues, double? FrequencyCutoff, int? LengthMultiplier, string Path, bool? SplitChannels, double? Stretch) =>
        this.GetFft(new GetFftOptions { Time = Time, Magnitudes = Magnitudes, Cutoff = Cutoff, Easing = Easing, FloatingPointValues = FloatingPointValues, FrequencyCutoff = FrequencyCutoff, LengthMultiplier = LengthMultiplier, Path = Path, SplitChannels = SplitChannels, Stretch = Stretch });

    /// <summary>
    /// An FFT request against the runtime's loaded audio.
    /// </summary>
    /// <param name="options">An FFT request against the runtime's loaded audio.</param>
    /// <returns>The FFT magnitudes</returns>
    public Model.FftResult GetFft(GetFftOptions options) => api.GetFft(new Model.GetFftRequest(options.Cutoff, options.Easing, options.FloatingPointValues, options.FrequencyCutoff, options.LengthMultiplier, options.Magnitudes, options.Path, options.SplitChannels, options.Stretch, options.Time));

    /// <summary>
    /// Query the FFT frequency for an audio path or custom override.
    /// </summary>
    /// <returns>The FFT frequency in hertz</returns>
    public double GetFftFrequency() =>
        this.GetFftFrequency(new FftFrequencyOptions {  });

    /// <summary>
    /// Query the FFT frequency for an audio path or custom override.
    /// </summary>
    /// <param name="CustomFrequency">A positive custom frequency override in hertz.</param>
    /// <returns>The FFT frequency in hertz</returns>
    public double GetFftFrequency(double? CustomFrequency) =>
        this.GetFftFrequency(new FftFrequencyOptions { CustomFrequency = CustomFrequency });

    /// <summary>
    /// Query the FFT frequency for an audio path or custom override.
    /// </summary>
    /// <param name="CustomFrequency">A positive custom frequency override in hertz.</param>
    /// <param name="Path">Optional audio path (relative to the mapset root) to inspect.</param>
    /// <returns>The FFT frequency in hertz</returns>
    public double GetFftFrequency(double? CustomFrequency, string Path) =>
        this.GetFftFrequency(new FftFrequencyOptions { CustomFrequency = CustomFrequency, Path = Path });

    /// <summary>
    /// Query the FFT frequency for an audio path or custom override.
    /// </summary>
    /// <param name="options">Query the FFT frequency for an audio path or custom override.</param>
    /// <returns>The FFT frequency in hertz</returns>
    public double GetFftFrequency(FftFrequencyOptions options) => api.GetFftFrequency(new Model.FftFrequencyRequest(options.CustomFrequency, options.Path)).Value;

    /// <summary>
    /// Resolve (or create) a layer by name.
    /// </summary>
    /// <param name="Name">The layer name.</param>
    /// <returns>The layer handle</returns>
    public int GetLayer(string Name) =>
        this.GetLayer(new LayerHandleOptions { Name = Name });

    /// <summary>
    /// Resolve (or create) a layer by name.
    /// </summary>
    /// <param name="options">Resolve (or create) a layer by name.</param>
    /// <returns>The layer handle</returns>
    public int GetLayer(LayerHandleOptions options) => api.GetLayer(new Model.LayerHandleRequest(options.Name)).Layer;

    /// <summary>
    /// A request carrying a single file path.
    /// </summary>
    /// <param name="Path">The input file path.</param>
    /// <returns>The mapset image dimensions</returns>
    public Model.BitmapInfo GetMapsetBitmap(string Path) =>
        this.GetMapsetBitmap(new PathOptions { Path = Path });

    /// <summary>
    /// A request carrying a single file path.
    /// </summary>
    /// <param name="options">A request carrying a single file path.</param>
    /// <returns>The mapset image dimensions</returns>
    public Model.BitmapInfo GetMapsetBitmap(PathOptions options) => api.GetMapsetBitmap(new Model.PathRequest(options.Path));

    /// <summary>
    /// A request carrying a single file path.
    /// </summary>
    /// <param name="Path">The input file path.</param>
    /// <returns>The project image dimensions</returns>
    public Model.BitmapInfo GetProjectBitmap(string Path) =>
        this.GetProjectBitmap(new PathOptions { Path = Path });

    /// <summary>
    /// A request carrying a single file path.
    /// </summary>
    /// <param name="options">A request carrying a single file path.</param>
    /// <returns>The project image dimensions</returns>
    public Model.BitmapInfo GetProjectBitmap(PathOptions options) => api.GetProjectBitmap(new Model.PathRequest(options.Path));

    /// <summary>
    /// Calls the Generator.hitObjects bridge operation.
    /// </summary>
    /// <returns>The active beatmap's hit objects</returns>
    public Model.HitObjectsResult HitObjects() => api.HitObjects();

    /// <summary>
    /// A request carrying a block of text (an effect script, `.osu` or `.osb`).
    /// </summary>
    /// <param name="Text">The text payload.</param>
    /// <returns>The sprite count after import</returns>
    public int ImportOsb(string Text) =>
        this.ImportOsb(new TextOptions { Text = Text });

    /// <summary>
    /// A request carrying a block of text (an effect script, `.osu` or `.osb`).
    /// </summary>
    /// <param name="options">A request carrying a block of text (an effect script, `.osu` or `.osb`).</param>
    /// <returns>The sprite count after import</returns>
    public int ImportOsb(TextOptions options) => api.ImportOsb(new Model.TextRequest(options.Text)).SpriteCount;

    /// <summary>
    /// A request carrying a single file path.
    /// </summary>
    /// <param name="Path">The input file path.</param>
    /// <returns>Whether the path is a registered dependency</returns>
    public bool IsWatched(string Path) =>
        this.IsWatched(new PathOptions { Path = Path });

    /// <summary>
    /// A request carrying a single file path.
    /// </summary>
    /// <param name="options">A request carrying a single file path.</param>
    /// <returns>Whether the path is a registered dependency</returns>
    public bool IsWatched(PathOptions options) => api.IsWatched(new Model.PathRequest(options.Path)).Value;

    /// <summary>
    /// Resolve (or create) a layer by name.
    /// </summary>
    /// <param name="Name">The layer name.</param>
    /// <returns>The layer handle</returns>
    public int LayerHandle(string Name) =>
        this.LayerHandle(new LayerHandleOptions { Name = Name });

    /// <summary>
    /// Resolve (or create) a layer by name.
    /// </summary>
    /// <param name="options">Resolve (or create) a layer by name.</param>
    /// <returns>The layer handle</returns>
    public int LayerHandle(LayerHandleOptions options) => api.LayerHandle(new Model.LayerHandleRequest(options.Name)).Layer;

    /// <summary>
    /// A request carrying a single file path.
    /// </summary>
    /// <param name="Path">The input file path.</param>
    /// <returns>The loaded audio duration in milliseconds</returns>
    public double LoadAudio(string Path) =>
        this.LoadAudio(new PathOptions { Path = Path });

    /// <summary>
    /// A request carrying a single file path.
    /// </summary>
    /// <param name="options">A request carrying a single file path.</param>
    /// <returns>The loaded audio duration in milliseconds</returns>
    public double LoadAudio(PathOptions options) => api.LoadAudio(new Model.PathRequest(options.Path)).AudioDuration;

    /// <summary>
    /// A request carrying a block of text (an effect script, `.osu` or `.osb`).
    /// </summary>
    /// <param name="Text">The text payload.</param>
    /// <returns>A summary of the loaded beatmap</returns>
    public Model.LoadBeatmapResult LoadBeatmap(string Text) =>
        this.LoadBeatmap(new TextOptions { Text = Text });

    /// <summary>
    /// A request carrying a block of text (an effect script, `.osu` or `.osb`).
    /// </summary>
    /// <param name="options">A request carrying a block of text (an effect script, `.osu` or `.osb`).</param>
    /// <returns>A summary of the loaded beatmap</returns>
    public Model.LoadBeatmapResult LoadBeatmap(TextOptions options) => api.LoadBeatmap(new Model.TextRequest(options.Text));

    /// <summary>
    /// A request carrying a single file path.
    /// </summary>
    /// <param name="Path">The input file path.</param>
    /// <returns>A summary of the loaded beatmap</returns>
    public Model.LoadBeatmapResult LoadBeatmapFile(string Path) =>
        this.LoadBeatmapFile(new PathOptions { Path = Path });

    /// <summary>
    /// A request carrying a single file path.
    /// </summary>
    /// <param name="options">A request carrying a single file path.</param>
    /// <returns>A summary of the loaded beatmap</returns>
    public Model.LoadBeatmapResult LoadBeatmapFile(PathOptions options) => api.LoadBeatmapFile(new Model.PathRequest(options.Path));

    /// <summary>
    /// A request carrying a single file path.
    /// </summary>
    /// <param name="Path">The input file path.</param>
    /// <returns>The beatmaps loaded from the mapset directory</returns>
    public Model.BeatmapsResult LoadMapset(string Path) =>
        this.LoadMapset(new PathOptions { Path = Path });

    /// <summary>
    /// A request carrying a single file path.
    /// </summary>
    /// <param name="options">A request carrying a single file path.</param>
    /// <returns>The beatmaps loaded from the mapset directory</returns>
    public Model.BeatmapsResult LoadMapset(PathOptions options) => api.LoadMapset(new Model.PathRequest(options.Path));

    /// <summary>
    /// A request carrying a block of text (an effect script, `.osu` or `.osb`).
    /// </summary>
    /// <param name="Text">The text payload.</param>
    public void Log(string Text) =>
        this.Log(new TextOptions { Text = Text });

    /// <summary>
    /// A request carrying a block of text (an effect script, `.osu` or `.osb`).
    /// </summary>
    /// <param name="options">A request carrying a block of text (an effect script, `.osu` or `.osb`).</param>
    public void Log(TextOptions options)
    {
        api.Log(new Model.TextRequest(options.Text));
    }

    /// <summary>
    /// Calls the Generator.logText bridge operation.
    /// </summary>
    /// <returns>The generator log text</returns>
    public string LogText() => api.LogText().Value;

    /// <summary>
    /// A deterministic random request.
    /// </summary>
    /// <param name="Max">The exclusive upper bound.</param>
    /// <param name="Min">The inclusive lower bound.</param>
    /// <returns>A deterministic random value</returns>
    public double Random(double Max, double Min) =>
        this.Random(new RandomOptions { Max = Max, Min = Min });

    /// <summary>
    /// A deterministic random request.
    /// </summary>
    /// <param name="options">A deterministic random request.</param>
    /// <returns>A deterministic random value</returns>
    public double Random(RandomOptions options) => api.Random(new Model.RandomRequest(options.Max, options.Min)).Value;

    /// <summary>
    /// An integer random request (`min..max` with an exclusive upper bound).
    /// </summary>
    /// <param name="Max">The exclusive upper bound.</param>
    /// <param name="Min">The inclusive lower bound.</param>
    /// <returns>A deterministic random integer in min..max</returns>
    public Model.IntResult RandomInt(int Max, int Min) =>
        this.RandomInt(new RandomIntOptions { Max = Max, Min = Min });

    /// <summary>
    /// An integer random request (`min..max` with an exclusive upper bound).
    /// </summary>
    /// <param name="options">An integer random request (`min..max` with an exclusive upper bound).</param>
    /// <returns>A deterministic random integer in min..max</returns>
    public Model.IntResult RandomInt(RandomIntOptions options) => api.RandomInt(new Model.RandomIntRequest(options.Max, options.Min));

    /// <summary>
    /// Calls the Generator.randomSeed bridge operation.
    /// </summary>
    /// <returns>The current RNG seed</returns>
    public Model.SeedResult RandomSeed() => api.RandomSeed();

    /// <summary>
    /// A request carrying a single file path.
    /// </summary>
    /// <param name="Path">The input file path.</param>
    /// <returns>The mapset file's text contents</returns>
    public string ReadMapsetFile(string Path) =>
        this.ReadMapsetFile(new PathOptions { Path = Path });

    /// <summary>
    /// A request carrying a single file path.
    /// </summary>
    /// <param name="options">A request carrying a single file path.</param>
    /// <returns>The mapset file's text contents</returns>
    public string ReadMapsetFile(PathOptions options) => api.ReadMapsetFile(new Model.PathRequest(options.Path)).Value;

    /// <summary>
    /// A request carrying a single file path.
    /// </summary>
    /// <param name="Path">The input file path.</param>
    /// <returns>The project file's text contents</returns>
    public string ReadProjectFile(string Path) =>
        this.ReadProjectFile(new PathOptions { Path = Path });

    /// <summary>
    /// A request carrying a single file path.
    /// </summary>
    /// <param name="options">A request carrying a single file path.</param>
    /// <returns>The project file's text contents</returns>
    public string ReadProjectFile(PathOptions options) => api.ReadProjectFile(new Model.PathRequest(options.Path)).Value;

    /// <summary>
    /// Calls the Generator.rollbackTransaction bridge operation.
    /// </summary>
    /// <returns>Whether a transaction was rolled back</returns>
    public bool RollbackTransaction() => api.RollbackTransaction().Value;

    /// <summary>
    /// Set the deterministic RNG seed.
    /// </summary>
    /// <param name="Seed">The new RNG seed.</param>
    /// <returns>The applied RNG seed</returns>
    public Model.SeedResult Seed(int Seed) =>
        this.Seed(new RandomSeedOptions { Seed = Seed });

    /// <summary>
    /// Set the deterministic RNG seed.
    /// </summary>
    /// <param name="options">Set the deterministic RNG seed.</param>
    /// <returns>The applied RNG seed</returns>
    public Model.SeedResult Seed(RandomSeedOptions options) => api.Seed(new Model.RandomSeedRequest(options.Seed));

    /// <summary>
    /// A request naming a beatmap difficulty.
    /// </summary>
    /// <param name="Name">The beatmap difficulty name (`version`).</param>
    /// <returns>Whether a beatmap with the name exists and is now active</returns>
    public bool SelectBeatmap(string Name) =>
        this.SelectBeatmap(new BeatmapNameOptions { Name = Name });

    /// <summary>
    /// A request naming a beatmap difficulty.
    /// </summary>
    /// <param name="options">A request naming a beatmap difficulty.</param>
    /// <returns>Whether a beatmap with the name exists and is now active</returns>
    public bool SelectBeatmap(BeatmapNameOptions options) => api.SelectBeatmap(new Model.BeatmapNameRequest(options.Name)).Value;

    /// <summary>
    /// A request carrying a block of text (an effect script, `.osu` or `.osb`).
    /// </summary>
    /// <param name="Text">The text payload.</param>
    public void SetLog(string Text) =>
        this.SetLog(new TextOptions { Text = Text });

    /// <summary>
    /// A request carrying a block of text (an effect script, `.osu` or `.osb`).
    /// </summary>
    /// <param name="options">A request carrying a block of text (an effect script, `.osu` or `.osb`).</param>
    public void SetLog(TextOptions options)
    {
        api.SetLog(new Model.TextRequest(options.Text));
    }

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
        this.TimingPointAt(new TimeOptions { Time = Time });

    /// <summary>
    /// A time query.
    /// </summary>
    /// <param name="options">A time query.</param>
    /// <returns>The active red timing point</returns>
    public Model.ControlPoint TimingPointAt(TimeOptions options) => api.TimingPointAt(new Model.TimeRequest(options.Time));

    /// <summary>
    /// Calls the Generator.timingPoints bridge operation.
    /// </summary>
    /// <returns>The active beatmap's red timing points</returns>
    public Model.TimingPointsResult TimingPoints() => api.TimingPoints();

    /// <summary>
    /// A runtime `Generator.timingTicks` request against the active beatmap.
    /// </summary>
    /// <param name="EndTime">The range end time in milliseconds.</param>
    /// <param name="SnapDivisor">The subdivision count per beat (for example `4` for quarter beats).</param>
    /// <param name="StartTime">The range start time in milliseconds.</param>
    /// <returns>The timing ticks in the requested range</returns>
    public Model.TimingTicksResult TimingTicks(double EndTime, int SnapDivisor, double StartTime) =>
        this.TimingTicks(new TimingTickSpanOptions { EndTime = EndTime, SnapDivisor = SnapDivisor, StartTime = StartTime });

    /// <summary>
    /// A runtime `Generator.timingTicks` request against the active beatmap.
    /// </summary>
    /// <param name="options">A runtime `Generator.timingTicks` request against the active beatmap.</param>
    /// <returns>The timing ticks in the requested range</returns>
    public Model.TimingTicksResult TimingTicks(TimingTickSpanOptions options) => api.TimingTicks(new Model.TimingTickSpanRequest(options.EndTime, options.SnapDivisor, options.StartTime));
}
