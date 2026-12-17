package moe.tochi.osbtk.client;

import moe.tochi.osbtk.model.Vector2;
import java.util.List;
import java.util.Map;

/**
 * Linearly interpolate between two 2D vectors.
 */
public final class MathVec2LerpOptions {
    /**
     * The vector at `t = 0`.
     */
    public final Vector2 a;
    /**
     * The vector at `t = 1`.
     */
    public final Vector2 b;
    /**
     * The interpolation factor.
     */
    public final Double t;

    private MathVec2LerpOptions(Builder builder) {
        this.a = builder.a;
        this.b = builder.b;
        this.t = builder.t;
    }

    /**
     * Creates options for `MathVec2LerpOptions` with positional values.
     */
    public MathVec2LerpOptions(Vector2 a, Vector2 b, Double t) {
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
     * Builder for {@link MathVec2LerpOptions}.
     */
    public static final class Builder {
        private Vector2 a;
        private Vector2 b;
        private Double t;

        /**
         * The vector at `t = 0`.
         */
        public Builder a(Vector2 value) {
            this.a = value;
            return this;
        }

        /**
         * The vector at `t = 1`.
         */
        public Builder b(Vector2 value) {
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
        public MathVec2LerpOptions build() {
            java.util.Objects.requireNonNull(a, "a");
            java.util.Objects.requireNonNull(b, "b");
            java.util.Objects.requireNonNull(t, "t");
            return new MathVec2LerpOptions(this);
        }
    }
}
