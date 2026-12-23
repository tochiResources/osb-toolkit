package moe.tochi.osbtk.client;

import moe.tochi.osbtk.model.Vector2;
import java.util.List;
import java.util.Map;

/**
 * Request to create the `Curl Noise` Noise & Grain effect.
 */
public final class CreateCurlNoiseOptions {
    /**
     * Complexity [range 1..20].
     */
    public final Double complexity;
    /**
     * Displacement Amount [range -1000..1000].
     */
    public final Double displacementAmount;
    /**
     * Edge Behavior (0: Clamp, 1: Wrap).
     */
    public final Long edgeBehavior;
    /**
     * Evolution.
     */
    public final Double evolution;
    /**
     * Offset Turbulence.
     */
    public final Vector2 offset;
    /**
     * Random Seed [range 0..100000].
     */
    public final Double randomSeed;
    /**
     * Rotation.
     */
    public final Double rotation;
    /**
     * Scale [range 1..10000].
     */
    public final Double scale;
    /**
     * Flow Steps [range 1..16].
     */
    public final Double steps;
    /**
     * View (0: Final Output, 1: Flow Field).
     */
    public final Long view;

    private CreateCurlNoiseOptions(Builder builder) {
        this.complexity = builder.complexity;
        this.displacementAmount = builder.displacementAmount;
        this.edgeBehavior = builder.edgeBehavior;
        this.evolution = builder.evolution;
        this.offset = builder.offset;
        this.randomSeed = builder.randomSeed;
        this.rotation = builder.rotation;
        this.scale = builder.scale;
        this.steps = builder.steps;
        this.view = builder.view;
    }

    /**
     * Creates options for `CreateCurlNoiseOptions` with positional values.
     */
    public CreateCurlNoiseOptions() {
        this.complexity = null;
        this.displacementAmount = null;
        this.edgeBehavior = null;
        this.evolution = null;
        this.offset = null;
        this.randomSeed = null;
        this.rotation = null;
        this.scale = null;
        this.steps = null;
        this.view = null;
    }

    /**
     * Creates options for `CreateCurlNoiseOptions` with positional values.
     */
    public CreateCurlNoiseOptions(Long view) {
        this.complexity = null;
        this.displacementAmount = null;
        this.edgeBehavior = null;
        this.evolution = null;
        this.offset = null;
        this.randomSeed = null;
        this.rotation = null;
        this.scale = null;
        this.steps = null;
        this.view = view;
    }

    /**
     * Creates options for `CreateCurlNoiseOptions` with positional values.
     */
    public CreateCurlNoiseOptions(Long view, Double displacementAmount) {
        this.complexity = null;
        this.displacementAmount = displacementAmount;
        this.edgeBehavior = null;
        this.evolution = null;
        this.offset = null;
        this.randomSeed = null;
        this.rotation = null;
        this.scale = null;
        this.steps = null;
        this.view = view;
    }

    /**
     * Creates options for `CreateCurlNoiseOptions` with positional values.
     */
    public CreateCurlNoiseOptions(Long view, Double displacementAmount, Double scale) {
        this.complexity = null;
        this.displacementAmount = displacementAmount;
        this.edgeBehavior = null;
        this.evolution = null;
        this.offset = null;
        this.randomSeed = null;
        this.rotation = null;
        this.scale = scale;
        this.steps = null;
        this.view = view;
    }

    /**
     * Creates options for `CreateCurlNoiseOptions` with positional values.
     */
    public CreateCurlNoiseOptions(Long view, Double displacementAmount, Double scale, Double rotation) {
        this.complexity = null;
        this.displacementAmount = displacementAmount;
        this.edgeBehavior = null;
        this.evolution = null;
        this.offset = null;
        this.randomSeed = null;
        this.rotation = rotation;
        this.scale = scale;
        this.steps = null;
        this.view = view;
    }

    /**
     * Creates options for `CreateCurlNoiseOptions` with positional values.
     */
    public CreateCurlNoiseOptions(Long view, Double displacementAmount, Double scale, Double rotation, Vector2 offset) {
        this.complexity = null;
        this.displacementAmount = displacementAmount;
        this.edgeBehavior = null;
        this.evolution = null;
        this.offset = offset;
        this.randomSeed = null;
        this.rotation = rotation;
        this.scale = scale;
        this.steps = null;
        this.view = view;
    }

