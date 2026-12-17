package moe.tochi.osbtk.client;

import moe.tochi.osbtk.model.ColorSpace;
import moe.tochi.osbtk.model.ColorStop;
import java.util.List;
import java.util.Map;

/**
 * Build a color keyframe channel by sampling a gradient across a time range.
 */
public final class ColorGradientChannelOptions {
    /**
     * The sample count (default `16`).
     */
    public final Integer count;
    /**
     * The range end.
     */
    public final Double end;
    /**
     * Whether the gradient repeats.
     */
    public final Boolean repeat;
    /**
     * The color space (default `rgb`).
     */
    public final ColorSpace space;
    /**
     * The range start.
     */
    public final Double start;
    /**
     * The gradient stops.
     */
    public final List<ColorStop> stops;

    private ColorGradientChannelOptions(Builder builder) {
        this.count = builder.count;
        this.end = builder.end;
        this.repeat = builder.repeat;
        this.space = builder.space;
        this.start = builder.start;
        this.stops = builder.stops;
    }

    /**
     * Creates options for `ColorGradientChannelOptions` with positional values.
     */
    public ColorGradientChannelOptions(List<ColorStop> stops) {
        java.util.Objects.requireNonNull(stops, "stops");
        this.count = null;
        this.end = null;
        this.repeat = null;
        this.space = null;
        this.start = null;
        this.stops = stops;
    }

    /**
     * Creates options for `ColorGradientChannelOptions` with positional values.
     */
    public ColorGradientChannelOptions(List<ColorStop> stops, Integer count) {
        java.util.Objects.requireNonNull(stops, "stops");
        this.count = count;
        this.end = null;
        this.repeat = null;
        this.space = null;
        this.start = null;
        this.stops = stops;
    }

    /**
     * Creates options for `ColorGradientChannelOptions` with positional values.
     */
    public ColorGradientChannelOptions(List<ColorStop> stops, Integer count, Double end) {
        java.util.Objects.requireNonNull(stops, "stops");
        this.count = count;
        this.end = end;
        this.repeat = null;
        this.space = null;
        this.start = null;
        this.stops = stops;
    }

    /**
     * Creates options for `ColorGradientChannelOptions` with positional values.
     */
    public ColorGradientChannelOptions(List<ColorStop> stops, Integer count, Double end, Boolean repeat) {
        java.util.Objects.requireNonNull(stops, "stops");
        this.count = count;
        this.end = end;
        this.repeat = repeat;
        this.space = null;
        this.start = null;
        this.stops = stops;
    }

    /**
     * Creates options for `ColorGradientChannelOptions` with positional values.
     */
    public ColorGradientChannelOptions(List<ColorStop> stops, Integer count, Double end, Boolean repeat, ColorSpace space) {
        java.util.Objects.requireNonNull(stops, "stops");
        this.count = count;
        this.end = end;
        this.repeat = repeat;
        this.space = space;
        this.start = null;
        this.stops = stops;
    }

    /**
     * Creates options for `ColorGradientChannelOptions` with positional values.
     */
    public ColorGradientChannelOptions(List<ColorStop> stops, Integer count, Double end, Boolean repeat, ColorSpace space, Double start) {
        java.util.Objects.requireNonNull(stops, "stops");
        this.count = count;
        this.end = end;
        this.repeat = repeat;
        this.space = space;
        this.start = start;
        this.stops = stops;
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
     * Builder for {@link ColorGradientChannelOptions}.
     */
    public static final class Builder {
        private Integer count;
        private Double end;
        private Boolean repeat;
        private ColorSpace space;
        private Double start;
        private List<ColorStop> stops;

        /**
         * The sample count (default `16`).
         */
        public Builder count(Integer value) {
            this.count = value;
            return this;
        }

        /**
         * The range end.
         */
        public Builder end(Double value) {
            this.end = value;
            return this;
        }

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
         * The range start.
         */
        public Builder start(Double value) {
            this.start = value;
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
         * Builds the options.
         *
         * @return the built options
         */
        public ColorGradientChannelOptions build() {
            java.util.Objects.requireNonNull(stops, "stops");
            return new ColorGradientChannelOptions(this);
        }
    }
}
