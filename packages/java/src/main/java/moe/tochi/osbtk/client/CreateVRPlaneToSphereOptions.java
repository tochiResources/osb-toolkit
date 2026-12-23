package moe.tochi.osbtk.client;

import java.util.List;
import java.util.Map;

/**
 * Request to create the `VR Plane to Sphere` Immersive Video effect.
 */
public final class CreateVRPlaneToSphereOptions {
    /**
     * Feather [range 0..100].
     */
    public final Double feather;
    /**
     * Frame Layout (0: Monoscopic, 1: Stereo - Over/Under, 2: Stereo - Side by Side).
     */
    public final Long frameLayout;
    /**
     * Horizontal Field of View [range 1..360].
     */
    public final Double horizontalFieldOfView;
    /**
     * Pan (Y Axis).
     */
    public final Double pan;
    /**
     * Roll (Z Axis).
     */
    public final Double roll;
    /**
     * Projection Pan (Y Axis).
     */
    public final Double rotateProjectionPan;
    /**
     * Projection Roll (Z Axis).
     */
    public final Double rotateProjectionRoll;
    /**
     * Projection Tilt (X Axis).
     */
    public final Double rotateProjectionTilt;
    /**
     * Scale (Degrees) [range 1..179].
     */
    public final Double scale;
    /**
     * Stereo Disparity (Degrees) [range -90..90].
     */
    public final Double stereoDisparity;
    /**
     * Tilt (X Axis).
     */
    public final Double tilt;
    /**
     * Vertical Field of View [range 1..180].
     */
    public final Double verticalFieldOfView;

    private CreateVRPlaneToSphereOptions(Builder builder) {
        this.feather = builder.feather;
        this.frameLayout = builder.frameLayout;
        this.horizontalFieldOfView = builder.horizontalFieldOfView;
        this.pan = builder.pan;
        this.roll = builder.roll;
        this.rotateProjectionPan = builder.rotateProjectionPan;
        this.rotateProjectionRoll = builder.rotateProjectionRoll;
        this.rotateProjectionTilt = builder.rotateProjectionTilt;
        this.scale = builder.scale;
        this.stereoDisparity = builder.stereoDisparity;
        this.tilt = builder.tilt;
        this.verticalFieldOfView = builder.verticalFieldOfView;
    }

    /**
     * Creates options for `CreateVRPlaneToSphereOptions` with positional values.
     */
    public CreateVRPlaneToSphereOptions() {
        this.feather = null;
        this.frameLayout = null;
        this.horizontalFieldOfView = null;
        this.pan = null;
        this.roll = null;
        this.rotateProjectionPan = null;
        this.rotateProjectionRoll = null;
        this.rotateProjectionTilt = null;
        this.scale = null;
        this.stereoDisparity = null;
        this.tilt = null;
        this.verticalFieldOfView = null;
    }

    /**
     * Creates options for `CreateVRPlaneToSphereOptions` with positional values.
     */
    public CreateVRPlaneToSphereOptions(Long frameLayout) {
        this.feather = null;
        this.frameLayout = frameLayout;
        this.horizontalFieldOfView = null;
        this.pan = null;
        this.roll = null;
        this.rotateProjectionPan = null;
        this.rotateProjectionRoll = null;
        this.rotateProjectionTilt = null;
        this.scale = null;
        this.stereoDisparity = null;
        this.tilt = null;
        this.verticalFieldOfView = null;
    }

    /**
     * Creates options for `CreateVRPlaneToSphereOptions` with positional values.
     */
    public CreateVRPlaneToSphereOptions(Long frameLayout, Double horizontalFieldOfView) {
        this.feather = null;
        this.frameLayout = frameLayout;
        this.horizontalFieldOfView = horizontalFieldOfView;
        this.pan = null;
        this.roll = null;
        this.rotateProjectionPan = null;
        this.rotateProjectionRoll = null;
        this.rotateProjectionTilt = null;
        this.scale = null;
        this.stereoDisparity = null;
        this.tilt = null;
        this.verticalFieldOfView = null;
    }

    /**
     * Creates options for `CreateVRPlaneToSphereOptions` with positional values.
     */
    public CreateVRPlaneToSphereOptions(Long frameLayout, Double horizontalFieldOfView, Double verticalFieldOfView) {
        this.feather = null;
        this.frameLayout = frameLayout;
        this.horizontalFieldOfView = horizontalFieldOfView;
        this.pan = null;
        this.roll = null;
        this.rotateProjectionPan = null;
        this.rotateProjectionRoll = null;
        this.rotateProjectionTilt = null;
        this.scale = null;
        this.stereoDisparity = null;
        this.tilt = null;
        this.verticalFieldOfView = verticalFieldOfView;
    }

