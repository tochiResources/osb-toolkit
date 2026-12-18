package moe.tochi.osbtk.client;

import java.util.List;
import java.util.Map;

/**
 * Round a value to the requested number of decimal digits.
 */
public final class MathRoundToOptions {
    /**
     * The number of decimal places.
     */
    public final Integer digits;
    /**
     * The value to round.
     */
    public final Double value;

    private MathRoundToOptions(Builder builder) {
        this.digits = builder.digits;
        this.value = builder.value;
    }

    /**
     * Creates options for `MathRoundToOptions` with positional values.
     */
    public MathRoundToOptions(Double value, Integer digits) {
        java.util.Objects.requireNonNull(value, "value");
        java.util.Objects.requireNonNull(digits, "digits");
        this.digits = digits;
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
     * Builder for {@link MathRoundToOptions}.
     */
    public static final class Builder {
        private Integer digits;
        private Double value;

        /**
         * The number of decimal places.
         */
        public Builder digits(Integer value) {
            this.digits = value;
            return this;
        }

        /**
         * The value to round.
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
        public MathRoundToOptions build() {
            java.util.Objects.requireNonNull(digits, "digits");
            java.util.Objects.requireNonNull(value, "value");
            return new MathRoundToOptions(this);
        }
    }
}
