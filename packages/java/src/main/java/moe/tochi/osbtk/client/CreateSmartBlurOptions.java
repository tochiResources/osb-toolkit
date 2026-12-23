package moe.tochi.osbtk.client;

import java.util.List;
import java.util.Map;

/**
 * Request to create the `Smart Blur` Blur & Sharpen effect.
 */
public final class CreateSmartBlurOptions {
    /**
     * Mode (0: Normal, 1: Edge Only, 2: Overlay Edge).
     */
    public final Long mode;
    /**
     * Radius [range 0..100].
     */
    public final Double radius;
    /**
     * Threshold [range 0..100].
     */
    public final Double threshold;

    private CreateSmartBlurOptions(Builder builder) {
        this.mode = builder.mode;
        this.radius = builder.radius;
        this.threshold = builder.threshold;
    }

    /**
     * Creates options for `CreateSmartBlurOptions` with positional values.
     */
    public CreateSmartBlurOptions() {
        this.mode = null;
        this.radius = null;
        this.threshold = null;
    }

    /**
     * Creates options for `CreateSmartBlurOptions` with positional values.
     */
    public CreateSmartBlurOptions(Double radius) {
        this.mode = null;
        this.radius = radius;
        this.threshold = null;
    }

    /**
     * Creates options for `CreateSmartBlurOptions` with positional values.
     */
    public CreateSmartBlurOptions(Double radius, Double threshold) {
        this.mode = null;
        this.radius = radius;
        this.threshold = threshold;
    }

    /**
     * Creates options for `CreateSmartBlurOptions` with positional values.
     */
    public CreateSmartBlurOptions(Double radius, Double threshold, Long mode) {
        this.mode = mode;
        this.radius = radius;
        this.threshold = threshold;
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
     * Builder for {@link CreateSmartBlurOptions}.
     */
    public static final class Builder {
        private Long mode;
        private Double radius;
        private Double threshold;

        /**
         * Mode (0: Normal, 1: Edge Only, 2: Overlay Edge).
         */
        public Builder mode(Long value) {
            this.mode = value;
            return this;
        }

        /**
         * Radius [range 0..100].
         */
        public Builder radius(Double value) {
            this.radius = value;
            return this;
        }

        /**
         * Threshold [range 0..100].
         */
        public Builder threshold(Double value) {
            this.threshold = value;
            return this;
        }

        /**
         * Builds the options.
         *
         * @return the built options
         */
        public CreateSmartBlurOptions build() {
            return new CreateSmartBlurOptions(this);
        }
    }
}
