package moe.tochi.osbtk.client.base.runtime;

import moe.tochi.osbtk.ApiClient;
import moe.tochi.osbtk.ApiException;
import moe.tochi.osbtk.ClientLease;
import moe.tochi.osbtk.ClientSessions;
import moe.tochi.osbtk.api.StoryboardObjectGeneratorAPI;
import moe.tochi.osbtk.model.EffectLayerCreateRequest;
import moe.tochi.osbtk.model.LayerHandleRequest;
import moe.tochi.osbtk.model.OsbLayer;
import moe.tochi.osbtk.client.EffectLayerCreateOptions;
import moe.tochi.osbtk.client.LayerHandleOptions;
import java.util.List;
import java.util.Map;

/**
 * The abstract OsbClient `StoryboardObjectGenerator` base client.
 */
public abstract class StoryboardObjectGenerator implements AutoCloseable {
    /** The bound runtime value model. */
    protected Object value;

    private final StoryboardObjectGeneratorAPI api;

    /**
     * Creates a StoryboardObjectGenerator base client.
     *
     * @param configuration the client configuration
     * @param api the StoryboardObjectGenerator API
     * @param value the bound runtime value model
     */
    protected StoryboardObjectGenerator(ApiClient configuration, StoryboardObjectGeneratorAPI api, Object value) {
        this.clientConfiguration = configuration;
        this.api = api;
        this.value = value;
    }
    private ClientLease clientLease;
    private boolean clientClosed;

    /**
     * The API client used to construct child clients.
     */
    protected ApiClient clientConfiguration;

    /**
     * Registers the bridge session owned by this client.
     *
     * @param lease the client lease
     */
    protected void initializeClient(ClientLease lease) {
        this.clientLease = lease;
        this.clientConfiguration = lease.apiClient();
    }

    /**
     * Whether this client has been closed.
     *
     * @return true when closed
     */
    public boolean isClosed() {
        return clientClosed;
    }

    /**
     * Releases the native bridge session owned by this client.
     */
    @Override
    public void close() {
        if (clientClosed) {
            return;
        }
        clientClosed = true;
        if (clientLease != null) {
            clientLease.close();
        }
    }

    /**
     * Creates the public effect-layer client for a layer handle.
     *
     * @param handle the layer handle
     * @return the public effect-layer client
     */
    protected abstract moe.tochi.osbtk.client.runtime.EffectLayer createEffectLayerClient(int handle);

    /** Wraps a runtime value factory result as its public client. */
    protected Object createValueClient(String tag, Object value) {
        return value;
    }

    /** Wraps a scene camera lookup result as its public client. */
    protected Object cameraValueClient(Object value) {
        return value;
    }

    /** Coerces the bound runtime value model to a generated request property model. */
    protected static <T> T bindValue(Class<T> model, Object value) {
        if (value == null) {
            return null;
        }
        if (model.isInstance(value)) {
            return model.cast(value);
        }
        com.google.gson.Gson gson = moe.tochi.osbtk.JSON.getGson();
        com.google.gson.JsonObject source = gson.toJsonTree(value).getAsJsonObject();
        com.google.gson.JsonObject merged;
        try {
            java.lang.reflect.Field field = model.getField("openapiFields");
            @SuppressWarnings("unchecked")
            java.util.Set<String> allowed = (java.util.Set<String>) field.get(null);
            merged = gson.toJsonTree(model.getDeclaredConstructor().newInstance()).getAsJsonObject();
            for (java.util.Map.Entry<String, com.google.gson.JsonElement> entry : source.entrySet()) {
                if (allowed.contains(entry.getKey()) && !entry.getValue().isJsonNull()) {
                    merged.add(entry.getKey(), entry.getValue());
                }
            }
        } catch (Exception error) {
            throw new IllegalStateException("Cannot bind runtime value to " + model.getName(), error);
        }
        return gson.fromJson(merged, model);
    }

    /**
     * Resolve or create a storyboard layer and bind it to the effect-layer model (an adjustment-like layer whose effects apply recursively to its sprites, groups and scene objects).
     *
     * @return Resolve or create a storyboard layer and bind it to the effect-layer model (an adjustment-like layer whose effects apply recursively to its sprites, groups and scene objects).
     */
    public moe.tochi.osbtk.client.runtime.EffectLayer createEffectLayer() throws ApiException {
        return createEffectLayer(EffectLayerCreateOptions.builder().build());
    }

