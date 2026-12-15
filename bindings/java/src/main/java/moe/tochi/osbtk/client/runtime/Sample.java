package moe.tochi.osbtk.client.runtime;

import moe.tochi.osbtk.ApiClient;
import moe.tochi.osbtk.ApiException;
import moe.tochi.osbtk.ClientLease;
import moe.tochi.osbtk.ClientSessions;
import moe.tochi.osbtk.api.SampleAPI;
import java.util.List;

/**
 * The OsbClient `Sample` client.
 */
public class Sample extends moe.tochi.osbtk.client.base.runtime.Sample implements AutoCloseable {
    /**
     * Creates a new `Sample` client bound to a live native runtime.
     */
    public Sample() {
        this(ClientSessions.runtime(null, 640.0, 480.0), 0, 0);
    }

    /**
     * Creates a new `Sample` client using the given API client.
     */
    public Sample(ApiClient apiClient) {
        this(ClientSessions.runtime(apiClient, 640.0, 480.0), 0, 0);
    }

    /**
     * Creates a new `Sample` client bound to a layer/sample handle pair.
     */
    public Sample(ApiClient apiClient, int layer, int sample) {
        this(ClientSessions.runtime(apiClient, 640.0, 480.0), layer, sample);
    }

    private Sample(ClientLease lease, int layer, int sample) {
        super(new SampleAPI(lease.apiClient()), layer, sample);
        initializeClient(lease);
    }

    /**
     * Whether `value` is a `Sample` client.
     *
     * @param value the value to test
     * @return true when the value is a `Sample` client
     */
    public static boolean instanceOf(Object value) {
        return value instanceof Sample;
    }

    /**
     * Creates the public sample client for a layer/sample handle pair.
     *
     * @param layer the layer handle
     * @param sample the sample handle
     * @return the public sample client
     */
    @Override
    protected Sample createSampleClient(int layer, int sample) {
        return new Sample(clientConfiguration, layer, sample);
    }

}
