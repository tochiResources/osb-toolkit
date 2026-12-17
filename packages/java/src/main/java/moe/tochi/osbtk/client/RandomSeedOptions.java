package moe.tochi.osbtk.client;

import java.util.List;
import java.util.Map;

/**
 * Set the deterministic RNG seed.
 */
public final class RandomSeedOptions {
    /**
     * The new RNG seed.
     */
    public final Long seed;

    private RandomSeedOptions(Builder builder) {
        this.seed = builder.seed;
    }

    /**
     * Creates options for `RandomSeedOptions` with positional values.
     */
    public RandomSeedOptions(Long seed) {
        java.util.Objects.requireNonNull(seed, "seed");
        this.seed = seed;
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
     * Builder for {@link RandomSeedOptions}.
     */
    public static final class Builder {
        private Long seed;

        /**
         * The new RNG seed.
         */
        public Builder seed(Long value) {
            this.seed = value;
            return this;
        }

        /**
         * Builds the options.
         *
         * @return the built options
         */
        public RandomSeedOptions build() {
            java.util.Objects.requireNonNull(seed, "seed");
            return new RandomSeedOptions(this);
        }
    }
}
