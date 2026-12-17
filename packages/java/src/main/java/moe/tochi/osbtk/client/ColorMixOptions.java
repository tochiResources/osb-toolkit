package moe.tochi.osbtk.client;

import moe.tochi.osbtk.model.Color4;
import moe.tochi.osbtk.model.ColorSpace;
import java.util.List;
import java.util.Map;

/**
 * Blend two colors using a weighted mix that accounts for alpha.
 */
public final class ColorMixOptions {
    /**
     * The input color.
     */
    public final Color4 color;
    /**
     * The second color.
     */
    public final Color4 other;
    /**
     * The color space (default `rgb`).
     */
    public final ColorSpace space;
    /**
     * The mixing weight (default `0.5`).
     */
    public final Double weight;

    private ColorMixOptions(Builder builder) {
        this.color = builder.color;
        this.other = builder.other;
        this.space = builder.space;
        this.weight = builder.weight;
    }

    /**
     * Creates options for `ColorMixOptions` with positional values.
     */
    public ColorMixOptions(Color4 color, Color4 other) {
        java.util.Objects.requireNonNull(color, "color");
        java.util.Objects.requireNonNull(other, "other");
        this.color = color;
        this.other = other;
        this.space = null;
        this.weight = null;
    }

    /**
     * Creates options for `ColorMixOptions` with positional values.
     */
    public ColorMixOptions(Color4 color, Color4 other, ColorSpace space) {
        java.util.Objects.requireNonNull(color, "color");
        java.util.Objects.requireNonNull(other, "other");
        this.color = color;
        this.other = other;
        this.space = space;
        this.weight = null;
    }

    /**
     * Creates options for `ColorMixOptions` with positional values.
     */
    public ColorMixOptions(Color4 color, Color4 other, ColorSpace space, Double weight) {
        java.util.Objects.requireNonNull(color, "color");
        java.util.Objects.requireNonNull(other, "other");
        this.color = color;
        this.other = other;
        this.space = space;
        this.weight = weight;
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
     * Builder for {@link ColorMixOptions}.
     */
    public static final class Builder {
        private Color4 color;
        private Color4 other;
        private ColorSpace space;
        private Double weight;

        /**
         * The input color.
         */
        public Builder color(Color4 value) {
            this.color = value;
            return this;
        }

        /**
         * The second color.
         */
        public Builder other(Color4 value) {
            this.other = value;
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
         * The mixing weight (default `0.5`).
         */
        public Builder weight(Double value) {
            this.weight = value;
            return this;
        }

        /**
         * Builds the options.
         *
         * @return the built options
         */
        public ColorMixOptions build() {
            java.util.Objects.requireNonNull(color, "color");
            java.util.Objects.requireNonNull(other, "other");
            return new ColorMixOptions(this);
        }
    }
}
