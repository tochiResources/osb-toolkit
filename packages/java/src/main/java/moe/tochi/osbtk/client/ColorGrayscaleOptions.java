package moe.tochi.osbtk.client;

import moe.tochi.osbtk.model.Color4;
import java.util.List;
import java.util.Map;

/**
 * Drop HSL saturation to zero while preserving lightness and alpha.
 */
public final class ColorGrayscaleOptions {
    /**
     * The input color.
     */
    public final Color4 color;

    private ColorGrayscaleOptions(Builder builder) {
        this.color = builder.color;
    }

    /**
     * Creates options for `ColorGrayscaleOptions` with positional values.
     */
    public ColorGrayscaleOptions(Color4 color) {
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
     * Builder for {@link ColorGrayscaleOptions}.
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
        public ColorGrayscaleOptions build() {
            java.util.Objects.requireNonNull(color, "color");
            return new ColorGrayscaleOptions(this);
        }
    }
}
