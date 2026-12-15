package moe.tochi.osbtk.client.libraries;

import moe.tochi.osbtk.ApiClient;
import moe.tochi.osbtk.ApiException;
import moe.tochi.osbtk.ClientLease;
import moe.tochi.osbtk.ClientSessions;
import moe.tochi.osbtk.api.SubdivisionAPI;
import java.util.List;

/**
 * The abstract stateless OsbClient `Subdivision` client. Its static methods resolve the generated API against the shared stateless native bridge; it cannot be initialized explicitly.
 */
public abstract class Subdivision extends moe.tochi.osbtk.client.base.libraries.Subdivision {
    /**
     * Returns the shared stateless native bridge configuration.
     *
     * @return the shared stateless API client
     */
    protected static ApiClient configuration() {
        return ClientSessions.statelessConfiguration();
    }

    /**
     * Returns the generated `Subdivision` API client bound to the stateless native bridge.
     *
     * @return the generated API client
     */
    protected static SubdivisionAPI api() {
        return new SubdivisionAPI(configuration());
    }
}
