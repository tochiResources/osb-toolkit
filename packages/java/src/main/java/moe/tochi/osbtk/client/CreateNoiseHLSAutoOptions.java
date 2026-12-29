package moe.tochi.osbtk.client;

import java.util.List;
import java.util.Map;

/**
 * Request to create the `Noise HLS Auto` Noise & Grain effect.
 */
public final class CreateNoiseHLSAutoOptions {
    /**
     * Grain Size [range 0..100].
     */
    public final Double grainSize;
    /**
     * Hue [range 0..1000].
     */
    public final Double hue;
    /**
     * Lightness [range 0..1000].
     */
    public final Double lightness;
    /**
     * Noise (0: Uniform, 1: Squared, 2: Grain).
     */
    public final Long noise;
    /**
     * Noise Animation Speed [range 0..1000].
     */
    public final Double noiseAnimationSpeed;
    /**
     * Saturation [range 0..1000].
     */
    public final Double saturation;

    private CreateNoiseHLSAutoOptions(Builder builder) {
        this.grainSize = builder.grainSize;
        this.hue = builder.hue;
        this.lightness = builder.lightness;
        this.noise = builder.noise;
        this.noiseAnimationSpeed = builder.noiseAnimationSpeed;
        this.saturation = builder.saturation;
    }

    /**
     * Creates options for `CreateNoiseHLSAutoOptions` with positional values.
     */
    public CreateNoiseHLSAutoOptions() {
        this.grainSize = null;
        this.hue = null;
        this.lightness = null;
        this.noise = null;
        this.noiseAnimationSpeed = null;
        this.saturation = null;
    }

    /**
     * Creates options for `CreateNoiseHLSAutoOptions` with positional values.
     */
    public CreateNoiseHLSAutoOptions(Long noise) {
        this.grainSize = null;
        this.hue = null;
        this.lightness = null;
        this.noise = noise;
        this.noiseAnimationSpeed = null;
        this.saturation = null;
    }

    /**
     * Creates options for `CreateNoiseHLSAutoOptions` with positional values.
     */
    public CreateNoiseHLSAutoOptions(Long noise, Double hue) {
        this.grainSize = null;
        this.hue = hue;
        this.lightness = null;
        this.noise = noise;
        this.noiseAnimationSpeed = null;
        this.saturation = null;
    }

    /**
     * Creates options for `CreateNoiseHLSAutoOptions` with positional values.
     */
    public CreateNoiseHLSAutoOptions(Long noise, Double hue, Double lightness) {
        this.grainSize = null;
        this.hue = hue;
        this.lightness = lightness;
        this.noise = noise;
        this.noiseAnimationSpeed = null;
        this.saturation = null;
    }

    /**
     * Creates options for `CreateNoiseHLSAutoOptions` with positional values.
     */
    public CreateNoiseHLSAutoOptions(Long noise, Double hue, Double lightness, Double saturation) {
        this.grainSize = null;
        this.hue = hue;
        this.lightness = lightness;
        this.noise = noise;
        this.noiseAnimationSpeed = null;
        this.saturation = saturation;
    }

    /**
     * Creates options for `CreateNoiseHLSAutoOptions` with positional values.
     */
    public CreateNoiseHLSAutoOptions(Long noise, Double hue, Double lightness, Double saturation, Double grainSize) {
        this.grainSize = grainSize;
        this.hue = hue;
        this.lightness = lightness;
        this.noise = noise;
        this.noiseAnimationSpeed = null;
        this.saturation = saturation;
    }

    /**
     * Creates options for `CreateNoiseHLSAutoOptions` with positional values.
     */
    public CreateNoiseHLSAutoOptions(Long noise, Double hue, Double lightness, Double saturation, Double grainSize, Double noiseAnimationSpeed) {
        this.grainSize = grainSize;
        this.hue = hue;
        this.lightness = lightness;
        this.noise = noise;
        this.noiseAnimationSpeed = noiseAnimationSpeed;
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
     * Builder for {@link CreateNoiseHLSAutoOptions}.
     */
    public static final class Builder {
        private Double grainSize;
        private Double hue;
        private Double lightness;
        private Long noise;
        private Double noiseAnimationSpeed;
        private Double saturation;

        /**
         * Grain Size [range 0..100].
         */
        public Builder grainSize(Double value) {
            this.grainSize = value;
            return this;
        }

        /**
         * Hue [range 0..1000].
         */
        public Builder hue(Double value) {
            this.hue = value;
            return this;
        }

        /**
         * Lightness [range 0..1000].
         */
        public Builder lightness(Double value) {
            this.lightness = value;
            return this;
        }

        /**
         * Noise (0: Uniform, 1: Squared, 2: Grain).
         */
        public Builder noise(Long value) {
            this.noise = value;
            return this;
        }

        /**
         * Noise Animation Speed [range 0..1000].
         */
        public Builder noiseAnimationSpeed(Double value) {
            this.noiseAnimationSpeed = value;
            return this;
        }

        /**
         * Saturation [range 0..1000].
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
        public CreateNoiseHLSAutoOptions build() {
            return new CreateNoiseHLSAutoOptions(this);
        }
    }
}
