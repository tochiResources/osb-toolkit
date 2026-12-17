package moe.tochi.osbtk.client;

import java.util.List;
import java.util.Map;

/**
 * Return the tangent of an angle in radians.
 */
public final class MathTanOptions {
    /**
     * The scalar operand.
     */
    public final Double value;

    private MathTanOptions(Builder builder) {
        this.value = builder.value;
    }

    /**
     * Creates options for `MathTanOptions` with positional values.
     */
    public MathTanOptions(Double value) {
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
     * Builder for {@link MathTanOptions}.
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
        public MathTanOptions build() {
            java.util.Objects.requireNonNull(value, "value");
            return new MathTanOptions(this);
        }
    }
}
