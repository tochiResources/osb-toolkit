package moe.tochi.osbtk.client;

import java.util.List;
import java.util.Map;

/**
 * Clamp a value to the interval `0.0..=1.0`.
 */
public final class MathClamp01Options {
    /**
     * The value to clamp.
     */
    public final Double value;

    private MathClamp01Options(Builder builder) {
        this.value = builder.value;
    }

    /**
     * Creates options for `MathClamp01Options` with positional values.
     */
    public MathClamp01Options(Double value) {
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
     * Builder for {@link MathClamp01Options}.
     */
    public static final class Builder {
        private Double value;

        /**
         * The value to clamp.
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
        public MathClamp01Options build() {
            java.util.Objects.requireNonNull(value, "value");
            return new MathClamp01Options(this);
        }
    }
}