    /**
     * Creates options for `CreateCurlNoiseOptions` with positional values.
     */
    public CreateCurlNoiseOptions(Long view, Double displacementAmount, Double scale, Double rotation, Vector2 offset, Double complexity) {
        this.complexity = complexity;
        this.displacementAmount = displacementAmount;
        this.edgeBehavior = null;
        this.evolution = null;
        this.offset = offset;
        this.randomSeed = null;
        this.rotation = rotation;
        this.scale = scale;
        this.steps = null;
        this.view = view;
    }

    /**
     * Creates options for `CreateCurlNoiseOptions` with positional values.
     */
    public CreateCurlNoiseOptions(Long view, Double displacementAmount, Double scale, Double rotation, Vector2 offset, Double complexity, Double evolution) {
        this.complexity = complexity;
        this.displacementAmount = displacementAmount;
        this.edgeBehavior = null;
        this.evolution = evolution;
        this.offset = offset;
        this.randomSeed = null;
        this.rotation = rotation;
        this.scale = scale;
        this.steps = null;
        this.view = view;
    }

    /**
     * Creates options for `CreateCurlNoiseOptions` with positional values.
     */
    public CreateCurlNoiseOptions(Long view, Double displacementAmount, Double scale, Double rotation, Vector2 offset, Double complexity, Double evolution, Double steps) {
        this.complexity = complexity;
        this.displacementAmount = displacementAmount;
        this.edgeBehavior = null;
        this.evolution = evolution;
        this.offset = offset;
        this.randomSeed = null;
        this.rotation = rotation;
        this.scale = scale;
        this.steps = steps;
        this.view = view;
    }

    /**
     * Creates options for `CreateCurlNoiseOptions` with positional values.
     */
    public CreateCurlNoiseOptions(Long view, Double displacementAmount, Double scale, Double rotation, Vector2 offset, Double complexity, Double evolution, Double steps, Long edgeBehavior) {
        this.complexity = complexity;
        this.displacementAmount = displacementAmount;
        this.edgeBehavior = edgeBehavior;
        this.evolution = evolution;
        this.offset = offset;
        this.randomSeed = null;
        this.rotation = rotation;
        this.scale = scale;
        this.steps = steps;
        this.view = view;
    }

    /**
     * Creates options for `CreateCurlNoiseOptions` with positional values.
     */
    public CreateCurlNoiseOptions(Long view, Double displacementAmount, Double scale, Double rotation, Vector2 offset, Double complexity, Double evolution, Double steps, Long edgeBehavior, Double randomSeed) {
        this.complexity = complexity;
        this.displacementAmount = displacementAmount;
        this.edgeBehavior = edgeBehavior;
        this.evolution = evolution;
        this.offset = offset;
        this.randomSeed = randomSeed;
        this.rotation = rotation;
        this.scale = scale;
        this.steps = steps;
        this.view = view;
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
     * Builder for {@link CreateCurlNoiseOptions}.
     */
    public static final class Builder {
        private Double complexity;
        private Double displacementAmount;
        private Long edgeBehavior;
        private Double evolution;
        private Vector2 offset;
        private Double randomSeed;
        private Double rotation;
        private Double scale;
        private Double steps;
        private Long view;

        /**
         * Complexity [range 1..20].
         */
        public Builder complexity(Double value) {
            this.complexity = value;
            return this;
        }

        /**
         * Displacement Amount [range -1000..1000].
         */
        public Builder displacementAmount(Double value) {
            this.displacementAmount = value;
            return this;
        }

        /**
         * Edge Behavior (0: Clamp, 1: Wrap).
         */
        public Builder edgeBehavior(Long value) {
            this.edgeBehavior = value;
            return this;
        }

        /**
         * Evolution.
         */
        public Builder evolution(Double value) {
            this.evolution = value;
            return this;
        }

        /**
         * Offset Turbulence.
         */
        public Builder offset(Vector2 value) {
            this.offset = value;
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
         * Rotation.
         */
        public Builder rotation(Double value) {
            this.rotation = value;
            return this;
        }

        /**
         * Scale [range 1..10000].
         */
        public Builder scale(Double value) {
            this.scale = value;
            return this;
        }

        /**
         * Flow Steps [range 1..16].
         */
        public Builder steps(Double value) {
            this.steps = value;
            return this;
        }

        /**
         * View (0: Final Output, 1: Flow Field).
         */
        public Builder view(Long value) {
            this.view = value;
            return this;
        }

        /**
         * Builds the options.
         *
         * @return the built options
         */
        public CreateCurlNoiseOptions build() {
            return new CreateCurlNoiseOptions(this);
        }
    }
}
