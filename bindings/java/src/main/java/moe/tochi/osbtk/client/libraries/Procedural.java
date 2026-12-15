package moe.tochi.osbtk.client.libraries;

import moe.tochi.osbtk.ApiClient;
import moe.tochi.osbtk.ApiException;
import moe.tochi.osbtk.ClientLease;
import moe.tochi.osbtk.ClientSessions;
import moe.tochi.osbtk.api.ProceduralAPI;
import java.util.List;

/**
 * The abstract stateless OsbClient `Procedural` client. Its static methods resolve the generated API against the shared stateless native bridge; it cannot be initialized explicitly.
 */
public abstract class Procedural extends moe.tochi.osbtk.client.base.libraries.Procedural {
    /**
     * Returns the shared stateless native bridge configuration.
     *
     * @return the shared stateless API client
     */
    protected static ApiClient configuration() {
        return ClientSessions.statelessConfiguration();
    }

    /**
     * Returns the generated `Procedural` API client bound to the stateless native bridge.
     *
     * @return the generated API client
     */
    protected static ProceduralAPI api() {
        return new ProceduralAPI(configuration());
    }
}
