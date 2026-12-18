package moe.tochi.osbtk.client;

import moe.tochi.osbtk.model.Vector3;
import java.util.List;
import java.util.Map;

/**
 * Linearly interpolate between two 3D vectors.
 */
public final class Vector3LerpOptions {
    /**
     * The vector at `t = 0`.
     */
    public final Vector3 a;
    /**
     * The vector at `t = 1`.
     */
    public final Vector3 b;
    /**
     * The interpolation factor.
     */
    public final Double t;

    private Vector3LerpOptions(Builder builder) {
        this.a = builder.a;
        this.b = builder.b;
        this.t = builder.t;
    }

    /**
     * Creates options for `Vector3LerpOptions` with positional values.
     */
    public Vector3LerpOptions(Vector3 a, Vector3 b, Double t) {
        java.util.Objects.requireNonNull(a, "a");
        java.util.Objects.requireNonNull(b, "b");
        java.util.Objects.requireNonNull(t, "t");
        this.a = a;
        this.b = b;
        this.t = t;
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
     * Builder for {@link Vector3LerpOptions}.
     */
    public static final class Builder {
        private Vector3 a;
        private Vector3 b;
        private Double t;

        /**
         * The vector at `t = 0`.
         */
        public Builder a(Vector3 value) {
            this.a = value;
            return this;
        }

        /**
         * The vector at `t = 1`.
         */
        public Builder b(Vector3 value) {
            this.b = value;
            return this;
        }

        /**
         * The interpolation factor.
         */
        public Builder t(Double value) {
            this.t = value;
            return this;
        }

        /**
         * Builds the options.
         *
         * @return the built options
         */
        public Vector3LerpOptions build() {
            java.util.Objects.requireNonNull(a, "a");
            java.util.Objects.requireNonNull(b, "b");
            java.util.Objects.requireNonNull(t, "t");
            return new Vector3LerpOptions(this);
        }
    }
}
