package moe.tochi.osbtk.client;

import moe.tochi.osbtk.model.Channel2d;
import java.util.List;

/**
 * Jitter every keyframe of a color channel within seeded per-component ranges.
 */
public final class ColorRandomizeChannelOptions {
    /**
     * The color keyframe channel.
     */
    public final Channel2d channel;
    /**
     * The maximum component offset.
     */
    public final List<Double> max;
    /**
     * The minimum component offset.
     */
    public final List<Double> min;
    /**
     * The deterministic randomization seed.
     */
    public final Long seed;
    /**
     * The color space (default `rgb`).
     */
    public final String space;

    private ColorRandomizeChannelOptions(Builder builder) {
        this.channel = builder.channel;
        this.max = builder.max;
        this.min = builder.min;
        this.seed = builder.seed;
        this.space = builder.space;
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
     * Builder for {@link ColorRandomizeChannelOptions}.
     */
    public static final class Builder {
        private Channel2d channel;
        private List<Double> max;
        private List<Double> min;
        private Long seed;
        private String space;

        /**
         * The color keyframe channel.
         */
        public Builder channel(Channel2d value) {
            this.channel = value;
            return this;
        }

        /**
         * The maximum component offset.
         */
        public Builder max(List<Double> value) {
            this.max = value;
            return this;
        }

        /**
         * The minimum component offset.
         */
        public Builder min(List<Double> value) {
            this.min = value;
            return this;
        }

        /**
         * The deterministic randomization seed.
         */
        public Builder seed(Long value) {
            this.seed = value;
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
        public ColorRandomizeChannelOptions build() {
            java.util.Objects.requireNonNull(channel, "channel");
            return new ColorRandomizeChannelOptions(this);
        }
    }
}
