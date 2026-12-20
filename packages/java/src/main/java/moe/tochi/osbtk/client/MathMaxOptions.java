package moe.tochi.osbtk.client;

import java.util.List;
import java.util.Map;

/**
 * Return the larger of two scalars.
 */
public final class MathMaxOptions {
    /**
     * The first scalar operand.
     */
    public final Double a;
    /**
     * The second scalar operand.
     */
    public final Double b;

    private MathMaxOptions(Builder builder) {
        this.a = builder.a;
        this.b = builder.b;
    }

    /**
     * Creates options for `MathMaxOptions` with positional values.
     */
    public MathMaxOptions(Double a, Double b) {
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
     * Builder for {@link MathMaxOptions}.
     */
    public static final class Builder {
        private Double a;
        private Double b;

        /**
         * The first scalar operand.
         */
        public Builder a(Double value) {
            this.a = value;
            return this;
        }

        /**
         * The second scalar operand.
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
        public MathMaxOptions build() {
            java.util.Objects.requireNonNull(a, "a");
            java.util.Objects.requireNonNull(b, "b");
            return new MathMaxOptions(this);
        }
    }
}
