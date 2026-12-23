package moe.tochi.osbtk.client;

import java.util.List;
import java.util.Map;

/**
 * Request to create the `VR Rotate Sphere` Immersive Video effect.
 */
public final class CreateVRRotateSphereOptions {
    /**
     * Frame Layout (0: Monoscopic, 1: Stereo - Over/Under, 2: Stereo - Side by Side).
     */
    public final Long frameLayout;
    /**
     * Horizontal Field of View [range 1..360].
     */
    public final Double horizontalFieldOfView;
    /**
     * Invert Rotation.
     */
    public final Boolean invertRotation;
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
    /**
     * Vertical Field of View [range 1..180].
     */
    public final Double verticalFieldOfView;

    private CreateVRRotateSphereOptions(Builder builder) {
        this.frameLayout = builder.frameLayout;
        this.horizontalFieldOfView = builder.horizontalFieldOfView;
        this.invertRotation = builder.invertRotation;
        this.pan = builder.pan;
        this.roll = builder.roll;
        this.tilt = builder.tilt;
        this.verticalFieldOfView = builder.verticalFieldOfView;
    }

    /**
     * Creates options for `CreateVRRotateSphereOptions` with positional values.
     */
    public CreateVRRotateSphereOptions() {
        this.frameLayout = null;
        this.horizontalFieldOfView = null;
        this.invertRotation = null;
        this.pan = null;
        this.roll = null;
        this.tilt = null;
        this.verticalFieldOfView = null;
    }

    /**
     * Creates options for `CreateVRRotateSphereOptions` with positional values.
     */
    public CreateVRRotateSphereOptions(Long frameLayout) {
        this.frameLayout = frameLayout;
        this.horizontalFieldOfView = null;
        this.invertRotation = null;
        this.pan = null;
        this.roll = null;
        this.tilt = null;
        this.verticalFieldOfView = null;
    }

    /**
     * Creates options for `CreateVRRotateSphereOptions` with positional values.
     */
    public CreateVRRotateSphereOptions(Long frameLayout, Double horizontalFieldOfView) {
        this.frameLayout = frameLayout;
        this.horizontalFieldOfView = horizontalFieldOfView;
        this.invertRotation = null;
        this.pan = null;
        this.roll = null;
        this.tilt = null;
        this.verticalFieldOfView = null;
    }

    /**
     * Creates options for `CreateVRRotateSphereOptions` with positional values.
     */
    public CreateVRRotateSphereOptions(Long frameLayout, Double horizontalFieldOfView, Double verticalFieldOfView) {
        this.frameLayout = frameLayout;
        this.horizontalFieldOfView = horizontalFieldOfView;
        this.invertRotation = null;
        this.pan = null;
        this.roll = null;
        this.tilt = null;
        this.verticalFieldOfView = verticalFieldOfView;
    }

    /**
     * Creates options for `CreateVRRotateSphereOptions` with positional values.
     */
    public CreateVRRotateSphereOptions(Long frameLayout, Double horizontalFieldOfView, Double verticalFieldOfView, Boolean invertRotation) {
        this.frameLayout = frameLayout;
        this.horizontalFieldOfView = horizontalFieldOfView;
        this.invertRotation = invertRotation;
        this.pan = null;
        this.roll = null;
        this.tilt = null;
        this.verticalFieldOfView = verticalFieldOfView;
    }

    /**
     * Creates options for `CreateVRRotateSphereOptions` with positional values.
     */
    public CreateVRRotateSphereOptions(Long frameLayout, Double horizontalFieldOfView, Double verticalFieldOfView, Boolean invertRotation, Double tilt) {
        this.frameLayout = frameLayout;
        this.horizontalFieldOfView = horizontalFieldOfView;
        this.invertRotation = invertRotation;
        this.pan = null;
        this.roll = null;
        this.tilt = tilt;
        this.verticalFieldOfView = verticalFieldOfView;
    }

    /**
     * Creates options for `CreateVRRotateSphereOptions` with positional values.
     */
    public CreateVRRotateSphereOptions(Long frameLayout, Double horizontalFieldOfView, Double verticalFieldOfView, Boolean invertRotation, Double tilt, Double pan) {
        this.frameLayout = frameLayout;
        this.horizontalFieldOfView = horizontalFieldOfView;
        this.invertRotation = invertRotation;
        this.pan = pan;
        this.roll = null;
        this.tilt = tilt;
        this.verticalFieldOfView = verticalFieldOfView;
    }

    /**
     * Creates options for `CreateVRRotateSphereOptions` with positional values.
     */
    public CreateVRRotateSphereOptions(Long frameLayout, Double horizontalFieldOfView, Double verticalFieldOfView, Boolean invertRotation, Double tilt, Double pan, Double roll) {
        this.frameLayout = frameLayout;
        this.horizontalFieldOfView = horizontalFieldOfView;
        this.invertRotation = invertRotation;
        this.pan = pan;
        this.roll = roll;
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
     * Builder for {@link CreateVRRotateSphereOptions}.
     */
    public static final class Builder {
        private Long frameLayout;
        private Double horizontalFieldOfView;
        private Boolean invertRotation;
        private Double pan;
        private Double roll;
        private Double tilt;
        private Double verticalFieldOfView;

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
         * Invert Rotation.
         */
        public Builder invertRotation(Boolean value) {
            this.invertRotation = value;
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
        public CreateVRRotateSphereOptions build() {
            return new CreateVRRotateSphereOptions(this);
        }
    }
}
