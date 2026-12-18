package moe.tochi.osbtk.client;

import java.util.List;
import java.util.Map;

/**
 * Set a layer's or group's static configuration: reverse depth and in/out
 * points applied to every sprite and sample in it (intersected with their own).
 */
public final class LayerConfigureOptions {
    /**
     * The in point (ms); a negative value clears it.
     */
    public final Double inPoint;
    /**
     * The out point (ms); a negative value clears it.
     */
    public final Double outPoint;
    /**
     * Whether children are emitted in reverse order.
     */
    public final Boolean reverseDepth;

    private LayerConfigureOptions(Builder builder) {
        this.inPoint = builder.inPoint;
        this.outPoint = builder.outPoint;
        this.reverseDepth = builder.reverseDepth;
    }

    /**
     * Creates options for `LayerConfigureOptions` with positional values.
     */
    public LayerConfigureOptions() {
        this.inPoint = null;
        this.outPoint = null;
        this.reverseDepth = null;
    }

    /**
     * Creates options for `LayerConfigureOptions` with positional values.
     */
    public LayerConfigureOptions(Double inPoint) {
        this.inPoint = inPoint;
        this.outPoint = null;
        this.reverseDepth = null;
    }

    /**
     * Creates options for `LayerConfigureOptions` with positional values.
     */
    public LayerConfigureOptions(Double inPoint, Double outPoint) {
        this.inPoint = inPoint;
        this.outPoint = outPoint;
        this.reverseDepth = null;
    }

    /**
     * Creates options for `LayerConfigureOptions` with positional values.
     */
    public LayerConfigureOptions(Double inPoint, Double outPoint, Boolean reverseDepth) {
        this.inPoint = inPoint;
        this.outPoint = outPoint;
        this.reverseDepth = reverseDepth;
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
     * Builder for {@link LayerConfigureOptions}.
     */
    public static final class Builder {
        private Double inPoint;
        private Double outPoint;
        private Boolean reverseDepth;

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
         * Whether children are emitted in reverse order.
         */
        public Builder reverseDepth(Boolean value) {
            this.reverseDepth = value;
            return this;
        }

        /**
         * Builds the options.
         *
         * @return the built options
         */
        public LayerConfigureOptions build() {
            return new LayerConfigureOptions(this);
        }
    }
}
