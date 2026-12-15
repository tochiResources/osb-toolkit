package moe.tochi.osbtk.client.core;

import moe.tochi.osbtk.ApiClient;
import moe.tochi.osbtk.ApiException;
import moe.tochi.osbtk.ClientLease;
import moe.tochi.osbtk.ClientSessions;
import moe.tochi.osbtk.api.CommandAPI;
import java.util.List;

/**
 * The OsbClient `Command` client.
 */
public class Command extends moe.tochi.osbtk.client.base.core.Command implements AutoCloseable {
    /**
     * Creates a new `Command` client.
     */
    public Command() {
        this(ClientSessions.stateless(null));
    }

    /**
     * Creates a new `Command` client using the given API client.
     */
    public Command(ApiClient apiClient) {
        this(ClientSessions.stateless(apiClient));
    }

    private Command(ClientLease lease) {
        super(new CommandAPI(lease.apiClient()));
        initializeClient(lease);
    }

    /**
     * Whether `value` is a `Command` client.
     *
     * @param value the value to test
     * @return true when the value is a `Command` client
     */
    public static boolean instanceOf(Object value) {
        return value instanceof Command;
    }

}
