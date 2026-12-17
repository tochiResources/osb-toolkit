package moe.tochi.osbtk.client;

import moe.tochi.osbtk.model.Matrix4;
import java.util.List;
import java.util.Map;

/**
 * Compute the determinant of a 4x4 matrix.
 */
public final class MathMatrixDeterminantOptions {
    /**
     * The input matrix.
     */
    public final Matrix4 value;

    private MathMatrixDeterminantOptions(Builder builder) {
        this.value = builder.value;
    }

    /**
     * Creates options for `MathMatrixDeterminantOptions` with positional values.
     */
    public MathMatrixDeterminantOptions(Matrix4 value) {
        java.util.Objects.requireNonNull(value, "value");
        this.value = value;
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
     * Builder for {@link MathMatrixDeterminantOptions}.
     */
    public static final class Builder {
        private Matrix4 value;

        /**
         * The input matrix.
         */
        public Builder value(Matrix4 value) {
            this.value = value;
            return this;
        }

        /**
         * Builds the options.
         *
         * @return the built options
         */
        public MathMatrixDeterminantOptions build() {
            java.util.Objects.requireNonNull(value, "value");
            return new MathMatrixDeterminantOptions(this);
        }
    }
}
