package moe.tochi.osbtk.client;

import moe.tochi.osbtk.model.Vector4;
import java.util.List;
import java.util.Map;

/**
 * Subtract two 4D vectors.
 */
public final class Vector4SubtractOptions {
    /**
     * The first 4D vector.
     */
    public final Vector4 a;
    /**
     * The second 4D vector.
     */
    public final Vector4 b;

    private Vector4SubtractOptions(Builder builder) {
        this.a = builder.a;
        this.b = builder.b;
    }

    /**
     * Creates options for `Vector4SubtractOptions` with positional values.
     */
    public Vector4SubtractOptions(Vector4 a, Vector4 b) {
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
     * Builder for {@link Vector4SubtractOptions}.
     */
    public static final class Builder {
        private Vector4 a;
        private Vector4 b;

        /**
         * The first 4D vector.
         */
        public Builder a(Vector4 value) {
            this.a = value;
            return this;
        }

        /**
         * The second 4D vector.
         */
        public Builder b(Vector4 value) {
            this.b = value;
            return this;
        }

        /**
         * Builds the options.
         *
         * @return the built options
         */
        public Vector4SubtractOptions build() {
            java.util.Objects.requireNonNull(a, "a");
            java.util.Objects.requireNonNull(b, "b");
            return new Vector4SubtractOptions(this);
        }
    }
}
