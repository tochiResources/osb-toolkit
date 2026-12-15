package moe.tochi.osbtk.client.libraries;

import moe.tochi.osbtk.ApiException;
import moe.tochi.osbtk.api.LoopAPI;
import moe.tochi.osbtk.model.LoopDetectRequest;
import moe.tochi.osbtk.model.LoopDetectResult;
import moe.tochi.osbtk.model.LoopSampleInput;
import moe.tochi.osbtk.client.LoopDetectOptions;
import java.util.List;

/**
 * The OsbClient `Loop` client.
 */
public final class Loop {
    private final LoopAPI api;

    /**
     * Creates a Loop OsbClient.
     *
     * @param api the Loop API
     */
    public Loop(LoopAPI api) {
        this.api = api;
    }

    /**
     * Whether `value` is a `Loop` client.
     *
     * @param value the value to test
     * @return true when the value is a `Loop` client
     */
    public static boolean instanceOf(Object value) {
        return value instanceof Loop;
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
