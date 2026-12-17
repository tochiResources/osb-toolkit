package moe.tochi.osbtk.client;

import moe.tochi.osbtk.model.Color4;
import java.util.List;
import java.util.Map;

/**
 * Lower a color's alpha channel by the given amount.
 */
public final class ColorFadeOutOptions {
    /**
     * The operation amount.
     */
    public final Double amount;
    /**
     * The input color.
     */
    public final Color4 color;

    private ColorFadeOutOptions(Builder builder) {
        this.amount = builder.amount;
        this.color = builder.color;
    }

    /**
     * Creates options for `ColorFadeOutOptions` with positional values.
     */
    public ColorFadeOutOptions(Double amount, Color4 color) {
        java.util.Objects.requireNonNull(amount, "amount");
        java.util.Objects.requireNonNull(color, "color");
        this.amount = amount;
        this.color = color;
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
     * Builder for {@link ColorFadeOutOptions}.
     */
    public static final class Builder {
        private Double amount;
        private Color4 color;

        /**
         * The operation amount.
         */
        public Builder amount(Double value) {
            this.amount = value;
            return this;
        }

        /**
         * The input color.
         */
        public Builder color(Color4 value) {
            this.color = value;
            return this;
        }

        /**
         * Builds the options.
         *
         * @return the built options
         */
        public ColorFadeOutOptions build() {
            java.util.Objects.requireNonNull(amount, "amount");
            java.util.Objects.requireNonNull(color, "color");
            return new ColorFadeOutOptions(this);
        }
    }
}
