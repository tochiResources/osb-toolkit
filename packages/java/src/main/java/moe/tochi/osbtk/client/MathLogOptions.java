package moe.tochi.osbtk.client;

import java.util.List;
import java.util.Map;

/**
 * Return the natural logarithm.
 */
public final class MathLogOptions {
    /**
     * The scalar operand.
     */
    public final Double value;

    private MathLogOptions(Builder builder) {
        this.value = builder.value;
    }

    /**
     * Creates options for `MathLogOptions` with positional values.
     */
    public MathLogOptions(Double value) {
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
     * Builder for {@link MathLogOptions}.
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
        public MathLogOptions build() {
            java.util.Objects.requireNonNull(value, "value");
            return new MathLogOptions(this);
        }
    }
}
