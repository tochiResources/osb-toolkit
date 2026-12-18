package moe.tochi.osbtk.client;

import moe.tochi.osbtk.model.ColorSpace;
import moe.tochi.osbtk.model.Vector4;
import java.util.List;
import java.util.Map;

/**
 * Convert an (x, y, z, w) tuple from the chosen color space back to a color.
 */
public final class ColorFromSpaceOptions {
    /**
     * The color space (default `rgb`).
     */
    public final ColorSpace space;
    /**
     * The color components in the source space.
     */
    public final Vector4 value;

    private ColorFromSpaceOptions(Builder builder) {
        this.space = builder.space;
        this.value = builder.value;
    }

    /**
     * Creates options for `ColorFromSpaceOptions` with positional values.
     */
    public ColorFromSpaceOptions(Vector4 value) {
        java.util.Objects.requireNonNull(value, "value");
        this.space = null;
        this.value = value;
    }

    /**
     * Creates options for `ColorFromSpaceOptions` with positional values.
     */
    public ColorFromSpaceOptions(Vector4 value, ColorSpace space) {
        java.util.Objects.requireNonNull(value, "value");
        this.space = space;
        this.value = value;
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
     * Builder for {@link ColorFromSpaceOptions}.
     */
    public static final class Builder {
        private ColorSpace space;
        private Vector4 value;

        /**
         * The color space (default `rgb`).
         */
        public Builder space(ColorSpace value) {
            this.space = value;
            return this;
        }

        /**
         * The color components in the source space.
         */
        public Builder value(Vector4 value) {
            this.value = value;
            return this;
        }

        /**
         * Builds the options.
         *
         * @return the built options
         */
        public ColorFromSpaceOptions build() {
            java.util.Objects.requireNonNull(value, "value");
            return new ColorFromSpaceOptions(this);
        }
    }
}
