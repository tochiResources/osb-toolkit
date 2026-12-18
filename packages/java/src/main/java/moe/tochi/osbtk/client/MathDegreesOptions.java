package moe.tochi.osbtk.client;

import java.util.List;
import java.util.Map;

/**
 * Convert radians to degrees.
 */
public final class MathDegreesOptions {
    /**
     * The angle in radians.
     */
    public final Double radians;

    private MathDegreesOptions(Builder builder) {
        this.radians = builder.radians;
    }

    /**
     * Creates options for `MathDegreesOptions` with positional values.
     */
    public MathDegreesOptions(Double radians) {
        java.util.Objects.requireNonNull(radians, "radians");
        this.radians = radians;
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
     * Builder for {@link MathDegreesOptions}.
     */
    public static final class Builder {
        private Double radians;

        /**
         * The angle in radians.
         */
        public Builder radians(Double value) {
            this.radians = value;
            return this;
        }

        /**
         * Builds the options.
         *
         * @return the built options
         */
        public MathDegreesOptions build() {
            java.util.Objects.requireNonNull(radians, "radians");
            return new MathDegreesOptions(this);
        }
    }
}
