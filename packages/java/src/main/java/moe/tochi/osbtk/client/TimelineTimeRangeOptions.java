package moe.tochi.osbtk.client;

import moe.tochi.osbtk.model.TimelineTree;
import java.util.List;
import java.util.Map;

/**
 * Return a timeline's occupied start and end time, or null when empty.
 */
public final class TimelineTimeRangeOptions {
    /**
     * The timeline tree.
     */
    public final TimelineTree timeline;

    private TimelineTimeRangeOptions(Builder builder) {
        this.timeline = builder.timeline;
    }

    /**
     * Creates options for `TimelineTimeRangeOptions` with positional values.
     */
    public TimelineTimeRangeOptions(TimelineTree timeline) {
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
     * Builder for {@link TimelineTimeRangeOptions}.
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
        public TimelineTimeRangeOptions build() {
            java.util.Objects.requireNonNull(timeline, "timeline");
            return new TimelineTimeRangeOptions(this);
        }
    }
}
