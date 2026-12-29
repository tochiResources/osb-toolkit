package moe.tochi.osbtk.client;

import moe.tochi.osbtk.model.Matrix4;
import moe.tochi.osbtk.model.Vector3;
import java.util.List;
import java.util.Map;

/**
 * Project a 3D point through a 4x4 matrix.
 */
public final class Matrix4TransformPointOptions {
    /**
     * The transform matrix.
     */
    public final Matrix4 matrix;
    /**
     * The point to transform.
     */
    public final Vector3 point;

    private Matrix4TransformPointOptions(Builder builder) {
        this.matrix = builder.matrix;
        this.point = builder.point;
    }

    /**
     * Creates options for `Matrix4TransformPointOptions` with positional values.
     */
    public Matrix4TransformPointOptions(Matrix4 matrix, Vector3 point) {
        java.util.Objects.requireNonNull(matrix, "matrix");
        java.util.Objects.requireNonNull(point, "point");
        this.matrix = matrix;
        this.point = point;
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
     * Builder for {@link Matrix4TransformPointOptions}.
     */
    public static final class Builder {
        private Matrix4 matrix;
        private Vector3 point;

        /**
         * The transform matrix.
         */
        public Builder matrix(Matrix4 value) {
            this.matrix = value;
            return this;
        }

        /**
         * The point to transform.
         */
        public Builder point(Vector3 value) {
            this.point = value;
            return this;
        }

        /**
         * Builds the options.
         *
         * @return the built options
         */
        public Matrix4TransformPointOptions build() {
            java.util.Objects.requireNonNull(matrix, "matrix");
            java.util.Objects.requireNonNull(point, "point");
            return new Matrix4TransformPointOptions(this);
        }
    }
}
