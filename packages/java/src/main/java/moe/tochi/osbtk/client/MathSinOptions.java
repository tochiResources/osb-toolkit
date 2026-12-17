package moe.tochi.osbtk.client;

import java.util.List;
import java.util.Map;

/**
 * Return the sine of an angle in radians.
 */
public final class MathSinOptions {
    /**
     * The scalar operand.
     */
    public final Double value;

    private MathSinOptions(Builder builder) {
        this.value = builder.value;
    }

    /**
     * Creates options for `MathSinOptions` with positional values.
     */
    public MathSinOptions(Double value) {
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
     * Builder for {@link MathSinOptions}.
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
        public MathSinOptions build() {
            java.util.Objects.requireNonNull(value, "value");
            return new MathSinOptions(this);
        }
    }
}
