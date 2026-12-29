package moe.tochi.osbtk.client;

import java.util.List;
import java.util.Map;

/**
 * Request to create the `High-Low Pass` Audio effect.
 */
public final class CreateHighLowPassOptions {
    /**
     * Cutoff Frequency [range 20..20000].
     */
    public final Double cutoffFrequency;
    /**
     * Dry Out [range 0..100].
     */
    public final Double dryOut;
    /**
     * Filter Options (0: High Pass, 1: Low Pass).
     */
    public final Long filterOptions;
    /**
     * Wet Out [range 0..100].
     */
    public final Double wetOut;

    private CreateHighLowPassOptions(Builder builder) {
        this.cutoffFrequency = builder.cutoffFrequency;
        this.dryOut = builder.dryOut;
        this.filterOptions = builder.filterOptions;
        this.wetOut = builder.wetOut;
    }

    /**
     * Creates options for `CreateHighLowPassOptions` with positional values.
     */
    public CreateHighLowPassOptions() {
        this.cutoffFrequency = null;
        this.dryOut = null;
        this.filterOptions = null;
        this.wetOut = null;
    }

    /**
     * Creates options for `CreateHighLowPassOptions` with positional values.
     */
    public CreateHighLowPassOptions(Long filterOptions) {
        this.cutoffFrequency = null;
        this.dryOut = null;
        this.filterOptions = filterOptions;
        this.wetOut = null;
    }

    /**
     * Creates options for `CreateHighLowPassOptions` with positional values.
     */
    public CreateHighLowPassOptions(Long filterOptions, Double cutoffFrequency) {
        this.cutoffFrequency = cutoffFrequency;
        this.dryOut = null;
        this.filterOptions = filterOptions;
        this.wetOut = null;
    }

    /**
     * Creates options for `CreateHighLowPassOptions` with positional values.
     */
    public CreateHighLowPassOptions(Long filterOptions, Double cutoffFrequency, Double dryOut) {
        this.cutoffFrequency = cutoffFrequency;
        this.dryOut = dryOut;
        this.filterOptions = filterOptions;
        this.wetOut = null;
    }

    /**
     * Creates options for `CreateHighLowPassOptions` with positional values.
     */
    public CreateHighLowPassOptions(Long filterOptions, Double cutoffFrequency, Double dryOut, Double wetOut) {
        this.cutoffFrequency = cutoffFrequency;
        this.dryOut = dryOut;
        this.filterOptions = filterOptions;
        this.wetOut = wetOut;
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
     * Builder for {@link CreateHighLowPassOptions}.
     */
    public static final class Builder {
        private Double cutoffFrequency;
        private Double dryOut;
        private Long filterOptions;
        private Double wetOut;

        /**
         * Cutoff Frequency [range 20..20000].
         */
        public Builder cutoffFrequency(Double value) {
            this.cutoffFrequency = value;
            return this;
        }

        /**
         * Dry Out [range 0..100].
         */
        public Builder dryOut(Double value) {
            this.dryOut = value;
            return this;
        }

        /**
         * Filter Options (0: High Pass, 1: Low Pass).
         */
        public Builder filterOptions(Long value) {
            this.filterOptions = value;
            return this;
        }

        /**
         * Wet Out [range 0..100].
         */
        public Builder wetOut(Double value) {
            this.wetOut = value;
            return this;
        }

        /**
         * Builds the options.
         *
         * @return the built options
         */
        public CreateHighLowPassOptions build() {
            return new CreateHighLowPassOptions(this);
        }
    }
}
