package moe.tochi.osbtk.client;

import java.util.List;
import java.util.Map;

/**
 * Scale a difficulty setting between min, mid and max across difficulty 0..10.
 */
public final class DifficultyRangeOptions {
    /**
     * The difficulty setting value in `0..=10`.
     */
    public final Double difficulty;
    /**
     * The output value at difficulty `10`.
     */
    public final Double max;
    /**
     * The output value at difficulty `5`.
     */
    public final Double mid;
    /**
     * The output value at difficulty `0`.
     */
    public final Double min;

    private DifficultyRangeOptions(Builder builder) {
        this.difficulty = builder.difficulty;
        this.max = builder.max;
        this.mid = builder.mid;
        this.min = builder.min;
    }

    /**
     * Creates options for `DifficultyRangeOptions` with positional values.
     */
    public DifficultyRangeOptions(Double difficulty, Double max, Double mid, Double min) {
        java.util.Objects.requireNonNull(difficulty, "difficulty");
        java.util.Objects.requireNonNull(max, "max");
        java.util.Objects.requireNonNull(mid, "mid");
        java.util.Objects.requireNonNull(min, "min");
        this.difficulty = difficulty;
        this.max = max;
        this.mid = mid;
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
     * Builder for {@link DifficultyRangeOptions}.
     */
    public static final class Builder {
        private Double difficulty;
        private Double max;
        private Double mid;
        private Double min;

        /**
         * The difficulty setting value in `0..=10`.
         */
        public Builder difficulty(Double value) {
            this.difficulty = value;
            return this;
        }

        /**
         * The output value at difficulty `10`.
         */
        public Builder max(Double value) {
            this.max = value;
            return this;
        }

        /**
         * The output value at difficulty `5`.
         */
        public Builder mid(Double value) {
            this.mid = value;
            return this;
        }

        /**
         * The output value at difficulty `0`.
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
        public DifficultyRangeOptions build() {
            java.util.Objects.requireNonNull(difficulty, "difficulty");
            java.util.Objects.requireNonNull(max, "max");
            java.util.Objects.requireNonNull(mid, "mid");
            java.util.Objects.requireNonNull(min, "min");
            return new DifficultyRangeOptions(this);
        }
    }
}
