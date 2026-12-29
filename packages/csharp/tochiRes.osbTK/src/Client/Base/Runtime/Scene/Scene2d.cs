#nullable disable
#pragma warning disable CS0108, CS0109, CS0114
using System;
using tochiRes.osbTK.Api;
using tochiRes.osbTK.Client;
using tochiRes.osbTK.Model;
using Model = tochiRes.osbTK.Model;
using Camera2dRuntime = global::tochiRes.osbTK.Client.Runtime.Camera2d;
using Camera3dRuntime = global::tochiRes.osbTK.Client.Runtime.Camera3d;
using Node2dRuntime = global::tochiRes.osbTK.Client.Runtime.Node2d;
using Scene2dRuntime = global::tochiRes.osbTK.Client.Runtime.Scene2d;

namespace tochiRes.osbTK.Client.Base.Runtime;

/// <summary>
/// The abstract OsbClient `Scene2d` base client.
/// </summary>
public abstract class Scene2d : StoryboardObjectScene2d
{
    private readonly Scene2dAPI api;

    /// <summary>
    /// Creates a new abstract `Scene2d` base client.
    /// </summary>
    protected Scene2d(Configuration configuration, Scene2dAPI api, object value = null) : base(configuration, null, value)
    {
        ClientConfiguration = configuration;
        this.api = api;
        RawValue = value ?? new Model.Scene2d();
    }

    /// <summary>
    /// Add a timeline context to a 2D scene and return the updated scene.
    /// </summary>
    /// <param name="timeline">The timeline to add.</param>
    /// <returns>The scene with the timeline added</returns>
    public Scene2dRuntime AddTimeline(Model.TimelineContext timeline) =>
        this.AddTimeline(new Scene2dAddTimelineOptions { Timeline = timeline });

    /// <summary>
    /// Add a timeline context to a 2D scene and return the updated scene.
    /// </summary>
    /// <param name="options">Wire request for `Scene2d.addTimeline` with its payload fields.</param>
    /// <returns>The scene with the timeline added</returns>
    public Scene2dRuntime AddTimeline(Scene2dAddTimelineOptions options) => (Scene2dRuntime)CreateValueClient("Scene2d", (new Scene2dAPI(ClientSessions.Transport(ClientConfiguration), ClientSessions.Transport(ClientConfiguration), ClientConfiguration)).AddTimeline(new Model.Scene2dAddTimelineRequest(scene: BindModel<Model.Scene2d>(this.RawValue), timeline: options.Timeline)));

    /// <summary>
    /// Sample the 2d scene's color at a time.
    /// </summary>
    /// <param name="time">The sample time in milliseconds.</param>
    /// <returns>Sample the 2d scene's color at a time.</returns>
    public Model.Color4 ColorAt(double time) =>
        this.ColorAt(new Scene2dStateOptions { Time = time });

    /// <summary>
    /// Sample the 2d scene's color at a time.
    /// </summary>
    /// <param name="options">A 2D scene sampling request.</param>
    /// <returns>Sample the 2d scene's color at a time.</returns>
    public Model.Color4 ColorAt(Scene2dStateOptions options) => (new Scene2dAPI(ClientSessions.Transport(ClientConfiguration), ClientSessions.Transport(ClientConfiguration), ClientConfiguration)).ColorAt(new Model.Scene2dStateRequest(scene: BindModel<Model.Scene2d>(this.RawValue), time: options.Time)).Value;

