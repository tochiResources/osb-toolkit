package moe.tochi.osbtk.client;

import moe.tochi.osbtk.model.Channel2d;
import moe.tochi.osbtk.model.ColorSpace;
import moe.tochi.osbtk.model.Vector4;
import java.util.List;
import java.util.Map;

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
    public final Vector4 delta;
    /**
     * The color space (default `rgb`).
     */
    public final ColorSpace space;

    private ColorOffsetChannelOptions(Builder builder) {
        this.channel = builder.channel;
        this.delta = builder.delta;
        this.space = builder.space;
    }

    /**
     * Creates options for `ColorOffsetChannelOptions` with positional values.
     */
    public ColorOffsetChannelOptions(Channel2d channel, Vector4 delta) {
        java.util.Objects.requireNonNull(channel, "channel");
        java.util.Objects.requireNonNull(delta, "delta");
        this.channel = channel;
        this.delta = delta;
        this.space = null;
    }

    /**
     * Creates options for `ColorOffsetChannelOptions` with positional values.
     */
    public ColorOffsetChannelOptions(Channel2d channel, Vector4 delta, ColorSpace space) {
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
        private Vector4 delta;
        private ColorSpace space;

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
        public Builder delta(Vector4 value) {
            this.delta = value;
            return this;
        }

        /**
         * The color space (default `rgb`).
         */
        public Builder space(ColorSpace value) {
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
