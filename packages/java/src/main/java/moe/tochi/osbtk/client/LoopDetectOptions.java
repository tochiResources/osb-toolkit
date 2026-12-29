package moe.tochi.osbtk.client;

import moe.tochi.osbtk.model.LoopSample;
import java.util.List;
import java.util.Map;

/**
 * Detect a repeating loop period in a channel or sample sequence.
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
    public final List<LoopSample> samples;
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

    /**
     * Creates options for `LoopDetectOptions` with positional values.
     */
    public LoopDetectOptions(List<LoopSample> samples, Double minPeriod, Double maxPeriod, Double tolerance) {
        java.util.Objects.requireNonNull(samples, "samples");
        java.util.Objects.requireNonNull(minPeriod, "minPeriod");
        java.util.Objects.requireNonNull(maxPeriod, "maxPeriod");
        java.util.Objects.requireNonNull(tolerance, "tolerance");
        this.maxPeriod = maxPeriod;
        this.minPeriod = minPeriod;
        this.samples = samples;
        this.tolerance = tolerance;
    }

    /**
     * Creates a new builder for these options.
     *
     * @return a new builder
     */
    public static Builder builder() {
        return new Builder();
    }

    /**
     * Builder for {@link LoopDetectOptions}.
     */
    public static final class Builder {
        private Double maxPeriod;
        private Double minPeriod;
        private List<LoopSample> samples;
        private Double tolerance;

        /**
         * Maximum candidate period.
         */
        public Builder maxPeriod(Double value) {
            this.maxPeriod = value;
            return this;
        }

        /**
         * Minimum candidate period.
         */
        public Builder minPeriod(Double value) {
            this.minPeriod = value;
            return this;
        }

        /**
         * The sampled signal.
         */
        public Builder samples(List<LoopSample> value) {
            this.samples = value;
            return this;
        }

        /**
         * Maximum allowed mismatch.
         */
        public Builder tolerance(Double value) {
            this.tolerance = value;
            return this;
        }

        /**
         * Builds the options.
         *
         * @return the built options
         */
        public LoopDetectOptions build() {
            java.util.Objects.requireNonNull(maxPeriod, "maxPeriod");
            java.util.Objects.requireNonNull(minPeriod, "minPeriod");
            java.util.Objects.requireNonNull(samples, "samples");
            java.util.Objects.requireNonNull(tolerance, "tolerance");
            return new LoopDetectOptions(this);
        }
    }
}
