package moe.tochi.osbtk.client;

import java.util.List;
import java.util.Map;

/**
 * Request to create the `Channel Blur` Blur & Sharpen effect.
 */
public final class CreateChannelBlurOptions {
    /**
     * Alpha Blurriness [range 0..3000].
     */
    public final Double alphaBlurriness;
    /**
     * Blue Blurriness [range 0..3000].
     */
    public final Double blueBlurriness;
    /**
     * Blur Dimensions (0: Horizontal and Vertical, 1: Horizontal, 2: Vertical).
     */
    public final Long dimensions;
    /**
     * Green Blurriness [range 0..3000].
     */
    public final Double greenBlurriness;
    /**
     * Red Blurriness [range 0..3000].
     */
    public final Double redBlurriness;
    /**
     * Repeat Edge Pixels.
     */
    public final Boolean repeatEdge;

    private CreateChannelBlurOptions(Builder builder) {
        this.alphaBlurriness = builder.alphaBlurriness;
        this.blueBlurriness = builder.blueBlurriness;
        this.dimensions = builder.dimensions;
        this.greenBlurriness = builder.greenBlurriness;
        this.redBlurriness = builder.redBlurriness;
        this.repeatEdge = builder.repeatEdge;
    }

    /**
     * Creates options for `CreateChannelBlurOptions` with positional values.
     */
    public CreateChannelBlurOptions() {
        this.alphaBlurriness = null;
        this.blueBlurriness = null;
        this.dimensions = null;
        this.greenBlurriness = null;
        this.redBlurriness = null;
        this.repeatEdge = null;
    }

    /**
     * Creates options for `CreateChannelBlurOptions` with positional values.
     */
    public CreateChannelBlurOptions(Double redBlurriness) {
        this.alphaBlurriness = null;
        this.blueBlurriness = null;
        this.dimensions = null;
        this.greenBlurriness = null;
        this.redBlurriness = redBlurriness;
        this.repeatEdge = null;
    }

    /**
     * Creates options for `CreateChannelBlurOptions` with positional values.
     */
    public CreateChannelBlurOptions(Double redBlurriness, Double greenBlurriness) {
        this.alphaBlurriness = null;
        this.blueBlurriness = null;
        this.dimensions = null;
        this.greenBlurriness = greenBlurriness;
        this.redBlurriness = redBlurriness;
        this.repeatEdge = null;
    }

    /**
     * Creates options for `CreateChannelBlurOptions` with positional values.
     */
    public CreateChannelBlurOptions(Double redBlurriness, Double greenBlurriness, Double blueBlurriness) {
        this.alphaBlurriness = null;
        this.blueBlurriness = blueBlurriness;
        this.dimensions = null;
        this.greenBlurriness = greenBlurriness;
        this.redBlurriness = redBlurriness;
        this.repeatEdge = null;
    }

    /**
     * Creates options for `CreateChannelBlurOptions` with positional values.
     */
    public CreateChannelBlurOptions(Double redBlurriness, Double greenBlurriness, Double blueBlurriness, Double alphaBlurriness) {
        this.alphaBlurriness = alphaBlurriness;
        this.blueBlurriness = blueBlurriness;
        this.dimensions = null;
        this.greenBlurriness = greenBlurriness;
        this.redBlurriness = redBlurriness;
        this.repeatEdge = null;
    }

    /**
     * Creates options for `CreateChannelBlurOptions` with positional values.
     */
    public CreateChannelBlurOptions(Double redBlurriness, Double greenBlurriness, Double blueBlurriness, Double alphaBlurriness, Boolean repeatEdge) {
        this.alphaBlurriness = alphaBlurriness;
        this.blueBlurriness = blueBlurriness;
        this.dimensions = null;
        this.greenBlurriness = greenBlurriness;
        this.redBlurriness = redBlurriness;
        this.repeatEdge = repeatEdge;
    }

    /**
     * Creates options for `CreateChannelBlurOptions` with positional values.
     */
    public CreateChannelBlurOptions(Double redBlurriness, Double greenBlurriness, Double blueBlurriness, Double alphaBlurriness, Boolean repeatEdge, Long dimensions) {
        this.alphaBlurriness = alphaBlurriness;
        this.blueBlurriness = blueBlurriness;
        this.dimensions = dimensions;
        this.greenBlurriness = greenBlurriness;
        this.redBlurriness = redBlurriness;
        this.repeatEdge = repeatEdge;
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
     * Builder for {@link CreateChannelBlurOptions}.
     */
    public static final class Builder {
        private Double alphaBlurriness;
        private Double blueBlurriness;
        private Long dimensions;
        private Double greenBlurriness;
        private Double redBlurriness;
        private Boolean repeatEdge;

        /**
         * Alpha Blurriness [range 0..3000].
         */
        public Builder alphaBlurriness(Double value) {
            this.alphaBlurriness = value;
            return this;
        }

        /**
         * Blue Blurriness [range 0..3000].
         */
        public Builder blueBlurriness(Double value) {
            this.blueBlurriness = value;
            return this;
        }

        /**
         * Blur Dimensions (0: Horizontal and Vertical, 1: Horizontal, 2: Vertical).
         */
        public Builder dimensions(Long value) {
            this.dimensions = value;
            return this;
        }

        /**
         * Green Blurriness [range 0..3000].
         */
        public Builder greenBlurriness(Double value) {
            this.greenBlurriness = value;
            return this;
        }

        /**
         * Red Blurriness [range 0..3000].
         */
        public Builder redBlurriness(Double value) {
            this.redBlurriness = value;
            return this;
        }

        /**
         * Repeat Edge Pixels.
         */
        public Builder repeatEdge(Boolean value) {
            this.repeatEdge = value;
            return this;
        }

        /**
         * Builds the options.
         *
         * @return the built options
         */
        public CreateChannelBlurOptions build() {
            return new CreateChannelBlurOptions(this);
        }
    }
}
