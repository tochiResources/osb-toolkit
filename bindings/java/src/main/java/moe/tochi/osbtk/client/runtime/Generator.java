package moe.tochi.osbtk.client.runtime;

import moe.tochi.osbtk.ApiClient;
import moe.tochi.osbtk.ApiException;
import moe.tochi.osbtk.ClientLease;
import moe.tochi.osbtk.ClientSessions;
import moe.tochi.osbtk.api.GeneratorAPI;
import java.util.List;

/**
 * The OsbClient `Generator` client.
 */
public class Generator extends moe.tochi.osbtk.client.base.runtime.Generator implements AutoCloseable {
    /**
     * Creates a new `Generator` client bound to a live native runtime.
     */
    public Generator() {
        this(ClientSessions.runtime(null, 640.0, 480.0));
    }

    /**
     * Creates a new `Generator` client with the given storyboard resolution.
     */
    public Generator(double width, double height) {
        this(ClientSessions.runtime(null, width, height));
    }

    /**
     * Creates a new `Generator` client using the given API client.
     */
    public Generator(ApiClient apiClient) {
        this(ClientSessions.runtime(apiClient, 640.0, 480.0));
    }

    private Generator(ClientLease lease) {
        super(new GeneratorAPI(lease.apiClient()));
        initializeClient(lease);
    }

    /**
     * Whether `value` is a `Generator` client.
     *
     * @param value the value to test
     * @return true when the value is a `Generator` client
     */
    public static boolean instanceOf(Object value) {
        return value instanceof Generator;
    }

    /**
     * Creates the public layer client for a layer handle.
     *
     * @param handle the layer handle
     * @return the public layer client
     */
    @Override
    protected Layer createLayerClient(int handle) {
        return new Layer(clientConfiguration, handle);
    }

    /**
     * Creates the public group client for a layer handle.
     *
     * @param handle the group handle
     * @return the public group client
     */
    @Override
    protected Group createGroupClient(int handle) {
        return new Group(clientConfiguration, handle);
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
     * Creates a Sprite client bound to a layer/sprite handle pair on this runtime.
     *
     * @param layer the layer handle
     * @param sprite the sprite handle
     * @return the public sprite client
     */
    public Sprite sprite(int layer, int sprite) {
        return new Sprite(clientConfiguration, layer, sprite);
    }

}
