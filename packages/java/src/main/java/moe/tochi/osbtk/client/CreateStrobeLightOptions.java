package moe.tochi.osbtk.client;

import moe.tochi.osbtk.model.Color4;
import java.util.List;
import java.util.Map;

/**
 * Request to create the `Strobe Light` Stylize effect.
 */
public final class CreateStrobeLightOptions {
    /**
     * Blend With Original [range 0..100].
     */
    public final Double blendWithOriginal;
    /**
     * Random Seed [range 0..100000].
     */
    public final Double randomSeed;
    /**
     * Random Strobe Probability [range 0..100].
     */
    public final Double randomStrobeProbability;
    /**
     * Strobe (0: Operates On Color Only, 1: Makes Layer Transparent).
     */
    public final Long strobe;
    /**
     * Strobe Color.
     */
    public final Color4 strobeColor;
    /**
     * Strobe Duration (secs) [range 0..30].
     */
    public final Double strobeDuration;
    /**
     * Strobe Operator (0: Copy, 1: Add, 2: Subtract, 3: Multiply, 4: Difference, 5: Screen, 6: Lighten, 7: Darken).
     */
    public final Long strobeOperator;
    /**
     * Strobe Period (secs) [range 0..30].
     */
    public final Double strobePeriod;

    private CreateStrobeLightOptions(Builder builder) {
        this.blendWithOriginal = builder.blendWithOriginal;
        this.randomSeed = builder.randomSeed;
        this.randomStrobeProbability = builder.randomStrobeProbability;
        this.strobe = builder.strobe;
        this.strobeColor = builder.strobeColor;
        this.strobeDuration = builder.strobeDuration;
        this.strobeOperator = builder.strobeOperator;
        this.strobePeriod = builder.strobePeriod;
    }

    /**
     * Creates options for `CreateStrobeLightOptions` with positional values.
     */
    public CreateStrobeLightOptions() {
        this.blendWithOriginal = null;
        this.randomSeed = null;
        this.randomStrobeProbability = null;
        this.strobe = null;
        this.strobeColor = null;
        this.strobeDuration = null;
        this.strobeOperator = null;
        this.strobePeriod = null;
    }

    /**
     * Creates options for `CreateStrobeLightOptions` with positional values.
     */
    public CreateStrobeLightOptions(Color4 strobeColor) {
        this.blendWithOriginal = null;
        this.randomSeed = null;
        this.randomStrobeProbability = null;
        this.strobe = null;
        this.strobeColor = strobeColor;
        this.strobeDuration = null;
        this.strobeOperator = null;
        this.strobePeriod = null;
    }

    /**
     * Creates options for `CreateStrobeLightOptions` with positional values.
     */
    public CreateStrobeLightOptions(Color4 strobeColor, Double blendWithOriginal) {
        this.blendWithOriginal = blendWithOriginal;
        this.randomSeed = null;
        this.randomStrobeProbability = null;
        this.strobe = null;
        this.strobeColor = strobeColor;
        this.strobeDuration = null;
        this.strobeOperator = null;
        this.strobePeriod = null;
    }

    /**
     * Creates options for `CreateStrobeLightOptions` with positional values.
     */
    public CreateStrobeLightOptions(Color4 strobeColor, Double blendWithOriginal, Double strobeDuration) {
        this.blendWithOriginal = blendWithOriginal;
        this.randomSeed = null;
        this.randomStrobeProbability = null;
        this.strobe = null;
        this.strobeColor = strobeColor;
        this.strobeDuration = strobeDuration;
        this.strobeOperator = null;
        this.strobePeriod = null;
    }

    /**
     * Creates options for `CreateStrobeLightOptions` with positional values.
     */
    public CreateStrobeLightOptions(Color4 strobeColor, Double blendWithOriginal, Double strobeDuration, Double strobePeriod) {
        this.blendWithOriginal = blendWithOriginal;
        this.randomSeed = null;
        this.randomStrobeProbability = null;
        this.strobe = null;
        this.strobeColor = strobeColor;
        this.strobeDuration = strobeDuration;
        this.strobeOperator = null;
        this.strobePeriod = strobePeriod;
    }

