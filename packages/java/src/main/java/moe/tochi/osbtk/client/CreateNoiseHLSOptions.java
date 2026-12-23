package moe.tochi.osbtk.client;

import java.util.List;
import java.util.Map;

/**
 * Request to create the `Noise HLS` Noise & Grain effect.
 */
public final class CreateNoiseHLSOptions {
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
     * Noise Phase.
     */
    public final Double noisePhase;
    /**
     * Saturation [range 0..1000].
     */
    public final Double saturation;

    private CreateNoiseHLSOptions(Builder builder) {
        this.grainSize = builder.grainSize;
        this.hue = builder.hue;
        this.lightness = builder.lightness;
        this.noise = builder.noise;
        this.noisePhase = builder.noisePhase;
        this.saturation = builder.saturation;
    }

    /**
     * Creates options for `CreateNoiseHLSOptions` with positional values.
     */
    public CreateNoiseHLSOptions() {
        this.grainSize = null;
        this.hue = null;
        this.lightness = null;
        this.noise = null;
        this.noisePhase = null;
        this.saturation = null;
    }

    /**
     * Creates options for `CreateNoiseHLSOptions` with positional values.
     */
    public CreateNoiseHLSOptions(Long noise) {
        this.grainSize = null;
        this.hue = null;
        this.lightness = null;
        this.noise = noise;
        this.noisePhase = null;
        this.saturation = null;
    }

    /**
     * Creates options for `CreateNoiseHLSOptions` with positional values.
     */
    public CreateNoiseHLSOptions(Long noise, Double hue) {
        this.grainSize = null;
        this.hue = hue;
        this.lightness = null;
        this.noise = noise;
        this.noisePhase = null;
        this.saturation = null;
    }

    /**
     * Creates options for `CreateNoiseHLSOptions` with positional values.
     */
    public CreateNoiseHLSOptions(Long noise, Double hue, Double lightness) {
        this.grainSize = null;
        this.hue = hue;
        this.lightness = lightness;
        this.noise = noise;
        this.noisePhase = null;
        this.saturation = null;
    }

    /**
     * Creates options for `CreateNoiseHLSOptions` with positional values.
     */
    public CreateNoiseHLSOptions(Long noise, Double hue, Double lightness, Double saturation) {
        this.grainSize = null;
        this.hue = hue;
        this.lightness = lightness;
        this.noise = noise;
        this.noisePhase = null;
        this.saturation = saturation;
    }

    /**
     * Creates options for `CreateNoiseHLSOptions` with positional values.
     */
    public CreateNoiseHLSOptions(Long noise, Double hue, Double lightness, Double saturation, Double grainSize) {
        this.grainSize = grainSize;
        this.hue = hue;
        this.lightness = lightness;
        this.noise = noise;
        this.noisePhase = null;
        this.saturation = saturation;
    }

    /**
     * Creates options for `CreateNoiseHLSOptions` with positional values.
     */
    public CreateNoiseHLSOptions(Long noise, Double hue, Double lightness, Double saturation, Double grainSize, Double noisePhase) {
        this.grainSize = grainSize;
        this.hue = hue;
        this.lightness = lightness;
        this.noise = noise;
        this.noisePhase = noisePhase;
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
     * Builder for {@link CreateNoiseHLSOptions}.
     */
    public static final class Builder {
        private Double grainSize;
        private Double hue;
        private Double lightness;
        private Long noise;
        private Double noisePhase;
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
         * Noise Phase.
         */
        public Builder noisePhase(Double value) {
            this.noisePhase = value;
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
        public CreateNoiseHLSOptions build() {
            return new CreateNoiseHLSOptions(this);
        }
    }
}
