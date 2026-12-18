package moe.tochi.osbtk.client;

import java.util.List;
import java.util.Map;

/**
 * Linearly interpolate between two scalars by `t`.
 */
public final class MathLerpOptions {
    /**
     * The value at `t = 0`.
     */
    public final Double a;
    /**
     * The value at `t = 1`.
     */
    public final Double b;
    /**
     * The interpolation factor.
     */
    public final Double t;

    private MathLerpOptions(Builder builder) {
        this.a = builder.a;
        this.b = builder.b;
        this.t = builder.t;
    }

    /**
     * Creates options for `MathLerpOptions` with positional values.
     */
    public MathLerpOptions(Double a, Double b, Double t) {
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
     * Builder for {@link MathLerpOptions}.
     */
    public static final class Builder {
        private Double a;
        private Double b;
        private Double t;

        /**
         * The value at `t = 0`.
         */
        public Builder a(Double value) {
            this.a = value;
            return this;
        }

        /**
         * The value at `t = 1`.
         */
        public Builder b(Double value) {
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
        public MathLerpOptions build() {
            java.util.Objects.requireNonNull(a, "a");
            java.util.Objects.requireNonNull(b, "b");
            java.util.Objects.requireNonNull(t, "t");
            return new MathLerpOptions(this);
        }
    }
}
