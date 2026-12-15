#nullable disable
using System;
using tochiRes.osbTK.Api;
using tochiRes.osbTK.Client;
using tochiRes.osbTK.Model;
using Model = tochiRes.osbTK.Model;


namespace tochiRes.osbTK.Client.Base.Runtime;

/// <summary>
/// The abstract OsbClient `World` base client.
/// </summary>
public abstract class World : IDisposable
{
    private readonly WorldAPI api;

    /// <summary>
    /// Creates a new abstract `World` base client.
    /// </summary>
    protected World(WorldAPI api)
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
    /// Select the active world camera: the active-command camera with the largest index.
    /// </summary>
    /// <param name="World">The world to inspect.</param>
    /// <returns>The active world camera selection</returns>
    public Model.ActiveItemResult ActiveCamera(Model.WorldInput World) =>
        this.ActiveCamera(new WorldTimeOptions { World = World });

    /// <summary>
    /// Select the active world camera: the active-command camera with the largest index.
    /// </summary>
    /// <param name="World">The world to inspect.</param>
    /// <param name="Time">The query time in milliseconds (any time when omitted).</param>
    /// <returns>The active world camera selection</returns>
    public Model.ActiveItemResult ActiveCamera(Model.WorldInput World, double? Time) =>
        this.ActiveCamera(new WorldTimeOptions { World = World, Time = Time });

    /// <summary>
    /// Select the active world camera: the active-command camera with the largest index.
    /// </summary>
    /// <param name="options">A world active-selection query at a time.</param>
    /// <returns>The active world camera selection</returns>
    public Model.ActiveItemResult ActiveCamera(WorldTimeOptions options) => api.ActiveCamera(new Model.WorldTimeRequest(options.Time, options.World));

    /// <summary>
    /// Select the active world scene: the active-command scene with the largest index.
    /// </summary>
    /// <param name="World">The world to inspect.</param>
    /// <returns>The active world scene selection</returns>
    public Model.ActiveItemResult ActiveScene(Model.WorldInput World) =>
        this.ActiveScene(new WorldTimeOptions { World = World });

    /// <summary>
    /// Select the active world scene: the active-command scene with the largest index.
    /// </summary>
    /// <param name="World">The world to inspect.</param>
    /// <param name="Time">The query time in milliseconds (any time when omitted).</param>
    /// <returns>The active world scene selection</returns>
    public Model.ActiveItemResult ActiveScene(Model.WorldInput World, double? Time) =>
        this.ActiveScene(new WorldTimeOptions { World = World, Time = Time });

    /// <summary>
    /// Select the active world scene: the active-command scene with the largest index.
    /// </summary>
    /// <param name="options">A world active-selection query at a time.</param>
    /// <returns>The active world scene selection</returns>
    public Model.ActiveItemResult ActiveScene(WorldTimeOptions options) => api.ActiveScene(new Model.WorldTimeRequest(options.Time, options.World));

    /// <summary>
    /// Select the active world timeline: the active-command timeline with the largest index.
    /// </summary>
    /// <param name="World">The world to inspect.</param>
    /// <returns>The active world timeline selection</returns>
    public Model.ActiveItemResult ActiveTimeline(Model.WorldInput World) =>
        this.ActiveTimeline(new WorldTimeOptions { World = World });

    /// <summary>
    /// Select the active world timeline: the active-command timeline with the largest index.
    /// </summary>
    /// <param name="World">The world to inspect.</param>
    /// <param name="Time">The query time in milliseconds (any time when omitted).</param>
    /// <returns>The active world timeline selection</returns>
    public Model.ActiveItemResult ActiveTimeline(Model.WorldInput World, double? Time) =>
        this.ActiveTimeline(new WorldTimeOptions { World = World, Time = Time });

    /// <summary>
    /// Select the active world timeline: the active-command timeline with the largest index.
    /// </summary>
    /// <param name="options">A world active-selection query at a time.</param>
    /// <returns>The active world timeline selection</returns>
    public Model.ActiveItemResult ActiveTimeline(WorldTimeOptions options) => api.ActiveTimeline(new Model.WorldTimeRequest(options.Time, options.World));

    /// <summary>
    /// Add a 2D or 3D camera node to a world; cameras may only belong to worlds, scenes and timelines.
    /// </summary>
    /// <param name="Camera">The camera to add.</param>
    /// <param name="World">The world to update.</param>
    /// <returns>The world with the camera added</returns>
    public Model.WorldInput AddCamera(Model.SceneCameraValue Camera, Model.WorldInput World) =>
        this.AddCamera(new WorldAddCameraOptions { Camera = Camera, World = World });

