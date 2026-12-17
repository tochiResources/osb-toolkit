package moe.tochi.osbtk.client;

import java.util.List;
import java.util.Map;

/**
 * Return the four-quadrant arctangent of `y / x`.
 */
public final class MathAtan2Options {
    /**
     * The denominator (X coordinate).
     */
    public final Double x;
    /**
     * The numerator (Y coordinate).
     */
    public final Double y;

    private MathAtan2Options(Builder builder) {
        this.x = builder.x;
        this.y = builder.y;
    }

    /**
     * Creates options for `MathAtan2Options` with positional values.
     */
    public MathAtan2Options(Double y, Double x) {
        java.util.Objects.requireNonNull(y, "y");
        java.util.Objects.requireNonNull(x, "x");
        this.x = x;
        this.y = y;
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
     * Builder for {@link MathAtan2Options}.
     */
    public static final class Builder {
        private Double x;
        private Double y;

        /**
         * The denominator (X coordinate).
         */
        public Builder x(Double value) {
            this.x = value;
            return this;
        }

        /**
         * The numerator (Y coordinate).
         */
        public Builder y(Double value) {
            this.y = value;
            return this;
        }

        /**
         * Builds the options.
         *
         * @return the built options
         */
        public MathAtan2Options build() {
            java.util.Objects.requireNonNull(x, "x");
            java.util.Objects.requireNonNull(y, "y");
            return new MathAtan2Options(this);
        }
    }
}
