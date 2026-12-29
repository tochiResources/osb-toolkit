package moe.tochi.osbtk.client;

import moe.tochi.osbtk.model.Vector2;
import java.util.List;
import java.util.Map;

/**
 * Request to create the `Optics Compensation` Distort effect.
 */
public final class CreateOpticsCompensationOptions {
    /**
     * Field Of View (FOV) [range 0..180].
     */
    public final Double fieldOfView;
    /**
     * FOV Orientation (0: Horizontal, 1: Vertical, 2: Diagonal).
     */
    public final Long fovOrientation;
    /**
     * Optimal Pixels (Invalidates Resize).
     */
    public final Boolean optimalPixels;
    /**
     * Resize (0: Off, 1: Max 2X, 2: Max 4X, 3: Unlimited).
     */
    public final Long resize;
    /**
     * Reverse Lens Distortion.
     */
    public final Boolean reverseLensDistortion;
    /**
     * View Center.
     */
    public final Vector2 viewCenter;

    private CreateOpticsCompensationOptions(Builder builder) {
        this.fieldOfView = builder.fieldOfView;
        this.fovOrientation = builder.fovOrientation;
        this.optimalPixels = builder.optimalPixels;
        this.resize = builder.resize;
        this.reverseLensDistortion = builder.reverseLensDistortion;
        this.viewCenter = builder.viewCenter;
    }

    /**
     * Creates options for `CreateOpticsCompensationOptions` with positional values.
     */
    public CreateOpticsCompensationOptions() {
        this.fieldOfView = null;
        this.fovOrientation = null;
        this.optimalPixels = null;
        this.resize = null;
        this.reverseLensDistortion = null;
        this.viewCenter = null;
    }

    /**
     * Creates options for `CreateOpticsCompensationOptions` with positional values.
     */
    public CreateOpticsCompensationOptions(Double fieldOfView) {
        this.fieldOfView = fieldOfView;
        this.fovOrientation = null;
        this.optimalPixels = null;
        this.resize = null;
        this.reverseLensDistortion = null;
        this.viewCenter = null;
    }

    /**
     * Creates options for `CreateOpticsCompensationOptions` with positional values.
     */
    public CreateOpticsCompensationOptions(Double fieldOfView, Boolean reverseLensDistortion) {
        this.fieldOfView = fieldOfView;
        this.fovOrientation = null;
        this.optimalPixels = null;
        this.resize = null;
        this.reverseLensDistortion = reverseLensDistortion;
        this.viewCenter = null;
    }

    /**
     * Creates options for `CreateOpticsCompensationOptions` with positional values.
     */
    public CreateOpticsCompensationOptions(Double fieldOfView, Boolean reverseLensDistortion, Long fovOrientation) {
        this.fieldOfView = fieldOfView;
        this.fovOrientation = fovOrientation;
        this.optimalPixels = null;
        this.resize = null;
        this.reverseLensDistortion = reverseLensDistortion;
        this.viewCenter = null;
    }

    /**
     * Creates options for `CreateOpticsCompensationOptions` with positional values.
     */
    public CreateOpticsCompensationOptions(Double fieldOfView, Boolean reverseLensDistortion, Long fovOrientation, Vector2 viewCenter) {
        this.fieldOfView = fieldOfView;
        this.fovOrientation = fovOrientation;
        this.optimalPixels = null;
        this.resize = null;
        this.reverseLensDistortion = reverseLensDistortion;
        this.viewCenter = viewCenter;
    }

    /**
     * Creates options for `CreateOpticsCompensationOptions` with positional values.
     */
    public CreateOpticsCompensationOptions(Double fieldOfView, Boolean reverseLensDistortion, Long fovOrientation, Vector2 viewCenter, Boolean optimalPixels) {
        this.fieldOfView = fieldOfView;
        this.fovOrientation = fovOrientation;
        this.optimalPixels = optimalPixels;
        this.resize = null;
        this.reverseLensDistortion = reverseLensDistortion;
        this.viewCenter = viewCenter;
    }

    /**
     * Creates options for `CreateOpticsCompensationOptions` with positional values.
     */
    public CreateOpticsCompensationOptions(Double fieldOfView, Boolean reverseLensDistortion, Long fovOrientation, Vector2 viewCenter, Boolean optimalPixels, Long resize) {
        this.fieldOfView = fieldOfView;
        this.fovOrientation = fovOrientation;
        this.optimalPixels = optimalPixels;
        this.resize = resize;
        this.reverseLensDistortion = reverseLensDistortion;
        this.viewCenter = viewCenter;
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
     * Builder for {@link CreateOpticsCompensationOptions}.
     */
    public static final class Builder {
        private Double fieldOfView;
        private Long fovOrientation;
        private Boolean optimalPixels;
        private Long resize;
        private Boolean reverseLensDistortion;
        private Vector2 viewCenter;

        /**
         * Field Of View (FOV) [range 0..180].
         */
        public Builder fieldOfView(Double value) {
            this.fieldOfView = value;
            return this;
        }

        /**
         * FOV Orientation (0: Horizontal, 1: Vertical, 2: Diagonal).
         */
        public Builder fovOrientation(Long value) {
            this.fovOrientation = value;
            return this;
        }

        /**
         * Optimal Pixels (Invalidates Resize).
         */
        public Builder optimalPixels(Boolean value) {
            this.optimalPixels = value;
            return this;
        }

        /**
         * Resize (0: Off, 1: Max 2X, 2: Max 4X, 3: Unlimited).
         */
        public Builder resize(Long value) {
            this.resize = value;
            return this;
        }

        /**
         * Reverse Lens Distortion.
         */
        public Builder reverseLensDistortion(Boolean value) {
            this.reverseLensDistortion = value;
            return this;
        }

        /**
         * View Center.
         */
        public Builder viewCenter(Vector2 value) {
            this.viewCenter = value;
            return this;
        }

        /**
         * Builds the options.
         *
         * @return the built options
         */
        public CreateOpticsCompensationOptions build() {
            return new CreateOpticsCompensationOptions(this);
        }
    }
}
