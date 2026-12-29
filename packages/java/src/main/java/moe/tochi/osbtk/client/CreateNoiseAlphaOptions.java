package moe.tochi.osbtk.client;

import java.util.List;
import java.util.Map;

/**
 * Request to create the `Noise Alpha` Noise & Grain effect.
 */
public final class CreateNoiseAlphaOptions {
    /**
     * Amount [range 0..100].
     */
    public final Double amount;
    /**
     * Noise (0: Uniform Random, 1: Squared Random, 2: Uniform Animation, 3: Squared Animation).
     */
    public final Long noise;
    /**
     * Cycle [range 1..100].
     */
    public final Double noiseOptionsCycle;
    /**
     * Cycle Noise.
     */
    public final Boolean noiseOptionsCycleNoise;
    /**
     * Noise Phase.
     */
    public final Double noisePhase;
    /**
     * Original Alpha (0: Add, 1: Clamp, 2: Scale, 3: Edges).
     */
    public final Long originalAlpha;
    /**
     * Overflow (0: Clip, 1: Wrap Back, 2: Wrap).
     */
    public final Long overflow;
    /**
     * Random Seed [range 0..100000].
     */
    public final Double randomSeed;

    private CreateNoiseAlphaOptions(Builder builder) {
        this.amount = builder.amount;
        this.noise = builder.noise;
        this.noiseOptionsCycle = builder.noiseOptionsCycle;
        this.noiseOptionsCycleNoise = builder.noiseOptionsCycleNoise;
        this.noisePhase = builder.noisePhase;
        this.originalAlpha = builder.originalAlpha;
        this.overflow = builder.overflow;
        this.randomSeed = builder.randomSeed;
    }

    /**
     * Creates options for `CreateNoiseAlphaOptions` with positional values.
     */
    public CreateNoiseAlphaOptions() {
        this.amount = null;
        this.noise = null;
        this.noiseOptionsCycle = null;
        this.noiseOptionsCycleNoise = null;
        this.noisePhase = null;
        this.originalAlpha = null;
        this.overflow = null;
        this.randomSeed = null;
    }

    /**
     * Creates options for `CreateNoiseAlphaOptions` with positional values.
     */
    public CreateNoiseAlphaOptions(Long noise) {
        this.amount = null;
        this.noise = noise;
        this.noiseOptionsCycle = null;
        this.noiseOptionsCycleNoise = null;
        this.noisePhase = null;
        this.originalAlpha = null;
        this.overflow = null;
        this.randomSeed = null;
    }

    /**
     * Creates options for `CreateNoiseAlphaOptions` with positional values.
     */
    public CreateNoiseAlphaOptions(Long noise, Double amount) {
        this.amount = amount;
        this.noise = noise;
        this.noiseOptionsCycle = null;
        this.noiseOptionsCycleNoise = null;
        this.noisePhase = null;
        this.originalAlpha = null;
        this.overflow = null;
        this.randomSeed = null;
    }

    /**
     * Creates options for `CreateNoiseAlphaOptions` with positional values.
     */
    public CreateNoiseAlphaOptions(Long noise, Double amount, Long originalAlpha) {
        this.amount = amount;
        this.noise = noise;
        this.noiseOptionsCycle = null;
        this.noiseOptionsCycleNoise = null;
        this.noisePhase = null;
        this.originalAlpha = originalAlpha;
        this.overflow = null;
        this.randomSeed = null;
    }

    /**
     * Creates options for `CreateNoiseAlphaOptions` with positional values.
     */
    public CreateNoiseAlphaOptions(Long noise, Double amount, Long originalAlpha, Long overflow) {
        this.amount = amount;
        this.noise = noise;
        this.noiseOptionsCycle = null;
        this.noiseOptionsCycleNoise = null;
        this.noisePhase = null;
        this.originalAlpha = originalAlpha;
        this.overflow = overflow;
        this.randomSeed = null;
    }

