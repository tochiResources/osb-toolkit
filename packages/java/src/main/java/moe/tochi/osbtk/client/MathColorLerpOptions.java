package moe.tochi.osbtk.client;

import moe.tochi.osbtk.model.Color4;
import java.util.List;
import java.util.Map;

/**
 * Linearly interpolate between two colors.
 */
public final class MathColorLerpOptions {
    /**
     * The color at `t = 0`.
     */
    public final Color4 a;
    /**
     * The color at `t = 1`.
     */
    public final Color4 b;
    /**
     * The interpolation factor.
     */
    public final Double t;

    private MathColorLerpOptions(Builder builder) {
        this.a = builder.a;
        this.b = builder.b;
        this.t = builder.t;
    }

    /**
     * Creates options for `MathColorLerpOptions` with positional values.
     */
    public MathColorLerpOptions(Color4 a, Color4 b, Double t) {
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
     * Builder for {@link MathColorLerpOptions}.
     */
    public static final class Builder {
        private Color4 a;
        private Color4 b;
        private Double t;

        /**
         * The color at `t = 0`.
         */
        public Builder a(Color4 value) {
            this.a = value;
            return this;
        }

        /**
         * The color at `t = 1`.
         */
        public Builder b(Color4 value) {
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
        public MathColorLerpOptions build() {
            java.util.Objects.requireNonNull(a, "a");
            java.util.Objects.requireNonNull(b, "b");
            java.util.Objects.requireNonNull(t, "t");
            return new MathColorLerpOptions(this);
        }
    }
}
