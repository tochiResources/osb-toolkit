package moe.tochi.osbtk.client;

import java.util.List;
import java.util.Map;

/**
 * Request to create the `Color Balance (HLS)` Color Correction effect.
 */
public final class CreateColorBalanceHLSOptions {
    /**
     * Hue.
     */
    public final Double hue;
    /**
     * Lightness [range -100..100].
     */
    public final Double lightness;
    /**
     * Saturation [range -100..100].
     */
    public final Double saturation;

    private CreateColorBalanceHLSOptions(Builder builder) {
        this.hue = builder.hue;
        this.lightness = builder.lightness;
        this.saturation = builder.saturation;
    }

    /**
     * Creates options for `CreateColorBalanceHLSOptions` with positional values.
     */
    public CreateColorBalanceHLSOptions() {
        this.hue = null;
        this.lightness = null;
        this.saturation = null;
    }

    /**
     * Creates options for `CreateColorBalanceHLSOptions` with positional values.
     */
    public CreateColorBalanceHLSOptions(Double hue) {
        this.hue = hue;
        this.lightness = null;
        this.saturation = null;
    }

    /**
     * Creates options for `CreateColorBalanceHLSOptions` with positional values.
     */
    public CreateColorBalanceHLSOptions(Double hue, Double lightness) {
        this.hue = hue;
        this.lightness = lightness;
        this.saturation = null;
    }

    /**
     * Creates options for `CreateColorBalanceHLSOptions` with positional values.
     */
    public CreateColorBalanceHLSOptions(Double hue, Double lightness, Double saturation) {
        this.hue = hue;
        this.lightness = lightness;
        this.saturation = saturation;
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
     * Builder for {@link CreateColorBalanceHLSOptions}.
     */
    public static final class Builder {
        private Double hue;
        private Double lightness;
        private Double saturation;

        /**
         * Hue.
         */
        public Builder hue(Double value) {
            this.hue = value;
            return this;
        }

        /**
         * Lightness [range -100..100].
         */
        public Builder lightness(Double value) {
            this.lightness = value;
            return this;
        }

        /**
         * Saturation [range -100..100].
         */
        public Builder saturation(Double value) {
            this.saturation = value;
            return this;
        }

        /**
         * Builds the options.
         *
         * @return the built options
         */
        public CreateColorBalanceHLSOptions build() {
            return new CreateColorBalanceHLSOptions(this);
        }
    }
}
