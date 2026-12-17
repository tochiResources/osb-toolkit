package moe.tochi.osbtk.client;

import java.util.List;
import java.util.Map;

/**
 * Build a rotation matrix around the X axis (radians).
 */
public final class MathMatrixRotationXOptions {
    /**
     * The rotation angle in radians.
     */
    public final Double angle;

    private MathMatrixRotationXOptions(Builder builder) {
        this.angle = builder.angle;
    }

    /**
     * Creates options for `MathMatrixRotationXOptions` with positional values.
     */
    public MathMatrixRotationXOptions(Double angle) {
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
     * Builder for {@link MathMatrixRotationXOptions}.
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
        public MathMatrixRotationXOptions build() {
            java.util.Objects.requireNonNull(angle, "angle");
            return new MathMatrixRotationXOptions(this);
        }
    }
}
