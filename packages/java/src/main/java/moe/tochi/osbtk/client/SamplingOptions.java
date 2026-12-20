package moe.tochi.osbtk.client;

import moe.tochi.osbtk.model.ColorSampling;
import moe.tochi.osbtk.model.CommandSampling;
import moe.tochi.osbtk.model.EasingBake;
import moe.tochi.osbtk.model.FadeSampling;
import moe.tochi.osbtk.model.MotionSmoothing;
import moe.tochi.osbtk.model.MoveSampling;
import moe.tochi.osbtk.model.MoveXSampling;
import moe.tochi.osbtk.model.MoveYSampling;
import moe.tochi.osbtk.model.RotateSampling;
import moe.tochi.osbtk.model.SamplingAlgorithm;
import moe.tochi.osbtk.model.ScaleSampling;
import moe.tochi.osbtk.model.ScaleVecSampling;
import java.util.List;
import java.util.Map;

/**
 * Create or configure the sampling of every generated command kind.
 */
public final class SamplingOptions {
    /**
     * The default reduction algorithm for every kind.
     */
    public final SamplingAlgorithm algorithm;
    /**
     * `color` sampling.
     */
    public final ColorSampling color;
    /**
     * The default decimal places for every kind.
     */
    public final Integer decimals;
    /**
     * Converts selected easings into sampled linear commands (disabled by default).
     */
    public final EasingBake easingBake;
    /**
     * The default end threshold (ms before the last keyframe kept as sampled).
     */
    public final Double endThreshold;
    /**
     * `fade` sampling.
     */
    public final FadeSampling fade;
    /**
     * `move` sampling.
     */
    public final MoveSampling move;
    /**
     * `moveX` sampling.
     */
    public final MoveXSampling moveX;
    /**
     * `moveY` sampling.
     */
    public final MoveYSampling moveY;
    /**
     * `rotate` sampling.
     */
    public final RotateSampling rotate;
    /**
     * A sampling value to start from; the other fields override it.
     */
    public final CommandSampling sampling;
    /**
     * `scale` sampling.
     */
    public final ScaleSampling scale;
    /**
     * `scaleVec` sampling.
     */
    public final ScaleVecSampling scaleVec;
    /**
     * The default jitter smoothing for every kind (off by default).
     */
    public final MotionSmoothing smoothing;
    /**
     * The default start threshold (ms from the first keyframe kept as sampled).
     */
    public final Double startThreshold;
    /**
     * The default start and end threshold (ms kept as sampled) for every kind.
     */
    public final Double threshold;
    /**
     * The default sample step in milliseconds for every kind.
     */
    public final Double timeStep;

    private SamplingOptions(Builder builder) {
        this.algorithm = builder.algorithm;
        this.color = builder.color;
        this.decimals = builder.decimals;
        this.easingBake = builder.easingBake;
        this.endThreshold = builder.endThreshold;
        this.fade = builder.fade;
        this.move = builder.move;
        this.moveX = builder.moveX;
        this.moveY = builder.moveY;
        this.rotate = builder.rotate;
        this.sampling = builder.sampling;
        this.scale = builder.scale;
        this.scaleVec = builder.scaleVec;
        this.smoothing = builder.smoothing;
        this.startThreshold = builder.startThreshold;
        this.threshold = builder.threshold;
        this.timeStep = builder.timeStep;
    }

    /**
     * Creates options for `SamplingOptions` with positional values.
     */
    public SamplingOptions() {
        this.algorithm = null;
        this.color = null;
        this.decimals = null;
        this.easingBake = null;
        this.endThreshold = null;
        this.fade = null;
        this.move = null;
        this.moveX = null;
        this.moveY = null;
        this.rotate = null;
        this.sampling = null;
        this.scale = null;
        this.scaleVec = null;
        this.smoothing = null;
        this.startThreshold = null;
        this.threshold = null;
        this.timeStep = null;
    }

    /**
     * Creates options for `SamplingOptions` with positional values.
     */
    public SamplingOptions(SamplingAlgorithm algorithm) {
        this.algorithm = algorithm;
        this.color = null;
        this.decimals = null;
        this.easingBake = null;
        this.endThreshold = null;
        this.fade = null;
        this.move = null;
        this.moveX = null;
        this.moveY = null;
        this.rotate = null;
        this.sampling = null;
        this.scale = null;
        this.scaleVec = null;
        this.smoothing = null;
        this.startThreshold = null;
        this.threshold = null;
        this.timeStep = null;
    }

