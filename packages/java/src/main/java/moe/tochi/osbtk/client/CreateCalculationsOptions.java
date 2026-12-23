package moe.tochi.osbtk.client;

import java.util.List;
import java.util.Map;

/**
 * Request to create the `Calculations` Channel effect.
 */
public final class CreateCalculationsOptions {
    /**
     * Blending Mode (0: Normal, 1: Darken, 2: Multiply, 3: Color Burn, 4: Linear Burn, 5: Add, 6: Lighten, 7: Screen, 8: Color Dodge, 9: Linear Dodge, 10: Overlay, 11: Soft Light, 12: Hard Light, 13: Linear Light, 14: Vivid Light, 15: Pin Light, 16: Hard Mix, 17: Difference, 18: Exclusion, 19: Hue, 20: Saturation, 21: Luminosity).
     */
    public final Long blendingMode;
    /**
     * Input Channel (0: RGBA, 1: Gray, 2: Red, 3: Green, 4: Blue, 5: Alpha).
     */
    public final Long inputChannel;
    /**
     * Invert Input.
     */
    public final Boolean invertInput;
    /**
     * Invert Second Layer.
     */
    public final Boolean invertSecondLayer;
    /**
     * Preserve Transparency.
     */
    public final Boolean preserveTransparency;
    /**
     * Second Layer.
     */
    public final Integer secondLayer;
    /**
     * Second Layer Channel (0: RGBA, 1: Gray, 2: Red, 3: Green, 4: Blue, 5: Alpha).
     */
    public final Long secondLayerChannel;
    /**
     * Second Layer Opacity [range 0..100].
     */
    public final Double secondLayerOpacity;
    /**
     * Stretch Second Layer to Fit.
     */
    public final Boolean stretchSecondLayerToFit;

    private CreateCalculationsOptions(Builder builder) {
        this.blendingMode = builder.blendingMode;
        this.inputChannel = builder.inputChannel;
        this.invertInput = builder.invertInput;
        this.invertSecondLayer = builder.invertSecondLayer;
        this.preserveTransparency = builder.preserveTransparency;
        this.secondLayer = builder.secondLayer;
        this.secondLayerChannel = builder.secondLayerChannel;
        this.secondLayerOpacity = builder.secondLayerOpacity;
        this.stretchSecondLayerToFit = builder.stretchSecondLayerToFit;
    }

    /**
     * Creates options for `CreateCalculationsOptions` with positional values.
     */
    public CreateCalculationsOptions() {
        this.blendingMode = null;
        this.inputChannel = null;
        this.invertInput = null;
        this.invertSecondLayer = null;
        this.preserveTransparency = null;
        this.secondLayer = null;
        this.secondLayerChannel = null;
        this.secondLayerOpacity = null;
        this.stretchSecondLayerToFit = null;
    }

    /**
     * Creates options for `CreateCalculationsOptions` with positional values.
     */
    public CreateCalculationsOptions(Long inputChannel) {
        this.blendingMode = null;
        this.inputChannel = inputChannel;
        this.invertInput = null;
        this.invertSecondLayer = null;
        this.preserveTransparency = null;
        this.secondLayer = null;
        this.secondLayerChannel = null;
        this.secondLayerOpacity = null;
        this.stretchSecondLayerToFit = null;
    }

    /**
     * Creates options for `CreateCalculationsOptions` with positional values.
     */
    public CreateCalculationsOptions(Long inputChannel, Boolean invertInput) {
        this.blendingMode = null;
        this.inputChannel = inputChannel;
        this.invertInput = invertInput;
        this.invertSecondLayer = null;
        this.preserveTransparency = null;
        this.secondLayer = null;
        this.secondLayerChannel = null;
        this.secondLayerOpacity = null;
        this.stretchSecondLayerToFit = null;
    }

    /**
     * Creates options for `CreateCalculationsOptions` with positional values.
     */
    public CreateCalculationsOptions(Long inputChannel, Boolean invertInput, Integer secondLayer) {
        this.blendingMode = null;
        this.inputChannel = inputChannel;
        this.invertInput = invertInput;
        this.invertSecondLayer = null;
        this.preserveTransparency = null;
        this.secondLayer = secondLayer;
        this.secondLayerChannel = null;
        this.secondLayerOpacity = null;
        this.stretchSecondLayerToFit = null;
    }

    /**
     * Creates options for `CreateCalculationsOptions` with positional values.
     */
    public CreateCalculationsOptions(Long inputChannel, Boolean invertInput, Integer secondLayer, Long secondLayerChannel) {
        this.blendingMode = null;
        this.inputChannel = inputChannel;
        this.invertInput = invertInput;
        this.invertSecondLayer = null;
        this.preserveTransparency = null;
        this.secondLayer = secondLayer;
        this.secondLayerChannel = secondLayerChannel;
        this.secondLayerOpacity = null;
        this.stretchSecondLayerToFit = null;
    }

    /**
     * Creates options for `CreateCalculationsOptions` with positional values.
     */
    public CreateCalculationsOptions(Long inputChannel, Boolean invertInput, Integer secondLayer, Long secondLayerChannel, Double secondLayerOpacity) {
        this.blendingMode = null;
        this.inputChannel = inputChannel;
        this.invertInput = invertInput;
        this.invertSecondLayer = null;
        this.preserveTransparency = null;
        this.secondLayer = secondLayer;
        this.secondLayerChannel = secondLayerChannel;
        this.secondLayerOpacity = secondLayerOpacity;
        this.stretchSecondLayerToFit = null;
    }

