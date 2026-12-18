package moe.tochi.osbtk.client.runtime;

import moe.tochi.osbtk.ApiClient;
import moe.tochi.osbtk.ApiException;
import moe.tochi.osbtk.ClientLease;
import moe.tochi.osbtk.ClientSessions;
import moe.tochi.osbtk.api.SpriteAPI;
import java.util.List;

/**
 * The abstract OsbClient `Sprite` client. Obtain an instance from the `Generator` or another runtime factory; it cannot be initialized explicitly.
 */
public abstract class Sprite extends moe.tochi.osbtk.client.base.runtime.Sprite implements AutoCloseable {
    Sprite(ApiClient configuration, SpriteAPI api, ClientLease lease, int layer, int sprite) {
        super(configuration, api, layer, sprite);
        initializeClient(lease);
    }

    /**
     * Creates a Sprite client on a live runtime session.
     *
     * @param apiClient the API client
     * @param layer the layer handle
     * @param sprite the sprite handle
     * @return the Sprite client
     */
    public static Sprite createClient(ApiClient apiClient, int layer, int sprite) {
        return new SpriteImpl(ClientSessions.runtime(apiClient, 640.0, 480.0), layer, sprite);
    }

    /**
     * Whether `value` is a `Sprite` client.
     *
     * @param value the value to test
     * @return true when the value is a `Sprite` client
     */
    public static boolean instanceOf(Object value) {
        return value instanceof moe.tochi.osbtk.client.base.runtime.Sprite;
    }

}

class SpriteImpl extends Sprite {
    SpriteImpl(ClientLease lease, int layer, int sprite) {
        super(lease.apiClient(), new SpriteAPI(lease.apiClient()), lease, layer, sprite);
    }
}
