package moe.tochi.osbtk.client.libraries;

import moe.tochi.osbtk.ApiClient;
import moe.tochi.osbtk.ApiException;
import moe.tochi.osbtk.ClientLease;
import moe.tochi.osbtk.ClientSessions;
import moe.tochi.osbtk.api.OrientationAPI;
import java.util.List;

/**
 * The abstract stateless OsbClient `Orientation` client. Its static methods resolve the generated API against the shared stateless native bridge; it cannot be initialized explicitly.
 */
public abstract class Orientation extends moe.tochi.osbtk.client.base.libraries.Orientation {
    /**
     * Returns the shared stateless native bridge configuration.
     *
     * @return the shared stateless API client
     */
    protected static ApiClient configuration() {
        return ClientSessions.statelessConfiguration();
    }

    /**
     * Returns the generated `Orientation` API client bound to the stateless native bridge.
     *
     * @return the generated API client
     */
    protected static OrientationAPI api() {
        return new OrientationAPI(configuration());
    }
}
