package moe.tochi.osbtk.client;

import moe.tochi.osbtk.model.ChannelKeyframe;
import moe.tochi.osbtk.model.MotionSmoothing;
import java.util.List;
import java.util.Map;

/**
 * `Optimize.smoothKeyframes`: remove jitter from a keyframe list without
 * reducing it.
 */
public final class OptimizeSmoothKeyframesOptions {
    /**
     * The keyframes (any number of value components).
     */
    public final List<ChannelKeyframe> keyframes;
    /**
     * The One Euro filter settings (defaults when absent).
     */
    public final MotionSmoothing smoothing;

    private OptimizeSmoothKeyframesOptions(Builder builder) {
        this.keyframes = builder.keyframes;
        this.smoothing = builder.smoothing;
    }

    /**
     * Creates options for `OptimizeSmoothKeyframesOptions` with positional values.
     */
    public OptimizeSmoothKeyframesOptions(List<ChannelKeyframe> keyframes) {
        java.util.Objects.requireNonNull(keyframes, "keyframes");
        this.keyframes = keyframes;
        this.smoothing = null;
    }

    /**
     * Creates options for `OptimizeSmoothKeyframesOptions` with positional values.
     */
    public OptimizeSmoothKeyframesOptions(List<ChannelKeyframe> keyframes, MotionSmoothing smoothing) {
        java.util.Objects.requireNonNull(keyframes, "keyframes");
        this.keyframes = keyframes;
        this.smoothing = smoothing;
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
     * Builder for {@link OptimizeSmoothKeyframesOptions}.
     */
    public static final class Builder {
        private List<ChannelKeyframe> keyframes;
        private MotionSmoothing smoothing;

        /**
         * The keyframes (any number of value components).
         */
        public Builder keyframes(List<ChannelKeyframe> value) {
            this.keyframes = value;
            return this;
        }

        /**
         * The One Euro filter settings (defaults when absent).
         */
        public Builder smoothing(MotionSmoothing value) {
            this.smoothing = value;
            return this;
        }

        /**
         * Builds the options.
         *
         * @return the built options
         */
        public OptimizeSmoothKeyframesOptions build() {
            java.util.Objects.requireNonNull(keyframes, "keyframes");
            return new OptimizeSmoothKeyframesOptions(this);
        }
    }
}
