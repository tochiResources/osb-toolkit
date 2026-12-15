package moe.tochi.osbtk.client;

import moe.tochi.osbtk.model.SceneCameraValue;
import moe.tochi.osbtk.model.TimelineContextInput;
import java.util.List;

/**
 * Wire request for `TimelineContext.addCamera` with its payload fields.
 */
public final class TimelineContextAddCameraOptions {
    /**
     * The camera to add.
     */
    public final SceneCameraValue camera;
    /**
     * The timeline to update.
     */
    public final TimelineContextInput timeline;

    private TimelineContextAddCameraOptions(Builder builder) {
        this.camera = builder.camera;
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
     * Builder for {@link TimelineContextAddCameraOptions}.
     */
    public static final class Builder {
        private SceneCameraValue camera;
        private TimelineContextInput timeline;

        /**
         * The camera to add.
         */
        public Builder camera(SceneCameraValue value) {
            this.camera = value;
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
        public TimelineContextAddCameraOptions build() {
            java.util.Objects.requireNonNull(camera, "camera");
            java.util.Objects.requireNonNull(timeline, "timeline");
            return new TimelineContextAddCameraOptions(this);
        }
    }
}
