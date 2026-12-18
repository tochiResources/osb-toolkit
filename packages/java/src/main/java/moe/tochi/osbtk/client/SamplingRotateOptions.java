package moe.tochi.osbtk.client;

import moe.tochi.osbtk.model.RotateSampling;
import moe.tochi.osbtk.model.SamplingAlgorithm;
import java.util.List;
import java.util.Map;

/**
 * Create or configure the sampling of generated `rotate` commands.
 */
public final class SamplingRotateOptions {
    /**
     * The reduction algorithm.
     */
    public final SamplingAlgorithm algorithm;
    /**
     * Decimal places each value is rounded to.
     */
    public final Integer decimals;
    /**
     * Milliseconds before the last keyframe kept as sampled (not reduced).
     */
    public final Double endThreshold;
    /**
     * A sampling value to start from; the other fields override it.
     */
    public final RotateSampling sampling;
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

    private SamplingRotateOptions(Builder builder) {
        this.algorithm = builder.algorithm;
        this.decimals = builder.decimals;
        this.endThreshold = builder.endThreshold;
        this.sampling = builder.sampling;
        this.startThreshold = builder.startThreshold;
        this.threshold = builder.threshold;
        this.timeStep = builder.timeStep;
        this.tolerance = builder.tolerance;
    }

    /**
     * Creates options for `SamplingRotateOptions` with positional values.
     */
    public SamplingRotateOptions() {
        this.algorithm = null;
        this.decimals = null;
        this.endThreshold = null;
        this.sampling = null;
        this.startThreshold = null;
        this.threshold = null;
        this.timeStep = null;
        this.tolerance = null;
    }

    /**
     * Creates options for `SamplingRotateOptions` with positional values.
     */
    public SamplingRotateOptions(SamplingAlgorithm algorithm) {
        this.algorithm = algorithm;
        this.decimals = null;
        this.endThreshold = null;
        this.sampling = null;
        this.startThreshold = null;
        this.threshold = null;
        this.timeStep = null;
        this.tolerance = null;
    }

    /**
     * Creates options for `SamplingRotateOptions` with positional values.
     */
    public SamplingRotateOptions(SamplingAlgorithm algorithm, Double tolerance) {
        this.algorithm = algorithm;
        this.decimals = null;
        this.endThreshold = null;
        this.sampling = null;
        this.startThreshold = null;
        this.threshold = null;
        this.timeStep = null;
        this.tolerance = tolerance;
    }

    /**
     * Creates options for `SamplingRotateOptions` with positional values.
     */
    public SamplingRotateOptions(SamplingAlgorithm algorithm, Double tolerance, Double timeStep) {
        this.algorithm = algorithm;
        this.decimals = null;
        this.endThreshold = null;
        this.sampling = null;
        this.startThreshold = null;
        this.threshold = null;
        this.timeStep = timeStep;
        this.tolerance = tolerance;
    }

    /**
     * Creates options for `SamplingRotateOptions` with positional values.
     */
    public SamplingRotateOptions(SamplingAlgorithm algorithm, Double tolerance, Double timeStep, Integer decimals) {
        this.algorithm = algorithm;
        this.decimals = decimals;
        this.endThreshold = null;
        this.sampling = null;
        this.startThreshold = null;
        this.threshold = null;
        this.timeStep = timeStep;
        this.tolerance = tolerance;
    }

    /**
     * Creates options for `SamplingRotateOptions` with positional values.
     */
    public SamplingRotateOptions(SamplingAlgorithm algorithm, Double tolerance, Double timeStep, Integer decimals, Double endThreshold) {
        this.algorithm = algorithm;
        this.decimals = decimals;
        this.endThreshold = endThreshold;
        this.sampling = null;
        this.startThreshold = null;
        this.threshold = null;
        this.timeStep = timeStep;
        this.tolerance = tolerance;
    }

    /**
     * Creates options for `SamplingRotateOptions` with positional values.
     */
    public SamplingRotateOptions(SamplingAlgorithm algorithm, Double tolerance, Double timeStep, Integer decimals, Double endThreshold, RotateSampling sampling) {
        this.algorithm = algorithm;
        this.decimals = decimals;
        this.endThreshold = endThreshold;
        this.sampling = sampling;
        this.startThreshold = null;
        this.threshold = null;
        this.timeStep = timeStep;
        this.tolerance = tolerance;
    }

    /**
     * Creates options for `SamplingRotateOptions` with positional values.
     */
    public SamplingRotateOptions(SamplingAlgorithm algorithm, Double tolerance, Double timeStep, Integer decimals, Double endThreshold, RotateSampling sampling, Double startThreshold) {
        this.algorithm = algorithm;
        this.decimals = decimals;
        this.endThreshold = endThreshold;
        this.sampling = sampling;
        this.startThreshold = startThreshold;
        this.threshold = null;
        this.timeStep = timeStep;
        this.tolerance = tolerance;
    }

    /**
     * Creates options for `SamplingRotateOptions` with positional values.
     */
    public SamplingRotateOptions(SamplingAlgorithm algorithm, Double tolerance, Double timeStep, Integer decimals, Double endThreshold, RotateSampling sampling, Double startThreshold, Double threshold) {
        this.algorithm = algorithm;
        this.decimals = decimals;
        this.endThreshold = endThreshold;
        this.sampling = sampling;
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
     * Builder for {@link SamplingRotateOptions}.
     */
    public static final class Builder {
        private SamplingAlgorithm algorithm;
        private Integer decimals;
        private Double endThreshold;
        private RotateSampling sampling;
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
         * Milliseconds before the last keyframe kept as sampled (not reduced).
         */
        public Builder endThreshold(Double value) {
            this.endThreshold = value;
            return this;
        }

        /**
         * A sampling value to start from; the other fields override it.
         */
        public Builder sampling(RotateSampling value) {
            this.sampling = value;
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
        public SamplingRotateOptions build() {
            return new SamplingRotateOptions(this);
        }
    }
}