    /**
     * Creates options for `CreateNoiseAlphaOptions` with positional values.
     */
    public CreateNoiseAlphaOptions(Long noise, Double amount, Long originalAlpha, Long overflow, Double randomSeed) {
        this.amount = amount;
        this.noise = noise;
        this.noiseOptionsCycle = null;
        this.noiseOptionsCycleNoise = null;
        this.noisePhase = null;
        this.originalAlpha = originalAlpha;
        this.overflow = overflow;
        this.randomSeed = randomSeed;
    }

    /**
     * Creates options for `CreateNoiseAlphaOptions` with positional values.
     */
    public CreateNoiseAlphaOptions(Long noise, Double amount, Long originalAlpha, Long overflow, Double randomSeed, Double noisePhase) {
        this.amount = amount;
        this.noise = noise;
        this.noiseOptionsCycle = null;
        this.noiseOptionsCycleNoise = null;
        this.noisePhase = noisePhase;
        this.originalAlpha = originalAlpha;
        this.overflow = overflow;
        this.randomSeed = randomSeed;
    }

    /**
     * Creates options for `CreateNoiseAlphaOptions` with positional values.
     */
    public CreateNoiseAlphaOptions(Long noise, Double amount, Long originalAlpha, Long overflow, Double randomSeed, Double noisePhase, Boolean noiseOptionsCycleNoise) {
        this.amount = amount;
        this.noise = noise;
        this.noiseOptionsCycle = null;
        this.noiseOptionsCycleNoise = noiseOptionsCycleNoise;
        this.noisePhase = noisePhase;
        this.originalAlpha = originalAlpha;
        this.overflow = overflow;
        this.randomSeed = randomSeed;
    }

    /**
     * Creates options for `CreateNoiseAlphaOptions` with positional values.
     */
    public CreateNoiseAlphaOptions(Long noise, Double amount, Long originalAlpha, Long overflow, Double randomSeed, Double noisePhase, Boolean noiseOptionsCycleNoise, Double noiseOptionsCycle) {
        this.amount = amount;
        this.noise = noise;
        this.noiseOptionsCycle = noiseOptionsCycle;
        this.noiseOptionsCycleNoise = noiseOptionsCycleNoise;
        this.noisePhase = noisePhase;
        this.originalAlpha = originalAlpha;
        this.overflow = overflow;
        this.randomSeed = randomSeed;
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
     * Builder for {@link CreateNoiseAlphaOptions}.
     */
    public static final class Builder {
        private Double amount;
        private Long noise;
        private Double noiseOptionsCycle;
        private Boolean noiseOptionsCycleNoise;
        private Double noisePhase;
        private Long originalAlpha;
        private Long overflow;
        private Double randomSeed;

        /**
         * Amount [range 0..100].
         */
        public Builder amount(Double value) {
            this.amount = value;
            return this;
        }

        /**
         * Noise (0: Uniform Random, 1: Squared Random, 2: Uniform Animation, 3: Squared Animation).
         */
        public Builder noise(Long value) {
            this.noise = value;
            return this;
        }

        /**
         * Cycle [range 1..100].
         */
        public Builder noiseOptionsCycle(Double value) {
            this.noiseOptionsCycle = value;
            return this;
        }

        /**
         * Cycle Noise.
         */
        public Builder noiseOptionsCycleNoise(Boolean value) {
            this.noiseOptionsCycleNoise = value;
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
         * Original Alpha (0: Add, 1: Clamp, 2: Scale, 3: Edges).
         */
        public Builder originalAlpha(Long value) {
            this.originalAlpha = value;
            return this;
        }

        /**
         * Overflow (0: Clip, 1: Wrap Back, 2: Wrap).
         */
        public Builder overflow(Long value) {
            this.overflow = value;
            return this;
        }

        /**
         * Random Seed [range 0..100000].
         */
        public Builder randomSeed(Double value) {
            this.randomSeed = value;
            return this;
        }

        /**
         * Builds the options.
         *
         * @return the built options
         */
        public CreateNoiseAlphaOptions build() {
            return new CreateNoiseAlphaOptions(this);
        }
    }
}
