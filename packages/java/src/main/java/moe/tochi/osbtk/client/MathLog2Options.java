package moe.tochi.osbtk.client;

import java.util.List;
import java.util.Map;

/**
 * Return the base-2 logarithm.
 */
public final class MathLog2Options {
    /**
     * The scalar operand.
     */
    public final Double value;

    private MathLog2Options(Builder builder) {
        this.value = builder.value;
    }

    /**
     * Creates options for `MathLog2Options` with positional values.
     */
    public MathLog2Options(Double value) {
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
     * Builder for {@link MathLog2Options}.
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
        public MathLog2Options build() {
            java.util.Objects.requireNonNull(value, "value");
            return new MathLog2Options(this);
        }
    }
}
