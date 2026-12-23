#nullable disable
#pragma warning disable CS0108, CS0109, CS0114
using System;
using tochiRes.osbTK.Api;
using tochiRes.osbTK.Client;
using tochiRes.osbTK.Model;
using Model = tochiRes.osbTK.Model;
using Camera2dRuntime = global::tochiRes.osbTK.Client.Runtime.Camera2d;
using Camera3dRuntime = global::tochiRes.osbTK.Client.Runtime.Camera3d;
using Node3dRuntime = global::tochiRes.osbTK.Client.Runtime.Node3d;
using Scene3dRuntime = global::tochiRes.osbTK.Client.Runtime.Scene3d;

namespace tochiRes.osbTK.Client.Base.Runtime;

/// <summary>
/// The abstract OsbClient `Scene3d` base client.
/// </summary>
public abstract class Scene3d : StoryboardObjectScene3d
{
    private readonly Scene3dAPI api;

    /// <summary>
    /// Creates a new abstract `Scene3d` base client.
    /// </summary>
    protected Scene3d(Configuration configuration, Scene3dAPI api, object value = null) : base(configuration, null, value)
    {
        ClientConfiguration = configuration;
        this.api = api;
        RawValue = value ?? new Model.Scene3d(nodes: new global::System.Collections.Generic.List<Model.Node3d>());
    }

    /// <summary>
    /// Add a timeline context to a 3D scene and return the updated scene.
    /// </summary>
    /// <param name="timeline">The timeline to add.</param>
    /// <returns>The scene with the timeline added</returns>
    public Scene3dRuntime AddTimeline(Model.TimelineContext timeline) =>
        this.AddTimeline(new Scene3dAddTimelineOptions { Timeline = timeline });

    /// <summary>
    /// Add a timeline context to a 3D scene and return the updated scene.
    /// </summary>
    /// <param name="options">Wire request for `Scene3d.addTimeline` with its payload fields.</param>
    /// <returns>The scene with the timeline added</returns>
    public Scene3dRuntime AddTimeline(Scene3dAddTimelineOptions options) => (Scene3dRuntime)CreateValueClient("Scene3d", (new Scene3dAPI(ClientSessions.Transport(ClientConfiguration), ClientSessions.Transport(ClientConfiguration), ClientConfiguration)).AddTimeline(new Model.Scene3dAddTimelineRequest(scene: BindModel<Model.Scene3d>(this.RawValue), timeline: options.Timeline)));

    /// <summary>
    /// Sample the 3d scene's color at a time.
    /// </summary>
    /// <param name="time">The sample time in milliseconds.</param>
    /// <returns>Sample the 3d scene's color at a time.</returns>
    public Model.Color4 ColorAt(double time) =>
        this.ColorAt(new Scene3dStateOptions { Time = time });

    /// <summary>
    /// Sample the 3d scene's color at a time.
    /// </summary>
    /// <param name="options">A 3D scene sampling request.</param>
    /// <returns>Sample the 3d scene's color at a time.</returns>
    public Model.Color4 ColorAt(Scene3dStateOptions options) => (new Scene3dAPI(ClientSessions.Transport(ClientConfiguration), ClientSessions.Transport(ClientConfiguration), ClientConfiguration)).ColorAt(new Model.Scene3dStateRequest(scene: BindModel<Model.Scene3d>(this.RawValue), time: options.Time)).Value;