    /**
     * Creates options for `CreateVRPlaneToSphereOptions` with positional values.
     */
    public CreateVRPlaneToSphereOptions(Long frameLayout, Double horizontalFieldOfView, Double verticalFieldOfView, Double scale) {
        this.feather = null;
        this.frameLayout = frameLayout;
        this.horizontalFieldOfView = horizontalFieldOfView;
        this.pan = null;
        this.roll = null;
        this.rotateProjectionPan = null;
        this.rotateProjectionRoll = null;
        this.rotateProjectionTilt = null;
        this.scale = scale;
        this.stereoDisparity = null;
        this.tilt = null;
        this.verticalFieldOfView = verticalFieldOfView;
    }

    /**
     * Creates options for `CreateVRPlaneToSphereOptions` with positional values.
     */
    public CreateVRPlaneToSphereOptions(Long frameLayout, Double horizontalFieldOfView, Double verticalFieldOfView, Double scale, Double stereoDisparity) {
        this.feather = null;
        this.frameLayout = frameLayout;
        this.horizontalFieldOfView = horizontalFieldOfView;
        this.pan = null;
        this.roll = null;
        this.rotateProjectionPan = null;
        this.rotateProjectionRoll = null;
        this.rotateProjectionTilt = null;
        this.scale = scale;
        this.stereoDisparity = stereoDisparity;
        this.tilt = null;
        this.verticalFieldOfView = verticalFieldOfView;
    }

    /**
     * Creates options for `CreateVRPlaneToSphereOptions` with positional values.
     */
    public CreateVRPlaneToSphereOptions(Long frameLayout, Double horizontalFieldOfView, Double verticalFieldOfView, Double scale, Double stereoDisparity, Double feather) {
        this.feather = feather;
        this.frameLayout = frameLayout;
        this.horizontalFieldOfView = horizontalFieldOfView;
        this.pan = null;
        this.roll = null;
        this.rotateProjectionPan = null;
        this.rotateProjectionRoll = null;
        this.rotateProjectionTilt = null;
        this.scale = scale;
        this.stereoDisparity = stereoDisparity;
        this.tilt = null;
        this.verticalFieldOfView = verticalFieldOfView;
    }

    /**
     * Creates options for `CreateVRPlaneToSphereOptions` with positional values.
     */
    public CreateVRPlaneToSphereOptions(Long frameLayout, Double horizontalFieldOfView, Double verticalFieldOfView, Double scale, Double stereoDisparity, Double feather, Double tilt) {
        this.feather = feather;
        this.frameLayout = frameLayout;
        this.horizontalFieldOfView = horizontalFieldOfView;
        this.pan = null;
        this.roll = null;
        this.rotateProjectionPan = null;
        this.rotateProjectionRoll = null;
        this.rotateProjectionTilt = null;
        this.scale = scale;
        this.stereoDisparity = stereoDisparity;
        this.tilt = tilt;
        this.verticalFieldOfView = verticalFieldOfView;
    }

    /**
     * Creates options for `CreateVRPlaneToSphereOptions` with positional values.
     */
    public CreateVRPlaneToSphereOptions(Long frameLayout, Double horizontalFieldOfView, Double verticalFieldOfView, Double scale, Double stereoDisparity, Double feather, Double tilt, Double pan) {
        this.feather = feather;
        this.frameLayout = frameLayout;
        this.horizontalFieldOfView = horizontalFieldOfView;
        this.pan = pan;
        this.roll = null;
        this.rotateProjectionPan = null;
        this.rotateProjectionRoll = null;
        this.rotateProjectionTilt = null;
        this.scale = scale;
        this.stereoDisparity = stereoDisparity;
        this.tilt = tilt;
        this.verticalFieldOfView = verticalFieldOfView;
    }

    /**
     * Creates options for `CreateVRPlaneToSphereOptions` with positional values.
     */
    public CreateVRPlaneToSphereOptions(Long frameLayout, Double horizontalFieldOfView, Double verticalFieldOfView, Double scale, Double stereoDisparity, Double feather, Double tilt, Double pan, Double roll) {
        this.feather = feather;
        this.frameLayout = frameLayout;
        this.horizontalFieldOfView = horizontalFieldOfView;
        this.pan = pan;
        this.roll = roll;
        this.rotateProjectionPan = null;
        this.rotateProjectionRoll = null;
        this.rotateProjectionTilt = null;
        this.scale = scale;
        this.stereoDisparity = stereoDisparity;
        this.tilt = tilt;
        this.verticalFieldOfView = verticalFieldOfView;
    }

