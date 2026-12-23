package moe.tochi.osbtk.client.libraries;

import moe.tochi.osbtk.ApiClient;
import moe.tochi.osbtk.ApiException;
import moe.tochi.osbtk.ClientLease;
import moe.tochi.osbtk.ClientSessions;
import moe.tochi.osbtk.api.ImmersiveVideoEffectsAPI;
import java.util.List;

/**
 * The abstract stateless OsbClient `ImmersiveVideoEffects` client. Its static methods resolve the generated API against the shared stateless native bridge; it cannot be initialized explicitly.
 */
public abstract class ImmersiveVideoEffects extends moe.tochi.osbtk.client.base.libraries.ImmersiveVideoEffects {
    /**
     * Returns the shared stateless native bridge configuration.
     *
     * @return the shared stateless API client
     */
    protected static ApiClient configuration() {
        return ClientSessions.statelessConfiguration();
    }
}
