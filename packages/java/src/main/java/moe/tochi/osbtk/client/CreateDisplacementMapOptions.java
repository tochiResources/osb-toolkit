package moe.tochi.osbtk.client;

import java.util.List;
import java.util.Map;

/**
 * Request to create the `Displacement Map` Distort effect.
 */
public final class CreateDisplacementMapOptions {
    /**
     * Displacement Map Behavior (0: Center Map, 1: Stretch Map to Fit, 2: Tile Map).
     */
    public final Long displacementMapBehavior;
    /**
     * Displacement Map Layer.
     */
    public final Integer displacementMapLayer;
    /**
     * Expand Output.
     */
    public final Boolean expandOutput;
    /**
     * Max Horizontal Displacement [range -32000..32000].
     */
    public final Double maxHorizontal;
    /**
     * Max Vertical Displacement [range -32000..32000].
     */
    public final Double maxVertical;
    /**
     * Use For Horizontal Displacement (0: Red, 1: Green, 2: Blue, 3: Alpha, 4: Luminance, 5: Hue, 6: Lightness, 7: Saturation, 8: Full, 9: Half, 10: Off).
     */
    public final Long useForHorizontal;
    /**
     * Use For Vertical Displacement (0: Red, 1: Green, 2: Blue, 3: Alpha, 4: Luminance, 5: Hue, 6: Lightness, 7: Saturation, 8: Full, 9: Half, 10: Off).
     */
    public final Long useForVertical;
    /**
     * Wrap Pixels Around.
     */
    public final Boolean wrapPixelsAround;

    private CreateDisplacementMapOptions(Builder builder) {
        this.displacementMapBehavior = builder.displacementMapBehavior;
        this.displacementMapLayer = builder.displacementMapLayer;
        this.expandOutput = builder.expandOutput;
        this.maxHorizontal = builder.maxHorizontal;
        this.maxVertical = builder.maxVertical;
        this.useForHorizontal = builder.useForHorizontal;
        this.useForVertical = builder.useForVertical;
        this.wrapPixelsAround = builder.wrapPixelsAround;
    }

    /**
     * Creates options for `CreateDisplacementMapOptions` with positional values.
     */
    public CreateDisplacementMapOptions() {
        this.displacementMapBehavior = null;
        this.displacementMapLayer = null;
        this.expandOutput = null;
        this.maxHorizontal = null;
        this.maxVertical = null;
        this.useForHorizontal = null;
        this.useForVertical = null;
        this.wrapPixelsAround = null;
    }

    /**
     * Creates options for `CreateDisplacementMapOptions` with positional values.
     */
    public CreateDisplacementMapOptions(Integer displacementMapLayer) {
        this.displacementMapBehavior = null;
        this.displacementMapLayer = displacementMapLayer;
        this.expandOutput = null;
        this.maxHorizontal = null;
        this.maxVertical = null;
        this.useForHorizontal = null;
        this.useForVertical = null;
        this.wrapPixelsAround = null;
    }

    /**
     * Creates options for `CreateDisplacementMapOptions` with positional values.
     */
    public CreateDisplacementMapOptions(Integer displacementMapLayer, Long useForHorizontal) {
        this.displacementMapBehavior = null;
        this.displacementMapLayer = displacementMapLayer;
        this.expandOutput = null;
        this.maxHorizontal = null;
        this.maxVertical = null;
        this.useForHorizontal = useForHorizontal;
        this.useForVertical = null;
        this.wrapPixelsAround = null;
    }

    /**
     * Creates options for `CreateDisplacementMapOptions` with positional values.
     */
    public CreateDisplacementMapOptions(Integer displacementMapLayer, Long useForHorizontal, Double maxHorizontal) {
        this.displacementMapBehavior = null;
        this.displacementMapLayer = displacementMapLayer;
        this.expandOutput = null;
        this.maxHorizontal = maxHorizontal;
        this.maxVertical = null;
        this.useForHorizontal = useForHorizontal;
        this.useForVertical = null;
        this.wrapPixelsAround = null;
    }

    /**
     * Creates options for `CreateDisplacementMapOptions` with positional values.
     */
    public CreateDisplacementMapOptions(Integer displacementMapLayer, Long useForHorizontal, Double maxHorizontal, Long useForVertical) {
        this.displacementMapBehavior = null;
        this.displacementMapLayer = displacementMapLayer;
        this.expandOutput = null;
        this.maxHorizontal = maxHorizontal;
        this.maxVertical = null;
        this.useForHorizontal = useForHorizontal;
        this.useForVertical = useForVertical;
        this.wrapPixelsAround = null;
    }

