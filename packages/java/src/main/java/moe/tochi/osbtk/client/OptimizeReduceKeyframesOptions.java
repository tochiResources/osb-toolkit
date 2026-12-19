package moe.tochi.osbtk.client;

import moe.tochi.osbtk.model.ChannelKeyframe;
import moe.tochi.osbtk.model.KeyframeSampling;
import java.util.List;
import java.util.Map;

/**
 * `Optimize.reduceKeyframes`: simplify a keyframe list on its own.
 */
public final class OptimizeReduceKeyframesOptions {
    /**
     * The keyframes (any number of value components).
     */
    public final List<ChannelKeyframe> keyframes;
    /**
     * How they are reduced.
     */
    public final KeyframeSampling sampling;

    private OptimizeReduceKeyframesOptions(Builder builder) {
        this.keyframes = builder.keyframes;
        this.sampling = builder.sampling;
    }

    /**
     * Creates options for `OptimizeReduceKeyframesOptions` with positional values.
     */
    public OptimizeReduceKeyframesOptions(List<ChannelKeyframe> keyframes) {
        java.util.Objects.requireNonNull(keyframes, "keyframes");
        this.keyframes = keyframes;
        this.sampling = null;
    }

    /**
     * Creates options for `OptimizeReduceKeyframesOptions` with positional values.
     */
    public OptimizeReduceKeyframesOptions(List<ChannelKeyframe> keyframes, KeyframeSampling sampling) {
        java.util.Objects.requireNonNull(keyframes, "keyframes");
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
        private List<ChannelKeyframe> keyframes;
        private KeyframeSampling sampling;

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