    /// <summary>
    /// Set the 3d scene's static configuration (name, layer, export flags) and return its information. Animated state (position, scale, rotation, opacity, color, flips, additive) is not configurable here: use the command operations.
    /// </summary>
    /// <param name="options">Set a 3D scene's static configuration and return its information.</param>
    /// <returns>Set the 3d scene's static configuration (name, layer, export flags) and return its information. Animated state (position, scale, rotation, opacity, color, flips, additive) is not configurable here: use the command operations.</returns>
    public Model.Scene3dInfo Configure(Scene3dConfigureOptions options) => (new Scene3dAPI(ClientSessions.Transport(ClientConfiguration), ClientSessions.Transport(ClientConfiguration), ClientConfiguration)).Configure(new Model.Scene3dConfigureRequest(activeSpans: options.ActiveSpans, commandSplitThreshold: options.CommandSplitThreshold, dofDisabled: options.DofDisabled, dofLevel: options.DofLevel, dofSprites: options.DofSprites, effects: options.Effects, exclude: options.Exclude, layer: options.Layer, lodDisabled: options.LodDisabled, lodLevel: options.LodLevel, lodSprites: options.LodSprites, name: options.Name, scene: BindModel<Model.Scene3d>(this.RawValue)));

    /// <summary>
    /// Create a 2D camera value for the 3d scene.
    /// </summary>
    /// <returns>Create a 2D camera value for the 3d scene.</returns>
    public Camera2dRuntime CreateCamera2d() =>
        this.CreateCamera2d(new SceneCameraCreateOptions {  });

    /// <summary>
    /// Create a 2D camera value for the 3d scene.
    /// </summary>
    /// <param name="index">An optional camera selection index.</param>
    /// <returns>Create a 2D camera value for the 3d scene.</returns>
    public Camera2dRuntime CreateCamera2d(int? index) =>
        this.CreateCamera2d(new SceneCameraCreateOptions { Index = index });

    /// <summary>
    /// Create a 2D camera value for the 3d scene.
    /// </summary>
    /// <param name="index">An optional camera selection index.</param>
    /// <param name="options">The remaining options; the positional values above take precedence.</param>
    /// <returns>Create a 2D camera value for the 3d scene.</returns>
    public Camera2dRuntime CreateCamera2d(int? index, SceneCameraCreateOptions options)
    {
        options.Index = index;
        return this.CreateCamera2d(options);
    }

    /// <summary>
    /// Create a 2D camera value for the 3d scene.
    /// </summary>
    /// <param name="options">A 2D scene camera factory request.</param>
    /// <returns>Create a 2D camera value for the 3d scene.</returns>
    public Camera2dRuntime CreateCamera2d(SceneCameraCreateOptions options) => (Camera2dRuntime)CreateValueClient("Camera2d", (new Scene3dAPI(ClientSessions.Transport(ClientConfiguration), ClientSessions.Transport(ClientConfiguration), ClientConfiguration)).CreateCamera2d(new Model.SceneCameraCreateRequest(index: options.Index, name: options.Name)));

    /// <summary>
    /// Create a 3D camera value for the 3d scene.
    /// </summary>
    /// <returns>Create a 3D camera value for the 3d scene.</returns>
    public Camera3dRuntime CreateCamera3d() =>
        this.CreateCamera3d(new SceneCamera3dCreateOptions {  });

    /// <summary>
    /// Create a 3D camera value for the 3d scene.
    /// </summary>
    /// <param name="index">An optional camera selection index.</param>
    /// <returns>Create a 3D camera value for the 3d scene.</returns>
    public Camera3dRuntime CreateCamera3d(int? index) =>
        this.CreateCamera3d(new SceneCamera3dCreateOptions { Index = index });

    /// <summary>
    /// Create a 3D camera value for the 3d scene.
    /// </summary>
    /// <param name="index">An optional camera selection index.</param>
    /// <param name="options">The remaining options; the positional values above take precedence.</param>
    /// <returns>Create a 3D camera value for the 3d scene.</returns>
    public Camera3dRuntime CreateCamera3d(int? index, SceneCamera3dCreateOptions options)
    {
        options.Index = index;
        return this.CreateCamera3d(options);
    }

