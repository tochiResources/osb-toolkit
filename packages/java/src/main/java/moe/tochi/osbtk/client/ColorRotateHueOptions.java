package moe.tochi.osbtk.client;

import moe.tochi.osbtk.model.Color4;
import java.util.List;
import java.util.Map;

/**
 * Rotate a color's HSL hue by the given angle in degrees.
 */
public final class ColorRotateHueOptions {
    /**
     * The input color.
     */
    public final Color4 color;
    /**
     * The hue rotation in degrees.
     */
    public final Double degrees;

    private ColorRotateHueOptions(Builder builder) {
        this.color = builder.color;
        this.degrees = builder.degrees;
    }

    /**
     * Creates options for `ColorRotateHueOptions` with positional values.
     */
    public ColorRotateHueOptions(Color4 color, Double degrees) {
        java.util.Objects.requireNonNull(color, "color");
        java.util.Objects.requireNonNull(degrees, "degrees");
        this.color = color;
        this.degrees = degrees;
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
     * Builder for {@link ColorRotateHueOptions}.
     */
    public static final class Builder {
        private Color4 color;
        private Double degrees;

        /**
         * The input color.
         */
        public Builder color(Color4 value) {
            this.color = value;
            return this;
        }

        /**
         * The hue rotation in degrees.
         */
        public Builder degrees(Double value) {
            this.degrees = value;
            return this;
        }

        /**
         * Builds the options.
         *
         * @return the built options
         */
        public ColorRotateHueOptions build() {
            java.util.Objects.requireNonNull(color, "color");
            java.util.Objects.requireNonNull(degrees, "degrees");
            return new ColorRotateHueOptions(this);
        }
    }
}