    /// <summary>
    /// Set the 2d scene's static configuration (name, layer, export flags) and return its information. Animated state (position, scale, rotation, opacity, color, flips, additive) is not configurable here: use the command operations.
    /// </summary>
    /// <param name="options">Set a 2D scene's static configuration and return its information.</param>
    /// <returns>Set the 2d scene's static configuration (name, layer, export flags) and return its information. Animated state (position, scale, rotation, opacity, color, flips, additive) is not configurable here: use the command operations.</returns>
    public Model.Scene2dInfo Configure(Scene2dConfigureOptions options) => (new Scene2dAPI(ClientSessions.Transport(ClientConfiguration), ClientSessions.Transport(ClientConfiguration), ClientConfiguration)).Configure(new Model.Scene2dConfigureRequest(activeSpans: options.ActiveSpans, commandSplitThreshold: options.CommandSplitThreshold, dofDisabled: options.DofDisabled, dofLevel: options.DofLevel, dofSprites: options.DofSprites, effects: options.Effects, exclude: options.Exclude, layer: options.Layer, lodDisabled: options.LodDisabled, lodLevel: options.LodLevel, lodSprites: options.LodSprites, name: options.Name, scene: BindModel<Model.Scene2d>(this.RawValue)));

    /// <summary>
    /// Create a 2D camera value for the 2d scene.
    /// </summary>
    /// <returns>Create a 2D camera value for the 2d scene.</returns>
    public Camera2dRuntime CreateCamera2d() =>
        this.CreateCamera2d(new SceneCameraCreateOptions {  });

    /// <summary>
    /// Create a 2D camera value for the 2d scene.
    /// </summary>
    /// <param name="index">An optional camera selection index.</param>
    /// <returns>Create a 2D camera value for the 2d scene.</returns>
    public Camera2dRuntime CreateCamera2d(int? index) =>
        this.CreateCamera2d(new SceneCameraCreateOptions { Index = index });

    /// <summary>
    /// Create a 2D camera value for the 2d scene.
    /// </summary>
    /// <param name="index">An optional camera selection index.</param>
    /// <param name="options">The remaining options; the positional values above take precedence.</param>
    /// <returns>Create a 2D camera value for the 2d scene.</returns>
    public Camera2dRuntime CreateCamera2d(int? index, SceneCameraCreateOptions options)
    {
        options.Index = index;
        return this.CreateCamera2d(options);
    }

    /// <summary>
    /// Create a 2D camera value for the 2d scene.
    /// </summary>
    /// <param name="options">A 2D scene camera factory request.</param>
    /// <returns>Create a 2D camera value for the 2d scene.</returns>
    public Camera2dRuntime CreateCamera2d(SceneCameraCreateOptions options) => (Camera2dRuntime)CreateValueClient("Camera2d", (new Scene2dAPI(ClientSessions.Transport(ClientConfiguration), ClientSessions.Transport(ClientConfiguration), ClientConfiguration)).CreateCamera2d(new Model.SceneCameraCreateRequest(index: options.Index, name: options.Name)));

    /// <summary>
    /// Create a 3D camera value for the 2d scene.
    /// </summary>
    /// <returns>Create a 3D camera value for the 2d scene.</returns>
    public Camera3dRuntime CreateCamera3d() =>
        this.CreateCamera3d(new SceneCamera3dCreateOptions {  });

    /// <summary>
    /// Create a 3D camera value for the 2d scene.
    /// </summary>
    /// <param name="index">An optional camera selection index.</param>
    /// <returns>Create a 3D camera value for the 2d scene.</returns>
    public Camera3dRuntime CreateCamera3d(int? index) =>
        this.CreateCamera3d(new SceneCamera3dCreateOptions { Index = index });

    /// <summary>
    /// Create a 3D camera value for the 2d scene.
    /// </summary>
    /// <param name="index">An optional camera selection index.</param>
    /// <param name="options">The remaining options; the positional values above take precedence.</param>
    /// <returns>Create a 3D camera value for the 2d scene.</returns>
    public Camera3dRuntime CreateCamera3d(int? index, SceneCamera3dCreateOptions options)
    {
        options.Index = index;
        return this.CreateCamera3d(options);
    }

