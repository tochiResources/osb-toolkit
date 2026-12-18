package moe.tochi.osbtk.client;

import moe.tochi.osbtk.model.TimelineTree;
import java.util.List;
import java.util.Map;

/**
 * Extract a sub-timeline over a time range and rebase it to zero.
 */
public final class TimelineSliceOptions {
    /**
     * The slice end.
     */
    public final Double end;
    /**
     * The slice start.
     */
    public final Double start;
    /**
     * The timeline tree.
     */
    public final TimelineTree timeline;

    private TimelineSliceOptions(Builder builder) {
        this.end = builder.end;
        this.start = builder.start;
        this.timeline = builder.timeline;
    }

    /**
     * Creates options for `TimelineSliceOptions` with positional values.
     */
    public TimelineSliceOptions(TimelineTree timeline, Double start) {
        java.util.Objects.requireNonNull(timeline, "timeline");
        java.util.Objects.requireNonNull(start, "start");
        this.end = null;
        this.start = start;
        this.timeline = timeline;
    }

    /**
     * Creates options for `TimelineSliceOptions` with positional values.
     */
    public TimelineSliceOptions(TimelineTree timeline, Double start, Double end) {
        java.util.Objects.requireNonNull(timeline, "timeline");
        java.util.Objects.requireNonNull(start, "start");
        this.end = end;
        this.start = start;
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
     * Builder for {@link TimelineSliceOptions}.
     */
    public static final class Builder {
        private Double end;
        private Double start;
        private TimelineTree timeline;

        /**
         * The slice end.
         */
        public Builder end(Double value) {
            this.end = value;
            return this;
        }

        /**
         * The slice start.
         */
        public Builder start(Double value) {
            this.start = value;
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
        public TimelineSliceOptions build() {
            java.util.Objects.requireNonNull(start, "start");
            java.util.Objects.requireNonNull(timeline, "timeline");
            return new TimelineSliceOptions(this);
        }
    }
}