    /**
     * Creates options for `CreateStrobeLightOptions` with positional values.
     */
    public CreateStrobeLightOptions(Color4 strobeColor, Double blendWithOriginal, Double strobeDuration, Double strobePeriod, Double randomStrobeProbability) {
        this.blendWithOriginal = blendWithOriginal;
        this.randomSeed = null;
        this.randomStrobeProbability = randomStrobeProbability;
        this.strobe = null;
        this.strobeColor = strobeColor;
        this.strobeDuration = strobeDuration;
        this.strobeOperator = null;
        this.strobePeriod = strobePeriod;
    }

    /**
     * Creates options for `CreateStrobeLightOptions` with positional values.
     */
    public CreateStrobeLightOptions(Color4 strobeColor, Double blendWithOriginal, Double strobeDuration, Double strobePeriod, Double randomStrobeProbability, Long strobe) {
        this.blendWithOriginal = blendWithOriginal;
        this.randomSeed = null;
        this.randomStrobeProbability = randomStrobeProbability;
        this.strobe = strobe;
        this.strobeColor = strobeColor;
        this.strobeDuration = strobeDuration;
        this.strobeOperator = null;
        this.strobePeriod = strobePeriod;
    }

    /**
     * Creates options for `CreateStrobeLightOptions` with positional values.
     */
    public CreateStrobeLightOptions(Color4 strobeColor, Double blendWithOriginal, Double strobeDuration, Double strobePeriod, Double randomStrobeProbability, Long strobe, Long strobeOperator) {
        this.blendWithOriginal = blendWithOriginal;
        this.randomSeed = null;
        this.randomStrobeProbability = randomStrobeProbability;
        this.strobe = strobe;
        this.strobeColor = strobeColor;
        this.strobeDuration = strobeDuration;
        this.strobeOperator = strobeOperator;
        this.strobePeriod = strobePeriod;
    }

    /**
     * Creates options for `CreateStrobeLightOptions` with positional values.
     */
    public CreateStrobeLightOptions(Color4 strobeColor, Double blendWithOriginal, Double strobeDuration, Double strobePeriod, Double randomStrobeProbability, Long strobe, Long strobeOperator, Double randomSeed) {
        this.blendWithOriginal = blendWithOriginal;
        this.randomSeed = randomSeed;
        this.randomStrobeProbability = randomStrobeProbability;
        this.strobe = strobe;
        this.strobeColor = strobeColor;
        this.strobeDuration = strobeDuration;
        this.strobeOperator = strobeOperator;
        this.strobePeriod = strobePeriod;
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
     * Builder for {@link CreateStrobeLightOptions}.
     */
    public static final class Builder {
        private Double blendWithOriginal;
        private Double randomSeed;
        private Double randomStrobeProbability;
        private Long strobe;
        private Color4 strobeColor;
        private Double strobeDuration;
        private Long strobeOperator;
        private Double strobePeriod;

        /**
         * Blend With Original [range 0..100].
         */
        public Builder blendWithOriginal(Double value) {
            this.blendWithOriginal = value;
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
         * Random Strobe Probability [range 0..100].
         */
        public Builder randomStrobeProbability(Double value) {
            this.randomStrobeProbability = value;
            return this;
        }

        /**
         * Strobe (0: Operates On Color Only, 1: Makes Layer Transparent).
         */
        public Builder strobe(Long value) {
            this.strobe = value;
            return this;
        }

        /**
         * Strobe Color.
         */
        public Builder strobeColor(Color4 value) {
            this.strobeColor = value;
            return this;
        }

        /**
         * Strobe Duration (secs) [range 0..30].
         */
        public Builder strobeDuration(Double value) {
            this.strobeDuration = value;
            return this;
        }

        /**
         * Strobe Operator (0: Copy, 1: Add, 2: Subtract, 3: Multiply, 4: Difference, 5: Screen, 6: Lighten, 7: Darken).
         */
        public Builder strobeOperator(Long value) {
            this.strobeOperator = value;
            return this;
        }

        /**
         * Strobe Period (secs) [range 0..30].
         */
        public Builder strobePeriod(Double value) {
            this.strobePeriod = value;
            return this;
        }

        /**
         * Builds the options.
         *
         * @return the built options
         */
        public CreateStrobeLightOptions build() {
            return new CreateStrobeLightOptions(this);
        }
    }
}
