package moe.tochi.osbtk.client;

import java.util.List;
import java.util.Map;

/**
 * Request to create the `Compound Arithmetic` Channel effect.
 */
public final class CreateCompoundArithmeticOptions {
    /**
     * Blend With Original [range 0..100].
     */
    public final Double blendWithOriginal;
    /**
     * Operate On Channels (0: RGB, 1: ARGB, 2: Alpha).
     */
    public final Long operateOnChannels;
    /**
     * Operator (0: Copy, 1: Add, 2: Subtract, 3: Multiply, 4: Difference, 5: And, 6: Or, 7: Xor, 8: Lighten, 9: Darken, 10: Minimum, 11: Maximum, 12: Screen, 13: Overlay, 14: Hard Light).
     */
    public final Long operator;
    /**
     * Overflow Behavior (0: Clip, 1: Wrap, 2: Scale).
     */
    public final Long overflowBehavior;
    /**
     * Second Source Layer.
     */
    public final Integer secondSource;
    /**
     * Stretch Second Source to Fit.
     */
    public final Boolean stretchSecondSourceToFit;

    private CreateCompoundArithmeticOptions(Builder builder) {
        this.blendWithOriginal = builder.blendWithOriginal;
        this.operateOnChannels = builder.operateOnChannels;
        this.operator = builder.operator;
        this.overflowBehavior = builder.overflowBehavior;
        this.secondSource = builder.secondSource;
        this.stretchSecondSourceToFit = builder.stretchSecondSourceToFit;
    }

    /**
     * Creates options for `CreateCompoundArithmeticOptions` with positional values.
     */
    public CreateCompoundArithmeticOptions() {
        this.blendWithOriginal = null;
        this.operateOnChannels = null;
        this.operator = null;
        this.overflowBehavior = null;
        this.secondSource = null;
        this.stretchSecondSourceToFit = null;
    }

    /**
     * Creates options for `CreateCompoundArithmeticOptions` with positional values.
     */
    public CreateCompoundArithmeticOptions(Integer secondSource) {
        this.blendWithOriginal = null;
        this.operateOnChannels = null;
        this.operator = null;
        this.overflowBehavior = null;
        this.secondSource = secondSource;
        this.stretchSecondSourceToFit = null;
    }

    /**
     * Creates options for `CreateCompoundArithmeticOptions` with positional values.
     */
    public CreateCompoundArithmeticOptions(Integer secondSource, Long operator) {
        this.blendWithOriginal = null;
        this.operateOnChannels = null;
        this.operator = operator;
        this.overflowBehavior = null;
        this.secondSource = secondSource;
        this.stretchSecondSourceToFit = null;
    }

    /**
     * Creates options for `CreateCompoundArithmeticOptions` with positional values.
     */
    public CreateCompoundArithmeticOptions(Integer secondSource, Long operator, Long operateOnChannels) {
        this.blendWithOriginal = null;
        this.operateOnChannels = operateOnChannels;
        this.operator = operator;
        this.overflowBehavior = null;
        this.secondSource = secondSource;
        this.stretchSecondSourceToFit = null;
    }

    /**
     * Creates options for `CreateCompoundArithmeticOptions` with positional values.
     */
    public CreateCompoundArithmeticOptions(Integer secondSource, Long operator, Long operateOnChannels, Long overflowBehavior) {
        this.blendWithOriginal = null;
        this.operateOnChannels = operateOnChannels;
        this.operator = operator;
        this.overflowBehavior = overflowBehavior;
        this.secondSource = secondSource;
        this.stretchSecondSourceToFit = null;
    }

    /**
     * Creates options for `CreateCompoundArithmeticOptions` with positional values.
     */
    public CreateCompoundArithmeticOptions(Integer secondSource, Long operator, Long operateOnChannels, Long overflowBehavior, Boolean stretchSecondSourceToFit) {
        this.blendWithOriginal = null;
        this.operateOnChannels = operateOnChannels;
        this.operator = operator;
        this.overflowBehavior = overflowBehavior;
        this.secondSource = secondSource;
        this.stretchSecondSourceToFit = stretchSecondSourceToFit;
    }

    /**
     * Creates options for `CreateCompoundArithmeticOptions` with positional values.
     */
    public CreateCompoundArithmeticOptions(Integer secondSource, Long operator, Long operateOnChannels, Long overflowBehavior, Boolean stretchSecondSourceToFit, Double blendWithOriginal) {
        this.blendWithOriginal = blendWithOriginal;
        this.operateOnChannels = operateOnChannels;
        this.operator = operator;
        this.overflowBehavior = overflowBehavior;
        this.secondSource = secondSource;
        this.stretchSecondSourceToFit = stretchSecondSourceToFit;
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
     * Builder for {@link CreateCompoundArithmeticOptions}.
     */
    public static final class Builder {
        private Double blendWithOriginal;
        private Long operateOnChannels;
        private Long operator;
        private Long overflowBehavior;
        private Integer secondSource;
        private Boolean stretchSecondSourceToFit;

        /**
         * Blend With Original [range 0..100].
         */
        public Builder blendWithOriginal(Double value) {
            this.blendWithOriginal = value;
            return this;
        }

        /**
         * Operate On Channels (0: RGB, 1: ARGB, 2: Alpha).
         */
        public Builder operateOnChannels(Long value) {
            this.operateOnChannels = value;
            return this;
        }

        /**
         * Operator (0: Copy, 1: Add, 2: Subtract, 3: Multiply, 4: Difference, 5: And, 6: Or, 7: Xor, 8: Lighten, 9: Darken, 10: Minimum, 11: Maximum, 12: Screen, 13: Overlay, 14: Hard Light).
         */
        public Builder operator(Long value) {
            this.operator = value;
            return this;
        }

        /**
         * Overflow Behavior (0: Clip, 1: Wrap, 2: Scale).
         */
        public Builder overflowBehavior(Long value) {
            this.overflowBehavior = value;
            return this;
        }

        /**
         * Second Source Layer.
         */
        public Builder secondSource(Integer value) {
            this.secondSource = value;
            return this;
        }

        /**
         * Stretch Second Source to Fit.
         */
        public Builder stretchSecondSourceToFit(Boolean value) {
            this.stretchSecondSourceToFit = value;
            return this;
        }

        /**
         * Builds the options.
         *
         * @return the built options
         */
        public CreateCompoundArithmeticOptions build() {
            return new CreateCompoundArithmeticOptions(this);
        }
    }
}
