package moe.tochi.osbtk.client.runtime;

import moe.tochi.osbtk.ApiClient;
import moe.tochi.osbtk.ApiException;
import moe.tochi.osbtk.ClientLease;
import moe.tochi.osbtk.ClientSessions;
import moe.tochi.osbtk.api.BeatmapAPI;
import java.util.List;

/**
 * The OsbClient `Beatmap` client.
 */
public class Beatmap extends moe.tochi.osbtk.client.base.runtime.Beatmap implements AutoCloseable {
    /**
     * Creates a new `Beatmap` client.
     */
    public Beatmap() {
        this(ClientSessions.stateless(null));
    }

    /**
     * Creates a new `Beatmap` client using the given API client.
     */
    public Beatmap(ApiClient apiClient) {
        this(ClientSessions.stateless(apiClient));
    }

    private Beatmap(ClientLease lease) {
        super(new BeatmapAPI(lease.apiClient()));
        initializeClient(lease);
    }

    /**
     * Whether `value` is a `Beatmap` client.
     *
     * @param value the value to test
     * @return true when the value is a `Beatmap` client
     */
    public static boolean instanceOf(Object value) {
        return value instanceof Beatmap;
    }

}
