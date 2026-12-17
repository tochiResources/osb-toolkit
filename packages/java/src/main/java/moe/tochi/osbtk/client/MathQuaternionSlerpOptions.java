package moe.tochi.osbtk.client;

import moe.tochi.osbtk.model.Quaternion;
import java.util.List;
import java.util.Map;

/**
 * Spherically interpolate between two quaternions.
 */
public final class MathQuaternionSlerpOptions {
    /**
     * The quaternion at `t = 0`.
     */
    public final Quaternion a;
    /**
     * The quaternion at `t = 1`.
     */
    public final Quaternion b;
    /**
     * The interpolation factor.
     */
    public final Double t;

    private MathQuaternionSlerpOptions(Builder builder) {
        this.a = builder.a;
        this.b = builder.b;
        this.t = builder.t;
    }

    /**
     * Creates options for `MathQuaternionSlerpOptions` with positional values.
     */
    public MathQuaternionSlerpOptions(Quaternion a, Quaternion b, Double t) {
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
     * Builder for {@link MathQuaternionSlerpOptions}.
     */
    public static final class Builder {
        private Quaternion a;
        private Quaternion b;
        private Double t;

        /**
         * The quaternion at `t = 0`.
         */
        public Builder a(Quaternion value) {
            this.a = value;
            return this;
        }

        /**
         * The quaternion at `t = 1`.
         */
        public Builder b(Quaternion value) {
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
        public MathQuaternionSlerpOptions build() {
            java.util.Objects.requireNonNull(a, "a");
            java.util.Objects.requireNonNull(b, "b");
            java.util.Objects.requireNonNull(t, "t");
            return new MathQuaternionSlerpOptions(this);
        }
    }
}
