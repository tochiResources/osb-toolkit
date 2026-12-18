package moe.tochi.osbtk.client;

import moe.tochi.osbtk.model.Color4;
import java.util.List;
import java.util.Map;

/**
 * Increase a color's alpha channel by the given amount.
 */
public final class ColorOpacifyOptions {
    /**
     * The operation amount.
     */
    public final Double amount;
    /**
     * The input color.
     */
    public final Color4 color;

    private ColorOpacifyOptions(Builder builder) {
        this.amount = builder.amount;
        this.color = builder.color;
    }

    /**
     * Creates options for `ColorOpacifyOptions` with positional values.
     */
    public ColorOpacifyOptions(Color4 color, Double amount) {
        java.util.Objects.requireNonNull(color, "color");
        java.util.Objects.requireNonNull(amount, "amount");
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
     * Builder for {@link ColorOpacifyOptions}.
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
        public ColorOpacifyOptions build() {
            java.util.Objects.requireNonNull(amount, "amount");
            java.util.Objects.requireNonNull(color, "color");
            return new ColorOpacifyOptions(this);
        }
    }
}