    /// <summary>
    /// Add a 2D or 3D camera node to a world; cameras may only belong to worlds, scenes and timelines.
    /// </summary>
    /// <param name="options">Wire request for `World.addCamera` with its payload fields.</param>
    /// <returns>The world with the camera added</returns>
    public Model.WorldInput AddCamera(WorldAddCameraOptions options) => api.AddCamera(new Model.WorldAddCameraRequest(options.Camera, options.World));

    /// <summary>
    /// Add a 2D or 3D scene to a world; scenes may only belong to worlds and timelines.
    /// </summary>
    /// <param name="Scene">The scene to add.</param>
    /// <param name="World">The world to update.</param>
    /// <returns>The world with the scene added</returns>
    public Model.WorldInput AddScene(Model.SceneInput Scene, Model.WorldInput World) =>
        this.AddScene(new WorldAddSceneOptions { Scene = Scene, World = World });

    /// <summary>
    /// Add a 2D or 3D scene to a world; scenes may only belong to worlds and timelines.
    /// </summary>
    /// <param name="options">Wire request for `World.addScene` with its payload fields.</param>
    /// <returns>The world with the scene added</returns>
    public Model.WorldInput AddScene(WorldAddSceneOptions options) => api.AddScene(new Model.WorldAddSceneRequest(options.Scene, options.World));

    /// <summary>
    /// Add a timeline context to a world; timelines may only belong to worlds and scenes.
    /// </summary>
    /// <param name="Timeline">The timeline to add.</param>
    /// <param name="World">The world to update.</param>
    /// <returns>The world with the timeline added</returns>
    public Model.WorldInput AddTimeline(Model.TimelineContextInput Timeline, Model.WorldInput World) =>
        this.AddTimeline(new WorldAddTimelineOptions { Timeline = Timeline, World = World });

    /// <summary>
    /// Add a timeline context to a world; timelines may only belong to worlds and scenes.
    /// </summary>
    /// <param name="options">Wire request for `World.addTimeline` with its payload fields.</param>
    /// <returns>The world with the timeline added</returns>
    public Model.WorldInput AddTimeline(WorldAddTimelineOptions options) => api.AddTimeline(new Model.WorldAddTimelineRequest(options.Timeline, options.World));

    /// <summary>
    /// Create an empty world value with its default 10x-50x scene-space configuration.
    /// </summary>
    /// <returns>The new world value</returns>
    public Model.WorldInput Create() =>
        this.Create(new WorldCreateOptions {  });

    /// <summary>
    /// Create an empty world value with its default 10x-50x scene-space configuration.
    /// </summary>
    /// <param name="Kind">Optionally create an initial empty scene of this dimension in the world.</param>
    /// <returns>The new world value</returns>
    public Model.WorldInput Create(Model.SceneKind? Kind) =>
        this.Create(new WorldCreateOptions { Kind = Kind });

    /// <summary>
    /// Create an empty world value with its default 10x-50x scene-space configuration.
    /// </summary>
    /// <param name="Kind">Optionally create an initial empty scene of this dimension in the world.</param>
    /// <param name="Name">An optional label for the world.</param>
    /// <returns>The new world value</returns>
    public Model.WorldInput Create(Model.SceneKind? Kind, string Name) =>
        this.Create(new WorldCreateOptions { Kind = Kind, Name = Name });

    /// <summary>
    /// Create an empty world value with its default 10x-50x scene-space configuration.
    /// </summary>
    /// <param name="Kind">Optionally create an initial empty scene of this dimension in the world.</param>
    /// <param name="Name">An optional label for the world.</param>
    /// <param name="Space">The world space configuration.</param>
    /// <returns>The new world value</returns>
    public Model.WorldInput Create(Model.SceneKind? Kind, string Name, Model.WorldSpaceInput Space) =>
        this.Create(new WorldCreateOptions { Kind = Kind, Name = Name, Space = Space });

    /// <summary>
    /// Create an empty world value with its default 10x-50x scene-space configuration.
    /// </summary>
    /// <param name="options">Wire request for `World.create` / `Generator.createWorld` with its payload fields.</param>
    /// <returns>The new world value</returns>
    public Model.WorldInput Create(WorldCreateOptions options) => api.Create(new Model.WorldCreateRequest(options.Kind, options.Name, options.Space));

