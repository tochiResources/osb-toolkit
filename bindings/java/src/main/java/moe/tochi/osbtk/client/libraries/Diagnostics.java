package moe.tochi.osbtk.client.libraries;

import moe.tochi.osbtk.ApiClient;
import moe.tochi.osbtk.ApiException;
import moe.tochi.osbtk.ClientLease;
import moe.tochi.osbtk.ClientSessions;
import moe.tochi.osbtk.api.DiagnosticsAPI;
import java.util.List;

/**
 * The OsbClient `Diagnostics` client.
 */
public class Diagnostics extends moe.tochi.osbtk.client.base.libraries.Diagnostics implements AutoCloseable {
    /**
     * Creates a new `Diagnostics` client.
     */
    public Diagnostics() {
        this(ClientSessions.stateless(null));
    }

    /**
     * Creates a new `Diagnostics` client using the given API client.
     */
    public Diagnostics(ApiClient apiClient) {
        this(ClientSessions.stateless(apiClient));
    }

    private Diagnostics(ClientLease lease) {
        super(new DiagnosticsAPI(lease.apiClient()));
        initializeClient(lease);
    }

    /**
     * Whether `value` is a `Diagnostics` client.
     *
     * @param value the value to test
     * @return true when the value is a `Diagnostics` client
     */
    public static boolean instanceOf(Object value) {
        return value instanceof Diagnostics;
    }

}
