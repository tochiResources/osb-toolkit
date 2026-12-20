package moe.tochi.osbtk.client;

import moe.tochi.osbtk.model.TimelineTree;
import java.util.List;
import java.util.Map;

/**
 * Add a child timeline group and return the updated timeline.
 */
public final class TimelineGroupOptions {
    /**
     * The child timeline to group.
     */
    public final TimelineTree child;
    /**
     * The timeline tree.
     */
    public final TimelineTree timeline;

    private TimelineGroupOptions(Builder builder) {
        this.child = builder.child;
        this.timeline = builder.timeline;
    }

    /**
     * Creates options for `TimelineGroupOptions` with positional values.
     */
    public TimelineGroupOptions(TimelineTree timeline) {
        java.util.Objects.requireNonNull(timeline, "timeline");
        this.child = null;
        this.timeline = timeline;
    }

    /**
     * Creates options for `TimelineGroupOptions` with positional values.
     */
    public TimelineGroupOptions(TimelineTree timeline, TimelineTree child) {
        java.util.Objects.requireNonNull(timeline, "timeline");
        this.child = child;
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
     * Builder for {@link TimelineGroupOptions}.
     */
    public static final class Builder {
        private TimelineTree child;
        private TimelineTree timeline;

        /**
         * The child timeline to group.
         */
        public Builder child(TimelineTree value) {
            this.child = value;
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
        public TimelineGroupOptions build() {
            java.util.Objects.requireNonNull(timeline, "timeline");
            return new TimelineGroupOptions(this);
        }
    }
}