    /**
     * Creates options for `SamplingOptions` with positional values.
     */
    public SamplingOptions(SamplingAlgorithm algorithm, Double timeStep) {
        this.algorithm = algorithm;
        this.color = null;
        this.decimals = null;
        this.easingBake = null;
        this.endThreshold = null;
        this.fade = null;
        this.move = null;
        this.moveX = null;
        this.moveY = null;
        this.rotate = null;
        this.sampling = null;
        this.scale = null;
        this.scaleVec = null;
        this.smoothing = null;
        this.startThreshold = null;
        this.threshold = null;
        this.timeStep = timeStep;
    }

    /**
     * Creates options for `SamplingOptions` with positional values.
     */
    public SamplingOptions(SamplingAlgorithm algorithm, Double timeStep, ColorSampling color) {
        this.algorithm = algorithm;
        this.color = color;
        this.decimals = null;
        this.easingBake = null;
        this.endThreshold = null;
        this.fade = null;
        this.move = null;
        this.moveX = null;
        this.moveY = null;
        this.rotate = null;
        this.sampling = null;
        this.scale = null;
        this.scaleVec = null;
        this.smoothing = null;
        this.startThreshold = null;
        this.threshold = null;
        this.timeStep = timeStep;
    }

    /**
     * Creates options for `SamplingOptions` with positional values.
     */
    public SamplingOptions(SamplingAlgorithm algorithm, Double timeStep, ColorSampling color, Integer decimals) {
        this.algorithm = algorithm;
        this.color = color;
        this.decimals = decimals;
        this.easingBake = null;
        this.endThreshold = null;
        this.fade = null;
        this.move = null;
        this.moveX = null;
        this.moveY = null;
        this.rotate = null;
        this.sampling = null;
        this.scale = null;
        this.scaleVec = null;
        this.smoothing = null;
        this.startThreshold = null;
        this.threshold = null;
        this.timeStep = timeStep;
    }

    /**
     * Creates options for `SamplingOptions` with positional values.
     */
    public SamplingOptions(SamplingAlgorithm algorithm, Double timeStep, ColorSampling color, Integer decimals, EasingBake easingBake) {
        this.algorithm = algorithm;
        this.color = color;
        this.decimals = decimals;
        this.easingBake = easingBake;
        this.endThreshold = null;
        this.fade = null;
        this.move = null;
        this.moveX = null;
        this.moveY = null;
        this.rotate = null;
        this.sampling = null;
        this.scale = null;
        this.scaleVec = null;
        this.smoothing = null;
        this.startThreshold = null;
        this.threshold = null;
        this.timeStep = timeStep;
    }

    /**
     * Creates options for `SamplingOptions` with positional values.
     */
    public SamplingOptions(SamplingAlgorithm algorithm, Double timeStep, ColorSampling color, Integer decimals, EasingBake easingBake, Double endThreshold) {
        this.algorithm = algorithm;
        this.color = color;
        this.decimals = decimals;
        this.easingBake = easingBake;
        this.endThreshold = endThreshold;
        this.fade = null;
        this.move = null;
        this.moveX = null;
        this.moveY = null;
        this.rotate = null;
        this.sampling = null;
        this.scale = null;
        this.scaleVec = null;
        this.smoothing = null;
        this.startThreshold = null;
        this.threshold = null;
        this.timeStep = timeStep;
    }

    /**
     * Creates options for `SamplingOptions` with positional values.
     */
    public SamplingOptions(SamplingAlgorithm algorithm, Double timeStep, ColorSampling color, Integer decimals, EasingBake easingBake, Double endThreshold, FadeSampling fade) {
        this.algorithm = algorithm;
        this.color = color;
        this.decimals = decimals;
        this.easingBake = easingBake;
        this.endThreshold = endThreshold;
        this.fade = fade;
        this.move = null;
        this.moveX = null;
        this.moveY = null;
        this.rotate = null;
        this.sampling = null;
        this.scale = null;
        this.scaleVec = null;
        this.smoothing = null;
        this.startThreshold = null;
        this.threshold = null;
        this.timeStep = timeStep;
    }

