package moe.tochi.osbtk.client;

import moe.tochi.osbtk.model.ColorSpace;
import moe.tochi.osbtk.model.ColorStop;
import java.util.List;
import java.util.Map;

/**
 * Sample a multi-stop gradient at a normalized time in the chosen color space.
 */
public final class ColorGradientOptions {
    /**
     * Whether the gradient repeats.
     */
    public final Boolean repeat;
    /**
     * The color space (default `rgb`).
     */
    public final ColorSpace space;
    /**
     * The gradient stops.
     */
    public final List<ColorStop> stops;
    /**
     * The sample time.
     */
    public final Double t;

    private ColorGradientOptions(Builder builder) {
        this.repeat = builder.repeat;
        this.space = builder.space;
        this.stops = builder.stops;
        this.t = builder.t;
    }

    /**
     * Creates options for `ColorGradientOptions` with positional values.
     */
    public ColorGradientOptions(List<ColorStop> stops, Double t) {
        java.util.Objects.requireNonNull(stops, "stops");
        java.util.Objects.requireNonNull(t, "t");
        this.repeat = null;
        this.space = null;
        this.stops = stops;
        this.t = t;
    }

    /**
     * Creates options for `ColorGradientOptions` with positional values.
     */
    public ColorGradientOptions(List<ColorStop> stops, Double t, Boolean repeat) {
        java.util.Objects.requireNonNull(stops, "stops");
        java.util.Objects.requireNonNull(t, "t");
        this.repeat = repeat;
        this.space = null;
        this.stops = stops;
        this.t = t;
    }

    /**
     * Creates options for `ColorGradientOptions` with positional values.
     */
    public ColorGradientOptions(List<ColorStop> stops, Double t, Boolean repeat, ColorSpace space) {
        java.util.Objects.requireNonNull(stops, "stops");
        java.util.Objects.requireNonNull(t, "t");
        this.repeat = repeat;
        this.space = space;
        this.stops = stops;
        this.t = t;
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
     * Builder for {@link ColorGradientOptions}.
     */
    public static final class Builder {
        private Boolean repeat;
        private ColorSpace space;
        private List<ColorStop> stops;
        private Double t;

        /**
         * Whether the gradient repeats.
         */
        public Builder repeat(Boolean value) {
            this.repeat = value;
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
         * The gradient stops.
         */
        public Builder stops(List<ColorStop> value) {
            this.stops = value;
            return this;
        }

        /**
         * The sample time.
         */
        public Builder t(Double value) {
            this.t = value;
            return this;
        }

        /**
         * Builds the options.
         *
         * @return the built options
         */
        public ColorGradientOptions build() {
            java.util.Objects.requireNonNull(stops, "stops");
            java.util.Objects.requireNonNull(t, "t");
            return new ColorGradientOptions(this);
        }
    }
}
