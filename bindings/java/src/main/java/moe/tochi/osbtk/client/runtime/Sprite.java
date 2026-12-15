package moe.tochi.osbtk.client.runtime;

import moe.tochi.osbtk.ApiClient;
import moe.tochi.osbtk.ApiException;
import moe.tochi.osbtk.ClientLease;
import moe.tochi.osbtk.ClientSessions;
import moe.tochi.osbtk.api.SpriteAPI;
import java.util.List;

/**
 * The OsbClient `Sprite` client.
 */
public class Sprite extends moe.tochi.osbtk.client.base.runtime.Sprite implements AutoCloseable {
    /**
     * Creates a new `Sprite` client bound to a live native runtime.
     */
    public Sprite() {
        this(ClientSessions.runtime(null, 640.0, 480.0), 0, 0);
    }

    /**
     * Creates a new `Sprite` client using the given API client.
     */
    public Sprite(ApiClient apiClient) {
        this(ClientSessions.runtime(apiClient, 640.0, 480.0), 0, 0);
    }

    /**
     * Creates a new `Sprite` client bound to a layer/sprite handle pair.
     */
    public Sprite(ApiClient apiClient, int layer, int sprite) {
        this(ClientSessions.runtime(apiClient, 640.0, 480.0), layer, sprite);
    }

    private Sprite(ClientLease lease, int layer, int sprite) {
        super(new SpriteAPI(lease.apiClient()), layer, sprite);
        initializeClient(lease);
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
