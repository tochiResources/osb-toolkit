package moe.tochi.osbtk.client;

import moe.tochi.osbtk.model.Matrix4;
import java.util.List;
import java.util.Map;

/**
 * Transpose a 4x4 matrix.
 */
public final class Matrix4TransposeOptions {
    /**
     * The matrix to transpose.
     */
    public final Matrix4 value;

    private Matrix4TransposeOptions(Builder builder) {
        this.value = builder.value;
    }

    /**
     * Creates options for `Matrix4TransposeOptions` with positional values.
     */
    public Matrix4TransposeOptions(Matrix4 value) {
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
     * Builder for {@link Matrix4TransposeOptions}.
     */
    public static final class Builder {
        private Matrix4 value;

        /**
         * The matrix to transpose.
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
        public Matrix4TransposeOptions build() {
            java.util.Objects.requireNonNull(value, "value");
            return new Matrix4TransposeOptions(this);
        }
    }
}
