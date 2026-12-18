package moe.tochi.osbtk.client;

import moe.tochi.osbtk.model.Color4;
import moe.tochi.osbtk.model.ColorSpace;
import java.util.List;
import java.util.Map;

/**
 * Convert a color to an (x, y, z, w) tuple in the chosen color space.
 */
public final class ColorToSpaceOptions {
    /**
     * The input color.
     */
    public final Color4 color;
    /**
     * The color space (default `rgb`).
     */
    public final ColorSpace space;

    private ColorToSpaceOptions(Builder builder) {
        this.color = builder.color;
        this.space = builder.space;
    }

    /**
     * Creates options for `ColorToSpaceOptions` with positional values.
     */
    public ColorToSpaceOptions(Color4 color) {
        java.util.Objects.requireNonNull(color, "color");
        this.color = color;
        this.space = null;
    }

    /**
     * Creates options for `ColorToSpaceOptions` with positional values.
     */
    public ColorToSpaceOptions(Color4 color, ColorSpace space) {
        java.util.Objects.requireNonNull(color, "color");
        this.color = color;
        this.space = space;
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
     * Builder for {@link ColorToSpaceOptions}.
     */
    public static final class Builder {
        private Color4 color;
        private ColorSpace space;

        /**
         * The input color.
         */
        public Builder color(Color4 value) {
            this.color = value;
            return this;
        }

        /**
         * The color space (default `rgb`).
         */
        public Builder space(ColorSpace value) {
            this.space = value;
            return this;
        }

        /**
         * Builds the options.
         *
         * @return the built options
         */
        public ColorToSpaceOptions build() {
            java.util.Objects.requireNonNull(color, "color");
            return new ColorToSpaceOptions(this);
        }
    }
}
