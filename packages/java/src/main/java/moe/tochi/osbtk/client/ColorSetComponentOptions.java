package moe.tochi.osbtk.client;

import moe.tochi.osbtk.model.Color4;
import moe.tochi.osbtk.model.ColorSpace;
import java.util.List;
import java.util.Map;

/**
 * Replace one component of a color in the chosen color space.
 */
public final class ColorSetComponentOptions {
    /**
     * The input color.
     */
    public final Color4 color;
    /**
     * The component index.
     */
    public final Integer component;
    /**
     * The color space (default `rgb`).
     */
    public final ColorSpace space;
    /**
     * The new component value.
     */
    public final Double value;

    private ColorSetComponentOptions(Builder builder) {
        this.color = builder.color;
        this.component = builder.component;
        this.space = builder.space;
        this.value = builder.value;
    }

    /**
     * Creates options for `ColorSetComponentOptions` with positional values.
     */
    public ColorSetComponentOptions(Color4 color, Integer component, Double value) {
        java.util.Objects.requireNonNull(color, "color");
        java.util.Objects.requireNonNull(component, "component");
        java.util.Objects.requireNonNull(value, "value");
        this.color = color;
        this.component = component;
        this.space = null;
        this.value = value;
    }

    /**
     * Creates options for `ColorSetComponentOptions` with positional values.
     */
    public ColorSetComponentOptions(Color4 color, Integer component, Double value, ColorSpace space) {
        java.util.Objects.requireNonNull(color, "color");
        java.util.Objects.requireNonNull(component, "component");
        java.util.Objects.requireNonNull(value, "value");
        this.color = color;
        this.component = component;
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
     * Builder for {@link ColorSetComponentOptions}.
     */
    public static final class Builder {
        private Color4 color;
        private Integer component;
        private ColorSpace space;
        private Double value;

        /**
         * The input color.
         */
        public Builder color(Color4 value) {
            this.color = value;
            return this;
        }

        /**
         * The component index.
         */
        public Builder component(Integer value) {
            this.component = value;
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
         * The new component value.
         */
        public Builder value(Double value) {
            this.value = value;
            return this;
        }

        /**
         * Builds the options.
         *
         * @return the built options
         */
        public ColorSetComponentOptions build() {
            java.util.Objects.requireNonNull(color, "color");
            java.util.Objects.requireNonNull(component, "component");
            java.util.Objects.requireNonNull(value, "value");
            return new ColorSetComponentOptions(this);
        }
    }
}
