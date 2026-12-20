package moe.tochi.osbtk.client;

import moe.tochi.osbtk.model.Quaternion;
import moe.tochi.osbtk.model.Vector3;
import java.util.List;
import java.util.Map;

/**
 * Rotate a 3D vector by a quaternion.
 */
public final class QuaternionRotateVectorOptions {
    /**
     * The rotation quaternion.
     */
    public final Quaternion quaternion;
    /**
     * The vector to rotate.
     */
    public final Vector3 vector;

    private QuaternionRotateVectorOptions(Builder builder) {
        this.quaternion = builder.quaternion;
        this.vector = builder.vector;
    }

    /**
     * Creates options for `QuaternionRotateVectorOptions` with positional values.
     */
    public QuaternionRotateVectorOptions(Quaternion quaternion, Vector3 vector) {
        java.util.Objects.requireNonNull(quaternion, "quaternion");
        java.util.Objects.requireNonNull(vector, "vector");
        this.quaternion = quaternion;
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
     * Builder for {@link QuaternionRotateVectorOptions}.
     */
    public static final class Builder {
        private Quaternion quaternion;
        private Vector3 vector;

        /**
         * The rotation quaternion.
         */
        public Builder quaternion(Quaternion value) {
            this.quaternion = value;
            return this;
        }

        /**
         * The vector to rotate.
         */
        public Builder vector(Vector3 value) {
            this.vector = value;
            return this;
        }

        /**
         * Builds the options.
         *
         * @return the built options
         */
        public QuaternionRotateVectorOptions build() {
            java.util.Objects.requireNonNull(quaternion, "quaternion");
            java.util.Objects.requireNonNull(vector, "vector");
            return new QuaternionRotateVectorOptions(this);
        }
    }
}
