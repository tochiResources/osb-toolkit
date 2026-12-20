package moe.tochi.osbtk.client;

import java.util.List;
import java.util.Map;

/**
 * Round to the nearest integer.
 */
public final class MathRoundOptions {
    /**
     * The scalar operand.
     */
    public final Double value;

    private MathRoundOptions(Builder builder) {
        this.value = builder.value;
    }

    /**
     * Creates options for `MathRoundOptions` with positional values.
     */
    public MathRoundOptions(Double value) {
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
     * Builder for {@link MathRoundOptions}.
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
        public MathRoundOptions build() {
            java.util.Objects.requireNonNull(value, "value");
            return new MathRoundOptions(this);
        }
    }
}
