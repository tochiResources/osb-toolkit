package moe.tochi.osbtk.client;

import moe.tochi.osbtk.model.Quaternion;
import java.util.List;
import java.util.Map;

/**
 * Convert a quaternion to a rotation matrix.
 */
public final class MathQuaternionToMatrixOptions {
    /**
     * The quaternion to convert.
     */
    public final Quaternion quaternion;

    private MathQuaternionToMatrixOptions(Builder builder) {
        this.quaternion = builder.quaternion;
    }

    /**
     * Creates options for `MathQuaternionToMatrixOptions` with positional values.
     */
    public MathQuaternionToMatrixOptions(Quaternion quaternion) {
        java.util.Objects.requireNonNull(quaternion, "quaternion");
        this.quaternion = quaternion;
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
     * Builder for {@link MathQuaternionToMatrixOptions}.
     */
    public static final class Builder {
        private Quaternion quaternion;

        /**
         * The quaternion to convert.
         */
        public Builder quaternion(Quaternion value) {
            this.quaternion = value;
            return this;
        }

        /**
         * Builds the options.
         *
         * @return the built options
         */
        public MathQuaternionToMatrixOptions build() {
            java.util.Objects.requireNonNull(quaternion, "quaternion");
            return new MathQuaternionToMatrixOptions(this);
        }
    }
}