    /// <summary>
    /// Create a 3D camera value for the 3d scene.
    /// </summary>
    /// <param name="options">A 3D scene camera factory request.</param>
    /// <returns>Create a 3D camera value for the 3d scene.</returns>
    public Camera3dRuntime CreateCamera3d(SceneCamera3dCreateOptions options) => (Camera3dRuntime)CreateValueClient("Camera3d", (new Scene3dAPI(ClientSessions.Transport(ClientConfiguration), ClientSessions.Transport(ClientConfiguration), ClientConfiguration)).CreateCamera3d(new Model.SceneCamera3dCreateRequest(index: options.Index, kind: options.Kind, name: options.Name, occlusion: options.Occlusion)));

    /// <summary>
    /// Create a group node in the 3d scene.
    /// </summary>
    /// <returns>Create a group node in the 3d scene.</returns>
    public Node3dRuntime CreateNode() =>
        this.CreateNode(new Node3dCreateOptions {  });

    /// <summary>
    /// Create a group node in the 3d scene.
    /// </summary>
    /// <param name="layer">The target layer: an osu! layer assignment or a storyboard layer handle.</param>
    /// <returns>Create a group node in the 3d scene.</returns>
    public Node3dRuntime CreateNode(Model.OsbLayer? layer) =>
        this.CreateNode(new Node3dCreateOptions { Layer = layer });

    /// <summary>
    /// Create a group node in the 3d scene.
    /// </summary>
    /// <param name="layer">The target layer: an osu! layer assignment or a storyboard layer handle.</param>
    /// <param name="name">A label for debugging.</param>
    /// <returns>Create a group node in the 3d scene.</returns>
    public Node3dRuntime CreateNode(Model.OsbLayer? layer, string name) =>
        this.CreateNode(new Node3dCreateOptions { Layer = layer, Name = name });

    /// <summary>
    /// Create a group node in the 3d scene.
    /// </summary>
    /// <param name="options">A `Node3d.create` request: an empty group node.</param>
    /// <returns>Create a group node in the 3d scene.</returns>
    public Node3dRuntime CreateNode(Node3dCreateOptions options) => (Node3dRuntime)CreateValueClient("Node3d", (new Scene3dAPI(ClientSessions.Transport(ClientConfiguration), ClientSessions.Transport(ClientConfiguration), ClientConfiguration)).CreateNode(new Model.Node3dCreateRequest(layer: options.Layer, layerHandle: null, name: options.Name)));

    /// <summary>
    /// Find a camera attached to the 3d scene by index or name.
    /// </summary>
    /// <returns>Find a camera attached to the 3d scene by index or name.</returns>
    public object GetCamera() =>
        this.GetCamera(new SceneCameraLookupOptions {  });

    /// <summary>
    /// Find a camera attached to the 3d scene by index or name.
    /// </summary>
    /// <param name="index">The camera index to look up.</param>
    /// <returns>Find a camera attached to the 3d scene by index or name.</returns>
    public object GetCamera(int? index) =>
        this.GetCamera(new SceneCameraLookupOptions { Index = index });

    /// <summary>
    /// Find a camera attached to the 3d scene by index or name.
    /// </summary>
    /// <param name="index">The camera index to look up.</param>
    /// <param name="options">The remaining options; the positional values above take precedence.</param>
    /// <returns>Find a camera attached to the 3d scene by index or name.</returns>
    public object GetCamera(int? index, SceneCameraLookupOptions options)
    {
        options.Index = index;
        return this.GetCamera(options);
    }

    /// <summary>
    /// Find a camera attached to the 3d scene by index or name.
    /// </summary>
    /// <param name="options">A scene camera lookup request.</param>
    /// <returns>Find a camera attached to the 3d scene by index or name.</returns>
    public object GetCamera(SceneCameraLookupOptions options) { var value = (new Scene3dAPI(ClientSessions.Transport(ClientConfiguration), ClientSessions.Transport(ClientConfiguration), ClientConfiguration)).GetCamera(new Model.SceneCameraLookupRequest(index: options.Index, name: options.Name, scene: null, scene3d: BindModel<Model.Scene3d>(this.RawValue))); return value.Camera2d is not null ? CreateValueClient("Camera2d", value.Camera2d) : CreateValueClient("Camera3d", (object)value.Camera3d ?? value); }

