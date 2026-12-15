package moe.tochi.osbtk.client;

import moe.tochi.osbtk.model.Scene2dInput;
import moe.tochi.osbtk.model.TimelineContextInput;
import java.util.List;

/**
 * Wire request for `Scene2d.addTimeline` with its payload fields.
 */
public final class Scene2dAddTimelineOptions {
    /**
     * The scene to update.
     */
    public final Scene2dInput scene;
    /**
     * The timeline to add.
     */
    public final TimelineContextInput timeline;

    private Scene2dAddTimelineOptions(Builder builder) {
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
     * Builder for {@link Scene2dAddTimelineOptions}.
     */
    public static final class Builder {
        private Scene2dInput scene;
        private TimelineContextInput timeline;

        /**
         * The scene to update.
         */
        public Builder scene(Scene2dInput value) {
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
        public Scene2dAddTimelineOptions build() {
            java.util.Objects.requireNonNull(scene, "scene");
            java.util.Objects.requireNonNull(timeline, "timeline");
            return new Scene2dAddTimelineOptions(this);
        }
    }
}
