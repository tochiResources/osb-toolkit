package moe.tochi.osbtk.client;

import java.util.List;
import java.util.Map;

/**
 * Request to create the `Median (Legacy)` Noise & Grain effect.
 */
public final class CreateMedianLegacyOptions {
    /**
     * Operate On Alpha Channel.
     */
    public final Boolean operateOnAlphaChannel;
    /**
     * Radius [range 0..255].
     */
    public final Double radius;

    private CreateMedianLegacyOptions(Builder builder) {
        this.operateOnAlphaChannel = builder.operateOnAlphaChannel;
        this.radius = builder.radius;
    }

    /**
     * Creates options for `CreateMedianLegacyOptions` with positional values.
     */
    public CreateMedianLegacyOptions() {
        this.operateOnAlphaChannel = null;
        this.radius = null;
    }

    /**
     * Creates options for `CreateMedianLegacyOptions` with positional values.
     */
    public CreateMedianLegacyOptions(Double radius) {
        this.operateOnAlphaChannel = null;
        this.radius = radius;
    }

    /**
     * Creates options for `CreateMedianLegacyOptions` with positional values.
     */
    public CreateMedianLegacyOptions(Double radius, Boolean operateOnAlphaChannel) {
        this.operateOnAlphaChannel = operateOnAlphaChannel;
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
     * Builder for {@link CreateMedianLegacyOptions}.
     */
    public static final class Builder {
        private Boolean operateOnAlphaChannel;
        private Double radius;

        /**
         * Operate On Alpha Channel.
         */
        public Builder operateOnAlphaChannel(Boolean value) {
            this.operateOnAlphaChannel = value;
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
        public CreateMedianLegacyOptions build() {
            return new CreateMedianLegacyOptions(this);
        }
    }
}
