#nullable disable
using System;
using tochiRes.osbTK.Api;
using tochiRes.osbTK.Client;
using tochiRes.osbTK.Model;
using Model = tochiRes.osbTK.Model;
using AudioRuntime = global::tochiRes.osbTK.Client.Runtime.Audio;
using GroupRuntime = global::tochiRes.osbTK.Client.Runtime.Group;
using LayerRuntime = global::tochiRes.osbTK.Client.Runtime.Layer;
using SpriteRuntime = global::tochiRes.osbTK.Client.Runtime.Sprite;

namespace tochiRes.osbTK.Client.Base.Runtime;

/// <summary>
/// The abstract OsbClient `Generator` base client.
/// </summary>
public abstract class Generator : IDisposable
{
    private readonly GeneratorAPI api;

    /// <summary>
    /// Creates a new abstract `Generator` base client.
    /// </summary>
    protected Generator(Configuration configuration, GeneratorAPI api)
    {
        ClientConfiguration = configuration;
        this.api = api;
    }
    private IDisposable _clientLifetime;

    /// <summary>
    /// The client configuration used to construct child clients.
    /// </summary>
    protected Configuration ClientConfiguration { get; set; }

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
    public virtual void Dispose()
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

    /// <summary>Creates the public layer client for a layer handle.</summary>
    protected abstract LayerRuntime CreateLayerClient(int handle);

    /// <summary>Creates the public group client for a layer handle.</summary>
    protected abstract GroupRuntime CreateGroupClient(int handle);

    /// <summary>Creates the public sprite client for a layer/sprite handle pair.</summary>
    protected abstract SpriteRuntime CreateSpriteClient(int layer, int sprite);

    /// <summary>Creates the public audio client sharing this generator runtime.</summary>
    protected abstract AudioRuntime CreateAudioClient();

    /// <summary>
    /// Return the active timeline context's mapsets, selected difficulty, beatmap metadata and sampled BPM.
    /// </summary>
    /// <returns>The active timeline context information</returns>
    public Model.TimelineContextInfo ActiveContext() =>
        this.ActiveContext(new GeneratorTimelineInfoOptions {  });

    /// <summary>
    /// Return the active timeline context's mapsets, selected difficulty, beatmap metadata and sampled BPM.
    /// </summary>
    /// <param name="Time">The time in milliseconds used for the BPM sample (default `0`).</param>
    /// <returns>The active timeline context information</returns>
    public Model.TimelineContextInfo ActiveContext(double? Time) =>
        this.ActiveContext(new GeneratorTimelineInfoOptions { Time = Time });

    /// <summary>
    /// Return the active timeline context's mapsets, selected difficulty, beatmap metadata and sampled BPM.
    /// </summary>
    /// <param name="Time">The time in milliseconds used for the BPM sample (default `0`).</param>
    /// <param name="Timeline">The target timeline index (defaults to the active timeline).</param>
    /// <returns>The active timeline context information</returns>
    public Model.TimelineContextInfo ActiveContext(double? Time, int? Timeline) =>
        this.ActiveContext(new GeneratorTimelineInfoOptions { Time = Time, Timeline = Timeline });

    /// <summary>
    /// Return the active timeline context's mapsets, selected difficulty, beatmap metadata and sampled BPM.
    /// </summary>
    /// <param name="options">A generator runtime timeline context info query.</param>
    /// <returns>The active timeline context information</returns>
    public Model.TimelineContextInfo ActiveContext(GeneratorTimelineInfoOptions options) => api.ActiveContext(new Model.GeneratorTimelineInfoRequest(options.Time, options.Timeline));

    /// <summary>
    /// Select the active timeline at a time: the active-command timeline with the largest index.
    /// </summary>
    /// <returns>The active timeline selection</returns>
    public Model.ActiveItemResult ActiveTimeline() =>
        this.ActiveTimeline(new GeneratorTimelineInfoOptions {  });

    /// <summary>
    /// Select the active timeline at a time: the active-command timeline with the largest index.
    /// </summary>
    /// <param name="Time">The time in milliseconds used for the BPM sample (default `0`).</param>
    /// <returns>The active timeline selection</returns>
    public Model.ActiveItemResult ActiveTimeline(double? Time) =>
        this.ActiveTimeline(new GeneratorTimelineInfoOptions { Time = Time });

    /// <summary>
    /// Select the active timeline at a time: the active-command timeline with the largest index.
    /// </summary>
    /// <param name="Time">The time in milliseconds used for the BPM sample (default `0`).</param>
    /// <param name="Timeline">The target timeline index (defaults to the active timeline).</param>
    /// <returns>The active timeline selection</returns>
    public Model.ActiveItemResult ActiveTimeline(double? Time, int? Timeline) =>
        this.ActiveTimeline(new GeneratorTimelineInfoOptions { Time = Time, Timeline = Timeline });

    /// <summary>
    /// Select the active timeline at a time: the active-command timeline with the largest index.
    /// </summary>
    /// <param name="options">A generator runtime timeline context info query.</param>
    /// <returns>The active timeline selection</returns>
    public Model.ActiveItemResult ActiveTimeline(GeneratorTimelineInfoOptions options) => api.ActiveTimeline(new Model.GeneratorTimelineInfoRequest(options.Time, options.Timeline));

    /// <summary>
    /// Register a project-relative path as a generator dependency for host watching.
    /// </summary>
    /// <param name="Path">The input file path.</param>
    public void AddDependency(string Path) =>
        this.AddDependency(new PathOptions { Path = Path });

    /// <summary>
    /// Register a project-relative path as a generator dependency for host watching.
    /// </summary>
    /// <param name="options">A request carrying a single file path.</param>
    public void AddDependency(PathOptions options)
    {
        api.AddDependency(new Model.PathRequest(options.Path));
    }

    /// <summary>
    /// Assign an .osu difficulty to a runtime timeline mapset and optionally activate it.
    /// </summary>
    /// <param name="Beatmap">The `.osu` beatmap difficulty to assign.</param>
    /// <returns>The updated timeline context information</returns>
    public Model.TimelineContextInfo AssignDifficulty(Model.Beatmap Beatmap) =>
        this.AssignDifficulty(new GeneratorAssignDifficultyOptions { Beatmap = Beatmap });

    /// <summary>
    /// Assign an .osu difficulty to a runtime timeline mapset and optionally activate it.
    /// </summary>
    /// <param name="Beatmap">The `.osu` beatmap difficulty to assign.</param>
    /// <param name="Mapset">The target mapset name (defaults to the active mapset).</param>
    /// <returns>The updated timeline context information</returns>
    public Model.TimelineContextInfo AssignDifficulty(Model.Beatmap Beatmap, string Mapset) =>
        this.AssignDifficulty(new GeneratorAssignDifficultyOptions { Beatmap = Beatmap, Mapset = Mapset });

    /// <summary>
    /// Assign an .osu difficulty to a runtime timeline mapset and optionally activate it.
    /// </summary>
    /// <param name="Beatmap">The `.osu` beatmap difficulty to assign.</param>
    /// <param name="Mapset">The target mapset name (defaults to the active mapset).</param>
    /// <param name="Select">Whether to activate the difficulty (default `true`).</param>
    /// <returns>The updated timeline context information</returns>
    public Model.TimelineContextInfo AssignDifficulty(Model.Beatmap Beatmap, string Mapset, bool? Select) =>
        this.AssignDifficulty(new GeneratorAssignDifficultyOptions { Beatmap = Beatmap, Mapset = Mapset, Select = Select });

    /// <summary>
    /// Assign an .osu difficulty to a runtime timeline mapset and optionally activate it.
    /// </summary>
    /// <param name="Beatmap">The `.osu` beatmap difficulty to assign.</param>
    /// <param name="Mapset">The target mapset name (defaults to the active mapset).</param>
    /// <param name="Select">Whether to activate the difficulty (default `true`).</param>
    /// <param name="Timeline">The target timeline index (defaults to the active timeline).</param>
    /// <returns>The updated timeline context information</returns>
    public Model.TimelineContextInfo AssignDifficulty(Model.Beatmap Beatmap, string Mapset, bool? Select, int? Timeline) =>
        this.AssignDifficulty(new GeneratorAssignDifficultyOptions { Beatmap = Beatmap, Mapset = Mapset, Select = Select, Timeline = Timeline });

    /// <summary>
    /// Assign an .osu difficulty to a runtime timeline mapset and optionally activate it.
    /// </summary>
    /// <param name="options">A generator runtime difficulty assignment request.</param>
    /// <returns>The updated timeline context information</returns>
    public Model.TimelineContextInfo AssignDifficulty(GeneratorAssignDifficultyOptions options) => api.AssignDifficulty(new Model.GeneratorAssignDifficultyRequest(options.Beatmap, options.Mapset, options.Select, options.Timeline));

    /// <summary>
    /// Assign a mapset and its .osu difficulties to a runtime timeline and optionally activate it.
    /// </summary>
    /// <param name="Mapset">The mapset to assign.</param>
    /// <returns>The updated timeline context information</returns>
    public Model.TimelineContextInfo AssignMapset(Model.Mapset Mapset) =>
        this.AssignMapset(new GeneratorAssignMapsetOptions { Mapset = Mapset });

    /// <summary>
    /// Assign a mapset and its .osu difficulties to a runtime timeline and optionally activate it.
    /// </summary>
    /// <param name="Mapset">The mapset to assign.</param>
    /// <param name="Select">Whether to activate the mapset (default `true`).</param>
    /// <returns>The updated timeline context information</returns>
    public Model.TimelineContextInfo AssignMapset(Model.Mapset Mapset, bool? Select) =>
        this.AssignMapset(new GeneratorAssignMapsetOptions { Mapset = Mapset, Select = Select });

    /// <summary>
    /// Assign a mapset and its .osu difficulties to a runtime timeline and optionally activate it.
    /// </summary>
    /// <param name="Mapset">The mapset to assign.</param>
    /// <param name="Select">Whether to activate the mapset (default `true`).</param>
    /// <param name="Timeline">The target timeline index (defaults to the active timeline).</param>
    /// <returns>The updated timeline context information</returns>
    public Model.TimelineContextInfo AssignMapset(Model.Mapset Mapset, bool? Select, int? Timeline) =>
        this.AssignMapset(new GeneratorAssignMapsetOptions { Mapset = Mapset, Select = Select, Timeline = Timeline });

    /// <summary>
    /// Assign a mapset and its .osu difficulties to a runtime timeline and optionally activate it.
    /// </summary>
    /// <param name="options">A generator runtime mapset assignment request.</param>
    /// <returns>The updated timeline context information</returns>
    public Model.TimelineContextInfo AssignMapset(GeneratorAssignMapsetOptions options) => api.AssignMapset(new Model.GeneratorAssignMapsetRequest(options.Mapset, options.Select, options.Timeline));

    /// <summary>
    /// Return the duration of the runtime's loaded audio in milliseconds.
    /// </summary>
    /// <returns>The loaded audio duration in milliseconds</returns>
    public double AudioDuration() => api.AudioDuration().AudioDuration;

    /// <summary>
    /// Return the active beatmap's beat duration at a time, preferring the active timeline difficulty.
    /// </summary>
    /// <param name="Time">The time in milliseconds.</param>
    /// <returns>The active beatmap beat duration at the queried time</returns>
    public double BeatDurationAt(double Time) =>
        this.BeatDurationAt(new TimeOptions { Time = Time });

    /// <summary>
    /// Return the active beatmap's beat duration at a time, preferring the active timeline difficulty.
    /// </summary>
    /// <param name="options">A time query.</param>
    /// <returns>The active beatmap beat duration at the queried time</returns>
    public double BeatDurationAt(TimeOptions options) => api.BeatDurationAt(new Model.TimeRequest(options.Time)).Value;

    /// <summary>
    /// Return the currently selected beatmap, or null when none is loaded.
    /// </summary>
    /// <returns>The loaded beatmap, or null</returns>
    public Model.Beatmap Beatmap() => api.Beatmap();

    /// <summary>
    /// Return the number of beatmaps loaded into the generator context.
    /// </summary>
    /// <returns>The number of loaded beatmaps</returns>
    public double BeatmapCount() => api.BeatmapCount().Value;

    /// <summary>
    /// Return every beatmap loaded into the generator context.
    /// </summary>
    /// <returns>The loaded beatmaps</returns>
    public Model.BeatmapsResult Beatmaps() => api.Beatmaps();

