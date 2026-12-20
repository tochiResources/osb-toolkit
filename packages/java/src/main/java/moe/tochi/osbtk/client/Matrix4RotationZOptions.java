package moe.tochi.osbtk.client;

import java.util.List;
import java.util.Map;

/**
 * Build a rotation matrix around the Z axis (radians).
 */
public final class Matrix4RotationZOptions {
    /**
     * The rotation angle in radians.
     */
    public final Double angle;

    private Matrix4RotationZOptions(Builder builder) {
        this.angle = builder.angle;
    }

    /**
     * Creates options for `Matrix4RotationZOptions` with positional values.
     */
    public Matrix4RotationZOptions(Double angle) {
        java.util.Objects.requireNonNull(angle, "angle");
        this.angle = angle;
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
     * Builder for {@link Matrix4RotationZOptions}.
     */
    public static final class Builder {
        private Double angle;

        /**
         * The rotation angle in radians.
         */
        public Builder angle(Double value) {
            this.angle = value;
            return this;
        }

        /**
         * Builds the options.
         *
         * @return the built options
         */
        public Matrix4RotationZOptions build() {
            java.util.Objects.requireNonNull(angle, "angle");
            return new Matrix4RotationZOptions(this);
        }
    }
}
