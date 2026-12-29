package moe.tochi.osbtk.client;

import moe.tochi.osbtk.model.TimelineContext;
import java.util.List;
import java.util.Map;

/**
 * Wire request for `Scene3d.addTimeline` with its payload fields.
 */
public final class Scene3dAddTimelineOptions {
    /**
     * The timeline to add.
     */
    public final TimelineContext timeline;

    private Scene3dAddTimelineOptions(Builder builder) {
        this.timeline = builder.timeline;
    }

    /**
     * Creates options for `Scene3dAddTimelineOptions` with positional values.
     */
    public Scene3dAddTimelineOptions(TimelineContext timeline) {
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
     * Builder for {@link Scene3dAddTimelineOptions}.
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
        public Scene3dAddTimelineOptions build() {
            java.util.Objects.requireNonNull(timeline, "timeline");
            return new Scene3dAddTimelineOptions(this);
        }
    }
}
