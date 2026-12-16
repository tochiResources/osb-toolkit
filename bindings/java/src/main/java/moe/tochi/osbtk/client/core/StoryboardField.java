package moe.tochi.osbtk.client.core;

import moe.tochi.osbtk.ApiClient;
import moe.tochi.osbtk.ApiException;
import moe.tochi.osbtk.ClientLease;
import moe.tochi.osbtk.ClientSessions;
import moe.tochi.osbtk.api.StoryboardFieldAPI;
import java.util.List;

/**
 * The abstract stateless OsbClient `StoryboardField` client. Its static methods resolve the generated API against the shared stateless native bridge; it cannot be initialized explicitly.
 */
public abstract class StoryboardField extends moe.tochi.osbtk.client.base.core.StoryboardField {
    /**
     * Returns the shared stateless native bridge configuration.
     *
     * @return the shared stateless API client
     */
    protected static ApiClient configuration() {
        return ClientSessions.statelessConfiguration();
    }

    /**
     * Returns the generated `StoryboardField` API client bound to the stateless native bridge.
     *
     * @return the generated API client
     */
    protected static StoryboardFieldAPI api() {
        return new StoryboardFieldAPI(configuration());
    }
}
