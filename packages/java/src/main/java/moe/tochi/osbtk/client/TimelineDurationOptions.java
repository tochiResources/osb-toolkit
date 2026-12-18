package moe.tochi.osbtk.client;

import moe.tochi.osbtk.model.TimelineTree;
import java.util.List;
import java.util.Map;

/**
 * Return a timeline tree's latest clip end time.
 */
public final class TimelineDurationOptions {
    /**
     * The timeline tree.
     */
    public final TimelineTree timeline;

    private TimelineDurationOptions(Builder builder) {
        this.timeline = builder.timeline;
    }

    /**
     * Creates options for `TimelineDurationOptions` with positional values.
     */
    public TimelineDurationOptions(TimelineTree timeline) {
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
     * Builder for {@link TimelineDurationOptions}.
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
        public TimelineDurationOptions build() {
            java.util.Objects.requireNonNull(timeline, "timeline");
            return new TimelineDurationOptions(this);
        }
    }
}
