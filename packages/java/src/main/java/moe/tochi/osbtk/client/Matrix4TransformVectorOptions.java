package moe.tochi.osbtk.client;

import moe.tochi.osbtk.model.Matrix4;
import moe.tochi.osbtk.model.Vector4;
import java.util.List;
import java.util.Map;

/**
 * Transform a 4D vector by a 4x4 matrix.
 */
public final class Matrix4TransformVectorOptions {
    /**
     * The transform matrix.
     */
    public final Matrix4 matrix;
    /**
     * The vector to transform.
     */
    public final Vector4 vector;

    private Matrix4TransformVectorOptions(Builder builder) {
        this.matrix = builder.matrix;
        this.vector = builder.vector;
    }

    /**
     * Creates options for `Matrix4TransformVectorOptions` with positional values.
     */
    public Matrix4TransformVectorOptions(Matrix4 matrix, Vector4 vector) {
        java.util.Objects.requireNonNull(matrix, "matrix");
        java.util.Objects.requireNonNull(vector, "vector");
        this.matrix = matrix;
        this.vector = vector;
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
     * Builder for {@link Matrix4TransformVectorOptions}.
     */
    public static final class Builder {
        private Matrix4 matrix;
        private Vector4 vector;

        /**
         * The transform matrix.
         */
        public Builder matrix(Matrix4 value) {
            this.matrix = value;
            return this;
        }

        /**
         * The vector to transform.
         */
        public Builder vector(Vector4 value) {
            this.vector = value;
            return this;
        }

        /**
         * Builds the options.
         *
         * @return the built options
         */
        public Matrix4TransformVectorOptions build() {
            java.util.Objects.requireNonNull(matrix, "matrix");
            java.util.Objects.requireNonNull(vector, "vector");
            return new Matrix4TransformVectorOptions(this);
        }
    }
}
