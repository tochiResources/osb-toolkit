package moe.tochi.osbtk.client;

import moe.tochi.osbtk.model.EasingBake;
import moe.tochi.osbtk.model.MotionSmoothing;
import moe.tochi.osbtk.model.SamplingAlgorithm;
import moe.tochi.osbtk.model.ScaleVecSampling;
import java.util.List;
import java.util.Map;

/**
 * Create or configure the sampling of generated `scaleVec` commands.
 */
public final class SamplingScaleVecOptions {
    /**
     * The reduction algorithm.
     */
    public final SamplingAlgorithm algorithm;
    /**
     * Decimal places each value is rounded to.
     */
    public final Integer decimals;
    /**
     * Converts easings into sampled linear commands (disabled by default).
     */
    public final EasingBake easingBake;
    /**
     * Milliseconds before the last keyframe kept as sampled (not reduced).
     */
    public final Double endThreshold;
    /**
     * A sampling value to start from; the other fields override it.
     */
    public final ScaleVecSampling sampling;
    /**
     * Removes jitter before reducing (inherits the sampling default; off by default).
     */
    public final MotionSmoothing smoothing;
    /**
     * Milliseconds from the first keyframe kept as sampled (not reduced).
     */
    public final Double startThreshold;
    /**
     * Milliseconds at the start of the command set kept as sampled (not
     * reduced); sets both thresholds when `startThreshold`/`endThreshold`
     * are unset.
     */
    public final Double threshold;
    /**
     * The sample step in milliseconds.
     */
    public final Double timeStep;
    /**
     * The largest error a reduced command may have, in this kind's units.
     */
    public final Double tolerance;

    private SamplingScaleVecOptions(Builder builder) {
        this.algorithm = builder.algorithm;
        this.decimals = builder.decimals;
        this.easingBake = builder.easingBake;
        this.endThreshold = builder.endThreshold;
        this.sampling = builder.sampling;
        this.smoothing = builder.smoothing;
        this.startThreshold = builder.startThreshold;
        this.threshold = builder.threshold;
        this.timeStep = builder.timeStep;
        this.tolerance = builder.tolerance;
    }

    /**
     * Creates options for `SamplingScaleVecOptions` with positional values.
     */
    public SamplingScaleVecOptions() {
        this.algorithm = null;
        this.decimals = null;
        this.easingBake = null;
        this.endThreshold = null;
        this.sampling = null;
        this.smoothing = null;
        this.startThreshold = null;
        this.threshold = null;
        this.timeStep = null;
        this.tolerance = null;
    }

    /**
     * Creates options for `SamplingScaleVecOptions` with positional values.
     */
    public SamplingScaleVecOptions(SamplingAlgorithm algorithm) {
        this.algorithm = algorithm;
        this.decimals = null;
        this.easingBake = null;
        this.endThreshold = null;
        this.sampling = null;
        this.smoothing = null;
        this.startThreshold = null;
        this.threshold = null;
        this.timeStep = null;
        this.tolerance = null;
    }

    /**
     * Creates options for `SamplingScaleVecOptions` with positional values.
     */
    public SamplingScaleVecOptions(SamplingAlgorithm algorithm, Double tolerance) {
        this.algorithm = algorithm;
        this.decimals = null;
        this.easingBake = null;
        this.endThreshold = null;
        this.sampling = null;
        this.smoothing = null;
        this.startThreshold = null;
        this.threshold = null;
        this.timeStep = null;
        this.tolerance = tolerance;
    }

    /**
     * Creates options for `SamplingScaleVecOptions` with positional values.
     */
    public SamplingScaleVecOptions(SamplingAlgorithm algorithm, Double tolerance, Double timeStep) {
        this.algorithm = algorithm;
        this.decimals = null;
        this.easingBake = null;
        this.endThreshold = null;
        this.sampling = null;
        this.smoothing = null;
        this.startThreshold = null;
        this.threshold = null;
        this.timeStep = timeStep;
        this.tolerance = tolerance;
    }

    /**
     * Creates options for `SamplingScaleVecOptions` with positional values.
     */
    public SamplingScaleVecOptions(SamplingAlgorithm algorithm, Double tolerance, Double timeStep, Integer decimals) {
        this.algorithm = algorithm;
        this.decimals = decimals;
        this.easingBake = null;
        this.endThreshold = null;
        this.sampling = null;
        this.smoothing = null;
        this.startThreshold = null;
        this.threshold = null;
        this.timeStep = timeStep;
        this.tolerance = tolerance;
    }

    /**
     * Creates options for `SamplingScaleVecOptions` with positional values.
     */
    public SamplingScaleVecOptions(SamplingAlgorithm algorithm, Double tolerance, Double timeStep, Integer decimals, EasingBake easingBake) {
        this.algorithm = algorithm;
        this.decimals = decimals;
        this.easingBake = easingBake;
        this.endThreshold = null;
        this.sampling = null;
        this.smoothing = null;
        this.startThreshold = null;
        this.threshold = null;
        this.timeStep = timeStep;
        this.tolerance = tolerance;
    }

