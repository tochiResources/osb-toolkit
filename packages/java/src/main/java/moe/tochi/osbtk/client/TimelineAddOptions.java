package moe.tochi.osbtk.client;

import moe.tochi.osbtk.model.Channel2d;
import moe.tochi.osbtk.model.TimelineTree;
import java.util.List;
import java.util.Map;

/**
 * Add a keyframe channel clip to a timeline at a start time.
 */
public final class TimelineAddOptions {
    /**
     * The channel to add as a clip.
     */
    public final Channel2d channel;
    /**
     * The clip start time.
     */
    public final Double start;
    /**
     * The timeline tree.
     */
    public final TimelineTree timeline;

    private TimelineAddOptions(Builder builder) {
        this.channel = builder.channel;
        this.start = builder.start;
        this.timeline = builder.timeline;
    }

    /**
     * Creates options for `TimelineAddOptions` with positional values.
     */
    public TimelineAddOptions(Channel2d channel, TimelineTree timeline) {
        java.util.Objects.requireNonNull(channel, "channel");
        java.util.Objects.requireNonNull(timeline, "timeline");
        this.channel = channel;
        this.start = null;
        this.timeline = timeline;
    }

    /**
     * Creates options for `TimelineAddOptions` with positional values.
     */
    public TimelineAddOptions(Channel2d channel, TimelineTree timeline, Double start) {
        java.util.Objects.requireNonNull(channel, "channel");
        java.util.Objects.requireNonNull(timeline, "timeline");
        this.channel = channel;
        this.start = start;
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
     * Builder for {@link TimelineAddOptions}.
     */
    public static final class Builder {
        private Channel2d channel;
        private Double start;
        private TimelineTree timeline;

        /**
         * The channel to add as a clip.
         */
        public Builder channel(Channel2d value) {
            this.channel = value;
            return this;
        }

        /**
         * The clip start time.
         */
        public Builder start(Double value) {
            this.start = value;
            return this;
        }

        /**
         * The timeline tree.
         */
        public Builder timeline(TimelineTree value) {
            this.timeline = value;
            return this;
        }

        /**
         * Builds the options.
         *
         * @return the built options
         */
        public TimelineAddOptions build() {
            java.util.Objects.requireNonNull(channel, "channel");
            java.util.Objects.requireNonNull(timeline, "timeline");
            return new TimelineAddOptions(this);
        }
    }
}
