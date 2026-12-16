#nullable disable
using System;
using tochiRes.osbTK.Api;
using tochiRes.osbTK.Client;
using tochiRes.osbTK.Model;
using Model = tochiRes.osbTK.Model;


namespace tochiRes.osbTK.Client.Base.Libraries;

/// <summary>
/// The abstract stateless OsbClient `World` base client.
/// </summary>
public abstract class World
{
    /// <summary>The shared stateless native bridge configuration.</summary>
    protected static Configuration Configuration => ClientSessions.StatelessConfiguration;

    /// <summary>The generated `World` API client bound to the stateless native bridge.</summary>
    protected static WorldAPI Api =>
        new WorldAPI(ClientSessions.StatelessTransport, ClientSessions.StatelessTransport, Configuration);

    /// <summary>
    /// Select the active world camera: the active-command camera with the largest index.
    /// </summary>
    /// <param name="World">The world to inspect.</param>
    /// <returns>The active world camera selection</returns>
    public static Model.ActiveItemResult ActiveCamera(Model.World World) =>
        ActiveCamera(new WorldTimeOptions { World = World });

    /// <summary>
    /// Select the active world camera: the active-command camera with the largest index.
    /// </summary>
    /// <param name="World">The world to inspect.</param>
    /// <param name="Time">The query time in milliseconds (any time when omitted).</param>
    /// <returns>The active world camera selection</returns>
    public static Model.ActiveItemResult ActiveCamera(Model.World World, double? Time) =>
        ActiveCamera(new WorldTimeOptions { World = World, Time = Time });

    /// <summary>
    /// Select the active world camera: the active-command camera with the largest index.
    /// </summary>
    /// <param name="options">A world active-selection query at a time.</param>
    /// <returns>The active world camera selection</returns>
    public static Model.ActiveItemResult ActiveCamera(WorldTimeOptions options) => Api.ActiveCamera(new Model.WorldTimeRequest(options.Time, options.World));

    /// <summary>
    /// Select the active world scene: the active-command scene with the largest index.
    /// </summary>
    /// <param name="World">The world to inspect.</param>
    /// <returns>The active world scene selection</returns>
    public static Model.ActiveItemResult ActiveScene(Model.World World) =>
        ActiveScene(new WorldTimeOptions { World = World });

    /// <summary>
    /// Select the active world scene: the active-command scene with the largest index.
    /// </summary>
    /// <param name="World">The world to inspect.</param>
    /// <param name="Time">The query time in milliseconds (any time when omitted).</param>
    /// <returns>The active world scene selection</returns>
    public static Model.ActiveItemResult ActiveScene(Model.World World, double? Time) =>
        ActiveScene(new WorldTimeOptions { World = World, Time = Time });

    /// <summary>
    /// Select the active world scene: the active-command scene with the largest index.
    /// </summary>
    /// <param name="options">A world active-selection query at a time.</param>
    /// <returns>The active world scene selection</returns>
    public static Model.ActiveItemResult ActiveScene(WorldTimeOptions options) => Api.ActiveScene(new Model.WorldTimeRequest(options.Time, options.World));

    /// <summary>
    /// Select the active world timeline: the active-command timeline with the largest index.
    /// </summary>
    /// <param name="World">The world to inspect.</param>
    /// <returns>The active world timeline selection</returns>
    public static Model.ActiveItemResult ActiveTimeline(Model.World World) =>
        ActiveTimeline(new WorldTimeOptions { World = World });

    /// <summary>
    /// Select the active world timeline: the active-command timeline with the largest index.
    /// </summary>
    /// <param name="World">The world to inspect.</param>
    /// <param name="Time">The query time in milliseconds (any time when omitted).</param>
    /// <returns>The active world timeline selection</returns>
    public static Model.ActiveItemResult ActiveTimeline(Model.World World, double? Time) =>
        ActiveTimeline(new WorldTimeOptions { World = World, Time = Time });