    /// <summary>
    /// Create a 3D camera value for the 2d scene.
    /// </summary>
    /// <param name="options">A 3D scene camera factory request.</param>
    /// <returns>Create a 3D camera value for the 2d scene.</returns>
    public Camera3dRuntime CreateCamera3d(SceneCamera3dCreateOptions options) => (Camera3dRuntime)CreateValueClient("Camera3d", (new Scene2dAPI(ClientSessions.Transport(ClientConfiguration), ClientSessions.Transport(ClientConfiguration), ClientConfiguration)).CreateCamera3d(new Model.SceneCamera3dCreateRequest(index: options.Index, kind: options.Kind, name: options.Name, occlusion: options.Occlusion)));

    /// <summary>
    /// Create a group node in the 2d scene.
    /// </summary>
    /// <returns>Create a group node in the 2d scene.</returns>
    public Node2dRuntime CreateNode() =>
        this.CreateNode(new Node2dCreateOptions {  });

    /// <summary>
    /// Create a group node in the 2d scene.
    /// </summary>
    /// <param name="layer">The target layer: an osu! layer assignment or a storyboard layer handle.</param>
    /// <returns>Create a group node in the 2d scene.</returns>
    public Node2dRuntime CreateNode(Model.OsbLayer? layer) =>
        this.CreateNode(new Node2dCreateOptions { Layer = layer });

    /// <summary>
    /// Create a group node in the 2d scene.
    /// </summary>
    /// <param name="layer">The target layer: an osu! layer assignment or a storyboard layer handle.</param>
    /// <param name="name">A label for debugging.</param>
    /// <returns>Create a group node in the 2d scene.</returns>
    public Node2dRuntime CreateNode(Model.OsbLayer? layer, string name) =>
        this.CreateNode(new Node2dCreateOptions { Layer = layer, Name = name });

    /// <summary>
    /// Create a group node in the 2d scene.
    /// </summary>
    /// <param name="options">Create an empty 2D group node with an optional name and layer.</param>
    /// <returns>Create a group node in the 2d scene.</returns>
    public Node2dRuntime CreateNode(Node2dCreateOptions options) => (Node2dRuntime)CreateValueClient("Node2d", (new Scene2dAPI(ClientSessions.Transport(ClientConfiguration), ClientSessions.Transport(ClientConfiguration), ClientConfiguration)).CreateNode(new Model.Node2dCreateRequest(layer: options.Layer, layerHandle: null, name: options.Name)));

    /// <summary>
    /// Find a camera attached to the 2d scene by index or name.
    /// </summary>
    /// <returns>Find a camera attached to the 2d scene by index or name.</returns>
    public object GetCamera() =>
        this.GetCamera(new SceneCameraLookupOptions {  });

    /// <summary>
    /// Find a camera attached to the 2d scene by index or name.
    /// </summary>
    /// <param name="index">The camera index to look up.</param>
    /// <returns>Find a camera attached to the 2d scene by index or name.</returns>
    public object GetCamera(int? index) =>
        this.GetCamera(new SceneCameraLookupOptions { Index = index });

    /// <summary>
    /// Find a camera attached to the 2d scene by index or name.
    /// </summary>
    /// <param name="index">The camera index to look up.</param>
    /// <param name="options">The remaining options; the positional values above take precedence.</param>
    /// <returns>Find a camera attached to the 2d scene by index or name.</returns>
    public object GetCamera(int? index, SceneCameraLookupOptions options)
    {
        options.Index = index;
        return this.GetCamera(options);
    }

    /// <summary>
    /// Find a camera attached to the 2d scene by index or name.
    /// </summary>
    /// <param name="options">A scene camera lookup request.</param>
    /// <returns>Find a camera attached to the 2d scene by index or name.</returns>
    public object GetCamera(SceneCameraLookupOptions options) { var value = (new Scene2dAPI(ClientSessions.Transport(ClientConfiguration), ClientSessions.Transport(ClientConfiguration), ClientConfiguration)).GetCamera(new Model.SceneCameraLookupRequest(index: options.Index, name: options.Name, scene: BindModel<Model.Scene2d>(this.RawValue), scene3d: null)); return value.Camera2d is not null ? CreateValueClient("Camera2d", value.Camera2d) : CreateValueClient("Camera3d", (object)value.Camera3d ?? value); }