    /// <summary>
    /// Sample world-space depth-of-field opacity and blur for a camera distance.
    /// </summary>
    /// <param name="Distance">The distance in world units.</param>
    /// <param name="World">The world to inspect.</param>
    /// <returns>The world-space DOF sample</returns>
    public Model.WorldDofResult DofAt(double Distance, Model.WorldInput World) =>
        this.DofAt(new WorldDistanceOptions { Distance = Distance, World = World });

    /// <summary>
    /// Sample world-space depth-of-field opacity and blur for a camera distance.
    /// </summary>
    /// <param name="options">A world distance query (LOD/DOF).</param>
    /// <returns>The world-space DOF sample</returns>
    public Model.WorldDofResult DofAt(WorldDistanceOptions options) => api.DofAt(new Model.WorldDistanceRequest(options.Distance, options.World));

    /// <summary>
    /// Bake a world's active scenes and cameras through its world space into a storyboard model.
    /// </summary>
    /// <param name="World">The world to bake.</param>
    /// <returns>The baked storyboard model</returns>
    public Model.Storyboard Generate(Model.WorldInput World) =>
        this.Generate(new WorldGenerateOptions { World = World });

    /// <summary>
    /// Bake a world's active scenes and cameras through its world space into a storyboard model.
    /// </summary>
    /// <param name="World">The world to bake.</param>
    /// <param name="Options">The bake options.</param>
    /// <returns>The baked storyboard model</returns>
    public Model.Storyboard Generate(Model.WorldInput World, Model.BakeOptionsInput Options) =>
        this.Generate(new WorldGenerateOptions { World = World, Options = Options });

    /// <summary>
    /// Bake a world's active scenes and cameras through its world space into a storyboard model.
    /// </summary>
    /// <param name="options">Wire request for `World.generate` with its payload fields.</param>
    /// <returns>The baked storyboard model</returns>
    public Model.Storyboard Generate(WorldGenerateOptions options) => api.Generate(new Model.WorldGenerateRequest(options.Options, options.World));

    /// <summary>
    /// Select the world-space LOD level for a distance in world units.
    /// </summary>
    /// <param name="Distance">The distance in world units.</param>
    /// <param name="World">The world to inspect.</param>
    /// <returns>The selected LOD level and detail scale</returns>
    public Model.LodSampleResult LodAt(double Distance, Model.WorldInput World) =>
        this.LodAt(new WorldDistanceOptions { Distance = Distance, World = World });

    /// <summary>
    /// Select the world-space LOD level for a distance in world units.
    /// </summary>
    /// <param name="options">A world distance query (LOD/DOF).</param>
    /// <returns>The selected LOD level and detail scale</returns>
    public Model.LodSampleResult LodAt(WorldDistanceOptions options) => api.LodAt(new Model.WorldDistanceRequest(options.Distance, options.World));

    /// <summary>
    /// Resolve the world's initial space, camera clip defaults, DOF defaults and LOD thresholds.
    /// </summary>
    /// <param name="World">The world to inspect.</param>
    /// <returns>The resolved world space</returns>
    public Model.WorldSpaceResult Space(Model.WorldInput World) =>
        this.Space(new WorldOptions { World = World });

    /// <summary>
    /// Resolve the world's initial space, camera clip defaults, DOF defaults and LOD thresholds.
    /// </summary>
    /// <param name="options">A world inspection request.</param>
    /// <returns>The resolved world space</returns>
    public Model.WorldSpaceResult Space(WorldOptions options) => api.Space(new Model.WorldRequest(options.World));

    /// <summary>
    /// Return the keyframed time span across a world's scenes, cameras and timelines.
    /// </summary>
    /// <param name="World">The world to inspect.</param>
    /// <returns>The world's keyframed span</returns>
    public Model.TimeRangeResult TimeRange(Model.WorldInput World) =>
        this.TimeRange(new WorldOptions { World = World });

    /// <summary>
    /// Return the keyframed time span across a world's scenes, cameras and timelines.
    /// </summary>
    /// <param name="options">A world inspection request.</param>
    /// <returns>The world's keyframed span</returns>
    public Model.TimeRangeResult TimeRange(WorldOptions options) => api.TimeRange(new Model.WorldRequest(options.World));
}
