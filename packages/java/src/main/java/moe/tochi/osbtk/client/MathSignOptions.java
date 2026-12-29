package moe.tochi.osbtk.client;

import java.util.List;
import java.util.Map;

/**
 * Return the sign of a value (`-1`, `0` or `1`).
 */
public final class MathSignOptions {
    /**
     * The scalar operand.
     */
    public final Double value;

    private MathSignOptions(Builder builder) {
        this.value = builder.value;
    }

    /**
     * Creates options for `MathSignOptions` with positional values.
     */
    public MathSignOptions(Double value) {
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
     * Builder for {@link MathSignOptions}.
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
        public MathSignOptions build() {
            java.util.Objects.requireNonNull(value, "value");
            return new MathSignOptions(this);
        }
    }
}