    /**
     * Resolve or create a storyboard layer and bind it to the effect-layer model (an adjustment-like layer whose effects apply recursively to its sprites, groups and scene objects).
     *
     * @param index The layer index to look up.
     *
     * @return Resolve or create a storyboard layer and bind it to the effect-layer model (an adjustment-like layer whose effects apply recursively to its sprites, groups and scene objects).
     */
    public moe.tochi.osbtk.client.runtime.EffectLayer createEffectLayer(Integer index) throws ApiException {
        return createEffectLayer(EffectLayerCreateOptions.builder().index(index).build());
    }

    /**
     * Resolve or create a storyboard layer and bind it to the effect-layer model (an adjustment-like layer whose effects apply recursively to its sprites, groups and scene objects).
     *
     * @param index The layer index to look up.
     * @param options A builder holding the remaining options; the positional values above take precedence.
     *
     * @return Resolve or create a storyboard layer and bind it to the effect-layer model (an adjustment-like layer whose effects apply recursively to its sprites, groups and scene objects).
     */
    public moe.tochi.osbtk.client.runtime.EffectLayer createEffectLayer(Integer index, EffectLayerCreateOptions.Builder options) throws ApiException {
        return createEffectLayer(options.index(index).build());
    }

    /**
     * Resolve or create a storyboard layer and bind it to the effect-layer model (an adjustment-like layer whose effects apply recursively to its sprites, groups and scene objects).
     *
     * @param options Create an effect layer (or resolve an existing layer bound to the effect-layer model).
     *
     * @return Resolve or create a storyboard layer and bind it to the effect-layer model (an adjustment-like layer whose effects apply recursively to its sprites, groups and scene objects).
     */
    public moe.tochi.osbtk.client.runtime.EffectLayer createEffectLayer(EffectLayerCreateOptions options) throws ApiException {
        moe.tochi.osbtk.model.EffectLayer handle = api.createEffectLayer(new EffectLayerCreateRequest()
            .index(options.index)
            .layerHandle(null)
            .name(options.name)
            .osbLayer(options.osbLayer));
        return createEffectLayerClient(handle.getLayer());
    }

    /**
     * Resolve or create a storyboard layer and bind it to the 2D effect-layer model.
     *
     * @return Resolve or create a storyboard layer and bind it to the 2D effect-layer model.
     */
    public moe.tochi.osbtk.client.runtime.EffectLayer2d createEffectLayer2d() throws ApiException {
        return createEffectLayer2d(EffectLayerCreateOptions.builder().build());
    }

    /**
     * Resolve or create a storyboard layer and bind it to the 2D effect-layer model.
     *
     * @param index The layer index to look up.
     *
     * @return Resolve or create a storyboard layer and bind it to the 2D effect-layer model.
     */
    public moe.tochi.osbtk.client.runtime.EffectLayer2d createEffectLayer2d(Integer index) throws ApiException {
        return createEffectLayer2d(EffectLayerCreateOptions.builder().index(index).build());
    }

    /**
     * Resolve or create a storyboard layer and bind it to the 2D effect-layer model.
     *
     * @param index The layer index to look up.
     * @param options A builder holding the remaining options; the positional values above take precedence.
     *
     * @return Resolve or create a storyboard layer and bind it to the 2D effect-layer model.
     */
    public moe.tochi.osbtk.client.runtime.EffectLayer2d createEffectLayer2d(Integer index, EffectLayerCreateOptions.Builder options) throws ApiException {
        return createEffectLayer2d(options.index(index).build());
    }

    /**
     * Resolve or create a storyboard layer and bind it to the 2D effect-layer model.
     *
     * @param options Create an effect layer (or resolve an existing layer bound to the effect-layer model).
     *
     * @return Resolve or create a storyboard layer and bind it to the 2D effect-layer model.
     */
    public moe.tochi.osbtk.client.runtime.EffectLayer2d createEffectLayer2d(EffectLayerCreateOptions options) throws ApiException {
        return (moe.tochi.osbtk.client.runtime.EffectLayer2d) createValueClient("EffectLayer2d", api.createEffectLayer2d(new EffectLayerCreateRequest()
            .index(options.index)
            .layerHandle(null)
            .name(options.name)
            .osbLayer(options.osbLayer)));
    }

    /**
     * Resolve or create a storyboard layer and bind it to the 3D effect-layer model.
     *
     * @return Resolve or create a storyboard layer and bind it to the 3D effect-layer model.
     */
    public moe.tochi.osbtk.client.runtime.EffectLayer3d createEffectLayer3d() throws ApiException {
        return createEffectLayer3d(EffectLayerCreateOptions.builder().build());
    }

