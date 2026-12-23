package moe.tochi.osbtk.client;

import java.util.List;
import java.util.Map;

/**
 * Request to create the `Depth of Field` 3D Channel effect.
 */
public final class CreateDepthOfFieldOptions {
    /**
     * Focal Bias [range 0..100].
     */
    public final Double focalBias;
    /**
     * Focal Plane [range -1000000..1000000].
     */
    public final Double focalPlane;
    /**
     * Focal Plane Thickness [range 0..1000000].
     */
    public final Double focalPlaneThickness;
    /**
     * Maximum Radius [range 0..500].
     */
    public final Double maximumRadius;

    private CreateDepthOfFieldOptions(Builder builder) {
        this.focalBias = builder.focalBias;
        this.focalPlane = builder.focalPlane;
        this.focalPlaneThickness = builder.focalPlaneThickness;
        this.maximumRadius = builder.maximumRadius;
    }

    /**
     * Creates options for `CreateDepthOfFieldOptions` with positional values.
     */
    public CreateDepthOfFieldOptions() {
        this.focalBias = null;
        this.focalPlane = null;
        this.focalPlaneThickness = null;
        this.maximumRadius = null;
    }

    /**
     * Creates options for `CreateDepthOfFieldOptions` with positional values.
     */
    public CreateDepthOfFieldOptions(Double focalPlane) {
        this.focalBias = null;
        this.focalPlane = focalPlane;
        this.focalPlaneThickness = null;
        this.maximumRadius = null;
    }

    /**
     * Creates options for `CreateDepthOfFieldOptions` with positional values.
     */
    public CreateDepthOfFieldOptions(Double focalPlane, Double maximumRadius) {
        this.focalBias = null;
        this.focalPlane = focalPlane;
        this.focalPlaneThickness = null;
        this.maximumRadius = maximumRadius;
    }

    /**
     * Creates options for `CreateDepthOfFieldOptions` with positional values.
     */
    public CreateDepthOfFieldOptions(Double focalPlane, Double maximumRadius, Double focalPlaneThickness) {
        this.focalBias = null;
        this.focalPlane = focalPlane;
        this.focalPlaneThickness = focalPlaneThickness;
        this.maximumRadius = maximumRadius;
    }

    /**
     * Creates options for `CreateDepthOfFieldOptions` with positional values.
     */
    public CreateDepthOfFieldOptions(Double focalPlane, Double maximumRadius, Double focalPlaneThickness, Double focalBias) {
        this.focalBias = focalBias;
        this.focalPlane = focalPlane;
        this.focalPlaneThickness = focalPlaneThickness;
        this.maximumRadius = maximumRadius;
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
     * Builder for {@link CreateDepthOfFieldOptions}.
     */
    public static final class Builder {
        private Double focalBias;
        private Double focalPlane;
        private Double focalPlaneThickness;
        private Double maximumRadius;

        /**
         * Focal Bias [range 0..100].
         */
        public Builder focalBias(Double value) {
            this.focalBias = value;
            return this;
        }

        /**
         * Focal Plane [range -1000000..1000000].
         */
        public Builder focalPlane(Double value) {
            this.focalPlane = value;
            return this;
        }

        /**
         * Focal Plane Thickness [range 0..1000000].
         */
        public Builder focalPlaneThickness(Double value) {
            this.focalPlaneThickness = value;
            return this;
        }

        /**
         * Maximum Radius [range 0..500].
         */
        public Builder maximumRadius(Double value) {
            this.maximumRadius = value;
            return this;
        }

        /**
         * Builds the options.
         *
         * @return the built options
         */
        public CreateDepthOfFieldOptions build() {
            return new CreateDepthOfFieldOptions(this);
        }
    }
}
