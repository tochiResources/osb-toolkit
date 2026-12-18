package moe.tochi.osbtk.client;

import java.util.List;
import java.util.Map;

/**
 * Set a sample's static configuration: export flag and in/out points (a
 * sample playing outside them is dropped from output).
 */
public final class SampleConfigureOptions {
    /**
     * Whether the sample is excluded from output.
     */
    public final Boolean exclude;
    /**
     * The in point (ms); a negative value clears it.
     */
    public final Double inPoint;
    /**
     * The out point (ms); a negative value clears it.
     */
    public final Double outPoint;

    private SampleConfigureOptions(Builder builder) {
        this.exclude = builder.exclude;
        this.inPoint = builder.inPoint;
        this.outPoint = builder.outPoint;
    }

    /**
     * Creates options for `SampleConfigureOptions` with positional values.
     */
    public SampleConfigureOptions() {
        this.exclude = null;
        this.inPoint = null;
        this.outPoint = null;
    }

    /**
     * Creates options for `SampleConfigureOptions` with positional values.
     */
    public SampleConfigureOptions(Double inPoint) {
        this.exclude = null;
        this.inPoint = inPoint;
        this.outPoint = null;
    }

    /**
     * Creates options for `SampleConfigureOptions` with positional values.
     */
    public SampleConfigureOptions(Double inPoint, Double outPoint) {
        this.exclude = null;
        this.inPoint = inPoint;
        this.outPoint = outPoint;
    }

    /**
     * Creates options for `SampleConfigureOptions` with positional values.
     */
    public SampleConfigureOptions(Double inPoint, Double outPoint, Boolean exclude) {
        this.exclude = exclude;
        this.inPoint = inPoint;
        this.outPoint = outPoint;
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
     * Builder for {@link SampleConfigureOptions}.
     */
    public static final class Builder {
        private Boolean exclude;
        private Double inPoint;
        private Double outPoint;

        /**
         * Whether the sample is excluded from output.
         */
        public Builder exclude(Boolean value) {
            this.exclude = value;
            return this;
        }

        /**
         * The in point (ms); a negative value clears it.
         */
        public Builder inPoint(Double value) {
            this.inPoint = value;
            return this;
        }

        /**
         * The out point (ms); a negative value clears it.
         */
        public Builder outPoint(Double value) {
            this.outPoint = value;
            return this;
        }

        /**
         * Builds the options.
         *
         * @return the built options
         */
        public SampleConfigureOptions build() {
            return new SampleConfigureOptions(this);
        }
    }
}
