package moe.tochi.osbtk.client;

import java.util.List;
import java.util.Map;

/**
 * Request to create the `Channel Combiner` Channel effect.
 */
public final class CreateChannelCombinerOptions {
    /**
     * From (0: RGB to HLS, 1: HLS to RGB, 2: RGB to YUV, 3: YUV to RGB, 4: Red, 5: Green, 6: Blue, 7: Alpha, 8: Lightness, 9: Hue, 10: Saturation, 11: Luminance, 12: Max RGB, 13: Min RGB).
     */
    public final Long from;
    /**
     * Invert.
     */
    public final Boolean invert;
    /**
     * Solid Alpha.
     */
    public final Boolean solidAlpha;
    /**
     * Source Layer.
     */
    public final Integer sourceLayer;
    /**
     * To (0: Red Only, 1: Green Only, 2: Blue Only, 3: Alpha Only, 4: Lightness Only, 5: Hue Only, 6: Saturation Only, 7: Grayscale, 8: Saturation Multiplied).
     */
    public final Long to;
    /**
     * Use 2nd Layer.
     */
    public final Boolean useSecondLayer;

    private CreateChannelCombinerOptions(Builder builder) {
        this.from = builder.from;
        this.invert = builder.invert;
        this.solidAlpha = builder.solidAlpha;
        this.sourceLayer = builder.sourceLayer;
        this.to = builder.to;
        this.useSecondLayer = builder.useSecondLayer;
    }

    /**
     * Creates options for `CreateChannelCombinerOptions` with positional values.
     */
    public CreateChannelCombinerOptions() {
        this.from = null;
        this.invert = null;
        this.solidAlpha = null;
        this.sourceLayer = null;
        this.to = null;
        this.useSecondLayer = null;
    }

    /**
     * Creates options for `CreateChannelCombinerOptions` with positional values.
     */
    public CreateChannelCombinerOptions(Boolean useSecondLayer) {
        this.from = null;
        this.invert = null;
        this.solidAlpha = null;
        this.sourceLayer = null;
        this.to = null;
        this.useSecondLayer = useSecondLayer;
    }

    /**
     * Creates options for `CreateChannelCombinerOptions` with positional values.
     */
    public CreateChannelCombinerOptions(Boolean useSecondLayer, Integer sourceLayer) {
        this.from = null;
        this.invert = null;
        this.solidAlpha = null;
        this.sourceLayer = sourceLayer;
        this.to = null;
        this.useSecondLayer = useSecondLayer;
    }

    /**
     * Creates options for `CreateChannelCombinerOptions` with positional values.
     */
    public CreateChannelCombinerOptions(Boolean useSecondLayer, Integer sourceLayer, Long from) {
        this.from = from;
        this.invert = null;
        this.solidAlpha = null;
        this.sourceLayer = sourceLayer;
        this.to = null;
        this.useSecondLayer = useSecondLayer;
    }

    /**
     * Creates options for `CreateChannelCombinerOptions` with positional values.
     */
    public CreateChannelCombinerOptions(Boolean useSecondLayer, Integer sourceLayer, Long from, Long to) {
        this.from = from;
        this.invert = null;
        this.solidAlpha = null;
        this.sourceLayer = sourceLayer;
        this.to = to;
        this.useSecondLayer = useSecondLayer;
    }

    /**
     * Creates options for `CreateChannelCombinerOptions` with positional values.
     */
    public CreateChannelCombinerOptions(Boolean useSecondLayer, Integer sourceLayer, Long from, Long to, Boolean invert) {
        this.from = from;
        this.invert = invert;
        this.solidAlpha = null;
        this.sourceLayer = sourceLayer;
        this.to = to;
        this.useSecondLayer = useSecondLayer;
    }

    /**
     * Creates options for `CreateChannelCombinerOptions` with positional values.
     */
    public CreateChannelCombinerOptions(Boolean useSecondLayer, Integer sourceLayer, Long from, Long to, Boolean invert, Boolean solidAlpha) {
        this.from = from;
        this.invert = invert;
        this.solidAlpha = solidAlpha;
        this.sourceLayer = sourceLayer;
        this.to = to;
        this.useSecondLayer = useSecondLayer;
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
     * Builder for {@link CreateChannelCombinerOptions}.
     */
    public static final class Builder {
        private Long from;
        private Boolean invert;
        private Boolean solidAlpha;
        private Integer sourceLayer;
        private Long to;
        private Boolean useSecondLayer;

        /**
         * From (0: RGB to HLS, 1: HLS to RGB, 2: RGB to YUV, 3: YUV to RGB, 4: Red, 5: Green, 6: Blue, 7: Alpha, 8: Lightness, 9: Hue, 10: Saturation, 11: Luminance, 12: Max RGB, 13: Min RGB).
         */
        public Builder from(Long value) {
            this.from = value;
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
         * Solid Alpha.
         */
        public Builder solidAlpha(Boolean value) {
            this.solidAlpha = value;
            return this;
        }

        /**
         * Source Layer.
         */
        public Builder sourceLayer(Integer value) {
            this.sourceLayer = value;
            return this;
        }

        /**
         * To (0: Red Only, 1: Green Only, 2: Blue Only, 3: Alpha Only, 4: Lightness Only, 5: Hue Only, 6: Saturation Only, 7: Grayscale, 8: Saturation Multiplied).
         */
        public Builder to(Long value) {
            this.to = value;
            return this;
        }

        /**
         * Use 2nd Layer.
         */
        public Builder useSecondLayer(Boolean value) {
            this.useSecondLayer = value;
            return this;
        }

        /**
         * Builds the options.
         *
         * @return the built options
         */
        public CreateChannelCombinerOptions build() {
            return new CreateChannelCombinerOptions(this);
        }
    }
}
