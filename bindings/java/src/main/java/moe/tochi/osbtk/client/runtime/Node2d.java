package moe.tochi.osbtk.client.runtime;

import moe.tochi.osbtk.ApiClient;
import moe.tochi.osbtk.ApiException;
import moe.tochi.osbtk.ClientLease;
import moe.tochi.osbtk.ClientSessions;
import moe.tochi.osbtk.api.Node2dAPI;
import java.util.List;

/**
 * The abstract stateless OsbClient `Node2d` client. Its static methods resolve the generated API against the shared stateless native bridge; it cannot be initialized explicitly.
 */
public abstract class Node2d extends moe.tochi.osbtk.client.base.runtime.Node2d {
    /**
     * Returns the shared stateless native bridge configuration.
     *
     * @return the shared stateless API client
     */
    protected static ApiClient configuration() {
        return ClientSessions.statelessConfiguration();
    }

    /**
     * Returns the generated `Node2d` API client bound to the stateless native bridge.
     *
     * @return the generated API client
     */
    protected static Node2dAPI api() {
        return new Node2dAPI(configuration());
    }
}
