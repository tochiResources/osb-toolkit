package moe.tochi.osbtk.client;

import java.util.List;
import java.util.Map;

/**
 * Request to create the `VR Chromatic Aberrations` Immersive Video effect.
 */
public final class CreateVRChromaticAberrationsOptions {
    /**
     * Aberration (Blue) [range -100..100].
     */
    public final Double aberrationBlue;
    /**
     * Aberration (Green) [range -100..100].
     */
    public final Double aberrationGreen;
    /**
     * Aberration (Red) [range -100..100].
     */
    public final Double aberrationRed;
    /**
     * Center Pan.
     */
    public final Double centerPan;
    /**
     * Center Tilt.
     */
    public final Double centerTilt;
    /**
     * Falloff Distance [range 0..100].
     */
    public final Double falloff;
    /**
     * Falloff Invert.
     */
    public final Boolean falloffInvert;
    /**
     * Frame Layout (0: Monoscopic, 1: Stereo - Over/Under, 2: Stereo - Side by Side).
     */
    public final Long frameLayout;
    /**
     * Horizontal Field of View [range 1..360].
     */
    public final Double horizontalFieldOfView;
    /**
     * Vertical Field of View [range 1..180].
     */
    public final Double verticalFieldOfView;

    private CreateVRChromaticAberrationsOptions(Builder builder) {
        this.aberrationBlue = builder.aberrationBlue;
        this.aberrationGreen = builder.aberrationGreen;
        this.aberrationRed = builder.aberrationRed;
        this.centerPan = builder.centerPan;
        this.centerTilt = builder.centerTilt;
        this.falloff = builder.falloff;
        this.falloffInvert = builder.falloffInvert;
        this.frameLayout = builder.frameLayout;
        this.horizontalFieldOfView = builder.horizontalFieldOfView;
        this.verticalFieldOfView = builder.verticalFieldOfView;
    }

    /**
     * Creates options for `CreateVRChromaticAberrationsOptions` with positional values.
     */
    public CreateVRChromaticAberrationsOptions() {
        this.aberrationBlue = null;
        this.aberrationGreen = null;
        this.aberrationRed = null;
        this.centerPan = null;
        this.centerTilt = null;
        this.falloff = null;
        this.falloffInvert = null;
        this.frameLayout = null;
        this.horizontalFieldOfView = null;
        this.verticalFieldOfView = null;
    }

    /**
     * Creates options for `CreateVRChromaticAberrationsOptions` with positional values.
     */
    public CreateVRChromaticAberrationsOptions(Long frameLayout) {
        this.aberrationBlue = null;
        this.aberrationGreen = null;
        this.aberrationRed = null;
        this.centerPan = null;
        this.centerTilt = null;
        this.falloff = null;
        this.falloffInvert = null;
        this.frameLayout = frameLayout;
        this.horizontalFieldOfView = null;
        this.verticalFieldOfView = null;
    }

    /**
     * Creates options for `CreateVRChromaticAberrationsOptions` with positional values.
     */
    public CreateVRChromaticAberrationsOptions(Long frameLayout, Double horizontalFieldOfView) {
        this.aberrationBlue = null;
        this.aberrationGreen = null;
        this.aberrationRed = null;
        this.centerPan = null;
        this.centerTilt = null;
        this.falloff = null;
        this.falloffInvert = null;
        this.frameLayout = frameLayout;
        this.horizontalFieldOfView = horizontalFieldOfView;
        this.verticalFieldOfView = null;
    }

    /**
     * Creates options for `CreateVRChromaticAberrationsOptions` with positional values.
     */
    public CreateVRChromaticAberrationsOptions(Long frameLayout, Double horizontalFieldOfView, Double verticalFieldOfView) {
        this.aberrationBlue = null;
        this.aberrationGreen = null;
        this.aberrationRed = null;
        this.centerPan = null;
        this.centerTilt = null;
        this.falloff = null;
        this.falloffInvert = null;
        this.frameLayout = frameLayout;
        this.horizontalFieldOfView = horizontalFieldOfView;
        this.verticalFieldOfView = verticalFieldOfView;
    }

    /**
     * Creates options for `CreateVRChromaticAberrationsOptions` with positional values.
     */
    public CreateVRChromaticAberrationsOptions(Long frameLayout, Double horizontalFieldOfView, Double verticalFieldOfView, Double centerTilt) {
        this.aberrationBlue = null;
        this.aberrationGreen = null;
        this.aberrationRed = null;
        this.centerPan = null;
        this.centerTilt = centerTilt;
        this.falloff = null;
        this.falloffInvert = null;
        this.frameLayout = frameLayout;
        this.horizontalFieldOfView = horizontalFieldOfView;
        this.verticalFieldOfView = verticalFieldOfView;
    }

    /**
     * Creates options for `CreateVRChromaticAberrationsOptions` with positional values.
     */
    public CreateVRChromaticAberrationsOptions(Long frameLayout, Double horizontalFieldOfView, Double verticalFieldOfView, Double centerTilt, Double centerPan) {
        this.aberrationBlue = null;
        this.aberrationGreen = null;
        this.aberrationRed = null;
        this.centerPan = centerPan;
        this.centerTilt = centerTilt;
        this.falloff = null;
        this.falloffInvert = null;
        this.frameLayout = frameLayout;
        this.horizontalFieldOfView = horizontalFieldOfView;
        this.verticalFieldOfView = verticalFieldOfView;
    }

