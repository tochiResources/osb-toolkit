package moe.tochi.osbtk.client;

import moe.tochi.osbtk.model.Channel2d;
import java.util.List;

/**
 * Multiply every keyframe of a color channel by a per-component factor.
 */
public final class ColorScaleChannelOptions {
    /**
     * The color keyframe channel.
     */
    public final Channel2d channel;
    /**
     * The per-component factor.
     */
    public final List<Double> factor;
    /**
     * The color space (default `rgb`).
     */
    public final String space;

    private ColorScaleChannelOptions(Builder builder) {
        this.channel = builder.channel;
        this.factor = builder.factor;
        this.space = builder.space;
    }

    /**
     * Creates options for `ColorScaleChannelOptions` with positional values.
     */
    public ColorScaleChannelOptions(Channel2d channel, List<Double> factor) {
        java.util.Objects.requireNonNull(channel, "channel");
        java.util.Objects.requireNonNull(factor, "factor");
        this.channel = channel;
        this.factor = factor;
        this.space = null;
    }

    /**
     * Creates options for `ColorScaleChannelOptions` with positional values.
     */
    public ColorScaleChannelOptions(Channel2d channel, List<Double> factor, String space) {
        java.util.Objects.requireNonNull(channel, "channel");
        java.util.Objects.requireNonNull(factor, "factor");
        this.channel = channel;
        this.factor = factor;
        this.space = space;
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
     * Builder for {@link ColorScaleChannelOptions}.
     */
    public static final class Builder {
        private Channel2d channel;
        private List<Double> factor;
        private String space;

        /**
         * The color keyframe channel.
         */
        public Builder channel(Channel2d value) {
            this.channel = value;
            return this;
        }

        /**
         * The per-component factor.
         */
        public Builder factor(List<Double> value) {
            this.factor = value;
            return this;
        }

        /**
         * The color space (default `rgb`).
         */
        public Builder space(String value) {
            this.space = value;
            return this;
        }

        /**
         * Builds the options.
         *
         * @return the built options
         */
        public ColorScaleChannelOptions build() {
            java.util.Objects.requireNonNull(channel, "channel");
            java.util.Objects.requireNonNull(factor, "factor");
            return new ColorScaleChannelOptions(this);
        }
    }
}
