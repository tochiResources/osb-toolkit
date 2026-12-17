package moe.tochi.osbtk.client;

import moe.tochi.osbtk.model.Color4;
import java.util.List;
import java.util.Map;

/**
 * Multiply a color RGB channels by a factor, preserving alpha.
 */
public final class MathColorMultiplyRgbOptions {
    /**
     * The input color.
     */
    public final Color4 color;
    /**
     * The RGB multiplier.
     */
    public final Double factor;

    private MathColorMultiplyRgbOptions(Builder builder) {
        this.color = builder.color;
        this.factor = builder.factor;
    }

    /**
     * Creates options for `MathColorMultiplyRgbOptions` with positional values.
     */
    public MathColorMultiplyRgbOptions(Color4 color, Double factor) {
        java.util.Objects.requireNonNull(color, "color");
        java.util.Objects.requireNonNull(factor, "factor");
        this.color = color;
        this.factor = factor;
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
     * Builder for {@link MathColorMultiplyRgbOptions}.
     */
    public static final class Builder {
        private Color4 color;
        private Double factor;

        /**
         * The input color.
         */
        public Builder color(Color4 value) {
            this.color = value;
            return this;
        }

        /**
         * The RGB multiplier.
         */
        public Builder factor(Double value) {
            this.factor = value;
            return this;
        }

        /**
         * Builds the options.
         *
         * @return the built options
         */
        public MathColorMultiplyRgbOptions build() {
            java.util.Objects.requireNonNull(color, "color");
            java.util.Objects.requireNonNull(factor, "factor");
            return new MathColorMultiplyRgbOptions(this);
        }
    }
}
