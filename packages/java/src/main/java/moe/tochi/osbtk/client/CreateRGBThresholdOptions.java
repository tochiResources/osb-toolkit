package moe.tochi.osbtk.client;

import java.util.List;
import java.util.Map;

/**
 * Request to create the `RGB Threshold` Stylize effect.
 */
public final class CreateRGBThresholdOptions {
    /**
     * Blend w. Original [range 0..100].
     */
    public final Double blend;
    /**
     * Blue Threshold [range 0..255].
     */
    public final Double blueThreshold;
    /**
     * Green Threshold [range 0..255].
     */
    public final Double greenThreshold;
    /**
     * Invert Blue Channel.
     */
    public final Boolean invertBlue;
    /**
     * Invert Green Channel.
     */
    public final Boolean invertGreen;
    /**
     * Invert Red Channel.
     */
    public final Boolean invertRed;
    /**
     * Red Threshold [range 0..255].
     */
    public final Double redThreshold;

    private CreateRGBThresholdOptions(Builder builder) {
        this.blend = builder.blend;
        this.blueThreshold = builder.blueThreshold;
        this.greenThreshold = builder.greenThreshold;
        this.invertBlue = builder.invertBlue;
        this.invertGreen = builder.invertGreen;
        this.invertRed = builder.invertRed;
        this.redThreshold = builder.redThreshold;
    }

    /**
     * Creates options for `CreateRGBThresholdOptions` with positional values.
     */
    public CreateRGBThresholdOptions() {
        this.blend = null;
        this.blueThreshold = null;
        this.greenThreshold = null;
        this.invertBlue = null;
        this.invertGreen = null;
        this.invertRed = null;
        this.redThreshold = null;
    }

    /**
     * Creates options for `CreateRGBThresholdOptions` with positional values.
     */
    public CreateRGBThresholdOptions(Double redThreshold) {
        this.blend = null;
        this.blueThreshold = null;
        this.greenThreshold = null;
        this.invertBlue = null;
        this.invertGreen = null;
        this.invertRed = null;
        this.redThreshold = redThreshold;
    }

    /**
     * Creates options for `CreateRGBThresholdOptions` with positional values.
     */
    public CreateRGBThresholdOptions(Double redThreshold, Double greenThreshold) {
        this.blend = null;
        this.blueThreshold = null;
        this.greenThreshold = greenThreshold;
        this.invertBlue = null;
        this.invertGreen = null;
        this.invertRed = null;
        this.redThreshold = redThreshold;
    }

    /**
     * Creates options for `CreateRGBThresholdOptions` with positional values.
     */
    public CreateRGBThresholdOptions(Double redThreshold, Double greenThreshold, Double blueThreshold) {
        this.blend = null;
        this.blueThreshold = blueThreshold;
        this.greenThreshold = greenThreshold;
        this.invertBlue = null;
        this.invertGreen = null;
        this.invertRed = null;
        this.redThreshold = redThreshold;
    }

    /**
     * Creates options for `CreateRGBThresholdOptions` with positional values.
     */
    public CreateRGBThresholdOptions(Double redThreshold, Double greenThreshold, Double blueThreshold, Boolean invertRed) {
        this.blend = null;
        this.blueThreshold = blueThreshold;
        this.greenThreshold = greenThreshold;
        this.invertBlue = null;
        this.invertGreen = null;
        this.invertRed = invertRed;
        this.redThreshold = redThreshold;
    }

    /**
     * Creates options for `CreateRGBThresholdOptions` with positional values.
     */
    public CreateRGBThresholdOptions(Double redThreshold, Double greenThreshold, Double blueThreshold, Boolean invertRed, Boolean invertGreen) {
        this.blend = null;
        this.blueThreshold = blueThreshold;
        this.greenThreshold = greenThreshold;
        this.invertBlue = null;
        this.invertGreen = invertGreen;
        this.invertRed = invertRed;
        this.redThreshold = redThreshold;
    }

    /**
     * Creates options for `CreateRGBThresholdOptions` with positional values.
     */
    public CreateRGBThresholdOptions(Double redThreshold, Double greenThreshold, Double blueThreshold, Boolean invertRed, Boolean invertGreen, Boolean invertBlue) {
        this.blend = null;
        this.blueThreshold = blueThreshold;
        this.greenThreshold = greenThreshold;
        this.invertBlue = invertBlue;
        this.invertGreen = invertGreen;
        this.invertRed = invertRed;
        this.redThreshold = redThreshold;
    }

    /**
     * Creates options for `CreateRGBThresholdOptions` with positional values.
     */
    public CreateRGBThresholdOptions(Double redThreshold, Double greenThreshold, Double blueThreshold, Boolean invertRed, Boolean invertGreen, Boolean invertBlue, Double blend) {
        this.blend = blend;
        this.blueThreshold = blueThreshold;
        this.greenThreshold = greenThreshold;
        this.invertBlue = invertBlue;
        this.invertGreen = invertGreen;
        this.invertRed = invertRed;
        this.redThreshold = redThreshold;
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
     * Builder for {@link CreateRGBThresholdOptions}.
     */
    public static final class Builder {
        private Double blend;
        private Double blueThreshold;
        private Double greenThreshold;
        private Boolean invertBlue;
        private Boolean invertGreen;
        private Boolean invertRed;
        private Double redThreshold;

        /**
         * Blend w. Original [range 0..100].
         */
        public Builder blend(Double value) {
            this.blend = value;
            return this;
        }

        /**
         * Blue Threshold [range 0..255].
         */
        public Builder blueThreshold(Double value) {
            this.blueThreshold = value;
            return this;
        }

        /**
         * Green Threshold [range 0..255].
         */
        public Builder greenThreshold(Double value) {
            this.greenThreshold = value;
            return this;
        }

        /**
         * Invert Blue Channel.
         */
        public Builder invertBlue(Boolean value) {
            this.invertBlue = value;
            return this;
        }

        /**
         * Invert Green Channel.
         */
        public Builder invertGreen(Boolean value) {
            this.invertGreen = value;
            return this;
        }

        /**
         * Invert Red Channel.
         */
        public Builder invertRed(Boolean value) {
            this.invertRed = value;
            return this;
        }

        /**
         * Red Threshold [range 0..255].
         */
        public Builder redThreshold(Double value) {
            this.redThreshold = value;
            return this;
        }

        /**
         * Builds the options.
         *
         * @return the built options
         */
        public CreateRGBThresholdOptions build() {
            return new CreateRGBThresholdOptions(this);
        }
    }
}
