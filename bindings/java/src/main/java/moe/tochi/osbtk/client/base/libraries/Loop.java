package moe.tochi.osbtk.client.base.libraries;

import moe.tochi.osbtk.ApiClient;
import moe.tochi.osbtk.ApiException;
import moe.tochi.osbtk.ClientLease;
import moe.tochi.osbtk.ClientSessions;
import moe.tochi.osbtk.api.LoopAPI;
import moe.tochi.osbtk.model.LoopDetectRequest;
import moe.tochi.osbtk.model.LoopDetectResult;
import moe.tochi.osbtk.model.LoopSampleInput;
import moe.tochi.osbtk.client.LoopDetectOptions;
import java.util.List;

/**
 * The stateless OsbClient `Loop` base client.
 */
public class Loop {
    /**
     * Returns the stateless native bridge configuration resolved by the superset.
     *
     * @return the stateless API client
     */
    protected static ApiClient configuration() {
        return ClientSessions.statelessConfiguration();
    }

    /**
     * Returns the generated `Loop` API client bound to the stateless native bridge.
     *
     * @return the generated API client
     */
    protected static LoopAPI api() {
        return new LoopAPI(configuration());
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
    public static moe.tochi.osbtk.model.LoopDetectResult detect(Double maxPeriod, Double minPeriod, List<LoopSampleInput> samples, Double tolerance) throws ApiException {
        return detect(LoopDetectOptions.builder().maxPeriod(maxPeriod).minPeriod(minPeriod).samples(samples).tolerance(tolerance).build());
    }

    /**
     * Detect a repeating loop period in a channel or sample sequence.
     *
     * @param options Detect a repeating loop period in a channel or sample sequence.
     *
     * @return The detected loop period, if any
     */
    public static moe.tochi.osbtk.model.LoopDetectResult detect(LoopDetectOptions options) throws ApiException {
        return api().detect(new LoopDetectRequest()
            .maxPeriod(options.maxPeriod)
            .minPeriod(options.minPeriod)
            .samples(options.samples)
            .tolerance(options.tolerance));
    }
}