    /**
     * Creates options for `SamplingOptions` with positional values.
     */
    public SamplingOptions(SamplingAlgorithm algorithm, Double timeStep, ColorSampling color, Integer decimals, EasingBake easingBake, Double endThreshold, FadeSampling fade, MoveSampling move) {
        this.algorithm = algorithm;
        this.color = color;
        this.decimals = decimals;
        this.easingBake = easingBake;
        this.endThreshold = endThreshold;
        this.fade = fade;
        this.move = move;
        this.moveX = null;
        this.moveY = null;
        this.rotate = null;
        this.sampling = null;
        this.scale = null;
        this.scaleVec = null;
        this.smoothing = null;
        this.startThreshold = null;
        this.threshold = null;
        this.timeStep = timeStep;
    }

    /**
     * Creates options for `SamplingOptions` with positional values.
     */
    public SamplingOptions(SamplingAlgorithm algorithm, Double timeStep, ColorSampling color, Integer decimals, EasingBake easingBake, Double endThreshold, FadeSampling fade, MoveSampling move, MoveXSampling moveX) {
        this.algorithm = algorithm;
        this.color = color;
        this.decimals = decimals;
        this.easingBake = easingBake;
        this.endThreshold = endThreshold;
        this.fade = fade;
        this.move = move;
        this.moveX = moveX;
        this.moveY = null;
        this.rotate = null;
        this.sampling = null;
        this.scale = null;
        this.scaleVec = null;
        this.smoothing = null;
        this.startThreshold = null;
        this.threshold = null;
        this.timeStep = timeStep;
    }

    /**
     * Creates options for `SamplingOptions` with positional values.
     */
    public SamplingOptions(SamplingAlgorithm algorithm, Double timeStep, ColorSampling color, Integer decimals, EasingBake easingBake, Double endThreshold, FadeSampling fade, MoveSampling move, MoveXSampling moveX, MoveYSampling moveY) {
        this.algorithm = algorithm;
        this.color = color;
        this.decimals = decimals;
        this.easingBake = easingBake;
        this.endThreshold = endThreshold;
        this.fade = fade;
        this.move = move;
        this.moveX = moveX;
        this.moveY = moveY;
        this.rotate = null;
        this.sampling = null;
        this.scale = null;
        this.scaleVec = null;
        this.smoothing = null;
        this.startThreshold = null;
        this.threshold = null;
        this.timeStep = timeStep;
    }

    /**
     * Creates options for `SamplingOptions` with positional values.
     */
    public SamplingOptions(SamplingAlgorithm algorithm, Double timeStep, ColorSampling color, Integer decimals, EasingBake easingBake, Double endThreshold, FadeSampling fade, MoveSampling move, MoveXSampling moveX, MoveYSampling moveY, RotateSampling rotate) {
        this.algorithm = algorithm;
        this.color = color;
        this.decimals = decimals;
        this.easingBake = easingBake;
        this.endThreshold = endThreshold;
        this.fade = fade;
        this.move = move;
        this.moveX = moveX;
        this.moveY = moveY;
        this.rotate = rotate;
        this.sampling = null;
        this.scale = null;
        this.scaleVec = null;
        this.smoothing = null;
        this.startThreshold = null;
        this.threshold = null;
        this.timeStep = timeStep;
    }

    /**
     * Creates options for `SamplingOptions` with positional values.
     */
    public SamplingOptions(SamplingAlgorithm algorithm, Double timeStep, ColorSampling color, Integer decimals, EasingBake easingBake, Double endThreshold, FadeSampling fade, MoveSampling move, MoveXSampling moveX, MoveYSampling moveY, RotateSampling rotate, CommandSampling sampling) {
        this.algorithm = algorithm;
        this.color = color;
        this.decimals = decimals;
        this.easingBake = easingBake;
        this.endThreshold = endThreshold;
        this.fade = fade;
        this.move = move;
        this.moveX = moveX;
        this.moveY = moveY;
        this.rotate = rotate;
        this.sampling = sampling;
        this.scale = null;
        this.scaleVec = null;
        this.smoothing = null;
        this.startThreshold = null;
        this.threshold = null;
        this.timeStep = timeStep;
    }

