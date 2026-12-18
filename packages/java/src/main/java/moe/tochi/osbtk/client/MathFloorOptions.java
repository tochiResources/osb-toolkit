package moe.tochi.osbtk.client;

import java.util.List;
import java.util.Map;

/**
 * Round down to the nearest integer.
 */
public final class MathFloorOptions {
    /**
     * The scalar operand.
     */
    public final Double value;

    private MathFloorOptions(Builder builder) {
        this.value = builder.value;
    }

    /**
     * Creates options for `MathFloorOptions` with positional values.
     */
    public MathFloorOptions(Double value) {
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
     * Builder for {@link MathFloorOptions}.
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
        public MathFloorOptions build() {
            java.util.Objects.requireNonNull(value, "value");
            return new MathFloorOptions(this);
        }
    }
}