    /**
     * Resolve or create a storyboard layer and bind it to the 3D effect-layer model.
     *
     * @param index The layer index to look up.
     *
     * @return Resolve or create a storyboard layer and bind it to the 3D effect-layer model.
     */
    public moe.tochi.osbtk.client.runtime.EffectLayer3d createEffectLayer3d(Integer index) throws ApiException {
        return createEffectLayer3d(EffectLayerCreateOptions.builder().index(index).build());
    }

    /**
     * Resolve or create a storyboard layer and bind it to the 3D effect-layer model.
     *
     * @param index The layer index to look up.
     * @param options A builder holding the remaining options; the positional values above take precedence.
     *
     * @return Resolve or create a storyboard layer and bind it to the 3D effect-layer model.
     */
    public moe.tochi.osbtk.client.runtime.EffectLayer3d createEffectLayer3d(Integer index, EffectLayerCreateOptions.Builder options) throws ApiException {
        return createEffectLayer3d(options.index(index).build());
    }

    /**
     * Resolve or create a storyboard layer and bind it to the 3D effect-layer model.
     *
     * @param options Create an effect layer (or resolve an existing layer bound to the effect-layer model).
     *
     * @return Resolve or create a storyboard layer and bind it to the 3D effect-layer model.
     */
    public moe.tochi.osbtk.client.runtime.EffectLayer3d createEffectLayer3d(EffectLayerCreateOptions options) throws ApiException {
        return (moe.tochi.osbtk.client.runtime.EffectLayer3d) createValueClient("EffectLayer3d", api.createEffectLayer3d(new EffectLayerCreateRequest()
            .index(options.index)
            .layerHandle(null)
            .name(options.name)
            .osbLayer(options.osbLayer)));
    }

    /**
     * Resolve or create a storyboard layer and bind it to the effect-layer model.
     *
     * @return Resolve or create a storyboard layer and bind it to the effect-layer model.
     */
    public moe.tochi.osbtk.client.runtime.EffectLayer getEffectLayer() throws ApiException {
        return getEffectLayer(EffectLayerCreateOptions.builder().build());
    }

    /**
     * Resolve or create a storyboard layer and bind it to the effect-layer model.
     *
     * @param index The layer index to look up.
     *
     * @return Resolve or create a storyboard layer and bind it to the effect-layer model.
     */
    public moe.tochi.osbtk.client.runtime.EffectLayer getEffectLayer(Integer index) throws ApiException {
        return getEffectLayer(EffectLayerCreateOptions.builder().index(index).build());
    }

    /**
     * Resolve or create a storyboard layer and bind it to the effect-layer model.
     *
     * @param index The layer index to look up.
     * @param options A builder holding the remaining options; the positional values above take precedence.
     *
     * @return Resolve or create a storyboard layer and bind it to the effect-layer model.
     */
    public moe.tochi.osbtk.client.runtime.EffectLayer getEffectLayer(Integer index, EffectLayerCreateOptions.Builder options) throws ApiException {
        return getEffectLayer(options.index(index).build());
    }

    /**
     * Resolve or create a storyboard layer and bind it to the effect-layer model.
     *
     * @param options Create an effect layer (or resolve an existing layer bound to the effect-layer model).
     *
     * @return Resolve or create a storyboard layer and bind it to the effect-layer model.
     */
    public moe.tochi.osbtk.client.runtime.EffectLayer getEffectLayer(EffectLayerCreateOptions options) throws ApiException {
        moe.tochi.osbtk.model.EffectLayer handle = api.getEffectLayer(new EffectLayerCreateRequest()
            .index(options.index)
            .layerHandle(null)
            .name(options.name)
            .osbLayer(options.osbLayer));
        return createEffectLayerClient(handle.getLayer());
    }

    /**
     * Resolve or create a storyboard layer and bind it to the 2D effect-layer model.
     *
     * @return Resolve or create a storyboard layer and bind it to the 2D effect-layer model.
     */
    public moe.tochi.osbtk.client.runtime.EffectLayer2d getEffectLayer2d() throws ApiException {
        return getEffectLayer2d(EffectLayerCreateOptions.builder().build());
    }

    /**
     * Resolve or create a storyboard layer and bind it to the 2D effect-layer model.
     *
     * @param index The layer index to look up.
     *
     * @return Resolve or create a storyboard layer and bind it to the 2D effect-layer model.
     */
    public moe.tochi.osbtk.client.runtime.EffectLayer2d getEffectLayer2d(Integer index) throws ApiException {
        return getEffectLayer2d(EffectLayerCreateOptions.builder().index(index).build());
    }

