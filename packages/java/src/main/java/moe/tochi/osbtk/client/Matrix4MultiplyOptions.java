package moe.tochi.osbtk.client;

import moe.tochi.osbtk.model.Matrix4;
import java.util.List;
import java.util.Map;

/**
 * Multiply two 4x4 matrices.
 */
public final class Matrix4MultiplyOptions {
    /**
     * The left matrix.
     */
    public final Matrix4 a;
    /**
     * The right matrix.
     */
    public final Matrix4 b;

    private Matrix4MultiplyOptions(Builder builder) {
        this.a = builder.a;
        this.b = builder.b;
    }

    /**
     * Creates options for `Matrix4MultiplyOptions` with positional values.
     */
    public Matrix4MultiplyOptions(Matrix4 a, Matrix4 b) {
        java.util.Objects.requireNonNull(a, "a");
        java.util.Objects.requireNonNull(b, "b");
        this.a = a;
        this.b = b;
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
     * Builder for {@link Matrix4MultiplyOptions}.
     */
    public static final class Builder {
        private Matrix4 a;
        private Matrix4 b;

        /**
         * The left matrix.
         */
        public Builder a(Matrix4 value) {
            this.a = value;
            return this;
        }

        /**
         * The right matrix.
         */
        public Builder b(Matrix4 value) {
            this.b = value;
            return this;
        }

        /**
         * Builds the options.
         *
         * @return the built options
         */
        public Matrix4MultiplyOptions build() {
            java.util.Objects.requireNonNull(a, "a");
            java.util.Objects.requireNonNull(b, "b");
            return new Matrix4MultiplyOptions(this);
        }
    }
}