    /// <summary>
    /// Snapshot the current storyboard so later changes can be rolled back.
    /// </summary>
    public void BeginTransaction()
    {
        api.BeginTransaction();
    }

    /// <summary>
    /// Return the active beatmap's BPM at a time, preferring the active timeline difficulty.
    /// </summary>
    /// <param name="Time">The time in milliseconds.</param>
    /// <returns>The active beatmap BPM at the queried time</returns>
    public double BpmAt(double Time) =>
        this.BpmAt(new TimeOptions { Time = Time });

    /// <summary>
    /// Return the active beatmap's BPM at a time, preferring the active timeline difficulty.
    /// </summary>
    /// <param name="options">A time query.</param>
    /// <returns>The active beatmap BPM at the queried time</returns>
    public double BpmAt(TimeOptions options) => api.BpmAt(new Model.TimeRequest(options.Time)).Value;

    /// <summary>
    /// Accept the most recent transaction snapshot and keep its changes.
    /// </summary>
    /// <returns>Whether a transaction was committed</returns>
    public bool CommitTransaction() => api.CommitTransaction().Value;

    /// <summary>
    /// Update the generator context paths, name, storyboard folder and RNG seed.
    /// </summary>
    /// <returns>The updated generator context metadata</returns>
    public Model.GeneratorContextInfo ConfigureContext() =>
        this.ConfigureContext(new GeneratorContextOptions {  });

    /// <summary>
    /// Update the generator context paths, name, storyboard folder and RNG seed.
    /// </summary>
    /// <param name="BaseName">The script base identifier.</param>
    /// <returns>The updated generator context metadata</returns>
    public Model.GeneratorContextInfo ConfigureContext(string BaseName) =>
        this.ConfigureContext(new GeneratorContextOptions { BaseName = BaseName });

    /// <summary>
    /// Update the generator context paths, name, storyboard folder and RNG seed.
    /// </summary>
    /// <param name="BaseName">The script base identifier.</param>
    /// <param name="Filesystem">The filesystem context (`native` or `memory`; default `native`).</param>
    /// <returns>The updated generator context metadata</returns>
    public Model.GeneratorContextInfo ConfigureContext(string BaseName, Model.FilesystemContext? Filesystem) =>
        this.ConfigureContext(new GeneratorContextOptions { BaseName = BaseName, Filesystem = Filesystem });

    /// <summary>
    /// Update the generator context paths, name, storyboard folder and RNG seed.
    /// </summary>
    /// <param name="BaseName">The script base identifier.</param>
    /// <param name="Filesystem">The filesystem context (`native` or `memory`; default `native`).</param>
    /// <param name="Height">The storyboard height in pixels (default `480`).</param>
    /// <returns>The updated generator context metadata</returns>
    public Model.GeneratorContextInfo ConfigureContext(string BaseName, Model.FilesystemContext? Filesystem, double? Height) =>
        this.ConfigureContext(new GeneratorContextOptions { BaseName = BaseName, Filesystem = Filesystem, Height = Height });

    /// <summary>
    /// Update the generator context paths, name, storyboard folder and RNG seed.
    /// </summary>
    /// <param name="BaseName">The script base identifier.</param>
    /// <param name="Filesystem">The filesystem context (`native` or `memory`; default `native`).</param>
    /// <param name="Height">The storyboard height in pixels (default `480`).</param>
    /// <param name="MapsetPath">The mapset root directory.</param>
    /// <returns>The updated generator context metadata</returns>
    public Model.GeneratorContextInfo ConfigureContext(string BaseName, Model.FilesystemContext? Filesystem, double? Height, string MapsetPath) =>
        this.ConfigureContext(new GeneratorContextOptions { BaseName = BaseName, Filesystem = Filesystem, Height = Height, MapsetPath = MapsetPath });

    /// <summary>
    /// Update the generator context paths, name, storyboard folder and RNG seed.
    /// </summary>
    /// <param name="BaseName">The script base identifier.</param>
    /// <param name="Filesystem">The filesystem context (`native` or `memory`; default `native`).</param>
    /// <param name="Height">The storyboard height in pixels (default `480`).</param>
    /// <param name="MapsetPath">The mapset root directory.</param>
    /// <param name="Multithreaded">Whether the effect is marked multithreaded.</param>
    /// <returns>The updated generator context metadata</returns>
    public Model.GeneratorContextInfo ConfigureContext(string BaseName, Model.FilesystemContext? Filesystem, double? Height, string MapsetPath, bool? Multithreaded) =>
        this.ConfigureContext(new GeneratorContextOptions { BaseName = BaseName, Filesystem = Filesystem, Height = Height, MapsetPath = MapsetPath, Multithreaded = Multithreaded });

    /// <summary>
    /// Update the generator context paths, name, storyboard folder and RNG seed.
    /// </summary>
    /// <param name="BaseName">The script base identifier.</param>
    /// <param name="Filesystem">The filesystem context (`native` or `memory`; default `native`).</param>
    /// <param name="Height">The storyboard height in pixels (default `480`).</param>
    /// <param name="MapsetPath">The mapset root directory.</param>
    /// <param name="Multithreaded">Whether the effect is marked multithreaded.</param>
    /// <param name="Name">The script name.</param>
    /// <returns>The updated generator context metadata</returns>
    public Model.GeneratorContextInfo ConfigureContext(string BaseName, Model.FilesystemContext? Filesystem, double? Height, string MapsetPath, bool? Multithreaded, string Name) =>
        this.ConfigureContext(new GeneratorContextOptions { BaseName = BaseName, Filesystem = Filesystem, Height = Height, MapsetPath = MapsetPath, Multithreaded = Multithreaded, Name = Name });

    /// <summary>
    /// Update the generator context paths, name, storyboard folder and RNG seed.
    /// </summary>
    /// <param name="BaseName">The script base identifier.</param>
    /// <param name="Filesystem">The filesystem context (`native` or `memory`; default `native`).</param>
    /// <param name="Height">The storyboard height in pixels (default `480`).</param>
    /// <param name="MapsetPath">The mapset root directory.</param>
    /// <param name="Multithreaded">Whether the effect is marked multithreaded.</param>
    /// <param name="Name">The script name.</param>
    /// <param name="ProjectPath">The project root directory.</param>
    /// <returns>The updated generator context metadata</returns>
    public Model.GeneratorContextInfo ConfigureContext(string BaseName, Model.FilesystemContext? Filesystem, double? Height, string MapsetPath, bool? Multithreaded, string Name, string ProjectPath) =>
        this.ConfigureContext(new GeneratorContextOptions { BaseName = BaseName, Filesystem = Filesystem, Height = Height, MapsetPath = MapsetPath, Multithreaded = Multithreaded, Name = Name, ProjectPath = ProjectPath });

    /// <summary>
    /// Update the generator context paths, name, storyboard folder and RNG seed.
    /// </summary>
    /// <param name="BaseName">The script base identifier.</param>
    /// <param name="Filesystem">The filesystem context (`native` or `memory`; default `native`).</param>
    /// <param name="Height">The storyboard height in pixels (default `480`).</param>
    /// <param name="MapsetPath">The mapset root directory.</param>
    /// <param name="Multithreaded">Whether the effect is marked multithreaded.</param>
    /// <param name="Name">The script name.</param>
    /// <param name="ProjectPath">The project root directory.</param>
    /// <param name="RandomSeed">Optionally reseed the deterministic RNG.</param>
    /// <returns>The updated generator context metadata</returns>
    public Model.GeneratorContextInfo ConfigureContext(string BaseName, Model.FilesystemContext? Filesystem, double? Height, string MapsetPath, bool? Multithreaded, string Name, string ProjectPath, int? RandomSeed) =>
        this.ConfigureContext(new GeneratorContextOptions { BaseName = BaseName, Filesystem = Filesystem, Height = Height, MapsetPath = MapsetPath, Multithreaded = Multithreaded, Name = Name, ProjectPath = ProjectPath, RandomSeed = RandomSeed });

    /// <summary>
    /// Update the generator context paths, name, storyboard folder and RNG seed.
    /// </summary>
    /// <param name="BaseName">The script base identifier.</param>
    /// <param name="Filesystem">The filesystem context (`native` or `memory`; default `native`).</param>
    /// <param name="Height">The storyboard height in pixels (default `480`).</param>
    /// <param name="MapsetPath">The mapset root directory.</param>
    /// <param name="Multithreaded">Whether the effect is marked multithreaded.</param>
    /// <param name="Name">The script name.</param>
    /// <param name="ProjectPath">The project root directory.</param>
    /// <param name="RandomSeed">Optionally reseed the deterministic RNG.</param>
    /// <param name="StoryboardFolder">The storyboard folder name.</param>
    /// <returns>The updated generator context metadata</returns>
    public Model.GeneratorContextInfo ConfigureContext(string BaseName, Model.FilesystemContext? Filesystem, double? Height, string MapsetPath, bool? Multithreaded, string Name, string ProjectPath, int? RandomSeed, string StoryboardFolder) =>
        this.ConfigureContext(new GeneratorContextOptions { BaseName = BaseName, Filesystem = Filesystem, Height = Height, MapsetPath = MapsetPath, Multithreaded = Multithreaded, Name = Name, ProjectPath = ProjectPath, RandomSeed = RandomSeed, StoryboardFolder = StoryboardFolder });

    /// <summary>
    /// Update the generator context paths, name, storyboard folder and RNG seed.
    /// </summary>
    /// <param name="BaseName">The script base identifier.</param>
    /// <param name="Filesystem">The filesystem context (`native` or `memory`; default `native`).</param>
    /// <param name="Height">The storyboard height in pixels (default `480`).</param>
    /// <param name="MapsetPath">The mapset root directory.</param>
    /// <param name="Multithreaded">Whether the effect is marked multithreaded.</param>
    /// <param name="Name">The script name.</param>
    /// <param name="ProjectPath">The project root directory.</param>
    /// <param name="RandomSeed">Optionally reseed the deterministic RNG.</param>
    /// <param name="StoryboardFolder">The storyboard folder name.</param>
    /// <param name="Width">The storyboard width in pixels (default `640`).</param>
    /// <returns>The updated generator context metadata</returns>
    public Model.GeneratorContextInfo ConfigureContext(string BaseName, Model.FilesystemContext? Filesystem, double? Height, string MapsetPath, bool? Multithreaded, string Name, string ProjectPath, int? RandomSeed, string StoryboardFolder, double? Width) =>
        this.ConfigureContext(new GeneratorContextOptions { BaseName = BaseName, Filesystem = Filesystem, Height = Height, MapsetPath = MapsetPath, Multithreaded = Multithreaded, Name = Name, ProjectPath = ProjectPath, RandomSeed = RandomSeed, StoryboardFolder = StoryboardFolder, Width = Width });

    /// <summary>
    /// Update the generator context paths, name, storyboard folder and RNG seed.
    /// </summary>
    /// <param name="options">Configure generator context paths and metadata.</param>
    /// <returns>The updated generator context metadata</returns>
    public Model.GeneratorContextInfo ConfigureContext(GeneratorContextOptions options) => api.ConfigureContext(new Model.GeneratorContextRequest(options.BaseName, options.Filesystem, options.Height, options.MapsetPath, options.Multithreaded, options.Name, options.ProjectPath, options.RandomSeed, options.StoryboardFolder, options.Width));

    /// <summary>
    /// Return the generator context metadata, log and tracked dependencies.
    /// </summary>
    /// <returns>The generator context metadata</returns>
    public Model.GeneratorContextInfo ContextInfo() => api.ContextInfo();

    /// <summary>
    /// Return the control point active in the loaded beatmap at a time.
    /// </summary>
    /// <param name="Time">The time in milliseconds.</param>
    /// <returns>The active control point, or null</returns>
    public Model.ControlPoint ControlPointAt(double Time) =>
        this.ControlPointAt(new TimeOptions { Time = Time });

    /// <summary>
    /// Return the control point active in the loaded beatmap at a time.
    /// </summary>
    /// <param name="options">A time query.</param>
    /// <returns>The active control point, or null</returns>
    public Model.ControlPoint ControlPointAt(TimeOptions options) => api.ControlPointAt(new Model.TimeRequest(options.Time));

