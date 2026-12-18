#nullable disable
#pragma warning disable CS0108, CS0109, CS0114
using System;
using tochiRes.osbTK.Api;
using tochiRes.osbTK.Client;
using tochiRes.osbTK.Model;
using Model = tochiRes.osbTK.Model;
using Layer2dRuntime = global::tochiRes.osbTK.Client.Runtime.Layer2d;
using Layer3dRuntime = global::tochiRes.osbTK.Client.Runtime.Layer3d;

namespace tochiRes.osbTK.Client.Base.Runtime;

/// <summary>
/// The abstract OsbClient `StoryboardObjectGenerator` base client.
/// </summary>
public abstract class StoryboardObjectGenerator : IDisposable
{
    private readonly StoryboardObjectGeneratorAPI api;
    /// <summary>The bound runtime value model.</summary>
    protected object RawValue { get; set; }

    /// <summary>
    /// Creates a new abstract `StoryboardObjectGenerator` base client.
    /// </summary>
    protected StoryboardObjectGenerator(Configuration configuration, StoryboardObjectGeneratorAPI api, object value = null)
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
    /// Resolve or create a storyboard layer by name or index and bind it to the 2D object model.
    /// </summary>
    /// <returns>Resolve or create a storyboard layer by name or index and bind it to the 2D object model.</returns>
    public Layer2dRuntime GetLayer2d() =>
        this.GetLayer2d(new LayerHandleOptions {  });

    /// <summary>
    /// Resolve or create a storyboard layer by name or index and bind it to the 2D object model.
    /// </summary>
    /// <param name="name">The layer name. When supplied without an index, the layer is created on first use.</param>
    /// <returns>Resolve or create a storyboard layer by name or index and bind it to the 2D object model.</returns>
    public Layer2dRuntime GetLayer2d(string name) =>
        this.GetLayer2d(new LayerHandleOptions { Name = name });

    /// <summary>
    /// Resolve or create a storyboard layer by name or index and bind it to the 2D object model.
    /// </summary>
    /// <param name="name">The layer name. When supplied without an index, the layer is created on first use.</param>
    /// <param name="osbLayer">The standard osu! layer to assign when creating a custom layer, or to constrain an index lookup to layers on that osu! layer. When omitted, standard layer names keep their matching layer and custom names default to `Foreground`.</param>
    /// <returns>Resolve or create a storyboard layer by name or index and bind it to the 2D object model.</returns>
    public Layer2dRuntime GetLayer2d(string name, Model.OsbLayer? osbLayer) =>
        this.GetLayer2d(new LayerHandleOptions { Name = name, OsbLayer = osbLayer });

    /// <summary>
    /// Resolve or create a storyboard layer by name or index and bind it to the 2D object model.
    /// </summary>
    /// <param name="name">The layer name. When supplied without an index, the layer is created on first use.</param>
    /// <param name="osbLayer">The standard osu! layer to assign when creating a custom layer, or to constrain an index lookup to layers on that osu! layer. When omitted, standard layer names keep their matching layer and custom names default to `Foreground`.</param>
    /// <param name="options">The remaining options; the positional values above take precedence.</param>
    /// <returns>Resolve or create a storyboard layer by name or index and bind it to the 2D object model.</returns>
    public Layer2dRuntime GetLayer2d(string name, Model.OsbLayer? osbLayer, LayerHandleOptions options)
    {
        options.Name = name;
        options.OsbLayer = osbLayer;
        return this.GetLayer2d(options);
    }

    /// <summary>
    /// Resolve or create a storyboard layer by name or index and bind it to the 2D object model.
    /// </summary>
    /// <param name="options">Resolve or create a layer by name or index.</param>
    /// <returns>Resolve or create a storyboard layer by name or index and bind it to the 2D object model.</returns>
    public Layer2dRuntime GetLayer2d(LayerHandleOptions options) => (Layer2dRuntime)CreateValueClient("Layer2d", (new StoryboardObjectGeneratorAPI(ClientSessions.Transport(ClientConfiguration), ClientSessions.Transport(ClientConfiguration), ClientConfiguration)).GetLayer2d(new Model.LayerHandleRequest(index: options.Index, layerHandle: null, name: options.Name, osbLayer: options.OsbLayer)));

    /// <summary>
    /// Resolve or create a storyboard layer by name or index and bind it to the 3D object model.
    /// </summary>
    /// <returns>Resolve or create a storyboard layer by name or index and bind it to the 3D object model.</returns>
    public Layer3dRuntime GetLayer3d() =>
        this.GetLayer3d(new LayerHandleOptions {  });

    /// <summary>
    /// Resolve or create a storyboard layer by name or index and bind it to the 3D object model.
    /// </summary>
    /// <param name="name">The layer name. When supplied without an index, the layer is created on first use.</param>
    /// <returns>Resolve or create a storyboard layer by name or index and bind it to the 3D object model.</returns>
    public Layer3dRuntime GetLayer3d(string name) =>
        this.GetLayer3d(new LayerHandleOptions { Name = name });

    /// <summary>
    /// Resolve or create a storyboard layer by name or index and bind it to the 3D object model.
    /// </summary>
    /// <param name="name">The layer name. When supplied without an index, the layer is created on first use.</param>
    /// <param name="osbLayer">The standard osu! layer to assign when creating a custom layer, or to constrain an index lookup to layers on that osu! layer. When omitted, standard layer names keep their matching layer and custom names default to `Foreground`.</param>
    /// <returns>Resolve or create a storyboard layer by name or index and bind it to the 3D object model.</returns>
    public Layer3dRuntime GetLayer3d(string name, Model.OsbLayer? osbLayer) =>
        this.GetLayer3d(new LayerHandleOptions { Name = name, OsbLayer = osbLayer });

    /// <summary>
    /// Resolve or create a storyboard layer by name or index and bind it to the 3D object model.
    /// </summary>
    /// <param name="name">The layer name. When supplied without an index, the layer is created on first use.</param>
    /// <param name="osbLayer">The standard osu! layer to assign when creating a custom layer, or to constrain an index lookup to layers on that osu! layer. When omitted, standard layer names keep their matching layer and custom names default to `Foreground`.</param>
    /// <param name="options">The remaining options; the positional values above take precedence.</param>
    /// <returns>Resolve or create a storyboard layer by name or index and bind it to the 3D object model.</returns>
    public Layer3dRuntime GetLayer3d(string name, Model.OsbLayer? osbLayer, LayerHandleOptions options)
    {
        options.Name = name;
        options.OsbLayer = osbLayer;
        return this.GetLayer3d(options);
    }

    /// <summary>
    /// Resolve or create a storyboard layer by name or index and bind it to the 3D object model.
    /// </summary>
    /// <param name="options">Resolve or create a layer by name or index.</param>
    /// <returns>Resolve or create a storyboard layer by name or index and bind it to the 3D object model.</returns>
    public Layer3dRuntime GetLayer3d(LayerHandleOptions options) => (Layer3dRuntime)CreateValueClient("Layer3d", (new StoryboardObjectGeneratorAPI(ClientSessions.Transport(ClientConfiguration), ClientSessions.Transport(ClientConfiguration), ClientConfiguration)).GetLayer3d(new Model.LayerHandleRequest(index: options.Index, layerHandle: null, name: options.Name, osbLayer: options.OsbLayer)));
}
