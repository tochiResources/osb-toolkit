package moe.tochi.osbtk.client.runtime;

import moe.tochi.osbtk.ApiClient;
import moe.tochi.osbtk.ApiException;
import moe.tochi.osbtk.ClientLease;
import moe.tochi.osbtk.ClientSessions;
import moe.tochi.osbtk.api.SpriteAPI;
import moe.tochi.osbtk.api.AnimationAPI;
import java.util.List;

/**
 * The abstract OsbClient `Animation` client. Obtain an instance from the `Generator` or another runtime factory; it cannot be initialized explicitly.
 */
public abstract class Animation extends moe.tochi.osbtk.client.base.runtime.Animation implements AutoCloseable {
    Animation(ApiClient configuration, AnimationAPI api, SpriteAPI sprites, ClientLease lease, int layer, int sprite) {
        super(configuration, api, sprites, layer, sprite);
        initializeClient(lease);
    }

    /**
     * Creates a Animation client on a live runtime session.
     *
     * @param apiClient the API client
     * @param layer the layer handle
     * @param sprite the sprite handle
     * @return the Animation client
     */
    public static Animation createClient(ApiClient apiClient, int layer, int sprite) {
        return new AnimationImpl(ClientSessions.runtime(apiClient, 640.0, 480.0), layer, sprite);
    }

    /**
     * Whether `value` is a `Animation` client.
     *
     * @param value the value to test
     * @return true when the value is a `Animation` client
     */
    public static boolean instanceOf(Object value) {
        return value instanceof moe.tochi.osbtk.client.base.runtime.Animation;
    }

}

class AnimationImpl extends Animation {
    AnimationImpl(ClientLease lease, int layer, int sprite) {
        super(lease.apiClient(), new AnimationAPI(lease.apiClient()), new SpriteAPI(lease.apiClient()), lease, layer, sprite);
    }
}