    /// <summary>
    /// Return all control points from the loaded beatmap.
    /// </summary>
    /// <returns>The active beatmap's control points</returns>
    public Model.ControlPointsResult ControlPoints() => api.ControlPoints();

    /// <summary>
    /// Create an audio client bound to this generator's runtime.
    /// </summary>
    /// <returns>The audio client is ready</returns>
    public AudioRuntime CreateAudio()
    {
        api.CreateAudio();
        return CreateAudioClient();
    }

    /// <summary>
    /// Create an empty 2D camera value for use in a world.
    /// </summary>
    /// <returns>A new 2D camera value</returns>
    public Model.Camera2d CreateCamera2d() =>
        this.CreateCamera2d(new GeneratorCamera2dCreateOptions {  });

    /// <summary>
    /// Create an empty 2D camera value for use in a world.
    /// </summary>
    /// <param name="Index">An optional camera selection index.</param>
    /// <returns>A new 2D camera value</returns>
    public Model.Camera2d CreateCamera2d(int? Index) =>
        this.CreateCamera2d(new GeneratorCamera2dCreateOptions { Index = Index });

    /// <summary>
    /// Create an empty 2D camera value for use in a world.
    /// </summary>
    /// <param name="Index">An optional camera selection index.</param>
    /// <param name="Name">An optional camera name for generator lookups.</param>
    /// <returns>A new 2D camera value</returns>
    public Model.Camera2d CreateCamera2d(int? Index, string Name) =>
        this.CreateCamera2d(new GeneratorCamera2dCreateOptions { Index = Index, Name = Name });

    /// <summary>
    /// Create an empty 2D camera value for use in a world.
    /// </summary>
    /// <param name="options">Create a 2D camera value for a generator runtime.</param>
    /// <returns>A new 2D camera value</returns>
    public Model.Camera2d CreateCamera2d(GeneratorCamera2dCreateOptions options) => api.CreateCamera2d(new Model.GeneratorCamera2dCreateRequest(options.Index, options.Name));

    /// <summary>
    /// Create an empty 3D camera value for use in a world.
    /// </summary>
    /// <returns>A new 3D camera value</returns>
    public Model.Camera3d CreateCamera3d() =>
        this.CreateCamera3d(new GeneratorCamera3dCreateOptions {  });

    /// <summary>
    /// Create an empty 3D camera value for use in a world.
    /// </summary>
    /// <param name="Index">An optional camera selection index.</param>
    /// <returns>A new 3D camera value</returns>
    public Model.Camera3d CreateCamera3d(int? Index) =>
        this.CreateCamera3d(new GeneratorCamera3dCreateOptions { Index = Index });

    /// <summary>
    /// Create an empty 3D camera value for use in a world.
    /// </summary>
    /// <param name="Index">An optional camera selection index.</param>
    /// <param name="Kind">The 3D projection kind (default perspective).</param>
    /// <returns>A new 3D camera value</returns>
    public Model.Camera3d CreateCamera3d(int? Index, Model.Camera3dKind? Kind) =>
        this.CreateCamera3d(new GeneratorCamera3dCreateOptions { Index = Index, Kind = Kind });

    /// <summary>
    /// Create an empty 3D camera value for use in a world.
    /// </summary>
    /// <param name="Index">An optional camera selection index.</param>
    /// <param name="Kind">The 3D projection kind (default perspective).</param>
    /// <param name="Name">An optional camera name for generator lookups.</param>
    /// <returns>A new 3D camera value</returns>
    public Model.Camera3d CreateCamera3d(int? Index, Model.Camera3dKind? Kind, string Name) =>
        this.CreateCamera3d(new GeneratorCamera3dCreateOptions { Index = Index, Kind = Kind, Name = Name });

    /// <summary>
    /// Create an empty 3D camera value for use in a world.
    /// </summary>
    /// <param name="options">Create a 3D camera value for a generator runtime.</param>
    /// <returns>A new 3D camera value</returns>
    public Model.Camera3d CreateCamera3d(GeneratorCamera3dCreateOptions options) => api.CreateCamera3d(new Model.GeneratorCamera3dCreateRequest(options.Index, options.Kind, options.Name));

    /// <summary>
    /// Create an anonymous nested child group beneath a layer selected like getLayer.
    /// </summary>
    /// <param name="Name">The layer name.</param>
    /// <returns>The created group handle</returns>
    public GroupRuntime CreateGroup(string Name) =>
        this.CreateGroup(new LayerHandleOptions { Name = Name });

    /// <summary>
    /// Create an anonymous nested child group beneath a layer selected like getLayer.
    /// </summary>
    /// <param name="Name">The layer name.</param>
    /// <param name="OsbLayer">The osu! layer assignment applied on first creation, or the osu! layer filter for an index lookup.</param>
    /// <returns>The created group handle</returns>
    public GroupRuntime CreateGroup(string Name, Model.OsbLayer? OsbLayer) =>
        this.CreateGroup(new LayerHandleOptions { Name = Name, OsbLayer = OsbLayer });

    /// <summary>
    /// Create an anonymous nested child group beneath a layer selected like getLayer.
    /// </summary>
    /// <param name="Index">The index to look up.</param>
    /// <returns>The created group handle</returns>
    public GroupRuntime CreateGroup(int Index) =>
        this.CreateGroup(new LayerHandleOptions { Index = Index });

    /// <summary>
    /// Create an anonymous nested child group beneath a layer selected like getLayer.
    /// </summary>
    /// <param name="Index">The index to look up.</param>
    /// <param name="OsbLayer">The osu! layer assignment applied on first creation, or the osu! layer filter for an index lookup.</param>
    /// <returns>The created group handle</returns>
    public GroupRuntime CreateGroup(int Index, Model.OsbLayer? OsbLayer) =>
        this.CreateGroup(new LayerHandleOptions { Index = Index, OsbLayer = OsbLayer });

    /// <summary>
    /// Create an anonymous nested child group beneath a layer selected like getLayer.
    /// </summary>
    /// <param name="layer">An existing Layer client.</param>
    /// <returns>The created group handle</returns>
    public GroupRuntime CreateGroup(LayerRuntime layer)
    {
        var handle = api.CreateGroup(new Model.LayerHandleRequest { LayerHandle = layer.Handle });
        return CreateGroupClient(handle.Layer);
    }

    /// <summary>
    /// Create an anonymous nested child group beneath a layer selected like getLayer.
    /// </summary>
    /// <param name="options">Resolve or create a layer by name or index.</param>
    /// <returns>The created group handle</returns>
    public GroupRuntime CreateGroup(LayerHandleOptions options)
    {
        var handle = api.GetLayer(new Model.LayerHandleRequest { Index = options.Index, Name = options.Name, OsbLayer = options.OsbLayer });
        var created = api.CreateGroup(new Model.LayerHandleRequest { Index = options.Index, Name = options.Name, OsbLayer = options.OsbLayer, LayerHandle = handle.Layer });
        return CreateGroupClient(created.Layer);
    }

    /// <summary>
    /// Create an empty 2D group node with an optional layer and name.
    /// </summary>
    /// <returns>A new 2D group node value</returns>
    public Model.Node2d CreateNode2d() =>
        this.CreateNode2d(new Node2dCreateOptions {  });

    /// <summary>
    /// Create an empty 2D group node with an optional layer and name.
    /// </summary>
    /// <param name="Layer">The target layer: an osu! layer assignment or a storyboard layer handle.</param>
    /// <returns>A new 2D group node value</returns>
    public Model.Node2d CreateNode2d(Model.OsbLayer? Layer) =>
        this.CreateNode2d(new Node2dCreateOptions { Layer = Layer });

    /// <summary>
    /// Create an empty 2D group node with an optional layer and name.
    /// </summary>
    /// <param name="Layer">The target layer: an osu! layer assignment or a storyboard layer handle.</param>
    /// <param name="Name">A label for debugging.</param>
    /// <returns>A new 2D group node value</returns>
    public Model.Node2d CreateNode2d(Model.OsbLayer? Layer, string Name) =>
        this.CreateNode2d(new Node2dCreateOptions { Layer = Layer, Name = Name });

    /// <summary>
    /// Create an empty 2D group node with an optional layer and name.
    /// </summary>
    /// <param name="options">Create an empty 2D group node with an optional name and layer.</param>
    /// <returns>A new 2D group node value</returns>
    public Model.Node2d CreateNode2d(Node2dCreateOptions options) => api.CreateNode2d(new Model.Node2dCreateRequest(options.Layer, null, options.Name));

    /// <summary>
    /// Create an empty 3D group node with an optional layer and name.
    /// </summary>
    /// <returns>A new 3D group node value</returns>
    public Model.Node3d CreateNode3d() =>
        this.CreateNode3d(new Node3dCreateOptions {  });

    /// <summary>
    /// Create an empty 3D group node with an optional layer and name.
    /// </summary>
    /// <param name="Layer">The target layer: an osu! layer assignment or a storyboard layer handle.</param>
    /// <returns>A new 3D group node value</returns>
    public Model.Node3d CreateNode3d(Model.OsbLayer? Layer) =>
        this.CreateNode3d(new Node3dCreateOptions { Layer = Layer });

    /// <summary>
    /// Create an empty 3D group node with an optional layer and name.
    /// </summary>
    /// <param name="Layer">The target layer: an osu! layer assignment or a storyboard layer handle.</param>
    /// <param name="Name">A label for debugging.</param>
    /// <returns>A new 3D group node value</returns>
    public Model.Node3d CreateNode3d(Model.OsbLayer? Layer, string Name) =>
        this.CreateNode3d(new Node3dCreateOptions { Layer = Layer, Name = Name });

    /// <summary>
    /// Create an empty 3D group node with an optional layer and name.
    /// </summary>
    /// <param name="options">A `Node3d.create` request: an empty group node.</param>
    /// <returns>A new 3D group node value</returns>
    public Model.Node3d CreateNode3d(Node3dCreateOptions options) => api.CreateNode3d(new Model.Node3dCreateRequest(options.Layer, null, options.Name));

    /// <summary>
    /// Create an empty 2D scene value for building a baked storyboard.
    /// </summary>
    /// <returns>A new empty 2D scene value</returns>
    public Model.Scene2d CreateScene2d() =>
        this.CreateScene2d(new SceneCreateOptions {  });

    /// <summary>
    /// Create an empty 2D scene value for building a baked storyboard.
    /// </summary>
    /// <param name="Index">An optional scene selection index.</param>
    /// <returns>A new empty 2D scene value</returns>
    public Model.Scene2d CreateScene2d(int? Index) =>
        this.CreateScene2d(new SceneCreateOptions { Index = Index });

    /// <summary>
    /// Create an empty 2D scene value for building a baked storyboard.
    /// </summary>
    /// <param name="Index">An optional scene selection index.</param>
    /// <param name="Name">An optional scene name for generator lookups.</param>
    /// <returns>A new empty 2D scene value</returns>
    public Model.Scene2d CreateScene2d(int? Index, string Name) =>
        this.CreateScene2d(new SceneCreateOptions { Index = Index, Name = Name });

    /// <summary>
    /// Create an empty 2D scene value for building a baked storyboard.
    /// </summary>
    /// <param name="options">A `Generator.createScene2d` / `createScene3d` request: optional scene metadata.</param>
    /// <returns>A new empty 2D scene value</returns>
    public Model.Scene2d CreateScene2d(SceneCreateOptions options) => api.CreateScene2d(new Model.SceneCreateRequest(options.Index, options.Name));

    /// <summary>
    /// Create an empty 3D scene value for building a baked storyboard.
    /// </summary>
    /// <returns>A new empty 3D scene value</returns>
    public Model.Scene3d CreateScene3d() =>
        this.CreateScene3d(new SceneCreateOptions {  });

    /// <summary>
    /// Create an empty 3D scene value for building a baked storyboard.
    /// </summary>
    /// <param name="Index">An optional scene selection index.</param>
    /// <returns>A new empty 3D scene value</returns>
    public Model.Scene3d CreateScene3d(int? Index) =>
        this.CreateScene3d(new SceneCreateOptions { Index = Index });

    /// <summary>
    /// Create an empty 3D scene value for building a baked storyboard.
    /// </summary>
    /// <param name="Index">An optional scene selection index.</param>
    /// <param name="Name">An optional scene name for generator lookups.</param>
    /// <returns>A new empty 3D scene value</returns>
    public Model.Scene3d CreateScene3d(int? Index, string Name) =>
        this.CreateScene3d(new SceneCreateOptions { Index = Index, Name = Name });

