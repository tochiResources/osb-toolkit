package moe.tochi.osbtk.client.core;

import moe.tochi.osbtk.ApiClient;
import moe.tochi.osbtk.ApiException;
import moe.tochi.osbtk.ClientLease;
import moe.tochi.osbtk.ClientSessions;
import moe.tochi.osbtk.api.ParsingAPI;
import java.util.List;

/**
 * The OsbClient `Parsing` client.
 */
public class Parsing extends moe.tochi.osbtk.client.base.core.Parsing implements AutoCloseable {
    /**
     * Creates a new `Parsing` client.
     */
    public Parsing() {
        this(ClientSessions.stateless(null));
    }

    /**
     * Creates a new `Parsing` client using the given API client.
     */
    public Parsing(ApiClient apiClient) {
        this(ClientSessions.stateless(apiClient));
    }

    private Parsing(ClientLease lease) {
        super(new ParsingAPI(lease.apiClient()));
        initializeClient(lease);
    }

    /**
     * Whether `value` is a `Parsing` client.
     *
     * @param value the value to test
     * @return true when the value is a `Parsing` client
     */
    public static boolean instanceOf(Object value) {
        return value instanceof Parsing;
    }

}
