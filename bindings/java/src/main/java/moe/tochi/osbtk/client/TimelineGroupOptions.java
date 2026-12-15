package moe.tochi.osbtk.client;

import moe.tochi.osbtk.model.TimelineTree;
import java.util.List;

/**
 * A `Timeline.group` request.
 */
public final class TimelineGroupOptions {
    /**
     * The `child` value.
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
         * The `child` value.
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
