package moe.tochi.osbtk.client;

import moe.tochi.osbtk.model.ChannelKeyframe;
import moe.tochi.osbtk.model.EasingBake;
import moe.tochi.osbtk.model.KeyframeSampling;
import java.util.List;
import java.util.Map;

/**
 * `Optimize.reduceKeyframes`: simplify a keyframe list on its own.
 */
public final class OptimizeReduceKeyframesOptions {
    /**
     * Converts selected easings into sampled linear keyframes (disabled by default).
     */
    public final EasingBake easingBake;
    /**
     * The keyframes (any number of value components).
     */
    public final List<ChannelKeyframe> keyframes;
    /**
     * How they are reduced.
     */
    public final KeyframeSampling sampling;

    private OptimizeReduceKeyframesOptions(Builder builder) {
        this.easingBake = builder.easingBake;
        this.keyframes = builder.keyframes;
        this.sampling = builder.sampling;
    }

    /**
     * Creates options for `OptimizeReduceKeyframesOptions` with positional values.
     */
    public OptimizeReduceKeyframesOptions(List<ChannelKeyframe> keyframes) {
        java.util.Objects.requireNonNull(keyframes, "keyframes");
        this.easingBake = null;
        this.keyframes = keyframes;
        this.sampling = null;
    }

    /**
     * Creates options for `OptimizeReduceKeyframesOptions` with positional values.
     */
    public OptimizeReduceKeyframesOptions(List<ChannelKeyframe> keyframes, EasingBake easingBake) {
        java.util.Objects.requireNonNull(keyframes, "keyframes");
        this.easingBake = easingBake;
        this.keyframes = keyframes;
        this.sampling = null;
    }

    /**
     * Creates options for `OptimizeReduceKeyframesOptions` with positional values.
     */
    public OptimizeReduceKeyframesOptions(List<ChannelKeyframe> keyframes, EasingBake easingBake, KeyframeSampling sampling) {
        java.util.Objects.requireNonNull(keyframes, "keyframes");
        this.easingBake = easingBake;
        this.keyframes = keyframes;
        this.sampling = sampling;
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
     * Builder for {@link OptimizeReduceKeyframesOptions}.
     */
    public static final class Builder {
        private EasingBake easingBake;
        private List<ChannelKeyframe> keyframes;
        private KeyframeSampling sampling;

        /**
         * Converts selected easings into sampled linear keyframes (disabled by default).
         */
        public Builder easingBake(EasingBake value) {
            this.easingBake = value;
            return this;
        }

        /**
         * The keyframes (any number of value components).
         */
        public Builder keyframes(List<ChannelKeyframe> value) {
            this.keyframes = value;
            return this;
        }

        /**
         * How they are reduced.
         */
        public Builder sampling(KeyframeSampling value) {
            this.sampling = value;
            return this;
        }

        /**
         * Builds the options.
         *
         * @return the built options
         */
        public OptimizeReduceKeyframesOptions build() {
            java.util.Objects.requireNonNull(keyframes, "keyframes");
            return new OptimizeReduceKeyframesOptions(this);
        }
    }
}
