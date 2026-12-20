package moe.tochi.osbtk.client;

import moe.tochi.osbtk.model.Vector3;
import java.util.List;
import java.util.Map;

/**
 * Multiply two 3D vectors component-wise.
 */
public final class Vector3MultiplyOptions {
    /**
     * The first 3D vector.
     */
    public final Vector3 a;
    /**
     * The second 3D vector.
     */
    public final Vector3 b;

    private Vector3MultiplyOptions(Builder builder) {
        this.a = builder.a;
        this.b = builder.b;
    }

    /**
     * Creates options for `Vector3MultiplyOptions` with positional values.
     */
    public Vector3MultiplyOptions(Vector3 a, Vector3 b) {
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
     * Builder for {@link Vector3MultiplyOptions}.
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
        public Vector3MultiplyOptions build() {
            java.util.Objects.requireNonNull(a, "a");
            java.util.Objects.requireNonNull(b, "b");
            return new Vector3MultiplyOptions(this);
        }
    }
}
