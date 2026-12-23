package moe.tochi.osbtk.client;

import java.util.List;
import java.util.Map;

/**
 * Request to create the `Temporal Motion Blur` Time effect.
 */
public final class CreateTemporalMotionBlurOptions {
    /**
     * Motion Blur Levels [range 2..64].
     */
    public final Double motionBlurLevels;
    /**
     * Native Motion Blur (0: Off, 1: On).
     */
    public final Long nativeMotionBlur;
    /**
     * Override Shutter Angle.
     */
    public final Boolean overrideShutterAngle;
    /**
     * Shutter Angle [range 0..3600].
     */
    public final Double shutterAngle;
    /**
     * Shutter Phase [range -3600..3600].
     */
    public final Double shutterPhase;

    private CreateTemporalMotionBlurOptions(Builder builder) {
        this.motionBlurLevels = builder.motionBlurLevels;
        this.nativeMotionBlur = builder.nativeMotionBlur;
        this.overrideShutterAngle = builder.overrideShutterAngle;
        this.shutterAngle = builder.shutterAngle;
        this.shutterPhase = builder.shutterPhase;
    }

    /**
     * Creates options for `CreateTemporalMotionBlurOptions` with positional values.
     */
    public CreateTemporalMotionBlurOptions() {
        this.motionBlurLevels = null;
        this.nativeMotionBlur = null;
        this.overrideShutterAngle = null;
        this.shutterAngle = null;
        this.shutterPhase = null;
    }

    /**
     * Creates options for `CreateTemporalMotionBlurOptions` with positional values.
     */
    public CreateTemporalMotionBlurOptions(Double motionBlurLevels) {
        this.motionBlurLevels = motionBlurLevels;
        this.nativeMotionBlur = null;
        this.overrideShutterAngle = null;
        this.shutterAngle = null;
        this.shutterPhase = null;
    }

    /**
     * Creates options for `CreateTemporalMotionBlurOptions` with positional values.
     */
    public CreateTemporalMotionBlurOptions(Double motionBlurLevels, Boolean overrideShutterAngle) {
        this.motionBlurLevels = motionBlurLevels;
        this.nativeMotionBlur = null;
        this.overrideShutterAngle = overrideShutterAngle;
        this.shutterAngle = null;
        this.shutterPhase = null;
    }

    /**
     * Creates options for `CreateTemporalMotionBlurOptions` with positional values.
     */
    public CreateTemporalMotionBlurOptions(Double motionBlurLevels, Boolean overrideShutterAngle, Double shutterAngle) {
        this.motionBlurLevels = motionBlurLevels;
        this.nativeMotionBlur = null;
        this.overrideShutterAngle = overrideShutterAngle;
        this.shutterAngle = shutterAngle;
        this.shutterPhase = null;
    }

    /**
     * Creates options for `CreateTemporalMotionBlurOptions` with positional values.
     */
    public CreateTemporalMotionBlurOptions(Double motionBlurLevels, Boolean overrideShutterAngle, Double shutterAngle, Double shutterPhase) {
        this.motionBlurLevels = motionBlurLevels;
        this.nativeMotionBlur = null;
        this.overrideShutterAngle = overrideShutterAngle;
        this.shutterAngle = shutterAngle;
        this.shutterPhase = shutterPhase;
    }

    /**
     * Creates options for `CreateTemporalMotionBlurOptions` with positional values.
     */
    public CreateTemporalMotionBlurOptions(Double motionBlurLevels, Boolean overrideShutterAngle, Double shutterAngle, Double shutterPhase, Long nativeMotionBlur) {
        this.motionBlurLevels = motionBlurLevels;
        this.nativeMotionBlur = nativeMotionBlur;
        this.overrideShutterAngle = overrideShutterAngle;
        this.shutterAngle = shutterAngle;
        this.shutterPhase = shutterPhase;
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
     * Builder for {@link CreateTemporalMotionBlurOptions}.
     */
    public static final class Builder {
        private Double motionBlurLevels;
        private Long nativeMotionBlur;
        private Boolean overrideShutterAngle;
        private Double shutterAngle;
        private Double shutterPhase;

        /**
         * Motion Blur Levels [range 2..64].
         */
        public Builder motionBlurLevels(Double value) {
            this.motionBlurLevels = value;
            return this;
        }

        /**
         * Native Motion Blur (0: Off, 1: On).
         */
        public Builder nativeMotionBlur(Long value) {
            this.nativeMotionBlur = value;
            return this;
        }

        /**
         * Override Shutter Angle.
         */
        public Builder overrideShutterAngle(Boolean value) {
            this.overrideShutterAngle = value;
            return this;
        }

        /**
         * Shutter Angle [range 0..3600].
         */
        public Builder shutterAngle(Double value) {
            this.shutterAngle = value;
            return this;
        }

        /**
         * Shutter Phase [range -3600..3600].
         */
        public Builder shutterPhase(Double value) {
            this.shutterPhase = value;
            return this;
        }

        /**
         * Builds the options.
         *
         * @return the built options
         */
        public CreateTemporalMotionBlurOptions build() {
            return new CreateTemporalMotionBlurOptions(this);
        }
    }
}
