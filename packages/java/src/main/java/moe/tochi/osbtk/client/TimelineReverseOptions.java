package moe.tochi.osbtk.client;

import moe.tochi.osbtk.model.TimelineTree;
import java.util.List;
import java.util.Map;

/**
 * Reverse a timeline in time about a start and end time.
 */
public final class TimelineReverseOptions {
    /**
     * The range end.
     */
    public final Double end;
    /**
     * The range start.
     */
    public final Double start;
    /**
     * The timeline tree.
     */
    public final TimelineTree timeline;

    private TimelineReverseOptions(Builder builder) {
        this.end = builder.end;
        this.start = builder.start;
        this.timeline = builder.timeline;
    }

    /**
     * Creates options for `TimelineReverseOptions` with positional values.
     */
    public TimelineReverseOptions(TimelineTree timeline) {
        java.util.Objects.requireNonNull(timeline, "timeline");
        this.end = null;
        this.start = null;
        this.timeline = timeline;
    }

    /**
     * Creates options for `TimelineReverseOptions` with positional values.
     */
    public TimelineReverseOptions(TimelineTree timeline, Double end) {
        java.util.Objects.requireNonNull(timeline, "timeline");
        this.end = end;
        this.start = null;
        this.timeline = timeline;
    }

    /**
     * Creates options for `TimelineReverseOptions` with positional values.
     */
    public TimelineReverseOptions(TimelineTree timeline, Double end, Double start) {
        java.util.Objects.requireNonNull(timeline, "timeline");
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
     * Builder for {@link TimelineReverseOptions}.
     */
    public static final class Builder {
        private Double end;
        private Double start;
        private TimelineTree timeline;

        /**
         * The range end.
         */
        public Builder end(Double value) {
            this.end = value;
            return this;
        }

        /**
         * The range start.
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
        public TimelineReverseOptions build() {
            java.util.Objects.requireNonNull(timeline, "timeline");
            return new TimelineReverseOptions(this);
        }
    }
}
