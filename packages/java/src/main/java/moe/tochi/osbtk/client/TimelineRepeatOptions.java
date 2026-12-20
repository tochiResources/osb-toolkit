package moe.tochi.osbtk.client;

import moe.tochi.osbtk.model.TimelineTree;
import java.util.List;
import java.util.Map;

/**
 * Tile a timeline several times, optionally ping-ponging alternate copies.
 */
public final class TimelineRepeatOptions {
    /**
     * The repeat count.
     */
    public final Integer count;
    /**
     * Whether alternating copies ping-pong.
     */
    public final Boolean pingPong;
    /**
     * The timeline tree.
     */
    public final TimelineTree timeline;

    private TimelineRepeatOptions(Builder builder) {
        this.count = builder.count;
        this.pingPong = builder.pingPong;
        this.timeline = builder.timeline;
    }

    /**
     * Creates options for `TimelineRepeatOptions` with positional values.
     */
    public TimelineRepeatOptions(TimelineTree timeline) {
        java.util.Objects.requireNonNull(timeline, "timeline");
        this.count = null;
        this.pingPong = null;
        this.timeline = timeline;
    }

    /**
     * Creates options for `TimelineRepeatOptions` with positional values.
     */
    public TimelineRepeatOptions(TimelineTree timeline, Integer count) {
        java.util.Objects.requireNonNull(timeline, "timeline");
        this.count = count;
        this.pingPong = null;
        this.timeline = timeline;
    }

    /**
     * Creates options for `TimelineRepeatOptions` with positional values.
     */
    public TimelineRepeatOptions(TimelineTree timeline, Integer count, Boolean pingPong) {
        java.util.Objects.requireNonNull(timeline, "timeline");
        this.count = count;
        this.pingPong = pingPong;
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
     * Builder for {@link TimelineRepeatOptions}.
     */
    public static final class Builder {
        private Integer count;
        private Boolean pingPong;
        private TimelineTree timeline;

        /**
         * The repeat count.
         */
        public Builder count(Integer value) {
            this.count = value;
            return this;
        }

        /**
         * Whether alternating copies ping-pong.
         */
        public Builder pingPong(Boolean value) {
            this.pingPong = value;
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
        public TimelineRepeatOptions build() {
            java.util.Objects.requireNonNull(timeline, "timeline");
            return new TimelineRepeatOptions(this);
        }
    }
}
