package moe.tochi.osbtk.client;

import moe.tochi.osbtk.model.TimelineContextInput;
import java.util.List;

/**
 * Wire request for `TimelineContext.selectMapset` with its payload fields.
 */
public final class TimelineContextSelectMapsetOptions {
    /**
     * The mapset name to activate.
     */
    public final String name;
    /**
     * The timeline to update.
     */
    public final TimelineContextInput timeline;

    private TimelineContextSelectMapsetOptions(Builder builder) {
        this.name = builder.name;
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
     * Builder for {@link TimelineContextSelectMapsetOptions}.
     */
    public static final class Builder {
        private String name;
        private TimelineContextInput timeline;

        /**
         * The mapset name to activate.
         */
        public Builder name(String value) {
            this.name = value;
            return this;
        }

        /**
         * The timeline to update.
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
        public TimelineContextSelectMapsetOptions build() {
            java.util.Objects.requireNonNull(name, "name");
            java.util.Objects.requireNonNull(timeline, "timeline");
            return new TimelineContextSelectMapsetOptions(this);
        }
    }
}
