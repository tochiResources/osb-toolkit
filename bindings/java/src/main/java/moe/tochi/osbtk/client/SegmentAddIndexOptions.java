package moe.tochi.osbtk.client;

import java.util.List;

/**
 * Record a depth index on a segment.
 */
public final class SegmentAddIndexOptions {
    /**
     * The index to record.
     */
    public final Double index;

    private SegmentAddIndexOptions(Builder builder) {
        this.index = builder.index;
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
     * Builder for {@link SegmentAddIndexOptions}.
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
        public SegmentAddIndexOptions build() {
            java.util.Objects.requireNonNull(index, "index");
            return new SegmentAddIndexOptions(this);
        }
    }
}
