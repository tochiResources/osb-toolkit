package moe.tochi.osbtk.client;

import moe.tochi.osbtk.model.Scene3dInput;
import moe.tochi.osbtk.model.TimelineContextInput;
import java.util.List;

/**
 * Wire request for `Scene3d.addTimeline` with its payload fields.
 */
public final class Scene3dAddTimelineOptions {
    /**
     * The scene to update.
     */
    public final Scene3dInput scene;
    /**
     * The timeline to add.
     */
    public final TimelineContextInput timeline;

    private Scene3dAddTimelineOptions(Builder builder) {
        this.scene = builder.scene;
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
     * Builder for {@link Scene3dAddTimelineOptions}.
     */
    public static final class Builder {
        private Scene3dInput scene;
        private TimelineContextInput timeline;

        /**
         * The scene to update.
         */
        public Builder scene(Scene3dInput value) {
            this.scene = value;
            return this;
        }

        /**
         * The timeline to add.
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
        public Scene3dAddTimelineOptions build() {
            java.util.Objects.requireNonNull(scene, "scene");
            java.util.Objects.requireNonNull(timeline, "timeline");
            return new Scene3dAddTimelineOptions(this);
        }
    }
}