    /// <summary>
    /// Select the active world timeline: the active-command timeline with the largest index.
    /// </summary>
    /// <param name="options">A world active-selection query at a time.</param>
    /// <returns>The active world timeline selection</returns>
    public static Model.ActiveItemResult ActiveTimeline(WorldTimeOptions options) => Api.ActiveTimeline(new Model.WorldTimeRequest(options.Time, options.World));

    /// <summary>
    /// Add a 2D or 3D camera node to a world; cameras belong only to worlds and their clip ranges are covered by world space.
    /// </summary>
    /// <param name="Camera">The camera to add.</param>
    /// <param name="World">The world to update.</param>
    /// <returns>The world with the camera added</returns>
    public static Model.World AddCamera(Model.SceneCameraValue Camera, Model.World World) =>
        AddCamera(new WorldAddCameraOptions { Camera = Camera, World = World });

    /// <summary>
    /// Add a 2D or 3D camera node to a world; cameras belong only to worlds and their clip ranges are covered by world space.
    /// </summary>
    /// <param name="options">Wire request for `World.addCamera` with its payload fields.</param>
    /// <returns>The world with the camera added</returns>
    public static Model.World AddCamera(WorldAddCameraOptions options) => Api.AddCamera(new Model.WorldAddCameraRequest(options.Camera, options.World));

    /// <summary>
    /// Add a 2D or 3D scene to a world; scenes may only belong to worlds and timelines.
    /// </summary>
    /// <param name="Scene">The scene to add.</param>
    /// <param name="World">The world to update.</param>
    /// <returns>The world with the scene added</returns>
    public static Model.World AddScene(Model.Scene Scene, Model.World World) =>
        AddScene(new WorldAddSceneOptions { Scene = Scene, World = World });

    /// <summary>
    /// Add a 2D or 3D scene to a world; scenes may only belong to worlds and timelines.
    /// </summary>
    /// <param name="options">Wire request for `World.addScene` with its payload fields.</param>
    /// <returns>The world with the scene added</returns>
    public static Model.World AddScene(WorldAddSceneOptions options) => Api.AddScene(new Model.WorldAddSceneRequest(options.Scene, options.World));

    /// <summary>
    /// Add a timeline context to a world; timelines may only belong to worlds and scenes.
    /// </summary>
    /// <param name="Timeline">The timeline to add.</param>
    /// <param name="World">The world to update.</param>
    /// <returns>The world with the timeline added</returns>
    public static Model.World AddTimeline(Model.TimelineContext Timeline, Model.World World) =>
        AddTimeline(new WorldAddTimelineOptions { Timeline = Timeline, World = World });

    /// <summary>
    /// Add a timeline context to a world; timelines may only belong to worlds and scenes.
    /// </summary>
    /// <param name="options">Wire request for `World.addTimeline` with its payload fields.</param>
    /// <returns>The world with the timeline added</returns>
    public static Model.World AddTimeline(WorldAddTimelineOptions options) => Api.AddTimeline(new Model.WorldAddTimelineRequest(options.Timeline, options.World));

    /// <summary>
    /// Create an empty world value with its default 20x scene-space configuration (configurable 10x-50x), unbounded explicit world size and a node transform for elements in the world.
    /// </summary>
    /// <returns>The new world value</returns>
    public static Model.World Create() =>
        Create(new WorldCreateOptions {  });

    /// <summary>
    /// Create an empty world value with its default 20x scene-space configuration (configurable 10x-50x), unbounded explicit world size and a node transform for elements in the world.
    /// </summary>
    /// <param name="Children">Top-level nodes hosted by the world; they inherit the world node transform.</param>
    /// <returns>The new world value</returns>
    public static Model.World Create(List<Model.Node3d> Children) =>
        Create(new WorldCreateOptions { Children = Children });

