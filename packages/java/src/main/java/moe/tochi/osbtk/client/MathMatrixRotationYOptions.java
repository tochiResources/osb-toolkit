package moe.tochi.osbtk.client;

import java.util.List;
import java.util.Map;

/**
 * Build a rotation matrix around the Y axis (radians).
 */
public final class MathMatrixRotationYOptions {
    /**
     * The rotation angle in radians.
     */
    public final Double angle;

    private MathMatrixRotationYOptions(Builder builder) {
        this.angle = builder.angle;
    }

    /**
     * Creates options for `MathMatrixRotationYOptions` with positional values.
     */
    public MathMatrixRotationYOptions(Double angle) {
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
     * Builder for {@link MathMatrixRotationYOptions}.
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
        public MathMatrixRotationYOptions build() {
            java.util.Objects.requireNonNull(angle, "angle");
            return new MathMatrixRotationYOptions(this);
        }
    }
}
