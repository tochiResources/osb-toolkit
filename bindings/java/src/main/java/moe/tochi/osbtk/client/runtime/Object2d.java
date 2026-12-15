package moe.tochi.osbtk.client.runtime;

import moe.tochi.osbtk.ApiClient;
import moe.tochi.osbtk.ApiException;
import moe.tochi.osbtk.ClientLease;
import moe.tochi.osbtk.ClientSessions;
import moe.tochi.osbtk.api.Object2dAPI;
import java.util.List;

/**
 * The abstract stateless OsbClient `Object2d` client. Its static methods resolve the generated API against the shared stateless native bridge; it cannot be initialized explicitly.
 */
public abstract class Object2d extends moe.tochi.osbtk.client.base.runtime.Object2d {
    /**
     * Returns the shared stateless native bridge configuration.
     *
     * @return the shared stateless API client
     */
    protected static ApiClient configuration() {
        return ClientSessions.statelessConfiguration();
    }

    /**
     * Returns the generated `Object2d` API client bound to the stateless native bridge.
     *
     * @return the generated API client
     */
    protected static Object2dAPI api() {
        return new Object2dAPI(configuration());
    }
}