    /**
     * Creates options for `CreateCalculationsOptions` with positional values.
     */
    public CreateCalculationsOptions(Long inputChannel, Boolean invertInput, Integer secondLayer, Long secondLayerChannel, Double secondLayerOpacity, Boolean invertSecondLayer) {
        this.blendingMode = null;
        this.inputChannel = inputChannel;
        this.invertInput = invertInput;
        this.invertSecondLayer = invertSecondLayer;
        this.preserveTransparency = null;
        this.secondLayer = secondLayer;
        this.secondLayerChannel = secondLayerChannel;
        this.secondLayerOpacity = secondLayerOpacity;
        this.stretchSecondLayerToFit = null;
    }

    /**
     * Creates options for `CreateCalculationsOptions` with positional values.
     */
    public CreateCalculationsOptions(Long inputChannel, Boolean invertInput, Integer secondLayer, Long secondLayerChannel, Double secondLayerOpacity, Boolean invertSecondLayer, Boolean stretchSecondLayerToFit) {
        this.blendingMode = null;
        this.inputChannel = inputChannel;
        this.invertInput = invertInput;
        this.invertSecondLayer = invertSecondLayer;
        this.preserveTransparency = null;
        this.secondLayer = secondLayer;
        this.secondLayerChannel = secondLayerChannel;
        this.secondLayerOpacity = secondLayerOpacity;
        this.stretchSecondLayerToFit = stretchSecondLayerToFit;
    }

    /**
     * Creates options for `CreateCalculationsOptions` with positional values.
     */
    public CreateCalculationsOptions(Long inputChannel, Boolean invertInput, Integer secondLayer, Long secondLayerChannel, Double secondLayerOpacity, Boolean invertSecondLayer, Boolean stretchSecondLayerToFit, Long blendingMode) {
        this.blendingMode = blendingMode;
        this.inputChannel = inputChannel;
        this.invertInput = invertInput;
        this.invertSecondLayer = invertSecondLayer;
        this.preserveTransparency = null;
        this.secondLayer = secondLayer;
        this.secondLayerChannel = secondLayerChannel;
        this.secondLayerOpacity = secondLayerOpacity;
        this.stretchSecondLayerToFit = stretchSecondLayerToFit;
    }

    /**
     * Creates options for `CreateCalculationsOptions` with positional values.
     */
    public CreateCalculationsOptions(Long inputChannel, Boolean invertInput, Integer secondLayer, Long secondLayerChannel, Double secondLayerOpacity, Boolean invertSecondLayer, Boolean stretchSecondLayerToFit, Long blendingMode, Boolean preserveTransparency) {
        this.blendingMode = blendingMode;
        this.inputChannel = inputChannel;
        this.invertInput = invertInput;
        this.invertSecondLayer = invertSecondLayer;
        this.preserveTransparency = preserveTransparency;
        this.secondLayer = secondLayer;
        this.secondLayerChannel = secondLayerChannel;
        this.secondLayerOpacity = secondLayerOpacity;
        this.stretchSecondLayerToFit = stretchSecondLayerToFit;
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
     * Builder for {@link CreateCalculationsOptions}.
     */
    public static final class Builder {
        private Long blendingMode;
        private Long inputChannel;
        private Boolean invertInput;
        private Boolean invertSecondLayer;
        private Boolean preserveTransparency;
        private Integer secondLayer;
        private Long secondLayerChannel;
        private Double secondLayerOpacity;
        private Boolean stretchSecondLayerToFit;

        /**
         * Blending Mode (0: Normal, 1: Darken, 2: Multiply, 3: Color Burn, 4: Linear Burn, 5: Add, 6: Lighten, 7: Screen, 8: Color Dodge, 9: Linear Dodge, 10: Overlay, 11: Soft Light, 12: Hard Light, 13: Linear Light, 14: Vivid Light, 15: Pin Light, 16: Hard Mix, 17: Difference, 18: Exclusion, 19: Hue, 20: Saturation, 21: Luminosity).
         */
        public Builder blendingMode(Long value) {
            this.blendingMode = value;
            return this;
        }

        /**
         * Input Channel (0: RGBA, 1: Gray, 2: Red, 3: Green, 4: Blue, 5: Alpha).
         */
        public Builder inputChannel(Long value) {
            this.inputChannel = value;
            return this;
        }

        /**
         * Invert Input.
         */
        public Builder invertInput(Boolean value) {
            this.invertInput = value;
            return this;
        }

        /**
         * Invert Second Layer.
         */
        public Builder invertSecondLayer(Boolean value) {
            this.invertSecondLayer = value;
            return this;
        }

        /**
         * Preserve Transparency.
         */
        public Builder preserveTransparency(Boolean value) {
            this.preserveTransparency = value;
            return this;
        }

        /**
         * Second Layer.
         */
        public Builder secondLayer(Integer value) {
            this.secondLayer = value;
            return this;
        }

        /**
         * Second Layer Channel (0: RGBA, 1: Gray, 2: Red, 3: Green, 4: Blue, 5: Alpha).
         */
        public Builder secondLayerChannel(Long value) {
            this.secondLayerChannel = value;
            return this;
        }

        /**
         * Second Layer Opacity [range 0..100].
         */
        public Builder secondLayerOpacity(Double value) {
            this.secondLayerOpacity = value;
            return this;
        }

        /**
         * Stretch Second Layer to Fit.
         */
        public Builder stretchSecondLayerToFit(Boolean value) {
            this.stretchSecondLayerToFit = value;
            return this;
        }

        /**
         * Builds the options.
         *
         * @return the built options
         */
        public CreateCalculationsOptions build() {
            return new CreateCalculationsOptions(this);
        }
    }
}
