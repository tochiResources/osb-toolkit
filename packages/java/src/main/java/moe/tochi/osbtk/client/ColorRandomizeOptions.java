package moe.tochi.osbtk.client;

import moe.tochi.osbtk.model.Color4;
import java.util.List;

/**
 * Jitter a color's components within seeded per-component ranges in the chosen space.
 */
public final class ColorRandomizeOptions {
    /**
     * The input color.
     */
    public final Color4 color;
    /**
     * The maximum component offset.
     */
    public final List<Double> max;
    /**
     * The minimum component offset.
     */
    public final List<Double> min;
    /**
     * The deterministic randomization seed.
     */
    public final Long seed;
    /**
     * The color space (default `rgb`).
     */
    public final String space;

    private ColorRandomizeOptions(Builder builder) {
        this.color = builder.color;
        this.max = builder.max;
        this.min = builder.min;
        this.seed = builder.seed;
        this.space = builder.space;
    }

    /**
     * Creates options for `ColorRandomizeOptions` with positional values.
     */
    public ColorRandomizeOptions(Color4 color) {
        java.util.Objects.requireNonNull(color, "color");
        this.color = color;
        this.max = null;
        this.min = null;
        this.seed = null;
        this.space = null;
    }

    /**
     * Creates options for `ColorRandomizeOptions` with positional values.
     */
    public ColorRandomizeOptions(Color4 color, List<Double> max) {
        java.util.Objects.requireNonNull(color, "color");
        this.color = color;
        this.max = max;
        this.min = null;
        this.seed = null;
        this.space = null;
    }

    /**
     * Creates options for `ColorRandomizeOptions` with positional values.
     */
    public ColorRandomizeOptions(Color4 color, List<Double> max, List<Double> min) {
        java.util.Objects.requireNonNull(color, "color");
        this.color = color;
        this.max = max;
        this.min = min;
        this.seed = null;
        this.space = null;
    }

    /**
     * Creates options for `ColorRandomizeOptions` with positional values.
     */
    public ColorRandomizeOptions(Color4 color, List<Double> max, List<Double> min, Long seed) {
        java.util.Objects.requireNonNull(color, "color");
        this.color = color;
        this.max = max;
        this.min = min;
        this.seed = seed;
        this.space = null;
    }

    /**
     * Creates options for `ColorRandomizeOptions` with positional values.
     */
    public ColorRandomizeOptions(Color4 color, List<Double> max, List<Double> min, Long seed, String space) {
        java.util.Objects.requireNonNull(color, "color");
        this.color = color;
        this.max = max;
        this.min = min;
        this.seed = seed;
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
     * Builder for {@link ColorRandomizeOptions}.
     */
    public static final class Builder {
        private Color4 color;
        private List<Double> max;
        private List<Double> min;
        private Long seed;
        private String space;

        /**
         * The input color.
         */
        public Builder color(Color4 value) {
            this.color = value;
            return this;
        }

        /**
         * The maximum component offset.
         */
        public Builder max(List<Double> value) {
            this.max = value;
            return this;
        }

        /**
         * The minimum component offset.
         */
        public Builder min(List<Double> value) {
            this.min = value;
            return this;
        }

        /**
         * The deterministic randomization seed.
         */
        public Builder seed(Long value) {
            this.seed = value;
            return this;
        }

        /**
         * The color space (default `rgb`).
         */
        public Builder space(String value) {
            this.space = value;
            return this;
        }

        /**
         * Builds the options.
         *
         * @return the built options
         */
        public ColorRandomizeOptions build() {
            java.util.Objects.requireNonNull(color, "color");
            return new ColorRandomizeOptions(this);
        }
    }
}