    /// <summary>
    /// Find a 2D camera attached to the 3d scene by index or name.
    /// </summary>
    /// <returns>Find a 2D camera attached to the 3d scene by index or name.</returns>
    public Camera2dRuntime GetCamera2d() =>
        this.GetCamera2d(new SceneCameraLookupOptions {  });

    /// <summary>
    /// Find a 2D camera attached to the 3d scene by index or name.
    /// </summary>
    /// <param name="index">The camera index to look up.</param>
    /// <returns>Find a 2D camera attached to the 3d scene by index or name.</returns>
    public Camera2dRuntime GetCamera2d(int? index) =>
        this.GetCamera2d(new SceneCameraLookupOptions { Index = index });

    /// <summary>
    /// Find a 2D camera attached to the 3d scene by index or name.
    /// </summary>
    /// <param name="index">The camera index to look up.</param>
    /// <param name="options">The remaining options; the positional values above take precedence.</param>
    /// <returns>Find a 2D camera attached to the 3d scene by index or name.</returns>
    public Camera2dRuntime GetCamera2d(int? index, SceneCameraLookupOptions options)
    {
        options.Index = index;
        return this.GetCamera2d(options);
    }

    /// <summary>
    /// Find a 2D camera attached to the 3d scene by index or name.
    /// </summary>
    /// <param name="options">A scene camera lookup request.</param>
    /// <returns>Find a 2D camera attached to the 3d scene by index or name.</returns>
    public Camera2dRuntime GetCamera2d(SceneCameraLookupOptions options) => (Camera2dRuntime)CreateValueClient("Camera2d", (new Scene3dAPI(ClientSessions.Transport(ClientConfiguration), ClientSessions.Transport(ClientConfiguration), ClientConfiguration)).GetCamera2d(new Model.SceneCameraLookupRequest(index: options.Index, name: options.Name, scene: null, scene3d: BindModel<Model.Scene3d>(this.RawValue))));

    /// <summary>
    /// Find a 3D camera attached to the 3d scene by index or name.
    /// </summary>
    /// <returns>Find a 3D camera attached to the 3d scene by index or name.</returns>
    public Camera3dRuntime GetCamera3d() =>
        this.GetCamera3d(new SceneCameraLookupOptions {  });

    /// <summary>
    /// Find a 3D camera attached to the 3d scene by index or name.
    /// </summary>
    /// <param name="index">The camera index to look up.</param>
    /// <returns>Find a 3D camera attached to the 3d scene by index or name.</returns>
    public Camera3dRuntime GetCamera3d(int? index) =>
        this.GetCamera3d(new SceneCameraLookupOptions { Index = index });

    /// <summary>
    /// Find a 3D camera attached to the 3d scene by index or name.
    /// </summary>
    /// <param name="index">The camera index to look up.</param>
    /// <param name="options">The remaining options; the positional values above take precedence.</param>
    /// <returns>Find a 3D camera attached to the 3d scene by index or name.</returns>
    public Camera3dRuntime GetCamera3d(int? index, SceneCameraLookupOptions options)
    {
        options.Index = index;
        return this.GetCamera3d(options);
    }

    /// <summary>
    /// Find a 3D camera attached to the 3d scene by index or name.
    /// </summary>
    /// <param name="options">A scene camera lookup request.</param>
    /// <returns>Find a 3D camera attached to the 3d scene by index or name.</returns>
    public Camera3dRuntime GetCamera3d(SceneCameraLookupOptions options) => (Camera3dRuntime)CreateValueClient("Camera3d", (new Scene3dAPI(ClientSessions.Transport(ClientConfiguration), ClientSessions.Transport(ClientConfiguration), ClientConfiguration)).GetCamera3d(new Model.SceneCameraLookupRequest(index: options.Index, name: options.Name, scene: null, scene3d: BindModel<Model.Scene3d>(this.RawValue))));

