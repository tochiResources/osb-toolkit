package moe.tochi.osbtk.client;

import moe.tochi.osbtk.model.TimelineContext;
import java.util.List;
import java.util.Map;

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
    public final TimelineContext timeline;

    private TimelineContextSelectMapsetOptions(Builder builder) {
        this.name = builder.name;
        this.timeline = builder.timeline;
    }

    /**
     * Creates options for `TimelineContextSelectMapsetOptions` with positional values.
     */
    public TimelineContextSelectMapsetOptions(TimelineContext timeline, String name) {
        java.util.Objects.requireNonNull(timeline, "timeline");
        java.util.Objects.requireNonNull(name, "name");
        this.name = name;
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
     * Builder for {@link TimelineContextSelectMapsetOptions}.
     */
    public static final class Builder {
        private String name;
        private TimelineContext timeline;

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
        public Builder timeline(TimelineContext value) {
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
