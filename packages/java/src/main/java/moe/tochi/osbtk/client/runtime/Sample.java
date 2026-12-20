package moe.tochi.osbtk.client.runtime;

import moe.tochi.osbtk.ApiClient;
import moe.tochi.osbtk.ApiException;
import moe.tochi.osbtk.ClientLease;
import moe.tochi.osbtk.ClientSessions;
import moe.tochi.osbtk.api.SampleAPI;
import java.util.List;

/**
 * The abstract OsbClient `Sample` client. Obtain an instance from the `Generator` or another runtime factory; it cannot be initialized explicitly.
 */
public abstract class Sample extends moe.tochi.osbtk.client.base.runtime.Sample implements AutoCloseable {
    Sample(ApiClient configuration, SampleAPI api, ClientLease lease, int layer, int sample) {
        super(configuration, api, layer, sample);
        initializeClient(lease);
    }

    /**
     * Creates a Sample client on a live runtime session.
     *
     * @param apiClient the API client
     * @param layer the layer handle
     * @param sample the sample handle
     * @return the Sample client
     */
    public static Sample createClient(ApiClient apiClient, int layer, int sample) {
        return new SampleImpl(ClientSessions.runtime(apiClient, 640.0, 480.0), layer, sample);
    }

    /**
     * Whether `value` is a `Sample` client.
     *
     * @param value the value to test
     * @return true when the value is a `Sample` client
     */
    public static boolean instanceOf(Object value) {
        return value instanceof moe.tochi.osbtk.client.base.runtime.Sample;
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
        return Sample.createClient(clientConfiguration, layer, sample);
    }

}

class SampleImpl extends Sample {
    SampleImpl(ClientLease lease, int layer, int sample) {
        super(lease.apiClient(), new SampleAPI(lease.apiClient()), lease, layer, sample);
    }
}