    /**
     * Creates options for `CreateDisplacementMapOptions` with positional values.
     */
    public CreateDisplacementMapOptions(Integer displacementMapLayer, Long useForHorizontal, Double maxHorizontal, Long useForVertical, Double maxVertical) {
        this.displacementMapBehavior = null;
        this.displacementMapLayer = displacementMapLayer;
        this.expandOutput = null;
        this.maxHorizontal = maxHorizontal;
        this.maxVertical = maxVertical;
        this.useForHorizontal = useForHorizontal;
        this.useForVertical = useForVertical;
        this.wrapPixelsAround = null;
    }

    /**
     * Creates options for `CreateDisplacementMapOptions` with positional values.
     */
    public CreateDisplacementMapOptions(Integer displacementMapLayer, Long useForHorizontal, Double maxHorizontal, Long useForVertical, Double maxVertical, Long displacementMapBehavior) {
        this.displacementMapBehavior = displacementMapBehavior;
        this.displacementMapLayer = displacementMapLayer;
        this.expandOutput = null;
        this.maxHorizontal = maxHorizontal;
        this.maxVertical = maxVertical;
        this.useForHorizontal = useForHorizontal;
        this.useForVertical = useForVertical;
        this.wrapPixelsAround = null;
    }

    /**
     * Creates options for `CreateDisplacementMapOptions` with positional values.
     */
    public CreateDisplacementMapOptions(Integer displacementMapLayer, Long useForHorizontal, Double maxHorizontal, Long useForVertical, Double maxVertical, Long displacementMapBehavior, Boolean wrapPixelsAround) {
        this.displacementMapBehavior = displacementMapBehavior;
        this.displacementMapLayer = displacementMapLayer;
        this.expandOutput = null;
        this.maxHorizontal = maxHorizontal;
        this.maxVertical = maxVertical;
        this.useForHorizontal = useForHorizontal;
        this.useForVertical = useForVertical;
        this.wrapPixelsAround = wrapPixelsAround;
    }

    /**
     * Creates options for `CreateDisplacementMapOptions` with positional values.
     */
    public CreateDisplacementMapOptions(Integer displacementMapLayer, Long useForHorizontal, Double maxHorizontal, Long useForVertical, Double maxVertical, Long displacementMapBehavior, Boolean wrapPixelsAround, Boolean expandOutput) {
        this.displacementMapBehavior = displacementMapBehavior;
        this.displacementMapLayer = displacementMapLayer;
        this.expandOutput = expandOutput;
        this.maxHorizontal = maxHorizontal;
        this.maxVertical = maxVertical;
        this.useForHorizontal = useForHorizontal;
        this.useForVertical = useForVertical;
        this.wrapPixelsAround = wrapPixelsAround;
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
     * Builder for {@link CreateDisplacementMapOptions}.
     */
    public static final class Builder {
        private Long displacementMapBehavior;
        private Integer displacementMapLayer;
        private Boolean expandOutput;
        private Double maxHorizontal;
        private Double maxVertical;
        private Long useForHorizontal;
        private Long useForVertical;
        private Boolean wrapPixelsAround;

        /**
         * Displacement Map Behavior (0: Center Map, 1: Stretch Map to Fit, 2: Tile Map).
         */
        public Builder displacementMapBehavior(Long value) {
            this.displacementMapBehavior = value;
            return this;
        }

        /**
         * Displacement Map Layer.
         */
        public Builder displacementMapLayer(Integer value) {
            this.displacementMapLayer = value;
            return this;
        }

        /**
         * Expand Output.
         */
        public Builder expandOutput(Boolean value) {
            this.expandOutput = value;
            return this;
        }

        /**
         * Max Horizontal Displacement [range -32000..32000].
         */
        public Builder maxHorizontal(Double value) {
            this.maxHorizontal = value;
            return this;
        }

        /**
         * Max Vertical Displacement [range -32000..32000].
         */
        public Builder maxVertical(Double value) {
            this.maxVertical = value;
            return this;
        }

        /**
         * Use For Horizontal Displacement (0: Red, 1: Green, 2: Blue, 3: Alpha, 4: Luminance, 5: Hue, 6: Lightness, 7: Saturation, 8: Full, 9: Half, 10: Off).
         */
        public Builder useForHorizontal(Long value) {
            this.useForHorizontal = value;
            return this;
        }

        /**
         * Use For Vertical Displacement (0: Red, 1: Green, 2: Blue, 3: Alpha, 4: Luminance, 5: Hue, 6: Lightness, 7: Saturation, 8: Full, 9: Half, 10: Off).
         */
        public Builder useForVertical(Long value) {
            this.useForVertical = value;
            return this;
        }

        /**
         * Wrap Pixels Around.
         */
        public Builder wrapPixelsAround(Boolean value) {
            this.wrapPixelsAround = value;
            return this;
        }

        /**
         * Builds the options.
         *
         * @return the built options
         */
        public CreateDisplacementMapOptions build() {
            return new CreateDisplacementMapOptions(this);
        }
    }
}
