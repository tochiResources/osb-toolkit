package moe.tochi.osbtk.client;

import moe.tochi.osbtk.model.Color4;
import java.util.List;
import java.util.Map;

/**
 * Request to create the `Black & White` Color Correction effect.
 */
public final class CreateBlackWhiteOptions {
    /**
     * Blues [range -200..300].
     */
    public final Double blues;
    /**
     * Cyans [range -200..300].
     */
    public final Double cyans;
    /**
     * Greens [range -200..300].
     */
    public final Double greens;
    /**
     * Magentas [range -200..300].
     */
    public final Double magentas;
    /**
     * Reds [range -200..300].
     */
    public final Double reds;
    /**
     * Tint.
     */
    public final Boolean tint;
    /**
     * Tint Color.
     */
    public final Color4 tintColor;
    /**
     * Yellows [range -200..300].
     */
    public final Double yellows;

    private CreateBlackWhiteOptions(Builder builder) {
        this.blues = builder.blues;
        this.cyans = builder.cyans;
        this.greens = builder.greens;
        this.magentas = builder.magentas;
        this.reds = builder.reds;
        this.tint = builder.tint;
        this.tintColor = builder.tintColor;
        this.yellows = builder.yellows;
    }

    /**
     * Creates options for `CreateBlackWhiteOptions` with positional values.
     */
    public CreateBlackWhiteOptions() {
        this.blues = null;
        this.cyans = null;
        this.greens = null;
        this.magentas = null;
        this.reds = null;
        this.tint = null;
        this.tintColor = null;
        this.yellows = null;
    }

    /**
     * Creates options for `CreateBlackWhiteOptions` with positional values.
     */
    public CreateBlackWhiteOptions(Double reds) {
        this.blues = null;
        this.cyans = null;
        this.greens = null;
        this.magentas = null;
        this.reds = reds;
        this.tint = null;
        this.tintColor = null;
        this.yellows = null;
    }

    /**
     * Creates options for `CreateBlackWhiteOptions` with positional values.
     */
    public CreateBlackWhiteOptions(Double reds, Double yellows) {
        this.blues = null;
        this.cyans = null;
        this.greens = null;
        this.magentas = null;
        this.reds = reds;
        this.tint = null;
        this.tintColor = null;
        this.yellows = yellows;
    }

    /**
     * Creates options for `CreateBlackWhiteOptions` with positional values.
     */
    public CreateBlackWhiteOptions(Double reds, Double yellows, Double greens) {
        this.blues = null;
        this.cyans = null;
        this.greens = greens;
        this.magentas = null;
        this.reds = reds;
        this.tint = null;
        this.tintColor = null;
        this.yellows = yellows;
    }

    /**
     * Creates options for `CreateBlackWhiteOptions` with positional values.
     */
    public CreateBlackWhiteOptions(Double reds, Double yellows, Double greens, Double cyans) {
        this.blues = null;
        this.cyans = cyans;
        this.greens = greens;
        this.magentas = null;
        this.reds = reds;
        this.tint = null;
        this.tintColor = null;
        this.yellows = yellows;
    }

    /**
     * Creates options for `CreateBlackWhiteOptions` with positional values.
     */
    public CreateBlackWhiteOptions(Double reds, Double yellows, Double greens, Double cyans, Double blues) {
        this.blues = blues;
        this.cyans = cyans;
        this.greens = greens;
        this.magentas = null;
        this.reds = reds;
        this.tint = null;
        this.tintColor = null;
        this.yellows = yellows;
    }

    /**
     * Creates options for `CreateBlackWhiteOptions` with positional values.
     */
    public CreateBlackWhiteOptions(Double reds, Double yellows, Double greens, Double cyans, Double blues, Double magentas) {
        this.blues = blues;
        this.cyans = cyans;
        this.greens = greens;
        this.magentas = magentas;
        this.reds = reds;
        this.tint = null;
        this.tintColor = null;
        this.yellows = yellows;
    }

    /**
     * Creates options for `CreateBlackWhiteOptions` with positional values.
     */
    public CreateBlackWhiteOptions(Double reds, Double yellows, Double greens, Double cyans, Double blues, Double magentas, Boolean tint) {
        this.blues = blues;
        this.cyans = cyans;
        this.greens = greens;
        this.magentas = magentas;
        this.reds = reds;
        this.tint = tint;
        this.tintColor = null;
        this.yellows = yellows;
    }

    /**
     * Creates options for `CreateBlackWhiteOptions` with positional values.
     */
    public CreateBlackWhiteOptions(Double reds, Double yellows, Double greens, Double cyans, Double blues, Double magentas, Boolean tint, Color4 tintColor) {
        this.blues = blues;
        this.cyans = cyans;
        this.greens = greens;
        this.magentas = magentas;
        this.reds = reds;
        this.tint = tint;
        this.tintColor = tintColor;
        this.yellows = yellows;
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
     * Builder for {@link CreateBlackWhiteOptions}.
     */
    public static final class Builder {
        private Double blues;
        private Double cyans;
        private Double greens;
        private Double magentas;
        private Double reds;
        private Boolean tint;
        private Color4 tintColor;
        private Double yellows;

        /**
         * Blues [range -200..300].
         */
        public Builder blues(Double value) {
            this.blues = value;
            return this;
        }

        /**
         * Cyans [range -200..300].
         */
        public Builder cyans(Double value) {
            this.cyans = value;
            return this;
        }

        /**
         * Greens [range -200..300].
         */
        public Builder greens(Double value) {
            this.greens = value;
            return this;
        }

        /**
         * Magentas [range -200..300].
         */
        public Builder magentas(Double value) {
            this.magentas = value;
            return this;
        }

        /**
         * Reds [range -200..300].
         */
        public Builder reds(Double value) {
            this.reds = value;
            return this;
        }

        /**
         * Tint.
         */
        public Builder tint(Boolean value) {
            this.tint = value;
            return this;
        }

        /**
         * Tint Color.
         */
        public Builder tintColor(Color4 value) {
            this.tintColor = value;
            return this;
        }

        /**
         * Yellows [range -200..300].
         */
        public Builder yellows(Double value) {
            this.yellows = value;
            return this;
        }

        /**
         * Builds the options.
         *
         * @return the built options
         */
        public CreateBlackWhiteOptions build() {
            return new CreateBlackWhiteOptions(this);
        }
    }
}
