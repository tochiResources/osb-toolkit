package moe.tochi.osbtk.client;

import java.util.List;

/**
 * An integer random request (`min..max` with an exclusive upper bound).
 */
public final class RandomIntOptions {
    /**
     * The exclusive upper bound.
     */
    public final Integer max;
    /**
     * The inclusive lower bound.
     */
    public final Integer min;

    private RandomIntOptions(Builder builder) {
        this.max = builder.max;
        this.min = builder.min;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static final class Builder {
        private Integer max;
        private Integer min;

        public Builder max(Integer value) {
            this.max = value;
            return this;
        }

        public Builder min(Integer value) {
            this.min = value;
            return this;
        }

        public RandomIntOptions build() {
            java.util.Objects.requireNonNull(max, "max");
            java.util.Objects.requireNonNull(min, "min");
            return new RandomIntOptions(this);
        }
    }
}
