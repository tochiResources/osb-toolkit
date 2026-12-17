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
public abstract class World : IDisposable
{
    private readonly WorldAPI api;
    /// <summary>The bound runtime value model.</summary>
    protected object RawValue { get; set; }

    /// <summary>
    /// Creates a new abstract `World` base client.
    /// </summary>
    protected World(Configuration configuration, WorldAPI api, object value = null)
    {
        ClientConfiguration = configuration;
        this.api = api;
        RawValue = value ?? new Model.World();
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

    /// <summary>Wraps a runtime value factory result as its public client.</summary>
    protected virtual object CreateValueClient(string tag, object value) => value;

    /// <summary>Coerces the bound value model to a generated request property model.</summary>
    protected static T BindModel<T>(object value)
    {
        if (value is T model)
        {
            return model;
        }
        return global::Newtonsoft.Json.JsonConvert.DeserializeObject<T>(
            global::Newtonsoft.Json.JsonConvert.SerializeObject(value),
            new global::Newtonsoft.Json.JsonSerializerSettings
            {
                NullValueHandling = global::Newtonsoft.Json.NullValueHandling.Ignore,
            });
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
    /// <param name="Time">The query time in milliseconds (any time when omitted).</param>
    /// <returns>The active world camera selection</returns>
    public Model.ActiveItemResult ActiveCamera(double? Time) =>
        this.ActiveCamera(new WorldTimeOptions { Time = Time });

    /// <summary>
    /// Select the active world camera: the active-command camera with the largest index.
    /// </summary>
    /// <param name="options">A world active-selection query at a time.</param>
    /// <returns>The active world camera selection</returns>
    public Model.ActiveItemResult ActiveCamera(WorldTimeOptions options) => (new WorldAPI(ClientSessions.Transport(ClientConfiguration), ClientSessions.Transport(ClientConfiguration), ClientConfiguration)).ActiveCamera(new Model.WorldTimeRequest(options.Time, BindModel<Model.World>(this.RawValue)));

    /// <summary>
    /// Select the active world scene: the active-command scene with the largest index.
    /// </summary>
    /// <returns>The active world scene selection</returns>
    public Model.ActiveItemResult ActiveScene() =>
        this.ActiveScene(new WorldTimeOptions {  });

    /// <summary>
    /// Select the active world scene: the active-command scene with the largest index.
    /// </summary>
    /// <param name="Time">The query time in milliseconds (any time when omitted).</param>
    /// <returns>The active world scene selection</returns>
    public Model.ActiveItemResult ActiveScene(double? Time) =>
        this.ActiveScene(new WorldTimeOptions { Time = Time });

    /// <summary>
    /// Select the active world scene: the active-command scene with the largest index.
    /// </summary>
    /// <param name="options">A world active-selection query at a time.</param>
    /// <returns>The active world scene selection</returns>
    public Model.ActiveItemResult ActiveScene(WorldTimeOptions options) => (new WorldAPI(ClientSessions.Transport(ClientConfiguration), ClientSessions.Transport(ClientConfiguration), ClientConfiguration)).ActiveScene(new Model.WorldTimeRequest(options.Time, BindModel<Model.World>(this.RawValue)));

    /// <summary>
    /// Select the active world timeline: the active-command timeline with the largest index.
    /// </summary>
    /// <returns>The active world timeline selection</returns>
    public Model.ActiveItemResult ActiveTimeline() =>
        this.ActiveTimeline(new WorldTimeOptions {  });

    /// <summary>
    /// Select the active world timeline: the active-command timeline with the largest index.
    /// </summary>
    /// <param name="Time">The query time in milliseconds (any time when omitted).</param>
    /// <returns>The active world timeline selection</returns>
    public Model.ActiveItemResult ActiveTimeline(double? Time) =>
        this.ActiveTimeline(new WorldTimeOptions { Time = Time });

    /// <summary>
    /// Select the active world timeline: the active-command timeline with the largest index.
    /// </summary>
    /// <param name="options">A world active-selection query at a time.</param>
    /// <returns>The active world timeline selection</returns>
    public Model.ActiveItemResult ActiveTimeline(WorldTimeOptions options) => (new WorldAPI(ClientSessions.Transport(ClientConfiguration), ClientSessions.Transport(ClientConfiguration), ClientConfiguration)).ActiveTimeline(new Model.WorldTimeRequest(options.Time, BindModel<Model.World>(this.RawValue)));

    /// <summary>
    /// Add a 2D or 3D camera node to a world; cameras belong only to worlds and their clip ranges are covered by world space.
    /// </summary>
    /// <param name="Camera">The camera to add.</param>
    /// <returns>The world with the camera added</returns>
    public WorldRuntime AddCamera(Model.SceneCameraValue Camera) =>
        this.AddCamera(new WorldAddCameraOptions { Camera = Camera });

    /// <summary>
    /// Add a 2D or 3D camera node to a world; cameras belong only to worlds and their clip ranges are covered by world space.
    /// </summary>
    /// <param name="options">Wire request for `World.addCamera` with its payload fields.</param>
    /// <returns>The world with the camera added</returns>
    public WorldRuntime AddCamera(WorldAddCameraOptions options) => (WorldRuntime)CreateValueClient("World", (new WorldAPI(ClientSessions.Transport(ClientConfiguration), ClientSessions.Transport(ClientConfiguration), ClientConfiguration)).AddCamera(new Model.WorldAddCameraRequest(options.Camera, BindModel<Model.World>(this.RawValue))));

    /// <summary>
    /// Add a 2D or 3D scene to a world; scenes may only belong to worlds and timelines.
    /// </summary>
    /// <param name="Scene">The scene to add.</param>
    /// <returns>The world with the scene added</returns>
    public WorldRuntime AddScene(Model.Scene Scene) =>
        this.AddScene(new WorldAddSceneOptions { Scene = Scene });

    /// <summary>
    /// Add a 2D or 3D scene to a world; scenes may only belong to worlds and timelines.
    /// </summary>
    /// <param name="options">Wire request for `World.addScene` with its payload fields.</param>
    /// <returns>The world with the scene added</returns>
    public WorldRuntime AddScene(WorldAddSceneOptions options) => (WorldRuntime)CreateValueClient("World", (new WorldAPI(ClientSessions.Transport(ClientConfiguration), ClientSessions.Transport(ClientConfiguration), ClientConfiguration)).AddScene(new Model.WorldAddSceneRequest(options.Scene, BindModel<Model.World>(this.RawValue))));

    /// <summary>
    /// Add a timeline context to a world; timelines may only belong to worlds and scenes.
    /// </summary>
    /// <param name="Timeline">The timeline to add.</param>
    /// <returns>The world with the timeline added</returns>
    public WorldRuntime AddTimeline(Model.TimelineContext Timeline) =>
        this.AddTimeline(new WorldAddTimelineOptions { Timeline = Timeline });

    /// <summary>
    /// Add a timeline context to a world; timelines may only belong to worlds and scenes.
    /// </summary>
    /// <param name="options">Wire request for `World.addTimeline` with its payload fields.</param>
    /// <returns>The world with the timeline added</returns>
    public WorldRuntime AddTimeline(WorldAddTimelineOptions options) => (WorldRuntime)CreateValueClient("World", (new WorldAPI(ClientSessions.Transport(ClientConfiguration), ClientSessions.Transport(ClientConfiguration), ClientConfiguration)).AddTimeline(new Model.WorldAddTimelineRequest(options.Timeline, BindModel<Model.World>(this.RawValue))));

    /// <summary>
    /// Create an empty world value with its default 20x scene-space configuration (configurable 10x-50x), unbounded explicit world size and a node transform for elements in the world.
    /// </summary>
    /// <returns>The new world value</returns>
    public WorldRuntime Create() =>
        this.Create(new WorldCreateOptions {  });

    /// <summary>
    /// Create an empty world value with its default 20x scene-space configuration (configurable 10x-50x), unbounded explicit world size and a node transform for elements in the world.
    /// </summary>
    /// <param name="Children">Top-level nodes hosted by the world; they inherit the world node transform.</param>
    /// <returns>The new world value</returns>
    public WorldRuntime Create(List<Model.Node3d> Children) =>
        this.Create(new WorldCreateOptions { Children = Children });

    /// <summary>
    /// Create an empty world value with its default 20x scene-space configuration (configurable 10x-50x), unbounded explicit world size and a node transform for elements in the world.
    /// </summary>
    /// <param name="Children">Top-level nodes hosted by the world; they inherit the world node transform.</param>
    /// <param name="Color">World-root tint keyframes applied to elements in the world.</param>
    /// <returns>The new world value</returns>
    public WorldRuntime Create(List<Model.Node3d> Children, List<Model.Keyframe4> Color) =>
        this.Create(new WorldCreateOptions { Children = Children, Color = Color });

    /// <summary>
    /// Create an empty world value with its default 20x scene-space configuration (configurable 10x-50x), unbounded explicit world size and a node transform for elements in the world.
    /// </summary>
    /// <param name="Children">Top-level nodes hosted by the world; they inherit the world node transform.</param>
    /// <param name="Color">World-root tint keyframes applied to elements in the world.</param>
    /// <param name="Kind">Optionally create an initial empty scene of this dimension in the world.</param>
    /// <returns>The new world value</returns>
    public WorldRuntime Create(List<Model.Node3d> Children, List<Model.Keyframe4> Color, Model.DimensionKind? Kind) =>
        this.Create(new WorldCreateOptions { Children = Children, Color = Color, Kind = Kind });

    /// <summary>
    /// Create an empty world value with its default 20x scene-space configuration (configurable 10x-50x), unbounded explicit world size and a node transform for elements in the world.
    /// </summary>
    /// <param name="Children">Top-level nodes hosted by the world; they inherit the world node transform.</param>
    /// <param name="Color">World-root tint keyframes applied to elements in the world.</param>
    /// <param name="Kind">Optionally create an initial empty scene of this dimension in the world.</param>
    /// <param name="Name">An optional label for the world.</param>
    /// <returns>The new world value</returns>
    public WorldRuntime Create(List<Model.Node3d> Children, List<Model.Keyframe4> Color, Model.DimensionKind? Kind, string Name) =>
        this.Create(new WorldCreateOptions { Children = Children, Color = Color, Kind = Kind, Name = Name });

    /// <summary>
    /// Create an empty world value with its default 20x scene-space configuration (configurable 10x-50x), unbounded explicit world size and a node transform for elements in the world.
    /// </summary>
    /// <param name="Children">Top-level nodes hosted by the world; they inherit the world node transform.</param>
    /// <param name="Color">World-root tint keyframes applied to elements in the world.</param>
    /// <param name="Kind">Optionally create an initial empty scene of this dimension in the world.</param>
    /// <param name="Name">An optional label for the world.</param>
    /// <param name="Opacity">World-root opacity keyframes applied to elements in the world.</param>
    /// <returns>The new world value</returns>
    public WorldRuntime Create(List<Model.Node3d> Children, List<Model.Keyframe4> Color, Model.DimensionKind? Kind, string Name, List<Model.Keyframe1> Opacity) =>
        this.Create(new WorldCreateOptions { Children = Children, Color = Color, Kind = Kind, Name = Name, Opacity = Opacity });

    /// <summary>
    /// Create an empty world value with its default 20x scene-space configuration (configurable 10x-50x), unbounded explicit world size and a node transform for elements in the world.
    /// </summary>
    /// <param name="Children">Top-level nodes hosted by the world; they inherit the world node transform.</param>
    /// <param name="Color">World-root tint keyframes applied to elements in the world.</param>
    /// <param name="Kind">Optionally create an initial empty scene of this dimension in the world.</param>
    /// <param name="Name">An optional label for the world.</param>
    /// <param name="Opacity">World-root opacity keyframes applied to elements in the world.</param>
    /// <param name="Orientation">World-root quaternion rotation keyframes `[x, y, z, w]` applied to elements in the world.</param>
    /// <returns>The new world value</returns>
    public WorldRuntime Create(List<Model.Node3d> Children, List<Model.Keyframe4> Color, Model.DimensionKind? Kind, string Name, List<Model.Keyframe1> Opacity, List<Model.Keyframe4> Orientation) =>
        this.Create(new WorldCreateOptions { Children = Children, Color = Color, Kind = Kind, Name = Name, Opacity = Opacity, Orientation = Orientation });

    /// <summary>
    /// Create an empty world value with its default 20x scene-space configuration (configurable 10x-50x), unbounded explicit world size and a node transform for elements in the world.
    /// </summary>
    /// <param name="Children">Top-level nodes hosted by the world; they inherit the world node transform.</param>
    /// <param name="Color">World-root tint keyframes applied to elements in the world.</param>
    /// <param name="Kind">Optionally create an initial empty scene of this dimension in the world.</param>
    /// <param name="Name">An optional label for the world.</param>
    /// <param name="Opacity">World-root opacity keyframes applied to elements in the world.</param>
    /// <param name="Orientation">World-root quaternion rotation keyframes `[x, y, z, w]` applied to elements in the world.</param>
    /// <param name="Pivot">World-root pivot keyframes applied to elements in the world.</param>
    /// <returns>The new world value</returns>
    public WorldRuntime Create(List<Model.Node3d> Children, List<Model.Keyframe4> Color, Model.DimensionKind? Kind, string Name, List<Model.Keyframe1> Opacity, List<Model.Keyframe4> Orientation, List<Model.Keyframe3> Pivot) =>
        this.Create(new WorldCreateOptions { Children = Children, Color = Color, Kind = Kind, Name = Name, Opacity = Opacity, Orientation = Orientation, Pivot = Pivot });

    /// <summary>
    /// Create an empty world value with its default 20x scene-space configuration (configurable 10x-50x), unbounded explicit world size and a node transform for elements in the world.
    /// </summary>
    /// <param name="Children">Top-level nodes hosted by the world; they inherit the world node transform.</param>
    /// <param name="Color">World-root tint keyframes applied to elements in the world.</param>
    /// <param name="Kind">Optionally create an initial empty scene of this dimension in the world.</param>
    /// <param name="Name">An optional label for the world.</param>
    /// <param name="Opacity">World-root opacity keyframes applied to elements in the world.</param>
    /// <param name="Orientation">World-root quaternion rotation keyframes `[x, y, z, w]` applied to elements in the world.</param>
    /// <param name="Pivot">World-root pivot keyframes applied to elements in the world.</param>
    /// <param name="Position">World-root position keyframes applied to elements in the world.</param>
    /// <returns>The new world value</returns>
    public WorldRuntime Create(List<Model.Node3d> Children, List<Model.Keyframe4> Color, Model.DimensionKind? Kind, string Name, List<Model.Keyframe1> Opacity, List<Model.Keyframe4> Orientation, List<Model.Keyframe3> Pivot, List<Model.Keyframe3> Position) =>
        this.Create(new WorldCreateOptions { Children = Children, Color = Color, Kind = Kind, Name = Name, Opacity = Opacity, Orientation = Orientation, Pivot = Pivot, Position = Position });

    /// <summary>
    /// Create an empty world value with its default 20x scene-space configuration (configurable 10x-50x), unbounded explicit world size and a node transform for elements in the world.
    /// </summary>
    /// <param name="Children">Top-level nodes hosted by the world; they inherit the world node transform.</param>
    /// <param name="Color">World-root tint keyframes applied to elements in the world.</param>
    /// <param name="Kind">Optionally create an initial empty scene of this dimension in the world.</param>
    /// <param name="Name">An optional label for the world.</param>
    /// <param name="Opacity">World-root opacity keyframes applied to elements in the world.</param>
    /// <param name="Orientation">World-root quaternion rotation keyframes `[x, y, z, w]` applied to elements in the world.</param>
    /// <param name="Pivot">World-root pivot keyframes applied to elements in the world.</param>
    /// <param name="Position">World-root position keyframes applied to elements in the world.</param>
    /// <param name="Rotation">World-root Euler rotation keyframes in radians applied to elements in the world.</param>
    /// <returns>The new world value</returns>
    public WorldRuntime Create(List<Model.Node3d> Children, List<Model.Keyframe4> Color, Model.DimensionKind? Kind, string Name, List<Model.Keyframe1> Opacity, List<Model.Keyframe4> Orientation, List<Model.Keyframe3> Pivot, List<Model.Keyframe3> Position, List<Model.Keyframe3> Rotation) =>
        this.Create(new WorldCreateOptions { Children = Children, Color = Color, Kind = Kind, Name = Name, Opacity = Opacity, Orientation = Orientation, Pivot = Pivot, Position = Position, Rotation = Rotation });

    /// <summary>
    /// Create an empty world value with its default 20x scene-space configuration (configurable 10x-50x), unbounded explicit world size and a node transform for elements in the world.
    /// </summary>
    /// <param name="Children">Top-level nodes hosted by the world; they inherit the world node transform.</param>
    /// <param name="Color">World-root tint keyframes applied to elements in the world.</param>
    /// <param name="Kind">Optionally create an initial empty scene of this dimension in the world.</param>
    /// <param name="Name">An optional label for the world.</param>
    /// <param name="Opacity">World-root opacity keyframes applied to elements in the world.</param>
    /// <param name="Orientation">World-root quaternion rotation keyframes `[x, y, z, w]` applied to elements in the world.</param>
    /// <param name="Pivot">World-root pivot keyframes applied to elements in the world.</param>
    /// <param name="Position">World-root position keyframes applied to elements in the world.</param>
    /// <param name="Rotation">World-root Euler rotation keyframes in radians applied to elements in the world.</param>
    /// <param name="RotationX">World-root X-axis rotation keyframes applied to elements in the world.</param>
    /// <returns>The new world value</returns>
    public WorldRuntime Create(List<Model.Node3d> Children, List<Model.Keyframe4> Color, Model.DimensionKind? Kind, string Name, List<Model.Keyframe1> Opacity, List<Model.Keyframe4> Orientation, List<Model.Keyframe3> Pivot, List<Model.Keyframe3> Position, List<Model.Keyframe3> Rotation, List<Model.Keyframe1> RotationX) =>
        this.Create(new WorldCreateOptions { Children = Children, Color = Color, Kind = Kind, Name = Name, Opacity = Opacity, Orientation = Orientation, Pivot = Pivot, Position = Position, Rotation = Rotation, RotationX = RotationX });

    /// <summary>
    /// Create an empty world value with its default 20x scene-space configuration (configurable 10x-50x), unbounded explicit world size and a node transform for elements in the world.
    /// </summary>
    /// <param name="Children">Top-level nodes hosted by the world; they inherit the world node transform.</param>
    /// <param name="Color">World-root tint keyframes applied to elements in the world.</param>
    /// <param name="Kind">Optionally create an initial empty scene of this dimension in the world.</param>
    /// <param name="Name">An optional label for the world.</param>
    /// <param name="Opacity">World-root opacity keyframes applied to elements in the world.</param>
    /// <param name="Orientation">World-root quaternion rotation keyframes `[x, y, z, w]` applied to elements in the world.</param>
    /// <param name="Pivot">World-root pivot keyframes applied to elements in the world.</param>
    /// <param name="Position">World-root position keyframes applied to elements in the world.</param>
    /// <param name="Rotation">World-root Euler rotation keyframes in radians applied to elements in the world.</param>
    /// <param name="RotationX">World-root X-axis rotation keyframes applied to elements in the world.</param>
    /// <param name="RotationY">World-root Y-axis rotation keyframes applied to elements in the world.</param>
    /// <returns>The new world value</returns>
    public WorldRuntime Create(List<Model.Node3d> Children, List<Model.Keyframe4> Color, Model.DimensionKind? Kind, string Name, List<Model.Keyframe1> Opacity, List<Model.Keyframe4> Orientation, List<Model.Keyframe3> Pivot, List<Model.Keyframe3> Position, List<Model.Keyframe3> Rotation, List<Model.Keyframe1> RotationX, List<Model.Keyframe1> RotationY) =>
        this.Create(new WorldCreateOptions { Children = Children, Color = Color, Kind = Kind, Name = Name, Opacity = Opacity, Orientation = Orientation, Pivot = Pivot, Position = Position, Rotation = Rotation, RotationX = RotationX, RotationY = RotationY });

    /// <summary>
    /// Create an empty world value with its default 20x scene-space configuration (configurable 10x-50x), unbounded explicit world size and a node transform for elements in the world.
    /// </summary>
    /// <param name="Children">Top-level nodes hosted by the world; they inherit the world node transform.</param>
    /// <param name="Color">World-root tint keyframes applied to elements in the world.</param>
    /// <param name="Kind">Optionally create an initial empty scene of this dimension in the world.</param>
    /// <param name="Name">An optional label for the world.</param>
    /// <param name="Opacity">World-root opacity keyframes applied to elements in the world.</param>
    /// <param name="Orientation">World-root quaternion rotation keyframes `[x, y, z, w]` applied to elements in the world.</param>
    /// <param name="Pivot">World-root pivot keyframes applied to elements in the world.</param>
    /// <param name="Position">World-root position keyframes applied to elements in the world.</param>
    /// <param name="Rotation">World-root Euler rotation keyframes in radians applied to elements in the world.</param>
    /// <param name="RotationX">World-root X-axis rotation keyframes applied to elements in the world.</param>
    /// <param name="RotationY">World-root Y-axis rotation keyframes applied to elements in the world.</param>
    /// <param name="RotationZ">World-root Z-axis rotation keyframes applied to elements in the world.</param>
    /// <returns>The new world value</returns>
    public WorldRuntime Create(List<Model.Node3d> Children, List<Model.Keyframe4> Color, Model.DimensionKind? Kind, string Name, List<Model.Keyframe1> Opacity, List<Model.Keyframe4> Orientation, List<Model.Keyframe3> Pivot, List<Model.Keyframe3> Position, List<Model.Keyframe3> Rotation, List<Model.Keyframe1> RotationX, List<Model.Keyframe1> RotationY, List<Model.Keyframe1> RotationZ) =>
        this.Create(new WorldCreateOptions { Children = Children, Color = Color, Kind = Kind, Name = Name, Opacity = Opacity, Orientation = Orientation, Pivot = Pivot, Position = Position, Rotation = Rotation, RotationX = RotationX, RotationY = RotationY, RotationZ = RotationZ });

    /// <summary>
    /// Create an empty world value with its default 20x scene-space configuration (configurable 10x-50x), unbounded explicit world size and a node transform for elements in the world.
    /// </summary>
    /// <param name="Children">Top-level nodes hosted by the world; they inherit the world node transform.</param>
    /// <param name="Color">World-root tint keyframes applied to elements in the world.</param>
    /// <param name="Kind">Optionally create an initial empty scene of this dimension in the world.</param>
    /// <param name="Name">An optional label for the world.</param>
    /// <param name="Opacity">World-root opacity keyframes applied to elements in the world.</param>
    /// <param name="Orientation">World-root quaternion rotation keyframes `[x, y, z, w]` applied to elements in the world.</param>
    /// <param name="Pivot">World-root pivot keyframes applied to elements in the world.</param>
    /// <param name="Position">World-root position keyframes applied to elements in the world.</param>
    /// <param name="Rotation">World-root Euler rotation keyframes in radians applied to elements in the world.</param>
    /// <param name="RotationX">World-root X-axis rotation keyframes applied to elements in the world.</param>
    /// <param name="RotationY">World-root Y-axis rotation keyframes applied to elements in the world.</param>
    /// <param name="RotationZ">World-root Z-axis rotation keyframes applied to elements in the world.</param>
    /// <param name="Scale">World-root scale keyframes applied to elements in the world.</param>
    /// <returns>The new world value</returns>
    public WorldRuntime Create(List<Model.Node3d> Children, List<Model.Keyframe4> Color, Model.DimensionKind? Kind, string Name, List<Model.Keyframe1> Opacity, List<Model.Keyframe4> Orientation, List<Model.Keyframe3> Pivot, List<Model.Keyframe3> Position, List<Model.Keyframe3> Rotation, List<Model.Keyframe1> RotationX, List<Model.Keyframe1> RotationY, List<Model.Keyframe1> RotationZ, List<Model.Keyframe3> Scale) =>
        this.Create(new WorldCreateOptions { Children = Children, Color = Color, Kind = Kind, Name = Name, Opacity = Opacity, Orientation = Orientation, Pivot = Pivot, Position = Position, Rotation = Rotation, RotationX = RotationX, RotationY = RotationY, RotationZ = RotationZ, Scale = Scale });

    /// <summary>
    /// Create an empty world value with its default 20x scene-space configuration (configurable 10x-50x), unbounded explicit world size and a node transform for elements in the world.
    /// </summary>
    /// <param name="Children">Top-level nodes hosted by the world; they inherit the world node transform.</param>
    /// <param name="Color">World-root tint keyframes applied to elements in the world.</param>
    /// <param name="Kind">Optionally create an initial empty scene of this dimension in the world.</param>
    /// <param name="Name">An optional label for the world.</param>
    /// <param name="Opacity">World-root opacity keyframes applied to elements in the world.</param>
    /// <param name="Orientation">World-root quaternion rotation keyframes `[x, y, z, w]` applied to elements in the world.</param>
    /// <param name="Pivot">World-root pivot keyframes applied to elements in the world.</param>
    /// <param name="Position">World-root position keyframes applied to elements in the world.</param>
    /// <param name="Rotation">World-root Euler rotation keyframes in radians applied to elements in the world.</param>
    /// <param name="RotationX">World-root X-axis rotation keyframes applied to elements in the world.</param>
    /// <param name="RotationY">World-root Y-axis rotation keyframes applied to elements in the world.</param>
    /// <param name="RotationZ">World-root Z-axis rotation keyframes applied to elements in the world.</param>
    /// <param name="Scale">World-root scale keyframes applied to elements in the world.</param>
    /// <param name="Space">The world space configuration.</param>
    /// <returns>The new world value</returns>
    public WorldRuntime Create(List<Model.Node3d> Children, List<Model.Keyframe4> Color, Model.DimensionKind? Kind, string Name, List<Model.Keyframe1> Opacity, List<Model.Keyframe4> Orientation, List<Model.Keyframe3> Pivot, List<Model.Keyframe3> Position, List<Model.Keyframe3> Rotation, List<Model.Keyframe1> RotationX, List<Model.Keyframe1> RotationY, List<Model.Keyframe1> RotationZ, List<Model.Keyframe3> Scale, Model.WorldSpace Space) =>
        this.Create(new WorldCreateOptions { Children = Children, Color = Color, Kind = Kind, Name = Name, Opacity = Opacity, Orientation = Orientation, Pivot = Pivot, Position = Position, Rotation = Rotation, RotationX = RotationX, RotationY = RotationY, RotationZ = RotationZ, Scale = Scale, Space = Space });

    /// <summary>
    /// Create an empty world value with its default 20x scene-space configuration (configurable 10x-50x), unbounded explicit world size and a node transform for elements in the world.
    /// </summary>
    /// <param name="Children">Top-level nodes hosted by the world; they inherit the world node transform.</param>
    /// <param name="Color">World-root tint keyframes applied to elements in the world.</param>
    /// <param name="Kind">Optionally create an initial empty scene of this dimension in the world.</param>
    /// <param name="Name">An optional label for the world.</param>
    /// <param name="Opacity">World-root opacity keyframes applied to elements in the world.</param>
    /// <param name="Orientation">World-root quaternion rotation keyframes `[x, y, z, w]` applied to elements in the world.</param>
    /// <param name="Pivot">World-root pivot keyframes applied to elements in the world.</param>
    /// <param name="Position">World-root position keyframes applied to elements in the world.</param>
    /// <param name="Rotation">World-root Euler rotation keyframes in radians applied to elements in the world.</param>
    /// <param name="RotationX">World-root X-axis rotation keyframes applied to elements in the world.</param>
    /// <param name="RotationY">World-root Y-axis rotation keyframes applied to elements in the world.</param>
    /// <param name="RotationZ">World-root Z-axis rotation keyframes applied to elements in the world.</param>
    /// <param name="Scale">World-root scale keyframes applied to elements in the world.</param>
    /// <param name="Space">The world space configuration.</param>
    /// <param name="Timeline">The world node's per-field transform timeline applied to elements in the world.</param>
    /// <returns>The new world value</returns>
    public WorldRuntime Create(List<Model.Node3d> Children, List<Model.Keyframe4> Color, Model.DimensionKind? Kind, string Name, List<Model.Keyframe1> Opacity, List<Model.Keyframe4> Orientation, List<Model.Keyframe3> Pivot, List<Model.Keyframe3> Position, List<Model.Keyframe3> Rotation, List<Model.Keyframe1> RotationX, List<Model.Keyframe1> RotationY, List<Model.Keyframe1> RotationZ, List<Model.Keyframe3> Scale, Model.WorldSpace Space, Model.TransformTimeline3d Timeline) =>
        this.Create(new WorldCreateOptions { Children = Children, Color = Color, Kind = Kind, Name = Name, Opacity = Opacity, Orientation = Orientation, Pivot = Pivot, Position = Position, Rotation = Rotation, RotationX = RotationX, RotationY = RotationY, RotationZ = RotationZ, Scale = Scale, Space = Space, Timeline = Timeline });

    /// <summary>
    /// Create an empty world value with its default 20x scene-space configuration (configurable 10x-50x), unbounded explicit world size and a node transform for elements in the world.
    /// </summary>
    /// <param name="Children">Top-level nodes hosted by the world; they inherit the world node transform.</param>
    /// <param name="Color">World-root tint keyframes applied to elements in the world.</param>
    /// <param name="Kind">Optionally create an initial empty scene of this dimension in the world.</param>
    /// <param name="Name">An optional label for the world.</param>
    /// <param name="Opacity">World-root opacity keyframes applied to elements in the world.</param>
    /// <param name="Orientation">World-root quaternion rotation keyframes `[x, y, z, w]` applied to elements in the world.</param>
    /// <param name="Pivot">World-root pivot keyframes applied to elements in the world.</param>
    /// <param name="Position">World-root position keyframes applied to elements in the world.</param>
    /// <param name="Rotation">World-root Euler rotation keyframes in radians applied to elements in the world.</param>
    /// <param name="RotationX">World-root X-axis rotation keyframes applied to elements in the world.</param>
    /// <param name="RotationY">World-root Y-axis rotation keyframes applied to elements in the world.</param>
    /// <param name="RotationZ">World-root Z-axis rotation keyframes applied to elements in the world.</param>
    /// <param name="Scale">World-root scale keyframes applied to elements in the world.</param>
    /// <param name="Space">The world space configuration.</param>
    /// <param name="Timeline">The world node's per-field transform timeline applied to elements in the world.</param>
    /// <param name="ZDepth">World-root depth-offset keyframes applied to elements in the world.</param>
    /// <returns>The new world value</returns>
    public WorldRuntime Create(List<Model.Node3d> Children, List<Model.Keyframe4> Color, Model.DimensionKind? Kind, string Name, List<Model.Keyframe1> Opacity, List<Model.Keyframe4> Orientation, List<Model.Keyframe3> Pivot, List<Model.Keyframe3> Position, List<Model.Keyframe3> Rotation, List<Model.Keyframe1> RotationX, List<Model.Keyframe1> RotationY, List<Model.Keyframe1> RotationZ, List<Model.Keyframe3> Scale, Model.WorldSpace Space, Model.TransformTimeline3d Timeline, List<Model.Keyframe1> ZDepth) =>
        this.Create(new WorldCreateOptions { Children = Children, Color = Color, Kind = Kind, Name = Name, Opacity = Opacity, Orientation = Orientation, Pivot = Pivot, Position = Position, Rotation = Rotation, RotationX = RotationX, RotationY = RotationY, RotationZ = RotationZ, Scale = Scale, Space = Space, Timeline = Timeline, ZDepth = ZDepth });

    /// <summary>
    /// Create an empty world value with its default 20x scene-space configuration (configurable 10x-50x), unbounded explicit world size and a node transform for elements in the world.
    /// </summary>
    /// <param name="options">Wire request for `World.create` / `Generator.createWorld` with its payload fields.</param>
    /// <returns>The new world value</returns>
    public WorldRuntime Create(WorldCreateOptions options) => (WorldRuntime)CreateValueClient("World", (new WorldAPI(ClientSessions.Transport(ClientConfiguration), ClientSessions.Transport(ClientConfiguration), ClientConfiguration)).Create(new Model.WorldCreateRequest(options.Children, options.Color, options.Kind, options.Name, options.Opacity, options.Orientation, options.Pivot, options.Position, options.Rotation, options.RotationX, options.RotationY, options.RotationZ, options.Scale, options.Space, options.Timeline, options.ZDepth)));

    /// <summary>
    /// Sample world-space depth-of-field opacity and blur for a camera distance.
    /// </summary>
    /// <param name="Distance">The distance in world units.</param>
    /// <returns>The world-space DOF sample</returns>
    public Model.WorldDofResult DofAt(double Distance) =>
        this.DofAt(new WorldDistanceOptions { Distance = Distance });

    /// <summary>
    /// Sample world-space depth-of-field opacity and blur for a camera distance.
    /// </summary>
    /// <param name="options">A world distance query (LOD/DOF).</param>
    /// <returns>The world-space DOF sample</returns>
    public Model.WorldDofResult DofAt(WorldDistanceOptions options) => (new WorldAPI(ClientSessions.Transport(ClientConfiguration), ClientSessions.Transport(ClientConfiguration), ClientConfiguration)).DofAt(new Model.WorldDistanceRequest(options.Distance, BindModel<Model.World>(this.RawValue)));

    /// <summary>
    /// Bake a world's active scene or world elements through its active camera and world space into a storyboard model.
    /// </summary>
    /// <returns>The baked storyboard model</returns>
    public Model.Storyboard Generate() =>
        this.Generate(new WorldGenerateOptions {  });

    /// <summary>
    /// Bake a world's active scene or world elements through its active camera and world space into a storyboard model.
    /// </summary>
    /// <param name="Options">The bake options.</param>
    /// <returns>The baked storyboard model</returns>
    public Model.Storyboard Generate(Model.BakeOptions Options) =>
        this.Generate(new WorldGenerateOptions { Options = Options });

    /// <summary>
    /// Bake a world's active scene or world elements through its active camera and world space into a storyboard model.
    /// </summary>
    /// <param name="options">Wire request for `World.generate` with its payload fields.</param>
    /// <returns>The baked storyboard model</returns>
    public Model.Storyboard Generate(WorldGenerateOptions options) => (new WorldAPI(ClientSessions.Transport(ClientConfiguration), ClientSessions.Transport(ClientConfiguration), ClientConfiguration)).Generate(new Model.WorldGenerateRequest(options.Options, BindModel<Model.World>(this.RawValue)));

    /// <summary>
    /// Select the world-space LOD level for a distance in world units.
    /// </summary>
    /// <param name="Distance">The distance in world units.</param>
    /// <returns>The selected LOD level and detail scale</returns>
    public Model.LodSampleResult LodAt(double Distance) =>
        this.LodAt(new WorldDistanceOptions { Distance = Distance });

    /// <summary>
    /// Select the world-space LOD level for a distance in world units.
    /// </summary>
    /// <param name="options">A world distance query (LOD/DOF).</param>
    /// <returns>The selected LOD level and detail scale</returns>
    public Model.LodSampleResult LodAt(WorldDistanceOptions options) => (new WorldAPI(ClientSessions.Transport(ClientConfiguration), ClientSessions.Transport(ClientConfiguration), ClientConfiguration)).LodAt(new Model.WorldDistanceRequest(options.Distance, BindModel<Model.World>(this.RawValue)));

    /// <summary>
    /// Resolve the world's initial space, camera clip defaults, DOF defaults and LOD thresholds; the world clip range always covers the world's hosted camera clips.
    /// </summary>
    /// <returns>The resolved world space</returns>
    public Model.WorldSpaceResult Space() => (new WorldAPI(ClientSessions.Transport(ClientConfiguration), ClientSessions.Transport(ClientConfiguration), ClientConfiguration)).Space(new Model.WorldRequest(BindModel<Model.World>(this.RawValue)));

    /// <summary>
    /// Return the keyframed time span across a world's scenes, cameras, timelines and world elements.
    /// </summary>
    /// <returns>The world's keyframed span</returns>
    public Model.TimeRangeResult TimeRange() => (new WorldAPI(ClientSessions.Transport(ClientConfiguration), ClientSessions.Transport(ClientConfiguration), ClientConfiguration)).TimeRange(new Model.WorldRequest(BindModel<Model.World>(this.RawValue)));
}