    /// <summary>
    /// Create an empty 3D scene value for building a baked storyboard.
    /// </summary>
    /// <param name="options">A `Generator.createScene2d` / `createScene3d` request: optional scene metadata.</param>
    /// <returns>A new empty 3D scene value</returns>
    public Model.Scene3d CreateScene3d(SceneCreateOptions options) => api.CreateScene3d(new Model.SceneCreateRequest(options.Index, options.Name));

    /// <summary>
    /// Create a timeline context and append it to the runtime's world when one exists.
    /// </summary>
    /// <returns>The new timeline context</returns>
    public Model.TimelineContext CreateTimeline() =>
        this.CreateTimeline(new GeneratorTimelineCreateOptions {  });

    /// <summary>
    /// Create a timeline context and append it to the runtime's world when one exists.
    /// </summary>
    /// <param name="Index">The timeline's selection index.</param>
    /// <returns>The new timeline context</returns>
    public Model.TimelineContext CreateTimeline(int? Index) =>
        this.CreateTimeline(new GeneratorTimelineCreateOptions { Index = Index });

    /// <summary>
    /// Create a timeline context and append it to the runtime's world when one exists.
    /// </summary>
    /// <param name="Index">The timeline's selection index.</param>
    /// <param name="Name">An optional label for the timeline.</param>
    /// <returns>The new timeline context</returns>
    public Model.TimelineContext CreateTimeline(int? Index, string Name) =>
        this.CreateTimeline(new GeneratorTimelineCreateOptions { Index = Index, Name = Name });

    /// <summary>
    /// Create a timeline context and append it to the runtime's world when one exists.
    /// </summary>
    /// <param name="options">Wire request for `Generator.createTimeline` with its payload fields.</param>
    /// <returns>The new timeline context</returns>
    public Model.TimelineContext CreateTimeline(GeneratorTimelineCreateOptions options) => api.CreateTimeline(new Model.GeneratorTimelineCreateRequest(options.Index, options.Name));

    /// <summary>
    /// Create the runtime's single world (fails in a live runtime when a world already exists) with its initial world space and an optional initial scene.
    /// </summary>
    /// <returns>The created world value</returns>
    public Model.World CreateWorld() =>
        this.CreateWorld(new WorldCreateOptions {  });

    /// <summary>
    /// Create the runtime's single world (fails in a live runtime when a world already exists) with its initial world space and an optional initial scene.
    /// </summary>
    /// <param name="Children">Top-level nodes hosted by the world; they inherit the world node transform.</param>
    /// <returns>The created world value</returns>
    public Model.World CreateWorld(List<Model.Node3d> Children) =>
        this.CreateWorld(new WorldCreateOptions { Children = Children });

    /// <summary>
    /// Create the runtime's single world (fails in a live runtime when a world already exists) with its initial world space and an optional initial scene.
    /// </summary>
    /// <param name="Children">Top-level nodes hosted by the world; they inherit the world node transform.</param>
    /// <param name="Color">World-root tint keyframes applied to elements in the world.</param>
    /// <returns>The created world value</returns>
    public Model.World CreateWorld(List<Model.Node3d> Children, List<Model.Keyframe4> Color) =>
        this.CreateWorld(new WorldCreateOptions { Children = Children, Color = Color });

    /// <summary>
    /// Create the runtime's single world (fails in a live runtime when a world already exists) with its initial world space and an optional initial scene.
    /// </summary>
    /// <param name="Children">Top-level nodes hosted by the world; they inherit the world node transform.</param>
    /// <param name="Color">World-root tint keyframes applied to elements in the world.</param>
    /// <param name="Kind">Optionally create an initial empty scene of this dimension in the world.</param>
    /// <returns>The created world value</returns>
    public Model.World CreateWorld(List<Model.Node3d> Children, List<Model.Keyframe4> Color, Model.DimensionKind? Kind) =>
        this.CreateWorld(new WorldCreateOptions { Children = Children, Color = Color, Kind = Kind });

    /// <summary>
    /// Create the runtime's single world (fails in a live runtime when a world already exists) with its initial world space and an optional initial scene.
    /// </summary>
    /// <param name="Children">Top-level nodes hosted by the world; they inherit the world node transform.</param>
    /// <param name="Color">World-root tint keyframes applied to elements in the world.</param>
    /// <param name="Kind">Optionally create an initial empty scene of this dimension in the world.</param>
    /// <param name="Name">An optional label for the world.</param>
    /// <returns>The created world value</returns>
    public Model.World CreateWorld(List<Model.Node3d> Children, List<Model.Keyframe4> Color, Model.DimensionKind? Kind, string Name) =>
        this.CreateWorld(new WorldCreateOptions { Children = Children, Color = Color, Kind = Kind, Name = Name });

    /// <summary>
    /// Create the runtime's single world (fails in a live runtime when a world already exists) with its initial world space and an optional initial scene.
    /// </summary>
    /// <param name="Children">Top-level nodes hosted by the world; they inherit the world node transform.</param>
    /// <param name="Color">World-root tint keyframes applied to elements in the world.</param>
    /// <param name="Kind">Optionally create an initial empty scene of this dimension in the world.</param>
    /// <param name="Name">An optional label for the world.</param>
    /// <param name="Opacity">World-root opacity keyframes applied to elements in the world.</param>
    /// <returns>The created world value</returns>
    public Model.World CreateWorld(List<Model.Node3d> Children, List<Model.Keyframe4> Color, Model.DimensionKind? Kind, string Name, List<Model.Keyframe1> Opacity) =>
        this.CreateWorld(new WorldCreateOptions { Children = Children, Color = Color, Kind = Kind, Name = Name, Opacity = Opacity });

    /// <summary>
    /// Create the runtime's single world (fails in a live runtime when a world already exists) with its initial world space and an optional initial scene.
    /// </summary>
    /// <param name="Children">Top-level nodes hosted by the world; they inherit the world node transform.</param>
    /// <param name="Color">World-root tint keyframes applied to elements in the world.</param>
    /// <param name="Kind">Optionally create an initial empty scene of this dimension in the world.</param>
    /// <param name="Name">An optional label for the world.</param>
    /// <param name="Opacity">World-root opacity keyframes applied to elements in the world.</param>
    /// <param name="Pivot">World-root pivot keyframes applied to elements in the world.</param>
    /// <returns>The created world value</returns>
    public Model.World CreateWorld(List<Model.Node3d> Children, List<Model.Keyframe4> Color, Model.DimensionKind? Kind, string Name, List<Model.Keyframe1> Opacity, List<Model.Keyframe3> Pivot) =>
        this.CreateWorld(new WorldCreateOptions { Children = Children, Color = Color, Kind = Kind, Name = Name, Opacity = Opacity, Pivot = Pivot });

    /// <summary>
    /// Create the runtime's single world (fails in a live runtime when a world already exists) with its initial world space and an optional initial scene.
    /// </summary>
    /// <param name="Children">Top-level nodes hosted by the world; they inherit the world node transform.</param>
    /// <param name="Color">World-root tint keyframes applied to elements in the world.</param>
    /// <param name="Kind">Optionally create an initial empty scene of this dimension in the world.</param>
    /// <param name="Name">An optional label for the world.</param>
    /// <param name="Opacity">World-root opacity keyframes applied to elements in the world.</param>
    /// <param name="Pivot">World-root pivot keyframes applied to elements in the world.</param>
    /// <param name="Position">World-root position keyframes applied to elements in the world.</param>
    /// <returns>The created world value</returns>
    public Model.World CreateWorld(List<Model.Node3d> Children, List<Model.Keyframe4> Color, Model.DimensionKind? Kind, string Name, List<Model.Keyframe1> Opacity, List<Model.Keyframe3> Pivot, List<Model.Keyframe3> Position) =>
        this.CreateWorld(new WorldCreateOptions { Children = Children, Color = Color, Kind = Kind, Name = Name, Opacity = Opacity, Pivot = Pivot, Position = Position });

    /// <summary>
    /// Create the runtime's single world (fails in a live runtime when a world already exists) with its initial world space and an optional initial scene.
    /// </summary>
    /// <param name="Children">Top-level nodes hosted by the world; they inherit the world node transform.</param>
    /// <param name="Color">World-root tint keyframes applied to elements in the world.</param>
    /// <param name="Kind">Optionally create an initial empty scene of this dimension in the world.</param>
    /// <param name="Name">An optional label for the world.</param>
    /// <param name="Opacity">World-root opacity keyframes applied to elements in the world.</param>
    /// <param name="Pivot">World-root pivot keyframes applied to elements in the world.</param>
    /// <param name="Position">World-root position keyframes applied to elements in the world.</param>
    /// <param name="Rotation">World-root Euler rotation keyframes in radians applied to elements in the world.</param>
    /// <returns>The created world value</returns>
    public Model.World CreateWorld(List<Model.Node3d> Children, List<Model.Keyframe4> Color, Model.DimensionKind? Kind, string Name, List<Model.Keyframe1> Opacity, List<Model.Keyframe3> Pivot, List<Model.Keyframe3> Position, List<Model.Keyframe3> Rotation) =>
        this.CreateWorld(new WorldCreateOptions { Children = Children, Color = Color, Kind = Kind, Name = Name, Opacity = Opacity, Pivot = Pivot, Position = Position, Rotation = Rotation });

    /// <summary>
    /// Create the runtime's single world (fails in a live runtime when a world already exists) with its initial world space and an optional initial scene.
    /// </summary>
    /// <param name="Children">Top-level nodes hosted by the world; they inherit the world node transform.</param>
    /// <param name="Color">World-root tint keyframes applied to elements in the world.</param>
    /// <param name="Kind">Optionally create an initial empty scene of this dimension in the world.</param>
    /// <param name="Name">An optional label for the world.</param>
    /// <param name="Opacity">World-root opacity keyframes applied to elements in the world.</param>
    /// <param name="Pivot">World-root pivot keyframes applied to elements in the world.</param>
    /// <param name="Position">World-root position keyframes applied to elements in the world.</param>
    /// <param name="Rotation">World-root Euler rotation keyframes in radians applied to elements in the world.</param>
    /// <param name="RotationQuaternion">World-root quaternion rotation keyframes `[x, y, z, w]` applied to elements in the world.</param>
    /// <returns>The created world value</returns>
    public Model.World CreateWorld(List<Model.Node3d> Children, List<Model.Keyframe4> Color, Model.DimensionKind? Kind, string Name, List<Model.Keyframe1> Opacity, List<Model.Keyframe3> Pivot, List<Model.Keyframe3> Position, List<Model.Keyframe3> Rotation, List<Model.Keyframe4> RotationQuaternion) =>
        this.CreateWorld(new WorldCreateOptions { Children = Children, Color = Color, Kind = Kind, Name = Name, Opacity = Opacity, Pivot = Pivot, Position = Position, Rotation = Rotation, RotationQuaternion = RotationQuaternion });

    /// <summary>
    /// Create the runtime's single world (fails in a live runtime when a world already exists) with its initial world space and an optional initial scene.
    /// </summary>
    /// <param name="Children">Top-level nodes hosted by the world; they inherit the world node transform.</param>
    /// <param name="Color">World-root tint keyframes applied to elements in the world.</param>
    /// <param name="Kind">Optionally create an initial empty scene of this dimension in the world.</param>
    /// <param name="Name">An optional label for the world.</param>
    /// <param name="Opacity">World-root opacity keyframes applied to elements in the world.</param>
    /// <param name="Pivot">World-root pivot keyframes applied to elements in the world.</param>
    /// <param name="Position">World-root position keyframes applied to elements in the world.</param>
    /// <param name="Rotation">World-root Euler rotation keyframes in radians applied to elements in the world.</param>
    /// <param name="RotationQuaternion">World-root quaternion rotation keyframes `[x, y, z, w]` applied to elements in the world.</param>
    /// <param name="RotationX">World-root X-axis rotation keyframes applied to elements in the world.</param>
    /// <returns>The created world value</returns>
    public Model.World CreateWorld(List<Model.Node3d> Children, List<Model.Keyframe4> Color, Model.DimensionKind? Kind, string Name, List<Model.Keyframe1> Opacity, List<Model.Keyframe3> Pivot, List<Model.Keyframe3> Position, List<Model.Keyframe3> Rotation, List<Model.Keyframe4> RotationQuaternion, List<Model.Keyframe1> RotationX) =>
        this.CreateWorld(new WorldCreateOptions { Children = Children, Color = Color, Kind = Kind, Name = Name, Opacity = Opacity, Pivot = Pivot, Position = Position, Rotation = Rotation, RotationQuaternion = RotationQuaternion, RotationX = RotationX });

