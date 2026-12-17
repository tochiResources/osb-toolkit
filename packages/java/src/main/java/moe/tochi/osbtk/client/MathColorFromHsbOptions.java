package moe.tochi.osbtk.client;

import java.util.List;
import java.util.Map;

/**
 * Build a color from hue/saturation/brightness/alpha components.
 */
public final class MathColorFromHsbOptions {
    /**
     * The alpha.
     */
    public final Double alpha;
    /**
     * The brightness.
     */
    public final Double brightness;
    /**
     * The hue in turns.
     */
    public final Double hue;
    /**
     * The saturation.
     */
    public final Double saturation;

    private MathColorFromHsbOptions(Builder builder) {
        this.alpha = builder.alpha;
        this.brightness = builder.brightness;
        this.hue = builder.hue;
        this.saturation = builder.saturation;
    }

    /**
     * Creates options for `MathColorFromHsbOptions` with positional values.
     */
    public MathColorFromHsbOptions(Double hue, Double saturation, Double brightness, Double alpha) {
        java.util.Objects.requireNonNull(hue, "hue");
        java.util.Objects.requireNonNull(saturation, "saturation");
        java.util.Objects.requireNonNull(brightness, "brightness");
        java.util.Objects.requireNonNull(alpha, "alpha");
        this.alpha = alpha;
        this.brightness = brightness;
        this.hue = hue;
        this.saturation = saturation;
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
     * Builder for {@link MathColorFromHsbOptions}.
     */
    public static final class Builder {
        private Double alpha;
        private Double brightness;
        private Double hue;
        private Double saturation;

        /**
         * The alpha.
         */
        public Builder alpha(Double value) {
            this.alpha = value;
            return this;
        }

        /**
         * The brightness.
         */
        public Builder brightness(Double value) {
            this.brightness = value;
            return this;
        }

        /**
         * The hue in turns.
         */
        public Builder hue(Double value) {
            this.hue = value;
            return this;
        }

        /**
         * The saturation.
         */
        public Builder saturation(Double value) {
            this.saturation = value;
            return this;
        }

        /**
         * Builds the options.
         *
         * @return the built options
         */
        public MathColorFromHsbOptions build() {
            java.util.Objects.requireNonNull(alpha, "alpha");
            java.util.Objects.requireNonNull(brightness, "brightness");
            java.util.Objects.requireNonNull(hue, "hue");
            java.util.Objects.requireNonNull(saturation, "saturation");
            return new MathColorFromHsbOptions(this);
        }
    }
}
