package moe.tochi.osbtk.client;

import java.util.List;
import java.util.Map;

/**
 * Return the base-10 logarithm.
 */
public final class MathLog10Options {
    /**
     * The scalar operand.
     */
    public final Double value;

    private MathLog10Options(Builder builder) {
        this.value = builder.value;
    }

    /**
     * Creates options for `MathLog10Options` with positional values.
     */
    public MathLog10Options(Double value) {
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
     * Builder for {@link MathLog10Options}.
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
        public MathLog10Options build() {
            java.util.Objects.requireNonNull(value, "value");
            return new MathLog10Options(this);
        }
    }
}