    /**
     * Resolve or create a storyboard layer and bind it to the 2D effect-layer model.
     *
     * @param index The layer index to look up.
     * @param options A builder holding the remaining options; the positional values above take precedence.
     *
     * @return Resolve or create a storyboard layer and bind it to the 2D effect-layer model.
     */
    public moe.tochi.osbtk.client.runtime.EffectLayer2d getEffectLayer2d(Integer index, EffectLayerCreateOptions.Builder options) throws ApiException {
        return getEffectLayer2d(options.index(index).build());
    }

    /**
     * Resolve or create a storyboard layer and bind it to the 2D effect-layer model.
     *
     * @param options Create an effect layer (or resolve an existing layer bound to the effect-layer model).
     *
     * @return Resolve or create a storyboard layer and bind it to the 2D effect-layer model.
     */
    public moe.tochi.osbtk.client.runtime.EffectLayer2d getEffectLayer2d(EffectLayerCreateOptions options) throws ApiException {
        return (moe.tochi.osbtk.client.runtime.EffectLayer2d) createValueClient("EffectLayer2d", api.getEffectLayer2d(new EffectLayerCreateRequest()
            .index(options.index)
            .layerHandle(null)
            .name(options.name)
            .osbLayer(options.osbLayer)));
    }

    /**
     * Resolve or create a storyboard layer and bind it to the 3D effect-layer model.
     *
     * @return Resolve or create a storyboard layer and bind it to the 3D effect-layer model.
     */
    public moe.tochi.osbtk.client.runtime.EffectLayer3d getEffectLayer3d() throws ApiException {
        return getEffectLayer3d(EffectLayerCreateOptions.builder().build());
    }

    /**
     * Resolve or create a storyboard layer and bind it to the 3D effect-layer model.
     *
     * @param index The layer index to look up.
     *
     * @return Resolve or create a storyboard layer and bind it to the 3D effect-layer model.
     */
    public moe.tochi.osbtk.client.runtime.EffectLayer3d getEffectLayer3d(Integer index) throws ApiException {
        return getEffectLayer3d(EffectLayerCreateOptions.builder().index(index).build());
    }

    /**
     * Resolve or create a storyboard layer and bind it to the 3D effect-layer model.
     *
     * @param index The layer index to look up.
     * @param options A builder holding the remaining options; the positional values above take precedence.
     *
     * @return Resolve or create a storyboard layer and bind it to the 3D effect-layer model.
     */
    public moe.tochi.osbtk.client.runtime.EffectLayer3d getEffectLayer3d(Integer index, EffectLayerCreateOptions.Builder options) throws ApiException {
        return getEffectLayer3d(options.index(index).build());
    }

    /**
     * Resolve or create a storyboard layer and bind it to the 3D effect-layer model.
     *
     * @param options Create an effect layer (or resolve an existing layer bound to the effect-layer model).
     *
     * @return Resolve or create a storyboard layer and bind it to the 3D effect-layer model.
     */
    public moe.tochi.osbtk.client.runtime.EffectLayer3d getEffectLayer3d(EffectLayerCreateOptions options) throws ApiException {
        return (moe.tochi.osbtk.client.runtime.EffectLayer3d) createValueClient("EffectLayer3d", api.getEffectLayer3d(new EffectLayerCreateRequest()
            .index(options.index)
            .layerHandle(null)
            .name(options.name)
            .osbLayer(options.osbLayer)));
    }

    /**
     * Resolve or create a storyboard layer by name or index and bind it to the 2D object model.
     *
     * @return Resolve or create a storyboard layer by name or index and bind it to the 2D object model.
     */
    public moe.tochi.osbtk.client.runtime.Layer2d getLayer2d() throws ApiException {
        return getLayer2d(LayerHandleOptions.builder().build());
    }

    /**
     * Resolve or create a storyboard layer by name or index and bind it to the 2D object model.
     *
     * @param name The layer name. When supplied without an index, the layer is created on first use.
     *
     * @return Resolve or create a storyboard layer by name or index and bind it to the 2D object model.
     */
    public moe.tochi.osbtk.client.runtime.Layer2d getLayer2d(String name) throws ApiException {
        return getLayer2d(LayerHandleOptions.builder().name(name).build());
    }

    /**
     * Resolve or create a storyboard layer by name or index and bind it to the 2D object model.
     *
     * @param name The layer name. When supplied without an index, the layer is created on first use.
     * @param osbLayer The standard osu! layer to assign when creating a custom layer, or to constrain an index lookup to layers on that osu! layer. When omitted, standard layer names keep their matching layer and custom names default to `Foreground`.
     *
     * @return Resolve or create a storyboard layer by name or index and bind it to the 2D object model.
     */
    public moe.tochi.osbtk.client.runtime.Layer2d getLayer2d(String name, OsbLayer osbLayer) throws ApiException {
        return getLayer2d(LayerHandleOptions.builder().name(name).osbLayer(osbLayer).build());
    }