    /// <summary>
    /// Create the runtime's single world (fails in a live runtime when a world already exists) with its initial world space and an optional initial scene.
    /// </summary>
    /// <param name="Children">Top-level nodes hosted by the world; they inherit the world node transform.</param>
    /// <param name="Color">World-root tint keyframes applied to elements in the world.</param>
    /// <param name="Kind">Optionally create an initial empty scene of this dimension in the world.</param>
    /// <param name="Name">An optional label for the world.</param>
    /// <param name="Opacity">World-root opacity keyframes applied to elements in the world.</param>
    /// <param name="Pivot">World-root pivot keyframes applied to elements in the world.</param>
    /// <param name="Position">World-root position keyframes applied to elements in the world.</param>
    /// <param name="Rotation">World-root Euler rotation keyframes in radians applied to elements in the world.</param>
    /// <param name="RotationQuaternion">World-root quaternion rotation keyframes `[x, y, z, w]` applied to elements in the world.</param>
    /// <param name="RotationX">World-root X-axis rotation keyframes applied to elements in the world.</param>
    /// <param name="RotationY">World-root Y-axis rotation keyframes applied to elements in the world.</param>
    /// <returns>The created world value</returns>
    public Model.World CreateWorld(List<Model.Node3d> Children, List<Model.Keyframe4> Color, Model.DimensionKind? Kind, string Name, List<Model.Keyframe1> Opacity, List<Model.Keyframe3> Pivot, List<Model.Keyframe3> Position, List<Model.Keyframe3> Rotation, List<Model.Keyframe4> RotationQuaternion, List<Model.Keyframe1> RotationX, List<Model.Keyframe1> RotationY) =>
        this.CreateWorld(new WorldCreateOptions { Children = Children, Color = Color, Kind = Kind, Name = Name, Opacity = Opacity, Pivot = Pivot, Position = Position, Rotation = Rotation, RotationQuaternion = RotationQuaternion, RotationX = RotationX, RotationY = RotationY });

    /// <summary>
    /// Create the runtime's single world (fails in a live runtime when a world already exists) with its initial world space and an optional initial scene.
    /// </summary>
    /// <param name="Children">Top-level nodes hosted by the world; they inherit the world node transform.</param>
    /// <param name="Color">World-root tint keyframes applied to elements in the world.</param>
    /// <param name="Kind">Optionally create an initial empty scene of this dimension in the world.</param>
    /// <param name="Name">An optional label for the world.</param>
    /// <param name="Opacity">World-root opacity keyframes applied to elements in the world.</param>
    /// <param name="Pivot">World-root pivot keyframes applied to elements in the world.</param>
    /// <param name="Position">World-root position keyframes applied to elements in the world.</param>
    /// <param name="Rotation">World-root Euler rotation keyframes in radians applied to elements in the world.</param>
    /// <param name="RotationQuaternion">World-root quaternion rotation keyframes `[x, y, z, w]` applied to elements in the world.</param>
    /// <param name="RotationX">World-root X-axis rotation keyframes applied to elements in the world.</param>
    /// <param name="RotationY">World-root Y-axis rotation keyframes applied to elements in the world.</param>
    /// <param name="RotationZ">World-root Z-axis rotation keyframes applied to elements in the world.</param>
    /// <returns>The created world value</returns>
    public Model.World CreateWorld(List<Model.Node3d> Children, List<Model.Keyframe4> Color, Model.DimensionKind? Kind, string Name, List<Model.Keyframe1> Opacity, List<Model.Keyframe3> Pivot, List<Model.Keyframe3> Position, List<Model.Keyframe3> Rotation, List<Model.Keyframe4> RotationQuaternion, List<Model.Keyframe1> RotationX, List<Model.Keyframe1> RotationY, List<Model.Keyframe1> RotationZ) =>
        this.CreateWorld(new WorldCreateOptions { Children = Children, Color = Color, Kind = Kind, Name = Name, Opacity = Opacity, Pivot = Pivot, Position = Position, Rotation = Rotation, RotationQuaternion = RotationQuaternion, RotationX = RotationX, RotationY = RotationY, RotationZ = RotationZ });

    /// <summary>
    /// Create the runtime's single world (fails in a live runtime when a world already exists) with its initial world space and an optional initial scene.
    /// </summary>
    /// <param name="Children">Top-level nodes hosted by the world; they inherit the world node transform.</param>
    /// <param name="Color">World-root tint keyframes applied to elements in the world.</param>
    /// <param name="Kind">Optionally create an initial empty scene of this dimension in the world.</param>
    /// <param name="Name">An optional label for the world.</param>
    /// <param name="Opacity">World-root opacity keyframes applied to elements in the world.</param>
    /// <param name="Pivot">World-root pivot keyframes applied to elements in the world.</param>
    /// <param name="Position">World-root position keyframes applied to elements in the world.</param>
    /// <param name="Rotation">World-root Euler rotation keyframes in radians applied to elements in the world.</param>
    /// <param name="RotationQuaternion">World-root quaternion rotation keyframes `[x, y, z, w]` applied to elements in the world.</param>
    /// <param name="RotationX">World-root X-axis rotation keyframes applied to elements in the world.</param>
    /// <param name="RotationY">World-root Y-axis rotation keyframes applied to elements in the world.</param>
    /// <param name="RotationZ">World-root Z-axis rotation keyframes applied to elements in the world.</param>
    /// <param name="Scale">World-root scale keyframes applied to elements in the world.</param>
    /// <returns>The created world value</returns>
    public Model.World CreateWorld(List<Model.Node3d> Children, List<Model.Keyframe4> Color, Model.DimensionKind? Kind, string Name, List<Model.Keyframe1> Opacity, List<Model.Keyframe3> Pivot, List<Model.Keyframe3> Position, List<Model.Keyframe3> Rotation, List<Model.Keyframe4> RotationQuaternion, List<Model.Keyframe1> RotationX, List<Model.Keyframe1> RotationY, List<Model.Keyframe1> RotationZ, List<Model.Keyframe3> Scale) =>
        this.CreateWorld(new WorldCreateOptions { Children = Children, Color = Color, Kind = Kind, Name = Name, Opacity = Opacity, Pivot = Pivot, Position = Position, Rotation = Rotation, RotationQuaternion = RotationQuaternion, RotationX = RotationX, RotationY = RotationY, RotationZ = RotationZ, Scale = Scale });

    /// <summary>
    /// Create the runtime's single world (fails in a live runtime when a world already exists) with its initial world space and an optional initial scene.
    /// </summary>
    /// <param name="Children">Top-level nodes hosted by the world; they inherit the world node transform.</param>
    /// <param name="Color">World-root tint keyframes applied to elements in the world.</param>
    /// <param name="Kind">Optionally create an initial empty scene of this dimension in the world.</param>
    /// <param name="Name">An optional label for the world.</param>
    /// <param name="Opacity">World-root opacity keyframes applied to elements in the world.</param>
    /// <param name="Pivot">World-root pivot keyframes applied to elements in the world.</param>
    /// <param name="Position">World-root position keyframes applied to elements in the world.</param>
    /// <param name="Rotation">World-root Euler rotation keyframes in radians applied to elements in the world.</param>
    /// <param name="RotationQuaternion">World-root quaternion rotation keyframes `[x, y, z, w]` applied to elements in the world.</param>
    /// <param name="RotationX">World-root X-axis rotation keyframes applied to elements in the world.</param>
    /// <param name="RotationY">World-root Y-axis rotation keyframes applied to elements in the world.</param>
    /// <param name="RotationZ">World-root Z-axis rotation keyframes applied to elements in the world.</param>
    /// <param name="Scale">World-root scale keyframes applied to elements in the world.</param>
    /// <param name="Space">The world space configuration.</param>
    /// <returns>The created world value</returns>
    public Model.World CreateWorld(List<Model.Node3d> Children, List<Model.Keyframe4> Color, Model.DimensionKind? Kind, string Name, List<Model.Keyframe1> Opacity, List<Model.Keyframe3> Pivot, List<Model.Keyframe3> Position, List<Model.Keyframe3> Rotation, List<Model.Keyframe4> RotationQuaternion, List<Model.Keyframe1> RotationX, List<Model.Keyframe1> RotationY, List<Model.Keyframe1> RotationZ, List<Model.Keyframe3> Scale, Model.WorldSpace Space) =>
        this.CreateWorld(new WorldCreateOptions { Children = Children, Color = Color, Kind = Kind, Name = Name, Opacity = Opacity, Pivot = Pivot, Position = Position, Rotation = Rotation, RotationQuaternion = RotationQuaternion, RotationX = RotationX, RotationY = RotationY, RotationZ = RotationZ, Scale = Scale, Space = Space });

    /// <summary>
    /// Create the runtime's single world (fails in a live runtime when a world already exists) with its initial world space and an optional initial scene.
    /// </summary>
    /// <param name="Children">Top-level nodes hosted by the world; they inherit the world node transform.</param>
    /// <param name="Color">World-root tint keyframes applied to elements in the world.</param>
    /// <param name="Kind">Optionally create an initial empty scene of this dimension in the world.</param>
    /// <param name="Name">An optional label for the world.</param>
    /// <param name="Opacity">World-root opacity keyframes applied to elements in the world.</param>
    /// <param name="Pivot">World-root pivot keyframes applied to elements in the world.</param>
    /// <param name="Position">World-root position keyframes applied to elements in the world.</param>
    /// <param name="Rotation">World-root Euler rotation keyframes in radians applied to elements in the world.</param>
    /// <param name="RotationQuaternion">World-root quaternion rotation keyframes `[x, y, z, w]` applied to elements in the world.</param>
    /// <param name="RotationX">World-root X-axis rotation keyframes applied to elements in the world.</param>
    /// <param name="RotationY">World-root Y-axis rotation keyframes applied to elements in the world.</param>
    /// <param name="RotationZ">World-root Z-axis rotation keyframes applied to elements in the world.</param>
    /// <param name="Scale">World-root scale keyframes applied to elements in the world.</param>
    /// <param name="Space">The world space configuration.</param>
    /// <param name="Timeline">The world node's per-field transform timeline applied to elements in the world.</param>
    /// <returns>The created world value</returns>
    public Model.World CreateWorld(List<Model.Node3d> Children, List<Model.Keyframe4> Color, Model.DimensionKind? Kind, string Name, List<Model.Keyframe1> Opacity, List<Model.Keyframe3> Pivot, List<Model.Keyframe3> Position, List<Model.Keyframe3> Rotation, List<Model.Keyframe4> RotationQuaternion, List<Model.Keyframe1> RotationX, List<Model.Keyframe1> RotationY, List<Model.Keyframe1> RotationZ, List<Model.Keyframe3> Scale, Model.WorldSpace Space, Model.TransformTimeline3d Timeline) =>
        this.CreateWorld(new WorldCreateOptions { Children = Children, Color = Color, Kind = Kind, Name = Name, Opacity = Opacity, Pivot = Pivot, Position = Position, Rotation = Rotation, RotationQuaternion = RotationQuaternion, RotationX = RotationX, RotationY = RotationY, RotationZ = RotationZ, Scale = Scale, Space = Space, Timeline = Timeline });

