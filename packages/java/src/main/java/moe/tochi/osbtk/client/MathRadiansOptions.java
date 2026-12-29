package moe.tochi.osbtk.client;

import java.util.List;
import java.util.Map;

/**
 * Convert degrees to radians.
 */
public final class MathRadiansOptions {
    /**
     * The angle in degrees.
     */
    public final Double degrees;

    private MathRadiansOptions(Builder builder) {
        this.degrees = builder.degrees;
    }

    /**
     * Creates options for `MathRadiansOptions` with positional values.
     */
    public MathRadiansOptions(Double degrees) {
        java.util.Objects.requireNonNull(degrees, "degrees");
        this.degrees = degrees;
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
     * Builder for {@link MathRadiansOptions}.
     */
    public static final class Builder {
        private Double degrees;

        /**
         * The angle in degrees.
         */
        public Builder degrees(Double value) {
            this.degrees = value;
            return this;
        }

        /**
         * Builds the options.
         *
         * @return the built options
         */
        public MathRadiansOptions build() {
            java.util.Objects.requireNonNull(degrees, "degrees");
            return new MathRadiansOptions(this);
        }
    }
}
