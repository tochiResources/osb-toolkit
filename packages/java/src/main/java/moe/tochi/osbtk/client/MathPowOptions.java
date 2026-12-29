package moe.tochi.osbtk.client;

import java.util.List;
import java.util.Map;

/**
 * Raise `a` to the power `b`.
 */
public final class MathPowOptions {
    /**
     * The base.
     */
    public final Double a;
    /**
     * The exponent.
     */
    public final Double b;

    private MathPowOptions(Builder builder) {
        this.a = builder.a;
        this.b = builder.b;
    }

    /**
     * Creates options for `MathPowOptions` with positional values.
     */
    public MathPowOptions(Double a, Double b) {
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
     * Builder for {@link MathPowOptions}.
     */
    public static final class Builder {
        private Double a;
        private Double b;

        /**
         * The base.
         */
        public Builder a(Double value) {
            this.a = value;
            return this;
        }

        /**
         * The exponent.
         */
        public Builder b(Double value) {
            this.b = value;
            return this;
        }

        /**
         * Builds the options.
         *
         * @return the built options
         */
        public MathPowOptions build() {
            java.util.Objects.requireNonNull(a, "a");
            java.util.Objects.requireNonNull(b, "b");
            return new MathPowOptions(this);
        }
    }
}
