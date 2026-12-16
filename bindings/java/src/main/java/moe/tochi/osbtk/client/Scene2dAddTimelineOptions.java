package moe.tochi.osbtk.client;

import moe.tochi.osbtk.model.Scene2d;
import moe.tochi.osbtk.model.TimelineContext;
import java.util.List;

/**
 * Wire request for `Scene2d.addTimeline` with its payload fields.
 */
public final class Scene2dAddTimelineOptions {
    /**
     * The scene to update.
     */
    public final Scene2d scene;
    /**
     * The timeline to add.
     */
    public final TimelineContext timeline;

    private Scene2dAddTimelineOptions(Builder builder) {
        this.scene = builder.scene;
        this.timeline = builder.timeline;
    }

    /**
     * Creates options for `Scene2dAddTimelineOptions` with positional values.
     */
    public Scene2dAddTimelineOptions(Scene2d scene, TimelineContext timeline) {
        java.util.Objects.requireNonNull(scene, "scene");
        java.util.Objects.requireNonNull(timeline, "timeline");
        this.scene = scene;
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
     * Builder for {@link Scene2dAddTimelineOptions}.
     */
    public static final class Builder {
        private Scene2d scene;
        private TimelineContext timeline;

        /**
         * The scene to update.
         */
        public Builder scene(Scene2d value) {
            this.scene = value;
            return this;
        }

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
        public Scene2dAddTimelineOptions build() {
            java.util.Objects.requireNonNull(scene, "scene");
            java.util.Objects.requireNonNull(timeline, "timeline");
            return new Scene2dAddTimelineOptions(this);
        }
    }
}