    /// <summary>
    /// Create an empty world value with its default 20x scene-space configuration (configurable 10x-50x), unbounded explicit world size and a node transform for elements in the world.
    /// </summary>
    /// <param name="Children">Top-level nodes hosted by the world; they inherit the world node transform.</param>
    /// <param name="Color">World-root tint keyframes applied to elements in the world.</param>
    /// <returns>The new world value</returns>
    public static Model.World Create(List<Model.Node3d> Children, List<Model.Keyframe4> Color) =>
        Create(new WorldCreateOptions { Children = Children, Color = Color });

    /// <summary>
    /// Create an empty world value with its default 20x scene-space configuration (configurable 10x-50x), unbounded explicit world size and a node transform for elements in the world.
    /// </summary>
    /// <param name="Children">Top-level nodes hosted by the world; they inherit the world node transform.</param>
    /// <param name="Color">World-root tint keyframes applied to elements in the world.</param>
    /// <param name="Kind">Optionally create an initial empty scene of this dimension in the world.</param>
    /// <returns>The new world value</returns>
    public static Model.World Create(List<Model.Node3d> Children, List<Model.Keyframe4> Color, Model.DimensionKind? Kind) =>
        Create(new WorldCreateOptions { Children = Children, Color = Color, Kind = Kind });

    /// <summary>
    /// Create an empty world value with its default 20x scene-space configuration (configurable 10x-50x), unbounded explicit world size and a node transform for elements in the world.
    /// </summary>
    /// <param name="Children">Top-level nodes hosted by the world; they inherit the world node transform.</param>
    /// <param name="Color">World-root tint keyframes applied to elements in the world.</param>
    /// <param name="Kind">Optionally create an initial empty scene of this dimension in the world.</param>
    /// <param name="Name">An optional label for the world.</param>
    /// <returns>The new world value</returns>
    public static Model.World Create(List<Model.Node3d> Children, List<Model.Keyframe4> Color, Model.DimensionKind? Kind, string Name) =>
        Create(new WorldCreateOptions { Children = Children, Color = Color, Kind = Kind, Name = Name });

    /// <summary>
    /// Create an empty world value with its default 20x scene-space configuration (configurable 10x-50x), unbounded explicit world size and a node transform for elements in the world.
    /// </summary>
    /// <param name="Children">Top-level nodes hosted by the world; they inherit the world node transform.</param>
    /// <param name="Color">World-root tint keyframes applied to elements in the world.</param>
    /// <param name="Kind">Optionally create an initial empty scene of this dimension in the world.</param>
    /// <param name="Name">An optional label for the world.</param>
    /// <param name="Opacity">World-root opacity keyframes applied to elements in the world.</param>
    /// <returns>The new world value</returns>
    public static Model.World Create(List<Model.Node3d> Children, List<Model.Keyframe4> Color, Model.DimensionKind? Kind, string Name, List<Model.Keyframe1> Opacity) =>
        Create(new WorldCreateOptions { Children = Children, Color = Color, Kind = Kind, Name = Name, Opacity = Opacity });

    /// <summary>
    /// Create an empty world value with its default 20x scene-space configuration (configurable 10x-50x), unbounded explicit world size and a node transform for elements in the world.
    /// </summary>
    /// <param name="Children">Top-level nodes hosted by the world; they inherit the world node transform.</param>
    /// <param name="Color">World-root tint keyframes applied to elements in the world.</param>
    /// <param name="Kind">Optionally create an initial empty scene of this dimension in the world.</param>
    /// <param name="Name">An optional label for the world.</param>
    /// <param name="Opacity">World-root opacity keyframes applied to elements in the world.</param>
    /// <param name="Pivot">World-root pivot keyframes applied to elements in the world.</param>
    /// <returns>The new world value</returns>
    public static Model.World Create(List<Model.Node3d> Children, List<Model.Keyframe4> Color, Model.DimensionKind? Kind, string Name, List<Model.Keyframe1> Opacity, List<Model.Keyframe3> Pivot) =>
        Create(new WorldCreateOptions { Children = Children, Color = Color, Kind = Kind, Name = Name, Opacity = Opacity, Pivot = Pivot });