    /// <summary>
    /// Find a node in the 3d scene by index or name.
    /// </summary>
    /// <returns>Find a node in the 3d scene by index or name.</returns>
    public Node3dRuntime GetNode() =>
        this.GetNode(new RuntimeObjectLookupOptions {  });

    /// <summary>
    /// Find a node in the 3d scene by index or name.
    /// </summary>
    /// <param name="index">The object index to look up.</param>
    /// <returns>Find a node in the 3d scene by index or name.</returns>
    public Node3dRuntime GetNode(int? index) =>
        this.GetNode(new RuntimeObjectLookupOptions { Index = index });

    /// <summary>
    /// Find a node in the 3d scene by index or name.
    /// </summary>
    /// <param name="index">The object index to look up.</param>
    /// <param name="options">The remaining options; the positional values above take precedence.</param>
    /// <returns>Find a node in the 3d scene by index or name.</returns>
    public Node3dRuntime GetNode(int? index, RuntimeObjectLookupOptions options)
    {
        options.Index = index;
        return this.GetNode(options);
    }

    /// <summary>
    /// Find a node in the 3d scene by index or name.
    /// </summary>
    /// <param name="options">A generic object lookup request against a scene or the generator runtime.</param>
    /// <returns>Find a node in the 3d scene by index or name.</returns>
    public Node3dRuntime GetNode(RuntimeObjectLookupOptions options) => (Node3dRuntime)CreateValueClient("Node3d", (new Scene3dAPI(ClientSessions.Transport(ClientConfiguration), ClientSessions.Transport(ClientConfiguration), ClientConfiguration)).GetNode(new Model.RuntimeObjectLookupRequest(index: options.Index, name: options.Name, scene: null, scene3d: BindModel<Model.Scene3d>(this.RawValue))));

    /// <summary>
    /// Return the 3d scene's identity, root, timeline and bake information.
    /// </summary>
    /// <returns>Return the 3d scene's identity, root, timeline and bake information.</returns>
    public Model.Scene3dInfo Info() => (new Scene3dAPI(ClientSessions.Transport(ClientConfiguration), ClientSessions.Transport(ClientConfiguration), ClientConfiguration)).Info(new Model.Scene3dRequest(scene: BindModel<Model.Scene3d>(this.RawValue)));

    /// <summary>
    /// Sample the 3d scene's opacity at a time.
    /// </summary>
    /// <param name="time">The sample time in milliseconds.</param>
    /// <returns>Sample the 3d scene's opacity at a time.</returns>
    public double OpacityAt(double time) =>
        this.OpacityAt(new Scene3dStateOptions { Time = time });

    /// <summary>
    /// Sample the 3d scene's opacity at a time.
    /// </summary>
    /// <param name="options">A 3D scene sampling request.</param>
    /// <returns>Sample the 3d scene's opacity at a time.</returns>
    public double OpacityAt(Scene3dStateOptions options) => (new Scene3dAPI(ClientSessions.Transport(ClientConfiguration), ClientSessions.Transport(ClientConfiguration), ClientConfiguration)).OpacityAt(new Model.Scene3dStateRequest(scene: BindModel<Model.Scene3d>(this.RawValue), time: options.Time)).Value;

    /// <summary>
    /// Sample the 3d scene's position at a time.
    /// </summary>
    /// <param name="time">The sample time in milliseconds.</param>
    /// <returns>Sample the 3d scene's position at a time.</returns>
    public Model.Vector3 PositionAt(double time) =>
        this.PositionAt(new Scene3dStateOptions { Time = time });

    /// <summary>
    /// Sample the 3d scene's position at a time.
    /// </summary>
    /// <param name="options">A 3D scene sampling request.</param>
    /// <returns>Sample the 3d scene's position at a time.</returns>
    public Model.Vector3 PositionAt(Scene3dStateOptions options) => (new Scene3dAPI(ClientSessions.Transport(ClientConfiguration), ClientSessions.Transport(ClientConfiguration), ClientConfiguration)).PositionAt(new Model.Scene3dStateRequest(scene: BindModel<Model.Scene3d>(this.RawValue), time: options.Time)).Value;