    /**
     * Creates options for `SamplingOptions` with positional values.
     */
    public SamplingOptions(SamplingAlgorithm algorithm, Double timeStep, ColorSampling color, Integer decimals, EasingBake easingBake, Double endThreshold, FadeSampling fade, MoveSampling move, MoveXSampling moveX, MoveYSampling moveY, RotateSampling rotate, CommandSampling sampling, ScaleSampling scale) {
        this.algorithm = algorithm;
        this.color = color;
        this.decimals = decimals;
        this.easingBake = easingBake;
        this.endThreshold = endThreshold;
        this.fade = fade;
        this.move = move;
        this.moveX = moveX;
        this.moveY = moveY;
        this.rotate = rotate;
        this.sampling = sampling;
        this.scale = scale;
        this.scaleVec = null;
        this.smoothing = null;
        this.startThreshold = null;
        this.threshold = null;
        this.timeStep = timeStep;
    }

    /**
     * Creates options for `SamplingOptions` with positional values.
     */
    public SamplingOptions(SamplingAlgorithm algorithm, Double timeStep, ColorSampling color, Integer decimals, EasingBake easingBake, Double endThreshold, FadeSampling fade, MoveSampling move, MoveXSampling moveX, MoveYSampling moveY, RotateSampling rotate, CommandSampling sampling, ScaleSampling scale, ScaleVecSampling scaleVec) {
        this.algorithm = algorithm;
        this.color = color;
        this.decimals = decimals;
        this.easingBake = easingBake;
        this.endThreshold = endThreshold;
        this.fade = fade;
        this.move = move;
        this.moveX = moveX;
        this.moveY = moveY;
        this.rotate = rotate;
        this.sampling = sampling;
        this.scale = scale;
        this.scaleVec = scaleVec;
        this.smoothing = null;
        this.startThreshold = null;
        this.threshold = null;
        this.timeStep = timeStep;
    }

    /**
     * Creates options for `SamplingOptions` with positional values.
     */
    public SamplingOptions(SamplingAlgorithm algorithm, Double timeStep, ColorSampling color, Integer decimals, EasingBake easingBake, Double endThreshold, FadeSampling fade, MoveSampling move, MoveXSampling moveX, MoveYSampling moveY, RotateSampling rotate, CommandSampling sampling, ScaleSampling scale, ScaleVecSampling scaleVec, MotionSmoothing smoothing) {
        this.algorithm = algorithm;
        this.color = color;
        this.decimals = decimals;
        this.easingBake = easingBake;
        this.endThreshold = endThreshold;
        this.fade = fade;
        this.move = move;
        this.moveX = moveX;
        this.moveY = moveY;
        this.rotate = rotate;
        this.sampling = sampling;
        this.scale = scale;
        this.scaleVec = scaleVec;
        this.smoothing = smoothing;
        this.startThreshold = null;
        this.threshold = null;
        this.timeStep = timeStep;
    }

    /**
     * Creates options for `SamplingOptions` with positional values.
     */
    public SamplingOptions(SamplingAlgorithm algorithm, Double timeStep, ColorSampling color, Integer decimals, EasingBake easingBake, Double endThreshold, FadeSampling fade, MoveSampling move, MoveXSampling moveX, MoveYSampling moveY, RotateSampling rotate, CommandSampling sampling, ScaleSampling scale, ScaleVecSampling scaleVec, MotionSmoothing smoothing, Double startThreshold) {
        this.algorithm = algorithm;
        this.color = color;
        this.decimals = decimals;
        this.easingBake = easingBake;
        this.endThreshold = endThreshold;
        this.fade = fade;
        this.move = move;
        this.moveX = moveX;
        this.moveY = moveY;
        this.rotate = rotate;
        this.sampling = sampling;
        this.scale = scale;
        this.scaleVec = scaleVec;
        this.smoothing = smoothing;
        this.startThreshold = startThreshold;
        this.threshold = null;
        this.timeStep = timeStep;
    }