    /// <summary>
    /// Create an empty world value with its default 20x scene-space configuration (configurable 10x-50x), unbounded explicit world size and a node transform for elements in the world.
    /// </summary>
    /// <param name="Children">Top-level nodes hosted by the world; they inherit the world node transform.</param>
    /// <param name="Color">World-root tint keyframes applied to elements in the world.</param>
    /// <param name="Kind">Optionally create an initial empty scene of this dimension in the world.</param>
    /// <param name="Name">An optional label for the world.</param>
    /// <param name="Opacity">World-root opacity keyframes applied to elements in the world.</param>
    /// <param name="Pivot">World-root pivot keyframes applied to elements in the world.</param>
    /// <param name="Position">World-root position keyframes applied to elements in the world.</param>
    /// <returns>The new world value</returns>
    public static Model.World Create(List<Model.Node3d> Children, List<Model.Keyframe4> Color, Model.DimensionKind? Kind, string Name, List<Model.Keyframe1> Opacity, List<Model.Keyframe3> Pivot, List<Model.Keyframe3> Position) =>
        Create(new WorldCreateOptions { Children = Children, Color = Color, Kind = Kind, Name = Name, Opacity = Opacity, Pivot = Pivot, Position = Position });

    /// <summary>
    /// Create an empty world value with its default 20x scene-space configuration (configurable 10x-50x), unbounded explicit world size and a node transform for elements in the world.
    /// </summary>
    /// <param name="Children">Top-level nodes hosted by the world; they inherit the world node transform.</param>
    /// <param name="Color">World-root tint keyframes applied to elements in the world.</param>
    /// <param name="Kind">Optionally create an initial empty scene of this dimension in the world.</param>
    /// <param name="Name">An optional label for the world.</param>
    /// <param name="Opacity">World-root opacity keyframes applied to elements in the world.</param>
    /// <param name="Pivot">World-root pivot keyframes applied to elements in the world.</param>
    /// <param name="Position">World-root position keyframes applied to elements in the world.</param>
    /// <param name="Rotation">World-root Euler rotation keyframes in radians applied to elements in the world.</param>
    /// <returns>The new world value</returns>
    public static Model.World Create(List<Model.Node3d> Children, List<Model.Keyframe4> Color, Model.DimensionKind? Kind, string Name, List<Model.Keyframe1> Opacity, List<Model.Keyframe3> Pivot, List<Model.Keyframe3> Position, List<Model.Keyframe3> Rotation) =>
        Create(new WorldCreateOptions { Children = Children, Color = Color, Kind = Kind, Name = Name, Opacity = Opacity, Pivot = Pivot, Position = Position, Rotation = Rotation });

    /// <summary>
    /// Create an empty world value with its default 20x scene-space configuration (configurable 10x-50x), unbounded explicit world size and a node transform for elements in the world.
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
    /// <returns>The new world value</returns>
    public static Model.World Create(List<Model.Node3d> Children, List<Model.Keyframe4> Color, Model.DimensionKind? Kind, string Name, List<Model.Keyframe1> Opacity, List<Model.Keyframe3> Pivot, List<Model.Keyframe3> Position, List<Model.Keyframe3> Rotation, List<Model.Keyframe4> RotationQuaternion) =>
        Create(new WorldCreateOptions { Children = Children, Color = Color, Kind = Kind, Name = Name, Opacity = Opacity, Pivot = Pivot, Position = Position, Rotation = Rotation, RotationQuaternion = RotationQuaternion });

    /// <summary>
    /// Create an empty world value with its default 20x scene-space configuration (configurable 10x-50x), unbounded explicit world size and a node transform for elements in the world.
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
    /// <returns>The new world value</returns>
    public static Model.World Create(List<Model.Node3d> Children, List<Model.Keyframe4> Color, Model.DimensionKind? Kind, string Name, List<Model.Keyframe1> Opacity, List<Model.Keyframe3> Pivot, List<Model.Keyframe3> Position, List<Model.Keyframe3> Rotation, List<Model.Keyframe4> RotationQuaternion, List<Model.Keyframe1> RotationX) =>
        Create(new WorldCreateOptions { Children = Children, Color = Color, Kind = Kind, Name = Name, Opacity = Opacity, Pivot = Pivot, Position = Position, Rotation = Rotation, RotationQuaternion = RotationQuaternion, RotationX = RotationX });

