package moe.tochi.osbtk.client;

import java.util.List;
import java.util.Map;

/**
 * Build a rotation matrix around the Z axis (radians).
 */
public final class MathMatrixRotationZOptions {
    /**
     * The rotation angle in radians.
     */
    public final Double angle;

    private MathMatrixRotationZOptions(Builder builder) {
        this.angle = builder.angle;
    }

    /**
     * Creates options for `MathMatrixRotationZOptions` with positional values.
     */
    public MathMatrixRotationZOptions(Double angle) {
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
     * Builder for {@link MathMatrixRotationZOptions}.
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
        public MathMatrixRotationZOptions build() {
            java.util.Objects.requireNonNull(angle, "angle");
            return new MathMatrixRotationZOptions(this);
        }
    }
}
