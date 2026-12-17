package moe.tochi.osbtk.client;

import java.util.List;
import java.util.Map;

/**
 * An integer random request (`min..max` with an exclusive upper bound).
 */
public final class RandomIntOptions {
    /**
     * The exclusive upper bound.
     */
    public final Long max;
    /**
     * The inclusive lower bound.
     */
    public final Long min;

    private RandomIntOptions(Builder builder) {
        this.max = builder.max;
        this.min = builder.min;
    }

    /**
     * Creates options for `RandomIntOptions` with positional values.
     */
    public RandomIntOptions(Long max, Long min) {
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
     * Builder for {@link RandomIntOptions}.
     */
    public static final class Builder {
        private Long max;
        private Long min;

        /**
         * The exclusive upper bound.
         */
        public Builder max(Long value) {
            this.max = value;
            return this;
        }

        /**
         * The inclusive lower bound.
         */
        public Builder min(Long value) {
            this.min = value;
            return this;
        }

        /**
         * Builds the options.
         *
         * @return the built options
         */
        public RandomIntOptions build() {
            java.util.Objects.requireNonNull(max, "max");
            java.util.Objects.requireNonNull(min, "min");
            return new RandomIntOptions(this);
        }
    }
}
