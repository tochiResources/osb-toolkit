package moe.tochi.osbtk.client;

import moe.tochi.osbtk.model.Color4;
import java.util.List;
import java.util.Map;

/**
 * Request to create the `VR Glow` Immersive Video effect.
 */
public final class CreateVRGlowOptions {
    /**
     * Frame Layout (0: Monoscopic, 1: Stereo - Over/Under, 2: Stereo - Side by Side).
     */
    public final Long frameLayout;
    /**
     * Glow Brightness [range 0..1000].
     */
    public final Double glowBrightness;
    /**
     * Glow Radius [range 0..1000].
     */
    public final Double glowRadius;
    /**
     * Glow Saturation [range 0..400].
     */
    public final Double glowSaturation;
    /**
     * Horizontal Field of View [range 1..360].
     */
    public final Double horizontalFieldOfView;
    /**
     * Luma Threshold [range 0..100].
     */
    public final Double luminanceThreshold;
    /**
     * Tint Color.
     */
    public final Color4 tintColor;
    /**
     * Use Tint Color.
     */
    public final Boolean useTintColor;
    /**
     * Vertical Field of View [range 1..180].
     */
    public final Double verticalFieldOfView;

    private CreateVRGlowOptions(Builder builder) {
        this.frameLayout = builder.frameLayout;
        this.glowBrightness = builder.glowBrightness;
        this.glowRadius = builder.glowRadius;
        this.glowSaturation = builder.glowSaturation;
        this.horizontalFieldOfView = builder.horizontalFieldOfView;
        this.luminanceThreshold = builder.luminanceThreshold;
        this.tintColor = builder.tintColor;
        this.useTintColor = builder.useTintColor;
        this.verticalFieldOfView = builder.verticalFieldOfView;
    }

    /**
     * Creates options for `CreateVRGlowOptions` with positional values.
     */
    public CreateVRGlowOptions() {
        this.frameLayout = null;
        this.glowBrightness = null;
        this.glowRadius = null;
        this.glowSaturation = null;
        this.horizontalFieldOfView = null;
        this.luminanceThreshold = null;
        this.tintColor = null;
        this.useTintColor = null;
        this.verticalFieldOfView = null;
    }

    /**
     * Creates options for `CreateVRGlowOptions` with positional values.
     */
    public CreateVRGlowOptions(Long frameLayout) {
        this.frameLayout = frameLayout;
        this.glowBrightness = null;
        this.glowRadius = null;
        this.glowSaturation = null;
        this.horizontalFieldOfView = null;
        this.luminanceThreshold = null;
        this.tintColor = null;
        this.useTintColor = null;
        this.verticalFieldOfView = null;
    }

    /**
     * Creates options for `CreateVRGlowOptions` with positional values.
     */
    public CreateVRGlowOptions(Long frameLayout, Double horizontalFieldOfView) {
        this.frameLayout = frameLayout;
        this.glowBrightness = null;
        this.glowRadius = null;
        this.glowSaturation = null;
        this.horizontalFieldOfView = horizontalFieldOfView;
        this.luminanceThreshold = null;
        this.tintColor = null;
        this.useTintColor = null;
        this.verticalFieldOfView = null;
    }

    /**
     * Creates options for `CreateVRGlowOptions` with positional values.
     */
    public CreateVRGlowOptions(Long frameLayout, Double horizontalFieldOfView, Double verticalFieldOfView) {
        this.frameLayout = frameLayout;
        this.glowBrightness = null;
        this.glowRadius = null;
        this.glowSaturation = null;
        this.horizontalFieldOfView = horizontalFieldOfView;
        this.luminanceThreshold = null;
        this.tintColor = null;
        this.useTintColor = null;
        this.verticalFieldOfView = verticalFieldOfView;
    }

    /**
     * Creates options for `CreateVRGlowOptions` with positional values.
     */
    public CreateVRGlowOptions(Long frameLayout, Double horizontalFieldOfView, Double verticalFieldOfView, Double luminanceThreshold) {
        this.frameLayout = frameLayout;
        this.glowBrightness = null;
        this.glowRadius = null;
        this.glowSaturation = null;
        this.horizontalFieldOfView = horizontalFieldOfView;
        this.luminanceThreshold = luminanceThreshold;
        this.tintColor = null;
        this.useTintColor = null;
        this.verticalFieldOfView = verticalFieldOfView;
    }

    /**
     * Creates options for `CreateVRGlowOptions` with positional values.
     */
    public CreateVRGlowOptions(Long frameLayout, Double horizontalFieldOfView, Double verticalFieldOfView, Double luminanceThreshold, Double glowRadius) {
        this.frameLayout = frameLayout;
        this.glowBrightness = null;
        this.glowRadius = glowRadius;
        this.glowSaturation = null;
        this.horizontalFieldOfView = horizontalFieldOfView;
        this.luminanceThreshold = luminanceThreshold;
        this.tintColor = null;
        this.useTintColor = null;
        this.verticalFieldOfView = verticalFieldOfView;
    }

