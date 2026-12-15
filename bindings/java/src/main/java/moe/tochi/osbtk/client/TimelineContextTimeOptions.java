package moe.tochi.osbtk.client;

import moe.tochi.osbtk.model.TimelineContext;
import java.util.List;

/**
 * A timeline context info query at a time.
 */
public final class TimelineContextTimeOptions {
    /**
     * The time in milliseconds used for the BPM sample (default `0`).
     */
    public final Double time;
    /**
     * The timeline to inspect.
     */
    public final TimelineContext timeline;

    private TimelineContextTimeOptions(Builder builder) {
        this.time = builder.time;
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
     * Builder for {@link TimelineContextTimeOptions}.
     */
    public static final class Builder {
        private Double time;
        private TimelineContext timeline;

        /**
         * The time in milliseconds used for the BPM sample (default `0`).
         */
        public Builder time(Double value) {
            this.time = value;
            return this;
        }

        /**
         * The timeline to inspect.
         */
        public Builder timeline(TimelineContext value) {
            this.timeline = value;
            return this;
        }

        /**
         * Builds the options.
         *
         * @return the built options
         */
        public TimelineContextTimeOptions build() {
            java.util.Objects.requireNonNull(timeline, "timeline");
            return new TimelineContextTimeOptions(this);
        }
    }
}
