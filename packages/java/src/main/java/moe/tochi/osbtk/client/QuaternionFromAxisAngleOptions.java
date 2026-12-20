package moe.tochi.osbtk.client;

import moe.tochi.osbtk.model.Vector3;
import java.util.List;
import java.util.Map;

/**
 * Build a quaternion from an axis and an angle (radians).
 */
public final class QuaternionFromAxisAngleOptions {
    /**
     * The rotation angle in radians.
     */
    public final Double angle;
    /**
     * The rotation axis.
     */
    public final Vector3 axis;

    private QuaternionFromAxisAngleOptions(Builder builder) {
        this.angle = builder.angle;
        this.axis = builder.axis;
    }

    /**
     * Creates options for `QuaternionFromAxisAngleOptions` with positional values.
     */
    public QuaternionFromAxisAngleOptions(Vector3 axis, Double angle) {
        java.util.Objects.requireNonNull(axis, "axis");
        java.util.Objects.requireNonNull(angle, "angle");
        this.angle = angle;
        this.axis = axis;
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
     * Builder for {@link QuaternionFromAxisAngleOptions}.
     */
    public static final class Builder {
        private Double angle;
        private Vector3 axis;

        /**
         * The rotation angle in radians.
         */
        public Builder angle(Double value) {
            this.angle = value;
            return this;
        }

        /**
         * The rotation axis.
         */
        public Builder axis(Vector3 value) {
            this.axis = value;
            return this;
        }

        /**
         * Builds the options.
         *
         * @return the built options
         */
        public QuaternionFromAxisAngleOptions build() {
            java.util.Objects.requireNonNull(angle, "angle");
            java.util.Objects.requireNonNull(axis, "axis");
            return new QuaternionFromAxisAngleOptions(this);
        }
    }
}
