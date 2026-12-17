package moe.tochi.osbtk.client;

import moe.tochi.osbtk.model.Vector3;
import java.util.List;
import java.util.Map;

/**
 * Compute the cross product of two 3D vectors.
 */
public final class MathVec3CrossOptions {
    /**
     * The first 3D vector.
     */
    public final Vector3 a;
    /**
     * The second 3D vector.
     */
    public final Vector3 b;

    private MathVec3CrossOptions(Builder builder) {
        this.a = builder.a;
        this.b = builder.b;
    }

    /**
     * Creates options for `MathVec3CrossOptions` with positional values.
     */
    public MathVec3CrossOptions(Vector3 a, Vector3 b) {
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
     * Builder for {@link MathVec3CrossOptions}.
     */
    public static final class Builder {
        private Vector3 a;
        private Vector3 b;

        /**
         * The first 3D vector.
         */
        public Builder a(Vector3 value) {
            this.a = value;
            return this;
        }

        /**
         * The second 3D vector.
         */
        public Builder b(Vector3 value) {
            this.b = value;
            return this;
        }

        /**
         * Builds the options.
         *
         * @return the built options
         */
        public MathVec3CrossOptions build() {
            java.util.Objects.requireNonNull(a, "a");
            java.util.Objects.requireNonNull(b, "b");
            return new MathVec3CrossOptions(this);
        }
    }
}
