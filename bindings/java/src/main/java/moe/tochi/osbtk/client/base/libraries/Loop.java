package moe.tochi.osbtk.client.base.libraries;

import moe.tochi.osbtk.ApiClient;
import moe.tochi.osbtk.ApiException;
import moe.tochi.osbtk.ClientLease;
import moe.tochi.osbtk.api.LoopAPI;
import moe.tochi.osbtk.model.LoopDetectRequest;
import moe.tochi.osbtk.model.LoopDetectResult;
import moe.tochi.osbtk.model.LoopSampleInput;
import moe.tochi.osbtk.client.LoopDetectOptions;
import java.util.List;

/**
 * The abstract OsbClient `Loop` base client.
 */
public abstract class Loop implements AutoCloseable {
    private final LoopAPI api;

    /**
     * Creates a Loop base client.
     *
     * @param api the Loop API
     */
    protected Loop(LoopAPI api) {
        this.api = api;
    }

    private ClientLease clientLease;
    private boolean clientClosed;

    /**
     * The API client used to construct child clients.
     */
    protected ApiClient clientConfiguration;

    /**
     * Registers the bridge session owned by this client.
     *
     * @param lease the client lease
     */
    protected void initializeClient(ClientLease lease) {
        this.clientLease = lease;
        this.clientConfiguration = lease.apiClient();
    }

    /**
     * Whether this client has been closed.
     *
     * @return true when closed
     */
    public boolean isClosed() {
        return clientClosed;
    }

    /**
     * Releases the native bridge session owned by this client.
     */
    @Override
    public void close() {
        if (clientClosed) {
            return;
        }
        clientClosed = true;
        if (clientLease != null) {
            clientLease.close();
        }
    }

    /**
     * Detect a repeating loop period in a channel or sample sequence.
     *
     * @param maxPeriod Maximum candidate period.
     * @param minPeriod Minimum candidate period.
     * @param samples The sampled signal.
     * @param tolerance Maximum allowed mismatch.
     *
     * @return The detected loop period, if any
     */
    public moe.tochi.osbtk.model.LoopDetectResult detect(Double maxPeriod, Double minPeriod, List<LoopSampleInput> samples, Double tolerance) throws ApiException {
        return detect(LoopDetectOptions.builder().maxPeriod(maxPeriod).minPeriod(minPeriod).samples(samples).tolerance(tolerance).build());
    }

    /**
     * Detect a repeating loop period in a channel or sample sequence.
     *
     * @param options Detect a repeating loop period in a channel or sample sequence.
     *
     * @return The detected loop period, if any
     */
    public moe.tochi.osbtk.model.LoopDetectResult detect(LoopDetectOptions options) throws ApiException {
        return api.detect(new LoopDetectRequest()
            .maxPeriod(options.maxPeriod)
            .minPeriod(options.minPeriod)
            .samples(options.samples)
            .tolerance(options.tolerance));
    }
}
