package moe.tochi.osbtk.client;

import moe.tochi.osbtk.model.Color4;
import moe.tochi.osbtk.model.ColorSpace;
import java.util.List;
import java.util.Map;

/**
 * Mix a color toward white by the given weight.
 */
public final class ColorTintOptions {
    /**
     * The input color.
     */
    public final Color4 color;
    /**
     * The color space (default `rgb`).
     */
    public final ColorSpace space;
    /**
     * The tint weight (default `0.5`).
     */
    public final Double weight;

    private ColorTintOptions(Builder builder) {
        this.color = builder.color;
        this.space = builder.space;
        this.weight = builder.weight;
    }

    /**
     * Creates options for `ColorTintOptions` with positional values.
     */
    public ColorTintOptions(Color4 color) {
        java.util.Objects.requireNonNull(color, "color");
        this.color = color;
        this.space = null;
        this.weight = null;
    }

    /**
     * Creates options for `ColorTintOptions` with positional values.
     */
    public ColorTintOptions(Color4 color, ColorSpace space) {
        java.util.Objects.requireNonNull(color, "color");
        this.color = color;
        this.space = space;
        this.weight = null;
    }

    /**
     * Creates options for `ColorTintOptions` with positional values.
     */
    public ColorTintOptions(Color4 color, ColorSpace space, Double weight) {
        java.util.Objects.requireNonNull(color, "color");
        this.color = color;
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
     * Builder for {@link ColorTintOptions}.
     */
    public static final class Builder {
        private Color4 color;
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
         * The color space (default `rgb`).
         */
        public Builder space(ColorSpace value) {
            this.space = value;
            return this;
        }

        /**
         * The tint weight (default `0.5`).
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
        public ColorTintOptions build() {
            java.util.Objects.requireNonNull(color, "color");
            return new ColorTintOptions(this);
        }
    }
}
