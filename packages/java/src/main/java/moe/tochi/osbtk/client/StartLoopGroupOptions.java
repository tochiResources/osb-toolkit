package moe.tochi.osbtk.client;

import java.util.List;
import java.util.Map;

/**
 * Start a loop group.
 */
public final class StartLoopGroupOptions {
    /**
     * The number of iterations.
     */
    public final Double count;
    /**
     * The loop start time in milliseconds.
     */
    public final Double startTime;

    private StartLoopGroupOptions(Builder builder) {
        this.count = builder.count;
        this.startTime = builder.startTime;
    }

    /**
     * Creates options for `StartLoopGroupOptions` with positional values.
     */
    public StartLoopGroupOptions(Double startTime, Double count) {
        java.util.Objects.requireNonNull(startTime, "startTime");
        java.util.Objects.requireNonNull(count, "count");
        this.count = count;
        this.startTime = startTime;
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
     * Builder for {@link StartLoopGroupOptions}.
     */
    public static final class Builder {
        private Double count;
        private Double startTime;

        /**
         * The number of iterations.
         */
        public Builder count(Double value) {
            this.count = value;
            return this;
        }

        /**
         * The loop start time in milliseconds.
         */
        public Builder startTime(Double value) {
            this.startTime = value;
            return this;
        }

        /**
         * Builds the options.
         *
         * @return the built options
         */
        public StartLoopGroupOptions build() {
            java.util.Objects.requireNonNull(count, "count");
            java.util.Objects.requireNonNull(startTime, "startTime");
            return new StartLoopGroupOptions(this);
        }
    }
}
