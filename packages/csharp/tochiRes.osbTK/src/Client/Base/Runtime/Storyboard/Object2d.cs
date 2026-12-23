#nullable disable
#pragma warning disable CS0108, CS0109, CS0114
using System;
using tochiRes.osbTK.Api;
using tochiRes.osbTK.Client;
using tochiRes.osbTK.Model;
using Model = tochiRes.osbTK.Model;
using Node2dRuntime = global::tochiRes.osbTK.Client.Runtime.Node2d;
using Object2dRuntime = global::tochiRes.osbTK.Client.Runtime.Object2d;

namespace tochiRes.osbTK.Client.Base.Runtime;

/// <summary>
/// The abstract OsbClient `Object2d` base client.
/// </summary>
public abstract class Object2d : IDisposable
{
    private readonly Object2dAPI api;
    /// <summary>The bound runtime value model.</summary>
    protected object RawValue { get; set; }

    /// <summary>
    /// Creates a new abstract `Object2d` base client.
    /// </summary>
    protected Object2d(Configuration configuration, Object2dAPI api, object value = null)
    {
        ClientConfiguration = configuration;
        this.api = api;
        RawValue = value ?? new Model.Object2d();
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
    /// Sample a 2D object node's transform, opacity and color state at a time.
    /// </summary>
    /// <param name="time">The sample time in milliseconds.</param>
    /// <returns>The sampled 2D object state</returns>
    public Model.Object2dState StateAt(double time) =>
        this.StateAt(new Object2dStateOptions { Time = time });

    /// <summary>
    /// Sample a 2D object node's transform, opacity and color state at a time.
    /// </summary>
    /// <param name="options">A request to sample a 2D node.</param>
    /// <returns>The sampled 2D object state</returns>
    public Model.Object2dState StateAt(Object2dStateOptions options) => (new Object2dAPI(ClientSessions.Transport(ClientConfiguration), ClientSessions.Transport(ClientConfiguration), ClientConfiguration)).StateAt(new Model.Object2dStateRequest(node: BindModel<Model.Node2d>(this.RawValue), time: options.Time));

    /// <summary>
    /// Append a child object to a 2D parent object and return the updated object.
    /// </summary>
    /// <param name="child">The child node, storyboard sprite or storyboard layer/group to append.</param>
    /// <returns>Append a child object to a 2D parent object and return the updated object.</returns>
    public Object2dRuntime AddChild(Model.Node2dChild child) =>
        this.AddChild(new Object2dAddChildOptions { Child = child });

    /// <summary>
    /// Append a child object to a 2D parent object and return the updated object.
    /// </summary>
    /// <param name="options">Append a child to a 2D object.</param>
    /// <returns>Append a child object to a 2D parent object and return the updated object.</returns>
    public Object2dRuntime AddChild(Object2dAddChildOptions options) => (Object2dRuntime)CreateValueClient("Object2d", (new Object2dAPI(ClientSessions.Transport(ClientConfiguration), ClientSessions.Transport(ClientConfiguration), ClientConfiguration)).AddChild(new Model.Object2dAddChildRequest(child: options.Child, varObject: BindModel<Model.Object2d>(this.RawValue))));

    /// <summary>
    /// Append several children to a 2D parent object and return the updated object.
    /// </summary>
    /// <param name="children">The child nodes, storyboard sprites and storyboard layers/groups to append.</param>
    /// <returns>Append several children to a 2D parent object and return the updated object.</returns>
    public Object2dRuntime AddChildren(List<Model.Node2dChild> children) =>
        this.AddChildren(new Object2dAddChildrenOptions { Children = children });

    /// <summary>
    /// Append several children to a 2D parent object and return the updated object.
    /// </summary>
    /// <param name="options">Append several children to a 2D object.</param>
    /// <returns>Append several children to a 2D parent object and return the updated object.</returns>
    public Object2dRuntime AddChildren(Object2dAddChildrenOptions options) => (Object2dRuntime)CreateValueClient("Object2d", (new Object2dAPI(ClientSessions.Transport(ClientConfiguration), ClientSessions.Transport(ClientConfiguration), ClientConfiguration)).AddChildren(new Model.Object2dAddChildrenRequest(children: options.Children, varObject: BindModel<Model.Object2d>(this.RawValue))));

    /// <summary>
    /// Sample the 2D object's local anchor at a time.
    /// </summary>
    /// <param name="time">The sample time in milliseconds.</param>
    /// <returns>Sample the 2D object's local anchor at a time.</returns>
    public Model.Vector2 AnchorAt(double time) =>
        this.AnchorAt(new Object2dTimeOptions { Time = time });

    /// <summary>
    /// Sample the 2D object's local anchor at a time.
    /// </summary>
    /// <param name="options">An active-state query for a 2D object.</param>
    /// <returns>Sample the 2D object's local anchor at a time.</returns>
    public Model.Vector2 AnchorAt(Object2dTimeOptions options) => (new Object2dAPI(ClientSessions.Transport(ClientConfiguration), ClientSessions.Transport(ClientConfiguration), ClientConfiguration)).AnchorAt(new Model.Object2dTimeRequest(varObject: BindModel<Model.Object2d>(this.RawValue), time: options.Time)).Value;

    /// <summary>
    /// Sample the 2D object's local X anchor at a time.
    /// </summary>
    /// <param name="time">The sample time in milliseconds.</param>
    /// <returns>Sample the 2D object's local X anchor at a time.</returns>
    public double AnchorXAt(double time) =>
        this.AnchorXAt(new Object2dTimeOptions { Time = time });

    /// <summary>
    /// Sample the 2D object's local X anchor at a time.
    /// </summary>
    /// <param name="options">An active-state query for a 2D object.</param>
    /// <returns>Sample the 2D object's local X anchor at a time.</returns>
    public double AnchorXAt(Object2dTimeOptions options) => (new Object2dAPI(ClientSessions.Transport(ClientConfiguration), ClientSessions.Transport(ClientConfiguration), ClientConfiguration)).AnchorXAt(new Model.Object2dTimeRequest(varObject: BindModel<Model.Object2d>(this.RawValue), time: options.Time)).Value;

    /// <summary>
    /// Sample the 2D object's local Y anchor at a time.
    /// </summary>
    /// <param name="time">The sample time in milliseconds.</param>
    /// <returns>Sample the 2D object's local Y anchor at a time.</returns>
    public double AnchorYAt(double time) =>
        this.AnchorYAt(new Object2dTimeOptions { Time = time });

    /// <summary>
    /// Sample the 2D object's local Y anchor at a time.
    /// </summary>
    /// <param name="options">An active-state query for a 2D object.</param>
    /// <returns>Sample the 2D object's local Y anchor at a time.</returns>
    public double AnchorYAt(Object2dTimeOptions options) => (new Object2dAPI(ClientSessions.Transport(ClientConfiguration), ClientSessions.Transport(ClientConfiguration), ClientConfiguration)).AnchorYAt(new Model.Object2dTimeRequest(varObject: BindModel<Model.Object2d>(this.RawValue), time: options.Time)).Value;

    /// <summary>
    /// Apply a color command to the 2D object and its descendants.
    /// </summary>
    /// <param name="time">The command start time in milliseconds.</param>
    /// <param name="color">The color at the start.</param>
    public void Color(double time, Model.Color4 color) =>
        this.Color(new Object2dColorOptions { StartTime = time, EndTime = time, Start = color, End = color });

    /// <summary>
    /// Apply a color command to the 2D object and its descendants.
    /// </summary>
    /// <param name="startTime">The command start time in milliseconds.</param>
    /// <param name="endTime">The command end time in milliseconds.</param>
    /// <param name="startColor">The color at the start.</param>
    /// <param name="endColor">The color at the end.</param>
    public void Color(double startTime, double endTime, Model.Color4 startColor, Model.Color4 endColor) =>
        this.Color(new Object2dColorOptions { StartTime = startTime, EndTime = endTime, Start = startColor, End = endColor });

    /// <summary>
    /// Apply a color command to the 2D object and its descendants.
    /// </summary>
    /// <param name="easing">The easing function.</param>
    /// <param name="startTime">The command start time in milliseconds.</param>
    /// <param name="endTime">The command end time in milliseconds.</param>
    /// <param name="startColor">The color at the start.</param>
    /// <param name="endColor">The color at the end.</param>
    public void Color(Model.EasingValue easing, double startTime, double endTime, Model.Color4 startColor, Model.Color4 endColor) =>
        this.Color(new Object2dColorOptions { Easing = easing, StartTime = startTime, EndTime = endTime, Start = startColor, End = endColor });

    /// <summary>
    /// Apply a color command to the 2D object and its descendants.
    /// </summary>
    /// <param name="options">A 2D object color mutation request.</param>
    public void Color(Object2dColorOptions options)
    {
        (new Object2dAPI(ClientSessions.Transport(ClientConfiguration), ClientSessions.Transport(ClientConfiguration), ClientConfiguration)).Color(new Model.Object2dColorRequest(color: options.Color, easing: options.Easing, end: options.End, endTime: options.EndTime, varObject: BindModel<Model.Object2d>(this.RawValue), start: options.Start, startTime: options.StartTime));
    }

    /// <summary>
    /// Sample the 2D object's color at a time.
    /// </summary>
    /// <param name="time">The sample time in milliseconds.</param>
    /// <returns>Sample the 2D object's color at a time.</returns>
    public Model.Color4 ColorAt(double time) =>
        this.ColorAt(new Object2dTimeOptions { Time = time });

    /// <summary>
    /// Sample the 2D object's color at a time.
    /// </summary>
    /// <param name="options">An active-state query for a 2D object.</param>
    /// <returns>Sample the 2D object's color at a time.</returns>
    public Model.Color4 ColorAt(Object2dTimeOptions options) => (new Object2dAPI(ClientSessions.Transport(ClientConfiguration), ClientSessions.Transport(ClientConfiguration), ClientConfiguration)).ColorAt(new Model.Object2dTimeRequest(varObject: BindModel<Model.Object2d>(this.RawValue), time: options.Time)).Value;

    /// <summary>
    /// Sample the eased normalized progress (0..1) of the active color command on the Object2d at a time.
    /// </summary>
    /// <param name="time">The sample time in milliseconds.</param>
    /// <returns>Sample the eased normalized progress (0..1) of the active color command on the Object2d at a time.</returns>
    public double ColorEasingAt(double time) =>
        this.ColorEasingAt(new Object2dTimeOptions { Time = time });

    /// <summary>
    /// Sample the eased normalized progress (0..1) of the active color command on the Object2d at a time.
    /// </summary>
    /// <param name="options">An active-state query for a 2D object.</param>
    /// <returns>Sample the eased normalized progress (0..1) of the active color command on the Object2d at a time.</returns>
    public double ColorEasingAt(Object2dTimeOptions options) => (new Object2dAPI(ClientSessions.Transport(ClientConfiguration), ClientSessions.Transport(ClientConfiguration), ClientConfiguration)).ColorEasingAt(new Model.Object2dTimeRequest(varObject: BindModel<Model.Object2d>(this.RawValue), time: options.Time)).Value;

    /// <summary>
    /// Apply a color-HSB command to the 2D object and its descendants.
    /// </summary>
    /// <param name="time">The command start time in milliseconds.</param>
    /// <param name="color">The color at the start.</param>
    public void ColorHsb(double time, Model.Color4 color) =>
        this.ColorHsb(new Object2dColorOptions { StartTime = time, EndTime = time, Start = color, End = color });

    /// <summary>
    /// Apply a color-HSB command to the 2D object and its descendants.
    /// </summary>
    /// <param name="startTime">The command start time in milliseconds.</param>
    /// <param name="endTime">The command end time in milliseconds.</param>
    /// <param name="startColor">The color at the start.</param>
    /// <param name="endColor">The color at the end.</param>
    public void ColorHsb(double startTime, double endTime, Model.Color4 startColor, Model.Color4 endColor) =>
        this.ColorHsb(new Object2dColorOptions { StartTime = startTime, EndTime = endTime, Start = startColor, End = endColor });

    /// <summary>
    /// Apply a color-HSB command to the 2D object and its descendants.
    /// </summary>
    /// <param name="easing">The easing function.</param>
    /// <param name="startTime">The command start time in milliseconds.</param>
    /// <param name="endTime">The command end time in milliseconds.</param>
    /// <param name="startColor">The color at the start.</param>
    /// <param name="endColor">The color at the end.</param>
    public void ColorHsb(Model.EasingValue easing, double startTime, double endTime, Model.Color4 startColor, Model.Color4 endColor) =>
        this.ColorHsb(new Object2dColorOptions { Easing = easing, StartTime = startTime, EndTime = endTime, Start = startColor, End = endColor });

    /// <summary>
    /// Apply a color-HSB command to the 2D object and its descendants.
    /// </summary>
    /// <param name="options">A 2D object color mutation request.</param>
    public void ColorHsb(Object2dColorOptions options)
    {
        (new Object2dAPI(ClientSessions.Transport(ClientConfiguration), ClientSessions.Transport(ClientConfiguration), ClientConfiguration)).ColorHsb(new Model.Object2dColorRequest(color: options.Color, easing: options.Easing, end: options.End, endTime: options.EndTime, varObject: BindModel<Model.Object2d>(this.RawValue), start: options.Start, startTime: options.StartTime));
    }

    /// <summary>
    /// Sample the 2D object's color-HSB value at a time.
    /// </summary>
    /// <param name="time">The sample time in milliseconds.</param>
    /// <returns>Sample the 2D object's color-HSB value at a time.</returns>
    public Model.Color4 ColorHsbAt(double time) =>
        this.ColorHsbAt(new Object2dTimeOptions { Time = time });

    /// <summary>
    /// Sample the 2D object's color-HSB value at a time.
    /// </summary>
    /// <param name="options">An active-state query for a 2D object.</param>
    /// <returns>Sample the 2D object's color-HSB value at a time.</returns>
    public Model.Color4 ColorHsbAt(Object2dTimeOptions options) => (new Object2dAPI(ClientSessions.Transport(ClientConfiguration), ClientSessions.Transport(ClientConfiguration), ClientConfiguration)).ColorHsbAt(new Model.Object2dTimeRequest(varObject: BindModel<Model.Object2d>(this.RawValue), time: options.Time)).Value;

    /// <summary>
    /// Sample the eased normalized progress (0..1) of the active colorHsb command on the Object2d at a time.
    /// </summary>
    /// <param name="time">The sample time in milliseconds.</param>
    /// <returns>Sample the eased normalized progress (0..1) of the active colorHsb command on the Object2d at a time.</returns>
    public double ColorHsbEasingAt(double time) =>
        this.ColorHsbEasingAt(new Object2dTimeOptions { Time = time });

    /// <summary>
    /// Sample the eased normalized progress (0..1) of the active colorHsb command on the Object2d at a time.
    /// </summary>
    /// <param name="options">An active-state query for a 2D object.</param>
    /// <returns>Sample the eased normalized progress (0..1) of the active colorHsb command on the Object2d at a time.</returns>
    public double ColorHsbEasingAt(Object2dTimeOptions options) => (new Object2dAPI(ClientSessions.Transport(ClientConfiguration), ClientSessions.Transport(ClientConfiguration), ClientConfiguration)).ColorHsbEasingAt(new Model.Object2dTimeRequest(varObject: BindModel<Model.Object2d>(this.RawValue), time: options.Time)).Value;

    /// <summary>
    /// Set the 2D object's static configuration (name, layer, export flags) and return its information. Animated state (position, scale, rotation, opacity, color, flips, additive) is not configurable here: use the command operations.
    /// </summary>
    /// <param name="options">Set a 2D object's static configuration and return its information. Static properties only: animated state (position, scale, rotation, opacity, color, flips, additive) is driven by the command operations.</param>
    /// <returns>Set the 2D object's static configuration (name, layer, export flags) and return its information. Animated state (position, scale, rotation, opacity, color, flips, additive) is not configurable here: use the command operations.</returns>
    public Model.Object2dInfo Configure(Object2dConfigureOptions options) => (new Object2dAPI(ClientSessions.Transport(ClientConfiguration), ClientSessions.Transport(ClientConfiguration), ClientConfiguration)).Configure(new Model.Object2dConfigureRequest(activeSpans: options.ActiveSpans, commandSplitThreshold: options.CommandSplitThreshold, dofDisabled: options.DofDisabled, dofLevel: options.DofLevel, dofSprites: options.DofSprites, effects: options.Effects, exclude: options.Exclude, layer: options.Layer, lodDisabled: options.LodDisabled, lodLevel: options.LodLevel, lodSprites: options.LodSprites, name: options.Name, varObject: BindModel<Model.Object2d>(this.RawValue)));

    /// <summary>
    /// Apply an opacity fade command to the 2D object and its descendants.
    /// </summary>
    /// <param name="time">The command start time in milliseconds.</param>
    /// <param name="fade">The opacity at the start.</param>
    public void Fade(double time, double? fade) =>
        this.Fade(new Object2dFadeOptions { StartTime = time, EndTime = time, Start = fade, End = fade });

    /// <summary>
    /// Apply an opacity fade command to the 2D object and its descendants.
    /// </summary>
    /// <param name="startTime">The command start time in milliseconds.</param>
    /// <param name="endTime">The command end time in milliseconds.</param>
    /// <param name="startFade">The opacity at the start.</param>
    /// <param name="endFade">The opacity at the end.</param>
    public void Fade(double startTime, double endTime, double? startFade, double? endFade) =>
        this.Fade(new Object2dFadeOptions { StartTime = startTime, EndTime = endTime, Start = startFade, End = endFade });

    /// <summary>
    /// Apply an opacity fade command to the 2D object and its descendants.
    /// </summary>
    /// <param name="easing">The easing function.</param>
    /// <param name="startTime">The command start time in milliseconds.</param>
    /// <param name="endTime">The command end time in milliseconds.</param>
    /// <param name="startFade">The opacity at the start.</param>
    /// <param name="endFade">The opacity at the end.</param>
    public void Fade(Model.EasingValue easing, double startTime, double endTime, double? startFade, double? endFade) =>
        this.Fade(new Object2dFadeOptions { Easing = easing, StartTime = startTime, EndTime = endTime, Start = startFade, End = endFade });

    /// <summary>
    /// Apply an opacity fade command to the 2D object and its descendants.
    /// </summary>
    /// <param name="options">A 2D object fade-opacity mutation request.</param>
    public void Fade(Object2dFadeOptions options)
    {
        (new Object2dAPI(ClientSessions.Transport(ClientConfiguration), ClientSessions.Transport(ClientConfiguration), ClientConfiguration)).Fade(new Model.Object2dFadeRequest(easing: options.Easing, end: options.End, endTime: options.EndTime, varObject: BindModel<Model.Object2d>(this.RawValue), opacity: options.Opacity, start: options.Start, startTime: options.StartTime));
    }

    /// <summary>
    /// Sample the eased normalized progress (0..1) of the active fade command on the Object2d at a time.
    /// </summary>
    /// <param name="time">The sample time in milliseconds.</param>
    /// <returns>Sample the eased normalized progress (0..1) of the active fade command on the Object2d at a time.</returns>
    public double FadeEasingAt(double time) =>
        this.FadeEasingAt(new Object2dTimeOptions { Time = time });

    /// <summary>
    /// Sample the eased normalized progress (0..1) of the active fade command on the Object2d at a time.
    /// </summary>
    /// <param name="options">An active-state query for a 2D object.</param>
    /// <returns>Sample the eased normalized progress (0..1) of the active fade command on the Object2d at a time.</returns>
    public double FadeEasingAt(Object2dTimeOptions options) => (new Object2dAPI(ClientSessions.Transport(ClientConfiguration), ClientSessions.Transport(ClientConfiguration), ClientConfiguration)).FadeEasingAt(new Model.Object2dTimeRequest(varObject: BindModel<Model.Object2d>(this.RawValue), time: options.Time)).Value;

    /// <summary>
    /// Return the child at an index of a 2D parent object, such as one unit of a text.
    /// </summary>
    /// <param name="index">The zero-based child index.</param>
    /// <returns>Return the child at an index of a 2D parent object, such as one unit of a text.</returns>
    public Node2dRuntime GetChild(int index) =>
        this.GetChild(new Object2dGetChildOptions { Index = index });

    /// <summary>
    /// Return the child at an index of a 2D parent object, such as one unit of a text.
    /// </summary>
    /// <param name="options">Look up a child of a 2D object by index.</param>
    /// <returns>Return the child at an index of a 2D parent object, such as one unit of a text.</returns>
    public Node2dRuntime GetChild(Object2dGetChildOptions options) => (Node2dRuntime)CreateValueClient("Node2d", (new Object2dAPI(ClientSessions.Transport(ClientConfiguration), ClientSessions.Transport(ClientConfiguration), ClientConfiguration)).GetChild(new Model.Object2dGetChildRequest(index: options.Index, varObject: BindModel<Model.Object2d>(this.RawValue))));

    /// <summary>
    /// Return the 2D object's identity, hierarchy and configuration information.
    /// </summary>
    /// <returns>Return the 2D object's identity, hierarchy and configuration information.</returns>
    public Model.Object2dInfo Info() => (new Object2dAPI(ClientSessions.Transport(ClientConfiguration), ClientSessions.Transport(ClientConfiguration), ClientConfiguration)).Info(new Model.Object2dRequest(varObject: BindModel<Model.Object2d>(this.RawValue)));

    /// <summary>
    /// Return whether the 2D object has active commands at a time.
    /// </summary>
    /// <param name="time">The sample time in milliseconds.</param>
    /// <returns>Return whether the 2D object has active commands at a time.</returns>
    public bool IsActive(double time) =>
        this.IsActive(new Object2dTimeOptions { Time = time });

    /// <summary>
    /// Return whether the 2D object has active commands at a time.
    /// </summary>
    /// <param name="options">An active-state query for a 2D object.</param>
    /// <returns>Return whether the 2D object has active commands at a time.</returns>
    public bool IsActive(Object2dTimeOptions options) => (new Object2dAPI(ClientSessions.Transport(ClientConfiguration), ClientSessions.Transport(ClientConfiguration), ClientConfiguration)).IsActive(new Model.Object2dTimeRequest(varObject: BindModel<Model.Object2d>(this.RawValue), time: options.Time)).Value;

    /// <summary>
    /// Sample the 2D object's opacity at a time.
    /// </summary>
    /// <param name="time">The sample time in milliseconds.</param>
    /// <returns>Sample the 2D object's opacity at a time.</returns>
    public double OpacityAt(double time) =>
        this.OpacityAt(new Object2dTimeOptions { Time = time });

    /// <summary>
    /// Sample the 2D object's opacity at a time.
    /// </summary>
    /// <param name="options">An active-state query for a 2D object.</param>
    /// <returns>Sample the 2D object's opacity at a time.</returns>
    public double OpacityAt(Object2dTimeOptions options) => (new Object2dAPI(ClientSessions.Transport(ClientConfiguration), ClientSessions.Transport(ClientConfiguration), ClientConfiguration)).OpacityAt(new Model.Object2dTimeRequest(varObject: BindModel<Model.Object2d>(this.RawValue), time: options.Time)).Value;

    /// <summary>
    /// Return the 2D object's parent in its scene tree, when present.
    /// </summary>
    /// <returns>Return the 2D object's parent in its scene tree, when present.</returns>
    public Model.OptionalObject2dResult Parent() =>
        this.Parent(new ParentOptions {  });

    /// <summary>
    /// Return the 2D object's parent in its scene tree, when present.
    /// </summary>
    /// <param name="scene">The root scene, when resolving a scene child parent.</param>
    /// <returns>Return the 2D object's parent in its scene tree, when present.</returns>
    public Model.OptionalObject2dResult Parent(Model.Scene2d scene) =>
        this.Parent(new ParentOptions { Scene = scene });

    /// <summary>
    /// Return the 2D object's parent in its scene tree, when present.
    /// </summary>
    /// <param name="scene">The root scene, when resolving a scene child parent.</param>
    /// <param name="options">The remaining options; the positional values above take precedence.</param>
    /// <returns>Return the 2D object's parent in its scene tree, when present.</returns>
    public Model.OptionalObject2dResult Parent(Model.Scene2d scene, ParentOptions options)
    {
        options.Scene = scene;
        return this.Parent(options);
    }

    /// <summary>
    /// Return the 2D object's parent in its scene tree, when present.
    /// </summary>
    /// <param name="options">A request for the current object's parent in a tree.</param>
    /// <returns>Return the 2D object's parent in its scene tree, when present.</returns>
    public Model.OptionalObject2dResult Parent(ParentOptions options) => (new Object2dAPI(ClientSessions.Transport(ClientConfiguration), ClientSessions.Transport(ClientConfiguration), ClientConfiguration)).Parent(new Model.ParentRequest(child: BindModel<Model.Object2d>(this.RawValue), child3d: null, scene: options.Scene, scene3d: options.Scene3d));

    /// <summary>
    /// Sample the 2D object's local position at a time.
    /// </summary>
    /// <param name="time">The sample time in milliseconds.</param>
    /// <returns>Sample the 2D object's local position at a time.</returns>
    public Model.Vector2 PositionAt(double time) =>
        this.PositionAt(new Object2dTimeOptions { Time = time });

    /// <summary>
    /// Sample the 2D object's local position at a time.
    /// </summary>
    /// <param name="options">An active-state query for a 2D object.</param>
    /// <returns>Sample the 2D object's local position at a time.</returns>
    public Model.Vector2 PositionAt(Object2dTimeOptions options) => (new Object2dAPI(ClientSessions.Transport(ClientConfiguration), ClientSessions.Transport(ClientConfiguration), ClientConfiguration)).PositionAt(new Model.Object2dTimeRequest(varObject: BindModel<Model.Object2d>(this.RawValue), time: options.Time)).Value;

    /// <summary>
    /// Sample the 2D object's local X position at a time.
    /// </summary>
    /// <param name="time">The sample time in milliseconds.</param>
    /// <returns>Sample the 2D object's local X position at a time.</returns>
    public double PositionXAt(double time) =>
        this.PositionXAt(new Object2dTimeOptions { Time = time });

    /// <summary>
    /// Sample the 2D object's local X position at a time.
    /// </summary>
    /// <param name="options">An active-state query for a 2D object.</param>
    /// <returns>Sample the 2D object's local X position at a time.</returns>
    public double PositionXAt(Object2dTimeOptions options) => (new Object2dAPI(ClientSessions.Transport(ClientConfiguration), ClientSessions.Transport(ClientConfiguration), ClientConfiguration)).PositionXAt(new Model.Object2dTimeRequest(varObject: BindModel<Model.Object2d>(this.RawValue), time: options.Time)).Value;

    /// <summary>
    /// Sample the 2D object's local Y position at a time.
    /// </summary>
    /// <param name="time">The sample time in milliseconds.</param>
    /// <returns>Sample the 2D object's local Y position at a time.</returns>
    public double PositionYAt(double time) =>
        this.PositionYAt(new Object2dTimeOptions { Time = time });

    /// <summary>
    /// Sample the 2D object's local Y position at a time.
    /// </summary>
    /// <param name="options">An active-state query for a 2D object.</param>
    /// <returns>Sample the 2D object's local Y position at a time.</returns>
    public double PositionYAt(Object2dTimeOptions options) => (new Object2dAPI(ClientSessions.Transport(ClientConfiguration), ClientSessions.Transport(ClientConfiguration), ClientConfiguration)).PositionYAt(new Model.Object2dTimeRequest(varObject: BindModel<Model.Object2d>(this.RawValue), time: options.Time)).Value;

    /// <summary>
    /// Remove a child by index from a 2D parent object and return the updated object.
    /// </summary>
    /// <param name="index">The zero-based child index.</param>
    /// <returns>Remove a child by index from a 2D parent object and return the updated object.</returns>
    public Object2dRuntime RemoveChild(int index) =>
        this.RemoveChild(new Object2dRemoveChildOptions { Index = index });

    /// <summary>
    /// Remove a child by index from a 2D parent object and return the updated object.
    /// </summary>
    /// <param name="options">Remove a child from a 2D object by index.</param>
    /// <returns>Remove a child by index from a 2D parent object and return the updated object.</returns>
    public Object2dRuntime RemoveChild(Object2dRemoveChildOptions options) => (Object2dRuntime)CreateValueClient("Object2d", (new Object2dAPI(ClientSessions.Transport(ClientConfiguration), ClientSessions.Transport(ClientConfiguration), ClientConfiguration)).RemoveChild(new Model.Object2dRemoveChildRequest(index: options.Index, varObject: BindModel<Model.Object2d>(this.RawValue))));

    /// <summary>
    /// Remove several children by index from a 2D parent object and return the updated object.
    /// </summary>
    /// <param name="indexes">The zero-based child indexes.</param>
    /// <returns>Remove several children by index from a 2D parent object and return the updated object.</returns>
    public Object2dRuntime RemoveChildren(List<int> indexes) =>
        this.RemoveChildren(new Object2dRemoveChildrenOptions { Indexes = indexes });

    /// <summary>
    /// Remove several children by index from a 2D parent object and return the updated object.
    /// </summary>
    /// <param name="options">Remove several children from a 2D object by index.</param>
    /// <returns>Remove several children by index from a 2D parent object and return the updated object.</returns>
    public Object2dRuntime RemoveChildren(Object2dRemoveChildrenOptions options) => (Object2dRuntime)CreateValueClient("Object2d", (new Object2dAPI(ClientSessions.Transport(ClientConfiguration), ClientSessions.Transport(ClientConfiguration), ClientConfiguration)).RemoveChildren(new Model.Object2dRemoveChildrenRequest(indexes: options.Indexes, varObject: BindModel<Model.Object2d>(this.RawValue))));

    /// <summary>
    /// Sample the 2D object's local rotation at a time.
    /// </summary>
    /// <param name="time">The sample time in milliseconds.</param>
    /// <returns>Sample the 2D object's local rotation at a time.</returns>
    public double RotationAt(double time) =>
        this.RotationAt(new Object2dTimeOptions { Time = time });

    /// <summary>
    /// Sample the 2D object's local rotation at a time.
    /// </summary>
    /// <param name="options">An active-state query for a 2D object.</param>
    /// <returns>Sample the 2D object's local rotation at a time.</returns>
    public double RotationAt(Object2dTimeOptions options) => (new Object2dAPI(ClientSessions.Transport(ClientConfiguration), ClientSessions.Transport(ClientConfiguration), ClientConfiguration)).RotationAt(new Model.Object2dTimeRequest(varObject: BindModel<Model.Object2d>(this.RawValue), time: options.Time)).Value;

    /// <summary>
    /// Sample the 2D object's local X rotation at a time.
    /// </summary>
    /// <param name="time">The sample time in milliseconds.</param>
    /// <returns>Sample the 2D object's local X rotation at a time.</returns>
    public double RotationXAt(double time) =>
        this.RotationXAt(new Object2dTimeOptions { Time = time });

    /// <summary>
    /// Sample the 2D object's local X rotation at a time.
    /// </summary>
    /// <param name="options">An active-state query for a 2D object.</param>
    /// <returns>Sample the 2D object's local X rotation at a time.</returns>
    public double RotationXAt(Object2dTimeOptions options) => (new Object2dAPI(ClientSessions.Transport(ClientConfiguration), ClientSessions.Transport(ClientConfiguration), ClientConfiguration)).RotationXAt(new Model.Object2dTimeRequest(varObject: BindModel<Model.Object2d>(this.RawValue), time: options.Time)).Value;

    /// <summary>
    /// Sample the 2D object's local Y rotation at a time.
    /// </summary>
    /// <param name="time">The sample time in milliseconds.</param>
    /// <returns>Sample the 2D object's local Y rotation at a time.</returns>
    public double RotationYAt(double time) =>
        this.RotationYAt(new Object2dTimeOptions { Time = time });

    /// <summary>
    /// Sample the 2D object's local Y rotation at a time.
    /// </summary>
    /// <param name="options">An active-state query for a 2D object.</param>
    /// <returns>Sample the 2D object's local Y rotation at a time.</returns>
    public double RotationYAt(Object2dTimeOptions options) => (new Object2dAPI(ClientSessions.Transport(ClientConfiguration), ClientSessions.Transport(ClientConfiguration), ClientConfiguration)).RotationYAt(new Model.Object2dTimeRequest(varObject: BindModel<Model.Object2d>(this.RawValue), time: options.Time)).Value;

    /// <summary>
    /// Sample the 2D object's local scale at a time.
    /// </summary>
    /// <param name="time">The sample time in milliseconds.</param>
    /// <returns>Sample the 2D object's local scale at a time.</returns>
    public Model.Vector2 ScaleAt(double time) =>
        this.ScaleAt(new Object2dTimeOptions { Time = time });

    /// <summary>
    /// Sample the 2D object's local scale at a time.
    /// </summary>
    /// <param name="options">An active-state query for a 2D object.</param>
    /// <returns>Sample the 2D object's local scale at a time.</returns>
    public Model.Vector2 ScaleAt(Object2dTimeOptions options) => (new Object2dAPI(ClientSessions.Transport(ClientConfiguration), ClientSessions.Transport(ClientConfiguration), ClientConfiguration)).ScaleAt(new Model.Object2dTimeRequest(varObject: BindModel<Model.Object2d>(this.RawValue), time: options.Time)).Value;

    /// <summary>
    /// Sample the 2D object's local X scale at a time.
    /// </summary>
    /// <param name="time">The sample time in milliseconds.</param>
    /// <returns>Sample the 2D object's local X scale at a time.</returns>
    public double ScaleXAt(double time) =>
        this.ScaleXAt(new Object2dTimeOptions { Time = time });

    /// <summary>
    /// Sample the 2D object's local X scale at a time.
    /// </summary>
    /// <param name="options">An active-state query for a 2D object.</param>
    /// <returns>Sample the 2D object's local X scale at a time.</returns>
    public double ScaleXAt(Object2dTimeOptions options) => (new Object2dAPI(ClientSessions.Transport(ClientConfiguration), ClientSessions.Transport(ClientConfiguration), ClientConfiguration)).ScaleXAt(new Model.Object2dTimeRequest(varObject: BindModel<Model.Object2d>(this.RawValue), time: options.Time)).Value;

    /// <summary>
    /// Sample the 2D object's local Y scale at a time.
    /// </summary>
    /// <param name="time">The sample time in milliseconds.</param>
    /// <returns>Sample the 2D object's local Y scale at a time.</returns>
    public double ScaleYAt(double time) =>
        this.ScaleYAt(new Object2dTimeOptions { Time = time });

    /// <summary>
    /// Sample the 2D object's local Y scale at a time.
    /// </summary>
    /// <param name="options">An active-state query for a 2D object.</param>
    /// <returns>Sample the 2D object's local Y scale at a time.</returns>
    public double ScaleYAt(Object2dTimeOptions options) => (new Object2dAPI(ClientSessions.Transport(ClientConfiguration), ClientSessions.Transport(ClientConfiguration), ClientConfiguration)).ScaleYAt(new Model.Object2dTimeRequest(varObject: BindModel<Model.Object2d>(this.RawValue), time: options.Time)).Value;

    /// <summary>
    /// Set whether the 2D object is excluded from output.
    /// </summary>
    /// <param name="exclude">Whether the object is excluded from output.</param>
    public void SetExclude(bool exclude) =>
        this.SetExclude(new Object2dExcludeOptions { Exclude = exclude });

    /// <summary>
    /// Set whether the 2D object is excluded from output.
    /// </summary>
    /// <param name="options">A 2D object exclusion mutation request.</param>
    public void SetExclude(Object2dExcludeOptions options)
    {
        (new Object2dAPI(ClientSessions.Transport(ClientConfiguration), ClientSessions.Transport(ClientConfiguration), ClientConfiguration)).SetExclude(new Model.Object2dExcludeRequest(exclude: options.Exclude, varObject: BindModel<Model.Object2d>(this.RawValue)));
    }

    /// <summary>
    /// Return the 2D object subtree's keyframed time span.
    /// </summary>
    /// <returns>Return the 2D object subtree's keyframed time span.</returns>
    public Model.TimeRangeResult TimeRange() => (new Object2dAPI(ClientSessions.Transport(ClientConfiguration), ClientSessions.Transport(ClientConfiguration), ClientConfiguration)).TimeRange(new Model.Object2dTimeRangeRequest(varObject: BindModel<Model.Object2d>(this.RawValue)));

    /// <summary>
    /// Sample the 2D object's world anchor at a time.
    /// </summary>
    /// <param name="time">The sample time in milliseconds.</param>
    /// <returns>Sample the 2D object's world anchor at a time.</returns>
    public Model.Vector2 WorldAnchorAt(double time) =>
        this.WorldAnchorAt(new Object2dTimeOptions { Time = time });

    /// <summary>
    /// Sample the 2D object's world anchor at a time.
    /// </summary>
    /// <param name="options">An active-state query for a 2D object.</param>
    /// <returns>Sample the 2D object's world anchor at a time.</returns>
    public Model.Vector2 WorldAnchorAt(Object2dTimeOptions options) => (new Object2dAPI(ClientSessions.Transport(ClientConfiguration), ClientSessions.Transport(ClientConfiguration), ClientConfiguration)).WorldAnchorAt(new Model.Object2dTimeRequest(varObject: BindModel<Model.Object2d>(this.RawValue), time: options.Time)).Value;

    /// <summary>
    /// Sample the 2D object's world color at a time.
    /// </summary>
    /// <param name="time">The sample time in milliseconds.</param>
    /// <returns>Sample the 2D object's world color at a time.</returns>
    public Model.Color4 WorldColorAt(double time) =>
        this.WorldColorAt(new Object2dTimeOptions { Time = time });

    /// <summary>
    /// Sample the 2D object's world color at a time.
    /// </summary>
    /// <param name="options">An active-state query for a 2D object.</param>
    /// <returns>Sample the 2D object's world color at a time.</returns>
    public Model.Color4 WorldColorAt(Object2dTimeOptions options) => (new Object2dAPI(ClientSessions.Transport(ClientConfiguration), ClientSessions.Transport(ClientConfiguration), ClientConfiguration)).WorldColorAt(new Model.Object2dTimeRequest(varObject: BindModel<Model.Object2d>(this.RawValue), time: options.Time)).Value;

    /// <summary>
    /// Sample the 2D object's world opacity at a time.
    /// </summary>
    /// <param name="time">The sample time in milliseconds.</param>
    /// <returns>Sample the 2D object's world opacity at a time.</returns>
    public double WorldOpacityAt(double time) =>
        this.WorldOpacityAt(new Object2dTimeOptions { Time = time });

    /// <summary>
    /// Sample the 2D object's world opacity at a time.
    /// </summary>
    /// <param name="options">An active-state query for a 2D object.</param>
    /// <returns>Sample the 2D object's world opacity at a time.</returns>
    public double WorldOpacityAt(Object2dTimeOptions options) => (new Object2dAPI(ClientSessions.Transport(ClientConfiguration), ClientSessions.Transport(ClientConfiguration), ClientConfiguration)).WorldOpacityAt(new Model.Object2dTimeRequest(varObject: BindModel<Model.Object2d>(this.RawValue), time: options.Time)).Value;

    /// <summary>
    /// Sample the 2D object's world position at a time.
    /// </summary>
    /// <param name="time">The sample time in milliseconds.</param>
    /// <returns>Sample the 2D object's world position at a time.</returns>
    public Model.Vector2 WorldPositionAt(double time) =>
        this.WorldPositionAt(new Object2dTimeOptions { Time = time });

    /// <summary>
    /// Sample the 2D object's world position at a time.
    /// </summary>
    /// <param name="options">An active-state query for a 2D object.</param>
    /// <returns>Sample the 2D object's world position at a time.</returns>
    public Model.Vector2 WorldPositionAt(Object2dTimeOptions options) => (new Object2dAPI(ClientSessions.Transport(ClientConfiguration), ClientSessions.Transport(ClientConfiguration), ClientConfiguration)).WorldPositionAt(new Model.Object2dTimeRequest(varObject: BindModel<Model.Object2d>(this.RawValue), time: options.Time)).Value;

    /// <summary>
    /// Sample the 2D object's world rotation at a time.
    /// </summary>
    /// <param name="time">The sample time in milliseconds.</param>
    /// <returns>Sample the 2D object's world rotation at a time.</returns>
    public double WorldRotationAt(double time) =>
        this.WorldRotationAt(new Object2dTimeOptions { Time = time });

    /// <summary>
    /// Sample the 2D object's world rotation at a time.
    /// </summary>
    /// <param name="options">An active-state query for a 2D object.</param>
    /// <returns>Sample the 2D object's world rotation at a time.</returns>
    public double WorldRotationAt(Object2dTimeOptions options) => (new Object2dAPI(ClientSessions.Transport(ClientConfiguration), ClientSessions.Transport(ClientConfiguration), ClientConfiguration)).WorldRotationAt(new Model.Object2dTimeRequest(varObject: BindModel<Model.Object2d>(this.RawValue), time: options.Time)).Value;

    /// <summary>
    /// Sample the 2D object's world scale at a time.
    /// </summary>
    /// <param name="time">The sample time in milliseconds.</param>
    /// <returns>Sample the 2D object's world scale at a time.</returns>
    public Model.Vector2 WorldScaleAt(double time) =>
        this.WorldScaleAt(new Object2dTimeOptions { Time = time });

    /// <summary>
    /// Sample the 2D object's world scale at a time.
    /// </summary>
    /// <param name="options">An active-state query for a 2D object.</param>
    /// <returns>Sample the 2D object's world scale at a time.</returns>
    public Model.Vector2 WorldScaleAt(Object2dTimeOptions options) => (new Object2dAPI(ClientSessions.Transport(ClientConfiguration), ClientSessions.Transport(ClientConfiguration), ClientConfiguration)).WorldScaleAt(new Model.Object2dTimeRequest(varObject: BindModel<Model.Object2d>(this.RawValue), time: options.Time)).Value;
}
