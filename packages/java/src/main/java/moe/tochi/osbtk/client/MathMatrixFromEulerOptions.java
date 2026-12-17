package moe.tochi.osbtk.client;

import java.util.List;
import java.util.Map;

/**
 * Build a rotation matrix from intrinsic XYZ Euler angles (radians).
 */
public final class MathMatrixFromEulerOptions {
    /**
     * The X rotation in radians.
     */
    public final Double x;
    /**
     * The Y rotation in radians.
     */
    public final Double y;
    /**
     * The Z rotation in radians.
     */
    public final Double z;

    private MathMatrixFromEulerOptions(Builder builder) {
        this.x = builder.x;
        this.y = builder.y;
        this.z = builder.z;
    }

    /**
     * Creates options for `MathMatrixFromEulerOptions` with positional values.
     */
    public MathMatrixFromEulerOptions(Double x, Double y, Double z) {
        java.util.Objects.requireNonNull(x, "x");
        java.util.Objects.requireNonNull(y, "y");
        java.util.Objects.requireNonNull(z, "z");
        this.x = x;
        this.y = y;
        this.z = z;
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
     * Builder for {@link MathMatrixFromEulerOptions}.
     */
    public static final class Builder {
        private Double x;
        private Double y;
        private Double z;

        /**
         * The X rotation in radians.
         */
        public Builder x(Double value) {
            this.x = value;
            return this;
        }

        /**
         * The Y rotation in radians.
         */
        public Builder y(Double value) {
            this.y = value;
            return this;
        }

        /**
         * The Z rotation in radians.
         */
        public Builder z(Double value) {
            this.z = value;
            return this;
        }

        /**
         * Builds the options.
         *
         * @return the built options
         */
        public MathMatrixFromEulerOptions build() {
            java.util.Objects.requireNonNull(x, "x");
            java.util.Objects.requireNonNull(y, "y");
            java.util.Objects.requireNonNull(z, "z");
            return new MathMatrixFromEulerOptions(this);
        }
    }
}
