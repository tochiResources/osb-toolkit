package moe.tochi.osbtk.client;

import moe.tochi.osbtk.model.Quaternion;
import java.util.List;
import java.util.Map;

/**
 * Convert a quaternion to a rotation matrix.
 */
public final class QuaternionToMatrixOptions {
    /**
     * The quaternion to convert.
     */
    public final Quaternion quaternion;

    private QuaternionToMatrixOptions(Builder builder) {
        this.quaternion = builder.quaternion;
    }

    /**
     * Creates options for `QuaternionToMatrixOptions` with positional values.
     */
    public QuaternionToMatrixOptions(Quaternion quaternion) {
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
     * Builder for {@link QuaternionToMatrixOptions}.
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
        public QuaternionToMatrixOptions build() {
            java.util.Objects.requireNonNull(quaternion, "quaternion");
            return new QuaternionToMatrixOptions(this);
        }
    }
}
