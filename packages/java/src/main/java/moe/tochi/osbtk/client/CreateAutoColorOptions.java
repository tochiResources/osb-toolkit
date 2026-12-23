package moe.tochi.osbtk.client;

import java.util.List;
import java.util.Map;

/**
 * Request to create the `Auto Color` Color Correction effect.
 */
public final class CreateAutoColorOptions {
    /**
     * Black Clip [range 0..49].
     */
    public final Double blackClip;
    /**
     * Blend With Original [range 0..100].
     */
    public final Double blend;
    /**
     * Scene Detect.
     */
    public final Boolean sceneDetect;
    /**
     * Snap Neutral Midtones.
     */
    public final Boolean snapNeutralMidtones;
    /**
     * Temporal Smoothing (seconds) [range 0..4].
     */
    public final Double temporalSmoothing;
    /**
     * White Clip [range 0..49].
     */
    public final Double whiteClip;

    private CreateAutoColorOptions(Builder builder) {
        this.blackClip = builder.blackClip;
        this.blend = builder.blend;
        this.sceneDetect = builder.sceneDetect;
        this.snapNeutralMidtones = builder.snapNeutralMidtones;
        this.temporalSmoothing = builder.temporalSmoothing;
        this.whiteClip = builder.whiteClip;
    }

    /**
     * Creates options for `CreateAutoColorOptions` with positional values.
     */
    public CreateAutoColorOptions() {
        this.blackClip = null;
        this.blend = null;
        this.sceneDetect = null;
        this.snapNeutralMidtones = null;
        this.temporalSmoothing = null;
        this.whiteClip = null;
    }

    /**
     * Creates options for `CreateAutoColorOptions` with positional values.
     */
    public CreateAutoColorOptions(Double temporalSmoothing) {
        this.blackClip = null;
        this.blend = null;
        this.sceneDetect = null;
        this.snapNeutralMidtones = null;
        this.temporalSmoothing = temporalSmoothing;
        this.whiteClip = null;
    }

    /**
     * Creates options for `CreateAutoColorOptions` with positional values.
     */
    public CreateAutoColorOptions(Double temporalSmoothing, Boolean sceneDetect) {
        this.blackClip = null;
        this.blend = null;
        this.sceneDetect = sceneDetect;
        this.snapNeutralMidtones = null;
        this.temporalSmoothing = temporalSmoothing;
        this.whiteClip = null;
    }

    /**
     * Creates options for `CreateAutoColorOptions` with positional values.
     */
    public CreateAutoColorOptions(Double temporalSmoothing, Boolean sceneDetect, Double blackClip) {
        this.blackClip = blackClip;
        this.blend = null;
        this.sceneDetect = sceneDetect;
        this.snapNeutralMidtones = null;
        this.temporalSmoothing = temporalSmoothing;
        this.whiteClip = null;
    }

    /**
     * Creates options for `CreateAutoColorOptions` with positional values.
     */
    public CreateAutoColorOptions(Double temporalSmoothing, Boolean sceneDetect, Double blackClip, Double whiteClip) {
        this.blackClip = blackClip;
        this.blend = null;
        this.sceneDetect = sceneDetect;
        this.snapNeutralMidtones = null;
        this.temporalSmoothing = temporalSmoothing;
        this.whiteClip = whiteClip;
    }

    /**
     * Creates options for `CreateAutoColorOptions` with positional values.
     */
    public CreateAutoColorOptions(Double temporalSmoothing, Boolean sceneDetect, Double blackClip, Double whiteClip, Boolean snapNeutralMidtones) {
        this.blackClip = blackClip;
        this.blend = null;
        this.sceneDetect = sceneDetect;
        this.snapNeutralMidtones = snapNeutralMidtones;
        this.temporalSmoothing = temporalSmoothing;
        this.whiteClip = whiteClip;
    }

    /**
     * Creates options for `CreateAutoColorOptions` with positional values.
     */
    public CreateAutoColorOptions(Double temporalSmoothing, Boolean sceneDetect, Double blackClip, Double whiteClip, Boolean snapNeutralMidtones, Double blend) {
        this.blackClip = blackClip;
        this.blend = blend;
        this.sceneDetect = sceneDetect;
        this.snapNeutralMidtones = snapNeutralMidtones;
        this.temporalSmoothing = temporalSmoothing;
        this.whiteClip = whiteClip;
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
     * Builder for {@link CreateAutoColorOptions}.
     */
    public static final class Builder {
        private Double blackClip;
        private Double blend;
        private Boolean sceneDetect;
        private Boolean snapNeutralMidtones;
        private Double temporalSmoothing;
        private Double whiteClip;

        /**
         * Black Clip [range 0..49].
         */
        public Builder blackClip(Double value) {
            this.blackClip = value;
            return this;
        }

        /**
         * Blend With Original [range 0..100].
         */
        public Builder blend(Double value) {
            this.blend = value;
            return this;
        }

        /**
         * Scene Detect.
         */
        public Builder sceneDetect(Boolean value) {
            this.sceneDetect = value;
            return this;
        }

        /**
         * Snap Neutral Midtones.
         */
        public Builder snapNeutralMidtones(Boolean value) {
            this.snapNeutralMidtones = value;
            return this;
        }

        /**
         * Temporal Smoothing (seconds) [range 0..4].
         */
        public Builder temporalSmoothing(Double value) {
            this.temporalSmoothing = value;
            return this;
        }

        /**
         * White Clip [range 0..49].
         */
        public Builder whiteClip(Double value) {
            this.whiteClip = value;
            return this;
        }

        /**
         * Builds the options.
         *
         * @return the built options
         */
        public CreateAutoColorOptions build() {
            return new CreateAutoColorOptions(this);
        }
    }
}
