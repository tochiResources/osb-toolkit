package moe.tochi.osbtk.client.libraries;

import moe.tochi.osbtk.ApiClient;
import moe.tochi.osbtk.ApiException;
import moe.tochi.osbtk.ClientLease;
import moe.tochi.osbtk.ClientSessions;
import moe.tochi.osbtk.api.OptimizeAPI;
import java.util.List;

/**
 * The abstract stateless OsbClient `Optimize` client. Its static methods resolve the generated API against the shared stateless native bridge; it cannot be initialized explicitly.
 */
public abstract class Optimize extends moe.tochi.osbtk.client.base.libraries.Optimize {
    /**
     * Returns the shared stateless native bridge configuration.
     *
     * @return the shared stateless API client
     */
    protected static ApiClient configuration() {
        return ClientSessions.statelessConfiguration();
    }

    /**
     * Returns the generated `Optimize` API client bound to the stateless native bridge.
     *
     * @return the generated API client
     */
    protected static OptimizeAPI api() {
        return new OptimizeAPI(configuration());
    }
}
