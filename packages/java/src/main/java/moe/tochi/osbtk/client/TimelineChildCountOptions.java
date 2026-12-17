package moe.tochi.osbtk.client;

import moe.tochi.osbtk.model.TimelineTree;
import java.util.List;
import java.util.Map;

/**
 * Return the number of direct child timelines.
 */
public final class TimelineChildCountOptions {
    /**
     * The timeline tree.
     */
    public final TimelineTree timeline;

    private TimelineChildCountOptions(Builder builder) {
        this.timeline = builder.timeline;
    }

    /**
     * Creates options for `TimelineChildCountOptions` with positional values.
     */
    public TimelineChildCountOptions(TimelineTree timeline) {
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
     * Builder for {@link TimelineChildCountOptions}.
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
        public TimelineChildCountOptions build() {
            java.util.Objects.requireNonNull(timeline, "timeline");
            return new TimelineChildCountOptions(this);
        }
    }
}