    /// <summary>
    /// Sample the 3d scene's rotation at a time.
    /// </summary>
    /// <param name="time">The sample time in milliseconds.</param>
    /// <returns>Sample the 3d scene's rotation at a time.</returns>
    public Model.Vector3 RotationAt(double time) =>
        this.RotationAt(new Scene3dStateOptions { Time = time });

    /// <summary>
    /// Sample the 3d scene's rotation at a time.
    /// </summary>
    /// <param name="options">A 3D scene sampling request.</param>
    /// <returns>Sample the 3d scene's rotation at a time.</returns>
    public Model.Vector3 RotationAt(Scene3dStateOptions options) => (new Scene3dAPI(ClientSessions.Transport(ClientConfiguration), ClientSessions.Transport(ClientConfiguration), ClientConfiguration)).RotationAt(new Model.Scene3dStateRequest(scene: BindModel<Model.Scene3d>(this.RawValue), time: options.Time)).Value;

    /// <summary>
    /// Sample the 3d scene's scale at a time.
    /// </summary>
    /// <param name="time">The sample time in milliseconds.</param>
    /// <returns>Sample the 3d scene's scale at a time.</returns>
    public Model.Vector3 ScaleAt(double time) =>
        this.ScaleAt(new Scene3dStateOptions { Time = time });

    /// <summary>
    /// Sample the 3d scene's scale at a time.
    /// </summary>
    /// <param name="options">A 3D scene sampling request.</param>
    /// <returns>Sample the 3d scene's scale at a time.</returns>
    public Model.Vector3 ScaleAt(Scene3dStateOptions options) => (new Scene3dAPI(ClientSessions.Transport(ClientConfiguration), ClientSessions.Transport(ClientConfiguration), ClientConfiguration)).ScaleAt(new Model.Scene3dStateRequest(scene: BindModel<Model.Scene3d>(this.RawValue), time: options.Time)).Value;

    /// <summary>
    /// Sample the 3d scene's state at a time.
    /// </summary>
    /// <param name="time">The sample time in milliseconds.</param>
    /// <returns>Sample the 3d scene's state at a time.</returns>
    public Model.Scene3dState StateAt(double time) =>
        this.StateAt(new Scene3dStateOptions { Time = time });

    /// <summary>
    /// Sample the 3d scene's state at a time.
    /// </summary>
    /// <param name="options">A 3D scene sampling request.</param>
    /// <returns>Sample the 3d scene's state at a time.</returns>
    public Model.Scene3dState StateAt(Scene3dStateOptions options) => (new Scene3dAPI(ClientSessions.Transport(ClientConfiguration), ClientSessions.Transport(ClientConfiguration), ClientConfiguration)).StateAt(new Model.Scene3dStateRequest(scene: BindModel<Model.Scene3d>(this.RawValue), time: options.Time));

    /// <summary>
    /// Sample the 3d scene's world color at a time.
    /// </summary>
    /// <param name="time">The sample time in milliseconds.</param>
    /// <returns>Sample the 3d scene's world color at a time.</returns>
    public Model.Color4 WorldColorAt(double time) =>
        this.WorldColorAt(new Scene3dStateOptions { Time = time });

    /// <summary>
    /// Sample the 3d scene's world color at a time.
    /// </summary>
    /// <param name="options">A 3D scene sampling request.</param>
    /// <returns>Sample the 3d scene's world color at a time.</returns>
    public Model.Color4 WorldColorAt(Scene3dStateOptions options) => (new Scene3dAPI(ClientSessions.Transport(ClientConfiguration), ClientSessions.Transport(ClientConfiguration), ClientConfiguration)).WorldColorAt(new Model.Scene3dStateRequest(scene: BindModel<Model.Scene3d>(this.RawValue), time: options.Time)).Value;