    /// <summary>
    /// Find a 2D camera attached to the 2d scene by index or name.
    /// </summary>
    /// <returns>Find a 2D camera attached to the 2d scene by index or name.</returns>
    public Camera2dRuntime GetCamera2d() =>
        this.GetCamera2d(new SceneCameraLookupOptions {  });

    /// <summary>
    /// Find a 2D camera attached to the 2d scene by index or name.
    /// </summary>
    /// <param name="index">The camera index to look up.</param>
    /// <returns>Find a 2D camera attached to the 2d scene by index or name.</returns>
    public Camera2dRuntime GetCamera2d(int? index) =>
        this.GetCamera2d(new SceneCameraLookupOptions { Index = index });

    /// <summary>
    /// Find a 2D camera attached to the 2d scene by index or name.
    /// </summary>
    /// <param name="index">The camera index to look up.</param>
    /// <param name="options">The remaining options; the positional values above take precedence.</param>
    /// <returns>Find a 2D camera attached to the 2d scene by index or name.</returns>
    public Camera2dRuntime GetCamera2d(int? index, SceneCameraLookupOptions options)
    {
        options.Index = index;
        return this.GetCamera2d(options);
    }

    /// <summary>
    /// Find a 2D camera attached to the 2d scene by index or name.
    /// </summary>
    /// <param name="options">A scene camera lookup request.</param>
    /// <returns>Find a 2D camera attached to the 2d scene by index or name.</returns>
    public Camera2dRuntime GetCamera2d(SceneCameraLookupOptions options) => (Camera2dRuntime)CreateValueClient("Camera2d", (new Scene2dAPI(ClientSessions.Transport(ClientConfiguration), ClientSessions.Transport(ClientConfiguration), ClientConfiguration)).GetCamera2d(new Model.SceneCameraLookupRequest(index: options.Index, name: options.Name, scene: BindModel<Model.Scene2d>(this.RawValue), scene3d: null)));

    /// <summary>
    /// Find a 3D camera attached to the 2d scene by index or name.
    /// </summary>
    /// <returns>Find a 3D camera attached to the 2d scene by index or name.</returns>
    public Camera3dRuntime GetCamera3d() =>
        this.GetCamera3d(new SceneCameraLookupOptions {  });

    /// <summary>
    /// Find a 3D camera attached to the 2d scene by index or name.
    /// </summary>
    /// <param name="index">The camera index to look up.</param>
    /// <returns>Find a 3D camera attached to the 2d scene by index or name.</returns>
    public Camera3dRuntime GetCamera3d(int? index) =>
        this.GetCamera3d(new SceneCameraLookupOptions { Index = index });

    /// <summary>
    /// Find a 3D camera attached to the 2d scene by index or name.
    /// </summary>
    /// <param name="index">The camera index to look up.</param>
    /// <param name="options">The remaining options; the positional values above take precedence.</param>
    /// <returns>Find a 3D camera attached to the 2d scene by index or name.</returns>
    public Camera3dRuntime GetCamera3d(int? index, SceneCameraLookupOptions options)
    {
        options.Index = index;
        return this.GetCamera3d(options);
    }

    /// <summary>
    /// Find a 3D camera attached to the 2d scene by index or name.
    /// </summary>
    /// <param name="options">A scene camera lookup request.</param>
    /// <returns>Find a 3D camera attached to the 2d scene by index or name.</returns>
    public Camera3dRuntime GetCamera3d(SceneCameraLookupOptions options) => (Camera3dRuntime)CreateValueClient("Camera3d", (new Scene2dAPI(ClientSessions.Transport(ClientConfiguration), ClientSessions.Transport(ClientConfiguration), ClientConfiguration)).GetCamera3d(new Model.SceneCameraLookupRequest(index: options.Index, name: options.Name, scene: BindModel<Model.Scene2d>(this.RawValue), scene3d: null)));