    /// <summary>
    /// Create the runtime's single world (fails in a live runtime when a world already exists) with its initial world space and an optional initial scene.
    /// </summary>
    /// <param name="Children">Top-level nodes hosted by the world; they inherit the world node transform.</param>
    /// <param name="Color">World-root tint keyframes applied to elements in the world.</param>
    /// <param name="Kind">Optionally create an initial empty scene of this dimension in the world.</param>
    /// <param name="Name">An optional label for the world.</param>
    /// <param name="Opacity">World-root opacity keyframes applied to elements in the world.</param>
    /// <param name="Pivot">World-root pivot keyframes applied to elements in the world.</param>
    /// <param name="Position">World-root position keyframes applied to elements in the world.</param>
    /// <param name="Rotation">World-root Euler rotation keyframes in radians applied to elements in the world.</param>
    /// <param name="RotationQuaternion">World-root quaternion rotation keyframes `[x, y, z, w]` applied to elements in the world.</param>
    /// <param name="RotationX">World-root X-axis rotation keyframes applied to elements in the world.</param>
    /// <param name="RotationY">World-root Y-axis rotation keyframes applied to elements in the world.</param>
    /// <param name="RotationZ">World-root Z-axis rotation keyframes applied to elements in the world.</param>
    /// <param name="Scale">World-root scale keyframes applied to elements in the world.</param>
    /// <param name="Space">The world space configuration.</param>
    /// <param name="Timeline">The world node's per-field transform timeline applied to elements in the world.</param>
    /// <param name="ZDepth">World-root depth-offset keyframes applied to elements in the world.</param>
    /// <returns>The created world value</returns>
    public Model.World CreateWorld(List<Model.Node3d> Children, List<Model.Keyframe4> Color, Model.DimensionKind? Kind, string Name, List<Model.Keyframe1> Opacity, List<Model.Keyframe3> Pivot, List<Model.Keyframe3> Position, List<Model.Keyframe3> Rotation, List<Model.Keyframe4> RotationQuaternion, List<Model.Keyframe1> RotationX, List<Model.Keyframe1> RotationY, List<Model.Keyframe1> RotationZ, List<Model.Keyframe3> Scale, Model.WorldSpace Space, Model.TransformTimeline3d Timeline, List<Model.Keyframe1> ZDepth) =>
        this.CreateWorld(new WorldCreateOptions { Children = Children, Color = Color, Kind = Kind, Name = Name, Opacity = Opacity, Pivot = Pivot, Position = Position, Rotation = Rotation, RotationQuaternion = RotationQuaternion, RotationX = RotationX, RotationY = RotationY, RotationZ = RotationZ, Scale = Scale, Space = Space, Timeline = Timeline, ZDepth = ZDepth });

    /// <summary>
    /// Create the runtime's single world (fails in a live runtime when a world already exists) with its initial world space and an optional initial scene.
    /// </summary>
    /// <param name="options">Wire request for `World.create` / `Generator.createWorld` with its payload fields.</param>
    /// <returns>The created world value</returns>
    public Model.World CreateWorld(WorldCreateOptions options) => api.CreateWorld(new Model.WorldCreateRequest(options.Children, options.Color, options.Kind, options.Name, options.Opacity, options.Pivot, options.Position, options.Rotation, options.RotationQuaternion, options.RotationX, options.RotationY, options.RotationZ, options.Scale, options.Space, options.Timeline, options.ZDepth));

    /// <summary>
    /// Build and return the storyboard model authored through the generator runtime.
    /// </summary>
    /// <returns>The built storyboard model</returns>
    public virtual Model.Storyboard Generate() => api.Generate();

    /// <summary>
    /// Bake a 2D or 3D scene into a storyboard model.
    /// </summary>
    /// <param name="Scene">The 2D or 3D scene.</param>
    /// <returns>The baked storyboard model</returns>
    public Model.Storyboard GenerateScene(Model.Scene Scene) =>
        this.GenerateScene(new SceneGenerateOptions { Scene = Scene });

    /// <summary>
    /// Bake a 2D or 3D scene into a storyboard model.
    /// </summary>
    /// <param name="options">A `Generator.generateScene` request: the scene to bake.</param>
    /// <returns>The baked storyboard model</returns>
    public Model.Storyboard GenerateScene(SceneGenerateOptions options) => api.GenerateScene(new Model.SceneGenerateRequest(options.Scene));

    /// <summary>
    /// Return a loaded beatmap by difficulty name, or null when it is missing.
    /// </summary>
    /// <param name="Name">The beatmap difficulty name (`version`).</param>
    /// <returns>The named beatmap, or null</returns>
    public Model.Beatmap GetBeatmap(string Name) =>
        this.GetBeatmap(new BeatmapNameOptions { Name = Name });

    /// <summary>
    /// Return a loaded beatmap by difficulty name, or null when it is missing.
    /// </summary>
    /// <param name="options">A request naming a beatmap difficulty.</param>
    /// <returns>The named beatmap, or null</returns>
    public Model.Beatmap GetBeatmap(BeatmapNameOptions options) => api.GetBeatmap(new Model.BeatmapNameRequest(options.Name));

    /// <summary>
    /// Read image dimensions and metadata from an arbitrary file path.
    /// </summary>
    /// <param name="Path">The input file path.</param>
    /// <returns>The image dimensions at an arbitrary path</returns>
    public Model.BitmapInfo GetBitmap(string Path) =>
        this.GetBitmap(new PathOptions { Path = Path });

    /// <summary>
    /// Read image dimensions and metadata from an arbitrary file path.
    /// </summary>
    /// <param name="options">A request carrying a single file path.</param>
    /// <returns>The image dimensions at an arbitrary path</returns>
    public Model.BitmapInfo GetBitmap(PathOptions options) => api.GetBitmap(new Model.PathRequest(options.Path));

    /// <summary>
    /// Find a generator or world camera by index or name.
    /// </summary>
    /// <param name="Index">The Camera index to look up.</param>
    /// <returns>The matching camera value</returns>
    public Model.SceneCameraValue GetCamera(int Index) => api.GetCamera(new Model.GeneratorObjectRequest { Index = Index });

    /// <summary>
    /// Find a generator or world camera by index or name.
    /// </summary>
    /// <param name="Name">The Camera name to look up.</param>
    /// <returns>The matching camera value</returns>
    public Model.SceneCameraValue GetCamera(string Name) => api.GetCamera(new Model.GeneratorObjectRequest { Name = Name });

    /// <summary>
    /// Find a 2D generator or world camera by index or name.
    /// </summary>
    /// <param name="Index">The Camera2d index to look up.</param>
    /// <returns>The matching 2D camera value</returns>
    public Model.Camera2d GetCamera2d(int Index) => api.GetCamera2d(new Model.GeneratorObjectRequest { Index = Index });

    /// <summary>
    /// Find a 2D generator or world camera by index or name.
    /// </summary>
    /// <param name="Name">The Camera2d name to look up.</param>
    /// <returns>The matching 2D camera value</returns>
    public Model.Camera2d GetCamera2d(string Name) => api.GetCamera2d(new Model.GeneratorObjectRequest { Name = Name });

    /// <summary>
    /// Find a 3D generator or world camera by index or name.
    /// </summary>
    /// <param name="Index">The Camera3d index to look up.</param>
    /// <returns>The matching 3D camera value</returns>
    public Model.Camera3d GetCamera3d(int Index) => api.GetCamera3d(new Model.GeneratorObjectRequest { Index = Index });

    /// <summary>
    /// Find a 3D generator or world camera by index or name.
    /// </summary>
    /// <param name="Name">The Camera3d name to look up.</param>
    /// <returns>The matching 3D camera value</returns>
    public Model.Camera3d GetCamera3d(string Name) => api.GetCamera3d(new Model.GeneratorObjectRequest { Name = Name });

    /// <summary>
    /// Sample FFT magnitudes from the loaded audio with cutoff and advanced options.
    /// </summary>
    /// <param name="Time">Sample time in milliseconds.</param>
    /// <param name="Magnitudes">Number of frequency bins.</param>
    /// <returns>The FFT magnitudes</returns>
    public Model.FftResult GetFft(double Time, int Magnitudes) =>
        this.GetFft(new GetFftOptions { Time = Time, Magnitudes = Magnitudes });

    /// <summary>
    /// Sample FFT magnitudes from the loaded audio with cutoff and advanced options.
    /// </summary>
    /// <param name="Time">Sample time in milliseconds.</param>
    /// <param name="Magnitudes">Number of frequency bins.</param>
    /// <param name="Cutoff">A normalization cut-off fraction in `0..=1`.</param>
    /// <returns>The FFT magnitudes</returns>
    public Model.FftResult GetFft(double Time, int Magnitudes, double? Cutoff) =>
        this.GetFft(new GetFftOptions { Time = Time, Magnitudes = Magnitudes, Cutoff = Cutoff });

    /// <summary>
    /// Sample FFT magnitudes from the loaded audio with cutoff and advanced options.
    /// </summary>
    /// <param name="Time">Sample time in milliseconds.</param>
    /// <param name="Magnitudes">Number of frequency bins.</param>
    /// <param name="Cutoff">A normalization cut-off fraction in `0..=1`.</param>
    /// <param name="Easing">The easing applied across the bins.</param>
    /// <returns>The FFT magnitudes</returns>
    public Model.FftResult GetFft(double Time, int Magnitudes, double? Cutoff, Model.Easing? Easing) =>
        this.GetFft(new GetFftOptions { Time = Time, Magnitudes = Magnitudes, Cutoff = Cutoff, Easing = Easing });

    /// <summary>
    /// Sample FFT magnitudes from the loaded audio with cutoff and advanced options.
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
    /// Sample FFT magnitudes from the loaded audio with cutoff and advanced options.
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
    /// Sample FFT magnitudes from the loaded audio with cutoff and advanced options.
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
    /// Sample FFT magnitudes from the loaded audio with cutoff and advanced options.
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
    /// Sample FFT magnitudes from the loaded audio with cutoff and advanced options.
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
    /// Sample FFT magnitudes from the loaded audio with cutoff and advanced options.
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
    /// Sample FFT magnitudes from the loaded audio with cutoff and advanced options.
    /// </summary>
    /// <param name="options">An FFT request against the runtime's loaded audio.</param>
    /// <returns>The FFT magnitudes</returns>
    public Model.FftResult GetFft(GetFftOptions options) => api.GetFft(new Model.GetFftRequest(options.Cutoff, options.Easing, options.FloatingPointValues, options.FrequencyCutoff, options.LengthMultiplier, options.Magnitudes, options.Path, options.SplitChannels, options.Stretch, options.Time));

    /// <summary>
    /// Return the dominant or custom FFT frequency for the loaded audio.
    /// </summary>
    /// <returns>The FFT frequency in hertz</returns>
    public double GetFftFrequency() =>
        this.GetFftFrequency(new FftFrequencyOptions {  });

    /// <summary>
    /// Return the dominant or custom FFT frequency for the loaded audio.
    /// </summary>
    /// <param name="CustomFrequency">A positive custom frequency override in hertz.</param>
    /// <returns>The FFT frequency in hertz</returns>
    public double GetFftFrequency(double? CustomFrequency) =>
        this.GetFftFrequency(new FftFrequencyOptions { CustomFrequency = CustomFrequency });

    /// <summary>
    /// Return the dominant or custom FFT frequency for the loaded audio.
    /// </summary>
    /// <param name="CustomFrequency">A positive custom frequency override in hertz.</param>
    /// <param name="Path">Optional audio path (relative to the mapset root) to inspect.</param>
    /// <returns>The FFT frequency in hertz</returns>
    public double GetFftFrequency(double? CustomFrequency, string Path) =>
        this.GetFftFrequency(new FftFrequencyOptions { CustomFrequency = CustomFrequency, Path = Path });

    /// <summary>
    /// Return the dominant or custom FFT frequency for the loaded audio.
    /// </summary>
    /// <param name="options">Query the FFT frequency for an audio path or custom override.</param>
    /// <returns>The FFT frequency in hertz</returns>
    public double GetFftFrequency(FftFrequencyOptions options) => api.GetFftFrequency(new Model.FftFrequencyRequest(options.CustomFrequency, options.Path)).Value;

    /// <summary>
    /// Find a storyboard group by index or name.
    /// </summary>
    /// <param name="Index">The Group index to look up.</param>
    /// <returns>The matching group handle</returns>
    public GroupRuntime GetGroup(int Index)
    {
        var handle = api.GetGroup(new Model.GeneratorObjectRequest { Index = Index });
        return CreateGroupClient(handle.Layer);
    }

    /// <summary>
    /// Find a storyboard group by index or name.
    /// </summary>
    /// <param name="Name">The Group name to look up.</param>
    /// <returns>The matching group handle</returns>
    public GroupRuntime GetGroup(string Name)
    {
        var handle = api.GetGroup(new Model.GeneratorObjectRequest { Name = Name });
        return CreateGroupClient(handle.Layer);
    }

    /// <summary>
    /// Resolve a layer by name (creating a custom layer on first use with an optional osu! layer assignment) or by index, optionally constrained to an osu! layer.
    /// </summary>
    /// <param name="Name">The layer name.</param>
    /// <returns>The resolved layer handle</returns>
    public LayerRuntime GetLayer(string Name) =>
        this.GetLayer(new LayerHandleOptions { Name = Name });

