#nullable disable
#pragma warning disable CS0108, CS0109, CS0114
using System;
using tochiRes.osbTK.Api;
using tochiRes.osbTK.Client;
using tochiRes.osbTK.Model;
using Model = tochiRes.osbTK.Model;
using WorldRuntime = global::tochiRes.osbTK.Client.Runtime.World;

namespace tochiRes.osbTK.Client.Base.Runtime;

/// <summary>
/// The abstract OsbClient `World` base client.
/// </summary>
public abstract class World : StoryboardObjectGenerator
{
    private readonly WorldAPI api;

    /// <summary>
    /// Creates a new abstract `World` base client.
    /// </summary>
    protected World(Configuration configuration, WorldAPI api, object value = null) : base(configuration, null, value)
    {
        ClientConfiguration = configuration;
        this.api = api;
        RawValue = value ?? new Model.World();
    }

    /// <summary>
    /// Select the active world camera: the active-command camera with the largest index.
    /// </summary>
    /// <returns>The active world camera selection</returns>
    public Model.ActiveItemResult ActiveCamera() =>
        this.ActiveCamera(new WorldTimeOptions {  });

    /// <summary>
    /// Select the active world camera: the active-command camera with the largest index.
    /// </summary>
    /// <param name="time">The query time in milliseconds (any time when omitted).</param>
    /// <returns>The active world camera selection</returns>
    public Model.ActiveItemResult ActiveCamera(double? time) =>
        this.ActiveCamera(new WorldTimeOptions { Time = time });

    /// <summary>
    /// Select the active world camera: the active-command camera with the largest index.
    /// </summary>
    /// <param name="options">A world active-selection query at a time.</param>
    /// <returns>The active world camera selection</returns>
    public Model.ActiveItemResult ActiveCamera(WorldTimeOptions options) => (new WorldAPI(ClientSessions.Transport(ClientConfiguration), ClientSessions.Transport(ClientConfiguration), ClientConfiguration)).ActiveCamera(new Model.WorldTimeRequest(time: options.Time, world: BindModel<Model.World>(this.RawValue)));

    /// <summary>
    /// Select the active world scene: the active-command scene with the largest index.
    /// </summary>
    /// <returns>The active world scene selection</returns>
    public Model.ActiveItemResult ActiveScene() =>
        this.ActiveScene(new WorldTimeOptions {  });

    /// <summary>
    /// Select the active world scene: the active-command scene with the largest index.
    /// </summary>
    /// <param name="time">The query time in milliseconds (any time when omitted).</param>
    /// <returns>The active world scene selection</returns>
    public Model.ActiveItemResult ActiveScene(double? time) =>
        this.ActiveScene(new WorldTimeOptions { Time = time });

    /// <summary>
    /// Select the active world scene: the active-command scene with the largest index.
    /// </summary>
    /// <param name="options">A world active-selection query at a time.</param>
    /// <returns>The active world scene selection</returns>
    public Model.ActiveItemResult ActiveScene(WorldTimeOptions options) => (new WorldAPI(ClientSessions.Transport(ClientConfiguration), ClientSessions.Transport(ClientConfiguration), ClientConfiguration)).ActiveScene(new Model.WorldTimeRequest(time: options.Time, world: BindModel<Model.World>(this.RawValue)));

    /// <summary>
    /// Select the active world timeline: the active-command timeline with the largest index.
    /// </summary>
    /// <returns>The active world timeline selection</returns>
    public Model.ActiveItemResult ActiveTimeline() =>
        this.ActiveTimeline(new WorldTimeOptions {  });

    /// <summary>
    /// Select the active world timeline: the active-command timeline with the largest index.
    /// </summary>
    /// <param name="time">The query time in milliseconds (any time when omitted).</param>
    /// <returns>The active world timeline selection</returns>
    public Model.ActiveItemResult ActiveTimeline(double? time) =>
        this.ActiveTimeline(new WorldTimeOptions { Time = time });