    /// <summary>
    /// Find a node in the 2d scene by index or name.
    /// </summary>
    /// <returns>Find a node in the 2d scene by index or name.</returns>
    public Node2dRuntime GetNode() =>
        this.GetNode(new RuntimeObjectLookupOptions {  });

    /// <summary>
    /// Find a node in the 2d scene by index or name.
    /// </summary>
    /// <param name="index">The object index to look up.</param>
    /// <returns>Find a node in the 2d scene by index or name.</returns>
    public Node2dRuntime GetNode(int? index) =>
        this.GetNode(new RuntimeObjectLookupOptions { Index = index });

    /// <summary>
    /// Find a node in the 2d scene by index or name.
    /// </summary>
    /// <param name="index">The object index to look up.</param>
    /// <param name="options">The remaining options; the positional values above take precedence.</param>
    /// <returns>Find a node in the 2d scene by index or name.</returns>
    public Node2dRuntime GetNode(int? index, RuntimeObjectLookupOptions options)
    {
        options.Index = index;
        return this.GetNode(options);
    }

    /// <summary>
    /// Find a node in the 2d scene by index or name.
    /// </summary>
    /// <param name="options">A generic object lookup request against a scene or the generator runtime.</param>
    /// <returns>Find a node in the 2d scene by index or name.</returns>
    public Node2dRuntime GetNode(RuntimeObjectLookupOptions options) => (Node2dRuntime)CreateValueClient("Node2d", (new Scene2dAPI(ClientSessions.Transport(ClientConfiguration), ClientSessions.Transport(ClientConfiguration), ClientConfiguration)).GetNode(new Model.RuntimeObjectLookupRequest(index: options.Index, name: options.Name, scene: BindModel<Model.Scene2d>(this.RawValue), scene3d: null)));

    /// <summary>
    /// Return the 2d scene's identity, root, timeline and bake information.
    /// </summary>
    /// <returns>Return the 2d scene's identity, root, timeline and bake information.</returns>
    public Model.Scene2dInfo Info() => (new Scene2dAPI(ClientSessions.Transport(ClientConfiguration), ClientSessions.Transport(ClientConfiguration), ClientConfiguration)).Info(new Model.Scene2dRequest(scene: BindModel<Model.Scene2d>(this.RawValue)));

    /// <summary>
    /// Sample the 2d scene's opacity at a time.
    /// </summary>
    /// <param name="time">The sample time in milliseconds.</param>
    /// <returns>Sample the 2d scene's opacity at a time.</returns>
    public double OpacityAt(double time) =>
        this.OpacityAt(new Scene2dStateOptions { Time = time });

    /// <summary>
    /// Sample the 2d scene's opacity at a time.
    /// </summary>
    /// <param name="options">A 2D scene sampling request.</param>
    /// <returns>Sample the 2d scene's opacity at a time.</returns>
    public double OpacityAt(Scene2dStateOptions options) => (new Scene2dAPI(ClientSessions.Transport(ClientConfiguration), ClientSessions.Transport(ClientConfiguration), ClientConfiguration)).OpacityAt(new Model.Scene2dStateRequest(scene: BindModel<Model.Scene2d>(this.RawValue), time: options.Time)).Value;

    /// <summary>
    /// Sample the 2d scene's position at a time.
    /// </summary>
    /// <param name="time">The sample time in milliseconds.</param>
    /// <returns>Sample the 2d scene's position at a time.</returns>
    public Model.Vector2 PositionAt(double time) =>
        this.PositionAt(new Scene2dStateOptions { Time = time });

    /// <summary>
    /// Sample the 2d scene's position at a time.
    /// </summary>
    /// <param name="options">A 2D scene sampling request.</param>
    /// <returns>Sample the 2d scene's position at a time.</returns>
    public Model.Vector2 PositionAt(Scene2dStateOptions options) => (new Scene2dAPI(ClientSessions.Transport(ClientConfiguration), ClientSessions.Transport(ClientConfiguration), ClientConfiguration)).PositionAt(new Model.Scene2dStateRequest(scene: BindModel<Model.Scene2d>(this.RawValue), time: options.Time)).Value;

