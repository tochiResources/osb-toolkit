package moe.tochi.osbtk.client;

import moe.tochi.osbtk.model.TimelineTree;
import java.util.List;
import java.util.Map;

/**
 * Return the total number of clips across a timeline tree.
 */
public final class TimelineClipCountOptions {
    /**
     * The timeline tree.
     */
    public final TimelineTree timeline;

    private TimelineClipCountOptions(Builder builder) {
        this.timeline = builder.timeline;
    }

    /**
     * Creates options for `TimelineClipCountOptions` with positional values.
     */
    public TimelineClipCountOptions(TimelineTree timeline) {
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
     * Builder for {@link TimelineClipCountOptions}.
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
        public TimelineClipCountOptions build() {
            java.util.Objects.requireNonNull(timeline, "timeline");
            return new TimelineClipCountOptions(this);
        }
    }
}