    /// <summary>
    /// Create an empty world value with its default 20x scene-space configuration (configurable 10x-50x), unbounded explicit world size and a node transform for elements in the world.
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
    /// <returns>The new world value</returns>
    public static Model.World Create(List<Model.Node3d> Children, List<Model.Keyframe4> Color, Model.DimensionKind? Kind, string Name, List<Model.Keyframe1> Opacity, List<Model.Keyframe3> Pivot, List<Model.Keyframe3> Position, List<Model.Keyframe3> Rotation, List<Model.Keyframe4> RotationQuaternion, List<Model.Keyframe1> RotationX, List<Model.Keyframe1> RotationY) =>
        Create(new WorldCreateOptions { Children = Children, Color = Color, Kind = Kind, Name = Name, Opacity = Opacity, Pivot = Pivot, Position = Position, Rotation = Rotation, RotationQuaternion = RotationQuaternion, RotationX = RotationX, RotationY = RotationY });

    /// <summary>
    /// Create an empty world value with its default 20x scene-space configuration (configurable 10x-50x), unbounded explicit world size and a node transform for elements in the world.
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
    /// <returns>The new world value</returns>
    public static Model.World Create(List<Model.Node3d> Children, List<Model.Keyframe4> Color, Model.DimensionKind? Kind, string Name, List<Model.Keyframe1> Opacity, List<Model.Keyframe3> Pivot, List<Model.Keyframe3> Position, List<Model.Keyframe3> Rotation, List<Model.Keyframe4> RotationQuaternion, List<Model.Keyframe1> RotationX, List<Model.Keyframe1> RotationY, List<Model.Keyframe1> RotationZ) =>
        Create(new WorldCreateOptions { Children = Children, Color = Color, Kind = Kind, Name = Name, Opacity = Opacity, Pivot = Pivot, Position = Position, Rotation = Rotation, RotationQuaternion = RotationQuaternion, RotationX = RotationX, RotationY = RotationY, RotationZ = RotationZ });

    /// <summary>
    /// Create an empty world value with its default 20x scene-space configuration (configurable 10x-50x), unbounded explicit world size and a node transform for elements in the world.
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
    /// <returns>The new world value</returns>
    public static Model.World Create(List<Model.Node3d> Children, List<Model.Keyframe4> Color, Model.DimensionKind? Kind, string Name, List<Model.Keyframe1> Opacity, List<Model.Keyframe3> Pivot, List<Model.Keyframe3> Position, List<Model.Keyframe3> Rotation, List<Model.Keyframe4> RotationQuaternion, List<Model.Keyframe1> RotationX, List<Model.Keyframe1> RotationY, List<Model.Keyframe1> RotationZ, List<Model.Keyframe3> Scale) =>
        Create(new WorldCreateOptions { Children = Children, Color = Color, Kind = Kind, Name = Name, Opacity = Opacity, Pivot = Pivot, Position = Position, Rotation = Rotation, RotationQuaternion = RotationQuaternion, RotationX = RotationX, RotationY = RotationY, RotationZ = RotationZ, Scale = Scale });

    /// <summary>
    /// Create an empty world value with its default 20x scene-space configuration (configurable 10x-50x), unbounded explicit world size and a node transform for elements in the world.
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
    /// <returns>The new world value</returns>
    public static Model.World Create(List<Model.Node3d> Children, List<Model.Keyframe4> Color, Model.DimensionKind? Kind, string Name, List<Model.Keyframe1> Opacity, List<Model.Keyframe3> Pivot, List<Model.Keyframe3> Position, List<Model.Keyframe3> Rotation, List<Model.Keyframe4> RotationQuaternion, List<Model.Keyframe1> RotationX, List<Model.Keyframe1> RotationY, List<Model.Keyframe1> RotationZ, List<Model.Keyframe3> Scale, Model.WorldSpace Space) =>
        Create(new WorldCreateOptions { Children = Children, Color = Color, Kind = Kind, Name = Name, Opacity = Opacity, Pivot = Pivot, Position = Position, Rotation = Rotation, RotationQuaternion = RotationQuaternion, RotationX = RotationX, RotationY = RotationY, RotationZ = RotationZ, Scale = Scale, Space = Space });

