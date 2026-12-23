package moe.tochi.osbtk.client;

import java.util.List;
import java.util.Map;

/**
 * Request to create the `Glass Wipe` Transition effect.
 */
public final class CreateGlassWipeOptions {
    /**
     * Completion [range 0..100].
     */
    public final Double completion;
    /**
     * Displacement Amount [range -100..100].
     */
    public final Double displacementAmount;
    /**
     * Gradient Layer.
     */
    public final Integer gradientLayer;
    /**
     * Layer to Reveal.
     */
    public final Integer layerToReveal;
    /**
     * Softness [range 0..100].
     */
    public final Double softness;

    private CreateGlassWipeOptions(Builder builder) {
        this.completion = builder.completion;
        this.displacementAmount = builder.displacementAmount;
        this.gradientLayer = builder.gradientLayer;
        this.layerToReveal = builder.layerToReveal;
        this.softness = builder.softness;
    }

    /**
     * Creates options for `CreateGlassWipeOptions` with positional values.
     */
    public CreateGlassWipeOptions() {
        this.completion = null;
        this.displacementAmount = null;
        this.gradientLayer = null;
        this.layerToReveal = null;
        this.softness = null;
    }

    /**
     * Creates options for `CreateGlassWipeOptions` with positional values.
     */
    public CreateGlassWipeOptions(Double completion) {
        this.completion = completion;
        this.displacementAmount = null;
        this.gradientLayer = null;
        this.layerToReveal = null;
        this.softness = null;
    }

    /**
     * Creates options for `CreateGlassWipeOptions` with positional values.
     */
    public CreateGlassWipeOptions(Double completion, Integer layerToReveal) {
        this.completion = completion;
        this.displacementAmount = null;
        this.gradientLayer = null;
        this.layerToReveal = layerToReveal;
        this.softness = null;
    }

    /**
     * Creates options for `CreateGlassWipeOptions` with positional values.
     */
    public CreateGlassWipeOptions(Double completion, Integer layerToReveal, Integer gradientLayer) {
        this.completion = completion;
        this.displacementAmount = null;
        this.gradientLayer = gradientLayer;
        this.layerToReveal = layerToReveal;
        this.softness = null;
    }

    /**
     * Creates options for `CreateGlassWipeOptions` with positional values.
     */
    public CreateGlassWipeOptions(Double completion, Integer layerToReveal, Integer gradientLayer, Double softness) {
        this.completion = completion;
        this.displacementAmount = null;
        this.gradientLayer = gradientLayer;
        this.layerToReveal = layerToReveal;
        this.softness = softness;
    }

    /**
     * Creates options for `CreateGlassWipeOptions` with positional values.
     */
    public CreateGlassWipeOptions(Double completion, Integer layerToReveal, Integer gradientLayer, Double softness, Double displacementAmount) {
        this.completion = completion;
        this.displacementAmount = displacementAmount;
        this.gradientLayer = gradientLayer;
        this.layerToReveal = layerToReveal;
        this.softness = softness;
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
     * Builder for {@link CreateGlassWipeOptions}.
     */
    public static final class Builder {
        private Double completion;
        private Double displacementAmount;
        private Integer gradientLayer;
        private Integer layerToReveal;
        private Double softness;

        /**
         * Completion [range 0..100].
         */
        public Builder completion(Double value) {
            this.completion = value;
            return this;
        }

        /**
         * Displacement Amount [range -100..100].
         */
        public Builder displacementAmount(Double value) {
            this.displacementAmount = value;
            return this;
        }

        /**
         * Gradient Layer.
         */
        public Builder gradientLayer(Integer value) {
            this.gradientLayer = value;
            return this;
        }

        /**
         * Layer to Reveal.
         */
        public Builder layerToReveal(Integer value) {
            this.layerToReveal = value;
            return this;
        }

        /**
         * Softness [range 0..100].
         */
        public Builder softness(Double value) {
            this.softness = value;
            return this;
        }

        /**
         * Builds the options.
         *
         * @return the built options
         */
        public CreateGlassWipeOptions build() {
            return new CreateGlassWipeOptions(this);
        }
    }
}
