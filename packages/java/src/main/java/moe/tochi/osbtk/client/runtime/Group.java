package moe.tochi.osbtk.client.runtime;

import moe.tochi.osbtk.ApiClient;
import moe.tochi.osbtk.ApiException;
import moe.tochi.osbtk.ClientLease;
import moe.tochi.osbtk.ClientSessions;
import moe.tochi.osbtk.api.GroupAPI;
import java.util.List;

/**
 * The abstract OsbClient `Group` client. Obtain an instance from the `Generator` or another runtime factory; it cannot be initialized explicitly.
 */
public abstract class Group extends moe.tochi.osbtk.client.base.runtime.Group implements AutoCloseable {
    Group(ApiClient configuration, GroupAPI api, ClientLease lease, int handle) {
        super(configuration, api, handle);
        initializeClient(lease);
    }

    /**
     * Creates a Group client on a live runtime session.
     *
     * @param apiClient the API client
     * @param handle the layer or group handle
     * @return the Group client
     */
    public static Group createClient(ApiClient apiClient, int handle) {
        return new GroupImpl(ClientSessions.runtime(apiClient, 640.0, 480.0), handle);
    }

    /**
     * Whether `value` is a `Group` client.
     *
     * @param value the value to test
     * @return true when the value is a `Group` client
     */
    public static boolean instanceOf(Object value) {
        return value instanceof moe.tochi.osbtk.client.base.runtime.Group;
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
        return Sprite.createClient(clientConfiguration, layer, sprite);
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
        return Animation.createClient(clientConfiguration, layer, sprite);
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
        return Sample.createClient(clientConfiguration, layer, sample);
    }

    /**
     * Creates the public group client for a child group handle.
     *
     * @param handle the child group handle
     * @return the public group client
     */
    @Override
    protected Group createGroupClient(int handle) {
        return Group.createClient(clientConfiguration, handle);
    }

}

class GroupImpl extends Group {
    GroupImpl(ClientLease lease, int handle) {
        super(lease.apiClient(), new GroupAPI(lease.apiClient()), lease, handle);
    }
}
