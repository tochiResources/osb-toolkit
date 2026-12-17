#nullable disable
#pragma warning disable CS0108, CS0109, CS0114
using System;
using tochiRes.osbTK.Api;
using tochiRes.osbTK.Client;
using tochiRes.osbTK.Model;
using Model = tochiRes.osbTK.Model;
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
    /// <param name="Time">The sample time in milliseconds.</param>
    /// <returns>The sampled 2D object state</returns>
    public Model.Object2dState StateAt(double Time) =>
        this.StateAt(new Object2dStateOptions { Time = Time });

    /// <summary>
    /// Sample a 2D object node's transform, opacity and color state at a time.
    /// </summary>
    /// <param name="options">A request to sample a 2D node.</param>
    /// <returns>The sampled 2D object state</returns>
    public Model.Object2dState StateAt(Object2dStateOptions options) => (new Object2dAPI(ClientSessions.Transport(ClientConfiguration), ClientSessions.Transport(ClientConfiguration), ClientConfiguration)).StateAt(new Model.Object2dStateRequest(BindModel<Model.Node2d>(this.RawValue), options.Time));

    /// <summary>
    /// Append a child object to a 2D parent object and return the updated object.
    /// </summary>
    /// <param name="Child">The child node, storyboard sprite or storyboard layer/group to append.</param>
    /// <returns>Append a child object to a 2D parent object and return the updated object.</returns>
    public Object2dRuntime AddChild(Model.Node2dChild Child) =>
        this.AddChild(new Object2dAddChildOptions { Child = Child });

    /// <summary>
    /// Append a child object to a 2D parent object and return the updated object.
    /// </summary>
    /// <param name="options">Append a child to a 2D object.</param>
    /// <returns>Append a child object to a 2D parent object and return the updated object.</returns>
    public Object2dRuntime AddChild(Object2dAddChildOptions options) => (Object2dRuntime)CreateValueClient("Object2d", (new Object2dAPI(ClientSessions.Transport(ClientConfiguration), ClientSessions.Transport(ClientConfiguration), ClientConfiguration)).AddChild(new Model.Object2dAddChildRequest(options.Child, BindModel<Model.Object2d>(this.RawValue))));

    /// <summary>
    /// Append several children to a 2D parent object and return the updated object.
    /// </summary>
    /// <param name="Children">The child nodes, storyboard sprites and storyboard layers/groups to append.</param>
    /// <returns>Append several children to a 2D parent object and return the updated object.</returns>
    public Object2dRuntime AddChildren(List<Model.Node2dChild> Children) =>
        this.AddChildren(new Object2dAddChildrenOptions { Children = Children });

    /// <summary>
    /// Append several children to a 2D parent object and return the updated object.
    /// </summary>
    /// <param name="options">Append several children to a 2D object.</param>
    /// <returns>Append several children to a 2D parent object and return the updated object.</returns>
    public Object2dRuntime AddChildren(Object2dAddChildrenOptions options) => (Object2dRuntime)CreateValueClient("Object2d", (new Object2dAPI(ClientSessions.Transport(ClientConfiguration), ClientSessions.Transport(ClientConfiguration), ClientConfiguration)).AddChildren(new Model.Object2dAddChildrenRequest(options.Children, BindModel<Model.Object2d>(this.RawValue))));

    /// <summary>
    /// Sample the 2D object's local anchor at a time.
    /// </summary>
    /// <param name="Time">The sample time in milliseconds.</param>
    /// <returns>Sample the 2D object's local anchor at a time.</returns>
    public Model.Vector2 AnchorAt(double Time) =>
        this.AnchorAt(new Object2dTimeOptions { Time = Time });

    /// <summary>
    /// Sample the 2D object's local anchor at a time.
    /// </summary>
    /// <param name="options">An active-state query for a 2D object.</param>
    /// <returns>Sample the 2D object's local anchor at a time.</returns>
    public Model.Vector2 AnchorAt(Object2dTimeOptions options) => (new Object2dAPI(ClientSessions.Transport(ClientConfiguration), ClientSessions.Transport(ClientConfiguration), ClientConfiguration)).AnchorAt(new Model.Object2dTimeRequest(BindModel<Model.Object2d>(this.RawValue), options.Time)).Value;

    /// <summary>
    /// Sample the 2D object's local X anchor at a time.
    /// </summary>
    /// <param name="Time">The sample time in milliseconds.</param>
    /// <returns>Sample the 2D object's local X anchor at a time.</returns>
    public double AnchorXAt(double Time) =>
        this.AnchorXAt(new Object2dTimeOptions { Time = Time });

    /// <summary>
    /// Sample the 2D object's local X anchor at a time.
    /// </summary>
    /// <param name="options">An active-state query for a 2D object.</param>
    /// <returns>Sample the 2D object's local X anchor at a time.</returns>
    public double AnchorXAt(Object2dTimeOptions options) => (new Object2dAPI(ClientSessions.Transport(ClientConfiguration), ClientSessions.Transport(ClientConfiguration), ClientConfiguration)).AnchorXAt(new Model.Object2dTimeRequest(BindModel<Model.Object2d>(this.RawValue), options.Time)).Value;

    /// <summary>
    /// Sample the 2D object's local Y anchor at a time.
    /// </summary>
    /// <param name="Time">The sample time in milliseconds.</param>
    /// <returns>Sample the 2D object's local Y anchor at a time.</returns>
    public double AnchorYAt(double Time) =>
        this.AnchorYAt(new Object2dTimeOptions { Time = Time });

    /// <summary>
    /// Sample the 2D object's local Y anchor at a time.
    /// </summary>
    /// <param name="options">An active-state query for a 2D object.</param>
    /// <returns>Sample the 2D object's local Y anchor at a time.</returns>
    public double AnchorYAt(Object2dTimeOptions options) => (new Object2dAPI(ClientSessions.Transport(ClientConfiguration), ClientSessions.Transport(ClientConfiguration), ClientConfiguration)).AnchorYAt(new Model.Object2dTimeRequest(BindModel<Model.Object2d>(this.RawValue), options.Time)).Value;

    /// <summary>
    /// Apply a color command to the 2D object and its descendants.
    /// </summary>
    public void Color() =>
        this.Color(new Object2dColorOptions {  });

    /// <summary>
    /// Apply a color command to the 2D object and its descendants.
    /// </summary>
    /// <param name="Easing">The easing function.</param>
    public void Color(Model.EasingValue Easing) =>
        this.Color(new Object2dColorOptions { Easing = Easing });

    /// <summary>
    /// Apply a color command to the 2D object and its descendants.
    /// </summary>
    /// <param name="Easing">The easing function.</param>
    /// <param name="StartTime">The command start time in milliseconds.</param>
    public void Color(Model.EasingValue Easing, double StartTime) =>
        this.Color(new Object2dColorOptions { Easing = Easing, StartTime = StartTime });

    /// <summary>
    /// Apply a color command to the 2D object and its descendants.
    /// </summary>
    /// <param name="Easing">The easing function.</param>
    /// <param name="StartTime">The command start time in milliseconds.</param>
    /// <param name="EndTime">The command end time in milliseconds.</param>
    public void Color(Model.EasingValue Easing, double StartTime, double EndTime) =>
        this.Color(new Object2dColorOptions { Easing = Easing, StartTime = StartTime, EndTime = EndTime });

    /// <summary>
    /// Apply a color command to the 2D object and its descendants.
    /// </summary>
    /// <param name="Easing">The easing function.</param>
    /// <param name="StartTime">The command start time in milliseconds.</param>
    /// <param name="EndTime">The command end time in milliseconds.</param>
    /// <param name="Start">The color at the start.</param>
    public void Color(Model.EasingValue Easing, double StartTime, double EndTime, Model.Color4 Start) =>
        this.Color(new Object2dColorOptions { Easing = Easing, StartTime = StartTime, EndTime = EndTime, Start = Start });

    /// <summary>
    /// Apply a color command to the 2D object and its descendants.
    /// </summary>
    /// <param name="Easing">The easing function.</param>
    /// <param name="StartTime">The command start time in milliseconds.</param>
    /// <param name="EndTime">The command end time in milliseconds.</param>
    /// <param name="Start">The color at the start.</param>
    /// <param name="End">The color at the end.</param>
    public void Color(Model.EasingValue Easing, double StartTime, double EndTime, Model.Color4 Start, Model.Color4 End) =>
        this.Color(new Object2dColorOptions { Easing = Easing, StartTime = StartTime, EndTime = EndTime, Start = Start, End = End });

    /// <summary>
    /// Apply a color command to the 2D object and its descendants.
    /// </summary>
    /// <param name="Easing">The easing function.</param>
    /// <param name="StartTime">The command start time in milliseconds.</param>
    /// <param name="EndTime">The command end time in milliseconds.</param>
    /// <param name="Start">The color at the start.</param>
    /// <param name="End">The color at the end.</param>
    /// <param name="Color">A constant color value.</param>
    public void Color(Model.EasingValue Easing, double StartTime, double EndTime, Model.Color4 Start, Model.Color4 End, Model.Color4 Color) =>
        this.Color(new Object2dColorOptions { Easing = Easing, StartTime = StartTime, EndTime = EndTime, Start = Start, End = End, Color = Color });

    /// <summary>
    /// Apply a color command to the 2D object and its descendants.
    /// </summary>
    /// <param name="options">A 2D object color mutation request.</param>
    public void Color(Object2dColorOptions options)
    {
        (new Object2dAPI(ClientSessions.Transport(ClientConfiguration), ClientSessions.Transport(ClientConfiguration), ClientConfiguration)).Color(new Model.Object2dColorRequest(options.Color, options.Easing, options.End, options.EndTime, BindModel<Model.Object2d>(this.RawValue), options.Start, options.StartTime));
    }

    /// <summary>
    /// Sample the 2D object's color at a time.
    /// </summary>
    /// <param name="Time">The sample time in milliseconds.</param>
    /// <returns>Sample the 2D object's color at a time.</returns>
    public Model.Color4 ColorAt(double Time) =>
        this.ColorAt(new Object2dTimeOptions { Time = Time });

    /// <summary>
    /// Sample the 2D object's color at a time.
    /// </summary>
    /// <param name="options">An active-state query for a 2D object.</param>
    /// <returns>Sample the 2D object's color at a time.</returns>
    public Model.Color4 ColorAt(Object2dTimeOptions options) => (new Object2dAPI(ClientSessions.Transport(ClientConfiguration), ClientSessions.Transport(ClientConfiguration), ClientConfiguration)).ColorAt(new Model.Object2dTimeRequest(BindModel<Model.Object2d>(this.RawValue), options.Time)).Value;

    /// <summary>
    /// Apply a color-HSB command to the 2D object and its descendants.
    /// </summary>
    public void ColorHsb() =>
        this.ColorHsb(new Object2dColorOptions {  });

    /// <summary>
    /// Apply a color-HSB command to the 2D object and its descendants.
    /// </summary>
    /// <param name="Easing">The easing function.</param>
    public void ColorHsb(Model.EasingValue Easing) =>
        this.ColorHsb(new Object2dColorOptions { Easing = Easing });

    /// <summary>
    /// Apply a color-HSB command to the 2D object and its descendants.
    /// </summary>
    /// <param name="Easing">The easing function.</param>
    /// <param name="StartTime">The command start time in milliseconds.</param>
    public void ColorHsb(Model.EasingValue Easing, double StartTime) =>
        this.ColorHsb(new Object2dColorOptions { Easing = Easing, StartTime = StartTime });

    /// <summary>
    /// Apply a color-HSB command to the 2D object and its descendants.
    /// </summary>
    /// <param name="Easing">The easing function.</param>
    /// <param name="StartTime">The command start time in milliseconds.</param>
    /// <param name="EndTime">The command end time in milliseconds.</param>
    public void ColorHsb(Model.EasingValue Easing, double StartTime, double EndTime) =>
        this.ColorHsb(new Object2dColorOptions { Easing = Easing, StartTime = StartTime, EndTime = EndTime });

    /// <summary>
    /// Apply a color-HSB command to the 2D object and its descendants.
    /// </summary>
    /// <param name="Easing">The easing function.</param>
    /// <param name="StartTime">The command start time in milliseconds.</param>
    /// <param name="EndTime">The command end time in milliseconds.</param>
    /// <param name="Start">The color at the start.</param>
    public void ColorHsb(Model.EasingValue Easing, double StartTime, double EndTime, Model.Color4 Start) =>
        this.ColorHsb(new Object2dColorOptions { Easing = Easing, StartTime = StartTime, EndTime = EndTime, Start = Start });

    /// <summary>
    /// Apply a color-HSB command to the 2D object and its descendants.
    /// </summary>
    /// <param name="Easing">The easing function.</param>
    /// <param name="StartTime">The command start time in milliseconds.</param>
    /// <param name="EndTime">The command end time in milliseconds.</param>
    /// <param name="Start">The color at the start.</param>
    /// <param name="End">The color at the end.</param>
    public void ColorHsb(Model.EasingValue Easing, double StartTime, double EndTime, Model.Color4 Start, Model.Color4 End) =>
        this.ColorHsb(new Object2dColorOptions { Easing = Easing, StartTime = StartTime, EndTime = EndTime, Start = Start, End = End });

    /// <summary>
    /// Apply a color-HSB command to the 2D object and its descendants.
    /// </summary>
    /// <param name="Easing">The easing function.</param>
    /// <param name="StartTime">The command start time in milliseconds.</param>
    /// <param name="EndTime">The command end time in milliseconds.</param>
    /// <param name="Start">The color at the start.</param>
    /// <param name="End">The color at the end.</param>
    /// <param name="Color">A constant color value.</param>
    public void ColorHsb(Model.EasingValue Easing, double StartTime, double EndTime, Model.Color4 Start, Model.Color4 End, Model.Color4 Color) =>
        this.ColorHsb(new Object2dColorOptions { Easing = Easing, StartTime = StartTime, EndTime = EndTime, Start = Start, End = End, Color = Color });

    /// <summary>
    /// Apply a color-HSB command to the 2D object and its descendants.
    /// </summary>
    /// <param name="options">A 2D object color mutation request.</param>
    public void ColorHsb(Object2dColorOptions options)
    {
        (new Object2dAPI(ClientSessions.Transport(ClientConfiguration), ClientSessions.Transport(ClientConfiguration), ClientConfiguration)).ColorHsb(new Model.Object2dColorRequest(options.Color, options.Easing, options.End, options.EndTime, BindModel<Model.Object2d>(this.RawValue), options.Start, options.StartTime));
    }

    /// <summary>
    /// Sample the 2D object's color-HSB value at a time.
    /// </summary>
    /// <param name="Time">The sample time in milliseconds.</param>
    /// <returns>Sample the 2D object's color-HSB value at a time.</returns>
    public Model.Color4 ColorHsbAt(double Time) =>
        this.ColorHsbAt(new Object2dTimeOptions { Time = Time });

    /// <summary>
    /// Sample the 2D object's color-HSB value at a time.
    /// </summary>
    /// <param name="options">An active-state query for a 2D object.</param>
    /// <returns>Sample the 2D object's color-HSB value at a time.</returns>
    public Model.Color4 ColorHsbAt(Object2dTimeOptions options) => (new Object2dAPI(ClientSessions.Transport(ClientConfiguration), ClientSessions.Transport(ClientConfiguration), ClientConfiguration)).ColorHsbAt(new Model.Object2dTimeRequest(BindModel<Model.Object2d>(this.RawValue), options.Time)).Value;

    /// <summary>
    /// Configure the 2D object's state, flags and children and return its information.
    /// </summary>
    /// <param name="options">Update a 2D object's initial state and flags.</param>
    /// <returns>Configure the 2D object's state, flags and children and return its information.</returns>
    public Model.Object2dInfo Configure(Object2dConfigureOptions options) => (new Object2dAPI(ClientSessions.Transport(ClientConfiguration), ClientSessions.Transport(ClientConfiguration), ClientConfiguration)).Configure(new Model.Object2dConfigureRequest(options.CommandSplitThreshold, options.DofDisabled, options.DofLevel, options.Exclude, options.Layer, options.LodDisabled, options.LodLevel, options.Name, BindModel<Model.Object2d>(this.RawValue)));

    /// <summary>
    /// Apply an opacity fade command to the 2D object and its descendants.
    /// </summary>
    public void Fade() =>
        this.Fade(new Object2dFadeOptions {  });

    /// <summary>
    /// Apply an opacity fade command to the 2D object and its descendants.
    /// </summary>
    /// <param name="Easing">The easing function.</param>
    public void Fade(Model.EasingValue Easing) =>
        this.Fade(new Object2dFadeOptions { Easing = Easing });

    /// <summary>
    /// Apply an opacity fade command to the 2D object and its descendants.
    /// </summary>
    /// <param name="Easing">The easing function.</param>
    /// <param name="StartTime">The command start time in milliseconds.</param>
    public void Fade(Model.EasingValue Easing, double StartTime) =>
        this.Fade(new Object2dFadeOptions { Easing = Easing, StartTime = StartTime });

    /// <summary>
    /// Apply an opacity fade command to the 2D object and its descendants.
    /// </summary>
    /// <param name="Easing">The easing function.</param>
    /// <param name="StartTime">The command start time in milliseconds.</param>
    /// <param name="EndTime">The command end time in milliseconds.</param>
    public void Fade(Model.EasingValue Easing, double StartTime, double EndTime) =>
        this.Fade(new Object2dFadeOptions { Easing = Easing, StartTime = StartTime, EndTime = EndTime });

    /// <summary>
    /// Apply an opacity fade command to the 2D object and its descendants.
    /// </summary>
    /// <param name="Easing">The easing function.</param>
    /// <param name="StartTime">The command start time in milliseconds.</param>
    /// <param name="EndTime">The command end time in milliseconds.</param>
    /// <param name="Start">The opacity at the start.</param>
    public void Fade(Model.EasingValue Easing, double StartTime, double EndTime, double? Start) =>
        this.Fade(new Object2dFadeOptions { Easing = Easing, StartTime = StartTime, EndTime = EndTime, Start = Start });

    /// <summary>
    /// Apply an opacity fade command to the 2D object and its descendants.
    /// </summary>
    /// <param name="Easing">The easing function.</param>
    /// <param name="StartTime">The command start time in milliseconds.</param>
    /// <param name="EndTime">The command end time in milliseconds.</param>
    /// <param name="Start">The opacity at the start.</param>
    /// <param name="End">The opacity at the end.</param>
    public void Fade(Model.EasingValue Easing, double StartTime, double EndTime, double? Start, double? End) =>
        this.Fade(new Object2dFadeOptions { Easing = Easing, StartTime = StartTime, EndTime = EndTime, Start = Start, End = End });

    /// <summary>
    /// Apply an opacity fade command to the 2D object and its descendants.
    /// </summary>
    /// <param name="Easing">The easing function.</param>
    /// <param name="StartTime">The command start time in milliseconds.</param>
    /// <param name="EndTime">The command end time in milliseconds.</param>
    /// <param name="Start">The opacity at the start.</param>
    /// <param name="End">The opacity at the end.</param>
    /// <param name="Opacity">A constant opacity value.</param>
    public void Fade(Model.EasingValue Easing, double StartTime, double EndTime, double? Start, double? End, double? Opacity) =>
        this.Fade(new Object2dFadeOptions { Easing = Easing, StartTime = StartTime, EndTime = EndTime, Start = Start, End = End, Opacity = Opacity });

    /// <summary>
    /// Apply an opacity fade command to the 2D object and its descendants.
    /// </summary>
    /// <param name="options">A 2D object fade-opacity mutation request.</param>
    public void Fade(Object2dFadeOptions options)
    {
        (new Object2dAPI(ClientSessions.Transport(ClientConfiguration), ClientSessions.Transport(ClientConfiguration), ClientConfiguration)).Fade(new Model.Object2dFadeRequest(options.Easing, options.End, options.EndTime, BindModel<Model.Object2d>(this.RawValue), options.Opacity, options.Start, options.StartTime));
    }

    /// <summary>
    /// Return the 2D object's identity, hierarchy and configuration information.
    /// </summary>
    /// <returns>Return the 2D object's identity, hierarchy and configuration information.</returns>
    public Model.Object2dInfo Info() => (new Object2dAPI(ClientSessions.Transport(ClientConfiguration), ClientSessions.Transport(ClientConfiguration), ClientConfiguration)).Info(new Model.Object2dRequest(BindModel<Model.Object2d>(this.RawValue)));

    /// <summary>
    /// Return whether the 2D object has active commands at a time.
    /// </summary>
    /// <param name="Time">The sample time in milliseconds.</param>
    /// <returns>Return whether the 2D object has active commands at a time.</returns>
    public bool IsActive(double Time) =>
        this.IsActive(new Object2dTimeOptions { Time = Time });

    /// <summary>
    /// Return whether the 2D object has active commands at a time.
    /// </summary>
    /// <param name="options">An active-state query for a 2D object.</param>
    /// <returns>Return whether the 2D object has active commands at a time.</returns>
    public bool IsActive(Object2dTimeOptions options) => (new Object2dAPI(ClientSessions.Transport(ClientConfiguration), ClientSessions.Transport(ClientConfiguration), ClientConfiguration)).IsActive(new Model.Object2dTimeRequest(BindModel<Model.Object2d>(this.RawValue), options.Time)).Value;

    /// <summary>
    /// Sample the 2D object's opacity at a time.
    /// </summary>
    /// <param name="Time">The sample time in milliseconds.</param>
    /// <returns>Sample the 2D object's opacity at a time.</returns>
    public double OpacityAt(double Time) =>
        this.OpacityAt(new Object2dTimeOptions { Time = Time });

    /// <summary>
    /// Sample the 2D object's opacity at a time.
    /// </summary>
    /// <param name="options">An active-state query for a 2D object.</param>
    /// <returns>Sample the 2D object's opacity at a time.</returns>
    public double OpacityAt(Object2dTimeOptions options) => (new Object2dAPI(ClientSessions.Transport(ClientConfiguration), ClientSessions.Transport(ClientConfiguration), ClientConfiguration)).OpacityAt(new Model.Object2dTimeRequest(BindModel<Model.Object2d>(this.RawValue), options.Time)).Value;

    /// <summary>
    /// Return the 2D object's parent in its scene tree, when present.
    /// </summary>
    /// <returns>Return the 2D object's parent in its scene tree, when present.</returns>
    public Model.OptionalObject2dResult Parent() =>
        this.Parent(new ParentOptions {  });

    /// <summary>
    /// Return the 2D object's parent in its scene tree, when present.
    /// </summary>
    /// <param name="Scene">The root scene, when resolving a scene child parent.</param>
    /// <returns>Return the 2D object's parent in its scene tree, when present.</returns>
    public Model.OptionalObject2dResult Parent(Model.Scene2d Scene) =>
        this.Parent(new ParentOptions { Scene = Scene });

    /// <summary>
    /// Return the 2D object's parent in its scene tree, when present.
    /// </summary>
    /// <param name="Scene">The root scene, when resolving a scene child parent.</param>
    /// <param name="Scene3d">The root 3D scene, when resolving a scene child parent.</param>
    /// <returns>Return the 2D object's parent in its scene tree, when present.</returns>
    public Model.OptionalObject2dResult Parent(Model.Scene2d Scene, Model.Scene3d Scene3d) =>
        this.Parent(new ParentOptions { Scene = Scene, Scene3d = Scene3d });

    /// <summary>
    /// Return the 2D object's parent in its scene tree, when present.
    /// </summary>
    /// <param name="options">A request for the current object's parent in a tree.</param>
    /// <returns>Return the 2D object's parent in its scene tree, when present.</returns>
    public Model.OptionalObject2dResult Parent(ParentOptions options) => (new Object2dAPI(ClientSessions.Transport(ClientConfiguration), ClientSessions.Transport(ClientConfiguration), ClientConfiguration)).Parent(new Model.ParentRequest(BindModel<Model.Object2d>(this.RawValue), null, options.Scene, options.Scene3d));

    /// <summary>
    /// Sample the 2D object's local position at a time.
    /// </summary>
    /// <param name="Time">The sample time in milliseconds.</param>
    /// <returns>Sample the 2D object's local position at a time.</returns>
    public Model.Vector2 PositionAt(double Time) =>
        this.PositionAt(new Object2dTimeOptions { Time = Time });

    /// <summary>
    /// Sample the 2D object's local position at a time.
    /// </summary>
    /// <param name="options">An active-state query for a 2D object.</param>
    /// <returns>Sample the 2D object's local position at a time.</returns>
    public Model.Vector2 PositionAt(Object2dTimeOptions options) => (new Object2dAPI(ClientSessions.Transport(ClientConfiguration), ClientSessions.Transport(ClientConfiguration), ClientConfiguration)).PositionAt(new Model.Object2dTimeRequest(BindModel<Model.Object2d>(this.RawValue), options.Time)).Value;

    /// <summary>
    /// Sample the 2D object's local X position at a time.
    /// </summary>
    /// <param name="Time">The sample time in milliseconds.</param>
    /// <returns>Sample the 2D object's local X position at a time.</returns>
    public double PositionXAt(double Time) =>
        this.PositionXAt(new Object2dTimeOptions { Time = Time });

    /// <summary>
    /// Sample the 2D object's local X position at a time.
    /// </summary>
    /// <param name="options">An active-state query for a 2D object.</param>
    /// <returns>Sample the 2D object's local X position at a time.</returns>
    public double PositionXAt(Object2dTimeOptions options) => (new Object2dAPI(ClientSessions.Transport(ClientConfiguration), ClientSessions.Transport(ClientConfiguration), ClientConfiguration)).PositionXAt(new Model.Object2dTimeRequest(BindModel<Model.Object2d>(this.RawValue), options.Time)).Value;

    /// <summary>
    /// Sample the 2D object's local Y position at a time.
    /// </summary>
    /// <param name="Time">The sample time in milliseconds.</param>
    /// <returns>Sample the 2D object's local Y position at a time.</returns>
    public double PositionYAt(double Time) =>
        this.PositionYAt(new Object2dTimeOptions { Time = Time });

    /// <summary>
    /// Sample the 2D object's local Y position at a time.
    /// </summary>
    /// <param name="options">An active-state query for a 2D object.</param>
    /// <returns>Sample the 2D object's local Y position at a time.</returns>
    public double PositionYAt(Object2dTimeOptions options) => (new Object2dAPI(ClientSessions.Transport(ClientConfiguration), ClientSessions.Transport(ClientConfiguration), ClientConfiguration)).PositionYAt(new Model.Object2dTimeRequest(BindModel<Model.Object2d>(this.RawValue), options.Time)).Value;

    /// <summary>
    /// Remove a child by index from a 2D parent object and return the updated object.
    /// </summary>
    /// <param name="Index">The zero-based child index.</param>
    /// <returns>Remove a child by index from a 2D parent object and return the updated object.</returns>
    public Object2dRuntime RemoveChild(int Index) =>
        this.RemoveChild(new Object2dRemoveChildOptions { Index = Index });

    /// <summary>
    /// Remove a child by index from a 2D parent object and return the updated object.
    /// </summary>
    /// <param name="options">Remove a child from a 2D object by index.</param>
    /// <returns>Remove a child by index from a 2D parent object and return the updated object.</returns>
    public Object2dRuntime RemoveChild(Object2dRemoveChildOptions options) => (Object2dRuntime)CreateValueClient("Object2d", (new Object2dAPI(ClientSessions.Transport(ClientConfiguration), ClientSessions.Transport(ClientConfiguration), ClientConfiguration)).RemoveChild(new Model.Object2dRemoveChildRequest(options.Index, BindModel<Model.Object2d>(this.RawValue))));

    /// <summary>
    /// Remove several children by index from a 2D parent object and return the updated object.
    /// </summary>
    /// <param name="Indexes">The zero-based child indexes.</param>
    /// <returns>Remove several children by index from a 2D parent object and return the updated object.</returns>
    public Object2dRuntime RemoveChildren(List<int> Indexes) =>
        this.RemoveChildren(new Object2dRemoveChildrenOptions { Indexes = Indexes });

    /// <summary>
    /// Remove several children by index from a 2D parent object and return the updated object.
    /// </summary>
    /// <param name="options">Remove several children from a 2D object by index.</param>
    /// <returns>Remove several children by index from a 2D parent object and return the updated object.</returns>
    public Object2dRuntime RemoveChildren(Object2dRemoveChildrenOptions options) => (Object2dRuntime)CreateValueClient("Object2d", (new Object2dAPI(ClientSessions.Transport(ClientConfiguration), ClientSessions.Transport(ClientConfiguration), ClientConfiguration)).RemoveChildren(new Model.Object2dRemoveChildrenRequest(options.Indexes, BindModel<Model.Object2d>(this.RawValue))));

    /// <summary>
    /// Sample the 2D object's local rotation at a time.
    /// </summary>
    /// <param name="Time">The sample time in milliseconds.</param>
    /// <returns>Sample the 2D object's local rotation at a time.</returns>
    public double RotationAt(double Time) =>
        this.RotationAt(new Object2dTimeOptions { Time = Time });

    /// <summary>
    /// Sample the 2D object's local rotation at a time.
    /// </summary>
    /// <param name="options">An active-state query for a 2D object.</param>
    /// <returns>Sample the 2D object's local rotation at a time.</returns>
    public double RotationAt(Object2dTimeOptions options) => (new Object2dAPI(ClientSessions.Transport(ClientConfiguration), ClientSessions.Transport(ClientConfiguration), ClientConfiguration)).RotationAt(new Model.Object2dTimeRequest(BindModel<Model.Object2d>(this.RawValue), options.Time)).Value;

    /// <summary>
    /// Sample the 2D object's local X rotation at a time.
    /// </summary>
    /// <param name="Time">The sample time in milliseconds.</param>
    /// <returns>Sample the 2D object's local X rotation at a time.</returns>
    public double RotationXAt(double Time) =>
        this.RotationXAt(new Object2dTimeOptions { Time = Time });

    /// <summary>
    /// Sample the 2D object's local X rotation at a time.
    /// </summary>
    /// <param name="options">An active-state query for a 2D object.</param>
    /// <returns>Sample the 2D object's local X rotation at a time.</returns>
    public double RotationXAt(Object2dTimeOptions options) => (new Object2dAPI(ClientSessions.Transport(ClientConfiguration), ClientSessions.Transport(ClientConfiguration), ClientConfiguration)).RotationXAt(new Model.Object2dTimeRequest(BindModel<Model.Object2d>(this.RawValue), options.Time)).Value;

    /// <summary>
    /// Sample the 2D object's local Y rotation at a time.
    /// </summary>
    /// <param name="Time">The sample time in milliseconds.</param>
    /// <returns>Sample the 2D object's local Y rotation at a time.</returns>
    public double RotationYAt(double Time) =>
        this.RotationYAt(new Object2dTimeOptions { Time = Time });

    /// <summary>
    /// Sample the 2D object's local Y rotation at a time.
    /// </summary>
    /// <param name="options">An active-state query for a 2D object.</param>
    /// <returns>Sample the 2D object's local Y rotation at a time.</returns>
    public double RotationYAt(Object2dTimeOptions options) => (new Object2dAPI(ClientSessions.Transport(ClientConfiguration), ClientSessions.Transport(ClientConfiguration), ClientConfiguration)).RotationYAt(new Model.Object2dTimeRequest(BindModel<Model.Object2d>(this.RawValue), options.Time)).Value;

    /// <summary>
    /// Sample the 2D object's local scale at a time.
    /// </summary>
    /// <param name="Time">The sample time in milliseconds.</param>
    /// <returns>Sample the 2D object's local scale at a time.</returns>
    public Model.Vector2 ScaleAt(double Time) =>
        this.ScaleAt(new Object2dTimeOptions { Time = Time });

    /// <summary>
    /// Sample the 2D object's local scale at a time.
    /// </summary>
    /// <param name="options">An active-state query for a 2D object.</param>
    /// <returns>Sample the 2D object's local scale at a time.</returns>
    public Model.Vector2 ScaleAt(Object2dTimeOptions options) => (new Object2dAPI(ClientSessions.Transport(ClientConfiguration), ClientSessions.Transport(ClientConfiguration), ClientConfiguration)).ScaleAt(new Model.Object2dTimeRequest(BindModel<Model.Object2d>(this.RawValue), options.Time)).Value;

    /// <summary>
    /// Sample the 2D object's local X scale at a time.
    /// </summary>
    /// <param name="Time">The sample time in milliseconds.</param>
    /// <returns>Sample the 2D object's local X scale at a time.</returns>
    public double ScaleXAt(double Time) =>
        this.ScaleXAt(new Object2dTimeOptions { Time = Time });

    /// <summary>
    /// Sample the 2D object's local X scale at a time.
    /// </summary>
    /// <param name="options">An active-state query for a 2D object.</param>
    /// <returns>Sample the 2D object's local X scale at a time.</returns>
    public double ScaleXAt(Object2dTimeOptions options) => (new Object2dAPI(ClientSessions.Transport(ClientConfiguration), ClientSessions.Transport(ClientConfiguration), ClientConfiguration)).ScaleXAt(new Model.Object2dTimeRequest(BindModel<Model.Object2d>(this.RawValue), options.Time)).Value;

    /// <summary>
    /// Sample the 2D object's local Y scale at a time.
    /// </summary>
    /// <param name="Time">The sample time in milliseconds.</param>
    /// <returns>Sample the 2D object's local Y scale at a time.</returns>
    public double ScaleYAt(double Time) =>
        this.ScaleYAt(new Object2dTimeOptions { Time = Time });

    /// <summary>
    /// Sample the 2D object's local Y scale at a time.
    /// </summary>
    /// <param name="options">An active-state query for a 2D object.</param>
    /// <returns>Sample the 2D object's local Y scale at a time.</returns>
    public double ScaleYAt(Object2dTimeOptions options) => (new Object2dAPI(ClientSessions.Transport(ClientConfiguration), ClientSessions.Transport(ClientConfiguration), ClientConfiguration)).ScaleYAt(new Model.Object2dTimeRequest(BindModel<Model.Object2d>(this.RawValue), options.Time)).Value;

    /// <summary>
    /// Set whether the 2D object is excluded from output.
    /// </summary>
    /// <param name="Exclude">Whether the object is excluded from output.</param>
    public void SetExclude(bool Exclude) =>
        this.SetExclude(new Object2dExcludeOptions { Exclude = Exclude });

    /// <summary>
    /// Set whether the 2D object is excluded from output.
    /// </summary>
    /// <param name="options">A 2D object exclusion mutation request.</param>
    public void SetExclude(Object2dExcludeOptions options)
    {
        (new Object2dAPI(ClientSessions.Transport(ClientConfiguration), ClientSessions.Transport(ClientConfiguration), ClientConfiguration)).SetExclude(new Model.Object2dExcludeRequest(options.Exclude, BindModel<Model.Object2d>(this.RawValue)));
    }

    /// <summary>
    /// Return the 2D object subtree's keyframed time span.
    /// </summary>
    /// <returns>Return the 2D object subtree's keyframed time span.</returns>
    public Model.TimeRangeResult TimeRange() => (new Object2dAPI(ClientSessions.Transport(ClientConfiguration), ClientSessions.Transport(ClientConfiguration), ClientConfiguration)).TimeRange(new Model.Object2dTimeRangeRequest(BindModel<Model.Object2d>(this.RawValue)));

    /// <summary>
    /// Sample the 2D object's world anchor at a time.
    /// </summary>
    /// <param name="Time">The sample time in milliseconds.</param>
    /// <returns>Sample the 2D object's world anchor at a time.</returns>
    public Model.Vector2 WorldAnchorAt(double Time) =>
        this.WorldAnchorAt(new Object2dTimeOptions { Time = Time });

    /// <summary>
    /// Sample the 2D object's world anchor at a time.
    /// </summary>
    /// <param name="options">An active-state query for a 2D object.</param>
    /// <returns>Sample the 2D object's world anchor at a time.</returns>
    public Model.Vector2 WorldAnchorAt(Object2dTimeOptions options) => (new Object2dAPI(ClientSessions.Transport(ClientConfiguration), ClientSessions.Transport(ClientConfiguration), ClientConfiguration)).WorldAnchorAt(new Model.Object2dTimeRequest(BindModel<Model.Object2d>(this.RawValue), options.Time)).Value;

    /// <summary>
    /// Sample the 2D object's world color at a time.
    /// </summary>
    /// <param name="Time">The sample time in milliseconds.</param>
    /// <returns>Sample the 2D object's world color at a time.</returns>
    public Model.Color4 WorldColorAt(double Time) =>
        this.WorldColorAt(new Object2dTimeOptions { Time = Time });

    /// <summary>
    /// Sample the 2D object's world color at a time.
    /// </summary>
    /// <param name="options">An active-state query for a 2D object.</param>
    /// <returns>Sample the 2D object's world color at a time.</returns>
    public Model.Color4 WorldColorAt(Object2dTimeOptions options) => (new Object2dAPI(ClientSessions.Transport(ClientConfiguration), ClientSessions.Transport(ClientConfiguration), ClientConfiguration)).WorldColorAt(new Model.Object2dTimeRequest(BindModel<Model.Object2d>(this.RawValue), options.Time)).Value;

    /// <summary>
    /// Sample the 2D object's world opacity at a time.
    /// </summary>
    /// <param name="Time">The sample time in milliseconds.</param>
    /// <returns>Sample the 2D object's world opacity at a time.</returns>
    public double WorldOpacityAt(double Time) =>
        this.WorldOpacityAt(new Object2dTimeOptions { Time = Time });

    /// <summary>
    /// Sample the 2D object's world opacity at a time.
    /// </summary>
    /// <param name="options">An active-state query for a 2D object.</param>
    /// <returns>Sample the 2D object's world opacity at a time.</returns>
    public double WorldOpacityAt(Object2dTimeOptions options) => (new Object2dAPI(ClientSessions.Transport(ClientConfiguration), ClientSessions.Transport(ClientConfiguration), ClientConfiguration)).WorldOpacityAt(new Model.Object2dTimeRequest(BindModel<Model.Object2d>(this.RawValue), options.Time)).Value;

    /// <summary>
    /// Sample the 2D object's world position at a time.
    /// </summary>
    /// <param name="Time">The sample time in milliseconds.</param>
    /// <returns>Sample the 2D object's world position at a time.</returns>
    public Model.Vector2 WorldPositionAt(double Time) =>
        this.WorldPositionAt(new Object2dTimeOptions { Time = Time });

    /// <summary>
    /// Sample the 2D object's world position at a time.
    /// </summary>
    /// <param name="options">An active-state query for a 2D object.</param>
    /// <returns>Sample the 2D object's world position at a time.</returns>
    public Model.Vector2 WorldPositionAt(Object2dTimeOptions options) => (new Object2dAPI(ClientSessions.Transport(ClientConfiguration), ClientSessions.Transport(ClientConfiguration), ClientConfiguration)).WorldPositionAt(new Model.Object2dTimeRequest(BindModel<Model.Object2d>(this.RawValue), options.Time)).Value;

    /// <summary>
    /// Sample the 2D object's world rotation at a time.
    /// </summary>
    /// <param name="Time">The sample time in milliseconds.</param>
    /// <returns>Sample the 2D object's world rotation at a time.</returns>
    public double WorldRotationAt(double Time) =>
        this.WorldRotationAt(new Object2dTimeOptions { Time = Time });

    /// <summary>
    /// Sample the 2D object's world rotation at a time.
    /// </summary>
    /// <param name="options">An active-state query for a 2D object.</param>
    /// <returns>Sample the 2D object's world rotation at a time.</returns>
    public double WorldRotationAt(Object2dTimeOptions options) => (new Object2dAPI(ClientSessions.Transport(ClientConfiguration), ClientSessions.Transport(ClientConfiguration), ClientConfiguration)).WorldRotationAt(new Model.Object2dTimeRequest(BindModel<Model.Object2d>(this.RawValue), options.Time)).Value;

    /// <summary>
    /// Sample the 2D object's world scale at a time.
    /// </summary>
    /// <param name="Time">The sample time in milliseconds.</param>
    /// <returns>Sample the 2D object's world scale at a time.</returns>
    public Model.Vector2 WorldScaleAt(double Time) =>
        this.WorldScaleAt(new Object2dTimeOptions { Time = Time });

    /// <summary>
    /// Sample the 2D object's world scale at a time.
    /// </summary>
    /// <param name="options">An active-state query for a 2D object.</param>
    /// <returns>Sample the 2D object's world scale at a time.</returns>
    public Model.Vector2 WorldScaleAt(Object2dTimeOptions options) => (new Object2dAPI(ClientSessions.Transport(ClientConfiguration), ClientSessions.Transport(ClientConfiguration), ClientConfiguration)).WorldScaleAt(new Model.Object2dTimeRequest(BindModel<Model.Object2d>(this.RawValue), options.Time)).Value;
}
