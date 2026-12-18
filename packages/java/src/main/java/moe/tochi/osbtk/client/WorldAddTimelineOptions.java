package moe.tochi.osbtk.client;

import moe.tochi.osbtk.model.TimelineContext;
import java.util.List;
import java.util.Map;

/**
 * Wire request for `World.addTimeline` with its payload fields.
 */
public final class WorldAddTimelineOptions {
    /**
     * The timeline to add.
     */
    public final TimelineContext timeline;

    private WorldAddTimelineOptions(Builder builder) {
        this.timeline = builder.timeline;
    }

    /**
     * Creates options for `WorldAddTimelineOptions` with positional values.
     */
    public WorldAddTimelineOptions(TimelineContext timeline) {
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
     * Builder for {@link WorldAddTimelineOptions}.
     */
    public static final class Builder {
        private TimelineContext timeline;

        /**
         * The timeline to add.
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
        public WorldAddTimelineOptions build() {
            java.util.Objects.requireNonNull(timeline, "timeline");
            return new WorldAddTimelineOptions(this);
        }
    }
}
