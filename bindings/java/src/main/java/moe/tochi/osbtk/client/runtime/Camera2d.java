package moe.tochi.osbtk.client.runtime;

import moe.tochi.osbtk.ApiClient;
import moe.tochi.osbtk.ApiException;
import moe.tochi.osbtk.ClientLease;
import moe.tochi.osbtk.ClientSessions;
import moe.tochi.osbtk.api.Camera2dAPI;
import java.util.List;

/**
 * The abstract stateless OsbClient `Camera2d` client. Its static methods resolve the generated API against the shared stateless native bridge; it cannot be initialized explicitly.
 */
public abstract class Camera2d extends moe.tochi.osbtk.client.base.runtime.Camera2d {
    /**
     * Returns the shared stateless native bridge configuration.
     *
     * @return the shared stateless API client
     */
    protected static ApiClient configuration() {
        return ClientSessions.statelessConfiguration();
    }

    /**
     * Returns the generated `Camera2d` API client bound to the stateless native bridge.
     *
     * @return the generated API client
     */
    protected static Camera2dAPI api() {
        return new Camera2dAPI(configuration());
    }
}