    /// <summary>
    /// Resolve a layer by name (creating a custom layer on first use with an optional osu! layer assignment) or by index, optionally constrained to an osu! layer.
    /// </summary>
    /// <param name="Name">The layer name.</param>
    /// <param name="OsbLayer">The osu! layer assignment applied on first creation, or the osu! layer filter for an index lookup.</param>
    /// <returns>The resolved layer handle</returns>
    public LayerRuntime GetLayer(string Name, Model.OsbLayer? OsbLayer) =>
        this.GetLayer(new LayerHandleOptions { Name = Name, OsbLayer = OsbLayer });

    /// <summary>
    /// Resolve a layer by name (creating a custom layer on first use with an optional osu! layer assignment) or by index, optionally constrained to an osu! layer.
    /// </summary>
    /// <param name="Index">The index to look up.</param>
    /// <returns>The resolved layer handle</returns>
    public LayerRuntime GetLayer(int Index) =>
        this.GetLayer(new LayerHandleOptions { Index = Index });

    /// <summary>
    /// Resolve a layer by name (creating a custom layer on first use with an optional osu! layer assignment) or by index, optionally constrained to an osu! layer.
    /// </summary>
    /// <param name="Index">The index to look up.</param>
    /// <param name="OsbLayer">The osu! layer assignment applied on first creation, or the osu! layer filter for an index lookup.</param>
    /// <returns>The resolved layer handle</returns>
    public LayerRuntime GetLayer(int Index, Model.OsbLayer? OsbLayer) =>
        this.GetLayer(new LayerHandleOptions { Index = Index, OsbLayer = OsbLayer });

    /// <summary>
    /// Resolve a layer by name (creating a custom layer on first use with an optional osu! layer assignment) or by index, optionally constrained to an osu! layer.
    /// </summary>
    /// <param name="options">Resolve or create a layer by name or index.</param>
    /// <returns>The resolved layer handle</returns>
    public LayerRuntime GetLayer(LayerHandleOptions options)
    {
        var handle = api.GetLayer(new Model.LayerHandleRequest { Index = options.Index, Name = options.Name, OsbLayer = options.OsbLayer });
        return CreateLayerClient(handle.Layer);
    }

    /// <summary>
    /// Read image dimensions from a path relative to the mapset root.
    /// </summary>
    /// <param name="Path">The input file path.</param>
    /// <returns>The mapset image dimensions</returns>
    public Model.BitmapInfo GetMapsetBitmap(string Path) =>
        this.GetMapsetBitmap(new PathOptions { Path = Path });

    /// <summary>
    /// Read image dimensions from a path relative to the mapset root.
    /// </summary>
    /// <param name="options">A request carrying a single file path.</param>
    /// <returns>The mapset image dimensions</returns>
    public Model.BitmapInfo GetMapsetBitmap(PathOptions options) => api.GetMapsetBitmap(new Model.PathRequest(options.Path));

    /// <summary>
    /// Find a generator or scene node by index or name.
    /// </summary>
    /// <param name="Index">The Node index to look up.</param>
    /// <returns>The matching node value</returns>
    public Model.Node3d GetNode(int Index) => api.GetNode(new Model.GeneratorObjectRequest { Index = Index });

    /// <summary>
    /// Find a generator or scene node by index or name.
    /// </summary>
    /// <param name="Name">The Node name to look up.</param>
    /// <returns>The matching node value</returns>
    public Model.Node3d GetNode(string Name) => api.GetNode(new Model.GeneratorObjectRequest { Name = Name });

    /// <summary>
    /// Find a generator or 2D scene node by index or name.
    /// </summary>
    /// <param name="Index">The Node2d index to look up.</param>
    /// <returns>The matching 2D node value</returns>
    public Model.Node2d GetNode2d(int Index) => api.GetNode2d(new Model.GeneratorObjectRequest { Index = Index });

    /// <summary>
    /// Find a generator or 2D scene node by index or name.
    /// </summary>
    /// <param name="Name">The Node2d name to look up.</param>
    /// <returns>The matching 2D node value</returns>
    public Model.Node2d GetNode2d(string Name) => api.GetNode2d(new Model.GeneratorObjectRequest { Name = Name });

    /// <summary>
    /// Find a generator or 3D scene node by index or name.
    /// </summary>
    /// <param name="Index">The Node3d index to look up.</param>
    /// <returns>The matching 3D node value</returns>
    public Model.Node3d GetNode3d(int Index) => api.GetNode3d(new Model.GeneratorObjectRequest { Index = Index });

    /// <summary>
    /// Find a generator or 3D scene node by index or name.
    /// </summary>
    /// <param name="Name">The Node3d name to look up.</param>
    /// <returns>The matching 3D node value</returns>
    public Model.Node3d GetNode3d(string Name) => api.GetNode3d(new Model.GeneratorObjectRequest { Name = Name });

    /// <summary>
    /// Read image dimensions from a path relative to the project root.
    /// </summary>
    /// <param name="Path">The input file path.</param>
    /// <returns>The project image dimensions</returns>
    public Model.BitmapInfo GetProjectBitmap(string Path) =>
        this.GetProjectBitmap(new PathOptions { Path = Path });

    /// <summary>
    /// Read image dimensions from a path relative to the project root.
    /// </summary>
    /// <param name="options">A request carrying a single file path.</param>
    /// <returns>The project image dimensions</returns>
    public Model.BitmapInfo GetProjectBitmap(PathOptions options) => api.GetProjectBitmap(new Model.PathRequest(options.Path));

    /// <summary>
    /// Find a generator scene by index or name.
    /// </summary>
    /// <param name="Index">The Scene index to look up.</param>
    /// <returns>The matching scene value</returns>
    public Model.Scene GetScene(int Index) => api.GetScene(new Model.GeneratorObjectRequest { Index = Index });

    /// <summary>
    /// Find a generator scene by index or name.
    /// </summary>
    /// <param name="Name">The Scene name to look up.</param>
    /// <returns>The matching scene value</returns>
    public Model.Scene GetScene(string Name) => api.GetScene(new Model.GeneratorObjectRequest { Name = Name });

    /// <summary>
    /// Find the generator runtime's world by index or name.
    /// </summary>
    /// <returns>The matching world value</returns>
    public Model.World GetWorld() => api.GetWorld(new Model.GeneratorObjectRequest { });

    /// <summary>
    /// Find the generator runtime's world by index or name.
    /// </summary>
    /// <param name="Index">The World index to look up.</param>
    /// <returns>The matching world value</returns>
    public Model.World GetWorld(int Index) => api.GetWorld(new Model.GeneratorObjectRequest { Index = Index });

    /// <summary>
    /// Find the generator runtime's world by index or name.
    /// </summary>
    /// <param name="Name">The World name to look up.</param>
    /// <returns>The matching world value</returns>
    public Model.World GetWorld(string Name) => api.GetWorld(new Model.GeneratorObjectRequest { Name = Name });

    /// <summary>
    /// Return the hit objects from the loaded beatmap.
    /// </summary>
    /// <returns>The active beatmap's hit objects</returns>
    public Model.HitObjectsResult HitObjects() => api.HitObjects();

    /// <summary>
    /// Import .osb storyboard text into the active storyboard and return its sprite count.
    /// </summary>
    /// <param name="Text">The text payload.</param>
    /// <returns>The sprite count after import</returns>
    public int ImportOsb(string Text) =>
        this.ImportOsb(new TextRequestOptions { Text = Text });

    /// <summary>
    /// Import .osb storyboard text into the active storyboard and return its sprite count.
    /// </summary>
    /// <param name="options">A request carrying a block of text (an effect script, `.osu` or `.osb`).</param>
    /// <returns>The sprite count after import</returns>
    public int ImportOsb(TextRequestOptions options) => api.ImportOsb(new Model.TextRequest(options.Text)).SpriteCount;

    /// <summary>
    /// Return whether a path is registered as a generator dependency.
    /// </summary>
    /// <param name="Path">The input file path.</param>
    /// <returns>Whether the path is a registered dependency</returns>
    public bool IsWatched(string Path) =>
        this.IsWatched(new PathOptions { Path = Path });

    /// <summary>
    /// Return whether a path is registered as a generator dependency.
    /// </summary>
    /// <param name="options">A request carrying a single file path.</param>
    /// <returns>Whether the path is a registered dependency</returns>
    public bool IsWatched(PathOptions options) => api.IsWatched(new Model.PathRequest(options.Path)).Value;

    /// <summary>
    /// Load a WAV audio file into the generator context and return its duration.
    /// </summary>
    /// <param name="Path">The input file path.</param>
    /// <returns>The loaded audio duration in milliseconds</returns>
    public double LoadAudio(string Path) =>
        this.LoadAudio(new PathOptions { Path = Path });

    /// <summary>
    /// Load a WAV audio file into the generator context and return its duration.
    /// </summary>
    /// <param name="options">A request carrying a single file path.</param>
    /// <returns>The loaded audio duration in milliseconds</returns>
    public double LoadAudio(PathOptions options) => api.LoadAudio(new Model.PathRequest(options.Path)).AudioDuration;

    /// <summary>
    /// Parse .osu text and make it the active beatmap.
    /// </summary>
    /// <param name="Text">The text payload.</param>
    /// <returns>A summary of the loaded beatmap</returns>
    public Model.LoadBeatmapResult LoadBeatmap(string Text) =>
        this.LoadBeatmap(new TextRequestOptions { Text = Text });

    /// <summary>
    /// Parse .osu text and make it the active beatmap.
    /// </summary>
    /// <param name="options">A request carrying a block of text (an effect script, `.osu` or `.osb`).</param>
    /// <returns>A summary of the loaded beatmap</returns>
    public Model.LoadBeatmapResult LoadBeatmap(TextRequestOptions options) => api.LoadBeatmap(new Model.TextRequest(options.Text));

    /// <summary>
    /// Parse a .osu file and make it the active beatmap.
    /// </summary>
    /// <param name="Path">The input file path.</param>
    /// <returns>A summary of the loaded beatmap</returns>
    public Model.LoadBeatmapResult LoadBeatmapFile(string Path) =>
        this.LoadBeatmapFile(new PathOptions { Path = Path });

    /// <summary>
    /// Parse a .osu file and make it the active beatmap.
    /// </summary>
    /// <param name="options">A request carrying a single file path.</param>
    /// <returns>A summary of the loaded beatmap</returns>
    public Model.LoadBeatmapResult LoadBeatmapFile(PathOptions options) => api.LoadBeatmapFile(new Model.PathRequest(options.Path));

    /// <summary>
    /// Load every .osu file from a mapset directory into the context.
    /// </summary>
    /// <param name="Path">The input file path.</param>
    /// <returns>The beatmaps loaded from the mapset directory</returns>
    public Model.BeatmapsResult LoadMapset(string Path) =>
        this.LoadMapset(new PathOptions { Path = Path });

    /// <summary>
    /// Load every .osu file from a mapset directory into the context.
    /// </summary>
    /// <param name="options">A request carrying a single file path.</param>
    /// <returns>The beatmaps loaded from the mapset directory</returns>
    public Model.BeatmapsResult LoadMapset(PathOptions options) => api.LoadMapset(new Model.PathRequest(options.Path));

    /// <summary>
    /// Append a line to the generator log.
    /// </summary>
    /// <param name="Text">The text payload.</param>
    public void Log(string Text) =>
        this.Log(new TextRequestOptions { Text = Text });

    /// <summary>
    /// Append a line to the generator log.
    /// </summary>
    /// <param name="options">A request carrying a block of text (an effect script, `.osu` or `.osb`).</param>
    public void Log(TextRequestOptions options)
    {
        api.Log(new Model.TextRequest(options.Text));
    }

    /// <summary>
    /// Return the accumulated generator log text.
    /// </summary>
    /// <returns>The generator log text</returns>
    public string LogText() => api.LogText().Value;

    /// <summary>
    /// Return a deterministic random number in the requested range.
    /// </summary>
    /// <param name="Max">The exclusive upper bound.</param>
    /// <param name="Min">The inclusive lower bound.</param>
    /// <returns>A deterministic random value</returns>
    public double Random(double Max, double Min) =>
        this.Random(new RandomOptions { Max = Max, Min = Min });

