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
/// The abstract OsbClient `StoryboardObjectScene3d` base client.
/// </summary>
public abstract class StoryboardObjectScene3d : Object3d
{
    private readonly StoryboardObjectScene3dAPI api;

    /// <summary>
    /// Creates a new abstract `StoryboardObjectScene3d` base client.
    /// </summary>
    protected StoryboardObjectScene3d(Configuration configuration, StoryboardObjectScene3dAPI api, object value = null) : base(configuration, null, value)
    {
        ClientConfiguration = configuration;
        this.api = api;
        RawValue = value ?? new Model.Scene3d(nodes: new global::System.Collections.Generic.List<Model.Node3d>());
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
    public Layer2dRuntime GetLayer2d(LayerHandleOptions options) => (Layer2dRuntime)CreateValueClient("Layer2d", (new StoryboardObjectScene3dAPI(ClientSessions.Transport(ClientConfiguration), ClientSessions.Transport(ClientConfiguration), ClientConfiguration)).GetLayer2d(new Model.LayerHandleRequest(index: options.Index, layerHandle: null, name: options.Name, osbLayer: options.OsbLayer)));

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
    public Layer3dRuntime GetLayer3d(LayerHandleOptions options) => (Layer3dRuntime)CreateValueClient("Layer3d", (new StoryboardObjectScene3dAPI(ClientSessions.Transport(ClientConfiguration), ClientSessions.Transport(ClientConfiguration), ClientConfiguration)).GetLayer3d(new Model.LayerHandleRequest(index: options.Index, layerHandle: null, name: options.Name, osbLayer: options.OsbLayer)));
}
