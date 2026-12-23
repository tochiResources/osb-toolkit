package moe.tochi.osbtk.client;

import java.util.List;
import java.util.Map;

/**
 * Request to create the `VR Sphere to Plane` Immersive Video effect.
 */
public final class CreateVRSphereToPlaneOptions {
    /**
     * Frame Layout (0: Monoscopic, 1: Stereo - Over/Under, 2: Stereo - Side by Side).
     */
    public final Long frameLayout;
    /**
     * Horizontal FOV [range 1..179].
     */
    public final Double horizontalFov;
    /**
     * Input Format (0: Equirectangular 2:1, 1: Cube-map 4:3, 2: Cube-map Pano2VR 3:2, 3: Cube-map GearVR 6:1, 4: Sphere-map, 5: 2D Source, 6: Cube-map Facebook 3:2, 7: Cube-map EAC 3:2, 8: Fisheye (FullDome)).
     */
    public final Long inputFormat;
    /**
     * Invert Rotation.
     */
    public final Boolean invertRotation;
    /**
     * Output Frame Ratio [range 0..20].
     */
    public final Double outputFrameRatio;
    /**
     * Output Frame Width [range 0..16384].
     */
    public final Double outputFrameWidth;
    /**
     * Pan (Y Axis).
     */
    public final Double pan;
    /**
     * Roll (Z Axis).
     */
    public final Double roll;
    /**
     * Tilt (X Axis).
     */
    public final Double tilt;

    private CreateVRSphereToPlaneOptions(Builder builder) {
        this.frameLayout = builder.frameLayout;
        this.horizontalFov = builder.horizontalFov;
        this.inputFormat = builder.inputFormat;
        this.invertRotation = builder.invertRotation;
        this.outputFrameRatio = builder.outputFrameRatio;
        this.outputFrameWidth = builder.outputFrameWidth;
        this.pan = builder.pan;
        this.roll = builder.roll;
        this.tilt = builder.tilt;
    }

    /**
     * Creates options for `CreateVRSphereToPlaneOptions` with positional values.
     */
    public CreateVRSphereToPlaneOptions() {
        this.frameLayout = null;
        this.horizontalFov = null;
        this.inputFormat = null;
        this.invertRotation = null;
        this.outputFrameRatio = null;
        this.outputFrameWidth = null;
        this.pan = null;
        this.roll = null;
        this.tilt = null;
    }

    /**
     * Creates options for `CreateVRSphereToPlaneOptions` with positional values.
     */
    public CreateVRSphereToPlaneOptions(Long frameLayout) {
        this.frameLayout = frameLayout;
        this.horizontalFov = null;
        this.inputFormat = null;
        this.invertRotation = null;
        this.outputFrameRatio = null;
        this.outputFrameWidth = null;
        this.pan = null;
        this.roll = null;
        this.tilt = null;
    }

    /**
     * Creates options for `CreateVRSphereToPlaneOptions` with positional values.
     */
    public CreateVRSphereToPlaneOptions(Long frameLayout, Long inputFormat) {
        this.frameLayout = frameLayout;
        this.horizontalFov = null;
        this.inputFormat = inputFormat;
        this.invertRotation = null;
        this.outputFrameRatio = null;
        this.outputFrameWidth = null;
        this.pan = null;
        this.roll = null;
        this.tilt = null;
    }

    /**
     * Creates options for `CreateVRSphereToPlaneOptions` with positional values.
     */
    public CreateVRSphereToPlaneOptions(Long frameLayout, Long inputFormat, Double outputFrameWidth) {
        this.frameLayout = frameLayout;
        this.horizontalFov = null;
        this.inputFormat = inputFormat;
        this.invertRotation = null;
        this.outputFrameRatio = null;
        this.outputFrameWidth = outputFrameWidth;
        this.pan = null;
        this.roll = null;
        this.tilt = null;
    }

    /**
     * Creates options for `CreateVRSphereToPlaneOptions` with positional values.
     */
    public CreateVRSphereToPlaneOptions(Long frameLayout, Long inputFormat, Double outputFrameWidth, Double outputFrameRatio) {
        this.frameLayout = frameLayout;
        this.horizontalFov = null;
        this.inputFormat = inputFormat;
        this.invertRotation = null;
        this.outputFrameRatio = outputFrameRatio;
        this.outputFrameWidth = outputFrameWidth;
        this.pan = null;
        this.roll = null;
        this.tilt = null;
    }

    /**
     * Creates options for `CreateVRSphereToPlaneOptions` with positional values.
     */
    public CreateVRSphereToPlaneOptions(Long frameLayout, Long inputFormat, Double outputFrameWidth, Double outputFrameRatio, Double horizontalFov) {
        this.frameLayout = frameLayout;
        this.horizontalFov = horizontalFov;
        this.inputFormat = inputFormat;
        this.invertRotation = null;
        this.outputFrameRatio = outputFrameRatio;
        this.outputFrameWidth = outputFrameWidth;
        this.pan = null;
        this.roll = null;
        this.tilt = null;
    }

