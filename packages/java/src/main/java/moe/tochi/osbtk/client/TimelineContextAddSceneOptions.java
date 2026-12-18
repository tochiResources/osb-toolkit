package moe.tochi.osbtk.client;

import moe.tochi.osbtk.model.Scene;
import moe.tochi.osbtk.model.TimelineContext;
import java.util.List;
import java.util.Map;

/**
 * Wire request for `TimelineContext.addScene` with its payload fields.
 */
public final class TimelineContextAddSceneOptions {
    /**
     * The scene to add.
     */
    public final Scene scene;
    /**
     * The timeline to update.
     */
    public final TimelineContext timeline;

    private TimelineContextAddSceneOptions(Builder builder) {
        this.scene = builder.scene;
        this.timeline = builder.timeline;
    }

    /**
     * Creates options for `TimelineContextAddSceneOptions` with positional values.
     */
    public TimelineContextAddSceneOptions(TimelineContext timeline, Scene scene) {
        java.util.Objects.requireNonNull(timeline, "timeline");
        java.util.Objects.requireNonNull(scene, "scene");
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
     * Builder for {@link TimelineContextAddSceneOptions}.
     */
    public static final class Builder {
        private Scene scene;
        private TimelineContext timeline;

        /**
         * The scene to add.
         */
        public Builder scene(Scene value) {
            this.scene = value;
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
        public TimelineContextAddSceneOptions build() {
            java.util.Objects.requireNonNull(scene, "scene");
            java.util.Objects.requireNonNull(timeline, "timeline");
            return new TimelineContextAddSceneOptions(this);
        }
    }
}