    /// <summary>
    /// Select the active world timeline: the active-command timeline with the largest index.
    /// </summary>
    /// <param name="options">A world active-selection query at a time.</param>
    /// <returns>The active world timeline selection</returns>
    public Model.ActiveItemResult ActiveTimeline(WorldTimeOptions options) => (new WorldAPI(ClientSessions.Transport(ClientConfiguration), ClientSessions.Transport(ClientConfiguration), ClientConfiguration)).ActiveTimeline(new Model.WorldTimeRequest(time: options.Time, world: BindModel<Model.World>(this.RawValue)));

    /// <summary>
    /// Add a 2D or 3D camera node to a world; cameras belong only to worlds and their clip ranges are covered by world space.
    /// </summary>
    /// <param name="camera">The camera to add.</param>
    /// <returns>The world with the camera added</returns>
    public WorldRuntime AddCamera(Model.SceneCameraValue camera) =>
        this.AddCamera(new WorldAddCameraOptions { Camera = camera });

    /// <summary>
    /// Add a 2D or 3D camera node to a world; cameras belong only to worlds and their clip ranges are covered by world space.
    /// </summary>
    /// <param name="options">Wire request for `World.addCamera` with its payload fields.</param>
    /// <returns>The world with the camera added</returns>
    public WorldRuntime AddCamera(WorldAddCameraOptions options) => (WorldRuntime)CreateValueClient("World", (new WorldAPI(ClientSessions.Transport(ClientConfiguration), ClientSessions.Transport(ClientConfiguration), ClientConfiguration)).AddCamera(new Model.WorldAddCameraRequest(camera: options.Camera, world: BindModel<Model.World>(this.RawValue))));

    /// <summary>
    /// Add a 2D or 3D scene to a world; scenes may only belong to worlds and timelines.
    /// </summary>
    /// <param name="scene">The scene to add.</param>
    /// <returns>The world with the scene added</returns>
    public WorldRuntime AddScene(Model.Scene scene) =>
        this.AddScene(new WorldAddSceneOptions { Scene = scene });

    /// <summary>
    /// Add a 2D or 3D scene to a world; scenes may only belong to worlds and timelines.
    /// </summary>
    /// <param name="options">Wire request for `World.addScene` with its payload fields.</param>
    /// <returns>The world with the scene added</returns>
    public WorldRuntime AddScene(WorldAddSceneOptions options) => (WorldRuntime)CreateValueClient("World", (new WorldAPI(ClientSessions.Transport(ClientConfiguration), ClientSessions.Transport(ClientConfiguration), ClientConfiguration)).AddScene(new Model.WorldAddSceneRequest(scene: options.Scene, world: BindModel<Model.World>(this.RawValue))));

    /// <summary>
    /// Add a timeline context to a world; timelines may only belong to worlds and scenes.
    /// </summary>
    /// <param name="timeline">The timeline to add.</param>
    /// <returns>The world with the timeline added</returns>
    public WorldRuntime AddTimeline(Model.TimelineContext timeline) =>
        this.AddTimeline(new WorldAddTimelineOptions { Timeline = timeline });

    /// <summary>
    /// Add a timeline context to a world; timelines may only belong to worlds and scenes.
    /// </summary>
    /// <param name="options">Wire request for `World.addTimeline` with its payload fields.</param>
    /// <returns>The world with the timeline added</returns>
    public WorldRuntime AddTimeline(WorldAddTimelineOptions options) => (WorldRuntime)CreateValueClient("World", (new WorldAPI(ClientSessions.Transport(ClientConfiguration), ClientSessions.Transport(ClientConfiguration), ClientConfiguration)).AddTimeline(new Model.WorldAddTimelineRequest(timeline: options.Timeline, world: BindModel<Model.World>(this.RawValue))));

