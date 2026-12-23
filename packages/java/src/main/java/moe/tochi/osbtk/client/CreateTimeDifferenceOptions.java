package moe.tochi.osbtk.client;

import java.util.List;
import java.util.Map;

/**
 * Request to create the `Time Difference` Time effect.
 */
public final class CreateTimeDifferenceOptions {
    /**
     * Absolute Difference.
     */
    public final Boolean absoluteDifference;
    /**
     * Alpha Channel (0: Original, 1: Target, 2: Blend, 3: Max, 4: Full On, 5: Lightness Of Result, 6: Max Of Result, 7: Alpha Difference, 8: Alpha Difference Only).
     */
    public final Long alphaChannel;
    /**
     * Contrast [range 0..100].
     */
    public final Double contrast;
    /**
     * Target.
     */
    public final Integer targetLayer;
    /**
     * Time Offset (sec) [range -30..30].
     */
    public final Double timeOffset;

    private CreateTimeDifferenceOptions(Builder builder) {
        this.absoluteDifference = builder.absoluteDifference;
        this.alphaChannel = builder.alphaChannel;
        this.contrast = builder.contrast;
        this.targetLayer = builder.targetLayer;
        this.timeOffset = builder.timeOffset;
    }

    /**
     * Creates options for `CreateTimeDifferenceOptions` with positional values.
     */
    public CreateTimeDifferenceOptions() {
        this.absoluteDifference = null;
        this.alphaChannel = null;
        this.contrast = null;
        this.targetLayer = null;
        this.timeOffset = null;
    }

    /**
     * Creates options for `CreateTimeDifferenceOptions` with positional values.
     */
    public CreateTimeDifferenceOptions(Integer targetLayer) {
        this.absoluteDifference = null;
        this.alphaChannel = null;
        this.contrast = null;
        this.targetLayer = targetLayer;
        this.timeOffset = null;
    }

    /**
     * Creates options for `CreateTimeDifferenceOptions` with positional values.
     */
    public CreateTimeDifferenceOptions(Integer targetLayer, Double timeOffset) {
        this.absoluteDifference = null;
        this.alphaChannel = null;
        this.contrast = null;
        this.targetLayer = targetLayer;
        this.timeOffset = timeOffset;
    }

    /**
     * Creates options for `CreateTimeDifferenceOptions` with positional values.
     */
    public CreateTimeDifferenceOptions(Integer targetLayer, Double timeOffset, Double contrast) {
        this.absoluteDifference = null;
        this.alphaChannel = null;
        this.contrast = contrast;
        this.targetLayer = targetLayer;
        this.timeOffset = timeOffset;
    }

    /**
     * Creates options for `CreateTimeDifferenceOptions` with positional values.
     */
    public CreateTimeDifferenceOptions(Integer targetLayer, Double timeOffset, Double contrast, Boolean absoluteDifference) {
        this.absoluteDifference = absoluteDifference;
        this.alphaChannel = null;
        this.contrast = contrast;
        this.targetLayer = targetLayer;
        this.timeOffset = timeOffset;
    }

    /**
     * Creates options for `CreateTimeDifferenceOptions` with positional values.
     */
    public CreateTimeDifferenceOptions(Integer targetLayer, Double timeOffset, Double contrast, Boolean absoluteDifference, Long alphaChannel) {
        this.absoluteDifference = absoluteDifference;
        this.alphaChannel = alphaChannel;
        this.contrast = contrast;
        this.targetLayer = targetLayer;
        this.timeOffset = timeOffset;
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
     * Builder for {@link CreateTimeDifferenceOptions}.
     */
    public static final class Builder {
        private Boolean absoluteDifference;
        private Long alphaChannel;
        private Double contrast;
        private Integer targetLayer;
        private Double timeOffset;

        /**
         * Absolute Difference.
         */
        public Builder absoluteDifference(Boolean value) {
            this.absoluteDifference = value;
            return this;
        }

        /**
         * Alpha Channel (0: Original, 1: Target, 2: Blend, 3: Max, 4: Full On, 5: Lightness Of Result, 6: Max Of Result, 7: Alpha Difference, 8: Alpha Difference Only).
         */
        public Builder alphaChannel(Long value) {
            this.alphaChannel = value;
            return this;
        }

        /**
         * Contrast [range 0..100].
         */
        public Builder contrast(Double value) {
            this.contrast = value;
            return this;
        }

        /**
         * Target.
         */
        public Builder targetLayer(Integer value) {
            this.targetLayer = value;
            return this;
        }

        /**
         * Time Offset (sec) [range -30..30].
         */
        public Builder timeOffset(Double value) {
            this.timeOffset = value;
            return this;
        }

        /**
         * Builds the options.
         *
         * @return the built options
         */
        public CreateTimeDifferenceOptions build() {
            return new CreateTimeDifferenceOptions(this);
        }
    }
}
