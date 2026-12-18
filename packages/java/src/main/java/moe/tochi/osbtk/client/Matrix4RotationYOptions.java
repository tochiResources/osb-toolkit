package moe.tochi.osbtk.client;

import java.util.List;
import java.util.Map;

/**
 * Build a rotation matrix around the Y axis (radians).
 */
public final class Matrix4RotationYOptions {
    /**
     * The rotation angle in radians.
     */
    public final Double angle;

    private Matrix4RotationYOptions(Builder builder) {
        this.angle = builder.angle;
    }

    /**
     * Creates options for `Matrix4RotationYOptions` with positional values.
     */
    public Matrix4RotationYOptions(Double angle) {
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
     * Builder for {@link Matrix4RotationYOptions}.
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
        public Matrix4RotationYOptions build() {
            java.util.Objects.requireNonNull(angle, "angle");
            return new Matrix4RotationYOptions(this);
        }
    }
}
