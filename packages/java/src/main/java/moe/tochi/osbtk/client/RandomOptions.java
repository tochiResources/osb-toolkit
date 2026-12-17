package moe.tochi.osbtk.client;

import java.util.List;
import java.util.Map;

/**
 * A deterministic random request.
 */
public final class RandomOptions {
    /**
     * The exclusive upper bound.
     */
    public final Double max;
    /**
     * The inclusive lower bound.
     */
    public final Double min;

    private RandomOptions(Builder builder) {
        this.max = builder.max;
        this.min = builder.min;
    }

    /**
     * Creates options for `RandomOptions` with positional values.
     */
    public RandomOptions(Double max, Double min) {
        java.util.Objects.requireNonNull(max, "max");
        java.util.Objects.requireNonNull(min, "min");
        this.max = max;
        this.min = min;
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
     * Builder for {@link RandomOptions}.
     */
    public static final class Builder {
        private Double max;
        private Double min;

        /**
         * The exclusive upper bound.
         */
        public Builder max(Double value) {
            this.max = value;
            return this;
        }

        /**
         * The inclusive lower bound.
         */
        public Builder min(Double value) {
            this.min = value;
            return this;
        }

        /**
         * Builds the options.
         *
         * @return the built options
         */
        public RandomOptions build() {
            java.util.Objects.requireNonNull(max, "max");
            java.util.Objects.requireNonNull(min, "min");
            return new RandomOptions(this);
        }
    }
}