    /// <summary>
    /// Return a deterministic random number in the requested range.
    /// </summary>
    /// <param name="options">A deterministic random request.</param>
    /// <returns>A deterministic random value</returns>
    public double Random(RandomOptions options) => api.Random(new Model.RandomRequest(options.Max, options.Min)).Value;

    /// <summary>
    /// Return a deterministic random 64-bit integer in the requested range.
    /// </summary>
    /// <param name="Max">The exclusive upper bound.</param>
    /// <param name="Min">The inclusive lower bound.</param>
    /// <returns>A deterministic random integer in min..max</returns>
    public Model.IntResult RandomInt(int Max, int Min) =>
        this.RandomInt(new RandomIntOptions { Max = Max, Min = Min });

    /// <summary>
    /// Return a deterministic random 64-bit integer in the requested range.
    /// </summary>
    /// <param name="options">An integer random request (`min..max` with an exclusive upper bound).</param>
    /// <returns>A deterministic random integer in min..max</returns>
    public Model.IntResult RandomInt(RandomIntOptions options) => api.RandomInt(new Model.RandomIntRequest(options.Max, options.Min));

    /// <summary>
    /// Return the current deterministic RNG seed.
    /// </summary>
    /// <returns>The current RNG seed</returns>
    public Model.SeedResult RandomSeed() => api.RandomSeed();

    /// <summary>
    /// Read a text file relative to the mapset root.
    /// </summary>
    /// <param name="Path">The input file path.</param>
    /// <returns>The mapset file's text contents</returns>
    public string ReadMapsetFile(string Path) =>
        this.ReadMapsetFile(new PathOptions { Path = Path });

    /// <summary>
    /// Read a text file relative to the mapset root.
    /// </summary>
    /// <param name="options">A request carrying a single file path.</param>
    /// <returns>The mapset file's text contents</returns>
    public string ReadMapsetFile(PathOptions options) => api.ReadMapsetFile(new Model.PathRequest(options.Path)).Value;

    /// <summary>
    /// Read a text file relative to the project root.
    /// </summary>
    /// <param name="Path">The input file path.</param>
    /// <returns>The project file's text contents</returns>
    public string ReadProjectFile(string Path) =>
        this.ReadProjectFile(new PathOptions { Path = Path });

    /// <summary>
    /// Read a text file relative to the project root.
    /// </summary>
    /// <param name="options">A request carrying a single file path.</param>
    /// <returns>The project file's text contents</returns>
    public string ReadProjectFile(PathOptions options) => api.ReadProjectFile(new Model.PathRequest(options.Path)).Value;

    /// <summary>
    /// Restore the storyboard to the most recent transaction snapshot.
    /// </summary>
    /// <returns>Whether a transaction was rolled back</returns>
    public bool RollbackTransaction() => api.RollbackTransaction().Value;

    /// <summary>
    /// Return the scenes created in the runtime and their count.
    /// </summary>
    /// <returns>The runtime's scenes and count</returns>
    public Model.SceneListResult Scenes() => api.Scenes();

    /// <summary>
    /// Set the generator's deterministic RNG seed and return it.
    /// </summary>
    /// <param name="Seed">The new RNG seed.</param>
    /// <returns>The applied RNG seed</returns>
    public Model.SeedResult Seed(int Seed) =>
        this.Seed(new RandomSeedOptions { Seed = Seed });

    /// <summary>
    /// Set the generator's deterministic RNG seed and return it.
    /// </summary>
    /// <param name="options">Set the deterministic RNG seed.</param>
    /// <returns>The applied RNG seed</returns>
    public Model.SeedResult Seed(RandomSeedOptions options) => api.Seed(new Model.RandomSeedRequest(options.Seed));

    /// <summary>
    /// Select a loaded beatmap by difficulty name and report whether it exists.
    /// </summary>
    /// <param name="Name">The beatmap difficulty name (`version`).</param>
    /// <returns>Whether a beatmap with the name exists and is now active</returns>
    public bool SelectBeatmap(string Name) =>
        this.SelectBeatmap(new BeatmapNameOptions { Name = Name });

    /// <summary>
    /// Select a loaded beatmap by difficulty name and report whether it exists.
    /// </summary>
    /// <param name="options">A request naming a beatmap difficulty.</param>
    /// <returns>Whether a beatmap with the name exists and is now active</returns>
    public bool SelectBeatmap(BeatmapNameOptions options) => api.SelectBeatmap(new Model.BeatmapNameRequest(options.Name)).Value;

    /// <summary>
    /// Switch the active .osu difficulty of a runtime timeline context by name.
    /// </summary>
    /// <param name="Difficulty">The difficulty name (`.osu` `version`) to activate.</param>
    /// <returns>Whether the difficulty was selected</returns>
    public bool SelectDifficulty(string Difficulty) =>
        this.SelectDifficulty(new GeneratorSelectDifficultyOptions { Difficulty = Difficulty });

    /// <summary>
    /// Switch the active .osu difficulty of a runtime timeline context by name.
    /// </summary>
    /// <param name="Difficulty">The difficulty name (`.osu` `version`) to activate.</param>
    /// <param name="Mapset">The mapset name (defaults to the active mapset).</param>
    /// <returns>Whether the difficulty was selected</returns>
    public bool SelectDifficulty(string Difficulty, string Mapset) =>
        this.SelectDifficulty(new GeneratorSelectDifficultyOptions { Difficulty = Difficulty, Mapset = Mapset });

    /// <summary>
    /// Switch the active .osu difficulty of a runtime timeline context by name.
    /// </summary>
    /// <param name="Difficulty">The difficulty name (`.osu` `version`) to activate.</param>
    /// <param name="Mapset">The mapset name (defaults to the active mapset).</param>
    /// <param name="Timeline">The target timeline index (defaults to the active timeline).</param>
    /// <returns>Whether the difficulty was selected</returns>
    public bool SelectDifficulty(string Difficulty, string Mapset, int? Timeline) =>
        this.SelectDifficulty(new GeneratorSelectDifficultyOptions { Difficulty = Difficulty, Mapset = Mapset, Timeline = Timeline });

    /// <summary>
    /// Switch the active .osu difficulty of a runtime timeline context by name.
    /// </summary>
    /// <param name="options">A generator runtime difficulty selection request.</param>
    /// <returns>Whether the difficulty was selected</returns>
    public bool SelectDifficulty(GeneratorSelectDifficultyOptions options) => api.SelectDifficulty(new Model.GeneratorSelectDifficultyRequest(options.Difficulty, options.Mapset, options.Timeline)).Value;

    /// <summary>
    /// Switch the active mapset of a runtime timeline context by name.
    /// </summary>
    /// <param name="Name">The mapset name to activate.</param>
    /// <returns>Whether the mapset was selected</returns>
    public bool SelectMapset(string Name) =>
        this.SelectMapset(new GeneratorSelectMapsetOptions { Name = Name });

    /// <summary>
    /// Switch the active mapset of a runtime timeline context by name.
    /// </summary>
    /// <param name="Name">The mapset name to activate.</param>
    /// <param name="Timeline">The target timeline index (defaults to the active timeline).</param>
    /// <returns>Whether the mapset was selected</returns>
    public bool SelectMapset(string Name, int? Timeline) =>
        this.SelectMapset(new GeneratorSelectMapsetOptions { Name = Name, Timeline = Timeline });

    /// <summary>
    /// Switch the active mapset of a runtime timeline context by name.
    /// </summary>
    /// <param name="options">A generator runtime mapset selection request.</param>
    /// <returns>Whether the mapset was selected</returns>
    public bool SelectMapset(GeneratorSelectMapsetOptions options) => api.SelectMapset(new Model.GeneratorSelectMapsetRequest(options.Name, options.Timeline)).Value;

    /// <summary>
    /// Select the active timeline context by index or name for generator context queries.
    /// </summary>
    /// <returns>Whether a matching timeline was selected</returns>
    public bool SelectTimeline() =>
        this.SelectTimeline(new GeneratorTimelineSelectOptions {  });

    /// <summary>
    /// Select the active timeline context by index or name for generator context queries.
    /// </summary>
    /// <param name="Index">The timeline index to select (by list position when `name` is absent).</param>
    /// <returns>Whether a matching timeline was selected</returns>
    public bool SelectTimeline(int? Index) =>
        this.SelectTimeline(new GeneratorTimelineSelectOptions { Index = Index });

    /// <summary>
    /// Select the active timeline context by index or name for generator context queries.
    /// </summary>
    /// <param name="Index">The timeline index to select (by list position when `name` is absent).</param>
    /// <param name="Name">The timeline name to select.</param>
    /// <returns>Whether a matching timeline was selected</returns>
    public bool SelectTimeline(int? Index, string Name) =>
        this.SelectTimeline(new GeneratorTimelineSelectOptions { Index = Index, Name = Name });

    /// <summary>
    /// Select the active timeline context by index or name for generator context queries.
    /// </summary>
    /// <param name="options">A generator runtime timeline reference/selection request.</param>
    /// <returns>Whether a matching timeline was selected</returns>
    public bool SelectTimeline(GeneratorTimelineSelectOptions options) => api.SelectTimeline(new Model.GeneratorTimelineSelectRequest(options.Index, options.Name)).Value;

    /// <summary>
    /// Replace the generator log text.
    /// </summary>
    /// <param name="Text">The text payload.</param>
    public void SetLog(string Text) =>
        this.SetLog(new TextRequestOptions { Text = Text });

    /// <summary>
    /// Replace the generator log text.
    /// </summary>
    /// <param name="options">A request carrying a block of text (an effect script, `.osu` or `.osb`).</param>
    public void SetLog(TextRequestOptions options)
    {
        api.SetLog(new Model.TextRequest(options.Text));
    }

    /// <summary>
    /// Return the number of sprites in the generated storyboard.
    /// </summary>
    /// <returns>The storyboard sprite count</returns>
    public int SpriteCount() => api.SpriteCount().SpriteCount;

    /// <summary>
    /// Return the current storyboard model built by the generator.
    /// </summary>
    /// <returns>The built storyboard model</returns>
    public Model.Storyboard Storyboard() => api.Storyboard();

    /// <summary>
    /// Return the red timing point active in the loaded beatmap at a time.
    /// </summary>
    /// <param name="Time">The time in milliseconds.</param>
    /// <returns>The active red timing point</returns>
    public Model.ControlPoint TimingPointAt(double Time) =>
        this.TimingPointAt(new TimeOptions { Time = Time });

    /// <summary>
    /// Return the red timing point active in the loaded beatmap at a time.
    /// </summary>
    /// <param name="options">A time query.</param>
    /// <returns>The active red timing point</returns>
    public Model.ControlPoint TimingPointAt(TimeOptions options) => api.TimingPointAt(new Model.TimeRequest(options.Time));

    /// <summary>
    /// Return the red timing points from the loaded beatmap.
    /// </summary>
    /// <returns>The active beatmap's red timing points</returns>
    public Model.TimingPointsResult TimingPoints() => api.TimingPoints();

    /// <summary>
    /// Generate timing ticks over a span using the loaded beatmap.
    /// </summary>
    /// <param name="EndTime">The range end time in milliseconds.</param>
    /// <param name="SnapDivisor">The subdivision count per beat (for example `4` for quarter beats).</param>
    /// <param name="StartTime">The range start time in milliseconds.</param>
    /// <returns>The timing ticks in the requested range</returns>
    public Model.TimingTicksResult TimingTicks(double EndTime, int SnapDivisor, double StartTime) =>
        this.TimingTicks(new TimingTickSpanOptions { EndTime = EndTime, SnapDivisor = SnapDivisor, StartTime = StartTime });

    /// <summary>
    /// Generate timing ticks over a span using the loaded beatmap.
    /// </summary>
    /// <param name="options">A runtime `Generator.timingTicks` request against the active beatmap.</param>
    /// <returns>The timing ticks in the requested range</returns>
    public Model.TimingTicksResult TimingTicks(TimingTickSpanOptions options) => api.TimingTicks(new Model.TimingTickSpanRequest(options.EndTime, options.SnapDivisor, options.StartTime));

    /// <summary>
    /// Return the runtime's single world, or null when no world has been created yet.
    /// </summary>
    /// <returns>The runtime's world, or null</returns>
    public Model.OptionalWorldResult World() => api.World();
}