    /// <summary>
    /// Sample world-space depth-of-field opacity and blur for a camera distance.
    /// </summary>
    /// <param name="distance">The distance in world units.</param>
    /// <returns>The world-space DOF sample</returns>
    public Model.WorldDofResult DofAt(double distance) =>
        this.DofAt(new WorldDistanceOptions { Distance = distance });

    /// <summary>
    /// Sample world-space depth-of-field opacity and blur for a camera distance.
    /// </summary>
    /// <param name="options">A world distance query (LOD/DOF).</param>
    /// <returns>The world-space DOF sample</returns>
    public Model.WorldDofResult DofAt(WorldDistanceOptions options) => (new WorldAPI(ClientSessions.Transport(ClientConfiguration), ClientSessions.Transport(ClientConfiguration), ClientConfiguration)).DofAt(new Model.WorldDistanceRequest(distance: options.Distance, world: BindModel<Model.World>(this.RawValue)));

    /// <summary>
    /// Bake a world's active scene or world elements through its active camera and world space into a storyboard model.
    /// </summary>
    /// <returns>The baked storyboard model</returns>
    public Model.Storyboard Generate() =>
        this.Generate(new WorldGenerateOptions {  });

    /// <summary>
    /// Bake a world's active scene or world elements through its active camera and world space into a storyboard model.
    /// </summary>
    /// <param name="options">The bake options.</param>
    /// <returns>The baked storyboard model</returns>
    public Model.Storyboard Generate(Model.BakeOptions options) =>
        this.Generate(new WorldGenerateOptions { Options = options });

    /// <summary>
    /// Bake a world's active scene or world elements through its active camera and world space into a storyboard model.
    /// </summary>
    /// <param name="options">Wire request for `World.generate` with its payload fields.</param>
    /// <returns>The baked storyboard model</returns>
    public Model.Storyboard Generate(WorldGenerateOptions options) => (new WorldAPI(ClientSessions.Transport(ClientConfiguration), ClientSessions.Transport(ClientConfiguration), ClientConfiguration)).Generate(new Model.WorldGenerateRequest(options: options.Options, world: BindModel<Model.World>(this.RawValue)));

    /// <summary>
    /// Select the world-space LOD level for a distance in world units.
    /// </summary>
    /// <param name="distance">The distance in world units.</param>
    /// <returns>The selected LOD level and detail scale</returns>
    public Model.LodSampleResult LodAt(double distance) =>
        this.LodAt(new WorldDistanceOptions { Distance = distance });

    /// <summary>
    /// Select the world-space LOD level for a distance in world units.
    /// </summary>
    /// <param name="options">A world distance query (LOD/DOF).</param>
    /// <returns>The selected LOD level and detail scale</returns>
    public Model.LodSampleResult LodAt(WorldDistanceOptions options) => (new WorldAPI(ClientSessions.Transport(ClientConfiguration), ClientSessions.Transport(ClientConfiguration), ClientConfiguration)).LodAt(new Model.WorldDistanceRequest(distance: options.Distance, world: BindModel<Model.World>(this.RawValue)));

    /// <summary>
    /// Resolve the world's initial space, camera clip defaults, DOF defaults and LOD thresholds; the world clip range always covers the world's hosted camera clips.
    /// </summary>
    /// <returns>The resolved world space</returns>
    public Model.WorldSpaceResult Space() => (new WorldAPI(ClientSessions.Transport(ClientConfiguration), ClientSessions.Transport(ClientConfiguration), ClientConfiguration)).Space(new Model.WorldRequest(world: BindModel<Model.World>(this.RawValue)));

    /// <summary>
    /// Return the keyframed time span across a world's scenes, cameras, timelines and world elements.
    /// </summary>
    /// <returns>The world's keyframed span</returns>
    public Model.TimeRangeResult TimeRange() => (new WorldAPI(ClientSessions.Transport(ClientConfiguration), ClientSessions.Transport(ClientConfiguration), ClientConfiguration)).TimeRange(new Model.WorldRequest(world: BindModel<Model.World>(this.RawValue)));
}