    /**
     * Creates options for `CreateVRPlaneToSphereOptions` with positional values.
     */
    public CreateVRPlaneToSphereOptions(Long frameLayout, Double horizontalFieldOfView, Double verticalFieldOfView, Double scale, Double stereoDisparity, Double feather, Double tilt, Double pan, Double roll, Double rotateProjectionTilt) {
        this.feather = feather;
        this.frameLayout = frameLayout;
        this.horizontalFieldOfView = horizontalFieldOfView;
        this.pan = pan;
        this.roll = roll;
        this.rotateProjectionPan = null;
        this.rotateProjectionRoll = null;
        this.rotateProjectionTilt = rotateProjectionTilt;
        this.scale = scale;
        this.stereoDisparity = stereoDisparity;
        this.tilt = tilt;
        this.verticalFieldOfView = verticalFieldOfView;
    }

    /**
     * Creates options for `CreateVRPlaneToSphereOptions` with positional values.
     */
    public CreateVRPlaneToSphereOptions(Long frameLayout, Double horizontalFieldOfView, Double verticalFieldOfView, Double scale, Double stereoDisparity, Double feather, Double tilt, Double pan, Double roll, Double rotateProjectionTilt, Double rotateProjectionPan) {
        this.feather = feather;
        this.frameLayout = frameLayout;
        this.horizontalFieldOfView = horizontalFieldOfView;
        this.pan = pan;
        this.roll = roll;
        this.rotateProjectionPan = rotateProjectionPan;
        this.rotateProjectionRoll = null;
        this.rotateProjectionTilt = rotateProjectionTilt;
        this.scale = scale;
        this.stereoDisparity = stereoDisparity;
        this.tilt = tilt;
        this.verticalFieldOfView = verticalFieldOfView;
    }

    /**
     * Creates options for `CreateVRPlaneToSphereOptions` with positional values.
     */
    public CreateVRPlaneToSphereOptions(Long frameLayout, Double horizontalFieldOfView, Double verticalFieldOfView, Double scale, Double stereoDisparity, Double feather, Double tilt, Double pan, Double roll, Double rotateProjectionTilt, Double rotateProjectionPan, Double rotateProjectionRoll) {
        this.feather = feather;
        this.frameLayout = frameLayout;
        this.horizontalFieldOfView = horizontalFieldOfView;
        this.pan = pan;
        this.roll = roll;
        this.rotateProjectionPan = rotateProjectionPan;
        this.rotateProjectionRoll = rotateProjectionRoll;
        this.rotateProjectionTilt = rotateProjectionTilt;
        this.scale = scale;
        this.stereoDisparity = stereoDisparity;
        this.tilt = tilt;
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
     * Builder for {@link CreateVRPlaneToSphereOptions}.
     */
    public static final class Builder {
        private Double feather;
        private Long frameLayout;
        private Double horizontalFieldOfView;
        private Double pan;
        private Double roll;
        private Double rotateProjectionPan;
        private Double rotateProjectionRoll;
        private Double rotateProjectionTilt;
        private Double scale;
        private Double stereoDisparity;
        private Double tilt;
        private Double verticalFieldOfView;

        /**
         * Feather [range 0..100].
         */
        public Builder feather(Double value) {
            this.feather = value;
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
         * Pan (Y Axis).
         */
        public Builder pan(Double value) {
            this.pan = value;
            return this;
        }

        /**
         * Roll (Z Axis).
         */
        public Builder roll(Double value) {
            this.roll = value;
            return this;
        }

        /**
         * Projection Pan (Y Axis).
         */
        public Builder rotateProjectionPan(Double value) {
            this.rotateProjectionPan = value;
            return this;
        }

        /**
         * Projection Roll (Z Axis).
         */
        public Builder rotateProjectionRoll(Double value) {
            this.rotateProjectionRoll = value;
            return this;
        }

        /**
         * Projection Tilt (X Axis).
         */
        public Builder rotateProjectionTilt(Double value) {
            this.rotateProjectionTilt = value;
            return this;
        }

        /**
         * Scale (Degrees) [range 1..179].
         */
        public Builder scale(Double value) {
            this.scale = value;
            return this;
        }

        /**
         * Stereo Disparity (Degrees) [range -90..90].
         */
        public Builder stereoDisparity(Double value) {
            this.stereoDisparity = value;
            return this;
        }

        /**
         * Tilt (X Axis).
         */
        public Builder tilt(Double value) {
            this.tilt = value;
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
        public CreateVRPlaneToSphereOptions build() {
            return new CreateVRPlaneToSphereOptions(this);
        }
    }
}
