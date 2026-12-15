package moe.tochi.osbtk.client.libraries;

import moe.tochi.osbtk.ApiClient;
import moe.tochi.osbtk.ApiException;
import moe.tochi.osbtk.ClientLease;
import moe.tochi.osbtk.ClientSessions;
import moe.tochi.osbtk.api.TextAPI;
import java.util.List;

/**
 * The OsbClient `Text` client.
 */
public class Text extends moe.tochi.osbtk.client.base.libraries.Text implements AutoCloseable {
    /**
     * Creates a new `Text` client.
     */
    public Text() {
        this(ClientSessions.stateless(null));
    }

    /**
     * Creates a new `Text` client using the given API client.
     */
    public Text(ApiClient apiClient) {
        this(ClientSessions.stateless(apiClient));
    }

    private Text(ClientLease lease) {
        super(new TextAPI(lease.apiClient()));
        initializeClient(lease);
    }

    /**
     * Whether `value` is a `Text` client.
     *
     * @param value the value to test
     * @return true when the value is a `Text` client
     */
    public static boolean instanceOf(Object value) {
        return value instanceof Text;
    }

}