    /// <summary>
    /// Sample the 2d scene's rotation at a time.
    /// </summary>
    /// <param name="time">The sample time in milliseconds.</param>
    /// <returns>Sample the 2d scene's rotation at a time.</returns>
    public double RotationAt(double time) =>
        this.RotationAt(new Scene2dStateOptions { Time = time });

    /// <summary>
    /// Sample the 2d scene's rotation at a time.
    /// </summary>
    /// <param name="options">A 2D scene sampling request.</param>
    /// <returns>Sample the 2d scene's rotation at a time.</returns>
    public double RotationAt(Scene2dStateOptions options) => (new Scene2dAPI(ClientSessions.Transport(ClientConfiguration), ClientSessions.Transport(ClientConfiguration), ClientConfiguration)).RotationAt(new Model.Scene2dStateRequest(scene: BindModel<Model.Scene2d>(this.RawValue), time: options.Time)).Value;

    /// <summary>
    /// Sample the 2d scene's scale at a time.
    /// </summary>
    /// <param name="time">The sample time in milliseconds.</param>
    /// <returns>Sample the 2d scene's scale at a time.</returns>
    public Model.Vector2 ScaleAt(double time) =>
        this.ScaleAt(new Scene2dStateOptions { Time = time });

    /// <summary>
    /// Sample the 2d scene's scale at a time.
    /// </summary>
    /// <param name="options">A 2D scene sampling request.</param>
    /// <returns>Sample the 2d scene's scale at a time.</returns>
    public Model.Vector2 ScaleAt(Scene2dStateOptions options) => (new Scene2dAPI(ClientSessions.Transport(ClientConfiguration), ClientSessions.Transport(ClientConfiguration), ClientConfiguration)).ScaleAt(new Model.Scene2dStateRequest(scene: BindModel<Model.Scene2d>(this.RawValue), time: options.Time)).Value;

    /// <summary>
    /// Sample the 2d scene's state at a time.
    /// </summary>
    /// <param name="time">The sample time in milliseconds.</param>
    /// <returns>Sample the 2d scene's state at a time.</returns>
    public Model.Scene2dState StateAt(double time) =>
        this.StateAt(new Scene2dStateOptions { Time = time });

    /// <summary>
    /// Sample the 2d scene's state at a time.
    /// </summary>
    /// <param name="options">A 2D scene sampling request.</param>
    /// <returns>Sample the 2d scene's state at a time.</returns>
    public Model.Scene2dState StateAt(Scene2dStateOptions options) => (new Scene2dAPI(ClientSessions.Transport(ClientConfiguration), ClientSessions.Transport(ClientConfiguration), ClientConfiguration)).StateAt(new Model.Scene2dStateRequest(scene: BindModel<Model.Scene2d>(this.RawValue), time: options.Time));

    /// <summary>
    /// Sample the 2d scene's world color at a time.
    /// </summary>
    /// <param name="time">The sample time in milliseconds.</param>
    /// <returns>Sample the 2d scene's world color at a time.</returns>
    public Model.Color4 WorldColorAt(double time) =>
        this.WorldColorAt(new Scene2dStateOptions { Time = time });

    /// <summary>
    /// Sample the 2d scene's world color at a time.
    /// </summary>
    /// <param name="options">A 2D scene sampling request.</param>
    /// <returns>Sample the 2d scene's world color at a time.</returns>
    public Model.Color4 WorldColorAt(Scene2dStateOptions options) => (new Scene2dAPI(ClientSessions.Transport(ClientConfiguration), ClientSessions.Transport(ClientConfiguration), ClientConfiguration)).WorldColorAt(new Model.Scene2dStateRequest(scene: BindModel<Model.Scene2d>(this.RawValue), time: options.Time)).Value;

