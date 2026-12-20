package moe.tochi.osbtk.client;

import moe.tochi.osbtk.model.Color4;
import java.util.List;
import java.util.Map;

/**
 * Return a color with its alpha channel set to the given value.
 */
public final class ColorWithAlphaOptions {
    /**
     * The target alpha.
     */
    public final Double alpha;
    /**
     * The input color.
     */
    public final Color4 color;

    private ColorWithAlphaOptions(Builder builder) {
        this.alpha = builder.alpha;
        this.color = builder.color;
    }

    /**
     * Creates options for `ColorWithAlphaOptions` with positional values.
     */
    public ColorWithAlphaOptions(Color4 color, Double alpha) {
        java.util.Objects.requireNonNull(color, "color");
        java.util.Objects.requireNonNull(alpha, "alpha");
        this.alpha = alpha;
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
     * Builder for {@link ColorWithAlphaOptions}.
     */
    public static final class Builder {
        private Double alpha;
        private Color4 color;

        /**
         * The target alpha.
         */
        public Builder alpha(Double value) {
            this.alpha = value;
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
        public ColorWithAlphaOptions build() {
            java.util.Objects.requireNonNull(alpha, "alpha");
            java.util.Objects.requireNonNull(color, "color");
            return new ColorWithAlphaOptions(this);
        }
    }
}
