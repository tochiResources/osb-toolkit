package moe.tochi.osbtk.client;

import moe.tochi.osbtk.model.TimelineContextInput;
import moe.tochi.osbtk.model.WorldInput;
import java.util.List;

/**
 * Wire request for `World.addTimeline` with its payload fields.
 */
public final class WorldAddTimelineOptions {
    /**
     * The timeline to add.
     */
    public final TimelineContextInput timeline;
    /**
     * The world to update.
     */
    public final WorldInput world;

    private WorldAddTimelineOptions(Builder builder) {
        this.timeline = builder.timeline;
        this.world = builder.world;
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
        private TimelineContextInput timeline;
        private WorldInput world;

        /**
         * The timeline to add.
         */
        public Builder timeline(TimelineContextInput value) {
            this.timeline = value;
            return this;
        }

        /**
         * The world to update.
         */
        public Builder world(WorldInput value) {
            this.world = value;
            return this;
        }

        /**
         * Builds the options.
         *
         * @return the built options
         */
        public WorldAddTimelineOptions build() {
            java.util.Objects.requireNonNull(timeline, "timeline");
            java.util.Objects.requireNonNull(world, "world");
            return new WorldAddTimelineOptions(this);
        }
    }
}
