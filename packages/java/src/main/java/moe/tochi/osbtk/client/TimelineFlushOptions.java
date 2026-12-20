package moe.tochi.osbtk.client;

import moe.tochi.osbtk.model.TimelineTree;
import java.util.List;
import java.util.Map;

/**
 * Flatten a timeline tree and resolve every clip to absolute time.
 */
public final class TimelineFlushOptions {
    /**
     * The timeline tree.
     */
    public final TimelineTree timeline;

    private TimelineFlushOptions(Builder builder) {
        this.timeline = builder.timeline;
    }

    /**
     * Creates options for `TimelineFlushOptions` with positional values.
     */
    public TimelineFlushOptions(TimelineTree timeline) {
        java.util.Objects.requireNonNull(timeline, "timeline");
        this.timeline = timeline;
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
     * Builder for {@link TimelineFlushOptions}.
     */
    public static final class Builder {
        private TimelineTree timeline;

        /**
         * The timeline tree.
         */
        public Builder timeline(TimelineTree value) {
            this.timeline = value;
            return this;
        }

        /**
         * Builds the options.
         *
         * @return the built options
         */
        public TimelineFlushOptions build() {
            java.util.Objects.requireNonNull(timeline, "timeline");
            return new TimelineFlushOptions(this);
        }
    }
}