    /// <summary>
    /// Sample the 2d scene's world opacity at a time.
    /// </summary>
    /// <param name="time">The sample time in milliseconds.</param>
    /// <returns>Sample the 2d scene's world opacity at a time.</returns>
    public double WorldOpacityAt(double time) =>
        this.WorldOpacityAt(new Scene2dStateOptions { Time = time });

    /// <summary>
    /// Sample the 2d scene's world opacity at a time.
    /// </summary>
    /// <param name="options">A 2D scene sampling request.</param>
    /// <returns>Sample the 2d scene's world opacity at a time.</returns>
    public double WorldOpacityAt(Scene2dStateOptions options) => (new Scene2dAPI(ClientSessions.Transport(ClientConfiguration), ClientSessions.Transport(ClientConfiguration), ClientConfiguration)).WorldOpacityAt(new Model.Scene2dStateRequest(scene: BindModel<Model.Scene2d>(this.RawValue), time: options.Time)).Value;

    /// <summary>
    /// Sample the 2d scene's world position at a time.
    /// </summary>
    /// <param name="time">The sample time in milliseconds.</param>
    /// <returns>Sample the 2d scene's world position at a time.</returns>
    public Model.Vector2 WorldPositionAt(double time) =>
        this.WorldPositionAt(new Scene2dStateOptions { Time = time });

    /// <summary>
    /// Sample the 2d scene's world position at a time.
    /// </summary>
    /// <param name="options">A 2D scene sampling request.</param>
    /// <returns>Sample the 2d scene's world position at a time.</returns>
    public Model.Vector2 WorldPositionAt(Scene2dStateOptions options) => (new Scene2dAPI(ClientSessions.Transport(ClientConfiguration), ClientSessions.Transport(ClientConfiguration), ClientConfiguration)).WorldPositionAt(new Model.Scene2dStateRequest(scene: BindModel<Model.Scene2d>(this.RawValue), time: options.Time)).Value;

    /// <summary>
    /// Sample the 2d scene's world rotation at a time.
    /// </summary>
    /// <param name="time">The sample time in milliseconds.</param>
    /// <returns>Sample the 2d scene's world rotation at a time.</returns>
    public double WorldRotationAt(double time) =>
        this.WorldRotationAt(new Scene2dStateOptions { Time = time });

    /// <summary>
    /// Sample the 2d scene's world rotation at a time.
    /// </summary>
    /// <param name="options">A 2D scene sampling request.</param>
    /// <returns>Sample the 2d scene's world rotation at a time.</returns>
    public double WorldRotationAt(Scene2dStateOptions options) => (new Scene2dAPI(ClientSessions.Transport(ClientConfiguration), ClientSessions.Transport(ClientConfiguration), ClientConfiguration)).WorldRotationAt(new Model.Scene2dStateRequest(scene: BindModel<Model.Scene2d>(this.RawValue), time: options.Time)).Value;

    /// <summary>
    /// Sample the 2d scene's world scale at a time.
    /// </summary>
    /// <param name="time">The sample time in milliseconds.</param>
    /// <returns>Sample the 2d scene's world scale at a time.</returns>
    public Model.Vector2 WorldScaleAt(double time) =>
        this.WorldScaleAt(new Scene2dStateOptions { Time = time });

    /// <summary>
    /// Sample the 2d scene's world scale at a time.
    /// </summary>
    /// <param name="options">A 2D scene sampling request.</param>
    /// <returns>Sample the 2d scene's world scale at a time.</returns>
    public Model.Vector2 WorldScaleAt(Scene2dStateOptions options) => (new Scene2dAPI(ClientSessions.Transport(ClientConfiguration), ClientSessions.Transport(ClientConfiguration), ClientConfiguration)).WorldScaleAt(new Model.Scene2dStateRequest(scene: BindModel<Model.Scene2d>(this.RawValue), time: options.Time)).Value;
}