    /// <summary>
    /// Create an empty world value with its default 20x scene-space configuration (configurable 10x-50x), unbounded explicit world size and a node transform for elements in the world.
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
    /// <returns>The new world value</returns>
    public static Model.World Create(List<Model.Node3d> Children, List<Model.Keyframe4> Color, Model.DimensionKind? Kind, string Name, List<Model.Keyframe1> Opacity, List<Model.Keyframe3> Pivot, List<Model.Keyframe3> Position, List<Model.Keyframe3> Rotation, List<Model.Keyframe4> RotationQuaternion, List<Model.Keyframe1> RotationX, List<Model.Keyframe1> RotationY, List<Model.Keyframe1> RotationZ, List<Model.Keyframe3> Scale, Model.WorldSpace Space, Model.TransformTimeline3d Timeline) =>
        Create(new WorldCreateOptions { Children = Children, Color = Color, Kind = Kind, Name = Name, Opacity = Opacity, Pivot = Pivot, Position = Position, Rotation = Rotation, RotationQuaternion = RotationQuaternion, RotationX = RotationX, RotationY = RotationY, RotationZ = RotationZ, Scale = Scale, Space = Space, Timeline = Timeline });

    /// <summary>
    /// Create an empty world value with its default 20x scene-space configuration (configurable 10x-50x), unbounded explicit world size and a node transform for elements in the world.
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
    /// <returns>The new world value</returns>
    public static Model.World Create(List<Model.Node3d> Children, List<Model.Keyframe4> Color, Model.DimensionKind? Kind, string Name, List<Model.Keyframe1> Opacity, List<Model.Keyframe3> Pivot, List<Model.Keyframe3> Position, List<Model.Keyframe3> Rotation, List<Model.Keyframe4> RotationQuaternion, List<Model.Keyframe1> RotationX, List<Model.Keyframe1> RotationY, List<Model.Keyframe1> RotationZ, List<Model.Keyframe3> Scale, Model.WorldSpace Space, Model.TransformTimeline3d Timeline, List<Model.Keyframe1> ZDepth) =>
        Create(new WorldCreateOptions { Children = Children, Color = Color, Kind = Kind, Name = Name, Opacity = Opacity, Pivot = Pivot, Position = Position, Rotation = Rotation, RotationQuaternion = RotationQuaternion, RotationX = RotationX, RotationY = RotationY, RotationZ = RotationZ, Scale = Scale, Space = Space, Timeline = Timeline, ZDepth = ZDepth });

    /// <summary>
    /// Create an empty world value with its default 20x scene-space configuration (configurable 10x-50x), unbounded explicit world size and a node transform for elements in the world.
    /// </summary>
    /// <param name="options">Wire request for `World.create` / `Generator.createWorld` with its payload fields.</param>
    /// <returns>The new world value</returns>
    public static Model.World Create(WorldCreateOptions options) => Api.Create(new Model.WorldCreateRequest(options.Children, options.Color, options.Kind, options.Name, options.Opacity, options.Pivot, options.Position, options.Rotation, options.RotationQuaternion, options.RotationX, options.RotationY, options.RotationZ, options.Scale, options.Space, options.Timeline, options.ZDepth));

    /// <summary>
    /// Sample world-space depth-of-field opacity and blur for a camera distance.
    /// </summary>
    /// <param name="Distance">The distance in world units.</param>
    /// <param name="World">The world to inspect.</param>
    /// <returns>The world-space DOF sample</returns>
    public static Model.WorldDofResult DofAt(double Distance, Model.World World) =>
        DofAt(new WorldDistanceOptions { Distance = Distance, World = World });