    /**
     * Creates options for `CreateVRSphereToPlaneOptions` with positional values.
     */
    public CreateVRSphereToPlaneOptions(Long frameLayout, Long inputFormat, Double outputFrameWidth, Double outputFrameRatio, Double horizontalFov, Double tilt) {
        this.frameLayout = frameLayout;
        this.horizontalFov = horizontalFov;
        this.inputFormat = inputFormat;
        this.invertRotation = null;
        this.outputFrameRatio = outputFrameRatio;
        this.outputFrameWidth = outputFrameWidth;
        this.pan = null;
        this.roll = null;
        this.tilt = tilt;
    }

    /**
     * Creates options for `CreateVRSphereToPlaneOptions` with positional values.
     */
    public CreateVRSphereToPlaneOptions(Long frameLayout, Long inputFormat, Double outputFrameWidth, Double outputFrameRatio, Double horizontalFov, Double tilt, Double pan) {
        this.frameLayout = frameLayout;
        this.horizontalFov = horizontalFov;
        this.inputFormat = inputFormat;
        this.invertRotation = null;
        this.outputFrameRatio = outputFrameRatio;
        this.outputFrameWidth = outputFrameWidth;
        this.pan = pan;
        this.roll = null;
        this.tilt = tilt;
    }

    /**
     * Creates options for `CreateVRSphereToPlaneOptions` with positional values.
     */
    public CreateVRSphereToPlaneOptions(Long frameLayout, Long inputFormat, Double outputFrameWidth, Double outputFrameRatio, Double horizontalFov, Double tilt, Double pan, Double roll) {
        this.frameLayout = frameLayout;
        this.horizontalFov = horizontalFov;
        this.inputFormat = inputFormat;
        this.invertRotation = null;
        this.outputFrameRatio = outputFrameRatio;
        this.outputFrameWidth = outputFrameWidth;
        this.pan = pan;
        this.roll = roll;
        this.tilt = tilt;
    }

    /**
     * Creates options for `CreateVRSphereToPlaneOptions` with positional values.
     */
    public CreateVRSphereToPlaneOptions(Long frameLayout, Long inputFormat, Double outputFrameWidth, Double outputFrameRatio, Double horizontalFov, Double tilt, Double pan, Double roll, Boolean invertRotation) {
        this.frameLayout = frameLayout;
        this.horizontalFov = horizontalFov;
        this.inputFormat = inputFormat;
        this.invertRotation = invertRotation;
        this.outputFrameRatio = outputFrameRatio;
        this.outputFrameWidth = outputFrameWidth;
        this.pan = pan;
        this.roll = roll;
        this.tilt = tilt;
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
     * Builder for {@link CreateVRSphereToPlaneOptions}.
     */
    public static final class Builder {
        private Long frameLayout;
        private Double horizontalFov;
        private Long inputFormat;
        private Boolean invertRotation;
        private Double outputFrameRatio;
        private Double outputFrameWidth;
        private Double pan;
        private Double roll;
        private Double tilt;

        /**
         * Frame Layout (0: Monoscopic, 1: Stereo - Over/Under, 2: Stereo - Side by Side).
         */
        public Builder frameLayout(Long value) {
            this.frameLayout = value;
            return this;
        }

        /**
         * Horizontal FOV [range 1..179].
         */
        public Builder horizontalFov(Double value) {
            this.horizontalFov = value;
            return this;
        }

        /**
         * Input Format (0: Equirectangular 2:1, 1: Cube-map 4:3, 2: Cube-map Pano2VR 3:2, 3: Cube-map GearVR 6:1, 4: Sphere-map, 5: 2D Source, 6: Cube-map Facebook 3:2, 7: Cube-map EAC 3:2, 8: Fisheye (FullDome)).
         */
        public Builder inputFormat(Long value) {
            this.inputFormat = value;
            return this;
        }

        /**
         * Invert Rotation.
         */
        public Builder invertRotation(Boolean value) {
            this.invertRotation = value;
            return this;
        }

        /**
         * Output Frame Ratio [range 0..20].
         */
        public Builder outputFrameRatio(Double value) {
            this.outputFrameRatio = value;
            return this;
        }

        /**
         * Output Frame Width [range 0..16384].
         */
        public Builder outputFrameWidth(Double value) {
            this.outputFrameWidth = value;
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
         * Tilt (X Axis).
         */
        public Builder tilt(Double value) {
            this.tilt = value;
            return this;
        }

        /**
         * Builds the options.
         *
         * @return the built options
         */
        public CreateVRSphereToPlaneOptions build() {
            return new CreateVRSphereToPlaneOptions(this);
        }
    }
}
