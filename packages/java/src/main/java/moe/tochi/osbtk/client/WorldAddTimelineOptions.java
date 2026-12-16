package moe.tochi.osbtk.client;

import moe.tochi.osbtk.model.TimelineContext;
import moe.tochi.osbtk.model.World;
import java.util.List;

/**
 * Wire request for `World.addTimeline` with its payload fields.
 */
public final class WorldAddTimelineOptions {
    /**
     * The timeline to add.
     */
    public final TimelineContext timeline;
    /**
     * The world to update.
     */
    public final World world;

    private WorldAddTimelineOptions(Builder builder) {
        this.timeline = builder.timeline;
        this.world = builder.world;
    }

    /**
     * Creates options for `WorldAddTimelineOptions` with positional values.
     */
    public WorldAddTimelineOptions(TimelineContext timeline, World world) {
        java.util.Objects.requireNonNull(timeline, "timeline");
        java.util.Objects.requireNonNull(world, "world");
        this.timeline = timeline;
        this.world = world;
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
        private World world;

        /**
         * The timeline to add.
         */
        public Builder timeline(TimelineContext value) {
            this.timeline = value;
            return this;
        }

        /**
         * The world to update.
         */
        public Builder world(World value) {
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
