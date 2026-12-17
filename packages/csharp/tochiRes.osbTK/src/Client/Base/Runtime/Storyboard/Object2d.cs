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
    /// Apply a color command to the 2D object and its descendants.
    /// </summary>
    public void Color() =>
        this.Color(new Object2dColorOptions {  });

    /// <summary>
    /// Apply a color command to the 2D object and its descendants.
    /// </summary>
    /// <param name="Color">A constant color value.</param>
    public void Color(Model.Color4 Color) =>
        this.Color(new Object2dColorOptions { Color = Color });

    /// <summary>
    /// Apply a color command to the 2D object and its descendants.
    /// </summary>
    /// <param name="Color">A constant color value.</param>
    /// <param name="CubicBezier">An optional cubic-bezier easing.</param>
    public void Color(Model.Color4 Color, Model.CubicBezierEasing CubicBezier) =>
        this.Color(new Object2dColorOptions { Color = Color, CubicBezier = CubicBezier });

    /// <summary>
    /// Apply a color command to the 2D object and its descendants.
    /// </summary>
    /// <param name="Color">A constant color value.</param>
    /// <param name="CubicBezier">An optional cubic-bezier easing.</param>
    /// <param name="Easing">The easing function.</param>
    public void Color(Model.Color4 Color, Model.CubicBezierEasing CubicBezier, Model.Easing Easing) =>
        this.Color(new Object2dColorOptions { Color = Color, CubicBezier = CubicBezier, Easing = Easing });

    /// <summary>
    /// Apply a color command to the 2D object and its descendants.
    /// </summary>
    /// <param name="Color">A constant color value.</param>
    /// <param name="CubicBezier">An optional cubic-bezier easing.</param>
    /// <param name="Easing">The easing function.</param>
    /// <param name="End">The color at the end.</param>
    public void Color(Model.Color4 Color, Model.CubicBezierEasing CubicBezier, Model.Easing Easing, Model.Color4 End) =>
        this.Color(new Object2dColorOptions { Color = Color, CubicBezier = CubicBezier, Easing = Easing, End = End });

    /// <summary>
    /// Apply a color command to the 2D object and its descendants.
    /// </summary>
    /// <param name="Color">A constant color value.</param>
    /// <param name="CubicBezier">An optional cubic-bezier easing.</param>
    /// <param name="Easing">The easing function.</param>
    /// <param name="End">The color at the end.</param>
    /// <param name="EndTime">The command end time in milliseconds.</param>
    public void Color(Model.Color4 Color, Model.CubicBezierEasing CubicBezier, Model.Easing Easing, Model.Color4 End, double EndTime) =>
        this.Color(new Object2dColorOptions { Color = Color, CubicBezier = CubicBezier, Easing = Easing, End = End, EndTime = EndTime });

    /// <summary>
    /// Apply a color command to the 2D object and its descendants.
    /// </summary>
    /// <param name="Color">A constant color value.</param>
    /// <param name="CubicBezier">An optional cubic-bezier easing.</param>
    /// <param name="Easing">The easing function.</param>
    /// <param name="End">The color at the end.</param>
    /// <param name="EndTime">The command end time in milliseconds.</param>
    /// <param name="Start">The color at the start.</param>
    public void Color(Model.Color4 Color, Model.CubicBezierEasing CubicBezier, Model.Easing Easing, Model.Color4 End, double EndTime, Model.Color4 Start) =>
        this.Color(new Object2dColorOptions { Color = Color, CubicBezier = CubicBezier, Easing = Easing, End = End, EndTime = EndTime, Start = Start });

    /// <summary>
    /// Apply a color command to the 2D object and its descendants.
    /// </summary>
    /// <param name="Color">A constant color value.</param>
    /// <param name="CubicBezier">An optional cubic-bezier easing.</param>
    /// <param name="Easing">The easing function.</param>
    /// <param name="End">The color at the end.</param>
    /// <param name="EndTime">The command end time in milliseconds.</param>
    /// <param name="Start">The color at the start.</param>
    /// <param name="StartTime">The command start time in milliseconds.</param>
    public void Color(Model.Color4 Color, Model.CubicBezierEasing CubicBezier, Model.Easing Easing, Model.Color4 End, double EndTime, Model.Color4 Start, double StartTime) =>
        this.Color(new Object2dColorOptions { Color = Color, CubicBezier = CubicBezier, Easing = Easing, End = End, EndTime = EndTime, Start = Start, StartTime = StartTime });

    /// <summary>
    /// Apply a color command to the 2D object and its descendants.
    /// </summary>
    /// <param name="options">A 2D object color mutation request.</param>
    public void Color(Object2dColorOptions options)
    {
        (new Object2dAPI(ClientSessions.Transport(ClientConfiguration), ClientSessions.Transport(ClientConfiguration), ClientConfiguration)).Color(new Model.Object2dColorRequest(options.Color, options.CubicBezier, options.Easing, options.End, options.EndTime, BindModel<Model.Object2d>(this.RawValue), options.Start, options.StartTime));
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
    /// <param name="Color">A constant color value.</param>
    public void ColorHsb(Model.Color4 Color) =>
        this.ColorHsb(new Object2dColorOptions { Color = Color });

    /// <summary>
    /// Apply a color-HSB command to the 2D object and its descendants.
    /// </summary>
    /// <param name="Color">A constant color value.</param>
    /// <param name="CubicBezier">An optional cubic-bezier easing.</param>
    public void ColorHsb(Model.Color4 Color, Model.CubicBezierEasing CubicBezier) =>
        this.ColorHsb(new Object2dColorOptions { Color = Color, CubicBezier = CubicBezier });

    /// <summary>
    /// Apply a color-HSB command to the 2D object and its descendants.
    /// </summary>
    /// <param name="Color">A constant color value.</param>
    /// <param name="CubicBezier">An optional cubic-bezier easing.</param>
    /// <param name="Easing">The easing function.</param>
    public void ColorHsb(Model.Color4 Color, Model.CubicBezierEasing CubicBezier, Model.Easing Easing) =>
        this.ColorHsb(new Object2dColorOptions { Color = Color, CubicBezier = CubicBezier, Easing = Easing });

    /// <summary>
    /// Apply a color-HSB command to the 2D object and its descendants.
    /// </summary>
    /// <param name="Color">A constant color value.</param>
    /// <param name="CubicBezier">An optional cubic-bezier easing.</param>
    /// <param name="Easing">The easing function.</param>
    /// <param name="End">The color at the end.</param>
    public void ColorHsb(Model.Color4 Color, Model.CubicBezierEasing CubicBezier, Model.Easing Easing, Model.Color4 End) =>
        this.ColorHsb(new Object2dColorOptions { Color = Color, CubicBezier = CubicBezier, Easing = Easing, End = End });

    /// <summary>
    /// Apply a color-HSB command to the 2D object and its descendants.
    /// </summary>
    /// <param name="Color">A constant color value.</param>
    /// <param name="CubicBezier">An optional cubic-bezier easing.</param>
    /// <param name="Easing">The easing function.</param>
    /// <param name="End">The color at the end.</param>
    /// <param name="EndTime">The command end time in milliseconds.</param>
    public void ColorHsb(Model.Color4 Color, Model.CubicBezierEasing CubicBezier, Model.Easing Easing, Model.Color4 End, double EndTime) =>
        this.ColorHsb(new Object2dColorOptions { Color = Color, CubicBezier = CubicBezier, Easing = Easing, End = End, EndTime = EndTime });

    /// <summary>
    /// Apply a color-HSB command to the 2D object and its descendants.
    /// </summary>
    /// <param name="Color">A constant color value.</param>
    /// <param name="CubicBezier">An optional cubic-bezier easing.</param>
    /// <param name="Easing">The easing function.</param>
    /// <param name="End">The color at the end.</param>
    /// <param name="EndTime">The command end time in milliseconds.</param>
    /// <param name="Start">The color at the start.</param>
    public void ColorHsb(Model.Color4 Color, Model.CubicBezierEasing CubicBezier, Model.Easing Easing, Model.Color4 End, double EndTime, Model.Color4 Start) =>
        this.ColorHsb(new Object2dColorOptions { Color = Color, CubicBezier = CubicBezier, Easing = Easing, End = End, EndTime = EndTime, Start = Start });

    /// <summary>
    /// Apply a color-HSB command to the 2D object and its descendants.
    /// </summary>
    /// <param name="Color">A constant color value.</param>
    /// <param name="CubicBezier">An optional cubic-bezier easing.</param>
    /// <param name="Easing">The easing function.</param>
    /// <param name="End">The color at the end.</param>
    /// <param name="EndTime">The command end time in milliseconds.</param>
    /// <param name="Start">The color at the start.</param>
    /// <param name="StartTime">The command start time in milliseconds.</param>
    public void ColorHsb(Model.Color4 Color, Model.CubicBezierEasing CubicBezier, Model.Easing Easing, Model.Color4 End, double EndTime, Model.Color4 Start, double StartTime) =>
        this.ColorHsb(new Object2dColorOptions { Color = Color, CubicBezier = CubicBezier, Easing = Easing, End = End, EndTime = EndTime, Start = Start, StartTime = StartTime });

    /// <summary>
    /// Apply a color-HSB command to the 2D object and its descendants.
    /// </summary>
    /// <param name="options">A 2D object color mutation request.</param>
    public void ColorHsb(Object2dColorOptions options)
    {
        (new Object2dAPI(ClientSessions.Transport(ClientConfiguration), ClientSessions.Transport(ClientConfiguration), ClientConfiguration)).ColorHsb(new Model.Object2dColorRequest(options.Color, options.CubicBezier, options.Easing, options.End, options.EndTime, BindModel<Model.Object2d>(this.RawValue), options.Start, options.StartTime));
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
    public Model.Object2dInfo Configure(Object2dConfigureOptions options) => (new Object2dAPI(ClientSessions.Transport(ClientConfiguration), ClientSessions.Transport(ClientConfiguration), ClientConfiguration)).Configure(new Model.Object2dConfigureRequest(options.Additive, options.Anchor, options.BitmapSize, options.Color, options.CommandSplitThreshold, options.DofDisabled, options.DofLevel, options.End, options.Exclude, options.Faces, options.FlipH, options.FlipV, options.Layer, options.LodDisabled, options.LodLevel, options.Materials, options.Name, BindModel<Model.Object2d>(this.RawValue), options.Opacity, options.Origin, options.Points, options.Position, options.Rotation, options.Scale, options.Start, options.TexturePath, options.Thickness, options.Vertices));

    /// <summary>
    /// Apply an opacity fade command to the 2D object and its descendants.
    /// </summary>
    public void Fade() =>
        this.Fade(new Object2dFadeOptions {  });

    /// <summary>
    /// Apply an opacity fade command to the 2D object and its descendants.
    /// </summary>
    /// <param name="Easing">The easing function.</param>
    public void Fade(Model.Easing Easing) =>
        this.Fade(new Object2dFadeOptions { Easing = Easing });

    /// <summary>
    /// Apply an opacity fade command to the 2D object and its descendants.
    /// </summary>
    /// <param name="Easing">The easing function.</param>
    /// <param name="End">The opacity at the end.</param>
    public void Fade(Model.Easing Easing, double? End) =>
        this.Fade(new Object2dFadeOptions { Easing = Easing, End = End });

    /// <summary>
    /// Apply an opacity fade command to the 2D object and its descendants.
    /// </summary>
    /// <param name="Easing">The easing function.</param>
    /// <param name="End">The opacity at the end.</param>
    /// <param name="EndTime">The command end time in milliseconds.</param>
    public void Fade(Model.Easing Easing, double? End, double EndTime) =>
        this.Fade(new Object2dFadeOptions { Easing = Easing, End = End, EndTime = EndTime });

    /// <summary>
    /// Apply an opacity fade command to the 2D object and its descendants.
    /// </summary>
    /// <param name="Easing">The easing function.</param>
    /// <param name="End">The opacity at the end.</param>
    /// <param name="EndTime">The command end time in milliseconds.</param>
    /// <param name="Opacity">A constant opacity value.</param>
    public void Fade(Model.Easing Easing, double? End, double EndTime, double? Opacity) =>
        this.Fade(new Object2dFadeOptions { Easing = Easing, End = End, EndTime = EndTime, Opacity = Opacity });

    /// <summary>
    /// Apply an opacity fade command to the 2D object and its descendants.
    /// </summary>
    /// <param name="Easing">The easing function.</param>
    /// <param name="End">The opacity at the end.</param>
    /// <param name="EndTime">The command end time in milliseconds.</param>
    /// <param name="Opacity">A constant opacity value.</param>
    /// <param name="Start">The opacity at the start.</param>
    public void Fade(Model.Easing Easing, double? End, double EndTime, double? Opacity, double? Start) =>
        this.Fade(new Object2dFadeOptions { Easing = Easing, End = End, EndTime = EndTime, Opacity = Opacity, Start = Start });

    /// <summary>
    /// Apply an opacity fade command to the 2D object and its descendants.
    /// </summary>
    /// <param name="Easing">The easing function.</param>
    /// <param name="End">The opacity at the end.</param>
    /// <param name="EndTime">The command end time in milliseconds.</param>
    /// <param name="Opacity">A constant opacity value.</param>
    /// <param name="Start">The opacity at the start.</param>
    /// <param name="StartTime">The command start time in milliseconds.</param>
    public void Fade(Model.Easing Easing, double? End, double EndTime, double? Opacity, double? Start, double StartTime) =>
        this.Fade(new Object2dFadeOptions { Easing = Easing, End = End, EndTime = EndTime, Opacity = Opacity, Start = Start, StartTime = StartTime });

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
    /// Update the 2D object's initial state and return its information.
    /// </summary>
    /// <returns>Update the 2D object's initial state and return its information.</returns>
    public Model.Object2dInfo SetInitialState() =>
        this.SetInitialState(new Object2dConfigureOptions {  });

    /// <summary>
    /// Update the 2D object's initial state and return its information.
    /// </summary>
    /// <param name="Additive">Whether the sprite starts additive.</param>
    /// <returns>Update the 2D object's initial state and return its information.</returns>
    public Model.Object2dInfo SetInitialState(bool? Additive) =>
        this.SetInitialState(new Object2dConfigureOptions { Additive = Additive });

    /// <summary>
    /// Update the 2D object's initial state and return its information.
    /// </summary>
    /// <param name="Additive">Whether the sprite starts additive.</param>
    /// <param name="Anchor">The initial anchor offset.</param>
    /// <returns>Update the 2D object's initial state and return its information.</returns>
    public Model.Object2dInfo SetInitialState(bool? Additive, Model.Vector2 Anchor) =>
        this.SetInitialState(new Object2dConfigureOptions { Additive = Additive, Anchor = Anchor });

    /// <summary>
    /// Update the 2D object's initial state and return its information.
    /// </summary>
    /// <param name="Additive">Whether the sprite starts additive.</param>
    /// <param name="Anchor">The initial anchor offset.</param>
    /// <param name="BitmapSize">The texture size used for scale conversion.</param>
    /// <returns>Update the 2D object's initial state and return its information.</returns>
    public Model.Object2dInfo SetInitialState(bool? Additive, Model.Vector2 Anchor, List<double> BitmapSize) =>
        this.SetInitialState(new Object2dConfigureOptions { Additive = Additive, Anchor = Anchor, BitmapSize = BitmapSize });

    /// <summary>
    /// Update the 2D object's initial state and return its information.
    /// </summary>
    /// <param name="Additive">Whether the sprite starts additive.</param>
    /// <param name="Anchor">The initial anchor offset.</param>
    /// <param name="BitmapSize">The texture size used for scale conversion.</param>
    /// <param name="Color">The initial tint color.</param>
    /// <returns>Update the 2D object's initial state and return its information.</returns>
    public Model.Object2dInfo SetInitialState(bool? Additive, Model.Vector2 Anchor, List<double> BitmapSize, Model.Color4 Color) =>
        this.SetInitialState(new Object2dConfigureOptions { Additive = Additive, Anchor = Anchor, BitmapSize = BitmapSize, Color = Color });

    /// <summary>
    /// Update the 2D object's initial state and return its information.
    /// </summary>
    /// <param name="Additive">Whether the sprite starts additive.</param>
    /// <param name="Anchor">The initial anchor offset.</param>
    /// <param name="BitmapSize">The texture size used for scale conversion.</param>
    /// <param name="Color">The initial tint color.</param>
    /// <param name="CommandSplitThreshold">The command split threshold for `.osb` export.</param>
    /// <returns>Update the 2D object's initial state and return its information.</returns>
    public Model.Object2dInfo SetInitialState(bool? Additive, Model.Vector2 Anchor, List<double> BitmapSize, Model.Color4 Color, double? CommandSplitThreshold) =>
        this.SetInitialState(new Object2dConfigureOptions { Additive = Additive, Anchor = Anchor, BitmapSize = BitmapSize, Color = Color, CommandSplitThreshold = CommandSplitThreshold });

    /// <summary>
    /// Update the 2D object's initial state and return its information.
    /// </summary>
    /// <param name="Additive">Whether the sprite starts additive.</param>
    /// <param name="Anchor">The initial anchor offset.</param>
    /// <param name="BitmapSize">The texture size used for scale conversion.</param>
    /// <param name="Color">The initial tint color.</param>
    /// <param name="CommandSplitThreshold">The command split threshold for `.osb` export.</param>
    /// <param name="DofDisabled">Whether depth-of-field processing is disabled.</param>
    /// <returns>Update the 2D object's initial state and return its information.</returns>
    public Model.Object2dInfo SetInitialState(bool? Additive, Model.Vector2 Anchor, List<double> BitmapSize, Model.Color4 Color, double? CommandSplitThreshold, bool? DofDisabled) =>
        this.SetInitialState(new Object2dConfigureOptions { Additive = Additive, Anchor = Anchor, BitmapSize = BitmapSize, Color = Color, CommandSplitThreshold = CommandSplitThreshold, DofDisabled = DofDisabled });

    /// <summary>
    /// Update the 2D object's initial state and return its information.
    /// </summary>
    /// <param name="Additive">Whether the sprite starts additive.</param>
    /// <param name="Anchor">The initial anchor offset.</param>
    /// <param name="BitmapSize">The texture size used for scale conversion.</param>
    /// <param name="Color">The initial tint color.</param>
    /// <param name="CommandSplitThreshold">The command split threshold for `.osb` export.</param>
    /// <param name="DofDisabled">Whether depth-of-field processing is disabled.</param>
    /// <param name="DofLevel">The active depth-of-field level.</param>
    /// <returns>Update the 2D object's initial state and return its information.</returns>
    public Model.Object2dInfo SetInitialState(bool? Additive, Model.Vector2 Anchor, List<double> BitmapSize, Model.Color4 Color, double? CommandSplitThreshold, bool? DofDisabled, int? DofLevel) =>
        this.SetInitialState(new Object2dConfigureOptions { Additive = Additive, Anchor = Anchor, BitmapSize = BitmapSize, Color = Color, CommandSplitThreshold = CommandSplitThreshold, DofDisabled = DofDisabled, DofLevel = DofLevel });

    /// <summary>
    /// Update the 2D object's initial state and return its information.
    /// </summary>
    /// <param name="Additive">Whether the sprite starts additive.</param>
    /// <param name="Anchor">The initial anchor offset.</param>
    /// <param name="BitmapSize">The texture size used for scale conversion.</param>
    /// <param name="Color">The initial tint color.</param>
    /// <param name="CommandSplitThreshold">The command split threshold for `.osb` export.</param>
    /// <param name="DofDisabled">Whether depth-of-field processing is disabled.</param>
    /// <param name="DofLevel">The active depth-of-field level.</param>
    /// <param name="End">The line end channel.</param>
    /// <returns>Update the 2D object's initial state and return its information.</returns>
    public Model.Object2dInfo SetInitialState(bool? Additive, Model.Vector2 Anchor, List<double> BitmapSize, Model.Color4 Color, double? CommandSplitThreshold, bool? DofDisabled, int? DofLevel, Model.Channel2d End) =>
        this.SetInitialState(new Object2dConfigureOptions { Additive = Additive, Anchor = Anchor, BitmapSize = BitmapSize, Color = Color, CommandSplitThreshold = CommandSplitThreshold, DofDisabled = DofDisabled, DofLevel = DofLevel, End = End });

    /// <summary>
    /// Update the 2D object's initial state and return its information.
    /// </summary>
    /// <param name="Additive">Whether the sprite starts additive.</param>
    /// <param name="Anchor">The initial anchor offset.</param>
    /// <param name="BitmapSize">The texture size used for scale conversion.</param>
    /// <param name="Color">The initial tint color.</param>
    /// <param name="CommandSplitThreshold">The command split threshold for `.osb` export.</param>
    /// <param name="DofDisabled">Whether depth-of-field processing is disabled.</param>
    /// <param name="DofLevel">The active depth-of-field level.</param>
    /// <param name="End">The line end channel.</param>
    /// <param name="Exclude">Whether the object is excluded from output.</param>
    /// <returns>Update the 2D object's initial state and return its information.</returns>
    public Model.Object2dInfo SetInitialState(bool? Additive, Model.Vector2 Anchor, List<double> BitmapSize, Model.Color4 Color, double? CommandSplitThreshold, bool? DofDisabled, int? DofLevel, Model.Channel2d End, bool? Exclude) =>
        this.SetInitialState(new Object2dConfigureOptions { Additive = Additive, Anchor = Anchor, BitmapSize = BitmapSize, Color = Color, CommandSplitThreshold = CommandSplitThreshold, DofDisabled = DofDisabled, DofLevel = DofLevel, End = End, Exclude = Exclude });

    /// <summary>
    /// Update the 2D object's initial state and return its information.
    /// </summary>
    /// <param name="Additive">Whether the sprite starts additive.</param>
    /// <param name="Anchor">The initial anchor offset.</param>
    /// <param name="BitmapSize">The texture size used for scale conversion.</param>
    /// <param name="Color">The initial tint color.</param>
    /// <param name="CommandSplitThreshold">The command split threshold for `.osb` export.</param>
    /// <param name="DofDisabled">Whether depth-of-field processing is disabled.</param>
    /// <param name="DofLevel">The active depth-of-field level.</param>
    /// <param name="End">The line end channel.</param>
    /// <param name="Exclude">Whether the object is excluded from output.</param>
    /// <param name="Faces">The mesh faces.</param>
    /// <returns>Update the 2D object's initial state and return its information.</returns>
    public Model.Object2dInfo SetInitialState(bool? Additive, Model.Vector2 Anchor, List<double> BitmapSize, Model.Color4 Color, double? CommandSplitThreshold, bool? DofDisabled, int? DofLevel, Model.Channel2d End, bool? Exclude, List<Model.MeshFace> Faces) =>
        this.SetInitialState(new Object2dConfigureOptions { Additive = Additive, Anchor = Anchor, BitmapSize = BitmapSize, Color = Color, CommandSplitThreshold = CommandSplitThreshold, DofDisabled = DofDisabled, DofLevel = DofLevel, End = End, Exclude = Exclude, Faces = Faces });

    /// <summary>
    /// Update the 2D object's initial state and return its information.
    /// </summary>
    /// <param name="Additive">Whether the sprite starts additive.</param>
    /// <param name="Anchor">The initial anchor offset.</param>
    /// <param name="BitmapSize">The texture size used for scale conversion.</param>
    /// <param name="Color">The initial tint color.</param>
    /// <param name="CommandSplitThreshold">The command split threshold for `.osb` export.</param>
    /// <param name="DofDisabled">Whether depth-of-field processing is disabled.</param>
    /// <param name="DofLevel">The active depth-of-field level.</param>
    /// <param name="End">The line end channel.</param>
    /// <param name="Exclude">Whether the object is excluded from output.</param>
    /// <param name="Faces">The mesh faces.</param>
    /// <param name="FlipH">Whether the object starts horizontally flipped.</param>
    /// <returns>Update the 2D object's initial state and return its information.</returns>
    public Model.Object2dInfo SetInitialState(bool? Additive, Model.Vector2 Anchor, List<double> BitmapSize, Model.Color4 Color, double? CommandSplitThreshold, bool? DofDisabled, int? DofLevel, Model.Channel2d End, bool? Exclude, List<Model.MeshFace> Faces, bool? FlipH) =>
        this.SetInitialState(new Object2dConfigureOptions { Additive = Additive, Anchor = Anchor, BitmapSize = BitmapSize, Color = Color, CommandSplitThreshold = CommandSplitThreshold, DofDisabled = DofDisabled, DofLevel = DofLevel, End = End, Exclude = Exclude, Faces = Faces, FlipH = FlipH });

    /// <summary>
    /// Update the 2D object's initial state and return its information.
    /// </summary>
    /// <param name="Additive">Whether the sprite starts additive.</param>
    /// <param name="Anchor">The initial anchor offset.</param>
    /// <param name="BitmapSize">The texture size used for scale conversion.</param>
    /// <param name="Color">The initial tint color.</param>
    /// <param name="CommandSplitThreshold">The command split threshold for `.osb` export.</param>
    /// <param name="DofDisabled">Whether depth-of-field processing is disabled.</param>
    /// <param name="DofLevel">The active depth-of-field level.</param>
    /// <param name="End">The line end channel.</param>
    /// <param name="Exclude">Whether the object is excluded from output.</param>
    /// <param name="Faces">The mesh faces.</param>
    /// <param name="FlipH">Whether the object starts horizontally flipped.</param>
    /// <param name="FlipV">Whether the object starts vertically flipped.</param>
    /// <returns>Update the 2D object's initial state and return its information.</returns>
    public Model.Object2dInfo SetInitialState(bool? Additive, Model.Vector2 Anchor, List<double> BitmapSize, Model.Color4 Color, double? CommandSplitThreshold, bool? DofDisabled, int? DofLevel, Model.Channel2d End, bool? Exclude, List<Model.MeshFace> Faces, bool? FlipH, bool? FlipV) =>
        this.SetInitialState(new Object2dConfigureOptions { Additive = Additive, Anchor = Anchor, BitmapSize = BitmapSize, Color = Color, CommandSplitThreshold = CommandSplitThreshold, DofDisabled = DofDisabled, DofLevel = DofLevel, End = End, Exclude = Exclude, Faces = Faces, FlipH = FlipH, FlipV = FlipV });

    /// <summary>
    /// Update the 2D object's initial state and return its information.
    /// </summary>
    /// <param name="Additive">Whether the sprite starts additive.</param>
    /// <param name="Anchor">The initial anchor offset.</param>
    /// <param name="BitmapSize">The texture size used for scale conversion.</param>
    /// <param name="Color">The initial tint color.</param>
    /// <param name="CommandSplitThreshold">The command split threshold for `.osb` export.</param>
    /// <param name="DofDisabled">Whether depth-of-field processing is disabled.</param>
    /// <param name="DofLevel">The active depth-of-field level.</param>
    /// <param name="End">The line end channel.</param>
    /// <param name="Exclude">Whether the object is excluded from output.</param>
    /// <param name="Faces">The mesh faces.</param>
    /// <param name="FlipH">Whether the object starts horizontally flipped.</param>
    /// <param name="FlipV">Whether the object starts vertically flipped.</param>
    /// <param name="Layer">The osu! layer assignment.</param>
    /// <returns>Update the 2D object's initial state and return its information.</returns>
    public Model.Object2dInfo SetInitialState(bool? Additive, Model.Vector2 Anchor, List<double> BitmapSize, Model.Color4 Color, double? CommandSplitThreshold, bool? DofDisabled, int? DofLevel, Model.Channel2d End, bool? Exclude, List<Model.MeshFace> Faces, bool? FlipH, bool? FlipV, Model.OsbLayer? Layer) =>
        this.SetInitialState(new Object2dConfigureOptions { Additive = Additive, Anchor = Anchor, BitmapSize = BitmapSize, Color = Color, CommandSplitThreshold = CommandSplitThreshold, DofDisabled = DofDisabled, DofLevel = DofLevel, End = End, Exclude = Exclude, Faces = Faces, FlipH = FlipH, FlipV = FlipV, Layer = Layer });

    /// <summary>
    /// Update the 2D object's initial state and return its information.
    /// </summary>
    /// <param name="Additive">Whether the sprite starts additive.</param>
    /// <param name="Anchor">The initial anchor offset.</param>
    /// <param name="BitmapSize">The texture size used for scale conversion.</param>
    /// <param name="Color">The initial tint color.</param>
    /// <param name="CommandSplitThreshold">The command split threshold for `.osb` export.</param>
    /// <param name="DofDisabled">Whether depth-of-field processing is disabled.</param>
    /// <param name="DofLevel">The active depth-of-field level.</param>
    /// <param name="End">The line end channel.</param>
    /// <param name="Exclude">Whether the object is excluded from output.</param>
    /// <param name="Faces">The mesh faces.</param>
    /// <param name="FlipH">Whether the object starts horizontally flipped.</param>
    /// <param name="FlipV">Whether the object starts vertically flipped.</param>
    /// <param name="Layer">The osu! layer assignment.</param>
    /// <param name="LodDisabled">Whether level-of-detail processing is disabled.</param>
    /// <returns>Update the 2D object's initial state and return its information.</returns>
    public Model.Object2dInfo SetInitialState(bool? Additive, Model.Vector2 Anchor, List<double> BitmapSize, Model.Color4 Color, double? CommandSplitThreshold, bool? DofDisabled, int? DofLevel, Model.Channel2d End, bool? Exclude, List<Model.MeshFace> Faces, bool? FlipH, bool? FlipV, Model.OsbLayer? Layer, bool? LodDisabled) =>
        this.SetInitialState(new Object2dConfigureOptions { Additive = Additive, Anchor = Anchor, BitmapSize = BitmapSize, Color = Color, CommandSplitThreshold = CommandSplitThreshold, DofDisabled = DofDisabled, DofLevel = DofLevel, End = End, Exclude = Exclude, Faces = Faces, FlipH = FlipH, FlipV = FlipV, Layer = Layer, LodDisabled = LodDisabled });

    /// <summary>
    /// Update the 2D object's initial state and return its information.
    /// </summary>
    /// <param name="Additive">Whether the sprite starts additive.</param>
    /// <param name="Anchor">The initial anchor offset.</param>
    /// <param name="BitmapSize">The texture size used for scale conversion.</param>
    /// <param name="Color">The initial tint color.</param>
    /// <param name="CommandSplitThreshold">The command split threshold for `.osb` export.</param>
    /// <param name="DofDisabled">Whether depth-of-field processing is disabled.</param>
    /// <param name="DofLevel">The active depth-of-field level.</param>
    /// <param name="End">The line end channel.</param>
    /// <param name="Exclude">Whether the object is excluded from output.</param>
    /// <param name="Faces">The mesh faces.</param>
    /// <param name="FlipH">Whether the object starts horizontally flipped.</param>
    /// <param name="FlipV">Whether the object starts vertically flipped.</param>
    /// <param name="Layer">The osu! layer assignment.</param>
    /// <param name="LodDisabled">Whether level-of-detail processing is disabled.</param>
    /// <param name="LodLevel">The active level-of-detail level.</param>
    /// <returns>Update the 2D object's initial state and return its information.</returns>
    public Model.Object2dInfo SetInitialState(bool? Additive, Model.Vector2 Anchor, List<double> BitmapSize, Model.Color4 Color, double? CommandSplitThreshold, bool? DofDisabled, int? DofLevel, Model.Channel2d End, bool? Exclude, List<Model.MeshFace> Faces, bool? FlipH, bool? FlipV, Model.OsbLayer? Layer, bool? LodDisabled, int? LodLevel) =>
        this.SetInitialState(new Object2dConfigureOptions { Additive = Additive, Anchor = Anchor, BitmapSize = BitmapSize, Color = Color, CommandSplitThreshold = CommandSplitThreshold, DofDisabled = DofDisabled, DofLevel = DofLevel, End = End, Exclude = Exclude, Faces = Faces, FlipH = FlipH, FlipV = FlipV, Layer = Layer, LodDisabled = LodDisabled, LodLevel = LodLevel });

    /// <summary>
    /// Update the 2D object's initial state and return its information.
    /// </summary>
    /// <param name="Additive">Whether the sprite starts additive.</param>
    /// <param name="Anchor">The initial anchor offset.</param>
    /// <param name="BitmapSize">The texture size used for scale conversion.</param>
    /// <param name="Color">The initial tint color.</param>
    /// <param name="CommandSplitThreshold">The command split threshold for `.osb` export.</param>
    /// <param name="DofDisabled">Whether depth-of-field processing is disabled.</param>
    /// <param name="DofLevel">The active depth-of-field level.</param>
    /// <param name="End">The line end channel.</param>
    /// <param name="Exclude">Whether the object is excluded from output.</param>
    /// <param name="Faces">The mesh faces.</param>
    /// <param name="FlipH">Whether the object starts horizontally flipped.</param>
    /// <param name="FlipV">Whether the object starts vertically flipped.</param>
    /// <param name="Layer">The osu! layer assignment.</param>
    /// <param name="LodDisabled">Whether level-of-detail processing is disabled.</param>
    /// <param name="LodLevel">The active level-of-detail level.</param>
    /// <param name="Materials">Material name to sprite path.</param>
    /// <returns>Update the 2D object's initial state and return its information.</returns>
    public Model.Object2dInfo SetInitialState(bool? Additive, Model.Vector2 Anchor, List<double> BitmapSize, Model.Color4 Color, double? CommandSplitThreshold, bool? DofDisabled, int? DofLevel, Model.Channel2d End, bool? Exclude, List<Model.MeshFace> Faces, bool? FlipH, bool? FlipV, Model.OsbLayer? Layer, bool? LodDisabled, int? LodLevel, Dictionary<string, string> Materials) =>
        this.SetInitialState(new Object2dConfigureOptions { Additive = Additive, Anchor = Anchor, BitmapSize = BitmapSize, Color = Color, CommandSplitThreshold = CommandSplitThreshold, DofDisabled = DofDisabled, DofLevel = DofLevel, End = End, Exclude = Exclude, Faces = Faces, FlipH = FlipH, FlipV = FlipV, Layer = Layer, LodDisabled = LodDisabled, LodLevel = LodLevel, Materials = Materials });

    /// <summary>
    /// Update the 2D object's initial state and return its information.
    /// </summary>
    /// <param name="Additive">Whether the sprite starts additive.</param>
    /// <param name="Anchor">The initial anchor offset.</param>
    /// <param name="BitmapSize">The texture size used for scale conversion.</param>
    /// <param name="Color">The initial tint color.</param>
    /// <param name="CommandSplitThreshold">The command split threshold for `.osb` export.</param>
    /// <param name="DofDisabled">Whether depth-of-field processing is disabled.</param>
    /// <param name="DofLevel">The active depth-of-field level.</param>
    /// <param name="End">The line end channel.</param>
    /// <param name="Exclude">Whether the object is excluded from output.</param>
    /// <param name="Faces">The mesh faces.</param>
    /// <param name="FlipH">Whether the object starts horizontally flipped.</param>
    /// <param name="FlipV">Whether the object starts vertically flipped.</param>
    /// <param name="Layer">The osu! layer assignment.</param>
    /// <param name="LodDisabled">Whether level-of-detail processing is disabled.</param>
    /// <param name="LodLevel">The active level-of-detail level.</param>
    /// <param name="Materials">Material name to sprite path.</param>
    /// <param name="Name">A label for debugging.</param>
    /// <returns>Update the 2D object's initial state and return its information.</returns>
    public Model.Object2dInfo SetInitialState(bool? Additive, Model.Vector2 Anchor, List<double> BitmapSize, Model.Color4 Color, double? CommandSplitThreshold, bool? DofDisabled, int? DofLevel, Model.Channel2d End, bool? Exclude, List<Model.MeshFace> Faces, bool? FlipH, bool? FlipV, Model.OsbLayer? Layer, bool? LodDisabled, int? LodLevel, Dictionary<string, string> Materials, string Name) =>
        this.SetInitialState(new Object2dConfigureOptions { Additive = Additive, Anchor = Anchor, BitmapSize = BitmapSize, Color = Color, CommandSplitThreshold = CommandSplitThreshold, DofDisabled = DofDisabled, DofLevel = DofLevel, End = End, Exclude = Exclude, Faces = Faces, FlipH = FlipH, FlipV = FlipV, Layer = Layer, LodDisabled = LodDisabled, LodLevel = LodLevel, Materials = Materials, Name = Name });

    /// <summary>
    /// Update the 2D object's initial state and return its information.
    /// </summary>
    /// <param name="Additive">Whether the sprite starts additive.</param>
    /// <param name="Anchor">The initial anchor offset.</param>
    /// <param name="BitmapSize">The texture size used for scale conversion.</param>
    /// <param name="Color">The initial tint color.</param>
    /// <param name="CommandSplitThreshold">The command split threshold for `.osb` export.</param>
    /// <param name="DofDisabled">Whether depth-of-field processing is disabled.</param>
    /// <param name="DofLevel">The active depth-of-field level.</param>
    /// <param name="End">The line end channel.</param>
    /// <param name="Exclude">Whether the object is excluded from output.</param>
    /// <param name="Faces">The mesh faces.</param>
    /// <param name="FlipH">Whether the object starts horizontally flipped.</param>
    /// <param name="FlipV">Whether the object starts vertically flipped.</param>
    /// <param name="Layer">The osu! layer assignment.</param>
    /// <param name="LodDisabled">Whether level-of-detail processing is disabled.</param>
    /// <param name="LodLevel">The active level-of-detail level.</param>
    /// <param name="Materials">Material name to sprite path.</param>
    /// <param name="Name">A label for debugging.</param>
    /// <param name="Opacity">The initial opacity in `0..=1`.</param>
    /// <returns>Update the 2D object's initial state and return its information.</returns>
    public Model.Object2dInfo SetInitialState(bool? Additive, Model.Vector2 Anchor, List<double> BitmapSize, Model.Color4 Color, double? CommandSplitThreshold, bool? DofDisabled, int? DofLevel, Model.Channel2d End, bool? Exclude, List<Model.MeshFace> Faces, bool? FlipH, bool? FlipV, Model.OsbLayer? Layer, bool? LodDisabled, int? LodLevel, Dictionary<string, string> Materials, string Name, double? Opacity) =>
        this.SetInitialState(new Object2dConfigureOptions { Additive = Additive, Anchor = Anchor, BitmapSize = BitmapSize, Color = Color, CommandSplitThreshold = CommandSplitThreshold, DofDisabled = DofDisabled, DofLevel = DofLevel, End = End, Exclude = Exclude, Faces = Faces, FlipH = FlipH, FlipV = FlipV, Layer = Layer, LodDisabled = LodDisabled, LodLevel = LodLevel, Materials = Materials, Name = Name, Opacity = Opacity });

    /// <summary>
    /// Update the 2D object's initial state and return its information.
    /// </summary>
    /// <param name="Additive">Whether the sprite starts additive.</param>
    /// <param name="Anchor">The initial anchor offset.</param>
    /// <param name="BitmapSize">The texture size used for scale conversion.</param>
    /// <param name="Color">The initial tint color.</param>
    /// <param name="CommandSplitThreshold">The command split threshold for `.osb` export.</param>
    /// <param name="DofDisabled">Whether depth-of-field processing is disabled.</param>
    /// <param name="DofLevel">The active depth-of-field level.</param>
    /// <param name="End">The line end channel.</param>
    /// <param name="Exclude">Whether the object is excluded from output.</param>
    /// <param name="Faces">The mesh faces.</param>
    /// <param name="FlipH">Whether the object starts horizontally flipped.</param>
    /// <param name="FlipV">Whether the object starts vertically flipped.</param>
    /// <param name="Layer">The osu! layer assignment.</param>
    /// <param name="LodDisabled">Whether level-of-detail processing is disabled.</param>
    /// <param name="LodLevel">The active level-of-detail level.</param>
    /// <param name="Materials">Material name to sprite path.</param>
    /// <param name="Name">A label for debugging.</param>
    /// <param name="Opacity">The initial opacity in `0..=1`.</param>
    /// <param name="Origin">The sprite anchor origin.</param>
    /// <returns>Update the 2D object's initial state and return its information.</returns>
    public Model.Object2dInfo SetInitialState(bool? Additive, Model.Vector2 Anchor, List<double> BitmapSize, Model.Color4 Color, double? CommandSplitThreshold, bool? DofDisabled, int? DofLevel, Model.Channel2d End, bool? Exclude, List<Model.MeshFace> Faces, bool? FlipH, bool? FlipV, Model.OsbLayer? Layer, bool? LodDisabled, int? LodLevel, Dictionary<string, string> Materials, string Name, double? Opacity, Model.OsbOrigin? Origin) =>
        this.SetInitialState(new Object2dConfigureOptions { Additive = Additive, Anchor = Anchor, BitmapSize = BitmapSize, Color = Color, CommandSplitThreshold = CommandSplitThreshold, DofDisabled = DofDisabled, DofLevel = DofLevel, End = End, Exclude = Exclude, Faces = Faces, FlipH = FlipH, FlipV = FlipV, Layer = Layer, LodDisabled = LodDisabled, LodLevel = LodLevel, Materials = Materials, Name = Name, Opacity = Opacity, Origin = Origin });

    /// <summary>
    /// Update the 2D object's initial state and return its information.
    /// </summary>
    /// <param name="Additive">Whether the sprite starts additive.</param>
    /// <param name="Anchor">The initial anchor offset.</param>
    /// <param name="BitmapSize">The texture size used for scale conversion.</param>
    /// <param name="Color">The initial tint color.</param>
    /// <param name="CommandSplitThreshold">The command split threshold for `.osb` export.</param>
    /// <param name="DofDisabled">Whether depth-of-field processing is disabled.</param>
    /// <param name="DofLevel">The active depth-of-field level.</param>
    /// <param name="End">The line end channel.</param>
    /// <param name="Exclude">Whether the object is excluded from output.</param>
    /// <param name="Faces">The mesh faces.</param>
    /// <param name="FlipH">Whether the object starts horizontally flipped.</param>
    /// <param name="FlipV">Whether the object starts vertically flipped.</param>
    /// <param name="Layer">The osu! layer assignment.</param>
    /// <param name="LodDisabled">Whether level-of-detail processing is disabled.</param>
    /// <param name="LodLevel">The active level-of-detail level.</param>
    /// <param name="Materials">Material name to sprite path.</param>
    /// <param name="Name">A label for debugging.</param>
    /// <param name="Opacity">The initial opacity in `0..=1`.</param>
    /// <param name="Origin">The sprite anchor origin.</param>
    /// <param name="Points">The triangle point channels.</param>
    /// <returns>Update the 2D object's initial state and return its information.</returns>
    public Model.Object2dInfo SetInitialState(bool? Additive, Model.Vector2 Anchor, List<double> BitmapSize, Model.Color4 Color, double? CommandSplitThreshold, bool? DofDisabled, int? DofLevel, Model.Channel2d End, bool? Exclude, List<Model.MeshFace> Faces, bool? FlipH, bool? FlipV, Model.OsbLayer? Layer, bool? LodDisabled, int? LodLevel, Dictionary<string, string> Materials, string Name, double? Opacity, Model.OsbOrigin? Origin, List<Model.Channel2d> Points) =>
        this.SetInitialState(new Object2dConfigureOptions { Additive = Additive, Anchor = Anchor, BitmapSize = BitmapSize, Color = Color, CommandSplitThreshold = CommandSplitThreshold, DofDisabled = DofDisabled, DofLevel = DofLevel, End = End, Exclude = Exclude, Faces = Faces, FlipH = FlipH, FlipV = FlipV, Layer = Layer, LodDisabled = LodDisabled, LodLevel = LodLevel, Materials = Materials, Name = Name, Opacity = Opacity, Origin = Origin, Points = Points });

    /// <summary>
    /// Update the 2D object's initial state and return its information.
    /// </summary>
    /// <param name="Additive">Whether the sprite starts additive.</param>
    /// <param name="Anchor">The initial anchor offset.</param>
    /// <param name="BitmapSize">The texture size used for scale conversion.</param>
    /// <param name="Color">The initial tint color.</param>
    /// <param name="CommandSplitThreshold">The command split threshold for `.osb` export.</param>
    /// <param name="DofDisabled">Whether depth-of-field processing is disabled.</param>
    /// <param name="DofLevel">The active depth-of-field level.</param>
    /// <param name="End">The line end channel.</param>
    /// <param name="Exclude">Whether the object is excluded from output.</param>
    /// <param name="Faces">The mesh faces.</param>
    /// <param name="FlipH">Whether the object starts horizontally flipped.</param>
    /// <param name="FlipV">Whether the object starts vertically flipped.</param>
    /// <param name="Layer">The osu! layer assignment.</param>
    /// <param name="LodDisabled">Whether level-of-detail processing is disabled.</param>
    /// <param name="LodLevel">The active level-of-detail level.</param>
    /// <param name="Materials">Material name to sprite path.</param>
    /// <param name="Name">A label for debugging.</param>
    /// <param name="Opacity">The initial opacity in `0..=1`.</param>
    /// <param name="Origin">The sprite anchor origin.</param>
    /// <param name="Points">The triangle point channels.</param>
    /// <param name="Position">The initial position.</param>
    /// <returns>Update the 2D object's initial state and return its information.</returns>
    public Model.Object2dInfo SetInitialState(bool? Additive, Model.Vector2 Anchor, List<double> BitmapSize, Model.Color4 Color, double? CommandSplitThreshold, bool? DofDisabled, int? DofLevel, Model.Channel2d End, bool? Exclude, List<Model.MeshFace> Faces, bool? FlipH, bool? FlipV, Model.OsbLayer? Layer, bool? LodDisabled, int? LodLevel, Dictionary<string, string> Materials, string Name, double? Opacity, Model.OsbOrigin? Origin, List<Model.Channel2d> Points, Model.Vector2 Position) =>
        this.SetInitialState(new Object2dConfigureOptions { Additive = Additive, Anchor = Anchor, BitmapSize = BitmapSize, Color = Color, CommandSplitThreshold = CommandSplitThreshold, DofDisabled = DofDisabled, DofLevel = DofLevel, End = End, Exclude = Exclude, Faces = Faces, FlipH = FlipH, FlipV = FlipV, Layer = Layer, LodDisabled = LodDisabled, LodLevel = LodLevel, Materials = Materials, Name = Name, Opacity = Opacity, Origin = Origin, Points = Points, Position = Position });

    /// <summary>
    /// Update the 2D object's initial state and return its information.
    /// </summary>
    /// <param name="Additive">Whether the sprite starts additive.</param>
    /// <param name="Anchor">The initial anchor offset.</param>
    /// <param name="BitmapSize">The texture size used for scale conversion.</param>
    /// <param name="Color">The initial tint color.</param>
    /// <param name="CommandSplitThreshold">The command split threshold for `.osb` export.</param>
    /// <param name="DofDisabled">Whether depth-of-field processing is disabled.</param>
    /// <param name="DofLevel">The active depth-of-field level.</param>
    /// <param name="End">The line end channel.</param>
    /// <param name="Exclude">Whether the object is excluded from output.</param>
    /// <param name="Faces">The mesh faces.</param>
    /// <param name="FlipH">Whether the object starts horizontally flipped.</param>
    /// <param name="FlipV">Whether the object starts vertically flipped.</param>
    /// <param name="Layer">The osu! layer assignment.</param>
    /// <param name="LodDisabled">Whether level-of-detail processing is disabled.</param>
    /// <param name="LodLevel">The active level-of-detail level.</param>
    /// <param name="Materials">Material name to sprite path.</param>
    /// <param name="Name">A label for debugging.</param>
    /// <param name="Opacity">The initial opacity in `0..=1`.</param>
    /// <param name="Origin">The sprite anchor origin.</param>
    /// <param name="Points">The triangle point channels.</param>
    /// <param name="Position">The initial position.</param>
    /// <param name="Rotation">The initial rotation in radians.</param>
    /// <returns>Update the 2D object's initial state and return its information.</returns>
    public Model.Object2dInfo SetInitialState(bool? Additive, Model.Vector2 Anchor, List<double> BitmapSize, Model.Color4 Color, double? CommandSplitThreshold, bool? DofDisabled, int? DofLevel, Model.Channel2d End, bool? Exclude, List<Model.MeshFace> Faces, bool? FlipH, bool? FlipV, Model.OsbLayer? Layer, bool? LodDisabled, int? LodLevel, Dictionary<string, string> Materials, string Name, double? Opacity, Model.OsbOrigin? Origin, List<Model.Channel2d> Points, Model.Vector2 Position, double? Rotation) =>
        this.SetInitialState(new Object2dConfigureOptions { Additive = Additive, Anchor = Anchor, BitmapSize = BitmapSize, Color = Color, CommandSplitThreshold = CommandSplitThreshold, DofDisabled = DofDisabled, DofLevel = DofLevel, End = End, Exclude = Exclude, Faces = Faces, FlipH = FlipH, FlipV = FlipV, Layer = Layer, LodDisabled = LodDisabled, LodLevel = LodLevel, Materials = Materials, Name = Name, Opacity = Opacity, Origin = Origin, Points = Points, Position = Position, Rotation = Rotation });

    /// <summary>
    /// Update the 2D object's initial state and return its information.
    /// </summary>
    /// <param name="Additive">Whether the sprite starts additive.</param>
    /// <param name="Anchor">The initial anchor offset.</param>
    /// <param name="BitmapSize">The texture size used for scale conversion.</param>
    /// <param name="Color">The initial tint color.</param>
    /// <param name="CommandSplitThreshold">The command split threshold for `.osb` export.</param>
    /// <param name="DofDisabled">Whether depth-of-field processing is disabled.</param>
    /// <param name="DofLevel">The active depth-of-field level.</param>
    /// <param name="End">The line end channel.</param>
    /// <param name="Exclude">Whether the object is excluded from output.</param>
    /// <param name="Faces">The mesh faces.</param>
    /// <param name="FlipH">Whether the object starts horizontally flipped.</param>
    /// <param name="FlipV">Whether the object starts vertically flipped.</param>
    /// <param name="Layer">The osu! layer assignment.</param>
    /// <param name="LodDisabled">Whether level-of-detail processing is disabled.</param>
    /// <param name="LodLevel">The active level-of-detail level.</param>
    /// <param name="Materials">Material name to sprite path.</param>
    /// <param name="Name">A label for debugging.</param>
    /// <param name="Opacity">The initial opacity in `0..=1`.</param>
    /// <param name="Origin">The sprite anchor origin.</param>
    /// <param name="Points">The triangle point channels.</param>
    /// <param name="Position">The initial position.</param>
    /// <param name="Rotation">The initial rotation in radians.</param>
    /// <param name="Scale">The initial scale.</param>
    /// <returns>Update the 2D object's initial state and return its information.</returns>
    public Model.Object2dInfo SetInitialState(bool? Additive, Model.Vector2 Anchor, List<double> BitmapSize, Model.Color4 Color, double? CommandSplitThreshold, bool? DofDisabled, int? DofLevel, Model.Channel2d End, bool? Exclude, List<Model.MeshFace> Faces, bool? FlipH, bool? FlipV, Model.OsbLayer? Layer, bool? LodDisabled, int? LodLevel, Dictionary<string, string> Materials, string Name, double? Opacity, Model.OsbOrigin? Origin, List<Model.Channel2d> Points, Model.Vector2 Position, double? Rotation, Model.Vector2 Scale) =>
        this.SetInitialState(new Object2dConfigureOptions { Additive = Additive, Anchor = Anchor, BitmapSize = BitmapSize, Color = Color, CommandSplitThreshold = CommandSplitThreshold, DofDisabled = DofDisabled, DofLevel = DofLevel, End = End, Exclude = Exclude, Faces = Faces, FlipH = FlipH, FlipV = FlipV, Layer = Layer, LodDisabled = LodDisabled, LodLevel = LodLevel, Materials = Materials, Name = Name, Opacity = Opacity, Origin = Origin, Points = Points, Position = Position, Rotation = Rotation, Scale = Scale });

    /// <summary>
    /// Update the 2D object's initial state and return its information.
    /// </summary>
    /// <param name="Additive">Whether the sprite starts additive.</param>
    /// <param name="Anchor">The initial anchor offset.</param>
    /// <param name="BitmapSize">The texture size used for scale conversion.</param>
    /// <param name="Color">The initial tint color.</param>
    /// <param name="CommandSplitThreshold">The command split threshold for `.osb` export.</param>
    /// <param name="DofDisabled">Whether depth-of-field processing is disabled.</param>
    /// <param name="DofLevel">The active depth-of-field level.</param>
    /// <param name="End">The line end channel.</param>
    /// <param name="Exclude">Whether the object is excluded from output.</param>
    /// <param name="Faces">The mesh faces.</param>
    /// <param name="FlipH">Whether the object starts horizontally flipped.</param>
    /// <param name="FlipV">Whether the object starts vertically flipped.</param>
    /// <param name="Layer">The osu! layer assignment.</param>
    /// <param name="LodDisabled">Whether level-of-detail processing is disabled.</param>
    /// <param name="LodLevel">The active level-of-detail level.</param>
    /// <param name="Materials">Material name to sprite path.</param>
    /// <param name="Name">A label for debugging.</param>
    /// <param name="Opacity">The initial opacity in `0..=1`.</param>
    /// <param name="Origin">The sprite anchor origin.</param>
    /// <param name="Points">The triangle point channels.</param>
    /// <param name="Position">The initial position.</param>
    /// <param name="Rotation">The initial rotation in radians.</param>
    /// <param name="Scale">The initial scale.</param>
    /// <param name="Start">The line start channel.</param>
    /// <returns>Update the 2D object's initial state and return its information.</returns>
    public Model.Object2dInfo SetInitialState(bool? Additive, Model.Vector2 Anchor, List<double> BitmapSize, Model.Color4 Color, double? CommandSplitThreshold, bool? DofDisabled, int? DofLevel, Model.Channel2d End, bool? Exclude, List<Model.MeshFace> Faces, bool? FlipH, bool? FlipV, Model.OsbLayer? Layer, bool? LodDisabled, int? LodLevel, Dictionary<string, string> Materials, string Name, double? Opacity, Model.OsbOrigin? Origin, List<Model.Channel2d> Points, Model.Vector2 Position, double? Rotation, Model.Vector2 Scale, Model.Channel2d Start) =>
        this.SetInitialState(new Object2dConfigureOptions { Additive = Additive, Anchor = Anchor, BitmapSize = BitmapSize, Color = Color, CommandSplitThreshold = CommandSplitThreshold, DofDisabled = DofDisabled, DofLevel = DofLevel, End = End, Exclude = Exclude, Faces = Faces, FlipH = FlipH, FlipV = FlipV, Layer = Layer, LodDisabled = LodDisabled, LodLevel = LodLevel, Materials = Materials, Name = Name, Opacity = Opacity, Origin = Origin, Points = Points, Position = Position, Rotation = Rotation, Scale = Scale, Start = Start });

    /// <summary>
    /// Update the 2D object's initial state and return its information.
    /// </summary>
    /// <param name="Additive">Whether the sprite starts additive.</param>
    /// <param name="Anchor">The initial anchor offset.</param>
    /// <param name="BitmapSize">The texture size used for scale conversion.</param>
    /// <param name="Color">The initial tint color.</param>
    /// <param name="CommandSplitThreshold">The command split threshold for `.osb` export.</param>
    /// <param name="DofDisabled">Whether depth-of-field processing is disabled.</param>
    /// <param name="DofLevel">The active depth-of-field level.</param>
    /// <param name="End">The line end channel.</param>
    /// <param name="Exclude">Whether the object is excluded from output.</param>
    /// <param name="Faces">The mesh faces.</param>
    /// <param name="FlipH">Whether the object starts horizontally flipped.</param>
    /// <param name="FlipV">Whether the object starts vertically flipped.</param>
    /// <param name="Layer">The osu! layer assignment.</param>
    /// <param name="LodDisabled">Whether level-of-detail processing is disabled.</param>
    /// <param name="LodLevel">The active level-of-detail level.</param>
    /// <param name="Materials">Material name to sprite path.</param>
    /// <param name="Name">A label for debugging.</param>
    /// <param name="Opacity">The initial opacity in `0..=1`.</param>
    /// <param name="Origin">The sprite anchor origin.</param>
    /// <param name="Points">The triangle point channels.</param>
    /// <param name="Position">The initial position.</param>
    /// <param name="Rotation">The initial rotation in radians.</param>
    /// <param name="Scale">The initial scale.</param>
    /// <param name="Start">The line start channel.</param>
    /// <param name="TexturePath">The texture path.</param>
    /// <returns>Update the 2D object's initial state and return its information.</returns>
    public Model.Object2dInfo SetInitialState(bool? Additive, Model.Vector2 Anchor, List<double> BitmapSize, Model.Color4 Color, double? CommandSplitThreshold, bool? DofDisabled, int? DofLevel, Model.Channel2d End, bool? Exclude, List<Model.MeshFace> Faces, bool? FlipH, bool? FlipV, Model.OsbLayer? Layer, bool? LodDisabled, int? LodLevel, Dictionary<string, string> Materials, string Name, double? Opacity, Model.OsbOrigin? Origin, List<Model.Channel2d> Points, Model.Vector2 Position, double? Rotation, Model.Vector2 Scale, Model.Channel2d Start, string TexturePath) =>
        this.SetInitialState(new Object2dConfigureOptions { Additive = Additive, Anchor = Anchor, BitmapSize = BitmapSize, Color = Color, CommandSplitThreshold = CommandSplitThreshold, DofDisabled = DofDisabled, DofLevel = DofLevel, End = End, Exclude = Exclude, Faces = Faces, FlipH = FlipH, FlipV = FlipV, Layer = Layer, LodDisabled = LodDisabled, LodLevel = LodLevel, Materials = Materials, Name = Name, Opacity = Opacity, Origin = Origin, Points = Points, Position = Position, Rotation = Rotation, Scale = Scale, Start = Start, TexturePath = TexturePath });

    /// <summary>
    /// Update the 2D object's initial state and return its information.
    /// </summary>
    /// <param name="Additive">Whether the sprite starts additive.</param>
    /// <param name="Anchor">The initial anchor offset.</param>
    /// <param name="BitmapSize">The texture size used for scale conversion.</param>
    /// <param name="Color">The initial tint color.</param>
    /// <param name="CommandSplitThreshold">The command split threshold for `.osb` export.</param>
    /// <param name="DofDisabled">Whether depth-of-field processing is disabled.</param>
    /// <param name="DofLevel">The active depth-of-field level.</param>
    /// <param name="End">The line end channel.</param>
    /// <param name="Exclude">Whether the object is excluded from output.</param>
    /// <param name="Faces">The mesh faces.</param>
    /// <param name="FlipH">Whether the object starts horizontally flipped.</param>
    /// <param name="FlipV">Whether the object starts vertically flipped.</param>
    /// <param name="Layer">The osu! layer assignment.</param>
    /// <param name="LodDisabled">Whether level-of-detail processing is disabled.</param>
    /// <param name="LodLevel">The active level-of-detail level.</param>
    /// <param name="Materials">Material name to sprite path.</param>
    /// <param name="Name">A label for debugging.</param>
    /// <param name="Opacity">The initial opacity in `0..=1`.</param>
    /// <param name="Origin">The sprite anchor origin.</param>
    /// <param name="Points">The triangle point channels.</param>
    /// <param name="Position">The initial position.</param>
    /// <param name="Rotation">The initial rotation in radians.</param>
    /// <param name="Scale">The initial scale.</param>
    /// <param name="Start">The line start channel.</param>
    /// <param name="TexturePath">The texture path.</param>
    /// <param name="Thickness">The line thickness channel.</param>
    /// <returns>Update the 2D object's initial state and return its information.</returns>
    public Model.Object2dInfo SetInitialState(bool? Additive, Model.Vector2 Anchor, List<double> BitmapSize, Model.Color4 Color, double? CommandSplitThreshold, bool? DofDisabled, int? DofLevel, Model.Channel2d End, bool? Exclude, List<Model.MeshFace> Faces, bool? FlipH, bool? FlipV, Model.OsbLayer? Layer, bool? LodDisabled, int? LodLevel, Dictionary<string, string> Materials, string Name, double? Opacity, Model.OsbOrigin? Origin, List<Model.Channel2d> Points, Model.Vector2 Position, double? Rotation, Model.Vector2 Scale, Model.Channel2d Start, string TexturePath, Model.Channel2d Thickness) =>
        this.SetInitialState(new Object2dConfigureOptions { Additive = Additive, Anchor = Anchor, BitmapSize = BitmapSize, Color = Color, CommandSplitThreshold = CommandSplitThreshold, DofDisabled = DofDisabled, DofLevel = DofLevel, End = End, Exclude = Exclude, Faces = Faces, FlipH = FlipH, FlipV = FlipV, Layer = Layer, LodDisabled = LodDisabled, LodLevel = LodLevel, Materials = Materials, Name = Name, Opacity = Opacity, Origin = Origin, Points = Points, Position = Position, Rotation = Rotation, Scale = Scale, Start = Start, TexturePath = TexturePath, Thickness = Thickness });

    /// <summary>
    /// Update the 2D object's initial state and return its information.
    /// </summary>
    /// <param name="Additive">Whether the sprite starts additive.</param>
    /// <param name="Anchor">The initial anchor offset.</param>
    /// <param name="BitmapSize">The texture size used for scale conversion.</param>
    /// <param name="Color">The initial tint color.</param>
    /// <param name="CommandSplitThreshold">The command split threshold for `.osb` export.</param>
    /// <param name="DofDisabled">Whether depth-of-field processing is disabled.</param>
    /// <param name="DofLevel">The active depth-of-field level.</param>
    /// <param name="End">The line end channel.</param>
    /// <param name="Exclude">Whether the object is excluded from output.</param>
    /// <param name="Faces">The mesh faces.</param>
    /// <param name="FlipH">Whether the object starts horizontally flipped.</param>
    /// <param name="FlipV">Whether the object starts vertically flipped.</param>
    /// <param name="Layer">The osu! layer assignment.</param>
    /// <param name="LodDisabled">Whether level-of-detail processing is disabled.</param>
    /// <param name="LodLevel">The active level-of-detail level.</param>
    /// <param name="Materials">Material name to sprite path.</param>
    /// <param name="Name">A label for debugging.</param>
    /// <param name="Opacity">The initial opacity in `0..=1`.</param>
    /// <param name="Origin">The sprite anchor origin.</param>
    /// <param name="Points">The triangle point channels.</param>
    /// <param name="Position">The initial position.</param>
    /// <param name="Rotation">The initial rotation in radians.</param>
    /// <param name="Scale">The initial scale.</param>
    /// <param name="Start">The line start channel.</param>
    /// <param name="TexturePath">The texture path.</param>
    /// <param name="Thickness">The line thickness channel.</param>
    /// <param name="Vertices">The mesh vertices.</param>
    /// <returns>Update the 2D object's initial state and return its information.</returns>
    public Model.Object2dInfo SetInitialState(bool? Additive, Model.Vector2 Anchor, List<double> BitmapSize, Model.Color4 Color, double? CommandSplitThreshold, bool? DofDisabled, int? DofLevel, Model.Channel2d End, bool? Exclude, List<Model.MeshFace> Faces, bool? FlipH, bool? FlipV, Model.OsbLayer? Layer, bool? LodDisabled, int? LodLevel, Dictionary<string, string> Materials, string Name, double? Opacity, Model.OsbOrigin? Origin, List<Model.Channel2d> Points, Model.Vector2 Position, double? Rotation, Model.Vector2 Scale, Model.Channel2d Start, string TexturePath, Model.Channel2d Thickness, List<Model.Vector2> Vertices) =>
        this.SetInitialState(new Object2dConfigureOptions { Additive = Additive, Anchor = Anchor, BitmapSize = BitmapSize, Color = Color, CommandSplitThreshold = CommandSplitThreshold, DofDisabled = DofDisabled, DofLevel = DofLevel, End = End, Exclude = Exclude, Faces = Faces, FlipH = FlipH, FlipV = FlipV, Layer = Layer, LodDisabled = LodDisabled, LodLevel = LodLevel, Materials = Materials, Name = Name, Opacity = Opacity, Origin = Origin, Points = Points, Position = Position, Rotation = Rotation, Scale = Scale, Start = Start, TexturePath = TexturePath, Thickness = Thickness, Vertices = Vertices });

    /// <summary>
    /// Update the 2D object's initial state and return its information.
    /// </summary>
    /// <param name="options">Update a 2D object's initial state and flags.</param>
    /// <returns>Update the 2D object's initial state and return its information.</returns>
    public Model.Object2dInfo SetInitialState(Object2dConfigureOptions options) => (new Object2dAPI(ClientSessions.Transport(ClientConfiguration), ClientSessions.Transport(ClientConfiguration), ClientConfiguration)).SetInitialState(new Model.Object2dConfigureRequest(options.Additive, options.Anchor, options.BitmapSize, options.Color, options.CommandSplitThreshold, options.DofDisabled, options.DofLevel, options.End, options.Exclude, options.Faces, options.FlipH, options.FlipV, options.Layer, options.LodDisabled, options.LodLevel, options.Materials, options.Name, BindModel<Model.Object2d>(this.RawValue), options.Opacity, options.Origin, options.Points, options.Position, options.Rotation, options.Scale, options.Start, options.TexturePath, options.Thickness, options.Vertices));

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
