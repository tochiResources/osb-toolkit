package moe.tochi.osbtk.client.base.runtime;

import moe.tochi.osbtk.ApiClient;
import moe.tochi.osbtk.ApiException;
import moe.tochi.osbtk.ClientLease;
import moe.tochi.osbtk.ClientSessions;
import moe.tochi.osbtk.api.StoryboardObjectScene3dAPI;
import moe.tochi.osbtk.model.LayerHandleRequest;
import moe.tochi.osbtk.model.OsbLayer;
import moe.tochi.osbtk.client.LayerHandleOptions;
import java.util.List;
import java.util.Map;

/**
 * The abstract OsbClient `StoryboardObjectScene3d` base client.
 */
public abstract class StoryboardObjectScene3d extends Object3d implements AutoCloseable {
    private final StoryboardObjectScene3dAPI api;

    /**
     * Creates a StoryboardObjectScene3d base client.
     *
     * @param configuration the client configuration
     * @param api the StoryboardObjectScene3d API
     * @param value the bound runtime value model
     */
    protected StoryboardObjectScene3d(ApiClient configuration, StoryboardObjectScene3dAPI api, Object value) {
        super(configuration, new moe.tochi.osbtk.api.Object3dAPI(configuration), value);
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
