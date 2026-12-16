package moe.tochi.osbtk.client;

import moe.tochi.osbtk.model.Scene3d;
import moe.tochi.osbtk.model.TimelineContext;
import java.util.List;

/**
 * Wire request for `Scene3d.addTimeline` with its payload fields.
 */
public final class Scene3dAddTimelineOptions {
    /**
     * The scene to update.
     */
    public final Scene3d scene;
    /**
     * The timeline to add.
     */
    public final TimelineContext timeline;

    private Scene3dAddTimelineOptions(Builder builder) {
        this.scene = builder.scene;
        this.timeline = builder.timeline;
    }

    /**
     * Creates options for `Scene3dAddTimelineOptions` with positional values.
     */
    public Scene3dAddTimelineOptions(Scene3d scene, TimelineContext timeline) {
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
     * Builder for {@link Scene3dAddTimelineOptions}.
     */
    public static final class Builder {
        private Scene3d scene;
        private TimelineContext timeline;

        /**
         * The scene to update.
         */
        public Builder scene(Scene3d value) {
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
        public Scene3dAddTimelineOptions build() {
            java.util.Objects.requireNonNull(scene, "scene");
            java.util.Objects.requireNonNull(timeline, "timeline");
            return new Scene3dAddTimelineOptions(this);
        }
    }
}
