package moe.tochi.osbtk.client;

import moe.tochi.osbtk.model.TimelineTree;
import java.util.List;
import java.util.Map;

/**
 * Return every clip in a timeline tree in shared time coordinates.
 */
public final class TimelineAllClipsOptions {
    /**
     * The timeline tree.
     */
    public final TimelineTree timeline;

    private TimelineAllClipsOptions(Builder builder) {
        this.timeline = builder.timeline;
    }

    /**
     * Creates options for `TimelineAllClipsOptions` with positional values.
     */
    public TimelineAllClipsOptions(TimelineTree timeline) {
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
     * Builder for {@link TimelineAllClipsOptions}.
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
        public TimelineAllClipsOptions build() {
            java.util.Objects.requireNonNull(timeline, "timeline");
            return new TimelineAllClipsOptions(this);
        }
    }
}
