package moe.tochi.osbtk.client;

import java.util.List;
import java.util.Map;

/**
 * Return the square root.
 */
public final class MathSqrtOptions {
    /**
     * The scalar operand.
     */
    public final Double value;

    private MathSqrtOptions(Builder builder) {
        this.value = builder.value;
    }

    /**
     * Creates options for `MathSqrtOptions` with positional values.
     */
    public MathSqrtOptions(Double value) {
        java.util.Objects.requireNonNull(value, "value");
        this.value = value;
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
     * Builder for {@link MathSqrtOptions}.
     */
    public static final class Builder {
        private Double value;

        /**
         * The scalar operand.
         */
        public Builder value(Double value) {
            this.value = value;
            return this;
        }

        /**
         * Builds the options.
         *
         * @return the built options
         */
        public MathSqrtOptions build() {
            java.util.Objects.requireNonNull(value, "value");
            return new MathSqrtOptions(this);
        }
    }
}