    /**
     * Creates options for `SamplingOptions` with positional values.
     */
    public SamplingOptions(SamplingAlgorithm algorithm, Double timeStep, ColorSampling color, Integer decimals, EasingBake easingBake, Double endThreshold, FadeSampling fade, MoveSampling move, MoveXSampling moveX, MoveYSampling moveY, RotateSampling rotate, CommandSampling sampling, ScaleSampling scale, ScaleVecSampling scaleVec, MotionSmoothing smoothing, Double startThreshold, Double threshold) {
        this.algorithm = algorithm;
        this.color = color;
        this.decimals = decimals;
        this.easingBake = easingBake;
        this.endThreshold = endThreshold;
        this.fade = fade;
        this.move = move;
        this.moveX = moveX;
        this.moveY = moveY;
        this.rotate = rotate;
        this.sampling = sampling;
        this.scale = scale;
        this.scaleVec = scaleVec;
        this.smoothing = smoothing;
        this.startThreshold = startThreshold;
        this.threshold = threshold;
        this.timeStep = timeStep;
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
     * Builder for {@link SamplingOptions}.
     */
    public static final class Builder {
        private SamplingAlgorithm algorithm;
        private ColorSampling color;
        private Integer decimals;
        private EasingBake easingBake;
        private Double endThreshold;
        private FadeSampling fade;
        private MoveSampling move;
        private MoveXSampling moveX;
        private MoveYSampling moveY;
        private RotateSampling rotate;
        private CommandSampling sampling;
        private ScaleSampling scale;
        private ScaleVecSampling scaleVec;
        private MotionSmoothing smoothing;
        private Double startThreshold;
        private Double threshold;
        private Double timeStep;

        /**
         * The default reduction algorithm for every kind.
         */
        public Builder algorithm(SamplingAlgorithm value) {
            this.algorithm = value;
            return this;
        }

        /**
         * `color` sampling.
         */
        public Builder color(ColorSampling value) {
            this.color = value;
            return this;
        }

        /**
         * The default decimal places for every kind.
         */
        public Builder decimals(Integer value) {
            this.decimals = value;
            return this;
        }

        /**
         * Converts selected easings into sampled linear commands (disabled by default).
         */
        public Builder easingBake(EasingBake value) {
            this.easingBake = value;
            return this;
        }

        /**
         * The default end threshold (ms before the last keyframe kept as sampled).
         */
        public Builder endThreshold(Double value) {
            this.endThreshold = value;
            return this;
        }

        /**
         * `fade` sampling.
         */
        public Builder fade(FadeSampling value) {
            this.fade = value;
            return this;
        }

        /**
         * `move` sampling.
         */
        public Builder move(MoveSampling value) {
            this.move = value;
            return this;
        }

        /**
         * `moveX` sampling.
         */
        public Builder moveX(MoveXSampling value) {
            this.moveX = value;
            return this;
        }

        /**
         * `moveY` sampling.
         */
        public Builder moveY(MoveYSampling value) {
            this.moveY = value;
            return this;
        }

        /**
         * `rotate` sampling.
         */
        public Builder rotate(RotateSampling value) {
            this.rotate = value;
            return this;
        }

        /**
         * A sampling value to start from; the other fields override it.
         */
        public Builder sampling(CommandSampling value) {
            this.sampling = value;
            return this;
        }

        /**
         * `scale` sampling.
         */
        public Builder scale(ScaleSampling value) {
            this.scale = value;
            return this;
        }

        /**
         * `scaleVec` sampling.
         */
        public Builder scaleVec(ScaleVecSampling value) {
            this.scaleVec = value;
            return this;
        }

        /**
         * The default jitter smoothing for every kind (off by default).
         */
        public Builder smoothing(MotionSmoothing value) {
            this.smoothing = value;
            return this;
        }

        /**
         * The default start threshold (ms from the first keyframe kept as sampled).
         */
        public Builder startThreshold(Double value) {
            this.startThreshold = value;
            return this;
        }

        /**
         * The default start and end threshold (ms kept as sampled) for every kind.
         */
        public Builder threshold(Double value) {
            this.threshold = value;
            return this;
        }

        /**
         * The default sample step in milliseconds for every kind.
         */
        public Builder timeStep(Double value) {
            this.timeStep = value;
            return this;
        }

        /**
         * Builds the options.
         *
         * @return the built options
         */
        public SamplingOptions build() {
            return new SamplingOptions(this);
        }
    }
}
