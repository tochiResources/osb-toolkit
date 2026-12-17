package moe.tochi.osbtk.client;

import moe.tochi.osbtk.model.TimelineTree;
import java.util.List;
import java.util.Map;

/**
 * Overlay another timeline's clips and children onto a timeline.
 */
public final class TimelineMergeOptions {
    /**
     * The other timeline.
     */
    public final TimelineTree other;
    /**
     * The timeline tree.
     */
    public final TimelineTree timeline;

    private TimelineMergeOptions(Builder builder) {
        this.other = builder.other;
        this.timeline = builder.timeline;
    }

    /**
     * Creates options for `TimelineMergeOptions` with positional values.
     */
    public TimelineMergeOptions(TimelineTree other, TimelineTree timeline) {
        java.util.Objects.requireNonNull(other, "other");
        java.util.Objects.requireNonNull(timeline, "timeline");
        this.other = other;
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
     * Builder for {@link TimelineMergeOptions}.
     */
    public static final class Builder {
        private TimelineTree other;
        private TimelineTree timeline;

        /**
         * The other timeline.
         */
        public Builder other(TimelineTree value) {
            this.other = value;
            return this;
        }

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
        public TimelineMergeOptions build() {
            java.util.Objects.requireNonNull(other, "other");
            java.util.Objects.requireNonNull(timeline, "timeline");
            return new TimelineMergeOptions(this);
        }
    }
}
