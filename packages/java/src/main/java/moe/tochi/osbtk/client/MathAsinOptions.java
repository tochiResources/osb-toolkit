package moe.tochi.osbtk.client;

import java.util.List;
import java.util.Map;

/**
 * Return the arcsine in radians.
 */
public final class MathAsinOptions {
    /**
     * The scalar operand.
     */
    public final Double value;

    private MathAsinOptions(Builder builder) {
        this.value = builder.value;
    }

    /**
     * Creates options for `MathAsinOptions` with positional values.
     */
    public MathAsinOptions(Double value) {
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
     * Builder for {@link MathAsinOptions}.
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
        public MathAsinOptions build() {
            java.util.Objects.requireNonNull(value, "value");
            return new MathAsinOptions(this);
        }
    }
}
