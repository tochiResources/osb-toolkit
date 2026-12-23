package moe.tochi.osbtk.client;

import java.util.List;
import java.util.Map;

/**
 * Request to create the `Median` Noise & Grain effect.
 */
public final class CreateMedianOptions {
    /**
     * Operate On Alpha Channel.
     */
    public final Boolean operateOnAlpha;
    /**
     * Radius [range 0..255].
     */
    public final Double radius;

    private CreateMedianOptions(Builder builder) {
        this.operateOnAlpha = builder.operateOnAlpha;
        this.radius = builder.radius;
    }

    /**
     * Creates options for `CreateMedianOptions` with positional values.
     */
    public CreateMedianOptions() {
        this.operateOnAlpha = null;
        this.radius = null;
    }

    /**
     * Creates options for `CreateMedianOptions` with positional values.
     */
    public CreateMedianOptions(Double radius) {
        this.operateOnAlpha = null;
        this.radius = radius;
    }

    /**
     * Creates options for `CreateMedianOptions` with positional values.
     */
    public CreateMedianOptions(Double radius, Boolean operateOnAlpha) {
        this.operateOnAlpha = operateOnAlpha;
        this.radius = radius;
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
     * Builder for {@link CreateMedianOptions}.
     */
    public static final class Builder {
        private Boolean operateOnAlpha;
        private Double radius;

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
         * Builds the options.
         *
         * @return the built options
         */
        public CreateMedianOptions build() {
            return new CreateMedianOptions(this);
        }
    }
}
