package moe.tochi.osbtk.client;

import java.util.List;
import java.util.Map;

/**
 * Request to create the `Channel Threshold` Stylize effect.
 */
public final class CreateChannelThresholdOptions {
    /**
     * Blend w. Original [range 0..100].
     */
    public final Double blend;
    /**
     * Channel (0: Luminance, 1: RGB, 2: Saturation, 3: Alpha).
     */
    public final Long channel;
    /**
     * Invert.
     */
    public final Boolean invert;
    /**
     * Threshold [range 0..255].
     */
    public final Double threshold;

    private CreateChannelThresholdOptions(Builder builder) {
        this.blend = builder.blend;
        this.channel = builder.channel;
        this.invert = builder.invert;
        this.threshold = builder.threshold;
    }

    /**
     * Creates options for `CreateChannelThresholdOptions` with positional values.
     */
    public CreateChannelThresholdOptions() {
        this.blend = null;
        this.channel = null;
        this.invert = null;
        this.threshold = null;
    }

    /**
     * Creates options for `CreateChannelThresholdOptions` with positional values.
     */
    public CreateChannelThresholdOptions(Double threshold) {
        this.blend = null;
        this.channel = null;
        this.invert = null;
        this.threshold = threshold;
    }

    /**
     * Creates options for `CreateChannelThresholdOptions` with positional values.
     */
    public CreateChannelThresholdOptions(Double threshold, Long channel) {
        this.blend = null;
        this.channel = channel;
        this.invert = null;
        this.threshold = threshold;
    }

    /**
     * Creates options for `CreateChannelThresholdOptions` with positional values.
     */
    public CreateChannelThresholdOptions(Double threshold, Long channel, Boolean invert) {
        this.blend = null;
        this.channel = channel;
        this.invert = invert;
        this.threshold = threshold;
    }

    /**
     * Creates options for `CreateChannelThresholdOptions` with positional values.
     */
    public CreateChannelThresholdOptions(Double threshold, Long channel, Boolean invert, Double blend) {
        this.blend = blend;
        this.channel = channel;
        this.invert = invert;
        this.threshold = threshold;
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
     * Builder for {@link CreateChannelThresholdOptions}.
     */
    public static final class Builder {
        private Double blend;
        private Long channel;
        private Boolean invert;
        private Double threshold;

        /**
         * Blend w. Original [range 0..100].
         */
        public Builder blend(Double value) {
            this.blend = value;
            return this;
        }

        /**
         * Channel (0: Luminance, 1: RGB, 2: Saturation, 3: Alpha).
         */
        public Builder channel(Long value) {
            this.channel = value;
            return this;
        }

        /**
         * Invert.
         */
        public Builder invert(Boolean value) {
            this.invert = value;
            return this;
        }

        /**
         * Threshold [range 0..255].
         */
        public Builder threshold(Double value) {
            this.threshold = value;
            return this;
        }

        /**
         * Builds the options.
         *
         * @return the built options
         */
        public CreateChannelThresholdOptions build() {
            return new CreateChannelThresholdOptions(this);
        }
    }
}
