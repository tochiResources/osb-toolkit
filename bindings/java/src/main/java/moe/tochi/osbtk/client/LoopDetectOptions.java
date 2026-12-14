package moe.tochi.osbtk.client;

import moe.tochi.osbtk.model.LoopSampleInput;
import java.util.List;

/**
 * A `Loop.detect` request.
 */
public final class LoopDetectOptions {
    /**
     * Maximum candidate period.
     */
    public final Double maxPeriod;
    /**
     * Minimum candidate period.
     */
    public final Double minPeriod;
    /**
     * The sampled signal.
     */
    public final List<LoopSampleInput> samples;
    /**
     * Maximum allowed mismatch.
     */
    public final Double tolerance;

    private LoopDetectOptions(Builder builder) {
        this.maxPeriod = builder.maxPeriod;
        this.minPeriod = builder.minPeriod;
        this.samples = builder.samples;
        this.tolerance = builder.tolerance;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static final class Builder {
        private Double maxPeriod;
        private Double minPeriod;
        private List<LoopSampleInput> samples;
        private Double tolerance;

        public Builder maxPeriod(Double value) {
            this.maxPeriod = value;
            return this;
        }

        public Builder minPeriod(Double value) {
            this.minPeriod = value;
            return this;
        }

        public Builder samples(List<LoopSampleInput> value) {
            this.samples = value;
            return this;
        }

        public Builder tolerance(Double value) {
            this.tolerance = value;
            return this;
        }

        public LoopDetectOptions build() {
            java.util.Objects.requireNonNull(maxPeriod, "maxPeriod");
            java.util.Objects.requireNonNull(minPeriod, "minPeriod");
            java.util.Objects.requireNonNull(samples, "samples");
            java.util.Objects.requireNonNull(tolerance, "tolerance");
            return new LoopDetectOptions(this);
        }
    }
}
