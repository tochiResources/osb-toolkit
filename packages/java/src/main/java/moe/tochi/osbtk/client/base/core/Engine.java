package moe.tochi.osbtk.client.base.core;

import moe.tochi.osbtk.ApiClient;
import moe.tochi.osbtk.ApiException;
import moe.tochi.osbtk.ClientLease;
import moe.tochi.osbtk.ClientSessions;
import moe.tochi.osbtk.api.EngineAPI;


import java.util.List;
import java.util.Map;

/**
 * The abstract stateless OsbClient `Engine` base client.
 */
public abstract class Engine {
    /**
     * Returns the stateless native bridge configuration resolved by the superset.
     *
     * @return the stateless API client
     */
    protected static ApiClient configuration() {
        return ClientSessions.statelessConfiguration();
    }

    /**
     * Return the native osbTK engine version string.
     *
     * @return The runtime version
     */
    public static String version() throws ApiException {
        return new EngineAPI(configuration()).version().getVersion();
    }
}
