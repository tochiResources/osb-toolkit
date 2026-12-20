package moe.tochi.osbtk.client;

import java.util.List;
import java.util.Map;

/**
 * Record a depth index on a group.
 */
public final class GroupAddIndexOptions {
    /**
     * The index to record.
     */
    public final Double index;

    private GroupAddIndexOptions(Builder builder) {
        this.index = builder.index;
    }

    /**
     * Creates options for `GroupAddIndexOptions` with positional values.
     */
    public GroupAddIndexOptions(Double index) {
        java.util.Objects.requireNonNull(index, "index");
        this.index = index;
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
     * Builder for {@link GroupAddIndexOptions}.
     */
    public static final class Builder {
        private Double index;

        /**
         * The index to record.
         */
        public Builder index(Double value) {
            this.index = value;
            return this;
        }

        /**
         * Builds the options.
         *
         * @return the built options
         */
        public GroupAddIndexOptions build() {
            java.util.Objects.requireNonNull(index, "index");
            return new GroupAddIndexOptions(this);
        }
    }
}
