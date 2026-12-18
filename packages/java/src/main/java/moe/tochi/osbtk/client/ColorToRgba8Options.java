package moe.tochi.osbtk.client;

import moe.tochi.osbtk.model.Color4;
import java.util.List;
import java.util.Map;

/**
 * Convert a color to 8-bit RGBA channels.
 */
public final class ColorToRgba8Options {
    /**
     * The input color.
     */
    public final Color4 color;

    private ColorToRgba8Options(Builder builder) {
        this.color = builder.color;
    }

    /**
     * Creates options for `ColorToRgba8Options` with positional values.
     */
    public ColorToRgba8Options(Color4 color) {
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
     * Builder for {@link ColorToRgba8Options}.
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
        public ColorToRgba8Options build() {
            java.util.Objects.requireNonNull(color, "color");
            return new ColorToRgba8Options(this);
        }
    }
}
