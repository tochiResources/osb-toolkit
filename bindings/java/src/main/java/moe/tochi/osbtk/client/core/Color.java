package moe.tochi.osbtk.client.core;

import moe.tochi.osbtk.ApiClient;
import moe.tochi.osbtk.ApiException;
import moe.tochi.osbtk.ClientLease;
import moe.tochi.osbtk.ClientSessions;
import moe.tochi.osbtk.api.ColorAPI;
import java.util.List;

/**
 * The abstract stateless OsbClient `Color` client. Its static methods resolve the generated API against the shared stateless native bridge; it cannot be initialized explicitly.
 */
public abstract class Color extends moe.tochi.osbtk.client.base.core.Color {
    /**
     * Returns the shared stateless native bridge configuration.
     *
     * @return the shared stateless API client
     */
    protected static ApiClient configuration() {
        return ClientSessions.statelessConfiguration();
    }

    /**
     * Returns the generated `Color` API client bound to the stateless native bridge.
     *
     * @return the generated API client
     */
    protected static ColorAPI api() {
        return new ColorAPI(configuration());
    }
}
