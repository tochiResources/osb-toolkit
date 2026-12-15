package moe.tochi.osbtk.client;

import moe.tochi.osbtk.model.SceneInput;
import moe.tochi.osbtk.model.TimelineContextInput;
import java.util.List;

/**
 * Wire request for `TimelineContext.addScene` with its payload fields.
 */
public final class TimelineContextAddSceneOptions {
    /**
     * The scene to add.
     */
    public final SceneInput scene;
    /**
     * The timeline to update.
     */
    public final TimelineContextInput timeline;

    private TimelineContextAddSceneOptions(Builder builder) {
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
     * Builder for {@link TimelineContextAddSceneOptions}.
     */
    public static final class Builder {
        private SceneInput scene;
        private TimelineContextInput timeline;

        /**
         * The scene to add.
         */
        public Builder scene(SceneInput value) {
            this.scene = value;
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
        public TimelineContextAddSceneOptions build() {
            java.util.Objects.requireNonNull(scene, "scene");
            java.util.Objects.requireNonNull(timeline, "timeline");
            return new TimelineContextAddSceneOptions(this);
        }
    }
}
