package moe.tochi.osbtk.client;

import java.util.List;
import java.util.Map;

/**
 * Request to create the `Gradient Wipe` Transition effect.
 */
public final class CreateGradientWipeOptions {
    /**
     * Transition Completion [range 0..100].
     */
    public final Double completion;
    /**
     * Gradient Layer.
     */
    public final Integer gradientLayer;
    /**
     * Gradient Placement (0: Tile Gradient, 1: Center Gradient, 2: Stretch Gradient to Fit).
     */
    public final Long gradientPlacement;
    /**
     * Invert Gradient.
     */
    public final Boolean invert;
    /**
     * Transition Softness [range 0..100].
     */
    public final Double softness;

    private CreateGradientWipeOptions(Builder builder) {
        this.completion = builder.completion;
        this.gradientLayer = builder.gradientLayer;
        this.gradientPlacement = builder.gradientPlacement;
        this.invert = builder.invert;
        this.softness = builder.softness;
    }

    /**
     * Creates options for `CreateGradientWipeOptions` with positional values.
     */
    public CreateGradientWipeOptions() {
        this.completion = null;
        this.gradientLayer = null;
        this.gradientPlacement = null;
        this.invert = null;
        this.softness = null;
    }

    /**
     * Creates options for `CreateGradientWipeOptions` with positional values.
     */
    public CreateGradientWipeOptions(Double completion) {
        this.completion = completion;
        this.gradientLayer = null;
        this.gradientPlacement = null;
        this.invert = null;
        this.softness = null;
    }

    /**
     * Creates options for `CreateGradientWipeOptions` with positional values.
     */
    public CreateGradientWipeOptions(Double completion, Double softness) {
        this.completion = completion;
        this.gradientLayer = null;
        this.gradientPlacement = null;
        this.invert = null;
        this.softness = softness;
    }

    /**
     * Creates options for `CreateGradientWipeOptions` with positional values.
     */
    public CreateGradientWipeOptions(Double completion, Double softness, Integer gradientLayer) {
        this.completion = completion;
        this.gradientLayer = gradientLayer;
        this.gradientPlacement = null;
        this.invert = null;
        this.softness = softness;
    }

    /**
     * Creates options for `CreateGradientWipeOptions` with positional values.
     */
    public CreateGradientWipeOptions(Double completion, Double softness, Integer gradientLayer, Long gradientPlacement) {
        this.completion = completion;
        this.gradientLayer = gradientLayer;
        this.gradientPlacement = gradientPlacement;
        this.invert = null;
        this.softness = softness;
    }

    /**
     * Creates options for `CreateGradientWipeOptions` with positional values.
     */
    public CreateGradientWipeOptions(Double completion, Double softness, Integer gradientLayer, Long gradientPlacement, Boolean invert) {
        this.completion = completion;
        this.gradientLayer = gradientLayer;
        this.gradientPlacement = gradientPlacement;
        this.invert = invert;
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
     * Builder for {@link CreateGradientWipeOptions}.
     */
    public static final class Builder {
        private Double completion;
        private Integer gradientLayer;
        private Long gradientPlacement;
        private Boolean invert;
        private Double softness;

        /**
         * Transition Completion [range 0..100].
         */
        public Builder completion(Double value) {
            this.completion = value;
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
         * Gradient Placement (0: Tile Gradient, 1: Center Gradient, 2: Stretch Gradient to Fit).
         */
        public Builder gradientPlacement(Long value) {
            this.gradientPlacement = value;
            return this;
        }

        /**
         * Invert Gradient.
         */
        public Builder invert(Boolean value) {
            this.invert = value;
            return this;
        }

        /**
         * Transition Softness [range 0..100].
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
        public CreateGradientWipeOptions build() {
            return new CreateGradientWipeOptions(this);
        }
    }
}
