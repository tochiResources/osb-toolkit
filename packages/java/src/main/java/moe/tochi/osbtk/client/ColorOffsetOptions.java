package moe.tochi.osbtk.client;

import moe.tochi.osbtk.model.Color4;
import moe.tochi.osbtk.model.ColorSpace;
import moe.tochi.osbtk.model.Vector4;
import java.util.List;
import java.util.Map;

/**
 * Add a per-component (x, y, z, w) delta to a color in the chosen color space.
 */
public final class ColorOffsetOptions {
    /**
     * The input color.
     */
    public final Color4 color;
    /**
     * The per-component delta.
     */
    public final Vector4 delta;
    /**
     * The color space (default `rgb`).
     */
    public final ColorSpace space;

    private ColorOffsetOptions(Builder builder) {
        this.color = builder.color;
        this.delta = builder.delta;
        this.space = builder.space;
    }

    /**
     * Creates options for `ColorOffsetOptions` with positional values.
     */
    public ColorOffsetOptions(Color4 color, Vector4 delta) {
        java.util.Objects.requireNonNull(color, "color");
        java.util.Objects.requireNonNull(delta, "delta");
        this.color = color;
        this.delta = delta;
        this.space = null;
    }

    /**
     * Creates options for `ColorOffsetOptions` with positional values.
     */
    public ColorOffsetOptions(Color4 color, Vector4 delta, ColorSpace space) {
        java.util.Objects.requireNonNull(color, "color");
        java.util.Objects.requireNonNull(delta, "delta");
        this.color = color;
        this.delta = delta;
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
     * Builder for {@link ColorOffsetOptions}.
     */
    public static final class Builder {
        private Color4 color;
        private Vector4 delta;
        private ColorSpace space;

        /**
         * The input color.
         */
        public Builder color(Color4 value) {
            this.color = value;
            return this;
        }

        /**
         * The per-component delta.
         */
        public Builder delta(Vector4 value) {
            this.delta = value;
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
        public ColorOffsetOptions build() {
            java.util.Objects.requireNonNull(color, "color");
            java.util.Objects.requireNonNull(delta, "delta");
            return new ColorOffsetOptions(this);
        }
    }
}
