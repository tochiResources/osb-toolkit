package moe.tochi.osbtk.client;

import java.util.List;
import java.util.Map;

/**
 * Return the Euclidean distance from the origin to the point `(a, b)`.
 */
public final class MathHypotOptions {
    /**
     * The first leg.
     */
    public final Double a;
    /**
     * The second leg.
     */
    public final Double b;

    private MathHypotOptions(Builder builder) {
        this.a = builder.a;
        this.b = builder.b;
    }

    /**
     * Creates options for `MathHypotOptions` with positional values.
     */
    public MathHypotOptions(Double a, Double b) {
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
     * Builder for {@link MathHypotOptions}.
     */
    public static final class Builder {
        private Double a;
        private Double b;

        /**
         * The first leg.
         */
        public Builder a(Double value) {
            this.a = value;
            return this;
        }

        /**
         * The second leg.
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
        public MathHypotOptions build() {
            java.util.Objects.requireNonNull(a, "a");
            java.util.Objects.requireNonNull(b, "b");
            return new MathHypotOptions(this);
        }
    }
}
