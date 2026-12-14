package moe.tochi.osbtk.client;

import java.util.List;

/**
 * Set the deterministic RNG seed.
 */
public final class RandomSeedOptions {
    /**
     * The new RNG seed.
     */
    public final Integer seed;

    private RandomSeedOptions(Builder builder) {
        this.seed = builder.seed;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static final class Builder {
        private Integer seed;

        public Builder seed(Integer value) {
            this.seed = value;
            return this;
        }

        public RandomSeedOptions build() {
            java.util.Objects.requireNonNull(seed, "seed");
            return new RandomSeedOptions(this);
        }
    }
}
