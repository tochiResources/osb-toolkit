#nullable disable
#pragma warning disable CS0108, CS0109, CS0114
using System;
using tochiRes.osbTK.Api;
using tochiRes.osbTK.Client;
using tochiRes.osbTK.Model;
using Model = tochiRes.osbTK.Model;
using AudioRuntime = global::tochiRes.osbTK.Client.Runtime.Audio;
using BeatmapRuntime = global::tochiRes.osbTK.Client.Runtime.Beatmap;
using Camera2dRuntime = global::tochiRes.osbTK.Client.Runtime.Camera2d;
using Camera3dRuntime = global::tochiRes.osbTK.Client.Runtime.Camera3d;
using ControlPointRuntime = global::tochiRes.osbTK.Client.Runtime.ControlPoint;
using GroupRuntime = global::tochiRes.osbTK.Client.Runtime.Group;
using LayerRuntime = global::tochiRes.osbTK.Client.Runtime.Layer;
using Layer2dRuntime = global::tochiRes.osbTK.Client.Runtime.Layer2d;
using Layer3dRuntime = global::tochiRes.osbTK.Client.Runtime.Layer3d;
using Node2dRuntime = global::tochiRes.osbTK.Client.Runtime.Node2d;
using Node3dRuntime = global::tochiRes.osbTK.Client.Runtime.Node3d;
using Object2dRuntime = global::tochiRes.osbTK.Client.Runtime.Object2d;
using Object3dRuntime = global::tochiRes.osbTK.Client.Runtime.Object3d;
using Scene2dRuntime = global::tochiRes.osbTK.Client.Runtime.Scene2d;
using Scene3dRuntime = global::tochiRes.osbTK.Client.Runtime.Scene3d;
using SpriteRuntime = global::tochiRes.osbTK.Client.Runtime.Sprite;
using WorldRuntime = global::tochiRes.osbTK.Client.Runtime.World;
using World2dRuntime = global::tochiRes.osbTK.Client.Runtime.World2d;
using World3dRuntime = global::tochiRes.osbTK.Client.Runtime.World3d;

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

    /// <summary>Wraps a runtime value factory result as its public client.</summary>
    protected virtual object CreateValueClient(string tag, object value) => value;

    /// <summary>
    /// Return the active timeline context's mapsets, selected difficulty, beatmap metadata and sampled BPM.
    /// </summary>
    /// <returns>The active timeline context information</returns>
    public Model.TimelineContextInfo ActiveContext() =>
        this.ActiveContext(new GeneratorTimelineInfoOptions {  });

    /// <summary>
    /// Return the active timeline context's mapsets, selected difficulty, beatmap metadata and sampled BPM.
    /// </summary>
    /// <param name="time">The time in milliseconds used for the BPM sample (default `0`).</param>
    /// <returns>The active timeline context information</returns>
    public Model.TimelineContextInfo ActiveContext(double? time) =>
        this.ActiveContext(new GeneratorTimelineInfoOptions { Time = time });

    /// <summary>
    /// Return the active timeline context's mapsets, selected difficulty, beatmap metadata and sampled BPM.
    /// </summary>
    /// <param name="time">The time in milliseconds used for the BPM sample (default `0`).</param>
    /// <param name="options">The remaining options; the positional values above take precedence.</param>
    /// <returns>The active timeline context information</returns>
    public Model.TimelineContextInfo ActiveContext(double? time, GeneratorTimelineInfoOptions options)
    {
        options.Time = time;
        return this.ActiveContext(options);
    }

    /// <summary>
    /// Return the active timeline context's mapsets, selected difficulty, beatmap metadata and sampled BPM.
    /// </summary>
    /// <param name="options">A generator runtime timeline context info query.</param>
    /// <returns>The active timeline context information</returns>
    public Model.TimelineContextInfo ActiveContext(GeneratorTimelineInfoOptions options) => api.ActiveContext(new Model.GeneratorTimelineInfoRequest(time: options.Time, timeline: options.Timeline));

    /// <summary>
    /// Select the active timeline at a time: the active-command timeline with the largest index.
    /// </summary>
    /// <returns>The active timeline selection</returns>
    public Model.ActiveItemResult ActiveTimeline() =>
        this.ActiveTimeline(new GeneratorTimelineInfoOptions {  });

    /// <summary>
    /// Select the active timeline at a time: the active-command timeline with the largest index.
    /// </summary>
    /// <param name="time">The time in milliseconds used for the BPM sample (default `0`).</param>
    /// <returns>The active timeline selection</returns>
    public Model.ActiveItemResult ActiveTimeline(double? time) =>
        this.ActiveTimeline(new GeneratorTimelineInfoOptions { Time = time });

    /// <summary>
    /// Select the active timeline at a time: the active-command timeline with the largest index.
    /// </summary>
    /// <param name="time">The time in milliseconds used for the BPM sample (default `0`).</param>
    /// <param name="options">The remaining options; the positional values above take precedence.</param>
    /// <returns>The active timeline selection</returns>
    public Model.ActiveItemResult ActiveTimeline(double? time, GeneratorTimelineInfoOptions options)
    {
        options.Time = time;
        return this.ActiveTimeline(options);
    }

    /// <summary>
    /// Select the active timeline at a time: the active-command timeline with the largest index.
    /// </summary>
    /// <param name="options">A generator runtime timeline context info query.</param>
    /// <returns>The active timeline selection</returns>
    public Model.ActiveItemResult ActiveTimeline(GeneratorTimelineInfoOptions options) => api.ActiveTimeline(new Model.GeneratorTimelineInfoRequest(time: options.Time, timeline: options.Timeline));

    /// <summary>
    /// Register a project-relative path as a generator dependency for host watching.
    /// </summary>
    /// <param name="path">The input file path.</param>
    public void AddDependency(string path) =>
        this.AddDependency(new PathOptions { Path = path });

    /// <summary>
    /// Register a project-relative path as a generator dependency for host watching.
    /// </summary>
    /// <param name="options">A request carrying a single file path.</param>
    public void AddDependency(PathOptions options)
    {
        api.AddDependency(new Model.PathRequest(path: options.Path));
    }

    /// <summary>
    /// Apply the generate post-process to the layer objects themselves instead of to a generated storyboard: keyframed objects (texts, groups, lines, triangles, meshes, 3D objects) get per-kind sampling, in/out clipping, kind filters, baked easing intensities, offsets and unrolled loops on their stored keyframes; plain sprites, animations and samples get them on their storyboard commands. Objects the include/exclude filters drop are removed from their layer. Read the result with `commands`, the object values or `Generator.generate`.
    /// </summary>
    public void ApplyGenerate() =>
        this.ApplyGenerate(new GeneratorGenerateOptions {  });

    /// <summary>
    /// Apply the generate post-process to the layer objects themselves instead of to a generated storyboard: keyframed objects (texts, groups, lines, triangles, meshes, 3D objects) get per-kind sampling, in/out clipping, kind filters, baked easing intensities, offsets and unrolled loops on their stored keyframes; plain sprites, animations and samples get them on their storyboard commands. Objects the include/exclude filters drop are removed from their layer. Read the result with `commands`, the object values or `Generator.generate`.
    /// </summary>
    /// <param name="options">The generate options (time step, sampling, filters, easing intensities, offsets and loops), from `Generator.createGenerateOptions`.</param>
    public void ApplyGenerate(Model.GenerateOptions options) =>
        this.ApplyGenerate(new GeneratorGenerateOptions { Options = options });

    /// <summary>
    /// Apply the generate post-process to the layer objects themselves instead of to a generated storyboard: keyframed objects (texts, groups, lines, triangles, meshes, 3D objects) get per-kind sampling, in/out clipping, kind filters, baked easing intensities, offsets and unrolled loops on their stored keyframes; plain sprites, animations and samples get them on their storyboard commands. Objects the include/exclude filters drop are removed from their layer. Read the result with `commands`, the object values or `Generator.generate`.
    /// </summary>
    /// <param name="options">`Generator.generate`: options for the built storyboard.</param>
    public void ApplyGenerate(GeneratorGenerateOptions options)
    {
        api.ApplyGenerate(new Model.GeneratorGenerateRequest(options: options.Options));
    }

    /// <summary>
    /// Assign an .osu difficulty to a runtime timeline mapset and optionally activate it.
    /// </summary>
    /// <param name="beatmap">The `.osu` beatmap difficulty to assign.</param>
    /// <returns>The updated timeline context information</returns>
    public Model.TimelineContextInfo AssignDifficulty(Model.Beatmap beatmap) =>
        this.AssignDifficulty(new GeneratorAssignDifficultyOptions { Beatmap = beatmap });

    /// <summary>
    /// Assign an .osu difficulty to a runtime timeline mapset and optionally activate it.
    /// </summary>
    /// <param name="beatmap">The `.osu` beatmap difficulty to assign.</param>
    /// <param name="options">The remaining options; the positional values above take precedence.</param>
    /// <returns>The updated timeline context information</returns>
    public Model.TimelineContextInfo AssignDifficulty(Model.Beatmap beatmap, GeneratorAssignDifficultyOptions options)
    {
        options.Beatmap = beatmap;
        return this.AssignDifficulty(options);
    }

    /// <summary>
    /// Assign an .osu difficulty to a runtime timeline mapset and optionally activate it.
    /// </summary>
    /// <param name="options">A generator runtime difficulty assignment request.</param>
    /// <returns>The updated timeline context information</returns>
    public Model.TimelineContextInfo AssignDifficulty(GeneratorAssignDifficultyOptions options) => api.AssignDifficulty(new Model.GeneratorAssignDifficultyRequest(beatmap: options.Beatmap, mapset: options.Mapset, select: options.Select, timeline: options.Timeline));

    /// <summary>
    /// Assign a mapset and its .osu difficulties to a runtime timeline and optionally activate it.
    /// </summary>
    /// <param name="mapset">The mapset to assign.</param>
    /// <returns>The updated timeline context information</returns>
    public Model.TimelineContextInfo AssignMapset(Model.Mapset mapset) =>
        this.AssignMapset(new GeneratorAssignMapsetOptions { Mapset = mapset });

    /// <summary>
    /// Assign a mapset and its .osu difficulties to a runtime timeline and optionally activate it.
    /// </summary>
    /// <param name="mapset">The mapset to assign.</param>
    /// <param name="options">The remaining options; the positional values above take precedence.</param>
    /// <returns>The updated timeline context information</returns>
    public Model.TimelineContextInfo AssignMapset(Model.Mapset mapset, GeneratorAssignMapsetOptions options)
    {
        options.Mapset = mapset;
        return this.AssignMapset(options);
    }

    /// <summary>
    /// Assign a mapset and its .osu difficulties to a runtime timeline and optionally activate it.
    /// </summary>
    /// <param name="options">A generator runtime mapset assignment request.</param>
    /// <returns>The updated timeline context information</returns>
    public Model.TimelineContextInfo AssignMapset(GeneratorAssignMapsetOptions options) => api.AssignMapset(new Model.GeneratorAssignMapsetRequest(mapset: options.Mapset, select: options.Select, timeline: options.Timeline));

    /// <summary>
    /// Return the duration of the runtime's loaded audio in milliseconds.
    /// </summary>
    /// <returns>The loaded audio duration in milliseconds</returns>
    public double AudioDuration() => api.AudioDuration().AudioDuration;

    /// <summary>
    /// Return the active beatmap's beat duration at a time, preferring the active timeline difficulty.
    /// </summary>
    /// <param name="time">The time in milliseconds.</param>
    /// <returns>The active beatmap beat duration at the queried time</returns>
    public double BeatDurationAt(double time) =>
        this.BeatDurationAt(new TimeOptions { Time = time });

    /// <summary>
    /// Return the active beatmap's beat duration at a time, preferring the active timeline difficulty.
    /// </summary>
    /// <param name="options">A time query.</param>
    /// <returns>The active beatmap beat duration at the queried time</returns>
    public double BeatDurationAt(TimeOptions options) => api.BeatDurationAt(new Model.TimeRequest(time: options.Time)).Value;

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
    /// <param name="time">The time in milliseconds.</param>
    /// <returns>The active beatmap BPM at the queried time</returns>
    public double BpmAt(double time) =>
        this.BpmAt(new TimeOptions { Time = time });

    /// <summary>
    /// Return the active beatmap's BPM at a time, preferring the active timeline difficulty.
    /// </summary>
    /// <param name="options">A time query.</param>
    /// <returns>The active beatmap BPM at the queried time</returns>
    public double BpmAt(TimeOptions options) => api.BpmAt(new Model.TimeRequest(time: options.Time)).Value;

    /// <summary>
    /// Clear the shared generator memory and disk cache, including cached `Generator.applyGenerate` results and cached textures.
    /// </summary>
    public void ClearCache()
    {
        api.ClearCache();
    }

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
    /// <param name="baseName">The script base identifier.</param>
    /// <returns>The updated generator context metadata</returns>
    public Model.GeneratorContextInfo ConfigureContext(string baseName) =>
        this.ConfigureContext(new GeneratorContextOptions { BaseName = baseName });

    /// <summary>
    /// Update the generator context paths, name, storyboard folder and RNG seed.
    /// </summary>
    /// <param name="baseName">The script base identifier.</param>
    /// <param name="options">The remaining options; the positional values above take precedence.</param>
    /// <returns>The updated generator context metadata</returns>
    public Model.GeneratorContextInfo ConfigureContext(string baseName, GeneratorContextOptions options)
    {
        options.BaseName = baseName;
        return this.ConfigureContext(options);
    }

    /// <summary>
    /// Update the generator context paths, name, storyboard folder and RNG seed.
    /// </summary>
    /// <param name="options">Configure generator context paths and metadata.</param>
    /// <returns>The updated generator context metadata</returns>
    public Model.GeneratorContextInfo ConfigureContext(GeneratorContextOptions options) => api.ConfigureContext(new Model.GeneratorContextRequest(baseName: options.BaseName, filesystem: options.Filesystem, height: options.Height, mapsetPath: options.MapsetPath, multithreaded: options.Multithreaded, name: options.Name, projectPath: options.ProjectPath, randomSeed: options.RandomSeed, storyboardFolder: options.StoryboardFolder, width: options.Width));

    /// <summary>
    /// Layer a command sampling over the generator's: the sampling baked objects (texts, groups, lines, triangles, meshes and 3D objects) use for their keyframes. Returns the configured sampling.
    /// </summary>
    /// <returns>The configured command sampling</returns>
    public Model.CommandSampling ConfigureSampling() =>
        this.ConfigureSampling(new SamplingOptions {  });

    /// <summary>
    /// Layer a command sampling over the generator's: the sampling baked objects (texts, groups, lines, triangles, meshes and 3D objects) use for their keyframes. Returns the configured sampling.
    /// </summary>
    /// <param name="algorithm">The default reduction algorithm for every kind.</param>
    /// <returns>The configured command sampling</returns>
    public Model.CommandSampling ConfigureSampling(Model.SamplingAlgorithm? algorithm) =>
        this.ConfigureSampling(new SamplingOptions { Algorithm = algorithm });

    /// <summary>
    /// Layer a command sampling over the generator's: the sampling baked objects (texts, groups, lines, triangles, meshes and 3D objects) use for their keyframes. Returns the configured sampling.
    /// </summary>
    /// <param name="algorithm">The default reduction algorithm for every kind.</param>
    /// <param name="timeStep">The default sample step in milliseconds for every kind.</param>
    /// <returns>The configured command sampling</returns>
    public Model.CommandSampling ConfigureSampling(Model.SamplingAlgorithm? algorithm, double? timeStep) =>
        this.ConfigureSampling(new SamplingOptions { Algorithm = algorithm, TimeStep = timeStep });

    /// <summary>
    /// Layer a command sampling over the generator's: the sampling baked objects (texts, groups, lines, triangles, meshes and 3D objects) use for their keyframes. Returns the configured sampling.
    /// </summary>
    /// <param name="algorithm">The default reduction algorithm for every kind.</param>
    /// <param name="timeStep">The default sample step in milliseconds for every kind.</param>
    /// <param name="options">The remaining options; the positional values above take precedence.</param>
    /// <returns>The configured command sampling</returns>
    public Model.CommandSampling ConfigureSampling(Model.SamplingAlgorithm? algorithm, double? timeStep, SamplingOptions options)
    {
        options.Algorithm = algorithm;
        options.TimeStep = timeStep;
        return this.ConfigureSampling(options);
    }

    /// <summary>
    /// Layer a command sampling over the generator's: the sampling baked objects (texts, groups, lines, triangles, meshes and 3D objects) use for their keyframes. Returns the configured sampling.
    /// </summary>
    /// <param name="options">Create or configure the sampling of every generated command kind.</param>
    /// <returns>The configured command sampling</returns>
    public Model.CommandSampling ConfigureSampling(SamplingOptions options) => api.ConfigureSampling(new Model.SamplingRequest(algorithm: options.Algorithm, color: options.Color, decimals: options.Decimals, easingBake: options.EasingBake, endThreshold: options.EndThreshold, fade: options.Fade, move: options.Move, moveX: options.MoveX, moveY: options.MoveY, rotate: options.Rotate, sampling: options.Sampling, scale: options.Scale, scaleVec: options.ScaleVec, smoothing: options.Smoothing, startThreshold: options.StartThreshold, threshold: options.Threshold, timeStep: options.TimeStep));

    /// <summary>
    /// Set the generator's sampling of generated `color` commands. Returns the configured command sampling.
    /// </summary>
    /// <returns>The configured command sampling</returns>
    public Model.CommandSampling ConfigureSamplingColor() =>
        this.ConfigureSamplingColor(new SamplingColorOptions {  });

    /// <summary>
    /// Set the generator's sampling of generated `color` commands. Returns the configured command sampling.
    /// </summary>
    /// <param name="algorithm">The reduction algorithm.</param>
    /// <returns>The configured command sampling</returns>
    public Model.CommandSampling ConfigureSamplingColor(Model.SamplingAlgorithm? algorithm) =>
        this.ConfigureSamplingColor(new SamplingColorOptions { Algorithm = algorithm });

    /// <summary>
    /// Set the generator's sampling of generated `color` commands. Returns the configured command sampling.
    /// </summary>
    /// <param name="algorithm">The reduction algorithm.</param>
    /// <param name="tolerance">The largest error a reduced command may have, in this kind's units.</param>
    /// <returns>The configured command sampling</returns>
    public Model.CommandSampling ConfigureSamplingColor(Model.SamplingAlgorithm? algorithm, double? tolerance) =>
        this.ConfigureSamplingColor(new SamplingColorOptions { Algorithm = algorithm, Tolerance = tolerance });

    /// <summary>
    /// Set the generator's sampling of generated `color` commands. Returns the configured command sampling.
    /// </summary>
    /// <param name="algorithm">The reduction algorithm.</param>
    /// <param name="tolerance">The largest error a reduced command may have, in this kind's units.</param>
    /// <param name="timeStep">The sample step in milliseconds.</param>
    /// <returns>The configured command sampling</returns>
    public Model.CommandSampling ConfigureSamplingColor(Model.SamplingAlgorithm? algorithm, double? tolerance, double? timeStep) =>
        this.ConfigureSamplingColor(new SamplingColorOptions { Algorithm = algorithm, Tolerance = tolerance, TimeStep = timeStep });

    /// <summary>
    /// Set the generator's sampling of generated `color` commands. Returns the configured command sampling.
    /// </summary>
    /// <param name="algorithm">The reduction algorithm.</param>
    /// <param name="tolerance">The largest error a reduced command may have, in this kind's units.</param>
    /// <param name="timeStep">The sample step in milliseconds.</param>
    /// <param name="options">The remaining options; the positional values above take precedence.</param>
    /// <returns>The configured command sampling</returns>
    public Model.CommandSampling ConfigureSamplingColor(Model.SamplingAlgorithm? algorithm, double? tolerance, double? timeStep, SamplingColorOptions options)
    {
        options.Algorithm = algorithm;
        options.Tolerance = tolerance;
        options.TimeStep = timeStep;
        return this.ConfigureSamplingColor(options);
    }

    /// <summary>
    /// Set the generator's sampling of generated `color` commands. Returns the configured command sampling.
    /// </summary>
    /// <param name="options">Create or configure the sampling of generated `color` commands.</param>
    /// <returns>The configured command sampling</returns>
    public Model.CommandSampling ConfigureSamplingColor(SamplingColorOptions options) => api.ConfigureSamplingColor(new Model.SamplingColorRequest(algorithm: options.Algorithm, decimals: options.Decimals, easingBake: options.EasingBake, endThreshold: options.EndThreshold, sampling: options.Sampling, smoothing: options.Smoothing, startThreshold: options.StartThreshold, threshold: options.Threshold, timeStep: options.TimeStep, tolerance: options.Tolerance));

    /// <summary>
    /// Set the generator's sampling of generated `fade` commands. Returns the configured command sampling.
    /// </summary>
    /// <returns>The configured command sampling</returns>
    public Model.CommandSampling ConfigureSamplingFade() =>
        this.ConfigureSamplingFade(new SamplingFadeOptions {  });

    /// <summary>
    /// Set the generator's sampling of generated `fade` commands. Returns the configured command sampling.
    /// </summary>
    /// <param name="algorithm">The reduction algorithm.</param>
    /// <returns>The configured command sampling</returns>
    public Model.CommandSampling ConfigureSamplingFade(Model.SamplingAlgorithm? algorithm) =>
        this.ConfigureSamplingFade(new SamplingFadeOptions { Algorithm = algorithm });

    /// <summary>
    /// Set the generator's sampling of generated `fade` commands. Returns the configured command sampling.
    /// </summary>
    /// <param name="algorithm">The reduction algorithm.</param>
    /// <param name="tolerance">The largest error a reduced command may have, in this kind's units.</param>
    /// <returns>The configured command sampling</returns>
    public Model.CommandSampling ConfigureSamplingFade(Model.SamplingAlgorithm? algorithm, double? tolerance) =>
        this.ConfigureSamplingFade(new SamplingFadeOptions { Algorithm = algorithm, Tolerance = tolerance });

    /// <summary>
    /// Set the generator's sampling of generated `fade` commands. Returns the configured command sampling.
    /// </summary>
    /// <param name="algorithm">The reduction algorithm.</param>
    /// <param name="tolerance">The largest error a reduced command may have, in this kind's units.</param>
    /// <param name="timeStep">The sample step in milliseconds.</param>
    /// <returns>The configured command sampling</returns>
    public Model.CommandSampling ConfigureSamplingFade(Model.SamplingAlgorithm? algorithm, double? tolerance, double? timeStep) =>
        this.ConfigureSamplingFade(new SamplingFadeOptions { Algorithm = algorithm, Tolerance = tolerance, TimeStep = timeStep });

    /// <summary>
    /// Set the generator's sampling of generated `fade` commands. Returns the configured command sampling.
    /// </summary>
    /// <param name="algorithm">The reduction algorithm.</param>
    /// <param name="tolerance">The largest error a reduced command may have, in this kind's units.</param>
    /// <param name="timeStep">The sample step in milliseconds.</param>
    /// <param name="options">The remaining options; the positional values above take precedence.</param>
    /// <returns>The configured command sampling</returns>
    public Model.CommandSampling ConfigureSamplingFade(Model.SamplingAlgorithm? algorithm, double? tolerance, double? timeStep, SamplingFadeOptions options)
    {
        options.Algorithm = algorithm;
        options.Tolerance = tolerance;
        options.TimeStep = timeStep;
        return this.ConfigureSamplingFade(options);
    }

    /// <summary>
    /// Set the generator's sampling of generated `fade` commands. Returns the configured command sampling.
    /// </summary>
    /// <param name="options">Create or configure the sampling of generated `fade` commands.</param>
    /// <returns>The configured command sampling</returns>
    public Model.CommandSampling ConfigureSamplingFade(SamplingFadeOptions options) => api.ConfigureSamplingFade(new Model.SamplingFadeRequest(algorithm: options.Algorithm, decimals: options.Decimals, easingBake: options.EasingBake, endThreshold: options.EndThreshold, sampling: options.Sampling, smoothing: options.Smoothing, startThreshold: options.StartThreshold, threshold: options.Threshold, timeStep: options.TimeStep, tolerance: options.Tolerance));

    /// <summary>
    /// Set the generator's sampling of generated `move` commands. Returns the configured command sampling.
    /// </summary>
    /// <returns>The configured command sampling</returns>
    public Model.CommandSampling ConfigureSamplingMove() =>
        this.ConfigureSamplingMove(new SamplingMoveOptions {  });

    /// <summary>
    /// Set the generator's sampling of generated `move` commands. Returns the configured command sampling.
    /// </summary>
    /// <param name="algorithm">The reduction algorithm.</param>
    /// <returns>The configured command sampling</returns>
    public Model.CommandSampling ConfigureSamplingMove(Model.SamplingAlgorithm? algorithm) =>
        this.ConfigureSamplingMove(new SamplingMoveOptions { Algorithm = algorithm });

    /// <summary>
    /// Set the generator's sampling of generated `move` commands. Returns the configured command sampling.
    /// </summary>
    /// <param name="algorithm">The reduction algorithm.</param>
    /// <param name="tolerance">The largest error a reduced command may have, in this kind's units.</param>
    /// <returns>The configured command sampling</returns>
    public Model.CommandSampling ConfigureSamplingMove(Model.SamplingAlgorithm? algorithm, double? tolerance) =>
        this.ConfigureSamplingMove(new SamplingMoveOptions { Algorithm = algorithm, Tolerance = tolerance });

    /// <summary>
    /// Set the generator's sampling of generated `move` commands. Returns the configured command sampling.
    /// </summary>
    /// <param name="algorithm">The reduction algorithm.</param>
    /// <param name="tolerance">The largest error a reduced command may have, in this kind's units.</param>
    /// <param name="timeStep">The sample step in milliseconds.</param>
    /// <returns>The configured command sampling</returns>
    public Model.CommandSampling ConfigureSamplingMove(Model.SamplingAlgorithm? algorithm, double? tolerance, double? timeStep) =>
        this.ConfigureSamplingMove(new SamplingMoveOptions { Algorithm = algorithm, Tolerance = tolerance, TimeStep = timeStep });

    /// <summary>
    /// Set the generator's sampling of generated `move` commands. Returns the configured command sampling.
    /// </summary>
    /// <param name="algorithm">The reduction algorithm.</param>
    /// <param name="tolerance">The largest error a reduced command may have, in this kind's units.</param>
    /// <param name="timeStep">The sample step in milliseconds.</param>
    /// <param name="options">The remaining options; the positional values above take precedence.</param>
    /// <returns>The configured command sampling</returns>
    public Model.CommandSampling ConfigureSamplingMove(Model.SamplingAlgorithm? algorithm, double? tolerance, double? timeStep, SamplingMoveOptions options)
    {
        options.Algorithm = algorithm;
        options.Tolerance = tolerance;
        options.TimeStep = timeStep;
        return this.ConfigureSamplingMove(options);
    }

    /// <summary>
    /// Set the generator's sampling of generated `move` commands. Returns the configured command sampling.
    /// </summary>
    /// <param name="options">Create or configure the sampling of generated `move` commands.</param>
    /// <returns>The configured command sampling</returns>
    public Model.CommandSampling ConfigureSamplingMove(SamplingMoveOptions options) => api.ConfigureSamplingMove(new Model.SamplingMoveRequest(algorithm: options.Algorithm, decimals: options.Decimals, easingBake: options.EasingBake, endThreshold: options.EndThreshold, sampling: options.Sampling, smoothing: options.Smoothing, startThreshold: options.StartThreshold, threshold: options.Threshold, timeStep: options.TimeStep, tolerance: options.Tolerance));

    /// <summary>
    /// Set the generator's sampling of generated `moveX` commands. Returns the configured command sampling.
    /// </summary>
    /// <returns>The configured command sampling</returns>
    public Model.CommandSampling ConfigureSamplingMoveX() =>
        this.ConfigureSamplingMoveX(new SamplingMoveXOptions {  });

    /// <summary>
    /// Set the generator's sampling of generated `moveX` commands. Returns the configured command sampling.
    /// </summary>
    /// <param name="algorithm">The reduction algorithm.</param>
    /// <returns>The configured command sampling</returns>
    public Model.CommandSampling ConfigureSamplingMoveX(Model.SamplingAlgorithm? algorithm) =>
        this.ConfigureSamplingMoveX(new SamplingMoveXOptions { Algorithm = algorithm });

    /// <summary>
    /// Set the generator's sampling of generated `moveX` commands. Returns the configured command sampling.
    /// </summary>
    /// <param name="algorithm">The reduction algorithm.</param>
    /// <param name="tolerance">The largest error a reduced command may have, in this kind's units.</param>
    /// <returns>The configured command sampling</returns>
    public Model.CommandSampling ConfigureSamplingMoveX(Model.SamplingAlgorithm? algorithm, double? tolerance) =>
        this.ConfigureSamplingMoveX(new SamplingMoveXOptions { Algorithm = algorithm, Tolerance = tolerance });

    /// <summary>
    /// Set the generator's sampling of generated `moveX` commands. Returns the configured command sampling.
    /// </summary>
    /// <param name="algorithm">The reduction algorithm.</param>
    /// <param name="tolerance">The largest error a reduced command may have, in this kind's units.</param>
    /// <param name="timeStep">The sample step in milliseconds.</param>
    /// <returns>The configured command sampling</returns>
    public Model.CommandSampling ConfigureSamplingMoveX(Model.SamplingAlgorithm? algorithm, double? tolerance, double? timeStep) =>
        this.ConfigureSamplingMoveX(new SamplingMoveXOptions { Algorithm = algorithm, Tolerance = tolerance, TimeStep = timeStep });

    /// <summary>
    /// Set the generator's sampling of generated `moveX` commands. Returns the configured command sampling.
    /// </summary>
    /// <param name="algorithm">The reduction algorithm.</param>
    /// <param name="tolerance">The largest error a reduced command may have, in this kind's units.</param>
    /// <param name="timeStep">The sample step in milliseconds.</param>
    /// <param name="options">The remaining options; the positional values above take precedence.</param>
    /// <returns>The configured command sampling</returns>
    public Model.CommandSampling ConfigureSamplingMoveX(Model.SamplingAlgorithm? algorithm, double? tolerance, double? timeStep, SamplingMoveXOptions options)
    {
        options.Algorithm = algorithm;
        options.Tolerance = tolerance;
        options.TimeStep = timeStep;
        return this.ConfigureSamplingMoveX(options);
    }

    /// <summary>
    /// Set the generator's sampling of generated `moveX` commands. Returns the configured command sampling.
    /// </summary>
    /// <param name="options">Create or configure the sampling of generated `moveX` commands.</param>
    /// <returns>The configured command sampling</returns>
    public Model.CommandSampling ConfigureSamplingMoveX(SamplingMoveXOptions options) => api.ConfigureSamplingMoveX(new Model.SamplingMoveXRequest(algorithm: options.Algorithm, decimals: options.Decimals, easingBake: options.EasingBake, endThreshold: options.EndThreshold, sampling: options.Sampling, smoothing: options.Smoothing, startThreshold: options.StartThreshold, threshold: options.Threshold, timeStep: options.TimeStep, tolerance: options.Tolerance));

    /// <summary>
    /// Set the generator's sampling of generated `moveY` commands. Returns the configured command sampling.
    /// </summary>
    /// <returns>The configured command sampling</returns>
    public Model.CommandSampling ConfigureSamplingMoveY() =>
        this.ConfigureSamplingMoveY(new SamplingMoveYOptions {  });

    /// <summary>
    /// Set the generator's sampling of generated `moveY` commands. Returns the configured command sampling.
    /// </summary>
    /// <param name="algorithm">The reduction algorithm.</param>
    /// <returns>The configured command sampling</returns>
    public Model.CommandSampling ConfigureSamplingMoveY(Model.SamplingAlgorithm? algorithm) =>
        this.ConfigureSamplingMoveY(new SamplingMoveYOptions { Algorithm = algorithm });

    /// <summary>
    /// Set the generator's sampling of generated `moveY` commands. Returns the configured command sampling.
    /// </summary>
    /// <param name="algorithm">The reduction algorithm.</param>
    /// <param name="tolerance">The largest error a reduced command may have, in this kind's units.</param>
    /// <returns>The configured command sampling</returns>
    public Model.CommandSampling ConfigureSamplingMoveY(Model.SamplingAlgorithm? algorithm, double? tolerance) =>
        this.ConfigureSamplingMoveY(new SamplingMoveYOptions { Algorithm = algorithm, Tolerance = tolerance });

    /// <summary>
    /// Set the generator's sampling of generated `moveY` commands. Returns the configured command sampling.
    /// </summary>
    /// <param name="algorithm">The reduction algorithm.</param>
    /// <param name="tolerance">The largest error a reduced command may have, in this kind's units.</param>
    /// <param name="timeStep">The sample step in milliseconds.</param>
    /// <returns>The configured command sampling</returns>
    public Model.CommandSampling ConfigureSamplingMoveY(Model.SamplingAlgorithm? algorithm, double? tolerance, double? timeStep) =>
        this.ConfigureSamplingMoveY(new SamplingMoveYOptions { Algorithm = algorithm, Tolerance = tolerance, TimeStep = timeStep });

    /// <summary>
    /// Set the generator's sampling of generated `moveY` commands. Returns the configured command sampling.
    /// </summary>
    /// <param name="algorithm">The reduction algorithm.</param>
    /// <param name="tolerance">The largest error a reduced command may have, in this kind's units.</param>
    /// <param name="timeStep">The sample step in milliseconds.</param>
    /// <param name="options">The remaining options; the positional values above take precedence.</param>
    /// <returns>The configured command sampling</returns>
    public Model.CommandSampling ConfigureSamplingMoveY(Model.SamplingAlgorithm? algorithm, double? tolerance, double? timeStep, SamplingMoveYOptions options)
    {
        options.Algorithm = algorithm;
        options.Tolerance = tolerance;
        options.TimeStep = timeStep;
        return this.ConfigureSamplingMoveY(options);
    }

    /// <summary>
    /// Set the generator's sampling of generated `moveY` commands. Returns the configured command sampling.
    /// </summary>
    /// <param name="options">Create or configure the sampling of generated `moveY` commands.</param>
    /// <returns>The configured command sampling</returns>
    public Model.CommandSampling ConfigureSamplingMoveY(SamplingMoveYOptions options) => api.ConfigureSamplingMoveY(new Model.SamplingMoveYRequest(algorithm: options.Algorithm, decimals: options.Decimals, easingBake: options.EasingBake, endThreshold: options.EndThreshold, sampling: options.Sampling, smoothing: options.Smoothing, startThreshold: options.StartThreshold, threshold: options.Threshold, timeStep: options.TimeStep, tolerance: options.Tolerance));

    /// <summary>
    /// Set the generator's sampling of generated `rotate` commands. Returns the configured command sampling.
    /// </summary>
    /// <returns>The configured command sampling</returns>
    public Model.CommandSampling ConfigureSamplingRotate() =>
        this.ConfigureSamplingRotate(new SamplingRotateOptions {  });

    /// <summary>
    /// Set the generator's sampling of generated `rotate` commands. Returns the configured command sampling.
    /// </summary>
    /// <param name="algorithm">The reduction algorithm.</param>
    /// <returns>The configured command sampling</returns>
    public Model.CommandSampling ConfigureSamplingRotate(Model.SamplingAlgorithm? algorithm) =>
        this.ConfigureSamplingRotate(new SamplingRotateOptions { Algorithm = algorithm });

    /// <summary>
    /// Set the generator's sampling of generated `rotate` commands. Returns the configured command sampling.
    /// </summary>
    /// <param name="algorithm">The reduction algorithm.</param>
    /// <param name="tolerance">The largest error a reduced command may have, in this kind's units.</param>
    /// <returns>The configured command sampling</returns>
    public Model.CommandSampling ConfigureSamplingRotate(Model.SamplingAlgorithm? algorithm, double? tolerance) =>
        this.ConfigureSamplingRotate(new SamplingRotateOptions { Algorithm = algorithm, Tolerance = tolerance });

    /// <summary>
    /// Set the generator's sampling of generated `rotate` commands. Returns the configured command sampling.
    /// </summary>
    /// <param name="algorithm">The reduction algorithm.</param>
    /// <param name="tolerance">The largest error a reduced command may have, in this kind's units.</param>
    /// <param name="timeStep">The sample step in milliseconds.</param>
    /// <returns>The configured command sampling</returns>
    public Model.CommandSampling ConfigureSamplingRotate(Model.SamplingAlgorithm? algorithm, double? tolerance, double? timeStep) =>
        this.ConfigureSamplingRotate(new SamplingRotateOptions { Algorithm = algorithm, Tolerance = tolerance, TimeStep = timeStep });

    /// <summary>
    /// Set the generator's sampling of generated `rotate` commands. Returns the configured command sampling.
    /// </summary>
    /// <param name="algorithm">The reduction algorithm.</param>
    /// <param name="tolerance">The largest error a reduced command may have, in this kind's units.</param>
    /// <param name="timeStep">The sample step in milliseconds.</param>
    /// <param name="options">The remaining options; the positional values above take precedence.</param>
    /// <returns>The configured command sampling</returns>
    public Model.CommandSampling ConfigureSamplingRotate(Model.SamplingAlgorithm? algorithm, double? tolerance, double? timeStep, SamplingRotateOptions options)
    {
        options.Algorithm = algorithm;
        options.Tolerance = tolerance;
        options.TimeStep = timeStep;
        return this.ConfigureSamplingRotate(options);
    }

    /// <summary>
    /// Set the generator's sampling of generated `rotate` commands. Returns the configured command sampling.
    /// </summary>
    /// <param name="options">Create or configure the sampling of generated `rotate` commands.</param>
    /// <returns>The configured command sampling</returns>
    public Model.CommandSampling ConfigureSamplingRotate(SamplingRotateOptions options) => api.ConfigureSamplingRotate(new Model.SamplingRotateRequest(algorithm: options.Algorithm, decimals: options.Decimals, easingBake: options.EasingBake, endThreshold: options.EndThreshold, sampling: options.Sampling, smoothing: options.Smoothing, startThreshold: options.StartThreshold, threshold: options.Threshold, timeStep: options.TimeStep, tolerance: options.Tolerance));

    /// <summary>
    /// Set the generator's sampling of generated `scale` commands. Returns the configured command sampling.
    /// </summary>
    /// <returns>The configured command sampling</returns>
    public Model.CommandSampling ConfigureSamplingScale() =>
        this.ConfigureSamplingScale(new SamplingScaleOptions {  });

    /// <summary>
    /// Set the generator's sampling of generated `scale` commands. Returns the configured command sampling.
    /// </summary>
    /// <param name="algorithm">The reduction algorithm.</param>
    /// <returns>The configured command sampling</returns>
    public Model.CommandSampling ConfigureSamplingScale(Model.SamplingAlgorithm? algorithm) =>
        this.ConfigureSamplingScale(new SamplingScaleOptions { Algorithm = algorithm });

    /// <summary>
    /// Set the generator's sampling of generated `scale` commands. Returns the configured command sampling.
    /// </summary>
    /// <param name="algorithm">The reduction algorithm.</param>
    /// <param name="tolerance">The largest error a reduced command may have, in this kind's units.</param>
    /// <returns>The configured command sampling</returns>
    public Model.CommandSampling ConfigureSamplingScale(Model.SamplingAlgorithm? algorithm, double? tolerance) =>
        this.ConfigureSamplingScale(new SamplingScaleOptions { Algorithm = algorithm, Tolerance = tolerance });

    /// <summary>
    /// Set the generator's sampling of generated `scale` commands. Returns the configured command sampling.
    /// </summary>
    /// <param name="algorithm">The reduction algorithm.</param>
    /// <param name="tolerance">The largest error a reduced command may have, in this kind's units.</param>
    /// <param name="timeStep">The sample step in milliseconds.</param>
    /// <returns>The configured command sampling</returns>
    public Model.CommandSampling ConfigureSamplingScale(Model.SamplingAlgorithm? algorithm, double? tolerance, double? timeStep) =>
        this.ConfigureSamplingScale(new SamplingScaleOptions { Algorithm = algorithm, Tolerance = tolerance, TimeStep = timeStep });

    /// <summary>
    /// Set the generator's sampling of generated `scale` commands. Returns the configured command sampling.
    /// </summary>
    /// <param name="algorithm">The reduction algorithm.</param>
    /// <param name="tolerance">The largest error a reduced command may have, in this kind's units.</param>
    /// <param name="timeStep">The sample step in milliseconds.</param>
    /// <param name="options">The remaining options; the positional values above take precedence.</param>
    /// <returns>The configured command sampling</returns>
    public Model.CommandSampling ConfigureSamplingScale(Model.SamplingAlgorithm? algorithm, double? tolerance, double? timeStep, SamplingScaleOptions options)
    {
        options.Algorithm = algorithm;
        options.Tolerance = tolerance;
        options.TimeStep = timeStep;
        return this.ConfigureSamplingScale(options);
    }

    /// <summary>
    /// Set the generator's sampling of generated `scale` commands. Returns the configured command sampling.
    /// </summary>
    /// <param name="options">Create or configure the sampling of generated `scale` commands.</param>
    /// <returns>The configured command sampling</returns>
    public Model.CommandSampling ConfigureSamplingScale(SamplingScaleOptions options) => api.ConfigureSamplingScale(new Model.SamplingScaleRequest(algorithm: options.Algorithm, decimals: options.Decimals, easingBake: options.EasingBake, endThreshold: options.EndThreshold, sampling: options.Sampling, smoothing: options.Smoothing, startThreshold: options.StartThreshold, threshold: options.Threshold, timeStep: options.TimeStep, tolerance: options.Tolerance));

    /// <summary>
    /// Set the generator's sampling of generated `scaleVec` commands. Returns the configured command sampling.
    /// </summary>
    /// <returns>The configured command sampling</returns>
    public Model.CommandSampling ConfigureSamplingScaleVec() =>
        this.ConfigureSamplingScaleVec(new SamplingScaleVecOptions {  });

    /// <summary>
    /// Set the generator's sampling of generated `scaleVec` commands. Returns the configured command sampling.
    /// </summary>
    /// <param name="algorithm">The reduction algorithm.</param>
    /// <returns>The configured command sampling</returns>
    public Model.CommandSampling ConfigureSamplingScaleVec(Model.SamplingAlgorithm? algorithm) =>
        this.ConfigureSamplingScaleVec(new SamplingScaleVecOptions { Algorithm = algorithm });

    /// <summary>
    /// Set the generator's sampling of generated `scaleVec` commands. Returns the configured command sampling.
    /// </summary>
    /// <param name="algorithm">The reduction algorithm.</param>
    /// <param name="tolerance">The largest error a reduced command may have, in this kind's units.</param>
    /// <returns>The configured command sampling</returns>
    public Model.CommandSampling ConfigureSamplingScaleVec(Model.SamplingAlgorithm? algorithm, double? tolerance) =>
        this.ConfigureSamplingScaleVec(new SamplingScaleVecOptions { Algorithm = algorithm, Tolerance = tolerance });

    /// <summary>
    /// Set the generator's sampling of generated `scaleVec` commands. Returns the configured command sampling.
    /// </summary>
    /// <param name="algorithm">The reduction algorithm.</param>
    /// <param name="tolerance">The largest error a reduced command may have, in this kind's units.</param>
    /// <param name="timeStep">The sample step in milliseconds.</param>
    /// <returns>The configured command sampling</returns>
    public Model.CommandSampling ConfigureSamplingScaleVec(Model.SamplingAlgorithm? algorithm, double? tolerance, double? timeStep) =>
        this.ConfigureSamplingScaleVec(new SamplingScaleVecOptions { Algorithm = algorithm, Tolerance = tolerance, TimeStep = timeStep });

    /// <summary>
    /// Set the generator's sampling of generated `scaleVec` commands. Returns the configured command sampling.
    /// </summary>
    /// <param name="algorithm">The reduction algorithm.</param>
    /// <param name="tolerance">The largest error a reduced command may have, in this kind's units.</param>
    /// <param name="timeStep">The sample step in milliseconds.</param>
    /// <param name="options">The remaining options; the positional values above take precedence.</param>
    /// <returns>The configured command sampling</returns>
    public Model.CommandSampling ConfigureSamplingScaleVec(Model.SamplingAlgorithm? algorithm, double? tolerance, double? timeStep, SamplingScaleVecOptions options)
    {
        options.Algorithm = algorithm;
        options.Tolerance = tolerance;
        options.TimeStep = timeStep;
        return this.ConfigureSamplingScaleVec(options);
    }

    /// <summary>
    /// Set the generator's sampling of generated `scaleVec` commands. Returns the configured command sampling.
    /// </summary>
    /// <param name="options">Create or configure the sampling of generated `scaleVec` commands.</param>
    /// <returns>The configured command sampling</returns>
    public Model.CommandSampling ConfigureSamplingScaleVec(SamplingScaleVecOptions options) => api.ConfigureSamplingScaleVec(new Model.SamplingScaleVecRequest(algorithm: options.Algorithm, decimals: options.Decimals, easingBake: options.EasingBake, endThreshold: options.EndThreshold, sampling: options.Sampling, smoothing: options.Smoothing, startThreshold: options.StartThreshold, threshold: options.Threshold, timeStep: options.TimeStep, tolerance: options.Tolerance));

    /// <summary>
    /// Return the generator context metadata, log and tracked dependencies.
    /// </summary>
    /// <returns>The generator context metadata</returns>
    public Model.GeneratorContextInfo ContextInfo() => api.ContextInfo();

    /// <summary>
    /// Return the control point active in the loaded beatmap at a time.
    /// </summary>
    /// <param name="time">The time in milliseconds.</param>
    /// <returns>The active control point, or null</returns>
    public Model.ControlPoint ControlPointAt(double time) =>
        this.ControlPointAt(new TimeOptions { Time = time });

    /// <summary>
    /// Return the control point active in the loaded beatmap at a time.
    /// </summary>
    /// <param name="options">A time query.</param>
    /// <returns>The active control point, or null</returns>
    public Model.ControlPoint ControlPointAt(TimeOptions options) => api.ControlPointAt(new Model.TimeRequest(time: options.Time));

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
    /// Create a beatmap value from typed fields and return the runtime Beatmap client.
    /// </summary>
    /// <returns>Create a beatmap value from typed fields and return the runtime Beatmap client.</returns>
    public BeatmapRuntime CreateBeatmap() =>
        this.CreateBeatmap(new BeatmapCreateOptions {  });

    /// <summary>
    /// Create a beatmap value from typed fields and return the runtime Beatmap client.
    /// </summary>
    /// <param name="approachRate">Approach rate.</param>
    /// <returns>Create a beatmap value from typed fields and return the runtime Beatmap client.</returns>
    public BeatmapRuntime CreateBeatmap(double approachRate) =>
        this.CreateBeatmap(new BeatmapCreateOptions { ApproachRate = approachRate });

    /// <summary>
    /// Create a beatmap value from typed fields and return the runtime Beatmap client.
    /// </summary>
    /// <param name="approachRate">Approach rate.</param>
    /// <param name="options">The remaining options; the positional values above take precedence.</param>
    /// <returns>Create a beatmap value from typed fields and return the runtime Beatmap client.</returns>
    public BeatmapRuntime CreateBeatmap(double approachRate, BeatmapCreateOptions options)
    {
        options.ApproachRate = approachRate;
        return this.CreateBeatmap(options);
    }

    /// <summary>
    /// Create a beatmap value from typed fields and return the runtime Beatmap client.
    /// </summary>
    /// <param name="options">A `Sprite2d.create` / `Sprite3d.create` request (used by generator factories).</param>
    /// <returns>Create a beatmap value from typed fields and return the runtime Beatmap client.</returns>
    public BeatmapRuntime CreateBeatmap(BeatmapCreateOptions options) => (BeatmapRuntime)CreateValueClient("Beatmap", api.CreateBeatmap(new Model.BeatmapCreateRequest(approachRate: options.ApproachRate, artist: options.Artist, artistUnicode: options.ArtistUnicode, audioFilename: options.AudioFilename, audioLeadIn: options.AudioLeadIn, backgroundPath: options.BackgroundPath, beatmapSetId: options.BeatmapSetId, bookmarks: options.Bookmarks, breaks: options.Breaks, circleSize: options.CircleSize, comboColors: options.ComboColors, creator: options.Creator, formatVersion: options.FormatVersion, hitObjects: options.HitObjects, hpDrainRate: options.HpDrainRate, id: options.Id, mode: options.Mode, overallDifficulty: options.OverallDifficulty, previewTime: options.PreviewTime, sliderMultiplier: options.SliderMultiplier, sliderTickRate: options.SliderTickRate, source: options.Source, stackLeniency: options.StackLeniency, tags: options.Tags, timingPoints: options.TimingPoints, title: options.Title, titleUnicode: options.TitleUnicode, varVersion: options.Version)));

    /// <summary>
    /// Create an empty 2D camera value for use in a world.
    /// </summary>
    /// <returns>A new 2D camera value</returns>
    public Camera2dRuntime CreateCamera2d() =>
        this.CreateCamera2d(new GeneratorCamera2dCreateOptions {  });

    /// <summary>
    /// Create an empty 2D camera value for use in a world.
    /// </summary>
    /// <param name="index">An optional camera selection index.</param>
    /// <returns>A new 2D camera value</returns>
    public Camera2dRuntime CreateCamera2d(int? index) =>
        this.CreateCamera2d(new GeneratorCamera2dCreateOptions { Index = index });

    /// <summary>
    /// Create an empty 2D camera value for use in a world.
    /// </summary>
    /// <param name="index">An optional camera selection index.</param>
    /// <param name="options">The remaining options; the positional values above take precedence.</param>
    /// <returns>A new 2D camera value</returns>
    public Camera2dRuntime CreateCamera2d(int? index, GeneratorCamera2dCreateOptions options)
    {
        options.Index = index;
        return this.CreateCamera2d(options);
    }

    /// <summary>
    /// Create an empty 2D camera value for use in a world.
    /// </summary>
    /// <param name="options">Create a 2D camera value for a generator runtime.</param>
    /// <returns>A new 2D camera value</returns>
    public Camera2dRuntime CreateCamera2d(GeneratorCamera2dCreateOptions options) => (Camera2dRuntime)CreateValueClient("Camera2d", api.CreateCamera2d(new Model.GeneratorCamera2dCreateRequest(index: options.Index, name: options.Name)));

    /// <summary>
    /// Create an empty 3D camera value for use in a world.
    /// </summary>
    /// <returns>A new 3D camera value</returns>
    public Camera3dRuntime CreateCamera3d() =>
        this.CreateCamera3d(new GeneratorCamera3dCreateOptions {  });

    /// <summary>
    /// Create an empty 3D camera value for use in a world.
    /// </summary>
    /// <param name="index">An optional camera selection index.</param>
    /// <returns>A new 3D camera value</returns>
    public Camera3dRuntime CreateCamera3d(int? index) =>
        this.CreateCamera3d(new GeneratorCamera3dCreateOptions { Index = index });

    /// <summary>
    /// Create an empty 3D camera value for use in a world.
    /// </summary>
    /// <param name="index">An optional camera selection index.</param>
    /// <param name="options">The remaining options; the positional values above take precedence.</param>
    /// <returns>A new 3D camera value</returns>
    public Camera3dRuntime CreateCamera3d(int? index, GeneratorCamera3dCreateOptions options)
    {
        options.Index = index;
        return this.CreateCamera3d(options);
    }

    /// <summary>
    /// Create an empty 3D camera value for use in a world.
    /// </summary>
    /// <param name="options">Create a 3D camera value for a generator runtime.</param>
    /// <returns>A new 3D camera value</returns>
    public Camera3dRuntime CreateCamera3d(GeneratorCamera3dCreateOptions options) => (Camera3dRuntime)CreateValueClient("Camera3d", api.CreateCamera3d(new Model.GeneratorCamera3dCreateRequest(index: options.Index, kind: options.Kind, name: options.Name, occlusion: options.Occlusion)));

    /// <summary>
    /// Create a loop that wraps generated commands (every top-level command, or the listed kinds) in a loop group, like `startLoopGroup`.
    /// </summary>
    /// <param name="count">How many times the loop repeats.</param>
    /// <returns>The command loop</returns>
    public Model.CommandLoop CreateCommandLoop(int count) =>
        this.CreateCommandLoop(new CommandLoopCreateOptions { Count = count });

    /// <summary>
    /// Create a loop that wraps generated commands (every top-level command, or the listed kinds) in a loop group, like `startLoopGroup`.
    /// </summary>
    /// <param name="count">How many times the loop repeats.</param>
    /// <param name="startTime">The loop start time in milliseconds (default: the first wrapped command).</param>
    /// <returns>The command loop</returns>
    public Model.CommandLoop CreateCommandLoop(int count, double? startTime) =>
        this.CreateCommandLoop(new CommandLoopCreateOptions { Count = count, StartTime = startTime });

    /// <summary>
    /// Create a loop that wraps generated commands (every top-level command, or the listed kinds) in a loop group, like `startLoopGroup`.
    /// </summary>
    /// <param name="count">How many times the loop repeats.</param>
    /// <param name="startTime">The loop start time in milliseconds (default: the first wrapped command).</param>
    /// <param name="kinds">The command kinds to wrap (default: every top-level command).</param>
    /// <returns>The command loop</returns>
    public Model.CommandLoop CreateCommandLoop(int count, double? startTime, List<Model.StoryboardCommandKind> kinds) =>
        this.CreateCommandLoop(new CommandLoopCreateOptions { Count = count, StartTime = startTime, Kinds = kinds });

    /// <summary>
    /// Create a loop that wraps generated commands (every top-level command, or the listed kinds) in a loop group, like `startLoopGroup`.
    /// </summary>
    /// <param name="options">`Generator.createCommandLoop`: build a command loop.</param>
    /// <returns>The command loop</returns>
    public Model.CommandLoop CreateCommandLoop(CommandLoopCreateOptions options) => api.CreateCommandLoop(new Model.CommandLoopCreateRequest(count: options.Count, kinds: options.Kinds, startTime: options.StartTime));

    /// <summary>
    /// Create a time offset for generated commands (every command, or the listed kinds).
    /// </summary>
    /// <param name="offset">The offset in milliseconds.</param>
    /// <returns>The command offset</returns>
    public Model.CommandOffset CreateCommandOffset(double offset) =>
        this.CreateCommandOffset(new CommandOffsetCreateOptions { Offset = offset });

    /// <summary>
    /// Create a time offset for generated commands (every command, or the listed kinds).
    /// </summary>
    /// <param name="offset">The offset in milliseconds.</param>
    /// <param name="kinds">The command kinds to shift (default: every command).</param>
    /// <returns>The command offset</returns>
    public Model.CommandOffset CreateCommandOffset(double offset, List<Model.StoryboardCommandKind> kinds) =>
        this.CreateCommandOffset(new CommandOffsetCreateOptions { Offset = offset, Kinds = kinds });

    /// <summary>
    /// Create a time offset for generated commands (every command, or the listed kinds).
    /// </summary>
    /// <param name="options">`Generator.createCommandOffset`: build a command time offset.</param>
    /// <returns>The command offset</returns>
    public Model.CommandOffset CreateCommandOffset(CommandOffsetCreateOptions options) => api.CreateCommandOffset(new Model.CommandOffsetCreateRequest(kinds: options.Kinds, offset: options.Offset));

    /// <summary>
    /// Create a control-point value from typed fields and return the runtime ControlPoint client.
    /// </summary>
    /// <returns>Create a control-point value from typed fields and return the runtime ControlPoint client.</returns>
    public ControlPointRuntime CreateControlPoint() =>
        this.CreateControlPoint(new ControlPointCreateOptions {  });

    /// <summary>
    /// Create a control-point value from typed fields and return the runtime ControlPoint client.
    /// </summary>
    /// <param name="beatDuration">Beat duration in milliseconds.</param>
    /// <returns>Create a control-point value from typed fields and return the runtime ControlPoint client.</returns>
    public ControlPointRuntime CreateControlPoint(double beatDuration) =>
        this.CreateControlPoint(new ControlPointCreateOptions { BeatDuration = beatDuration });

    /// <summary>
    /// Create a control-point value from typed fields and return the runtime ControlPoint client.
    /// </summary>
    /// <param name="beatDuration">Beat duration in milliseconds.</param>
    /// <param name="options">The remaining options; the positional values above take precedence.</param>
    /// <returns>Create a control-point value from typed fields and return the runtime ControlPoint client.</returns>
    public ControlPointRuntime CreateControlPoint(double beatDuration, ControlPointCreateOptions options)
    {
        options.BeatDuration = beatDuration;
        return this.CreateControlPoint(options);
    }

    /// <summary>
    /// Create a control-point value from typed fields and return the runtime ControlPoint client.
    /// </summary>
    /// <param name="options">A `ControlPoint` create request.</param>
    /// <returns>Create a control-point value from typed fields and return the runtime ControlPoint client.</returns>
    public ControlPointRuntime CreateControlPoint(ControlPointCreateOptions options) => (ControlPointRuntime)CreateValueClient("ControlPoint", api.CreateControlPoint(new Model.ControlPointCreateRequest(beatDuration: options.BeatDuration, beatPerMeasure: options.BeatPerMeasure, customSampleSet: options.CustomSampleSet, effectFlags: options.EffectFlags, isKiai: options.IsKiai, omitFirstBarLine: options.OmitFirstBarLine, sampleSet: options.SampleSet, speedMultiplier: options.SpeedMultiplier, time: options.Time, timingChange: options.TimingChange, volume: options.Volume)));

    /// <summary>
    /// Create an easing intensity for generated commands (every command, or the listed kinds).
    /// </summary>
    /// <param name="intensity">The easing intensity.</param>
    /// <returns>The easing intensity</returns>
    public Model.EasingIntensity CreateEasingIntensity(double intensity) =>
        this.CreateEasingIntensity(new EasingIntensityCreateOptions { Intensity = intensity });

    /// <summary>
    /// Create an easing intensity for generated commands (every command, or the listed kinds).
    /// </summary>
    /// <param name="intensity">The easing intensity.</param>
    /// <param name="kinds">The command kinds to re-ease (default: every command).</param>
    /// <returns>The easing intensity</returns>
    public Model.EasingIntensity CreateEasingIntensity(double intensity, List<Model.StoryboardCommandKind> kinds) =>
        this.CreateEasingIntensity(new EasingIntensityCreateOptions { Intensity = intensity, Kinds = kinds });

    /// <summary>
    /// Create an easing intensity for generated commands (every command, or the listed kinds).
    /// </summary>
    /// <param name="options">`Generator.createEasingIntensity`: build an easing intensity.</param>
    /// <returns>The easing intensity</returns>
    public Model.EasingIntensity CreateEasingIntensity(EasingIntensityCreateOptions options) => api.CreateEasingIntensity(new Model.EasingIntensityCreateRequest(intensity: options.Intensity, kinds: options.Kinds));

    /// <summary>
    /// Create an include or exclude filter for `Generator.generate`: layers, sprites and objects by name, id or texture path, and command kinds.
    /// </summary>
    /// <returns>The generate filter</returns>
    public Model.GenerateFilter CreateGenerateFilter() =>
        this.CreateGenerateFilter(new GenerateFilterCreateOptions {  });

    /// <summary>
    /// Create an include or exclude filter for `Generator.generate`: layers, sprites and objects by name, id or texture path, and command kinds.
    /// </summary>
    /// <param name="names">Sprite or object names.</param>
    /// <returns>The generate filter</returns>
    public Model.GenerateFilter CreateGenerateFilter(List<string> names) =>
        this.CreateGenerateFilter(new GenerateFilterCreateOptions { Names = names });

    /// <summary>
    /// Create an include or exclude filter for `Generator.generate`: layers, sprites and objects by name, id or texture path, and command kinds.
    /// </summary>
    /// <param name="names">Sprite or object names.</param>
    /// <param name="options">The remaining options; the positional values above take precedence.</param>
    /// <returns>The generate filter</returns>
    public Model.GenerateFilter CreateGenerateFilter(List<string> names, GenerateFilterCreateOptions options)
    {
        options.Names = names;
        return this.CreateGenerateFilter(options);
    }

    /// <summary>
    /// Create an include or exclude filter for `Generator.generate`: layers, sprites and objects by name, id or texture path, and command kinds.
    /// </summary>
    /// <param name="options">`Generator.createGenerateFilter`: build an include or exclude filter.</param>
    /// <returns>The generate filter</returns>
    public Model.GenerateFilter CreateGenerateFilter(GenerateFilterCreateOptions options) => api.CreateGenerateFilter(new Model.GenerateFilterCreateRequest(ids: options.Ids, kinds: options.Kinds, layers: options.Layers, names: options.Names, texturePaths: options.TexturePaths));

    /// <summary>
    /// Create options for `Generator.generate`: time step, sampling, offsets, loops, include/exclude filters and easing intensities.
    /// </summary>
    /// <returns>The generate options</returns>
    public Model.GenerateOptions CreateGenerateOptions() =>
        this.CreateGenerateOptions(new GenerateOptionsCreateOptions {  });

    /// <summary>
    /// Create options for `Generator.generate`: time step, sampling, offsets, loops, include/exclude filters and easing intensities.
    /// </summary>
    /// <param name="sampling">The command sampling, from `Generator.createSampling`.</param>
    /// <returns>The generate options</returns>
    public Model.GenerateOptions CreateGenerateOptions(Model.CommandSampling sampling) =>
        this.CreateGenerateOptions(new GenerateOptionsCreateOptions { Sampling = sampling });

    /// <summary>
    /// Create options for `Generator.generate`: time step, sampling, offsets, loops, include/exclude filters and easing intensities.
    /// </summary>
    /// <param name="sampling">The command sampling, from `Generator.createSampling`.</param>
    /// <param name="timeStep">The sample step in milliseconds for baked objects.</param>
    /// <returns>The generate options</returns>
    public Model.GenerateOptions CreateGenerateOptions(Model.CommandSampling sampling, double? timeStep) =>
        this.CreateGenerateOptions(new GenerateOptionsCreateOptions { Sampling = sampling, TimeStep = timeStep });

    /// <summary>
    /// Create options for `Generator.generate`: time step, sampling, offsets, loops, include/exclude filters and easing intensities.
    /// </summary>
    /// <param name="sampling">The command sampling, from `Generator.createSampling`.</param>
    /// <param name="timeStep">The sample step in milliseconds for baked objects.</param>
    /// <param name="options">The remaining options; the positional values above take precedence.</param>
    /// <returns>The generate options</returns>
    public Model.GenerateOptions CreateGenerateOptions(Model.CommandSampling sampling, double? timeStep, GenerateOptionsCreateOptions options)
    {
        options.Sampling = sampling;
        options.TimeStep = timeStep;
        return this.CreateGenerateOptions(options);
    }

    /// <summary>
    /// Create options for `Generator.generate`: time step, sampling, offsets, loops, include/exclude filters and easing intensities.
    /// </summary>
    /// <param name="options">`Generator.createGenerateOptions`: build generate options.</param>
    /// <returns>The generate options</returns>
    public Model.GenerateOptions CreateGenerateOptions(GenerateOptionsCreateOptions options) => api.CreateGenerateOptions(new Model.GenerateOptionsCreateRequest(adobeDiskCache: options.AdobeDiskCache, adobeDiskCacheDirectories: options.AdobeDiskCacheDirectories, adobeDiskCacheDirectory: options.AdobeDiskCacheDirectory, animationScale: options.AnimationScale, backend: options.Backend, cache: options.Cache, cacheDirectories: options.CacheDirectories, cpuCores: options.CpuCores, diskCache: options.DiskCache, easingBake: options.EasingBake, easingIntensities: options.EasingIntensities, exclude: options.Exclude, gpuAdapter: options.GpuAdapter, gpuIndex: options.GpuIndex, hardwareAcceleration: options.HardwareAcceleration, include: options.Include, loops: options.Loops, maxCpuCores: options.MaxCpuCores, maxGpuFrames: options.MaxGpuFrames, maxGpuVramMb: options.MaxGpuVramMb, maxMemoryMb: options.MaxMemoryMb, multithreaded: options.Multithreaded, occlusion: options.Occlusion, offsets: options.Offsets, projection: options.Projection, projectionDepthFade: options.ProjectionDepthFade, projectionWarp: options.ProjectionWarp, sampling: options.Sampling, spriteScale: options.SpriteScale, timeStep: options.TimeStep));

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
    public Node2dRuntime CreateNode2d() =>
        this.CreateNode2d(new Node2dCreateOptions {  });

    /// <summary>
    /// Create an empty 2D group node with an optional layer and name.
    /// </summary>
    /// <param name="layer">The target layer: an osu! layer assignment or a storyboard layer handle.</param>
    /// <returns>A new 2D group node value</returns>
    public Node2dRuntime CreateNode2d(Model.OsbLayer? layer) =>
        this.CreateNode2d(new Node2dCreateOptions { Layer = layer });

    /// <summary>
    /// Create an empty 2D group node with an optional layer and name.
    /// </summary>
    /// <param name="layer">The target layer: an osu! layer assignment or a storyboard layer handle.</param>
    /// <param name="name">A label for debugging.</param>
    /// <returns>A new 2D group node value</returns>
    public Node2dRuntime CreateNode2d(Model.OsbLayer? layer, string name) =>
        this.CreateNode2d(new Node2dCreateOptions { Layer = layer, Name = name });

    /// <summary>
    /// Create an empty 2D group node with an optional layer and name.
    /// </summary>
    /// <param name="options">Create an empty 2D group node with an optional name and layer.</param>
    /// <returns>A new 2D group node value</returns>
    public Node2dRuntime CreateNode2d(Node2dCreateOptions options) => (Node2dRuntime)CreateValueClient("Node2d", api.CreateNode2d(new Model.Node2dCreateRequest(layer: options.Layer, layerHandle: null, name: options.Name)));

    /// <summary>
    /// Create an empty 3D group node with an optional layer and name.
    /// </summary>
    /// <returns>A new 3D group node value</returns>
    public Node3dRuntime CreateNode3d() =>
        this.CreateNode3d(new Node3dCreateOptions {  });

    /// <summary>
    /// Create an empty 3D group node with an optional layer and name.
    /// </summary>
    /// <param name="layer">The target layer: an osu! layer assignment or a storyboard layer handle.</param>
    /// <returns>A new 3D group node value</returns>
    public Node3dRuntime CreateNode3d(Model.OsbLayer? layer) =>
        this.CreateNode3d(new Node3dCreateOptions { Layer = layer });

    /// <summary>
    /// Create an empty 3D group node with an optional layer and name.
    /// </summary>
    /// <param name="layer">The target layer: an osu! layer assignment or a storyboard layer handle.</param>
    /// <param name="name">A label for debugging.</param>
    /// <returns>A new 3D group node value</returns>
    public Node3dRuntime CreateNode3d(Model.OsbLayer? layer, string name) =>
        this.CreateNode3d(new Node3dCreateOptions { Layer = layer, Name = name });

    /// <summary>
    /// Create an empty 3D group node with an optional layer and name.
    /// </summary>
    /// <param name="options">A `Node3d.create` request: an empty group node.</param>
    /// <returns>A new 3D group node value</returns>
    public Node3dRuntime CreateNode3d(Node3dCreateOptions options) => (Node3dRuntime)CreateValueClient("Node3d", api.CreateNode3d(new Model.Node3dCreateRequest(layer: options.Layer, layerHandle: null, name: options.Name)));

    /// <summary>
    /// Create an empty 2D object value.
    /// </summary>
    /// <returns>Create an empty 2D object value.</returns>
    public Object2dRuntime CreateObject2d() =>
        this.CreateObject2d(new Node2dCreateOptions {  });

    /// <summary>
    /// Create an empty 2D object value.
    /// </summary>
    /// <param name="layer">The target layer: an osu! layer assignment or a storyboard layer handle.</param>
    /// <returns>Create an empty 2D object value.</returns>
    public Object2dRuntime CreateObject2d(Model.OsbLayer? layer) =>
        this.CreateObject2d(new Node2dCreateOptions { Layer = layer });

    /// <summary>
    /// Create an empty 2D object value.
    /// </summary>
    /// <param name="layer">The target layer: an osu! layer assignment or a storyboard layer handle.</param>
    /// <param name="name">A label for debugging.</param>
    /// <returns>Create an empty 2D object value.</returns>
    public Object2dRuntime CreateObject2d(Model.OsbLayer? layer, string name) =>
        this.CreateObject2d(new Node2dCreateOptions { Layer = layer, Name = name });

    /// <summary>
    /// Create an empty 2D object value.
    /// </summary>
    /// <param name="options">Create an empty 2D group node with an optional name and layer.</param>
    /// <returns>Create an empty 2D object value.</returns>
    public Object2dRuntime CreateObject2d(Node2dCreateOptions options) => (Object2dRuntime)CreateValueClient("Object2d", api.CreateObject2d(new Model.Node2dCreateRequest(layer: options.Layer, layerHandle: null, name: options.Name)));

    /// <summary>
    /// Create an empty 3D object value.
    /// </summary>
    /// <returns>Create an empty 3D object value.</returns>
    public Object3dRuntime CreateObject3d() =>
        this.CreateObject3d(new Node3dCreateOptions {  });

    /// <summary>
    /// Create an empty 3D object value.
    /// </summary>
    /// <param name="layer">The target layer: an osu! layer assignment or a storyboard layer handle.</param>
    /// <returns>Create an empty 3D object value.</returns>
    public Object3dRuntime CreateObject3d(Model.OsbLayer? layer) =>
        this.CreateObject3d(new Node3dCreateOptions { Layer = layer });

    /// <summary>
    /// Create an empty 3D object value.
    /// </summary>
    /// <param name="layer">The target layer: an osu! layer assignment or a storyboard layer handle.</param>
    /// <param name="name">A label for debugging.</param>
    /// <returns>Create an empty 3D object value.</returns>
    public Object3dRuntime CreateObject3d(Model.OsbLayer? layer, string name) =>
        this.CreateObject3d(new Node3dCreateOptions { Layer = layer, Name = name });

    /// <summary>
    /// Create an empty 3D object value.
    /// </summary>
    /// <param name="options">A `Node3d.create` request: an empty group node.</param>
    /// <returns>Create an empty 3D object value.</returns>
    public Object3dRuntime CreateObject3d(Node3dCreateOptions options) => (Object3dRuntime)CreateValueClient("Object3d", api.CreateObject3d(new Model.Node3dCreateRequest(layer: options.Layer, layerHandle: null, name: options.Name)));

    /// <summary>
    /// Create a command sampling for every generated command kind (defaults, per-kind models and start/end thresholds) to pass to `Generator.generate` or `Generator.configureSampling`.
    /// </summary>
    /// <returns>The command sampling</returns>
    public Model.CommandSampling CreateSampling() =>
        this.CreateSampling(new SamplingOptions {  });

    /// <summary>
    /// Create a command sampling for every generated command kind (defaults, per-kind models and start/end thresholds) to pass to `Generator.generate` or `Generator.configureSampling`.
    /// </summary>
    /// <param name="algorithm">The default reduction algorithm for every kind.</param>
    /// <returns>The command sampling</returns>
    public Model.CommandSampling CreateSampling(Model.SamplingAlgorithm? algorithm) =>
        this.CreateSampling(new SamplingOptions { Algorithm = algorithm });

    /// <summary>
    /// Create a command sampling for every generated command kind (defaults, per-kind models and start/end thresholds) to pass to `Generator.generate` or `Generator.configureSampling`.
    /// </summary>
    /// <param name="algorithm">The default reduction algorithm for every kind.</param>
    /// <param name="timeStep">The default sample step in milliseconds for every kind.</param>
    /// <returns>The command sampling</returns>
    public Model.CommandSampling CreateSampling(Model.SamplingAlgorithm? algorithm, double? timeStep) =>
        this.CreateSampling(new SamplingOptions { Algorithm = algorithm, TimeStep = timeStep });

    /// <summary>
    /// Create a command sampling for every generated command kind (defaults, per-kind models and start/end thresholds) to pass to `Generator.generate` or `Generator.configureSampling`.
    /// </summary>
    /// <param name="algorithm">The default reduction algorithm for every kind.</param>
    /// <param name="timeStep">The default sample step in milliseconds for every kind.</param>
    /// <param name="options">The remaining options; the positional values above take precedence.</param>
    /// <returns>The command sampling</returns>
    public Model.CommandSampling CreateSampling(Model.SamplingAlgorithm? algorithm, double? timeStep, SamplingOptions options)
    {
        options.Algorithm = algorithm;
        options.TimeStep = timeStep;
        return this.CreateSampling(options);
    }

    /// <summary>
    /// Create a command sampling for every generated command kind (defaults, per-kind models and start/end thresholds) to pass to `Generator.generate` or `Generator.configureSampling`.
    /// </summary>
    /// <param name="options">Create or configure the sampling of every generated command kind.</param>
    /// <returns>The command sampling</returns>
    public Model.CommandSampling CreateSampling(SamplingOptions options) => api.CreateSampling(new Model.SamplingRequest(algorithm: options.Algorithm, color: options.Color, decimals: options.Decimals, easingBake: options.EasingBake, endThreshold: options.EndThreshold, fade: options.Fade, move: options.Move, moveX: options.MoveX, moveY: options.MoveY, rotate: options.Rotate, sampling: options.Sampling, scale: options.Scale, scaleVec: options.ScaleVec, smoothing: options.Smoothing, startThreshold: options.StartThreshold, threshold: options.Threshold, timeStep: options.TimeStep));

    /// <summary>
    /// Create the sampling of generated `color` commands: time step, reduction algorithm, tolerance, decimals and start/end thresholds.
    /// </summary>
    /// <returns>The `color` sampling</returns>
    public Model.ColorSampling CreateSamplingColor() =>
        this.CreateSamplingColor(new SamplingColorOptions {  });

    /// <summary>
    /// Create the sampling of generated `color` commands: time step, reduction algorithm, tolerance, decimals and start/end thresholds.
    /// </summary>
    /// <param name="algorithm">The reduction algorithm.</param>
    /// <returns>The `color` sampling</returns>
    public Model.ColorSampling CreateSamplingColor(Model.SamplingAlgorithm? algorithm) =>
        this.CreateSamplingColor(new SamplingColorOptions { Algorithm = algorithm });

    /// <summary>
    /// Create the sampling of generated `color` commands: time step, reduction algorithm, tolerance, decimals and start/end thresholds.
    /// </summary>
    /// <param name="algorithm">The reduction algorithm.</param>
    /// <param name="tolerance">The largest error a reduced command may have, in this kind's units.</param>
    /// <returns>The `color` sampling</returns>
    public Model.ColorSampling CreateSamplingColor(Model.SamplingAlgorithm? algorithm, double? tolerance) =>
        this.CreateSamplingColor(new SamplingColorOptions { Algorithm = algorithm, Tolerance = tolerance });

    /// <summary>
    /// Create the sampling of generated `color` commands: time step, reduction algorithm, tolerance, decimals and start/end thresholds.
    /// </summary>
    /// <param name="algorithm">The reduction algorithm.</param>
    /// <param name="tolerance">The largest error a reduced command may have, in this kind's units.</param>
    /// <param name="timeStep">The sample step in milliseconds.</param>
    /// <returns>The `color` sampling</returns>
    public Model.ColorSampling CreateSamplingColor(Model.SamplingAlgorithm? algorithm, double? tolerance, double? timeStep) =>
        this.CreateSamplingColor(new SamplingColorOptions { Algorithm = algorithm, Tolerance = tolerance, TimeStep = timeStep });

    /// <summary>
    /// Create the sampling of generated `color` commands: time step, reduction algorithm, tolerance, decimals and start/end thresholds.
    /// </summary>
    /// <param name="algorithm">The reduction algorithm.</param>
    /// <param name="tolerance">The largest error a reduced command may have, in this kind's units.</param>
    /// <param name="timeStep">The sample step in milliseconds.</param>
    /// <param name="options">The remaining options; the positional values above take precedence.</param>
    /// <returns>The `color` sampling</returns>
    public Model.ColorSampling CreateSamplingColor(Model.SamplingAlgorithm? algorithm, double? tolerance, double? timeStep, SamplingColorOptions options)
    {
        options.Algorithm = algorithm;
        options.Tolerance = tolerance;
        options.TimeStep = timeStep;
        return this.CreateSamplingColor(options);
    }

    /// <summary>
    /// Create the sampling of generated `color` commands: time step, reduction algorithm, tolerance, decimals and start/end thresholds.
    /// </summary>
    /// <param name="options">Create or configure the sampling of generated `color` commands.</param>
    /// <returns>The `color` sampling</returns>
    public Model.ColorSampling CreateSamplingColor(SamplingColorOptions options) => api.CreateSamplingColor(new Model.SamplingColorRequest(algorithm: options.Algorithm, decimals: options.Decimals, easingBake: options.EasingBake, endThreshold: options.EndThreshold, sampling: options.Sampling, smoothing: options.Smoothing, startThreshold: options.StartThreshold, threshold: options.Threshold, timeStep: options.TimeStep, tolerance: options.Tolerance));

    /// <summary>
    /// Create the sampling of generated `fade` commands: time step, reduction algorithm, tolerance, decimals and start/end thresholds.
    /// </summary>
    /// <returns>The `fade` sampling</returns>
    public Model.FadeSampling CreateSamplingFade() =>
        this.CreateSamplingFade(new SamplingFadeOptions {  });

    /// <summary>
    /// Create the sampling of generated `fade` commands: time step, reduction algorithm, tolerance, decimals and start/end thresholds.
    /// </summary>
    /// <param name="algorithm">The reduction algorithm.</param>
    /// <returns>The `fade` sampling</returns>
    public Model.FadeSampling CreateSamplingFade(Model.SamplingAlgorithm? algorithm) =>
        this.CreateSamplingFade(new SamplingFadeOptions { Algorithm = algorithm });

    /// <summary>
    /// Create the sampling of generated `fade` commands: time step, reduction algorithm, tolerance, decimals and start/end thresholds.
    /// </summary>
    /// <param name="algorithm">The reduction algorithm.</param>
    /// <param name="tolerance">The largest error a reduced command may have, in this kind's units.</param>
    /// <returns>The `fade` sampling</returns>
    public Model.FadeSampling CreateSamplingFade(Model.SamplingAlgorithm? algorithm, double? tolerance) =>
        this.CreateSamplingFade(new SamplingFadeOptions { Algorithm = algorithm, Tolerance = tolerance });

    /// <summary>
    /// Create the sampling of generated `fade` commands: time step, reduction algorithm, tolerance, decimals and start/end thresholds.
    /// </summary>
    /// <param name="algorithm">The reduction algorithm.</param>
    /// <param name="tolerance">The largest error a reduced command may have, in this kind's units.</param>
    /// <param name="timeStep">The sample step in milliseconds.</param>
    /// <returns>The `fade` sampling</returns>
    public Model.FadeSampling CreateSamplingFade(Model.SamplingAlgorithm? algorithm, double? tolerance, double? timeStep) =>
        this.CreateSamplingFade(new SamplingFadeOptions { Algorithm = algorithm, Tolerance = tolerance, TimeStep = timeStep });

    /// <summary>
    /// Create the sampling of generated `fade` commands: time step, reduction algorithm, tolerance, decimals and start/end thresholds.
    /// </summary>
    /// <param name="algorithm">The reduction algorithm.</param>
    /// <param name="tolerance">The largest error a reduced command may have, in this kind's units.</param>
    /// <param name="timeStep">The sample step in milliseconds.</param>
    /// <param name="options">The remaining options; the positional values above take precedence.</param>
    /// <returns>The `fade` sampling</returns>
    public Model.FadeSampling CreateSamplingFade(Model.SamplingAlgorithm? algorithm, double? tolerance, double? timeStep, SamplingFadeOptions options)
    {
        options.Algorithm = algorithm;
        options.Tolerance = tolerance;
        options.TimeStep = timeStep;
        return this.CreateSamplingFade(options);
    }

    /// <summary>
    /// Create the sampling of generated `fade` commands: time step, reduction algorithm, tolerance, decimals and start/end thresholds.
    /// </summary>
    /// <param name="options">Create or configure the sampling of generated `fade` commands.</param>
    /// <returns>The `fade` sampling</returns>
    public Model.FadeSampling CreateSamplingFade(SamplingFadeOptions options) => api.CreateSamplingFade(new Model.SamplingFadeRequest(algorithm: options.Algorithm, decimals: options.Decimals, easingBake: options.EasingBake, endThreshold: options.EndThreshold, sampling: options.Sampling, smoothing: options.Smoothing, startThreshold: options.StartThreshold, threshold: options.Threshold, timeStep: options.TimeStep, tolerance: options.Tolerance));

    /// <summary>
    /// Create the sampling of generated `move` commands: time step, reduction algorithm, tolerance, decimals and start/end thresholds.
    /// </summary>
    /// <returns>The `move` sampling</returns>
    public Model.MoveSampling CreateSamplingMove() =>
        this.CreateSamplingMove(new SamplingMoveOptions {  });

    /// <summary>
    /// Create the sampling of generated `move` commands: time step, reduction algorithm, tolerance, decimals and start/end thresholds.
    /// </summary>
    /// <param name="algorithm">The reduction algorithm.</param>
    /// <returns>The `move` sampling</returns>
    public Model.MoveSampling CreateSamplingMove(Model.SamplingAlgorithm? algorithm) =>
        this.CreateSamplingMove(new SamplingMoveOptions { Algorithm = algorithm });

    /// <summary>
    /// Create the sampling of generated `move` commands: time step, reduction algorithm, tolerance, decimals and start/end thresholds.
    /// </summary>
    /// <param name="algorithm">The reduction algorithm.</param>
    /// <param name="tolerance">The largest error a reduced command may have, in this kind's units.</param>
    /// <returns>The `move` sampling</returns>
    public Model.MoveSampling CreateSamplingMove(Model.SamplingAlgorithm? algorithm, double? tolerance) =>
        this.CreateSamplingMove(new SamplingMoveOptions { Algorithm = algorithm, Tolerance = tolerance });

    /// <summary>
    /// Create the sampling of generated `move` commands: time step, reduction algorithm, tolerance, decimals and start/end thresholds.
    /// </summary>
    /// <param name="algorithm">The reduction algorithm.</param>
    /// <param name="tolerance">The largest error a reduced command may have, in this kind's units.</param>
    /// <param name="timeStep">The sample step in milliseconds.</param>
    /// <returns>The `move` sampling</returns>
    public Model.MoveSampling CreateSamplingMove(Model.SamplingAlgorithm? algorithm, double? tolerance, double? timeStep) =>
        this.CreateSamplingMove(new SamplingMoveOptions { Algorithm = algorithm, Tolerance = tolerance, TimeStep = timeStep });

    /// <summary>
    /// Create the sampling of generated `move` commands: time step, reduction algorithm, tolerance, decimals and start/end thresholds.
    /// </summary>
    /// <param name="algorithm">The reduction algorithm.</param>
    /// <param name="tolerance">The largest error a reduced command may have, in this kind's units.</param>
    /// <param name="timeStep">The sample step in milliseconds.</param>
    /// <param name="options">The remaining options; the positional values above take precedence.</param>
    /// <returns>The `move` sampling</returns>
    public Model.MoveSampling CreateSamplingMove(Model.SamplingAlgorithm? algorithm, double? tolerance, double? timeStep, SamplingMoveOptions options)
    {
        options.Algorithm = algorithm;
        options.Tolerance = tolerance;
        options.TimeStep = timeStep;
        return this.CreateSamplingMove(options);
    }

    /// <summary>
    /// Create the sampling of generated `move` commands: time step, reduction algorithm, tolerance, decimals and start/end thresholds.
    /// </summary>
    /// <param name="options">Create or configure the sampling of generated `move` commands.</param>
    /// <returns>The `move` sampling</returns>
    public Model.MoveSampling CreateSamplingMove(SamplingMoveOptions options) => api.CreateSamplingMove(new Model.SamplingMoveRequest(algorithm: options.Algorithm, decimals: options.Decimals, easingBake: options.EasingBake, endThreshold: options.EndThreshold, sampling: options.Sampling, smoothing: options.Smoothing, startThreshold: options.StartThreshold, threshold: options.Threshold, timeStep: options.TimeStep, tolerance: options.Tolerance));

    /// <summary>
    /// Create the sampling of generated `moveX` commands: time step, reduction algorithm, tolerance, decimals and start/end thresholds.
    /// </summary>
    /// <returns>The `moveX` sampling</returns>
    public Model.MoveXSampling CreateSamplingMoveX() =>
        this.CreateSamplingMoveX(new SamplingMoveXOptions {  });

    /// <summary>
    /// Create the sampling of generated `moveX` commands: time step, reduction algorithm, tolerance, decimals and start/end thresholds.
    /// </summary>
    /// <param name="algorithm">The reduction algorithm.</param>
    /// <returns>The `moveX` sampling</returns>
    public Model.MoveXSampling CreateSamplingMoveX(Model.SamplingAlgorithm? algorithm) =>
        this.CreateSamplingMoveX(new SamplingMoveXOptions { Algorithm = algorithm });

    /// <summary>
    /// Create the sampling of generated `moveX` commands: time step, reduction algorithm, tolerance, decimals and start/end thresholds.
    /// </summary>
    /// <param name="algorithm">The reduction algorithm.</param>
    /// <param name="tolerance">The largest error a reduced command may have, in this kind's units.</param>
    /// <returns>The `moveX` sampling</returns>
    public Model.MoveXSampling CreateSamplingMoveX(Model.SamplingAlgorithm? algorithm, double? tolerance) =>
        this.CreateSamplingMoveX(new SamplingMoveXOptions { Algorithm = algorithm, Tolerance = tolerance });

    /// <summary>
    /// Create the sampling of generated `moveX` commands: time step, reduction algorithm, tolerance, decimals and start/end thresholds.
    /// </summary>
    /// <param name="algorithm">The reduction algorithm.</param>
    /// <param name="tolerance">The largest error a reduced command may have, in this kind's units.</param>
    /// <param name="timeStep">The sample step in milliseconds.</param>
    /// <returns>The `moveX` sampling</returns>
    public Model.MoveXSampling CreateSamplingMoveX(Model.SamplingAlgorithm? algorithm, double? tolerance, double? timeStep) =>
        this.CreateSamplingMoveX(new SamplingMoveXOptions { Algorithm = algorithm, Tolerance = tolerance, TimeStep = timeStep });

    /// <summary>
    /// Create the sampling of generated `moveX` commands: time step, reduction algorithm, tolerance, decimals and start/end thresholds.
    /// </summary>
    /// <param name="algorithm">The reduction algorithm.</param>
    /// <param name="tolerance">The largest error a reduced command may have, in this kind's units.</param>
    /// <param name="timeStep">The sample step in milliseconds.</param>
    /// <param name="options">The remaining options; the positional values above take precedence.</param>
    /// <returns>The `moveX` sampling</returns>
    public Model.MoveXSampling CreateSamplingMoveX(Model.SamplingAlgorithm? algorithm, double? tolerance, double? timeStep, SamplingMoveXOptions options)
    {
        options.Algorithm = algorithm;
        options.Tolerance = tolerance;
        options.TimeStep = timeStep;
        return this.CreateSamplingMoveX(options);
    }

    /// <summary>
    /// Create the sampling of generated `moveX` commands: time step, reduction algorithm, tolerance, decimals and start/end thresholds.
    /// </summary>
    /// <param name="options">Create or configure the sampling of generated `moveX` commands.</param>
    /// <returns>The `moveX` sampling</returns>
    public Model.MoveXSampling CreateSamplingMoveX(SamplingMoveXOptions options) => api.CreateSamplingMoveX(new Model.SamplingMoveXRequest(algorithm: options.Algorithm, decimals: options.Decimals, easingBake: options.EasingBake, endThreshold: options.EndThreshold, sampling: options.Sampling, smoothing: options.Smoothing, startThreshold: options.StartThreshold, threshold: options.Threshold, timeStep: options.TimeStep, tolerance: options.Tolerance));

    /// <summary>
    /// Create the sampling of generated `moveY` commands: time step, reduction algorithm, tolerance, decimals and start/end thresholds.
    /// </summary>
    /// <returns>The `moveY` sampling</returns>
    public Model.MoveYSampling CreateSamplingMoveY() =>
        this.CreateSamplingMoveY(new SamplingMoveYOptions {  });

    /// <summary>
    /// Create the sampling of generated `moveY` commands: time step, reduction algorithm, tolerance, decimals and start/end thresholds.
    /// </summary>
    /// <param name="algorithm">The reduction algorithm.</param>
    /// <returns>The `moveY` sampling</returns>
    public Model.MoveYSampling CreateSamplingMoveY(Model.SamplingAlgorithm? algorithm) =>
        this.CreateSamplingMoveY(new SamplingMoveYOptions { Algorithm = algorithm });

    /// <summary>
    /// Create the sampling of generated `moveY` commands: time step, reduction algorithm, tolerance, decimals and start/end thresholds.
    /// </summary>
    /// <param name="algorithm">The reduction algorithm.</param>
    /// <param name="tolerance">The largest error a reduced command may have, in this kind's units.</param>
    /// <returns>The `moveY` sampling</returns>
    public Model.MoveYSampling CreateSamplingMoveY(Model.SamplingAlgorithm? algorithm, double? tolerance) =>
        this.CreateSamplingMoveY(new SamplingMoveYOptions { Algorithm = algorithm, Tolerance = tolerance });

    /// <summary>
    /// Create the sampling of generated `moveY` commands: time step, reduction algorithm, tolerance, decimals and start/end thresholds.
    /// </summary>
    /// <param name="algorithm">The reduction algorithm.</param>
    /// <param name="tolerance">The largest error a reduced command may have, in this kind's units.</param>
    /// <param name="timeStep">The sample step in milliseconds.</param>
    /// <returns>The `moveY` sampling</returns>
    public Model.MoveYSampling CreateSamplingMoveY(Model.SamplingAlgorithm? algorithm, double? tolerance, double? timeStep) =>
        this.CreateSamplingMoveY(new SamplingMoveYOptions { Algorithm = algorithm, Tolerance = tolerance, TimeStep = timeStep });

    /// <summary>
    /// Create the sampling of generated `moveY` commands: time step, reduction algorithm, tolerance, decimals and start/end thresholds.
    /// </summary>
    /// <param name="algorithm">The reduction algorithm.</param>
    /// <param name="tolerance">The largest error a reduced command may have, in this kind's units.</param>
    /// <param name="timeStep">The sample step in milliseconds.</param>
    /// <param name="options">The remaining options; the positional values above take precedence.</param>
    /// <returns>The `moveY` sampling</returns>
    public Model.MoveYSampling CreateSamplingMoveY(Model.SamplingAlgorithm? algorithm, double? tolerance, double? timeStep, SamplingMoveYOptions options)
    {
        options.Algorithm = algorithm;
        options.Tolerance = tolerance;
        options.TimeStep = timeStep;
        return this.CreateSamplingMoveY(options);
    }

    /// <summary>
    /// Create the sampling of generated `moveY` commands: time step, reduction algorithm, tolerance, decimals and start/end thresholds.
    /// </summary>
    /// <param name="options">Create or configure the sampling of generated `moveY` commands.</param>
    /// <returns>The `moveY` sampling</returns>
    public Model.MoveYSampling CreateSamplingMoveY(SamplingMoveYOptions options) => api.CreateSamplingMoveY(new Model.SamplingMoveYRequest(algorithm: options.Algorithm, decimals: options.Decimals, easingBake: options.EasingBake, endThreshold: options.EndThreshold, sampling: options.Sampling, smoothing: options.Smoothing, startThreshold: options.StartThreshold, threshold: options.Threshold, timeStep: options.TimeStep, tolerance: options.Tolerance));

    /// <summary>
    /// Create the sampling of generated `rotate` commands: time step, reduction algorithm, tolerance, decimals and start/end thresholds.
    /// </summary>
    /// <returns>The `rotate` sampling</returns>
    public Model.RotateSampling CreateSamplingRotate() =>
        this.CreateSamplingRotate(new SamplingRotateOptions {  });

    /// <summary>
    /// Create the sampling of generated `rotate` commands: time step, reduction algorithm, tolerance, decimals and start/end thresholds.
    /// </summary>
    /// <param name="algorithm">The reduction algorithm.</param>
    /// <returns>The `rotate` sampling</returns>
    public Model.RotateSampling CreateSamplingRotate(Model.SamplingAlgorithm? algorithm) =>
        this.CreateSamplingRotate(new SamplingRotateOptions { Algorithm = algorithm });

    /// <summary>
    /// Create the sampling of generated `rotate` commands: time step, reduction algorithm, tolerance, decimals and start/end thresholds.
    /// </summary>
    /// <param name="algorithm">The reduction algorithm.</param>
    /// <param name="tolerance">The largest error a reduced command may have, in this kind's units.</param>
    /// <returns>The `rotate` sampling</returns>
    public Model.RotateSampling CreateSamplingRotate(Model.SamplingAlgorithm? algorithm, double? tolerance) =>
        this.CreateSamplingRotate(new SamplingRotateOptions { Algorithm = algorithm, Tolerance = tolerance });

    /// <summary>
    /// Create the sampling of generated `rotate` commands: time step, reduction algorithm, tolerance, decimals and start/end thresholds.
    /// </summary>
    /// <param name="algorithm">The reduction algorithm.</param>
    /// <param name="tolerance">The largest error a reduced command may have, in this kind's units.</param>
    /// <param name="timeStep">The sample step in milliseconds.</param>
    /// <returns>The `rotate` sampling</returns>
    public Model.RotateSampling CreateSamplingRotate(Model.SamplingAlgorithm? algorithm, double? tolerance, double? timeStep) =>
        this.CreateSamplingRotate(new SamplingRotateOptions { Algorithm = algorithm, Tolerance = tolerance, TimeStep = timeStep });

    /// <summary>
    /// Create the sampling of generated `rotate` commands: time step, reduction algorithm, tolerance, decimals and start/end thresholds.
    /// </summary>
    /// <param name="algorithm">The reduction algorithm.</param>
    /// <param name="tolerance">The largest error a reduced command may have, in this kind's units.</param>
    /// <param name="timeStep">The sample step in milliseconds.</param>
    /// <param name="options">The remaining options; the positional values above take precedence.</param>
    /// <returns>The `rotate` sampling</returns>
    public Model.RotateSampling CreateSamplingRotate(Model.SamplingAlgorithm? algorithm, double? tolerance, double? timeStep, SamplingRotateOptions options)
    {
        options.Algorithm = algorithm;
        options.Tolerance = tolerance;
        options.TimeStep = timeStep;
        return this.CreateSamplingRotate(options);
    }

    /// <summary>
    /// Create the sampling of generated `rotate` commands: time step, reduction algorithm, tolerance, decimals and start/end thresholds.
    /// </summary>
    /// <param name="options">Create or configure the sampling of generated `rotate` commands.</param>
    /// <returns>The `rotate` sampling</returns>
    public Model.RotateSampling CreateSamplingRotate(SamplingRotateOptions options) => api.CreateSamplingRotate(new Model.SamplingRotateRequest(algorithm: options.Algorithm, decimals: options.Decimals, easingBake: options.EasingBake, endThreshold: options.EndThreshold, sampling: options.Sampling, smoothing: options.Smoothing, startThreshold: options.StartThreshold, threshold: options.Threshold, timeStep: options.TimeStep, tolerance: options.Tolerance));

    /// <summary>
    /// Create the sampling of generated `scale` commands: time step, reduction algorithm, tolerance, decimals and start/end thresholds.
    /// </summary>
    /// <returns>The `scale` sampling</returns>
    public Model.ScaleSampling CreateSamplingScale() =>
        this.CreateSamplingScale(new SamplingScaleOptions {  });

    /// <summary>
    /// Create the sampling of generated `scale` commands: time step, reduction algorithm, tolerance, decimals and start/end thresholds.
    /// </summary>
    /// <param name="algorithm">The reduction algorithm.</param>
    /// <returns>The `scale` sampling</returns>
    public Model.ScaleSampling CreateSamplingScale(Model.SamplingAlgorithm? algorithm) =>
        this.CreateSamplingScale(new SamplingScaleOptions { Algorithm = algorithm });

    /// <summary>
    /// Create the sampling of generated `scale` commands: time step, reduction algorithm, tolerance, decimals and start/end thresholds.
    /// </summary>
    /// <param name="algorithm">The reduction algorithm.</param>
    /// <param name="tolerance">The largest error a reduced command may have, in this kind's units.</param>
    /// <returns>The `scale` sampling</returns>
    public Model.ScaleSampling CreateSamplingScale(Model.SamplingAlgorithm? algorithm, double? tolerance) =>
        this.CreateSamplingScale(new SamplingScaleOptions { Algorithm = algorithm, Tolerance = tolerance });

    /// <summary>
    /// Create the sampling of generated `scale` commands: time step, reduction algorithm, tolerance, decimals and start/end thresholds.
    /// </summary>
    /// <param name="algorithm">The reduction algorithm.</param>
    /// <param name="tolerance">The largest error a reduced command may have, in this kind's units.</param>
    /// <param name="timeStep">The sample step in milliseconds.</param>
    /// <returns>The `scale` sampling</returns>
    public Model.ScaleSampling CreateSamplingScale(Model.SamplingAlgorithm? algorithm, double? tolerance, double? timeStep) =>
        this.CreateSamplingScale(new SamplingScaleOptions { Algorithm = algorithm, Tolerance = tolerance, TimeStep = timeStep });

    /// <summary>
    /// Create the sampling of generated `scale` commands: time step, reduction algorithm, tolerance, decimals and start/end thresholds.
    /// </summary>
    /// <param name="algorithm">The reduction algorithm.</param>
    /// <param name="tolerance">The largest error a reduced command may have, in this kind's units.</param>
    /// <param name="timeStep">The sample step in milliseconds.</param>
    /// <param name="options">The remaining options; the positional values above take precedence.</param>
    /// <returns>The `scale` sampling</returns>
    public Model.ScaleSampling CreateSamplingScale(Model.SamplingAlgorithm? algorithm, double? tolerance, double? timeStep, SamplingScaleOptions options)
    {
        options.Algorithm = algorithm;
        options.Tolerance = tolerance;
        options.TimeStep = timeStep;
        return this.CreateSamplingScale(options);
    }

    /// <summary>
    /// Create the sampling of generated `scale` commands: time step, reduction algorithm, tolerance, decimals and start/end thresholds.
    /// </summary>
    /// <param name="options">Create or configure the sampling of generated `scale` commands.</param>
    /// <returns>The `scale` sampling</returns>
    public Model.ScaleSampling CreateSamplingScale(SamplingScaleOptions options) => api.CreateSamplingScale(new Model.SamplingScaleRequest(algorithm: options.Algorithm, decimals: options.Decimals, easingBake: options.EasingBake, endThreshold: options.EndThreshold, sampling: options.Sampling, smoothing: options.Smoothing, startThreshold: options.StartThreshold, threshold: options.Threshold, timeStep: options.TimeStep, tolerance: options.Tolerance));

    /// <summary>
    /// Create the sampling of generated `scaleVec` commands: time step, reduction algorithm, tolerance, decimals and start/end thresholds.
    /// </summary>
    /// <returns>The `scaleVec` sampling</returns>
    public Model.ScaleVecSampling CreateSamplingScaleVec() =>
        this.CreateSamplingScaleVec(new SamplingScaleVecOptions {  });

    /// <summary>
    /// Create the sampling of generated `scaleVec` commands: time step, reduction algorithm, tolerance, decimals and start/end thresholds.
    /// </summary>
    /// <param name="algorithm">The reduction algorithm.</param>
    /// <returns>The `scaleVec` sampling</returns>
    public Model.ScaleVecSampling CreateSamplingScaleVec(Model.SamplingAlgorithm? algorithm) =>
        this.CreateSamplingScaleVec(new SamplingScaleVecOptions { Algorithm = algorithm });

    /// <summary>
    /// Create the sampling of generated `scaleVec` commands: time step, reduction algorithm, tolerance, decimals and start/end thresholds.
    /// </summary>
    /// <param name="algorithm">The reduction algorithm.</param>
    /// <param name="tolerance">The largest error a reduced command may have, in this kind's units.</param>
    /// <returns>The `scaleVec` sampling</returns>
    public Model.ScaleVecSampling CreateSamplingScaleVec(Model.SamplingAlgorithm? algorithm, double? tolerance) =>
        this.CreateSamplingScaleVec(new SamplingScaleVecOptions { Algorithm = algorithm, Tolerance = tolerance });

    /// <summary>
    /// Create the sampling of generated `scaleVec` commands: time step, reduction algorithm, tolerance, decimals and start/end thresholds.
    /// </summary>
    /// <param name="algorithm">The reduction algorithm.</param>
    /// <param name="tolerance">The largest error a reduced command may have, in this kind's units.</param>
    /// <param name="timeStep">The sample step in milliseconds.</param>
    /// <returns>The `scaleVec` sampling</returns>
    public Model.ScaleVecSampling CreateSamplingScaleVec(Model.SamplingAlgorithm? algorithm, double? tolerance, double? timeStep) =>
        this.CreateSamplingScaleVec(new SamplingScaleVecOptions { Algorithm = algorithm, Tolerance = tolerance, TimeStep = timeStep });

    /// <summary>
    /// Create the sampling of generated `scaleVec` commands: time step, reduction algorithm, tolerance, decimals and start/end thresholds.
    /// </summary>
    /// <param name="algorithm">The reduction algorithm.</param>
    /// <param name="tolerance">The largest error a reduced command may have, in this kind's units.</param>
    /// <param name="timeStep">The sample step in milliseconds.</param>
    /// <param name="options">The remaining options; the positional values above take precedence.</param>
    /// <returns>The `scaleVec` sampling</returns>
    public Model.ScaleVecSampling CreateSamplingScaleVec(Model.SamplingAlgorithm? algorithm, double? tolerance, double? timeStep, SamplingScaleVecOptions options)
    {
        options.Algorithm = algorithm;
        options.Tolerance = tolerance;
        options.TimeStep = timeStep;
        return this.CreateSamplingScaleVec(options);
    }

    /// <summary>
    /// Create the sampling of generated `scaleVec` commands: time step, reduction algorithm, tolerance, decimals and start/end thresholds.
    /// </summary>
    /// <param name="options">Create or configure the sampling of generated `scaleVec` commands.</param>
    /// <returns>The `scaleVec` sampling</returns>
    public Model.ScaleVecSampling CreateSamplingScaleVec(SamplingScaleVecOptions options) => api.CreateSamplingScaleVec(new Model.SamplingScaleVecRequest(algorithm: options.Algorithm, decimals: options.Decimals, easingBake: options.EasingBake, endThreshold: options.EndThreshold, sampling: options.Sampling, smoothing: options.Smoothing, startThreshold: options.StartThreshold, threshold: options.Threshold, timeStep: options.TimeStep, tolerance: options.Tolerance));

    /// <summary>
    /// Create an empty 2D scene value for building a baked storyboard.
    /// </summary>
    /// <returns>A new empty 2D scene value</returns>
    public Scene2dRuntime CreateScene2d() =>
        this.CreateScene2d(new SceneCreateOptions {  });

    /// <summary>
    /// Create an empty 2D scene value for building a baked storyboard.
    /// </summary>
    /// <param name="index">An optional scene selection index.</param>
    /// <returns>A new empty 2D scene value</returns>
    public Scene2dRuntime CreateScene2d(int? index) =>
        this.CreateScene2d(new SceneCreateOptions { Index = index });

    /// <summary>
    /// Create an empty 2D scene value for building a baked storyboard.
    /// </summary>
    /// <param name="index">An optional scene selection index.</param>
    /// <param name="options">The remaining options; the positional values above take precedence.</param>
    /// <returns>A new empty 2D scene value</returns>
    public Scene2dRuntime CreateScene2d(int? index, SceneCreateOptions options)
    {
        options.Index = index;
        return this.CreateScene2d(options);
    }

    /// <summary>
    /// Create an empty 2D scene value for building a baked storyboard.
    /// </summary>
    /// <param name="options">A `Generator.createScene2d` / `createScene3d` request: optional scene metadata.</param>
    /// <returns>A new empty 2D scene value</returns>
    public Scene2dRuntime CreateScene2d(SceneCreateOptions options) => (Scene2dRuntime)CreateValueClient("Scene2d", api.CreateScene2d(new Model.SceneCreateRequest(index: options.Index, name: options.Name)));

    /// <summary>
    /// Create an empty 3D scene value for building a baked storyboard.
    /// </summary>
    /// <returns>A new empty 3D scene value</returns>
    public Scene3dRuntime CreateScene3d() =>
        this.CreateScene3d(new SceneCreateOptions {  });

    /// <summary>
    /// Create an empty 3D scene value for building a baked storyboard.
    /// </summary>
    /// <param name="index">An optional scene selection index.</param>
    /// <returns>A new empty 3D scene value</returns>
    public Scene3dRuntime CreateScene3d(int? index) =>
        this.CreateScene3d(new SceneCreateOptions { Index = index });

    /// <summary>
    /// Create an empty 3D scene value for building a baked storyboard.
    /// </summary>
    /// <param name="index">An optional scene selection index.</param>
    /// <param name="options">The remaining options; the positional values above take precedence.</param>
    /// <returns>A new empty 3D scene value</returns>
    public Scene3dRuntime CreateScene3d(int? index, SceneCreateOptions options)
    {
        options.Index = index;
        return this.CreateScene3d(options);
    }

    /// <summary>
    /// Create an empty 3D scene value for building a baked storyboard.
    /// </summary>
    /// <param name="options">A `Generator.createScene2d` / `createScene3d` request: optional scene metadata.</param>
    /// <returns>A new empty 3D scene value</returns>
    public Scene3dRuntime CreateScene3d(SceneCreateOptions options) => (Scene3dRuntime)CreateValueClient("Scene3d", api.CreateScene3d(new Model.SceneCreateRequest(index: options.Index, name: options.Name)));

    /// <summary>
    /// Create a timeline context and append it to the runtime's world when one exists.
    /// </summary>
    /// <returns>The new timeline context</returns>
    public Model.TimelineContext CreateTimeline() =>
        this.CreateTimeline(new GeneratorTimelineCreateOptions {  });

    /// <summary>
    /// Create a timeline context and append it to the runtime's world when one exists.
    /// </summary>
    /// <param name="index">The timeline's selection index.</param>
    /// <returns>The new timeline context</returns>
    public Model.TimelineContext CreateTimeline(int? index) =>
        this.CreateTimeline(new GeneratorTimelineCreateOptions { Index = index });

    /// <summary>
    /// Create a timeline context and append it to the runtime's world when one exists.
    /// </summary>
    /// <param name="index">The timeline's selection index.</param>
    /// <param name="options">The remaining options; the positional values above take precedence.</param>
    /// <returns>The new timeline context</returns>
    public Model.TimelineContext CreateTimeline(int? index, GeneratorTimelineCreateOptions options)
    {
        options.Index = index;
        return this.CreateTimeline(options);
    }

    /// <summary>
    /// Create a timeline context and append it to the runtime's world when one exists.
    /// </summary>
    /// <param name="options">Wire request for `Generator.createTimeline` with its payload fields.</param>
    /// <returns>The new timeline context</returns>
    public Model.TimelineContext CreateTimeline(GeneratorTimelineCreateOptions options) => api.CreateTimeline(new Model.GeneratorTimelineCreateRequest(index: options.Index, name: options.Name));

    /// <summary>
    /// Create the runtime's single world (fails in a live runtime when a world already exists) with its initial world space and no initial scene. Use `createWorld2d` or `createWorld3d` for a world with an initial 2D or 3D scene.
    /// </summary>
    /// <returns>The created world value</returns>
    public WorldRuntime CreateWorld() =>
        this.CreateWorld(new WorldCreateOptions {  });

    /// <summary>
    /// Create the runtime's single world (fails in a live runtime when a world already exists) with its initial world space and no initial scene. Use `createWorld2d` or `createWorld3d` for a world with an initial 2D or 3D scene.
    /// </summary>
    /// <param name="children">Top-level nodes hosted by the world; they inherit the world node transform.</param>
    /// <returns>The created world value</returns>
    public WorldRuntime CreateWorld(List<Model.Node3d> children) =>
        this.CreateWorld(new WorldCreateOptions { Children = children });

    /// <summary>
    /// Create the runtime's single world (fails in a live runtime when a world already exists) with its initial world space and no initial scene. Use `createWorld2d` or `createWorld3d` for a world with an initial 2D or 3D scene.
    /// </summary>
    /// <param name="children">Top-level nodes hosted by the world; they inherit the world node transform.</param>
    /// <param name="options">The remaining options; the positional values above take precedence.</param>
    /// <returns>The created world value</returns>
    public WorldRuntime CreateWorld(List<Model.Node3d> children, WorldCreateOptions options)
    {
        options.Children = children;
        return this.CreateWorld(options);
    }

    /// <summary>
    /// Create the runtime's single world (fails in a live runtime when a world already exists) with its initial world space and no initial scene. Use `createWorld2d` or `createWorld3d` for a world with an initial 2D or 3D scene.
    /// </summary>
    /// <param name="options">Wire request for `World.create` / `Generator.createWorld` with its payload fields.</param>
    /// <returns>The created world value</returns>
    public WorldRuntime CreateWorld(WorldCreateOptions options) => (WorldRuntime)CreateValueClient("World", api.CreateWorld(new Model.WorldCreateRequest(children: options.Children, color: options.Color, name: options.Name, opacity: options.Opacity, orientation: options.Orientation, pivot: options.Pivot, position: options.Position, rotation: options.Rotation, rotationX: options.RotationX, rotationY: options.RotationY, rotationZ: options.RotationZ, scale: options.Scale, space: options.Space, timeline: options.Timeline, zDepth: options.ZDepth)));

    /// <summary>
    /// Create the runtime's single world (fails when a world already exists) with an initial empty 2D scene.
    /// </summary>
    /// <returns>Create the runtime's single world (fails when a world already exists) with an initial empty 2D scene.</returns>
    public World2dRuntime CreateWorld2d() =>
        this.CreateWorld2d(new WorldCreateOptions {  });

    /// <summary>
    /// Create the runtime's single world (fails when a world already exists) with an initial empty 2D scene.
    /// </summary>
    /// <param name="children">Top-level nodes hosted by the world; they inherit the world node transform.</param>
    /// <returns>Create the runtime's single world (fails when a world already exists) with an initial empty 2D scene.</returns>
    public World2dRuntime CreateWorld2d(List<Model.Node3d> children) =>
        this.CreateWorld2d(new WorldCreateOptions { Children = children });

    /// <summary>
    /// Create the runtime's single world (fails when a world already exists) with an initial empty 2D scene.
    /// </summary>
    /// <param name="children">Top-level nodes hosted by the world; they inherit the world node transform.</param>
    /// <param name="options">The remaining options; the positional values above take precedence.</param>
    /// <returns>Create the runtime's single world (fails when a world already exists) with an initial empty 2D scene.</returns>
    public World2dRuntime CreateWorld2d(List<Model.Node3d> children, WorldCreateOptions options)
    {
        options.Children = children;
        return this.CreateWorld2d(options);
    }

    /// <summary>
    /// Create the runtime's single world (fails when a world already exists) with an initial empty 2D scene.
    /// </summary>
    /// <param name="options">Wire request for `World.create` / `Generator.createWorld` with its payload fields.</param>
    /// <returns>Create the runtime's single world (fails when a world already exists) with an initial empty 2D scene.</returns>
    public World2dRuntime CreateWorld2d(WorldCreateOptions options) => (World2dRuntime)CreateValueClient("World2d", api.CreateWorld2d(new Model.WorldCreateRequest(children: options.Children, color: options.Color, name: options.Name, opacity: options.Opacity, orientation: options.Orientation, pivot: options.Pivot, position: options.Position, rotation: options.Rotation, rotationX: options.RotationX, rotationY: options.RotationY, rotationZ: options.RotationZ, scale: options.Scale, space: options.Space, timeline: options.Timeline, zDepth: options.ZDepth)));

    /// <summary>
    /// Create the runtime's single world (fails when a world already exists) with an initial empty 3D scene.
    /// </summary>
    /// <returns>Create the runtime's single world (fails when a world already exists) with an initial empty 3D scene.</returns>
    public World3dRuntime CreateWorld3d() =>
        this.CreateWorld3d(new WorldCreateOptions {  });

    /// <summary>
    /// Create the runtime's single world (fails when a world already exists) with an initial empty 3D scene.
    /// </summary>
    /// <param name="children">Top-level nodes hosted by the world; they inherit the world node transform.</param>
    /// <returns>Create the runtime's single world (fails when a world already exists) with an initial empty 3D scene.</returns>
    public World3dRuntime CreateWorld3d(List<Model.Node3d> children) =>
        this.CreateWorld3d(new WorldCreateOptions { Children = children });

    /// <summary>
    /// Create the runtime's single world (fails when a world already exists) with an initial empty 3D scene.
    /// </summary>
    /// <param name="children">Top-level nodes hosted by the world; they inherit the world node transform.</param>
    /// <param name="options">The remaining options; the positional values above take precedence.</param>
    /// <returns>Create the runtime's single world (fails when a world already exists) with an initial empty 3D scene.</returns>
    public World3dRuntime CreateWorld3d(List<Model.Node3d> children, WorldCreateOptions options)
    {
        options.Children = children;
        return this.CreateWorld3d(options);
    }

    /// <summary>
    /// Create the runtime's single world (fails when a world already exists) with an initial empty 3D scene.
    /// </summary>
    /// <param name="options">Wire request for `World.create` / `Generator.createWorld` with its payload fields.</param>
    /// <returns>Create the runtime's single world (fails when a world already exists) with an initial empty 3D scene.</returns>
    public World3dRuntime CreateWorld3d(WorldCreateOptions options) => (World3dRuntime)CreateValueClient("World3d", api.CreateWorld3d(new Model.WorldCreateRequest(children: options.Children, color: options.Color, name: options.Name, opacity: options.Opacity, orientation: options.Orientation, pivot: options.Pivot, position: options.Position, rotation: options.Rotation, rotationX: options.RotationX, rotationY: options.RotationY, rotationZ: options.RotationZ, scale: options.Scale, space: options.Space, timeline: options.Timeline, zDepth: options.ZDepth)));

    /// <summary>
    /// Build and return the storyboard model authored through the generator runtime. Baked objects are sampled with the generator's sampling layered with `sampling`/`options.sampling`, written in layer -&gt; sprite -&gt; start-time order, clipped to their in/out points, and then filtered, re-eased, offset and looped by the options.
    /// </summary>
    /// <returns>The built storyboard model</returns>
    public virtual Model.Storyboard Generate() =>
        this.Generate(new GeneratorGenerateOptions {  });

    /// <summary>
    /// Build and return the storyboard model authored through the generator runtime. Baked objects are sampled with the generator's sampling layered with `sampling`/`options.sampling`, written in layer -&gt; sprite -&gt; start-time order, clipped to their in/out points, and then filtered, re-eased, offset and looped by the options.
    /// </summary>
    /// <param name="options">The generate options (time step, sampling, filters, easing intensities, offsets and loops), from `Generator.createGenerateOptions`.</param>
    /// <returns>The built storyboard model</returns>
    public Model.Storyboard Generate(Model.GenerateOptions options) =>
        this.Generate(new GeneratorGenerateOptions { Options = options });

    /// <summary>
    /// Build and return the storyboard model authored through the generator runtime. Baked objects are sampled with the generator's sampling layered with `sampling`/`options.sampling`, written in layer -&gt; sprite -&gt; start-time order, clipped to their in/out points, and then filtered, re-eased, offset and looped by the options.
    /// </summary>
    /// <param name="options">`Generator.generate`: options for the built storyboard.</param>
    /// <returns>The built storyboard model</returns>
    public Model.Storyboard Generate(GeneratorGenerateOptions options) => api.Generate(new Model.GeneratorGenerateRequest(options: options.Options));

    /// <summary>
    /// Bake a 2D or 3D scene into a storyboard model, with optional time step, command sampling and generate options.
    /// </summary>
    /// <param name="scene">The 2D or 3D scene.</param>
    /// <returns>The baked storyboard model</returns>
    public Model.Storyboard GenerateScene(Model.Scene scene) =>
        this.GenerateScene(new SceneGenerateOptions { Scene = scene });

    /// <summary>
    /// Bake a 2D or 3D scene into a storyboard model, with optional time step, command sampling and generate options.
    /// </summary>
    /// <param name="scene">The 2D or 3D scene.</param>
    /// <param name="options">The generate options (time step, sampling, filters, easing intensities, offsets and loops), from `Generator.createGenerateOptions`.</param>
    /// <returns>The baked storyboard model</returns>
    public Model.Storyboard GenerateScene(Model.Scene scene, Model.GenerateOptions options) =>
        this.GenerateScene(new SceneGenerateOptions { Scene = scene, Options = options });

    /// <summary>
    /// Bake a 2D or 3D scene into a storyboard model, with optional time step, command sampling and generate options.
    /// </summary>
    /// <param name="options">A `Generator.generateScene` request: the scene to bake.</param>
    /// <returns>The baked storyboard model</returns>
    public Model.Storyboard GenerateScene(SceneGenerateOptions options) => api.GenerateScene(new Model.SceneGenerateRequest(options: options.Options, scene: options.Scene));

    /// <summary>
    /// Return a loaded beatmap by difficulty name, or null when it is missing.
    /// </summary>
    /// <param name="name">The beatmap difficulty name (`version`).</param>
    /// <returns>The named beatmap, or null</returns>
    public BeatmapRuntime GetBeatmap(string name) =>
        this.GetBeatmap(new BeatmapNameOptions { Name = name });

    /// <summary>
    /// Return a loaded beatmap by difficulty name, or null when it is missing.
    /// </summary>
    /// <param name="options">A request naming a beatmap difficulty.</param>
    /// <returns>The named beatmap, or null</returns>
    public BeatmapRuntime GetBeatmap(BeatmapNameOptions options) => (BeatmapRuntime)CreateValueClient("Beatmap", api.GetBeatmap(new Model.BeatmapNameRequest(name: options.Name)));

    /// <summary>
    /// Read image dimensions and metadata from an arbitrary file path.
    /// </summary>
    /// <param name="path">The input file path.</param>
    /// <returns>The image dimensions at an arbitrary path</returns>
    public Model.BitmapInfo GetBitmap(string path) =>
        this.GetBitmap(new PathOptions { Path = path });

    /// <summary>
    /// Read image dimensions and metadata from an arbitrary file path.
    /// </summary>
    /// <param name="options">A request carrying a single file path.</param>
    /// <returns>The image dimensions at an arbitrary path</returns>
    public Model.BitmapInfo GetBitmap(PathOptions options) => api.GetBitmap(new Model.PathRequest(path: options.Path));

    /// <summary>
    /// Find a generator or world camera by index or name.
    /// </summary>
    /// <param name="Index">The Camera index to look up.</param>
    /// <returns>The matching camera value</returns>
    public object GetCamera(int Index) { var value = api.GetCamera(new Model.GeneratorObjectRequest { Index = Index }); return value.Camera2d is not null ? CreateValueClient("Camera2d", value.Camera2d) : CreateValueClient("Camera3d", (object)value.Camera3d ?? value); }

    /// <summary>
    /// Find a generator or world camera by index or name.
    /// </summary>
    /// <param name="Name">The Camera name to look up.</param>
    /// <returns>The matching camera value</returns>
    public object GetCamera(string Name) { var value = api.GetCamera(new Model.GeneratorObjectRequest { Name = Name }); return value.Camera2d is not null ? CreateValueClient("Camera2d", value.Camera2d) : CreateValueClient("Camera3d", (object)value.Camera3d ?? value); }

    /// <summary>
    /// Find a 2D generator or world camera by index or name.
    /// </summary>
    /// <param name="Index">The Camera2d index to look up.</param>
    /// <returns>The matching 2D camera value</returns>
    public Camera2dRuntime GetCamera2d(int Index) => (Camera2dRuntime)CreateValueClient("Camera2d", api.GetCamera2d(new Model.GeneratorObjectRequest { Index = Index }));

    /// <summary>
    /// Find a 2D generator or world camera by index or name.
    /// </summary>
    /// <param name="Name">The Camera2d name to look up.</param>
    /// <returns>The matching 2D camera value</returns>
    public Camera2dRuntime GetCamera2d(string Name) => (Camera2dRuntime)CreateValueClient("Camera2d", api.GetCamera2d(new Model.GeneratorObjectRequest { Name = Name }));

    /// <summary>
    /// Find a 3D generator or world camera by index or name.
    /// </summary>
    /// <param name="Index">The Camera3d index to look up.</param>
    /// <returns>The matching 3D camera value</returns>
    public Camera3dRuntime GetCamera3d(int Index) => (Camera3dRuntime)CreateValueClient("Camera3d", api.GetCamera3d(new Model.GeneratorObjectRequest { Index = Index }));

    /// <summary>
    /// Find a 3D generator or world camera by index or name.
    /// </summary>
    /// <param name="Name">The Camera3d name to look up.</param>
    /// <returns>The matching 3D camera value</returns>
    public Camera3dRuntime GetCamera3d(string Name) => (Camera3dRuntime)CreateValueClient("Camera3d", api.GetCamera3d(new Model.GeneratorObjectRequest { Name = Name }));

    /// <summary>
    /// Find a control point in the generator's active beatmap by index or name.
    /// </summary>
    /// <param name="Index">The ControlPoint index to look up.</param>
    /// <returns>Find a control point in the generator's active beatmap by index or name.</returns>
    public ControlPointRuntime GetControlPoint(int Index) => (ControlPointRuntime)CreateValueClient("ControlPoint", api.GetControlPoint(new Model.GeneratorObjectRequest { Index = Index }));

    /// <summary>
    /// Find a control point in the generator's active beatmap by index or name.
    /// </summary>
    /// <param name="Name">The ControlPoint name to look up.</param>
    /// <returns>Find a control point in the generator's active beatmap by index or name.</returns>
    public ControlPointRuntime GetControlPoint(string Name) => (ControlPointRuntime)CreateValueClient("ControlPoint", api.GetControlPoint(new Model.GeneratorObjectRequest { Name = Name }));

    /// <summary>
    /// Sample FFT magnitudes from the loaded audio with cutoff and advanced options.
    /// </summary>
    /// <param name="time">Sample time in milliseconds.</param>
    /// <param name="magnitudes">Number of frequency bins.</param>
    /// <returns>The FFT magnitudes</returns>
    public Model.FftResult GetFft(double time, int magnitudes) =>
        this.GetFft(new GetFftOptions { Time = time, Magnitudes = magnitudes });

    /// <summary>
    /// Sample FFT magnitudes from the loaded audio with cutoff and advanced options.
    /// </summary>
    /// <param name="time">Sample time in milliseconds.</param>
    /// <param name="magnitudes">Number of frequency bins.</param>
    /// <param name="cutoff">A normalization cut-off fraction in `0..=1`.</param>
    /// <returns>The FFT magnitudes</returns>
    public Model.FftResult GetFft(double time, int magnitudes, double? cutoff) =>
        this.GetFft(new GetFftOptions { Time = time, Magnitudes = magnitudes, Cutoff = cutoff });

    /// <summary>
    /// Sample FFT magnitudes from the loaded audio with cutoff and advanced options.
    /// </summary>
    /// <param name="time">Sample time in milliseconds.</param>
    /// <param name="magnitudes">Number of frequency bins.</param>
    /// <param name="cutoff">A normalization cut-off fraction in `0..=1`.</param>
    /// <param name="easing">The easing applied across the bins.</param>
    /// <returns>The FFT magnitudes</returns>
    public Model.FftResult GetFft(double time, int magnitudes, double? cutoff, Model.OsbEasing? easing) =>
        this.GetFft(new GetFftOptions { Time = time, Magnitudes = magnitudes, Cutoff = cutoff, Easing = easing });

    /// <summary>
    /// Sample FFT magnitudes from the loaded audio with cutoff and advanced options.
    /// </summary>
    /// <param name="time">Sample time in milliseconds.</param>
    /// <param name="magnitudes">Number of frequency bins.</param>
    /// <param name="cutoff">A normalization cut-off fraction in `0..=1`.</param>
    /// <param name="easing">The easing applied across the bins.</param>
    /// <param name="options">The remaining options; the positional values above take precedence.</param>
    /// <returns>The FFT magnitudes</returns>
    public Model.FftResult GetFft(double time, int magnitudes, double? cutoff, Model.OsbEasing? easing, GetFftOptions options)
    {
        options.Time = time;
        options.Magnitudes = magnitudes;
        options.Cutoff = cutoff;
        options.Easing = easing;
        return this.GetFft(options);
    }

    /// <summary>
    /// Sample FFT magnitudes from the loaded audio with cutoff and advanced options.
    /// </summary>
    /// <param name="options">An FFT request against the runtime's loaded audio.</param>
    /// <returns>The FFT magnitudes</returns>
    public Model.FftResult GetFft(GetFftOptions options) => api.GetFft(new Model.GetFftRequest(cutoff: options.Cutoff, easing: options.Easing, floatingPointValues: options.FloatingPointValues, frequencyCutoff: options.FrequencyCutoff, lengthMultiplier: options.LengthMultiplier, magnitudes: options.Magnitudes, path: options.Path, splitChannels: options.SplitChannels, stretch: options.Stretch, time: options.Time));

    /// <summary>
    /// Return the dominant or custom FFT frequency for the loaded audio.
    /// </summary>
    /// <returns>The FFT frequency in hertz</returns>
    public double GetFftFrequency() =>
        this.GetFftFrequency(new FftFrequencyOptions {  });

    /// <summary>
    /// Return the dominant or custom FFT frequency for the loaded audio.
    /// </summary>
    /// <param name="customFrequency">A positive custom frequency override in hertz.</param>
    /// <returns>The FFT frequency in hertz</returns>
    public double GetFftFrequency(double? customFrequency) =>
        this.GetFftFrequency(new FftFrequencyOptions { CustomFrequency = customFrequency });

    /// <summary>
    /// Return the dominant or custom FFT frequency for the loaded audio.
    /// </summary>
    /// <param name="customFrequency">A positive custom frequency override in hertz.</param>
    /// <param name="options">The remaining options; the positional values above take precedence.</param>
    /// <returns>The FFT frequency in hertz</returns>
    public double GetFftFrequency(double? customFrequency, FftFrequencyOptions options)
    {
        options.CustomFrequency = customFrequency;
        return this.GetFftFrequency(options);
    }

    /// <summary>
    /// Return the dominant or custom FFT frequency for the loaded audio.
    /// </summary>
    /// <param name="options">Query the FFT frequency for an audio path or custom override.</param>
    /// <returns>The FFT frequency in hertz</returns>
    public double GetFftFrequency(FftFrequencyOptions options) => api.GetFftFrequency(new Model.FftFrequencyRequest(customFrequency: options.CustomFrequency, path: options.Path)).Value;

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
    /// Resolve or create a storyboard layer by name or index and bind it to the 2D object model.
    /// </summary>
    /// <returns>Resolve or create a storyboard layer by name or index and bind it to the 2D object model.</returns>
    public Layer2dRuntime GetLayer2d() =>
        this.GetLayer2d(new LayerHandleOptions {  });

    /// <summary>
    /// Resolve or create a storyboard layer by name or index and bind it to the 2D object model.
    /// </summary>
    /// <param name="name">The layer name. When supplied without an index, the layer is created on first use.</param>
    /// <returns>Resolve or create a storyboard layer by name or index and bind it to the 2D object model.</returns>
    public Layer2dRuntime GetLayer2d(string name) =>
        this.GetLayer2d(new LayerHandleOptions { Name = name });

    /// <summary>
    /// Resolve or create a storyboard layer by name or index and bind it to the 2D object model.
    /// </summary>
    /// <param name="name">The layer name. When supplied without an index, the layer is created on first use.</param>
    /// <param name="osbLayer">The standard osu! layer to assign when creating a custom layer, or to constrain an index lookup to layers on that osu! layer. When omitted, standard layer names keep their matching layer and custom names default to `Foreground`.</param>
    /// <returns>Resolve or create a storyboard layer by name or index and bind it to the 2D object model.</returns>
    public Layer2dRuntime GetLayer2d(string name, Model.OsbLayer? osbLayer) =>
        this.GetLayer2d(new LayerHandleOptions { Name = name, OsbLayer = osbLayer });

    /// <summary>
    /// Resolve or create a storyboard layer by name or index and bind it to the 2D object model.
    /// </summary>
    /// <param name="name">The layer name. When supplied without an index, the layer is created on first use.</param>
    /// <param name="osbLayer">The standard osu! layer to assign when creating a custom layer, or to constrain an index lookup to layers on that osu! layer. When omitted, standard layer names keep their matching layer and custom names default to `Foreground`.</param>
    /// <param name="options">The remaining options; the positional values above take precedence.</param>
    /// <returns>Resolve or create a storyboard layer by name or index and bind it to the 2D object model.</returns>
    public Layer2dRuntime GetLayer2d(string name, Model.OsbLayer? osbLayer, LayerHandleOptions options)
    {
        options.Name = name;
        options.OsbLayer = osbLayer;
        return this.GetLayer2d(options);
    }

    /// <summary>
    /// Resolve or create a storyboard layer by name or index and bind it to the 2D object model.
    /// </summary>
    /// <param name="options">Resolve or create a layer by name or index.</param>
    /// <returns>Resolve or create a storyboard layer by name or index and bind it to the 2D object model.</returns>
    public Layer2dRuntime GetLayer2d(LayerHandleOptions options) => (Layer2dRuntime)CreateValueClient("Layer2d", api.GetLayer2d(new Model.LayerHandleRequest(index: options.Index, layerHandle: null, name: options.Name, osbLayer: options.OsbLayer)));

    /// <summary>
    /// Resolve or create a storyboard layer by name or index and bind it to the 3D object model.
    /// </summary>
    /// <returns>Resolve or create a storyboard layer by name or index and bind it to the 3D object model.</returns>
    public Layer3dRuntime GetLayer3d() =>
        this.GetLayer3d(new LayerHandleOptions {  });

    /// <summary>
    /// Resolve or create a storyboard layer by name or index and bind it to the 3D object model.
    /// </summary>
    /// <param name="name">The layer name. When supplied without an index, the layer is created on first use.</param>
    /// <returns>Resolve or create a storyboard layer by name or index and bind it to the 3D object model.</returns>
    public Layer3dRuntime GetLayer3d(string name) =>
        this.GetLayer3d(new LayerHandleOptions { Name = name });

    /// <summary>
    /// Resolve or create a storyboard layer by name or index and bind it to the 3D object model.
    /// </summary>
    /// <param name="name">The layer name. When supplied without an index, the layer is created on first use.</param>
    /// <param name="osbLayer">The standard osu! layer to assign when creating a custom layer, or to constrain an index lookup to layers on that osu! layer. When omitted, standard layer names keep their matching layer and custom names default to `Foreground`.</param>
    /// <returns>Resolve or create a storyboard layer by name or index and bind it to the 3D object model.</returns>
    public Layer3dRuntime GetLayer3d(string name, Model.OsbLayer? osbLayer) =>
        this.GetLayer3d(new LayerHandleOptions { Name = name, OsbLayer = osbLayer });

    /// <summary>
    /// Resolve or create a storyboard layer by name or index and bind it to the 3D object model.
    /// </summary>
    /// <param name="name">The layer name. When supplied without an index, the layer is created on first use.</param>
    /// <param name="osbLayer">The standard osu! layer to assign when creating a custom layer, or to constrain an index lookup to layers on that osu! layer. When omitted, standard layer names keep their matching layer and custom names default to `Foreground`.</param>
    /// <param name="options">The remaining options; the positional values above take precedence.</param>
    /// <returns>Resolve or create a storyboard layer by name or index and bind it to the 3D object model.</returns>
    public Layer3dRuntime GetLayer3d(string name, Model.OsbLayer? osbLayer, LayerHandleOptions options)
    {
        options.Name = name;
        options.OsbLayer = osbLayer;
        return this.GetLayer3d(options);
    }

    /// <summary>
    /// Resolve or create a storyboard layer by name or index and bind it to the 3D object model.
    /// </summary>
    /// <param name="options">Resolve or create a layer by name or index.</param>
    /// <returns>Resolve or create a storyboard layer by name or index and bind it to the 3D object model.</returns>
    public Layer3dRuntime GetLayer3d(LayerHandleOptions options) => (Layer3dRuntime)CreateValueClient("Layer3d", api.GetLayer3d(new Model.LayerHandleRequest(index: options.Index, layerHandle: null, name: options.Name, osbLayer: options.OsbLayer)));

    /// <summary>
    /// Read image dimensions from a path relative to the mapset root.
    /// </summary>
    /// <param name="path">The input file path.</param>
    /// <returns>The mapset image dimensions</returns>
    public Model.BitmapInfo GetMapsetBitmap(string path) =>
        this.GetMapsetBitmap(new PathOptions { Path = path });

    /// <summary>
    /// Read image dimensions from a path relative to the mapset root.
    /// </summary>
    /// <param name="options">A request carrying a single file path.</param>
    /// <returns>The mapset image dimensions</returns>
    public Model.BitmapInfo GetMapsetBitmap(PathOptions options) => api.GetMapsetBitmap(new Model.PathRequest(path: options.Path));

    /// <summary>
    /// Find a generator or scene node by index or name.
    /// </summary>
    /// <param name="Index">The Node index to look up.</param>
    /// <returns>The matching node value</returns>
    public Node3dRuntime GetNode(int Index) => (Node3dRuntime)CreateValueClient("Node3d", api.GetNode(new Model.GeneratorObjectRequest { Index = Index }));

    /// <summary>
    /// Find a generator or scene node by index or name.
    /// </summary>
    /// <param name="Name">The Node name to look up.</param>
    /// <returns>The matching node value</returns>
    public Node3dRuntime GetNode(string Name) => (Node3dRuntime)CreateValueClient("Node3d", api.GetNode(new Model.GeneratorObjectRequest { Name = Name }));

    /// <summary>
    /// Find a generator or 2D scene node by index or name.
    /// </summary>
    /// <param name="Index">The Node2d index to look up.</param>
    /// <returns>The matching 2D node value</returns>
    public Node2dRuntime GetNode2d(int Index) => (Node2dRuntime)CreateValueClient("Node2d", api.GetNode2d(new Model.GeneratorObjectRequest { Index = Index }));

    /// <summary>
    /// Find a generator or 2D scene node by index or name.
    /// </summary>
    /// <param name="Name">The Node2d name to look up.</param>
    /// <returns>The matching 2D node value</returns>
    public Node2dRuntime GetNode2d(string Name) => (Node2dRuntime)CreateValueClient("Node2d", api.GetNode2d(new Model.GeneratorObjectRequest { Name = Name }));

    /// <summary>
    /// Find a generator or 3D scene node by index or name.
    /// </summary>
    /// <param name="Index">The Node3d index to look up.</param>
    /// <returns>The matching 3D node value</returns>
    public Node3dRuntime GetNode3d(int Index) => (Node3dRuntime)CreateValueClient("Node3d", api.GetNode3d(new Model.GeneratorObjectRequest { Index = Index }));

    /// <summary>
    /// Find a generator or 3D scene node by index or name.
    /// </summary>
    /// <param name="Name">The Node3d name to look up.</param>
    /// <returns>The matching 3D node value</returns>
    public Node3dRuntime GetNode3d(string Name) => (Node3dRuntime)CreateValueClient("Node3d", api.GetNode3d(new Model.GeneratorObjectRequest { Name = Name }));

    /// <summary>
    /// Find a object object in the generator's 2d scene by index or name.
    /// </summary>
    /// <param name="Index">The Object2d index to look up.</param>
    /// <returns>Find a object object in the generator's 2d scene by index or name.</returns>
    public Object2dRuntime GetObject2d(int Index) => (Object2dRuntime)CreateValueClient("Object2d", api.GetObject2d(new Model.GeneratorObjectRequest { Index = Index }));

    /// <summary>
    /// Find a object object in the generator's 2d scene by index or name.
    /// </summary>
    /// <param name="Name">The Object2d name to look up.</param>
    /// <returns>Find a object object in the generator's 2d scene by index or name.</returns>
    public Object2dRuntime GetObject2d(string Name) => (Object2dRuntime)CreateValueClient("Object2d", api.GetObject2d(new Model.GeneratorObjectRequest { Name = Name }));

    /// <summary>
    /// Find a object object in the generator's 3d scene by index or name.
    /// </summary>
    /// <param name="Index">The Object3d index to look up.</param>
    /// <returns>Find a object object in the generator's 3d scene by index or name.</returns>
    public Object3dRuntime GetObject3d(int Index) => (Object3dRuntime)CreateValueClient("Object3d", api.GetObject3d(new Model.GeneratorObjectRequest { Index = Index }));

    /// <summary>
    /// Find a object object in the generator's 3d scene by index or name.
    /// </summary>
    /// <param name="Name">The Object3d name to look up.</param>
    /// <returns>Find a object object in the generator's 3d scene by index or name.</returns>
    public Object3dRuntime GetObject3d(string Name) => (Object3dRuntime)CreateValueClient("Object3d", api.GetObject3d(new Model.GeneratorObjectRequest { Name = Name }));

    /// <summary>
    /// Read image dimensions from a path relative to the project root.
    /// </summary>
    /// <param name="path">The input file path.</param>
    /// <returns>The project image dimensions</returns>
    public Model.BitmapInfo GetProjectBitmap(string path) =>
        this.GetProjectBitmap(new PathOptions { Path = path });

    /// <summary>
    /// Read image dimensions from a path relative to the project root.
    /// </summary>
    /// <param name="options">A request carrying a single file path.</param>
    /// <returns>The project image dimensions</returns>
    public Model.BitmapInfo GetProjectBitmap(PathOptions options) => api.GetProjectBitmap(new Model.PathRequest(path: options.Path));

    /// <summary>
    /// Find a generator scene by index or name.
    /// </summary>
    /// <param name="Index">The Scene index to look up.</param>
    /// <returns>The matching scene value</returns>
    public Scene2dRuntime GetScene(int Index) => (Scene2dRuntime)CreateValueClient("Scene2d", api.GetScene(new Model.GeneratorObjectRequest { Index = Index }));

    /// <summary>
    /// Find a generator scene by index or name.
    /// </summary>
    /// <param name="Name">The Scene name to look up.</param>
    /// <returns>The matching scene value</returns>
    public Scene2dRuntime GetScene(string Name) => (Scene2dRuntime)CreateValueClient("Scene2d", api.GetScene(new Model.GeneratorObjectRequest { Name = Name }));

    /// <summary>
    /// Find the generator runtime's world by index or name.
    /// </summary>
    /// <returns>The matching world value</returns>
    public WorldRuntime GetWorld() => (WorldRuntime)CreateValueClient("World", api.GetWorld(new Model.GeneratorObjectRequest { }));

    /// <summary>
    /// Find the generator runtime's world by index or name.
    /// </summary>
    /// <param name="Index">The World index to look up.</param>
    /// <returns>The matching world value</returns>
    public WorldRuntime GetWorld(int Index) => (WorldRuntime)CreateValueClient("World", api.GetWorld(new Model.GeneratorObjectRequest { Index = Index }));

    /// <summary>
    /// Find the generator runtime's world by index or name.
    /// </summary>
    /// <param name="Name">The World name to look up.</param>
    /// <returns>The matching world value</returns>
    public WorldRuntime GetWorld(string Name) => (WorldRuntime)CreateValueClient("World", api.GetWorld(new Model.GeneratorObjectRequest { Name = Name }));

    /// <summary>
    /// Return the hit objects from the loaded beatmap.
    /// </summary>
    /// <returns>The active beatmap's hit objects</returns>
    public Model.HitObjectsResult HitObjects() => api.HitObjects();

    /// <summary>
    /// Import a .osb storyboard file (read through `IO.importOsb`) into the active storyboard and return its sprite count.
    /// </summary>
    /// <param name="path">The `.osb` file path.</param>
    /// <returns>The sprite count after import</returns>
    public int ImportOsb(string path) =>
        this.ImportOsb(new ImportOsbOptions { Path = path });

    /// <summary>
    /// Import a .osb storyboard file (read through `IO.importOsb`) into the active storyboard and return its sprite count.
    /// </summary>
    /// <param name="path">The `.osb` file path.</param>
    /// <param name="options">The remaining options; the positional values above take precedence.</param>
    /// <returns>The sprite count after import</returns>
    public int ImportOsb(string path, ImportOsbOptions options)
    {
        options.Path = path;
        return this.ImportOsb(options);
    }

    /// <summary>
    /// Import a .osb storyboard file (read through `IO.importOsb`) into the active storyboard and return its sprite count.
    /// </summary>
    /// <param name="options">A request importing an `.osb` file from disk.</param>
    /// <returns>The sprite count after import</returns>
    public int ImportOsb(ImportOsbOptions options) => api.ImportOsb(new Model.ImportOsbRequest(detectLoops: options.DetectLoops, path: options.Path)).SpriteCount;

    /// <summary>
    /// Return whether a path is registered as a generator dependency.
    /// </summary>
    /// <param name="path">The input file path.</param>
    /// <returns>Whether the path is a registered dependency</returns>
    public bool IsWatched(string path) =>
        this.IsWatched(new PathOptions { Path = path });

    /// <summary>
    /// Return whether a path is registered as a generator dependency.
    /// </summary>
    /// <param name="options">A request carrying a single file path.</param>
    /// <returns>Whether the path is a registered dependency</returns>
    public bool IsWatched(PathOptions options) => api.IsWatched(new Model.PathRequest(path: options.Path)).Value;

    /// <summary>
    /// Load a WAV audio file into the generator context and return its duration.
    /// </summary>
    /// <param name="path">The input file path.</param>
    /// <returns>The loaded audio duration in milliseconds</returns>
    public double LoadAudio(string path) =>
        this.LoadAudio(new PathOptions { Path = path });

    /// <summary>
    /// Load a WAV audio file into the generator context and return its duration.
    /// </summary>
    /// <param name="options">A request carrying a single file path.</param>
    /// <returns>The loaded audio duration in milliseconds</returns>
    public double LoadAudio(PathOptions options) => api.LoadAudio(new Model.PathRequest(path: options.Path)).AudioDuration;

    /// <summary>
    /// Parse .osu text and make it the active beatmap.
    /// </summary>
    /// <param name="text">The text payload.</param>
    /// <returns>A summary of the loaded beatmap</returns>
    public Model.LoadBeatmapResult LoadBeatmap(string text) =>
        this.LoadBeatmap(new TextRequestOptions { Text = text });

    /// <summary>
    /// Parse .osu text and make it the active beatmap.
    /// </summary>
    /// <param name="options">A request carrying a block of text (an effect script, `.osu` or `.osb`).</param>
    /// <returns>A summary of the loaded beatmap</returns>
    public Model.LoadBeatmapResult LoadBeatmap(TextRequestOptions options) => api.LoadBeatmap(new Model.TextRequest(text: options.Text));

    /// <summary>
    /// Parse a .osu file and make it the active beatmap.
    /// </summary>
    /// <param name="path">The input file path.</param>
    /// <returns>A summary of the loaded beatmap</returns>
    public Model.LoadBeatmapResult LoadBeatmapFile(string path) =>
        this.LoadBeatmapFile(new PathOptions { Path = path });

    /// <summary>
    /// Parse a .osu file and make it the active beatmap.
    /// </summary>
    /// <param name="options">A request carrying a single file path.</param>
    /// <returns>A summary of the loaded beatmap</returns>
    public Model.LoadBeatmapResult LoadBeatmapFile(PathOptions options) => api.LoadBeatmapFile(new Model.PathRequest(path: options.Path));

    /// <summary>
    /// Load every .osu file from a mapset directory into the context.
    /// </summary>
    /// <param name="path">The input file path.</param>
    /// <returns>The beatmaps loaded from the mapset directory</returns>
    public Model.BeatmapsResult LoadMapset(string path) =>
        this.LoadMapset(new PathOptions { Path = path });

    /// <summary>
    /// Load every .osu file from a mapset directory into the context.
    /// </summary>
    /// <param name="options">A request carrying a single file path.</param>
    /// <returns>The beatmaps loaded from the mapset directory</returns>
    public Model.BeatmapsResult LoadMapset(PathOptions options) => api.LoadMapset(new Model.PathRequest(path: options.Path));

    /// <summary>
    /// Append a line to the generator log.
    /// </summary>
    /// <param name="text">The text payload.</param>
    public void Log(string text) =>
        this.Log(new TextRequestOptions { Text = text });

    /// <summary>
    /// Append a line to the generator log.
    /// </summary>
    /// <param name="options">A request carrying a block of text (an effect script, `.osu` or `.osb`).</param>
    public void Log(TextRequestOptions options)
    {
        api.Log(new Model.TextRequest(text: options.Text));
    }

    /// <summary>
    /// Return the accumulated generator log text.
    /// </summary>
    /// <returns>The generator log text</returns>
    public string LogText() => api.LogText().Value;

    /// <summary>
    /// Return a deterministic random number in the requested range.
    /// </summary>
    /// <param name="min">The inclusive lower bound.</param>
    /// <param name="max">The exclusive upper bound.</param>
    /// <returns>A deterministic random value</returns>
    public double Random(double min, double max) =>
        this.Random(new RandomOptions { Min = min, Max = max });

    /// <summary>
    /// Return a deterministic random number in the requested range.
    /// </summary>
    /// <param name="options">A deterministic random request.</param>
    /// <returns>A deterministic random value</returns>
    public double Random(RandomOptions options) => api.Random(new Model.RandomRequest(max: options.Max, min: options.Min)).Value;

    /// <summary>
    /// Return a deterministic random 64-bit integer in the requested range.
    /// </summary>
    /// <param name="min">The inclusive lower bound.</param>
    /// <param name="max">The exclusive upper bound.</param>
    /// <returns>A deterministic random integer in min..max</returns>
    public Model.IntResult RandomInt(int min, int max) =>
        this.RandomInt(new RandomIntOptions { Min = min, Max = max });

    /// <summary>
    /// Return a deterministic random 64-bit integer in the requested range.
    /// </summary>
    /// <param name="options">An integer random request (`min..max` with an exclusive upper bound).</param>
    /// <returns>A deterministic random integer in min..max</returns>
    public Model.IntResult RandomInt(RandomIntOptions options) => api.RandomInt(new Model.RandomIntRequest(max: options.Max, min: options.Min));

    /// <summary>
    /// Return the current deterministic RNG seed.
    /// </summary>
    /// <returns>The current RNG seed</returns>
    public Model.SeedResult RandomSeed() => api.RandomSeed();

    /// <summary>
    /// Read a text file relative to the mapset root.
    /// </summary>
    /// <param name="path">The input file path.</param>
    /// <returns>The mapset file's text contents</returns>
    public string ReadMapsetFile(string path) =>
        this.ReadMapsetFile(new PathOptions { Path = path });

    /// <summary>
    /// Read a text file relative to the mapset root.
    /// </summary>
    /// <param name="options">A request carrying a single file path.</param>
    /// <returns>The mapset file's text contents</returns>
    public string ReadMapsetFile(PathOptions options) => api.ReadMapsetFile(new Model.PathRequest(path: options.Path)).Value;

    /// <summary>
    /// Read a text file relative to the project root.
    /// </summary>
    /// <param name="path">The input file path.</param>
    /// <returns>The project file's text contents</returns>
    public string ReadProjectFile(string path) =>
        this.ReadProjectFile(new PathOptions { Path = path });

    /// <summary>
    /// Read a text file relative to the project root.
    /// </summary>
    /// <param name="options">A request carrying a single file path.</param>
    /// <returns>The project file's text contents</returns>
    public string ReadProjectFile(PathOptions options) => api.ReadProjectFile(new Model.PathRequest(path: options.Path)).Value;

    /// <summary>
    /// Restore the storyboard to the most recent transaction snapshot.
    /// </summary>
    /// <returns>Whether a transaction was rolled back</returns>
    public bool RollbackTransaction() => api.RollbackTransaction().Value;

    /// <summary>
    /// Return the generator's configured command sampling.
    /// </summary>
    /// <returns>The configured command sampling</returns>
    public Model.CommandSampling Sampling() => api.Sampling();

    /// <summary>
    /// Return the scenes created in the runtime and their count.
    /// </summary>
    /// <returns>The runtime's scenes and count</returns>
    public Model.SceneListResult Scenes() => api.Scenes();

    /// <summary>
    /// Set the generator's deterministic RNG seed and return it.
    /// </summary>
    /// <param name="seed">The new RNG seed.</param>
    /// <returns>The applied RNG seed</returns>
    public Model.SeedResult Seed(int seed) =>
        this.Seed(new RandomSeedOptions { Seed = seed });

    /// <summary>
    /// Set the generator's deterministic RNG seed and return it.
    /// </summary>
    /// <param name="options">Set the deterministic RNG seed.</param>
    /// <returns>The applied RNG seed</returns>
    public Model.SeedResult Seed(RandomSeedOptions options) => api.Seed(new Model.RandomSeedRequest(seed: options.Seed));

    /// <summary>
    /// Select a loaded beatmap by difficulty name and report whether it exists.
    /// </summary>
    /// <param name="name">The beatmap difficulty name (`version`).</param>
    /// <returns>Whether a beatmap with the name exists and is now active</returns>
    public bool SelectBeatmap(string name) =>
        this.SelectBeatmap(new BeatmapNameOptions { Name = name });

    /// <summary>
    /// Select a loaded beatmap by difficulty name and report whether it exists.
    /// </summary>
    /// <param name="options">A request naming a beatmap difficulty.</param>
    /// <returns>Whether a beatmap with the name exists and is now active</returns>
    public bool SelectBeatmap(BeatmapNameOptions options) => api.SelectBeatmap(new Model.BeatmapNameRequest(name: options.Name)).Value;

    /// <summary>
    /// Switch the active .osu difficulty of a runtime timeline context by name.
    /// </summary>
    /// <param name="difficulty">The difficulty name (`.osu` `version`) to activate.</param>
    /// <returns>Whether the difficulty was selected</returns>
    public bool SelectDifficulty(string difficulty) =>
        this.SelectDifficulty(new GeneratorSelectDifficultyOptions { Difficulty = difficulty });

    /// <summary>
    /// Switch the active .osu difficulty of a runtime timeline context by name.
    /// </summary>
    /// <param name="difficulty">The difficulty name (`.osu` `version`) to activate.</param>
    /// <param name="options">The remaining options; the positional values above take precedence.</param>
    /// <returns>Whether the difficulty was selected</returns>
    public bool SelectDifficulty(string difficulty, GeneratorSelectDifficultyOptions options)
    {
        options.Difficulty = difficulty;
        return this.SelectDifficulty(options);
    }

    /// <summary>
    /// Switch the active .osu difficulty of a runtime timeline context by name.
    /// </summary>
    /// <param name="options">A generator runtime difficulty selection request.</param>
    /// <returns>Whether the difficulty was selected</returns>
    public bool SelectDifficulty(GeneratorSelectDifficultyOptions options) => api.SelectDifficulty(new Model.GeneratorSelectDifficultyRequest(difficulty: options.Difficulty, mapset: options.Mapset, timeline: options.Timeline)).Value;

    /// <summary>
    /// Switch the active mapset of a runtime timeline context by name.
    /// </summary>
    /// <param name="name">The mapset name to activate.</param>
    /// <returns>Whether the mapset was selected</returns>
    public bool SelectMapset(string name) =>
        this.SelectMapset(new GeneratorSelectMapsetOptions { Name = name });

    /// <summary>
    /// Switch the active mapset of a runtime timeline context by name.
    /// </summary>
    /// <param name="name">The mapset name to activate.</param>
    /// <param name="options">The remaining options; the positional values above take precedence.</param>
    /// <returns>Whether the mapset was selected</returns>
    public bool SelectMapset(string name, GeneratorSelectMapsetOptions options)
    {
        options.Name = name;
        return this.SelectMapset(options);
    }

    /// <summary>
    /// Switch the active mapset of a runtime timeline context by name.
    /// </summary>
    /// <param name="options">A generator runtime mapset selection request.</param>
    /// <returns>Whether the mapset was selected</returns>
    public bool SelectMapset(GeneratorSelectMapsetOptions options) => api.SelectMapset(new Model.GeneratorSelectMapsetRequest(name: options.Name, timeline: options.Timeline)).Value;

    /// <summary>
    /// Select the active timeline context by index or name for generator context queries.
    /// </summary>
    /// <returns>Whether a matching timeline was selected</returns>
    public bool SelectTimeline() =>
        this.SelectTimeline(new GeneratorTimelineSelectOptions {  });

    /// <summary>
    /// Select the active timeline context by index or name for generator context queries.
    /// </summary>
    /// <param name="index">The timeline index to select (by list position when `name` is absent).</param>
    /// <returns>Whether a matching timeline was selected</returns>
    public bool SelectTimeline(int? index) =>
        this.SelectTimeline(new GeneratorTimelineSelectOptions { Index = index });

    /// <summary>
    /// Select the active timeline context by index or name for generator context queries.
    /// </summary>
    /// <param name="index">The timeline index to select (by list position when `name` is absent).</param>
    /// <param name="options">The remaining options; the positional values above take precedence.</param>
    /// <returns>Whether a matching timeline was selected</returns>
    public bool SelectTimeline(int? index, GeneratorTimelineSelectOptions options)
    {
        options.Index = index;
        return this.SelectTimeline(options);
    }

    /// <summary>
    /// Select the active timeline context by index or name for generator context queries.
    /// </summary>
    /// <param name="options">A generator runtime timeline reference/selection request.</param>
    /// <returns>Whether a matching timeline was selected</returns>
    public bool SelectTimeline(GeneratorTimelineSelectOptions options) => api.SelectTimeline(new Model.GeneratorTimelineSelectRequest(index: options.Index, name: options.Name)).Value;

    /// <summary>
    /// Replace the generator log text.
    /// </summary>
    /// <param name="text">The text payload.</param>
    public void SetLog(string text) =>
        this.SetLog(new TextRequestOptions { Text = text });

    /// <summary>
    /// Replace the generator log text.
    /// </summary>
    /// <param name="options">A request carrying a block of text (an effect script, `.osu` or `.osb`).</param>
    public void SetLog(TextRequestOptions options)
    {
        api.SetLog(new Model.TextRequest(text: options.Text));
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
    /// <param name="time">The time in milliseconds.</param>
    /// <returns>The active red timing point</returns>
    public Model.ControlPoint TimingPointAt(double time) =>
        this.TimingPointAt(new TimeOptions { Time = time });

    /// <summary>
    /// Return the red timing point active in the loaded beatmap at a time.
    /// </summary>
    /// <param name="options">A time query.</param>
    /// <returns>The active red timing point</returns>
    public Model.ControlPoint TimingPointAt(TimeOptions options) => api.TimingPointAt(new Model.TimeRequest(time: options.Time));

    /// <summary>
    /// Return the red timing points from the loaded beatmap.
    /// </summary>
    /// <returns>The active beatmap's red timing points</returns>
    public Model.TimingPointsResult TimingPoints() => api.TimingPoints();

    /// <summary>
    /// Generate timing ticks over a span using the loaded beatmap.
    /// </summary>
    /// <param name="startTime">The range start time in milliseconds.</param>
    /// <param name="endTime">The range end time in milliseconds.</param>
    /// <param name="snapDivisor">The subdivision count per beat (for example `4` for quarter beats).</param>
    /// <returns>The timing ticks in the requested range</returns>
    public Model.TimingTicksResult TimingTicks(double startTime, double endTime, int snapDivisor) =>
        this.TimingTicks(new TimingTickSpanOptions { StartTime = startTime, EndTime = endTime, SnapDivisor = snapDivisor });

    /// <summary>
    /// Generate timing ticks over a span using the loaded beatmap.
    /// </summary>
    /// <param name="options">A runtime `Generator.timingTicks` request against the active beatmap.</param>
    /// <returns>The timing ticks in the requested range</returns>
    public Model.TimingTicksResult TimingTicks(TimingTickSpanOptions options) => api.TimingTicks(new Model.TimingTickSpanRequest(endTime: options.EndTime, snapDivisor: options.SnapDivisor, startTime: options.StartTime));

    /// <summary>
    /// Return the runtime's single world, or null when no world has been created yet.
    /// </summary>
    /// <returns>The runtime's world, or null</returns>
    public Model.OptionalWorldResult World() => api.World();
}
