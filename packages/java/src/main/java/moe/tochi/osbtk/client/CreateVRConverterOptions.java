package moe.tochi.osbtk.client;

import java.util.List;
import java.util.Map;

/**
 * Request to create the `VR Converter` Immersive Video effect.
 */
public final class CreateVRConverterOptions {
    /**
     * Frame Layout (0: Monoscopic, 1: Stereo - Over/Under, 2: Stereo - Side by Side).
     */
    public final Long frameLayout;
    /**
     * Invert Rotation.
     */
    public final Boolean invertRotation;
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
     * Source FullDome FOV [range 1..360].
     */
    public final Double sourceFullDomeFov;
    /**
     * Source Horizontal FOV [range 1..360].
     */
    public final Double sourceHorizontalFov;
    /**
     * Source Projection (0: Equirectangular 2:1, 1: Cube-map 4:3, 2: Cube-map Pano2VR 3:2, 3: Cube-map GearVR 6:1, 4: Sphere-map, 5: 2D Source, 6: Cube-map Facebook 3:2, 7: Cube-map EAC 3:2, 8: Fisheye (FullDome)).
     */
    public final Long sourceProjection;
    /**
     * Target FullDome FOV [range 1..360].
     */
    public final Double targetFullDomeFov;
    /**
     * Target Horizontal FOV [range 1..360].
     */
    public final Double targetHorizontalFov;
    /**
     * Target Projection (0: Equirectangular 2:1, 1: Cube-map 4:3, 2: Cube-map Pano2VR 3:2, 3: Cube-map GearVR 6:1, 4: Sphere-map, 5: 2D Source, 6: Cube-map Facebook 3:2, 7: Cube-map EAC 3:2, 8: Fisheye (FullDome)).
     */
    public final Long targetProjection;
    /**
     * Tilt (X Axis).
     */
    public final Double tilt;

    private CreateVRConverterOptions(Builder builder) {
        this.frameLayout = builder.frameLayout;
        this.invertRotation = builder.invertRotation;
        this.outputFrameWidth = builder.outputFrameWidth;
        this.pan = builder.pan;
        this.roll = builder.roll;
        this.sourceFullDomeFov = builder.sourceFullDomeFov;
        this.sourceHorizontalFov = builder.sourceHorizontalFov;
        this.sourceProjection = builder.sourceProjection;
        this.targetFullDomeFov = builder.targetFullDomeFov;
        this.targetHorizontalFov = builder.targetHorizontalFov;
        this.targetProjection = builder.targetProjection;
        this.tilt = builder.tilt;
    }

    /**
     * Creates options for `CreateVRConverterOptions` with positional values.
     */
    public CreateVRConverterOptions() {
        this.frameLayout = null;
        this.invertRotation = null;
        this.outputFrameWidth = null;
        this.pan = null;
        this.roll = null;
        this.sourceFullDomeFov = null;
        this.sourceHorizontalFov = null;
        this.sourceProjection = null;
        this.targetFullDomeFov = null;
        this.targetHorizontalFov = null;
        this.targetProjection = null;
        this.tilt = null;
    }

    /**
     * Creates options for `CreateVRConverterOptions` with positional values.
     */
    public CreateVRConverterOptions(Long frameLayout) {
        this.frameLayout = frameLayout;
        this.invertRotation = null;
        this.outputFrameWidth = null;
        this.pan = null;
        this.roll = null;
        this.sourceFullDomeFov = null;
        this.sourceHorizontalFov = null;
        this.sourceProjection = null;
        this.targetFullDomeFov = null;
        this.targetHorizontalFov = null;
        this.targetProjection = null;
        this.tilt = null;
    }

    /**
     * Creates options for `CreateVRConverterOptions` with positional values.
     */
    public CreateVRConverterOptions(Long frameLayout, Long sourceProjection) {
        this.frameLayout = frameLayout;
        this.invertRotation = null;
        this.outputFrameWidth = null;
        this.pan = null;
        this.roll = null;
        this.sourceFullDomeFov = null;
        this.sourceHorizontalFov = null;
        this.sourceProjection = sourceProjection;
        this.targetFullDomeFov = null;
        this.targetHorizontalFov = null;
        this.targetProjection = null;
        this.tilt = null;
    }

    /**
     * Creates options for `CreateVRConverterOptions` with positional values.
     */
    public CreateVRConverterOptions(Long frameLayout, Long sourceProjection, Double sourceHorizontalFov) {
        this.frameLayout = frameLayout;
        this.invertRotation = null;
        this.outputFrameWidth = null;
        this.pan = null;
        this.roll = null;
        this.sourceFullDomeFov = null;
        this.sourceHorizontalFov = sourceHorizontalFov;
        this.sourceProjection = sourceProjection;
        this.targetFullDomeFov = null;
        this.targetHorizontalFov = null;
        this.targetProjection = null;
        this.tilt = null;
    }

