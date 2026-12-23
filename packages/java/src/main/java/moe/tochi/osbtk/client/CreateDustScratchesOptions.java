package moe.tochi.osbtk.client;

import java.util.List;
import java.util.Map;

/**
 * Request to create the `Dust & Scratches` Noise & Grain effect.
 */
public final class CreateDustScratchesOptions {
    /**
     * Operate On Alpha Channel.
     */
    public final Boolean operateOnAlpha;
    /**
     * Radius [range 0..255].
     */
    public final Double radius;
    /**
     * Threshold [range 0..255].
     */
    public final Double threshold;

    private CreateDustScratchesOptions(Builder builder) {
        this.operateOnAlpha = builder.operateOnAlpha;
        this.radius = builder.radius;
        this.threshold = builder.threshold;
    }

    /**
     * Creates options for `CreateDustScratchesOptions` with positional values.
     */
    public CreateDustScratchesOptions() {
        this.operateOnAlpha = null;
        this.radius = null;
        this.threshold = null;
    }

    /**
     * Creates options for `CreateDustScratchesOptions` with positional values.
     */
    public CreateDustScratchesOptions(Double radius) {
        this.operateOnAlpha = null;
        this.radius = radius;
        this.threshold = null;
    }

    /**
     * Creates options for `CreateDustScratchesOptions` with positional values.
     */
    public CreateDustScratchesOptions(Double radius, Double threshold) {
        this.operateOnAlpha = null;
        this.radius = radius;
        this.threshold = threshold;
    }

    /**
     * Creates options for `CreateDustScratchesOptions` with positional values.
     */
    public CreateDustScratchesOptions(Double radius, Double threshold, Boolean operateOnAlpha) {
        this.operateOnAlpha = operateOnAlpha;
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
     * Builder for {@link CreateDustScratchesOptions}.
     */
    public static final class Builder {
        private Boolean operateOnAlpha;
        private Double radius;
        private Double threshold;

        /**
         * Operate On Alpha Channel.
         */
        public Builder operateOnAlpha(Boolean value) {
            this.operateOnAlpha = value;
            return this;
        }

        /**
         * Radius [range 0..255].
         */
        public Builder radius(Double value) {
            this.radius = value;
            return this;
        }

        /**
         * Threshold [range 0..255].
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
        public CreateDustScratchesOptions build() {
            return new CreateDustScratchesOptions(this);
        }
    }
}
