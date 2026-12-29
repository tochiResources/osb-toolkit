package moe.tochi.osbtk.client;

import moe.tochi.osbtk.model.TimelineTree;
import java.util.List;
import java.util.Map;

/**
 * Offset each clip in a timeline by an index times a step.
 */
public final class TimelineStaggerOptions {
    /**
     * The stagger step.
     */
    public final Double step;
    /**
     * The timeline tree.
     */
    public final TimelineTree timeline;

    private TimelineStaggerOptions(Builder builder) {
        this.step = builder.step;
        this.timeline = builder.timeline;
    }

    /**
     * Creates options for `TimelineStaggerOptions` with positional values.
     */
    public TimelineStaggerOptions(TimelineTree timeline, Double step) {
        java.util.Objects.requireNonNull(timeline, "timeline");
        java.util.Objects.requireNonNull(step, "step");
        this.step = step;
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
     * Builder for {@link TimelineStaggerOptions}.
     */
    public static final class Builder {
        private Double step;
        private TimelineTree timeline;

        /**
         * The stagger step.
         */
        public Builder step(Double value) {
            this.step = value;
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
        public TimelineStaggerOptions build() {
            java.util.Objects.requireNonNull(step, "step");
            java.util.Objects.requireNonNull(timeline, "timeline");
            return new TimelineStaggerOptions(this);
        }
    }
}
