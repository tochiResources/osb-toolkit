package moe.tochi.osbtk.client.runtime;

import moe.tochi.osbtk.ApiClient;
import moe.tochi.osbtk.ApiException;
import moe.tochi.osbtk.ClientLease;
import moe.tochi.osbtk.ClientSessions;
import moe.tochi.osbtk.api.Object3dAPI;
import java.util.List;

/**
 * The abstract stateless OsbClient `Object3d` client. Its static methods resolve the generated API against the shared stateless native bridge; it cannot be initialized explicitly.
 */
public abstract class Object3d extends moe.tochi.osbtk.client.base.runtime.Object3d {
    /**
     * Returns the shared stateless native bridge configuration.
     *
     * @return the shared stateless API client
     */
    protected static ApiClient configuration() {
        return ClientSessions.statelessConfiguration();
    }

    /**
     * Returns the generated `Object3d` API client bound to the stateless native bridge.
     *
     * @return the generated API client
     */
    protected static Object3dAPI api() {
        return new Object3dAPI(configuration());
    }
}
