package moe.tochi.osbtk.client.core;

import moe.tochi.osbtk.ApiClient;
import moe.tochi.osbtk.ApiException;
import moe.tochi.osbtk.ClientLease;
import moe.tochi.osbtk.ClientSessions;
import moe.tochi.osbtk.api.CurveAPI;
import java.util.List;

/**
 * The OsbClient `Curve` client.
 */
public class Curve extends moe.tochi.osbtk.client.base.core.Curve implements AutoCloseable {
    /**
     * Creates a new `Curve` client.
     */
    public Curve() {
        this(ClientSessions.stateless(null));
    }

    /**
     * Creates a new `Curve` client using the given API client.
     */
    public Curve(ApiClient apiClient) {
        this(ClientSessions.stateless(apiClient));
    }

    private Curve(ClientLease lease) {
        super(new CurveAPI(lease.apiClient()));
        initializeClient(lease);
    }

    /**
     * Whether `value` is a `Curve` client.
     *
     * @param value the value to test
     * @return true when the value is a `Curve` client
     */
    public static boolean instanceOf(Object value) {
        return value instanceof Curve;
    }

}
