#nullable disable
#pragma warning disable CS0108, CS0109, CS0114
using System;
using tochiRes.osbTK.Api;
using tochiRes.osbTK.Client;
using tochiRes.osbTK.Model;
using Model = tochiRes.osbTK.Model;
using Animation3dRuntime = global::tochiRes.osbTK.Client.Runtime.Animation3d;
using Line3dRuntime = global::tochiRes.osbTK.Client.Runtime.Line3d;
using Mesh3dRuntime = global::tochiRes.osbTK.Client.Runtime.Mesh3d;
using Node3dRuntime = global::tochiRes.osbTK.Client.Runtime.Node3d;
using Sprite3dRuntime = global::tochiRes.osbTK.Client.Runtime.Sprite3d;
using Triangle3dRuntime = global::tochiRes.osbTK.Client.Runtime.Triangle3d;

namespace tochiRes.osbTK.Client.Base.Runtime;

/// <summary>
/// The abstract OsbClient `Layer3d` base client.
/// </summary>
public abstract class Layer3d : IDisposable
{
    private readonly Layer3dAPI api;
    /// <summary>The bound runtime value model.</summary>
    protected object RawValue { get; set; }

    /// <summary>
    /// Creates a new abstract `Layer3d` base client.
    /// </summary>
    protected Layer3d(Configuration configuration, Layer3dAPI api, object value = null)
    {
        ClientConfiguration = configuration;
        this.api = api;
        RawValue = value ?? new Model.Layer3d();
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
    /// Create a 3D animation on the layer; the layer is assigned from this layer.
    /// </summary>
    /// <param name="texturePath">The sprite texture path.</param>
    /// <returns>Create a 3D animation on the layer; the layer is assigned from this layer.</returns>
    public Animation3dRuntime CreateAnimation(string texturePath) =>
        this.CreateAnimation(new Layer3dSpriteCreateOptions { TexturePath = texturePath });

    /// <summary>
    /// Create a 3D animation on the layer; the layer is assigned from this layer.
    /// </summary>
    /// <param name="texturePath">The sprite texture path.</param>
    /// <param name="origin">The 3D anchor origin id (`0..8`).</param>
    /// <returns>Create a 3D animation on the layer; the layer is assigned from this layer.</returns>
    public Animation3dRuntime CreateAnimation(string texturePath, int? origin) =>
        this.CreateAnimation(new Layer3dSpriteCreateOptions { TexturePath = texturePath, Origin = origin });

    /// <summary>
    /// Create a 3D animation on the layer; the layer is assigned from this layer.
    /// </summary>
    /// <param name="texturePath">The sprite texture path.</param>
    /// <param name="origin">The 3D anchor origin id (`0..8`).</param>
    /// <param name="name">An optional sprite node name for generator lookups.</param>
    /// <returns>Create a 3D animation on the layer; the layer is assigned from this layer.</returns>
    public Animation3dRuntime CreateAnimation(string texturePath, int? origin, string name) =>
        this.CreateAnimation(new Layer3dSpriteCreateOptions { TexturePath = texturePath, Origin = origin, Name = name });

    /// <summary>
    /// Create a 3D animation on the layer; the layer is assigned from this layer.
    /// </summary>
    /// <param name="texturePath">The sprite texture path.</param>
    /// <param name="origin">The 3D anchor origin id (`0..8`).</param>
    /// <param name="name">An optional sprite node name for generator lookups.</param>
    /// <param name="options">The remaining options; the positional values above take precedence.</param>
    /// <returns>Create a 3D animation on the layer; the layer is assigned from this layer.</returns>
    public Animation3dRuntime CreateAnimation(string texturePath, int? origin, string name, Layer3dSpriteCreateOptions options)
    {
        options.TexturePath = texturePath;
        options.Origin = origin;
        options.Name = name;
        return this.CreateAnimation(options);
    }

    /// <summary>
    /// Create a 3D animation on the layer; the layer is assigned from this layer.
    /// </summary>
    /// <param name="options">Create a 3D sprite or animation on a layer.</param>
    /// <returns>Create a 3D animation on the layer; the layer is assigned from this layer.</returns>
    public Animation3dRuntime CreateAnimation(Layer3dSpriteCreateOptions options) => (Animation3dRuntime)CreateValueClient("Animation3d", (new Layer3dAPI(ClientSessions.Transport(ClientConfiguration), ClientSessions.Transport(ClientConfiguration), ClientConfiguration)).CreateAnimation(new Model.Layer3dSpriteCreateRequest(additive: options.Additive, frameDelay: options.FrameDelay, frames: options.Frames, layer: BindModel<Model.Layer3d>(this.RawValue), loopType: options.LoopType, name: options.Name, origin: options.Origin, texturePath: options.TexturePath)));

    /// <summary>
    /// Create a 3D line on the layer; the layer is assigned from this layer.
    /// </summary>
    /// <param name="texturePath">The line texture path.</param>
    /// <returns>Create a 3D line on the layer; the layer is assigned from this layer.</returns>
    public Line3dRuntime CreateLine(string texturePath) =>
        this.CreateLine(new Layer3dLineCreateOptions { TexturePath = texturePath });

    /// <summary>
    /// Create a 3D line on the layer; the layer is assigned from this layer.
    /// </summary>
    /// <param name="texturePath">The line texture path.</param>
    /// <param name="bitmapSize">The texture size used for scale conversion.</param>
    /// <returns>Create a 3D line on the layer; the layer is assigned from this layer.</returns>
    public Line3dRuntime CreateLine(string texturePath, List<double> bitmapSize) =>
        this.CreateLine(new Layer3dLineCreateOptions { TexturePath = texturePath, BitmapSize = bitmapSize });

    /// <summary>
    /// Create a 3D line on the layer; the layer is assigned from this layer.
    /// </summary>
    /// <param name="texturePath">The line texture path.</param>
    /// <param name="bitmapSize">The texture size used for scale conversion.</param>
    /// <param name="origin">The line anchor origin id (`0..8`).</param>
    /// <returns>Create a 3D line on the layer; the layer is assigned from this layer.</returns>
    public Line3dRuntime CreateLine(string texturePath, List<double> bitmapSize, int? origin) =>
        this.CreateLine(new Layer3dLineCreateOptions { TexturePath = texturePath, BitmapSize = bitmapSize, Origin = origin });

    /// <summary>
    /// Create a 3D line on the layer; the layer is assigned from this layer.
    /// </summary>
    /// <param name="texturePath">The line texture path.</param>
    /// <param name="bitmapSize">The texture size used for scale conversion.</param>
    /// <param name="origin">The line anchor origin id (`0..8`).</param>
    /// <param name="name">An optional line node name for generator lookups.</param>
    /// <returns>Create a 3D line on the layer; the layer is assigned from this layer.</returns>
    public Line3dRuntime CreateLine(string texturePath, List<double> bitmapSize, int? origin, string name) =>
        this.CreateLine(new Layer3dLineCreateOptions { TexturePath = texturePath, BitmapSize = bitmapSize, Origin = origin, Name = name });

    /// <summary>
    /// Create a 3D line on the layer; the layer is assigned from this layer.
    /// </summary>
    /// <param name="options">Create a 3D line on a layer.</param>
    /// <returns>Create a 3D line on the layer; the layer is assigned from this layer.</returns>
    public Line3dRuntime CreateLine(Layer3dLineCreateOptions options) => (Line3dRuntime)CreateValueClient("Line3d", (new Layer3dAPI(ClientSessions.Transport(ClientConfiguration), ClientSessions.Transport(ClientConfiguration), ClientConfiguration)).CreateLine(new Model.Layer3dLineCreateRequest(bitmapSize: options.BitmapSize, layer: BindModel<Model.Layer3d>(this.RawValue), name: options.Name, origin: options.Origin, texturePath: options.TexturePath)));

    /// <summary>
    /// Create an extended 3D line with edge and cap sprites on the layer; the layer is assigned from this layer.
    /// </summary>
    /// <param name="texturePath">The body texture path.</param>
    /// <returns>Create an extended 3D line with edge and cap sprites on the layer; the layer is assigned from this layer.</returns>
    public Line3dRuntime CreateLineEx(string texturePath) =>
        this.CreateLineEx(new Layer3dLineExCreateOptions { TexturePath = texturePath });

    /// <summary>
    /// Create an extended 3D line with edge and cap sprites on the layer; the layer is assigned from this layer.
    /// </summary>
    /// <param name="texturePath">The body texture path.</param>
    /// <param name="edgeSprite">Optional edge texture path.</param>
    /// <returns>Create an extended 3D line with edge and cap sprites on the layer; the layer is assigned from this layer.</returns>
    public Line3dRuntime CreateLineEx(string texturePath, string edgeSprite) =>
        this.CreateLineEx(new Layer3dLineExCreateOptions { TexturePath = texturePath, EdgeSprite = edgeSprite });

    /// <summary>
    /// Create an extended 3D line with edge and cap sprites on the layer; the layer is assigned from this layer.
    /// </summary>
    /// <param name="texturePath">The body texture path.</param>
    /// <param name="edgeSprite">Optional edge texture path.</param>
    /// <param name="capSprite">Optional cap texture path.</param>
    /// <returns>Create an extended 3D line with edge and cap sprites on the layer; the layer is assigned from this layer.</returns>
    public Line3dRuntime CreateLineEx(string texturePath, string edgeSprite, string capSprite) =>
        this.CreateLineEx(new Layer3dLineExCreateOptions { TexturePath = texturePath, EdgeSprite = edgeSprite, CapSprite = capSprite });

    /// <summary>
    /// Create an extended 3D line with edge and cap sprites on the layer; the layer is assigned from this layer.
    /// </summary>
    /// <param name="texturePath">The body texture path.</param>
    /// <param name="edgeSprite">Optional edge texture path.</param>
    /// <param name="capSprite">Optional cap texture path.</param>
    /// <param name="origin">The line anchor origin id (`0..8`).</param>
    /// <returns>Create an extended 3D line with edge and cap sprites on the layer; the layer is assigned from this layer.</returns>
    public Line3dRuntime CreateLineEx(string texturePath, string edgeSprite, string capSprite, int? origin) =>
        this.CreateLineEx(new Layer3dLineExCreateOptions { TexturePath = texturePath, EdgeSprite = edgeSprite, CapSprite = capSprite, Origin = origin });

    /// <summary>
    /// Create an extended 3D line with edge and cap sprites on the layer; the layer is assigned from this layer.
    /// </summary>
    /// <param name="texturePath">The body texture path.</param>
    /// <param name="edgeSprite">Optional edge texture path.</param>
    /// <param name="capSprite">Optional cap texture path.</param>
    /// <param name="origin">The line anchor origin id (`0..8`).</param>
    /// <param name="options">The remaining options; the positional values above take precedence.</param>
    /// <returns>Create an extended 3D line with edge and cap sprites on the layer; the layer is assigned from this layer.</returns>
    public Line3dRuntime CreateLineEx(string texturePath, string edgeSprite, string capSprite, int? origin, Layer3dLineExCreateOptions options)
    {
        options.TexturePath = texturePath;
        options.EdgeSprite = edgeSprite;
        options.CapSprite = capSprite;
        options.Origin = origin;
        return this.CreateLineEx(options);
    }

    /// <summary>
    /// Create an extended 3D line with edge and cap sprites on the layer; the layer is assigned from this layer.
    /// </summary>
    /// <param name="options">Create an extended 3D line (edge/cap sprites) on a layer.</param>
    /// <returns>Create an extended 3D line with edge and cap sprites on the layer; the layer is assigned from this layer.</returns>
    public Line3dRuntime CreateLineEx(Layer3dLineExCreateOptions options) => (Line3dRuntime)CreateValueClient("Line3d", (new Layer3dAPI(ClientSessions.Transport(ClientConfiguration), ClientSessions.Transport(ClientConfiguration), ClientConfiguration)).CreateLineEx(new Model.Layer3dLineExCreateRequest(bitmapSize: options.BitmapSize, capOverlap: options.CapOverlap, capSprite: options.CapSprite, edgeOverlap: options.EdgeOverlap, edgeSprite: options.EdgeSprite, enableEndCap: options.EnableEndCap, enableStartCap: options.EnableStartCap, endThickness: options.EndThickness, layer: BindModel<Model.Layer3d>(this.RawValue), orientedCaps: options.OrientedCaps, origin: options.Origin, startThickness: options.StartThickness, texturePath: options.TexturePath)));

    /// <summary>
    /// Create a 3D mesh on the layer; the layer is assigned from this layer.
    /// </summary>
    /// <returns>Create a 3D mesh on the layer; the layer is assigned from this layer.</returns>
    public Mesh3dRuntime CreateMesh() =>
        this.CreateMesh(new Layer3dMeshCreateOptions {  });

    /// <summary>
    /// Create a 3D mesh on the layer; the layer is assigned from this layer.
    /// </summary>
    /// <param name="name">A label for debugging.</param>
    /// <returns>Create a 3D mesh on the layer; the layer is assigned from this layer.</returns>
    public Mesh3dRuntime CreateMesh(string name) =>
        this.CreateMesh(new Layer3dMeshCreateOptions { Name = name });

    /// <summary>
    /// Create a 3D mesh on the layer; the layer is assigned from this layer.
    /// </summary>
    /// <param name="options">Create a 3D mesh on a layer.</param>
    /// <returns>Create a 3D mesh on the layer; the layer is assigned from this layer.</returns>
    public Mesh3dRuntime CreateMesh(Layer3dMeshCreateOptions options) => (Mesh3dRuntime)CreateValueClient("Mesh3d", (new Layer3dAPI(ClientSessions.Transport(ClientConfiguration), ClientSessions.Transport(ClientConfiguration), ClientConfiguration)).CreateMesh(new Model.Layer3dMeshCreateRequest(layer: BindModel<Model.Layer3d>(this.RawValue), name: options.Name)));

    /// <summary>
    /// Create a 3D sprite on the layer; the layer is assigned from this layer.
    /// </summary>
    /// <param name="texturePath">The sprite texture path.</param>
    /// <returns>Create a 3D sprite on the layer; the layer is assigned from this layer.</returns>
    public Sprite3dRuntime CreateSprite(string texturePath) =>
        this.CreateSprite(new Layer3dSpriteCreateOptions { TexturePath = texturePath });

    /// <summary>
    /// Create a 3D sprite on the layer; the layer is assigned from this layer.
    /// </summary>
    /// <param name="texturePath">The sprite texture path.</param>
    /// <param name="origin">The 3D anchor origin id (`0..8`).</param>
    /// <returns>Create a 3D sprite on the layer; the layer is assigned from this layer.</returns>
    public Sprite3dRuntime CreateSprite(string texturePath, int? origin) =>
        this.CreateSprite(new Layer3dSpriteCreateOptions { TexturePath = texturePath, Origin = origin });

    /// <summary>
    /// Create a 3D sprite on the layer; the layer is assigned from this layer.
    /// </summary>
    /// <param name="texturePath">The sprite texture path.</param>
    /// <param name="origin">The 3D anchor origin id (`0..8`).</param>
    /// <param name="name">An optional sprite node name for generator lookups.</param>
    /// <returns>Create a 3D sprite on the layer; the layer is assigned from this layer.</returns>
    public Sprite3dRuntime CreateSprite(string texturePath, int? origin, string name) =>
        this.CreateSprite(new Layer3dSpriteCreateOptions { TexturePath = texturePath, Origin = origin, Name = name });

    /// <summary>
    /// Create a 3D sprite on the layer; the layer is assigned from this layer.
    /// </summary>
    /// <param name="texturePath">The sprite texture path.</param>
    /// <param name="origin">The 3D anchor origin id (`0..8`).</param>
    /// <param name="name">An optional sprite node name for generator lookups.</param>
    /// <param name="options">The remaining options; the positional values above take precedence.</param>
    /// <returns>Create a 3D sprite on the layer; the layer is assigned from this layer.</returns>
    public Sprite3dRuntime CreateSprite(string texturePath, int? origin, string name, Layer3dSpriteCreateOptions options)
    {
        options.TexturePath = texturePath;
        options.Origin = origin;
        options.Name = name;
        return this.CreateSprite(options);
    }

    /// <summary>
    /// Create a 3D sprite on the layer; the layer is assigned from this layer.
    /// </summary>
    /// <param name="options">Create a 3D sprite or animation on a layer.</param>
    /// <returns>Create a 3D sprite on the layer; the layer is assigned from this layer.</returns>
    public Sprite3dRuntime CreateSprite(Layer3dSpriteCreateOptions options) => (Sprite3dRuntime)CreateValueClient("Sprite3d", (new Layer3dAPI(ClientSessions.Transport(ClientConfiguration), ClientSessions.Transport(ClientConfiguration), ClientConfiguration)).CreateSprite(new Model.Layer3dSpriteCreateRequest(additive: options.Additive, frameDelay: options.FrameDelay, frames: options.Frames, layer: BindModel<Model.Layer3d>(this.RawValue), loopType: options.LoopType, name: options.Name, origin: options.Origin, texturePath: options.TexturePath)));

    /// <summary>
    /// Create a text on the layer: a 3D node at `position` holding one sprite child per letter, word, sentence, line or paragraph in reading order on its XY plane (`getChild(index)`), so node commands animate the whole text and child commands single units.
    /// </summary>
    /// <param name="text">The text to render.</param>
    /// <returns>Create a text on the layer: a 3D node at `position` holding one sprite child per letter, word, sentence, line or paragraph in reading order on its XY plane (`getChild(index)`), so node commands animate the whole text and child commands single units.</returns>
    public Node3dRuntime CreateText(string text) =>
        this.CreateText(new Layer3dTextCreateOptions { Text = text });

    /// <summary>
    /// Create a text on the layer: a 3D node at `position` holding one sprite child per letter, word, sentence, line or paragraph in reading order on its XY plane (`getChild(index)`), so node commands animate the whole text and child commands single units.
    /// </summary>
    /// <param name="text">The text to render.</param>
    /// <param name="position">Where the text's anchor is placed.</param>
    /// <returns>Create a text on the layer: a 3D node at `position` holding one sprite child per letter, word, sentence, line or paragraph in reading order on its XY plane (`getChild(index)`), so node commands animate the whole text and child commands single units.</returns>
    public Node3dRuntime CreateText(string text, Model.Vector3 position) =>
        this.CreateText(new Layer3dTextCreateOptions { Text = text, Position = position });

    /// <summary>
    /// Create a text on the layer: a 3D node at `position` holding one sprite child per letter, word, sentence, line or paragraph in reading order on its XY plane (`getChild(index)`), so node commands animate the whole text and child commands single units.
    /// </summary>
    /// <param name="text">The text to render.</param>
    /// <param name="position">Where the text's anchor is placed.</param>
    /// <param name="unit">Which units become separate sprites.</param>
    /// <returns>Create a text on the layer: a 3D node at `position` holding one sprite child per letter, word, sentence, line or paragraph in reading order on its XY plane (`getChild(index)`), so node commands animate the whole text and child commands single units.</returns>
    public Node3dRuntime CreateText(string text, Model.Vector3 position, Model.TextUnit? unit) =>
        this.CreateText(new Layer3dTextCreateOptions { Text = text, Position = position, Unit = unit });

    /// <summary>
    /// Create a text on the layer: a 3D node at `position` holding one sprite child per letter, word, sentence, line or paragraph in reading order on its XY plane (`getChild(index)`), so node commands animate the whole text and child commands single units.
    /// </summary>
    /// <param name="text">The text to render.</param>
    /// <param name="position">Where the text's anchor is placed.</param>
    /// <param name="unit">Which units become separate sprites.</param>
    /// <param name="style">The text style.</param>
    /// <returns>Create a text on the layer: a 3D node at `position` holding one sprite child per letter, word, sentence, line or paragraph in reading order on its XY plane (`getChild(index)`), so node commands animate the whole text and child commands single units.</returns>
    public Node3dRuntime CreateText(string text, Model.Vector3 position, Model.TextUnit? unit, Model.TextStyle style) =>
        this.CreateText(new Layer3dTextCreateOptions { Text = text, Position = position, Unit = unit, Style = style });

    /// <summary>
    /// Create a text on the layer: a 3D node at `position` holding one sprite child per letter, word, sentence, line or paragraph in reading order on its XY plane (`getChild(index)`), so node commands animate the whole text and child commands single units.
    /// </summary>
    /// <param name="text">The text to render.</param>
    /// <param name="position">Where the text's anchor is placed.</param>
    /// <param name="unit">Which units become separate sprites.</param>
    /// <param name="style">The text style.</param>
    /// <param name="options">The remaining options; the positional values above take precedence.</param>
    /// <returns>Create a text on the layer: a 3D node at `position` holding one sprite child per letter, word, sentence, line or paragraph in reading order on its XY plane (`getChild(index)`), so node commands animate the whole text and child commands single units.</returns>
    public Node3dRuntime CreateText(string text, Model.Vector3 position, Model.TextUnit? unit, Model.TextStyle style, Layer3dTextCreateOptions options)
    {
        options.Text = text;
        options.Position = position;
        options.Unit = unit;
        options.Style = style;
        return this.CreateText(options);
    }

    /// <summary>
    /// Create a text on the layer: a 3D node at `position` holding one sprite child per letter, word, sentence, line or paragraph in reading order on its XY plane (`getChild(index)`), so node commands animate the whole text and child commands single units.
    /// </summary>
    /// <param name="options">Create a text on a 3D layer: a parent node at `position` holding one centred sprite child per letter, word, sentence, line or paragraph, in reading order, laid out on the node's XY plane.</param>
    /// <returns>Create a text on the layer: a 3D node at `position` holding one sprite child per letter, word, sentence, line or paragraph in reading order on its XY plane (`getChild(index)`), so node commands animate the whole text and child commands single units.</returns>
    public Node3dRuntime CreateText(Layer3dTextCreateOptions options) => (Node3dRuntime)CreateValueClient("Node3d", (new Layer3dAPI(ClientSessions.Transport(ClientConfiguration), ClientSessions.Transport(ClientConfiguration), ClientConfiguration)).CreateText(new Model.Layer3dTextCreateRequest(anchor: options.Anchor, directory: options.Directory, layer: BindModel<Model.Layer3d>(this.RawValue), name: options.Name, position: options.Position, style: options.Style, text: options.Text, unit: options.Unit)));

    /// <summary>
    /// Create a 3D triangle on the layer; the layer is assigned from this layer.
    /// </summary>
    /// <param name="texturePath">The triangle texture path.</param>
    /// <returns>Create a 3D triangle on the layer; the layer is assigned from this layer.</returns>
    public Triangle3dRuntime CreateTriangle(string texturePath) =>
        this.CreateTriangle(new Layer3dTriangleCreateOptions { TexturePath = texturePath });

    /// <summary>
    /// Create a 3D triangle on the layer; the layer is assigned from this layer.
    /// </summary>
    /// <param name="texturePath">The triangle texture path.</param>
    /// <param name="bitmapSize">The texture size used for scale conversion.</param>
    /// <returns>Create a 3D triangle on the layer; the layer is assigned from this layer.</returns>
    public Triangle3dRuntime CreateTriangle(string texturePath, List<double> bitmapSize) =>
        this.CreateTriangle(new Layer3dTriangleCreateOptions { TexturePath = texturePath, BitmapSize = bitmapSize });

    /// <summary>
    /// Create a 3D triangle on the layer; the layer is assigned from this layer.
    /// </summary>
    /// <param name="texturePath">The triangle texture path.</param>
    /// <param name="bitmapSize">The texture size used for scale conversion.</param>
    /// <param name="origin">The triangle anchor origin id (`0..8`).</param>
    /// <returns>Create a 3D triangle on the layer; the layer is assigned from this layer.</returns>
    public Triangle3dRuntime CreateTriangle(string texturePath, List<double> bitmapSize, int? origin) =>
        this.CreateTriangle(new Layer3dTriangleCreateOptions { TexturePath = texturePath, BitmapSize = bitmapSize, Origin = origin });

    /// <summary>
    /// Create a 3D triangle on the layer; the layer is assigned from this layer.
    /// </summary>
    /// <param name="texturePath">The triangle texture path.</param>
    /// <param name="bitmapSize">The texture size used for scale conversion.</param>
    /// <param name="origin">The triangle anchor origin id (`0..8`).</param>
    /// <param name="name">An optional triangle node name for generator lookups.</param>
    /// <returns>Create a 3D triangle on the layer; the layer is assigned from this layer.</returns>
    public Triangle3dRuntime CreateTriangle(string texturePath, List<double> bitmapSize, int? origin, string name) =>
        this.CreateTriangle(new Layer3dTriangleCreateOptions { TexturePath = texturePath, BitmapSize = bitmapSize, Origin = origin, Name = name });

    /// <summary>
    /// Create a 3D triangle on the layer; the layer is assigned from this layer.
    /// </summary>
    /// <param name="options">Create a 3D triangle on a layer.</param>
    /// <returns>Create a 3D triangle on the layer; the layer is assigned from this layer.</returns>
    public Triangle3dRuntime CreateTriangle(Layer3dTriangleCreateOptions options) => (Triangle3dRuntime)CreateValueClient("Triangle3d", (new Layer3dAPI(ClientSessions.Transport(ClientConfiguration), ClientSessions.Transport(ClientConfiguration), ClientConfiguration)).CreateTriangle(new Model.Layer3dTriangleCreateRequest(bitmapSize: options.BitmapSize, layer: BindModel<Model.Layer3d>(this.RawValue), name: options.Name, origin: options.Origin, texturePath: options.TexturePath)));

    /// <summary>
    /// Look up a 3D animation created on the layer by index or name.
    /// </summary>
    /// <returns>Look up a 3D animation created on the layer by index or name.</returns>
    public Animation3dRuntime GetAnimation() =>
        this.GetAnimation(new Layer3dObjectOptions {  });

    /// <summary>
    /// Look up a 3D animation created on the layer by index or name.
    /// </summary>
    /// <param name="index">The object index among the layer's objects of the requested kind.</param>
    /// <returns>Look up a 3D animation created on the layer by index or name.</returns>
    public Animation3dRuntime GetAnimation(int? index) =>
        this.GetAnimation(new Layer3dObjectOptions { Index = index });

    /// <summary>
    /// Look up a 3D animation created on the layer by index or name.
    /// </summary>
    /// <param name="index">The object index among the layer's objects of the requested kind.</param>
    /// <param name="options">The remaining options; the positional values above take precedence.</param>
    /// <returns>Look up a 3D animation created on the layer by index or name.</returns>
    public Animation3dRuntime GetAnimation(int? index, Layer3dObjectOptions options)
    {
        options.Index = index;
        return this.GetAnimation(options);
    }

    /// <summary>
    /// Look up a 3D animation created on the layer by index or name.
    /// </summary>
    /// <param name="options">Look up a 3D object created on a layer by index or name.</param>
    /// <returns>Look up a 3D animation created on the layer by index or name.</returns>
    public Animation3dRuntime GetAnimation(Layer3dObjectOptions options) => (Animation3dRuntime)CreateValueClient("Animation3d", (new Layer3dAPI(ClientSessions.Transport(ClientConfiguration), ClientSessions.Transport(ClientConfiguration), ClientConfiguration)).GetAnimation(new Model.Layer3dObjectRequest(index: options.Index, layer: BindModel<Model.Layer3d>(this.RawValue), name: options.Name)));

    /// <summary>
    /// Look up a 3D line created on the layer by index or name.
    /// </summary>
    /// <returns>Look up a 3D line created on the layer by index or name.</returns>
    public Line3dRuntime GetLine() =>
        this.GetLine(new Layer3dObjectOptions {  });

    /// <summary>
    /// Look up a 3D line created on the layer by index or name.
    /// </summary>
    /// <param name="index">The object index among the layer's objects of the requested kind.</param>
    /// <returns>Look up a 3D line created on the layer by index or name.</returns>
    public Line3dRuntime GetLine(int? index) =>
        this.GetLine(new Layer3dObjectOptions { Index = index });

    /// <summary>
    /// Look up a 3D line created on the layer by index or name.
    /// </summary>
    /// <param name="index">The object index among the layer's objects of the requested kind.</param>
    /// <param name="options">The remaining options; the positional values above take precedence.</param>
    /// <returns>Look up a 3D line created on the layer by index or name.</returns>
    public Line3dRuntime GetLine(int? index, Layer3dObjectOptions options)
    {
        options.Index = index;
        return this.GetLine(options);
    }

    /// <summary>
    /// Look up a 3D line created on the layer by index or name.
    /// </summary>
    /// <param name="options">Look up a 3D object created on a layer by index or name.</param>
    /// <returns>Look up a 3D line created on the layer by index or name.</returns>
    public Line3dRuntime GetLine(Layer3dObjectOptions options) => (Line3dRuntime)CreateValueClient("Line3d", (new Layer3dAPI(ClientSessions.Transport(ClientConfiguration), ClientSessions.Transport(ClientConfiguration), ClientConfiguration)).GetLine(new Model.Layer3dObjectRequest(index: options.Index, layer: BindModel<Model.Layer3d>(this.RawValue), name: options.Name)));

    /// <summary>
    /// Look up a 3D mesh created on the layer by index or name.
    /// </summary>
    /// <returns>Look up a 3D mesh created on the layer by index or name.</returns>
    public Mesh3dRuntime GetMesh() =>
        this.GetMesh(new Layer3dObjectOptions {  });

    /// <summary>
    /// Look up a 3D mesh created on the layer by index or name.
    /// </summary>
    /// <param name="index">The object index among the layer's objects of the requested kind.</param>
    /// <returns>Look up a 3D mesh created on the layer by index or name.</returns>
    public Mesh3dRuntime GetMesh(int? index) =>
        this.GetMesh(new Layer3dObjectOptions { Index = index });

    /// <summary>
    /// Look up a 3D mesh created on the layer by index or name.
    /// </summary>
    /// <param name="index">The object index among the layer's objects of the requested kind.</param>
    /// <param name="options">The remaining options; the positional values above take precedence.</param>
    /// <returns>Look up a 3D mesh created on the layer by index or name.</returns>
    public Mesh3dRuntime GetMesh(int? index, Layer3dObjectOptions options)
    {
        options.Index = index;
        return this.GetMesh(options);
    }

    /// <summary>
    /// Look up a 3D mesh created on the layer by index or name.
    /// </summary>
    /// <param name="options">Look up a 3D object created on a layer by index or name.</param>
    /// <returns>Look up a 3D mesh created on the layer by index or name.</returns>
    public Mesh3dRuntime GetMesh(Layer3dObjectOptions options) => (Mesh3dRuntime)CreateValueClient("Mesh3d", (new Layer3dAPI(ClientSessions.Transport(ClientConfiguration), ClientSessions.Transport(ClientConfiguration), ClientConfiguration)).GetMesh(new Model.Layer3dObjectRequest(index: options.Index, layer: BindModel<Model.Layer3d>(this.RawValue), name: options.Name)));

    /// <summary>
    /// Look up a 3D sprite created on the layer by index or name.
    /// </summary>
    /// <returns>Look up a 3D sprite created on the layer by index or name.</returns>
    public Sprite3dRuntime GetSprite() =>
        this.GetSprite(new Layer3dObjectOptions {  });

    /// <summary>
    /// Look up a 3D sprite created on the layer by index or name.
    /// </summary>
    /// <param name="index">The object index among the layer's objects of the requested kind.</param>
    /// <returns>Look up a 3D sprite created on the layer by index or name.</returns>
    public Sprite3dRuntime GetSprite(int? index) =>
        this.GetSprite(new Layer3dObjectOptions { Index = index });

    /// <summary>
    /// Look up a 3D sprite created on the layer by index or name.
    /// </summary>
    /// <param name="index">The object index among the layer's objects of the requested kind.</param>
    /// <param name="options">The remaining options; the positional values above take precedence.</param>
    /// <returns>Look up a 3D sprite created on the layer by index or name.</returns>
    public Sprite3dRuntime GetSprite(int? index, Layer3dObjectOptions options)
    {
        options.Index = index;
        return this.GetSprite(options);
    }

    /// <summary>
    /// Look up a 3D sprite created on the layer by index or name.
    /// </summary>
    /// <param name="options">Look up a 3D object created on a layer by index or name.</param>
    /// <returns>Look up a 3D sprite created on the layer by index or name.</returns>
    public Sprite3dRuntime GetSprite(Layer3dObjectOptions options) => (Sprite3dRuntime)CreateValueClient("Sprite3d", (new Layer3dAPI(ClientSessions.Transport(ClientConfiguration), ClientSessions.Transport(ClientConfiguration), ClientConfiguration)).GetSprite(new Model.Layer3dObjectRequest(index: options.Index, layer: BindModel<Model.Layer3d>(this.RawValue), name: options.Name)));

    /// <summary>
    /// Look up a 3D triangle created on the layer by index or name.
    /// </summary>
    /// <returns>Look up a 3D triangle created on the layer by index or name.</returns>
    public Triangle3dRuntime GetTriangle() =>
        this.GetTriangle(new Layer3dObjectOptions {  });

    /// <summary>
    /// Look up a 3D triangle created on the layer by index or name.
    /// </summary>
    /// <param name="index">The object index among the layer's objects of the requested kind.</param>
    /// <returns>Look up a 3D triangle created on the layer by index or name.</returns>
    public Triangle3dRuntime GetTriangle(int? index) =>
        this.GetTriangle(new Layer3dObjectOptions { Index = index });

    /// <summary>
    /// Look up a 3D triangle created on the layer by index or name.
    /// </summary>
    /// <param name="index">The object index among the layer's objects of the requested kind.</param>
    /// <param name="options">The remaining options; the positional values above take precedence.</param>
    /// <returns>Look up a 3D triangle created on the layer by index or name.</returns>
    public Triangle3dRuntime GetTriangle(int? index, Layer3dObjectOptions options)
    {
        options.Index = index;
        return this.GetTriangle(options);
    }

    /// <summary>
    /// Look up a 3D triangle created on the layer by index or name.
    /// </summary>
    /// <param name="options">Look up a 3D object created on a layer by index or name.</param>
    /// <returns>Look up a 3D triangle created on the layer by index or name.</returns>
    public Triangle3dRuntime GetTriangle(Layer3dObjectOptions options) => (Triangle3dRuntime)CreateValueClient("Triangle3d", (new Layer3dAPI(ClientSessions.Transport(ClientConfiguration), ClientSessions.Transport(ClientConfiguration), ClientConfiguration)).GetTriangle(new Model.Layer3dObjectRequest(index: options.Index, layer: BindModel<Model.Layer3d>(this.RawValue), name: options.Name)));
}