    /**
     * Creates options for `CreateVRGlowOptions` with positional values.
     */
    public CreateVRGlowOptions(Long frameLayout, Double horizontalFieldOfView, Double verticalFieldOfView, Double luminanceThreshold, Double glowRadius, Double glowBrightness) {
        this.frameLayout = frameLayout;
        this.glowBrightness = glowBrightness;
        this.glowRadius = glowRadius;
        this.glowSaturation = null;
        this.horizontalFieldOfView = horizontalFieldOfView;
        this.luminanceThreshold = luminanceThreshold;
        this.tintColor = null;
        this.useTintColor = null;
        this.verticalFieldOfView = verticalFieldOfView;
    }

    /**
     * Creates options for `CreateVRGlowOptions` with positional values.
     */
    public CreateVRGlowOptions(Long frameLayout, Double horizontalFieldOfView, Double verticalFieldOfView, Double luminanceThreshold, Double glowRadius, Double glowBrightness, Double glowSaturation) {
        this.frameLayout = frameLayout;
        this.glowBrightness = glowBrightness;
        this.glowRadius = glowRadius;
        this.glowSaturation = glowSaturation;
        this.horizontalFieldOfView = horizontalFieldOfView;
        this.luminanceThreshold = luminanceThreshold;
        this.tintColor = null;
        this.useTintColor = null;
        this.verticalFieldOfView = verticalFieldOfView;
    }

    /**
     * Creates options for `CreateVRGlowOptions` with positional values.
     */
    public CreateVRGlowOptions(Long frameLayout, Double horizontalFieldOfView, Double verticalFieldOfView, Double luminanceThreshold, Double glowRadius, Double glowBrightness, Double glowSaturation, Boolean useTintColor) {
        this.frameLayout = frameLayout;
        this.glowBrightness = glowBrightness;
        this.glowRadius = glowRadius;
        this.glowSaturation = glowSaturation;
        this.horizontalFieldOfView = horizontalFieldOfView;
        this.luminanceThreshold = luminanceThreshold;
        this.tintColor = null;
        this.useTintColor = useTintColor;
        this.verticalFieldOfView = verticalFieldOfView;
    }

    /**
     * Creates options for `CreateVRGlowOptions` with positional values.
     */
    public CreateVRGlowOptions(Long frameLayout, Double horizontalFieldOfView, Double verticalFieldOfView, Double luminanceThreshold, Double glowRadius, Double glowBrightness, Double glowSaturation, Boolean useTintColor, Color4 tintColor) {
        this.frameLayout = frameLayout;
        this.glowBrightness = glowBrightness;
        this.glowRadius = glowRadius;
        this.glowSaturation = glowSaturation;
        this.horizontalFieldOfView = horizontalFieldOfView;
        this.luminanceThreshold = luminanceThreshold;
        this.tintColor = tintColor;
        this.useTintColor = useTintColor;
        this.verticalFieldOfView = verticalFieldOfView;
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
     * Builder for {@link CreateVRGlowOptions}.
     */
    public static final class Builder {
        private Long frameLayout;
        private Double glowBrightness;
        private Double glowRadius;
        private Double glowSaturation;
        private Double horizontalFieldOfView;
        private Double luminanceThreshold;
        private Color4 tintColor;
        private Boolean useTintColor;
        private Double verticalFieldOfView;

        /**
         * Frame Layout (0: Monoscopic, 1: Stereo - Over/Under, 2: Stereo - Side by Side).
         */
        public Builder frameLayout(Long value) {
            this.frameLayout = value;
            return this;
        }

        /**
         * Glow Brightness [range 0..1000].
         */
        public Builder glowBrightness(Double value) {
            this.glowBrightness = value;
            return this;
        }

        /**
         * Glow Radius [range 0..1000].
         */
        public Builder glowRadius(Double value) {
            this.glowRadius = value;
            return this;
        }

        /**
         * Glow Saturation [range 0..400].
         */
        public Builder glowSaturation(Double value) {
            this.glowSaturation = value;
            return this;
        }

        /**
         * Horizontal Field of View [range 1..360].
         */
        public Builder horizontalFieldOfView(Double value) {
            this.horizontalFieldOfView = value;
            return this;
        }

        /**
         * Luma Threshold [range 0..100].
         */
        public Builder luminanceThreshold(Double value) {
            this.luminanceThreshold = value;
            return this;
        }

        /**
         * Tint Color.
         */
        public Builder tintColor(Color4 value) {
            this.tintColor = value;
            return this;
        }

        /**
         * Use Tint Color.
         */
        public Builder useTintColor(Boolean value) {
            this.useTintColor = value;
            return this;
        }

        /**
         * Vertical Field of View [range 1..180].
         */
        public Builder verticalFieldOfView(Double value) {
            this.verticalFieldOfView = value;
            return this;
        }

        /**
         * Builds the options.
         *
         * @return the built options
         */
        public CreateVRGlowOptions build() {
            return new CreateVRGlowOptions(this);
        }
    }
}
