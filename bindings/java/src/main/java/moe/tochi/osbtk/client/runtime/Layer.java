package moe.tochi.osbtk.client.runtime;

import moe.tochi.osbtk.ApiClient;
import moe.tochi.osbtk.ApiException;
import moe.tochi.osbtk.ClientLease;
import moe.tochi.osbtk.ClientSessions;
import moe.tochi.osbtk.api.LayerAPI;
import java.util.List;

/**
 * The OsbClient `Layer` client.
 */
public class Layer extends moe.tochi.osbtk.client.base.runtime.Layer implements AutoCloseable {
    /**
     * Creates a new `Layer` client bound to a live native runtime.
     */
    public Layer() {
        this(ClientSessions.runtime(null, 640.0, 480.0), 0);
    }

    /**
     * Creates a new `Layer` client using the given API client.
     */
    public Layer(ApiClient apiClient) {
        this(ClientSessions.runtime(apiClient, 640.0, 480.0), 0);
    }

    /**
     * Creates a new `Layer` client bound to a handle.
     */
    public Layer(ApiClient apiClient, int handle) {
        this(ClientSessions.runtime(apiClient, 640.0, 480.0), handle);
    }

    private Layer(ClientLease lease, int handle) {
        super(new LayerAPI(lease.apiClient()), handle);
        initializeClient(lease);
    }

    /**
     * Whether `value` is a `Layer` client.
     *
     * @param value the value to test
     * @return true when the value is a `Layer` client
     */
    public static boolean instanceOf(Object value) {
        return value instanceof Layer;
    }

    /**
     * Creates the public sprite client for a layer/sprite handle pair.
     *
     * @param layer the layer handle
     * @param sprite the sprite handle
     * @return the public sprite client
     */
    @Override
    protected Sprite createSpriteClient(int layer, int sprite) {
        return new Sprite(clientConfiguration, layer, sprite);
    }

    /**
     * Creates the public animation client for a layer/sprite handle pair.
     *
     * @param layer the layer handle
     * @param sprite the sprite handle
     * @return the public animation client
     */
    @Override
    protected Animation createAnimationClient(int layer, int sprite) {
        return new Animation(clientConfiguration, layer, sprite);
    }

    /**
     * Creates the public sample client for a layer/sample handle pair.
     *
     * @param layer the layer handle
     * @param sample the sample handle
     * @return the public sample client
     */
    @Override
    protected Sample createSampleClient(int layer, int sample) {
        return new Sample(clientConfiguration, layer, sample);
    }

    /**
     * Creates the public group client for a child group handle.
     *
     * @param handle the child group handle
     * @return the public group client
     */
    @Override
    protected Group createGroupClient(int handle) {
        return new Group(clientConfiguration, handle);
    }

}
