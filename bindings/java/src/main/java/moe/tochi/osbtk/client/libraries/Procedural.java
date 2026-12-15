package moe.tochi.osbtk.client.libraries;

import moe.tochi.osbtk.ApiClient;
import moe.tochi.osbtk.ApiException;
import moe.tochi.osbtk.ClientLease;
import moe.tochi.osbtk.ClientSessions;
import moe.tochi.osbtk.api.ProceduralAPI;
import java.util.List;

/**
 * The OsbClient `Procedural` client.
 */
public class Procedural extends moe.tochi.osbtk.client.base.libraries.Procedural implements AutoCloseable {
    /**
     * Creates a new `Procedural` client.
     */
    public Procedural() {
        this(ClientSessions.stateless(null));
    }

    /**
     * Creates a new `Procedural` client using the given API client.
     */
    public Procedural(ApiClient apiClient) {
        this(ClientSessions.stateless(apiClient));
    }

    private Procedural(ClientLease lease) {
        super(new ProceduralAPI(lease.apiClient()));
        initializeClient(lease);
    }

    /**
     * Whether `value` is a `Procedural` client.
     *
     * @param value the value to test
     * @return true when the value is a `Procedural` client
     */
    public static boolean instanceOf(Object value) {
        return value instanceof Procedural;
    }

}