    /**
     * Creates options for `CreateVRConverterOptions` with positional values.
     */
    public CreateVRConverterOptions(Long frameLayout, Long sourceProjection, Double sourceHorizontalFov, Long targetProjection) {
        this.frameLayout = frameLayout;
        this.invertRotation = null;
        this.outputFrameWidth = null;
        this.pan = null;
        this.roll = null;
        this.sourceFullDomeFov = null;
        this.sourceHorizontalFov = sourceHorizontalFov;
        this.sourceProjection = sourceProjection;
        this.targetFullDomeFov = null;
        this.targetHorizontalFov = null;
        this.targetProjection = targetProjection;
        this.tilt = null;
    }

    /**
     * Creates options for `CreateVRConverterOptions` with positional values.
     */
    public CreateVRConverterOptions(Long frameLayout, Long sourceProjection, Double sourceHorizontalFov, Long targetProjection, Double targetHorizontalFov) {
        this.frameLayout = frameLayout;
        this.invertRotation = null;
        this.outputFrameWidth = null;
        this.pan = null;
        this.roll = null;
        this.sourceFullDomeFov = null;
        this.sourceHorizontalFov = sourceHorizontalFov;
        this.sourceProjection = sourceProjection;
        this.targetFullDomeFov = null;
        this.targetHorizontalFov = targetHorizontalFov;
        this.targetProjection = targetProjection;
        this.tilt = null;
    }

    /**
     * Creates options for `CreateVRConverterOptions` with positional values.
     */
    public CreateVRConverterOptions(Long frameLayout, Long sourceProjection, Double sourceHorizontalFov, Long targetProjection, Double targetHorizontalFov, Double outputFrameWidth) {
        this.frameLayout = frameLayout;
        this.invertRotation = null;
        this.outputFrameWidth = outputFrameWidth;
        this.pan = null;
        this.roll = null;
        this.sourceFullDomeFov = null;
        this.sourceHorizontalFov = sourceHorizontalFov;
        this.sourceProjection = sourceProjection;
        this.targetFullDomeFov = null;
        this.targetHorizontalFov = targetHorizontalFov;
        this.targetProjection = targetProjection;
        this.tilt = null;
    }

    /**
     * Creates options for `CreateVRConverterOptions` with positional values.
     */
    public CreateVRConverterOptions(Long frameLayout, Long sourceProjection, Double sourceHorizontalFov, Long targetProjection, Double targetHorizontalFov, Double outputFrameWidth, Double tilt) {
        this.frameLayout = frameLayout;
        this.invertRotation = null;
        this.outputFrameWidth = outputFrameWidth;
        this.pan = null;
        this.roll = null;
        this.sourceFullDomeFov = null;
        this.sourceHorizontalFov = sourceHorizontalFov;
        this.sourceProjection = sourceProjection;
        this.targetFullDomeFov = null;
        this.targetHorizontalFov = targetHorizontalFov;
        this.targetProjection = targetProjection;
        this.tilt = tilt;
    }

    /**
     * Creates options for `CreateVRConverterOptions` with positional values.
     */
    public CreateVRConverterOptions(Long frameLayout, Long sourceProjection, Double sourceHorizontalFov, Long targetProjection, Double targetHorizontalFov, Double outputFrameWidth, Double tilt, Double pan) {
        this.frameLayout = frameLayout;
        this.invertRotation = null;
        this.outputFrameWidth = outputFrameWidth;
        this.pan = pan;
        this.roll = null;
        this.sourceFullDomeFov = null;
        this.sourceHorizontalFov = sourceHorizontalFov;
        this.sourceProjection = sourceProjection;
        this.targetFullDomeFov = null;
        this.targetHorizontalFov = targetHorizontalFov;
        this.targetProjection = targetProjection;
        this.tilt = tilt;
    }

    /**
     * Creates options for `CreateVRConverterOptions` with positional values.
     */
    public CreateVRConverterOptions(Long frameLayout, Long sourceProjection, Double sourceHorizontalFov, Long targetProjection, Double targetHorizontalFov, Double outputFrameWidth, Double tilt, Double pan, Double roll) {
        this.frameLayout = frameLayout;
        this.invertRotation = null;
        this.outputFrameWidth = outputFrameWidth;
        this.pan = pan;
        this.roll = roll;
        this.sourceFullDomeFov = null;
        this.sourceHorizontalFov = sourceHorizontalFov;
        this.sourceProjection = sourceProjection;
        this.targetFullDomeFov = null;
        this.targetHorizontalFov = targetHorizontalFov;
        this.targetProjection = targetProjection;
        this.tilt = tilt;
    }