    /**
     * Resolve or create a storyboard layer by name or index and bind it to the 2D object model.
     *
     * @param name The layer name. When supplied without an index, the layer is created on first use.
     * @param osbLayer The standard osu! layer to assign when creating a custom layer, or to constrain an index lookup to layers on that osu! layer. When omitted, standard layer names keep their matching layer and custom names default to `Foreground`.
     * @param options A builder holding the remaining options; the positional values above take precedence.
     *
     * @return Resolve or create a storyboard layer by name or index and bind it to the 2D object model.
     */
    public moe.tochi.osbtk.client.runtime.Layer2d getLayer2d(String name, OsbLayer osbLayer, LayerHandleOptions.Builder options) throws ApiException {
        return getLayer2d(options.name(name).osbLayer(osbLayer).build());
    }

    /**
     * Resolve or create a storyboard layer by name or index and bind it to the 2D object model.
     *
     * @param options Resolve or create a layer by name or index.
     *
     * @return Resolve or create a storyboard layer by name or index and bind it to the 2D object model.
     */
    public moe.tochi.osbtk.client.runtime.Layer2d getLayer2d(LayerHandleOptions options) throws ApiException {
        return (moe.tochi.osbtk.client.runtime.Layer2d) createValueClient("Layer2d", api.getLayer2d(new LayerHandleRequest()
            .index(options.index)
            .layerHandle(null)
            .name(options.name)
            .osbLayer(options.osbLayer)));
    }

    /**
     * Resolve or create a storyboard layer by name or index and bind it to the 3D object model.
     *
     * @return Resolve or create a storyboard layer by name or index and bind it to the 3D object model.
     */
    public moe.tochi.osbtk.client.runtime.Layer3d getLayer3d() throws ApiException {
        return getLayer3d(LayerHandleOptions.builder().build());
    }

    /**
     * Resolve or create a storyboard layer by name or index and bind it to the 3D object model.
     *
     * @param name The layer name. When supplied without an index, the layer is created on first use.
     *
     * @return Resolve or create a storyboard layer by name or index and bind it to the 3D object model.
     */
    public moe.tochi.osbtk.client.runtime.Layer3d getLayer3d(String name) throws ApiException {
        return getLayer3d(LayerHandleOptions.builder().name(name).build());
    }

    /**
     * Resolve or create a storyboard layer by name or index and bind it to the 3D object model.
     *
     * @param name The layer name. When supplied without an index, the layer is created on first use.
     * @param osbLayer The standard osu! layer to assign when creating a custom layer, or to constrain an index lookup to layers on that osu! layer. When omitted, standard layer names keep their matching layer and custom names default to `Foreground`.
     *
     * @return Resolve or create a storyboard layer by name or index and bind it to the 3D object model.
     */
    public moe.tochi.osbtk.client.runtime.Layer3d getLayer3d(String name, OsbLayer osbLayer) throws ApiException {
        return getLayer3d(LayerHandleOptions.builder().name(name).osbLayer(osbLayer).build());
    }

    /**
     * Resolve or create a storyboard layer by name or index and bind it to the 3D object model.
     *
     * @param name The layer name. When supplied without an index, the layer is created on first use.
     * @param osbLayer The standard osu! layer to assign when creating a custom layer, or to constrain an index lookup to layers on that osu! layer. When omitted, standard layer names keep their matching layer and custom names default to `Foreground`.
     * @param options A builder holding the remaining options; the positional values above take precedence.
     *
     * @return Resolve or create a storyboard layer by name or index and bind it to the 3D object model.
     */
    public moe.tochi.osbtk.client.runtime.Layer3d getLayer3d(String name, OsbLayer osbLayer, LayerHandleOptions.Builder options) throws ApiException {
        return getLayer3d(options.name(name).osbLayer(osbLayer).build());
    }

    /**
     * Resolve or create a storyboard layer by name or index and bind it to the 3D object model.
     *
     * @param options Resolve or create a layer by name or index.
     *
     * @return Resolve or create a storyboard layer by name or index and bind it to the 3D object model.
     */
    public moe.tochi.osbtk.client.runtime.Layer3d getLayer3d(LayerHandleOptions options) throws ApiException {
        return (moe.tochi.osbtk.client.runtime.Layer3d) createValueClient("Layer3d", api.getLayer3d(new LayerHandleRequest()
            .index(options.index)
            .layerHandle(null)
            .name(options.name)
            .osbLayer(options.osbLayer)));
    }
}