    /**
     * Creates options for `SamplingScaleVecOptions` with positional values.
     */
    public SamplingScaleVecOptions(SamplingAlgorithm algorithm, Double tolerance, Double timeStep, Integer decimals, EasingBake easingBake, Double endThreshold) {
        this.algorithm = algorithm;
        this.decimals = decimals;
        this.easingBake = easingBake;
        this.endThreshold = endThreshold;
        this.sampling = null;
        this.smoothing = null;
        this.startThreshold = null;
        this.threshold = null;
        this.timeStep = timeStep;
        this.tolerance = tolerance;
    }

    /**
     * Creates options for `SamplingScaleVecOptions` with positional values.
     */
    public SamplingScaleVecOptions(SamplingAlgorithm algorithm, Double tolerance, Double timeStep, Integer decimals, EasingBake easingBake, Double endThreshold, ScaleVecSampling sampling) {
        this.algorithm = algorithm;
        this.decimals = decimals;
        this.easingBake = easingBake;
        this.endThreshold = endThreshold;
        this.sampling = sampling;
        this.smoothing = null;
        this.startThreshold = null;
        this.threshold = null;
        this.timeStep = timeStep;
        this.tolerance = tolerance;
    }

    /**
     * Creates options for `SamplingScaleVecOptions` with positional values.
     */
    public SamplingScaleVecOptions(SamplingAlgorithm algorithm, Double tolerance, Double timeStep, Integer decimals, EasingBake easingBake, Double endThreshold, ScaleVecSampling sampling, MotionSmoothing smoothing) {
        this.algorithm = algorithm;
        this.decimals = decimals;
        this.easingBake = easingBake;
        this.endThreshold = endThreshold;
        this.sampling = sampling;
        this.smoothing = smoothing;
        this.startThreshold = null;
        this.threshold = null;
        this.timeStep = timeStep;
        this.tolerance = tolerance;
    }

    /**
     * Creates options for `SamplingScaleVecOptions` with positional values.
     */
    public SamplingScaleVecOptions(SamplingAlgorithm algorithm, Double tolerance, Double timeStep, Integer decimals, EasingBake easingBake, Double endThreshold, ScaleVecSampling sampling, MotionSmoothing smoothing, Double startThreshold) {
        this.algorithm = algorithm;
        this.decimals = decimals;
        this.easingBake = easingBake;
        this.endThreshold = endThreshold;
        this.sampling = sampling;
        this.smoothing = smoothing;
        this.startThreshold = startThreshold;
        this.threshold = null;
        this.timeStep = timeStep;
        this.tolerance = tolerance;
    }

    /**
     * Creates options for `SamplingScaleVecOptions` with positional values.
     */
    public SamplingScaleVecOptions(SamplingAlgorithm algorithm, Double tolerance, Double timeStep, Integer decimals, EasingBake easingBake, Double endThreshold, ScaleVecSampling sampling, MotionSmoothing smoothing, Double startThreshold, Double threshold) {
        this.algorithm = algorithm;
        this.decimals = decimals;
        this.easingBake = easingBake;
        this.endThreshold = endThreshold;
        this.sampling = sampling;
        this.smoothing = smoothing;
        this.startThreshold = startThreshold;
        this.threshold = threshold;
        this.timeStep = timeStep;
        this.tolerance = tolerance;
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
     * Builder for {@link SamplingScaleVecOptions}.
     */
    public static final class Builder {
        private SamplingAlgorithm algorithm;
        private Integer decimals;
        private EasingBake easingBake;
        private Double endThreshold;
        private ScaleVecSampling sampling;
        private MotionSmoothing smoothing;
        private Double startThreshold;
        private Double threshold;
        private Double timeStep;
        private Double tolerance;

        /**
         * The reduction algorithm.
         */
        public Builder algorithm(SamplingAlgorithm value) {
            this.algorithm = value;
            return this;
        }

        /**
         * Decimal places each value is rounded to.
         */
        public Builder decimals(Integer value) {
            this.decimals = value;
            return this;
        }

        /**
         * Converts easings into sampled linear commands (disabled by default).
         */
        public Builder easingBake(EasingBake value) {
            this.easingBake = value;
            return this;
        }

        /**
         * Milliseconds before the last keyframe kept as sampled (not reduced).
         */
        public Builder endThreshold(Double value) {
            this.endThreshold = value;
            return this;
        }

        /**
         * A sampling value to start from; the other fields override it.
         */
        public Builder sampling(ScaleVecSampling value) {
            this.sampling = value;
            return this;
        }

        /**
         * Removes jitter before reducing (inherits the sampling default; off by default).
         */
        public Builder smoothing(MotionSmoothing value) {
            this.smoothing = value;
            return this;
        }

        /**
         * Milliseconds from the first keyframe kept as sampled (not reduced).
         */
        public Builder startThreshold(Double value) {
            this.startThreshold = value;
            return this;
        }

        /**
         * Milliseconds at the start of the command set kept as sampled (not
         * reduced); sets both thresholds when `startThreshold`/`endThreshold`
         * are unset.
         */
        public Builder threshold(Double value) {
            this.threshold = value;
            return this;
        }

        /**
         * The sample step in milliseconds.
         */
        public Builder timeStep(Double value) {
            this.timeStep = value;
            return this;
        }

        /**
         * The largest error a reduced command may have, in this kind's units.
         */
        public Builder tolerance(Double value) {
            this.tolerance = value;
            return this;
        }

        /**
         * Builds the options.
         *
         * @return the built options
         */
        public SamplingScaleVecOptions build() {
            return new SamplingScaleVecOptions(this);
        }
    }
}
