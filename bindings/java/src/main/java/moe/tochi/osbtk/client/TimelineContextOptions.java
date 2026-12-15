package moe.tochi.osbtk.client;

import moe.tochi.osbtk.model.TimelineContextInput;
import java.util.List;

/**
 * A timeline inspection request.
 */
public final class TimelineContextOptions {
    /**
     * The timeline to inspect.
     */
    public final TimelineContextInput timeline;

    private TimelineContextOptions(Builder builder) {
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
     * Builder for {@link TimelineContextOptions}.
     */
    public static final class Builder {
        private TimelineContextInput timeline;

        /**
         * The timeline to inspect.
         */
        public Builder timeline(TimelineContextInput value) {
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
