package moe.tochi.osbtk.client;

import java.util.List;
import java.util.Map;

/**
 * Request to create the `Temporal Blend` Time effect.
 */
public final class CreateTemporalBlendOptions {
    /**
     * Backward Steps [range 0..45].
     */
    public final Double backwardSteps;
    /**
     * Forward Steps [range 0..45].
     */
    public final Double forwardSteps;
    /**
     * Native Motion Blur (0: Off, 1: On).
     */
    public final Long nativeMotionBlur;

    private CreateTemporalBlendOptions(Builder builder) {
        this.backwardSteps = builder.backwardSteps;
        this.forwardSteps = builder.forwardSteps;
        this.nativeMotionBlur = builder.nativeMotionBlur;
    }

    /**
     * Creates options for `CreateTemporalBlendOptions` with positional values.
     */
    public CreateTemporalBlendOptions() {
        this.backwardSteps = null;
        this.forwardSteps = null;
        this.nativeMotionBlur = null;
    }

    /**
     * Creates options for `CreateTemporalBlendOptions` with positional values.
     */
    public CreateTemporalBlendOptions(Double forwardSteps) {
        this.backwardSteps = null;
        this.forwardSteps = forwardSteps;
        this.nativeMotionBlur = null;
    }

    /**
     * Creates options for `CreateTemporalBlendOptions` with positional values.
     */
    public CreateTemporalBlendOptions(Double forwardSteps, Double backwardSteps) {
        this.backwardSteps = backwardSteps;
        this.forwardSteps = forwardSteps;
        this.nativeMotionBlur = null;
    }

    /**
     * Creates options for `CreateTemporalBlendOptions` with positional values.
     */
    public CreateTemporalBlendOptions(Double forwardSteps, Double backwardSteps, Long nativeMotionBlur) {
        this.backwardSteps = backwardSteps;
        this.forwardSteps = forwardSteps;
        this.nativeMotionBlur = nativeMotionBlur;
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
     * Builder for {@link CreateTemporalBlendOptions}.
     */
    public static final class Builder {
        private Double backwardSteps;
        private Double forwardSteps;
        private Long nativeMotionBlur;

        /**
         * Backward Steps [range 0..45].
         */
        public Builder backwardSteps(Double value) {
            this.backwardSteps = value;
            return this;
        }

        /**
         * Forward Steps [range 0..45].
         */
        public Builder forwardSteps(Double value) {
            this.forwardSteps = value;
            return this;
        }

        /**
         * Native Motion Blur (0: Off, 1: On).
         */
        public Builder nativeMotionBlur(Long value) {
            this.nativeMotionBlur = value;
            return this;
        }

        /**
         * Builds the options.
         *
         * @return the built options
         */
        public CreateTemporalBlendOptions build() {
            return new CreateTemporalBlendOptions(this);
        }
    }
}