    /// <summary>
    /// Sample the 3d scene's world opacity at a time.
    /// </summary>
    /// <param name="time">The sample time in milliseconds.</param>
    /// <returns>Sample the 3d scene's world opacity at a time.</returns>
    public double WorldOpacityAt(double time) =>
        this.WorldOpacityAt(new Scene3dStateOptions { Time = time });

    /// <summary>
    /// Sample the 3d scene's world opacity at a time.
    /// </summary>
    /// <param name="options">A 3D scene sampling request.</param>
    /// <returns>Sample the 3d scene's world opacity at a time.</returns>
    public double WorldOpacityAt(Scene3dStateOptions options) => (new Scene3dAPI(ClientSessions.Transport(ClientConfiguration), ClientSessions.Transport(ClientConfiguration), ClientConfiguration)).WorldOpacityAt(new Model.Scene3dStateRequest(scene: BindModel<Model.Scene3d>(this.RawValue), time: options.Time)).Value;

    /// <summary>
    /// Sample the 3d scene's world position at a time.
    /// </summary>
    /// <param name="time">The sample time in milliseconds.</param>
    /// <returns>Sample the 3d scene's world position at a time.</returns>
    public Model.Vector3 WorldPositionAt(double time) =>
        this.WorldPositionAt(new Scene3dStateOptions { Time = time });

    /// <summary>
    /// Sample the 3d scene's world position at a time.
    /// </summary>
    /// <param name="options">A 3D scene sampling request.</param>
    /// <returns>Sample the 3d scene's world position at a time.</returns>
    public Model.Vector3 WorldPositionAt(Scene3dStateOptions options) => (new Scene3dAPI(ClientSessions.Transport(ClientConfiguration), ClientSessions.Transport(ClientConfiguration), ClientConfiguration)).WorldPositionAt(new Model.Scene3dStateRequest(scene: BindModel<Model.Scene3d>(this.RawValue), time: options.Time)).Value;

    /// <summary>
    /// Sample the 3d scene's world rotation at a time.
    /// </summary>
    /// <param name="time">The sample time in milliseconds.</param>
    /// <returns>Sample the 3d scene's world rotation at a time.</returns>
    public Model.Vector3 WorldRotationAt(double time) =>
        this.WorldRotationAt(new Scene3dStateOptions { Time = time });

    /// <summary>
    /// Sample the 3d scene's world rotation at a time.
    /// </summary>
    /// <param name="options">A 3D scene sampling request.</param>
    /// <returns>Sample the 3d scene's world rotation at a time.</returns>
    public Model.Vector3 WorldRotationAt(Scene3dStateOptions options) => (new Scene3dAPI(ClientSessions.Transport(ClientConfiguration), ClientSessions.Transport(ClientConfiguration), ClientConfiguration)).WorldRotationAt(new Model.Scene3dStateRequest(scene: BindModel<Model.Scene3d>(this.RawValue), time: options.Time)).Value;

    /// <summary>
    /// Sample the 3d scene's world scale at a time.
    /// </summary>
    /// <param name="time">The sample time in milliseconds.</param>
    /// <returns>Sample the 3d scene's world scale at a time.</returns>
    public Model.Vector3 WorldScaleAt(double time) =>
        this.WorldScaleAt(new Scene3dStateOptions { Time = time });

    /// <summary>
    /// Sample the 3d scene's world scale at a time.
    /// </summary>
    /// <param name="options">A 3D scene sampling request.</param>
    /// <returns>Sample the 3d scene's world scale at a time.</returns>
    public Model.Vector3 WorldScaleAt(Scene3dStateOptions options) => (new Scene3dAPI(ClientSessions.Transport(ClientConfiguration), ClientSessions.Transport(ClientConfiguration), ClientConfiguration)).WorldScaleAt(new Model.Scene3dStateRequest(scene: BindModel<Model.Scene3d>(this.RawValue), time: options.Time)).Value;
}
