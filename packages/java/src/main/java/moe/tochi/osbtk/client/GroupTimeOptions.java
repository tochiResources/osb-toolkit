package moe.tochi.osbtk.client;

import java.util.List;
import java.util.Map;

/**
 * Sample a group's transform at a time.
 */
public final class GroupTimeOptions {
    /**
     * The sample time in milliseconds.
     */
    public final Double time;

    private GroupTimeOptions(Builder builder) {
        this.time = builder.time;
    }

    /**
     * Creates options for `GroupTimeOptions` with positional values.
     */
    public GroupTimeOptions(Double time) {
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
     * Builder for {@link GroupTimeOptions}.
     */
    public static final class Builder {
        private Double time;

        /**
         * The sample time in milliseconds.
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
        public GroupTimeOptions build() {
            java.util.Objects.requireNonNull(time, "time");
            return new GroupTimeOptions(this);
        }
    }
}
