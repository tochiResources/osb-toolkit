package moe.tochi.osbtk.client;

import java.util.List;
import java.util.Map;

/**
 * Request to create the `Color Link` Color Correction effect.
 */
public final class CreateColorLinkOptions {
    /**
     * Blending Mode (0: Normal, 1: Add, 2: Multiply, 3: Screen, 4: Overlay, 5: Soft Light, 6: Hard Light, 7: Darken, 8: Lighten, 9: Difference, 10: Hue, 11: Color, 12: Luminosity).
     */
    public final Long blendingMode;
    /**
     * Clip [range 0..100].
     */
    public final Double clip;
    /**
     * Opacity [range 0..100].
     */
    public final Double opacity;
    /**
     * Sample (0: Average, 1: Median, 2: Brightest, 3: Darkest, 4: Max RGB, 5: Min RGB, 6: Average Alpha, 7: Median Alpha, 8: Max Alpha, 9: Min Alpha).
     */
    public final Long sampleSource;
    /**
     * Source Layer.
     */
    public final Integer sourceLayer;
    /**
     * Stencil Original Alpha.
     */
    public final Boolean stencilOriginalAlpha;

    private CreateColorLinkOptions(Builder builder) {
        this.blendingMode = builder.blendingMode;
        this.clip = builder.clip;
        this.opacity = builder.opacity;
        this.sampleSource = builder.sampleSource;
        this.sourceLayer = builder.sourceLayer;
        this.stencilOriginalAlpha = builder.stencilOriginalAlpha;
    }

    /**
     * Creates options for `CreateColorLinkOptions` with positional values.
     */
    public CreateColorLinkOptions() {
        this.blendingMode = null;
        this.clip = null;
        this.opacity = null;
        this.sampleSource = null;
        this.sourceLayer = null;
        this.stencilOriginalAlpha = null;
    }

    /**
     * Creates options for `CreateColorLinkOptions` with positional values.
     */
    public CreateColorLinkOptions(Integer sourceLayer) {
        this.blendingMode = null;
        this.clip = null;
        this.opacity = null;
        this.sampleSource = null;
        this.sourceLayer = sourceLayer;
        this.stencilOriginalAlpha = null;
    }

    /**
     * Creates options for `CreateColorLinkOptions` with positional values.
     */
    public CreateColorLinkOptions(Integer sourceLayer, Long sampleSource) {
        this.blendingMode = null;
        this.clip = null;
        this.opacity = null;
        this.sampleSource = sampleSource;
        this.sourceLayer = sourceLayer;
        this.stencilOriginalAlpha = null;
    }

    /**
     * Creates options for `CreateColorLinkOptions` with positional values.
     */
    public CreateColorLinkOptions(Integer sourceLayer, Long sampleSource, Double clip) {
        this.blendingMode = null;
        this.clip = clip;
        this.opacity = null;
        this.sampleSource = sampleSource;
        this.sourceLayer = sourceLayer;
        this.stencilOriginalAlpha = null;
    }

    /**
     * Creates options for `CreateColorLinkOptions` with positional values.
     */
    public CreateColorLinkOptions(Integer sourceLayer, Long sampleSource, Double clip, Boolean stencilOriginalAlpha) {
        this.blendingMode = null;
        this.clip = clip;
        this.opacity = null;
        this.sampleSource = sampleSource;
        this.sourceLayer = sourceLayer;
        this.stencilOriginalAlpha = stencilOriginalAlpha;
    }

    /**
     * Creates options for `CreateColorLinkOptions` with positional values.
     */
    public CreateColorLinkOptions(Integer sourceLayer, Long sampleSource, Double clip, Boolean stencilOriginalAlpha, Double opacity) {
        this.blendingMode = null;
        this.clip = clip;
        this.opacity = opacity;
        this.sampleSource = sampleSource;
        this.sourceLayer = sourceLayer;
        this.stencilOriginalAlpha = stencilOriginalAlpha;
    }

    /**
     * Creates options for `CreateColorLinkOptions` with positional values.
     */
    public CreateColorLinkOptions(Integer sourceLayer, Long sampleSource, Double clip, Boolean stencilOriginalAlpha, Double opacity, Long blendingMode) {
        this.blendingMode = blendingMode;
        this.clip = clip;
        this.opacity = opacity;
        this.sampleSource = sampleSource;
        this.sourceLayer = sourceLayer;
        this.stencilOriginalAlpha = stencilOriginalAlpha;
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
     * Builder for {@link CreateColorLinkOptions}.
     */
    public static final class Builder {
        private Long blendingMode;
        private Double clip;
        private Double opacity;
        private Long sampleSource;
        private Integer sourceLayer;
        private Boolean stencilOriginalAlpha;

        /**
         * Blending Mode (0: Normal, 1: Add, 2: Multiply, 3: Screen, 4: Overlay, 5: Soft Light, 6: Hard Light, 7: Darken, 8: Lighten, 9: Difference, 10: Hue, 11: Color, 12: Luminosity).
         */
        public Builder blendingMode(Long value) {
            this.blendingMode = value;
            return this;
        }

        /**
         * Clip [range 0..100].
         */
        public Builder clip(Double value) {
            this.clip = value;
            return this;
        }

        /**
         * Opacity [range 0..100].
         */
        public Builder opacity(Double value) {
            this.opacity = value;
            return this;
        }

        /**
         * Sample (0: Average, 1: Median, 2: Brightest, 3: Darkest, 4: Max RGB, 5: Min RGB, 6: Average Alpha, 7: Median Alpha, 8: Max Alpha, 9: Min Alpha).
         */
        public Builder sampleSource(Long value) {
            this.sampleSource = value;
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
         * Stencil Original Alpha.
         */
        public Builder stencilOriginalAlpha(Boolean value) {
            this.stencilOriginalAlpha = value;
            return this;
        }

        /**
         * Builds the options.
         *
         * @return the built options
         */
        public CreateColorLinkOptions build() {
            return new CreateColorLinkOptions(this);
        }
    }
}
