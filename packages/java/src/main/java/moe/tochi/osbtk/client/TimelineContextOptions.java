package moe.tochi.osbtk.client;

import moe.tochi.osbtk.model.TimelineContext;
import java.util.List;
import java.util.Map;

/**
 * A timeline inspection request.
 */
public final class TimelineContextOptions {
    /**
     * The timeline to inspect.
     */
    public final TimelineContext timeline;

    private TimelineContextOptions(Builder builder) {
        this.timeline = builder.timeline;
    }

    /**
     * Creates options for `TimelineContextOptions` with positional values.
     */
    public TimelineContextOptions(TimelineContext timeline) {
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
     * Builder for {@link TimelineContextOptions}.
     */
    public static final class Builder {
        private TimelineContext timeline;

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
        public TimelineContextOptions build() {
            java.util.Objects.requireNonNull(timeline, "timeline");
            return new TimelineContextOptions(this);
        }
    }
}
