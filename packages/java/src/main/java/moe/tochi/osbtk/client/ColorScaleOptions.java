package moe.tochi.osbtk.client;

import moe.tochi.osbtk.model.Color4;
import moe.tochi.osbtk.model.ColorSpace;
import moe.tochi.osbtk.model.Vector4;
import java.util.List;
import java.util.Map;

/**
 * Multiply a color's components by a per-component factor in the chosen color space.
 */
public final class ColorScaleOptions {
    /**
     * The input color.
     */
    public final Color4 color;
    /**
     * The per-component factor.
     */
    public final Vector4 factor;
    /**
     * The color space (default `rgb`).
     */
    public final ColorSpace space;

    private ColorScaleOptions(Builder builder) {
        this.color = builder.color;
        this.factor = builder.factor;
        this.space = builder.space;
    }

    /**
     * Creates options for `ColorScaleOptions` with positional values.
     */
    public ColorScaleOptions(Color4 color, Vector4 factor) {
        java.util.Objects.requireNonNull(color, "color");
        java.util.Objects.requireNonNull(factor, "factor");
        this.color = color;
        this.factor = factor;
        this.space = null;
    }

    /**
     * Creates options for `ColorScaleOptions` with positional values.
     */
    public ColorScaleOptions(Color4 color, Vector4 factor, ColorSpace space) {
        java.util.Objects.requireNonNull(color, "color");
        java.util.Objects.requireNonNull(factor, "factor");
        this.color = color;
        this.factor = factor;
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
     * Builder for {@link ColorScaleOptions}.
     */
    public static final class Builder {
        private Color4 color;
        private Vector4 factor;
        private ColorSpace space;

        /**
         * The input color.
         */
        public Builder color(Color4 value) {
            this.color = value;
            return this;
        }

        /**
         * The per-component factor.
         */
        public Builder factor(Vector4 value) {
            this.factor = value;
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
        public ColorScaleOptions build() {
            java.util.Objects.requireNonNull(color, "color");
            java.util.Objects.requireNonNull(factor, "factor");
            return new ColorScaleOptions(this);
        }
    }
}