    /**
     * Creates options for `CreateVRConverterOptions` with positional values.
     */
    public CreateVRConverterOptions(Long frameLayout, Long sourceProjection, Double sourceHorizontalFov, Long targetProjection, Double targetHorizontalFov, Double outputFrameWidth, Double tilt, Double pan, Double roll, Boolean invertRotation) {
        this.frameLayout = frameLayout;
        this.invertRotation = invertRotation;
        this.outputFrameWidth = outputFrameWidth;
        this.pan = pan;
        this.roll = roll;
        this.sourceFullDomeFov = null;
        this.sourceHorizontalFov = sourceHorizontalFov;
        this.sourceProjection = sourceProjection;
        this.targetFullDomeFov = null;
        this.targetHorizontalFov = targetHorizontalFov;
        this.targetProjection = targetProjection;
        this.tilt = tilt;
    }

    /**
     * Creates options for `CreateVRConverterOptions` with positional values.
     */
    public CreateVRConverterOptions(Long frameLayout, Long sourceProjection, Double sourceHorizontalFov, Long targetProjection, Double targetHorizontalFov, Double outputFrameWidth, Double tilt, Double pan, Double roll, Boolean invertRotation, Double sourceFullDomeFov) {
        this.frameLayout = frameLayout;
        this.invertRotation = invertRotation;
        this.outputFrameWidth = outputFrameWidth;
        this.pan = pan;
        this.roll = roll;
        this.sourceFullDomeFov = sourceFullDomeFov;
        this.sourceHorizontalFov = sourceHorizontalFov;
        this.sourceProjection = sourceProjection;
        this.targetFullDomeFov = null;
        this.targetHorizontalFov = targetHorizontalFov;
        this.targetProjection = targetProjection;
        this.tilt = tilt;
    }

    /**
     * Creates options for `CreateVRConverterOptions` with positional values.
     */
    public CreateVRConverterOptions(Long frameLayout, Long sourceProjection, Double sourceHorizontalFov, Long targetProjection, Double targetHorizontalFov, Double outputFrameWidth, Double tilt, Double pan, Double roll, Boolean invertRotation, Double sourceFullDomeFov, Double targetFullDomeFov) {
        this.frameLayout = frameLayout;
        this.invertRotation = invertRotation;
        this.outputFrameWidth = outputFrameWidth;
        this.pan = pan;
        this.roll = roll;
        this.sourceFullDomeFov = sourceFullDomeFov;
        this.sourceHorizontalFov = sourceHorizontalFov;
        this.sourceProjection = sourceProjection;
        this.targetFullDomeFov = targetFullDomeFov;
        this.targetHorizontalFov = targetHorizontalFov;
        this.targetProjection = targetProjection;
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
     * Builder for {@link CreateVRConverterOptions}.
     */
    public static final class Builder {
        private Long frameLayout;
        private Boolean invertRotation;
        private Double outputFrameWidth;
        private Double pan;
        private Double roll;
        private Double sourceFullDomeFov;
        private Double sourceHorizontalFov;
        private Long sourceProjection;
        private Double targetFullDomeFov;
        private Double targetHorizontalFov;
        private Long targetProjection;
        private Double tilt;

        /**
         * Frame Layout (0: Monoscopic, 1: Stereo - Over/Under, 2: Stereo - Side by Side).
         */
        public Builder frameLayout(Long value) {
            this.frameLayout = value;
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
         * Source FullDome FOV [range 1..360].
         */
        public Builder sourceFullDomeFov(Double value) {
            this.sourceFullDomeFov = value;
            return this;
        }

        /**
         * Source Horizontal FOV [range 1..360].
         */
        public Builder sourceHorizontalFov(Double value) {
            this.sourceHorizontalFov = value;
            return this;
        }

        /**
         * Source Projection (0: Equirectangular 2:1, 1: Cube-map 4:3, 2: Cube-map Pano2VR 3:2, 3: Cube-map GearVR 6:1, 4: Sphere-map, 5: 2D Source, 6: Cube-map Facebook 3:2, 7: Cube-map EAC 3:2, 8: Fisheye (FullDome)).
         */
        public Builder sourceProjection(Long value) {
            this.sourceProjection = value;
            return this;
        }

        /**
         * Target FullDome FOV [range 1..360].
         */
        public Builder targetFullDomeFov(Double value) {
            this.targetFullDomeFov = value;
            return this;
        }

        /**
         * Target Horizontal FOV [range 1..360].
         */
        public Builder targetHorizontalFov(Double value) {
            this.targetHorizontalFov = value;
            return this;
        }

        /**
         * Target Projection (0: Equirectangular 2:1, 1: Cube-map 4:3, 2: Cube-map Pano2VR 3:2, 3: Cube-map GearVR 6:1, 4: Sphere-map, 5: 2D Source, 6: Cube-map Facebook 3:2, 7: Cube-map EAC 3:2, 8: Fisheye (FullDome)).
         */
        public Builder targetProjection(Long value) {
            this.targetProjection = value;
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
        public CreateVRConverterOptions build() {
            return new CreateVRConverterOptions(this);
        }
    }
}
