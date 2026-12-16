package moe.tochi.osbtk.client;

import moe.tochi.osbtk.model.Channel2d;
import java.util.List;

/**
 * Offset every keyframe in a color channel by a per-component delta.
 */
public final class ColorOffsetChannelOptions {
    /**
     * The color keyframe channel.
     */
    public final Channel2d channel;
    /**
     * The per-component delta.
     */
    public final List<Double> delta;
    /**
     * The color space (default `rgb`).
     */
    public final String space;

    private ColorOffsetChannelOptions(Builder builder) {
        this.channel = builder.channel;
        this.delta = builder.delta;
        this.space = builder.space;
    }

    /**
     * Creates options for `ColorOffsetChannelOptions` with positional values.
     */
    public ColorOffsetChannelOptions(Channel2d channel, List<Double> delta) {
        java.util.Objects.requireNonNull(channel, "channel");
        java.util.Objects.requireNonNull(delta, "delta");
        this.channel = channel;
        this.delta = delta;
        this.space = null;
    }

    /**
     * Creates options for `ColorOffsetChannelOptions` with positional values.
     */
    public ColorOffsetChannelOptions(Channel2d channel, List<Double> delta, String space) {
        java.util.Objects.requireNonNull(channel, "channel");
        java.util.Objects.requireNonNull(delta, "delta");
        this.channel = channel;
        this.delta = delta;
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
     * Builder for {@link ColorOffsetChannelOptions}.
     */
    public static final class Builder {
        private Channel2d channel;
        private List<Double> delta;
        private String space;

        /**
         * The color keyframe channel.
         */
        public Builder channel(Channel2d value) {
            this.channel = value;
            return this;
        }

        /**
         * The per-component delta.
         */
        public Builder delta(List<Double> value) {
            this.delta = value;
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
        public ColorOffsetChannelOptions build() {
            java.util.Objects.requireNonNull(channel, "channel");
            java.util.Objects.requireNonNull(delta, "delta");
            return new ColorOffsetChannelOptions(this);
        }
    }
}
