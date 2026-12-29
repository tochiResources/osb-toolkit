package moe.tochi.osbtk.client;

import java.util.List;
import java.util.Map;

/**
 * Remap a value from one range to another.
 */
public final class MathMapRangeOptions {
    /**
     * The input range end.
     */
    public final Double inMax;
    /**
     * The input range start.
     */
    public final Double inMin;
    /**
     * The output value at `inMax`.
     */
    public final Double outMax;
    /**
     * The output value at `inMin`.
     */
    public final Double outMin;
    /**
     * The value to remap.
     */
    public final Double value;

    private MathMapRangeOptions(Builder builder) {
        this.inMax = builder.inMax;
        this.inMin = builder.inMin;
        this.outMax = builder.outMax;
        this.outMin = builder.outMin;
        this.value = builder.value;
    }

    /**
     * Creates options for `MathMapRangeOptions` with positional values.
     */
    public MathMapRangeOptions(Double value, Double inMin, Double inMax, Double outMin, Double outMax) {
        java.util.Objects.requireNonNull(value, "value");
        java.util.Objects.requireNonNull(inMin, "inMin");
        java.util.Objects.requireNonNull(inMax, "inMax");
        java.util.Objects.requireNonNull(outMin, "outMin");
        java.util.Objects.requireNonNull(outMax, "outMax");
        this.inMax = inMax;
        this.inMin = inMin;
        this.outMax = outMax;
        this.outMin = outMin;
        this.value = value;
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
     * Builder for {@link MathMapRangeOptions}.
     */
    public static final class Builder {
        private Double inMax;
        private Double inMin;
        private Double outMax;
        private Double outMin;
        private Double value;

        /**
         * The input range end.
         */
        public Builder inMax(Double value) {
            this.inMax = value;
            return this;
        }

        /**
         * The input range start.
         */
        public Builder inMin(Double value) {
            this.inMin = value;
            return this;
        }

        /**
         * The output value at `inMax`.
         */
        public Builder outMax(Double value) {
            this.outMax = value;
            return this;
        }

        /**
         * The output value at `inMin`.
         */
        public Builder outMin(Double value) {
            this.outMin = value;
            return this;
        }

        /**
         * The value to remap.
         */
        public Builder value(Double value) {
            this.value = value;
            return this;
        }

        /**
         * Builds the options.
         *
         * @return the built options
         */
        public MathMapRangeOptions build() {
            java.util.Objects.requireNonNull(inMax, "inMax");
            java.util.Objects.requireNonNull(inMin, "inMin");
            java.util.Objects.requireNonNull(outMax, "outMax");
            java.util.Objects.requireNonNull(outMin, "outMin");
            java.util.Objects.requireNonNull(value, "value");
            return new MathMapRangeOptions(this);
        }
    }
}
