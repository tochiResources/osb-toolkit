package moe.tochi.osbtk.client;

import moe.tochi.osbtk.model.Color4;
import java.util.List;
import java.util.Map;

/**
 * Return the color with its HSL hue rotated by 180 degrees.
 */
public final class ColorComplementOptions {
    /**
     * The input color.
     */
    public final Color4 color;

    private ColorComplementOptions(Builder builder) {
        this.color = builder.color;
    }

    /**
     * Creates options for `ColorComplementOptions` with positional values.
     */
    public ColorComplementOptions(Color4 color) {
        java.util.Objects.requireNonNull(color, "color");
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
     * Builder for {@link ColorComplementOptions}.
     */
    public static final class Builder {
        private Color4 color;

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
        public ColorComplementOptions build() {
            java.util.Objects.requireNonNull(color, "color");
            return new ColorComplementOptions(this);
        }
    }
}