    /// <summary>
    /// Sample world-space depth-of-field opacity and blur for a camera distance.
    /// </summary>
    /// <param name="options">A world distance query (LOD/DOF).</param>
    /// <returns>The world-space DOF sample</returns>
    public static Model.WorldDofResult DofAt(WorldDistanceOptions options) => Api.DofAt(new Model.WorldDistanceRequest(options.Distance, options.World));

    /// <summary>
    /// Bake a world's active scene or world elements through its active camera and world space into a storyboard model.
    /// </summary>
    /// <param name="World">The world to bake.</param>
    /// <returns>The baked storyboard model</returns>
    public static Model.Storyboard Generate(Model.World World) =>
        Generate(new WorldGenerateOptions { World = World });

    /// <summary>
    /// Bake a world's active scene or world elements through its active camera and world space into a storyboard model.
    /// </summary>
    /// <param name="World">The world to bake.</param>
    /// <param name="Options">The bake options.</param>
    /// <returns>The baked storyboard model</returns>
    public static Model.Storyboard Generate(Model.World World, Model.BakeOptions Options) =>
        Generate(new WorldGenerateOptions { World = World, Options = Options });

    /// <summary>
    /// Bake a world's active scene or world elements through its active camera and world space into a storyboard model.
    /// </summary>
    /// <param name="options">Wire request for `World.generate` with its payload fields.</param>
    /// <returns>The baked storyboard model</returns>
    public static Model.Storyboard Generate(WorldGenerateOptions options) => Api.Generate(new Model.WorldGenerateRequest(options.Options, options.World));

    /// <summary>
    /// Select the world-space LOD level for a distance in world units.
    /// </summary>
    /// <param name="Distance">The distance in world units.</param>
    /// <param name="World">The world to inspect.</param>
    /// <returns>The selected LOD level and detail scale</returns>
    public static Model.LodSampleResult LodAt(double Distance, Model.World World) =>
        LodAt(new WorldDistanceOptions { Distance = Distance, World = World });

    /// <summary>
    /// Select the world-space LOD level for a distance in world units.
    /// </summary>
    /// <param name="options">A world distance query (LOD/DOF).</param>
    /// <returns>The selected LOD level and detail scale</returns>
    public static Model.LodSampleResult LodAt(WorldDistanceOptions options) => Api.LodAt(new Model.WorldDistanceRequest(options.Distance, options.World));

    /// <summary>
    /// Resolve the world's initial space, camera clip defaults, DOF defaults and LOD thresholds; the world clip range always covers the world's hosted camera clips.
    /// </summary>
    /// <param name="World">The world to inspect.</param>
    /// <returns>The resolved world space</returns>
    public static Model.WorldSpaceResult Space(Model.World World) =>
        Space(new WorldOptions { World = World });

    /// <summary>
    /// Resolve the world's initial space, camera clip defaults, DOF defaults and LOD thresholds; the world clip range always covers the world's hosted camera clips.
    /// </summary>
    /// <param name="options">A world inspection request.</param>
    /// <returns>The resolved world space</returns>
    public static Model.WorldSpaceResult Space(WorldOptions options) => Api.Space(new Model.WorldRequest(options.World));

    /// <summary>
    /// Return the keyframed time span across a world's scenes, cameras, timelines and world elements.
    /// </summary>
    /// <param name="World">The world to inspect.</param>
    /// <returns>The world's keyframed span</returns>
    public static Model.TimeRangeResult TimeRange(Model.World World) =>
        TimeRange(new WorldOptions { World = World });

    /// <summary>
    /// Return the keyframed time span across a world's scenes, cameras, timelines and world elements.
    /// </summary>
    /// <param name="options">A world inspection request.</param>
    /// <returns>The world's keyframed span</returns>
    public static Model.TimeRangeResult TimeRange(WorldOptions options) => Api.TimeRange(new Model.WorldRequest(options.World));
}
