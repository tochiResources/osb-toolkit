package moe.tochi.osbtk.client;

import moe.tochi.osbtk.model.Color4;
import java.util.List;
import java.util.Map;

/**
 * Set a color's alpha channel to the given alpha value.
 */
public final class ColorFadeOptions {
    /**
     * The target alpha.
     */
    public final Double alpha;
    /**
     * The input color.
     */
    public final Color4 color;

    private ColorFadeOptions(Builder builder) {
        this.alpha = builder.alpha;
        this.color = builder.color;
    }

    /**
     * Creates options for `ColorFadeOptions` with positional values.
     */
    public ColorFadeOptions(Double alpha, Color4 color) {
        java.util.Objects.requireNonNull(alpha, "alpha");
        java.util.Objects.requireNonNull(color, "color");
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
     * Builder for {@link ColorFadeOptions}.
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
        public ColorFadeOptions build() {
            java.util.Objects.requireNonNull(alpha, "alpha");
            java.util.Objects.requireNonNull(color, "color");
            return new ColorFadeOptions(this);
        }
    }
}
