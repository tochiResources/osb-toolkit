package moe.tochi.osbtk.client;

import java.util.List;
import java.util.Map;

/**
 * A time query.
 */
public final class TimeOptions {
    /**
     * The time in milliseconds.
     */
    public final Double time;

    private TimeOptions(Builder builder) {
        this.time = builder.time;
    }

    /**
     * Creates options for `TimeOptions` with positional values.
     */
    public TimeOptions(Double time) {
        java.util.Objects.requireNonNull(time, "time");
        this.time = time;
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
     * Builder for {@link TimeOptions}.
     */
    public static final class Builder {
        private Double time;

        /**
         * The time in milliseconds.
         */
        public Builder time(Double value) {
            this.time = value;
            return this;
        }

        /**
         * Builds the options.
         *
         * @return the built options
         */
        public TimeOptions build() {
            java.util.Objects.requireNonNull(time, "time");
            return new TimeOptions(this);
        }
    }
}