    /**
     * Creates options for `CreateVRChromaticAberrationsOptions` with positional values.
     */
    public CreateVRChromaticAberrationsOptions(Long frameLayout, Double horizontalFieldOfView, Double verticalFieldOfView, Double centerTilt, Double centerPan, Double aberrationRed) {
        this.aberrationBlue = null;
        this.aberrationGreen = null;
        this.aberrationRed = aberrationRed;
        this.centerPan = centerPan;
        this.centerTilt = centerTilt;
        this.falloff = null;
        this.falloffInvert = null;
        this.frameLayout = frameLayout;
        this.horizontalFieldOfView = horizontalFieldOfView;
        this.verticalFieldOfView = verticalFieldOfView;
    }

    /**
     * Creates options for `CreateVRChromaticAberrationsOptions` with positional values.
     */
    public CreateVRChromaticAberrationsOptions(Long frameLayout, Double horizontalFieldOfView, Double verticalFieldOfView, Double centerTilt, Double centerPan, Double aberrationRed, Double aberrationGreen) {
        this.aberrationBlue = null;
        this.aberrationGreen = aberrationGreen;
        this.aberrationRed = aberrationRed;
        this.centerPan = centerPan;
        this.centerTilt = centerTilt;
        this.falloff = null;
        this.falloffInvert = null;
        this.frameLayout = frameLayout;
        this.horizontalFieldOfView = horizontalFieldOfView;
        this.verticalFieldOfView = verticalFieldOfView;
    }

    /**
     * Creates options for `CreateVRChromaticAberrationsOptions` with positional values.
     */
    public CreateVRChromaticAberrationsOptions(Long frameLayout, Double horizontalFieldOfView, Double verticalFieldOfView, Double centerTilt, Double centerPan, Double aberrationRed, Double aberrationGreen, Double aberrationBlue) {
        this.aberrationBlue = aberrationBlue;
        this.aberrationGreen = aberrationGreen;
        this.aberrationRed = aberrationRed;
        this.centerPan = centerPan;
        this.centerTilt = centerTilt;
        this.falloff = null;
        this.falloffInvert = null;
        this.frameLayout = frameLayout;
        this.horizontalFieldOfView = horizontalFieldOfView;
        this.verticalFieldOfView = verticalFieldOfView;
    }

    /**
     * Creates options for `CreateVRChromaticAberrationsOptions` with positional values.
     */
    public CreateVRChromaticAberrationsOptions(Long frameLayout, Double horizontalFieldOfView, Double verticalFieldOfView, Double centerTilt, Double centerPan, Double aberrationRed, Double aberrationGreen, Double aberrationBlue, Double falloff) {
        this.aberrationBlue = aberrationBlue;
        this.aberrationGreen = aberrationGreen;
        this.aberrationRed = aberrationRed;
        this.centerPan = centerPan;
        this.centerTilt = centerTilt;
        this.falloff = falloff;
        this.falloffInvert = null;
        this.frameLayout = frameLayout;
        this.horizontalFieldOfView = horizontalFieldOfView;
        this.verticalFieldOfView = verticalFieldOfView;
    }

    /**
     * Creates options for `CreateVRChromaticAberrationsOptions` with positional values.
     */
    public CreateVRChromaticAberrationsOptions(Long frameLayout, Double horizontalFieldOfView, Double verticalFieldOfView, Double centerTilt, Double centerPan, Double aberrationRed, Double aberrationGreen, Double aberrationBlue, Double falloff, Boolean falloffInvert) {
        this.aberrationBlue = aberrationBlue;
        this.aberrationGreen = aberrationGreen;
        this.aberrationRed = aberrationRed;
        this.centerPan = centerPan;
        this.centerTilt = centerTilt;
        this.falloff = falloff;
        this.falloffInvert = falloffInvert;
        this.frameLayout = frameLayout;
        this.horizontalFieldOfView = horizontalFieldOfView;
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
     * Builder for {@link CreateVRChromaticAberrationsOptions}.
     */
    public static final class Builder {
        private Double aberrationBlue;
        private Double aberrationGreen;
        private Double aberrationRed;
        private Double centerPan;
        private Double centerTilt;
        private Double falloff;
        private Boolean falloffInvert;
        private Long frameLayout;
        private Double horizontalFieldOfView;
        private Double verticalFieldOfView;

        /**
         * Aberration (Blue) [range -100..100].
         */
        public Builder aberrationBlue(Double value) {
            this.aberrationBlue = value;
            return this;
        }

        /**
         * Aberration (Green) [range -100..100].
         */
        public Builder aberrationGreen(Double value) {
            this.aberrationGreen = value;
            return this;
        }

        /**
         * Aberration (Red) [range -100..100].
         */
        public Builder aberrationRed(Double value) {
            this.aberrationRed = value;
            return this;
        }

        /**
         * Center Pan.
         */
        public Builder centerPan(Double value) {
            this.centerPan = value;
            return this;
        }

        /**
         * Center Tilt.
         */
        public Builder centerTilt(Double value) {
            this.centerTilt = value;
            return this;
        }

        /**
         * Falloff Distance [range 0..100].
         */
        public Builder falloff(Double value) {
            this.falloff = value;
            return this;
        }

        /**
         * Falloff Invert.
         */
        public Builder falloffInvert(Boolean value) {
            this.falloffInvert = value;
            return this;
        }

        /**
         * Frame Layout (0: Monoscopic, 1: Stereo - Over/Under, 2: Stereo - Side by Side).
         */
        public Builder frameLayout(Long value) {
            this.frameLayout = value;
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
        public CreateVRChromaticAberrationsOptions build() {
            return new CreateVRChromaticAberrationsOptions(this);
        }
    }
}
