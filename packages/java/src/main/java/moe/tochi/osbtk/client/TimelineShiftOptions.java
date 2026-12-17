package moe.tochi.osbtk.client;

import moe.tochi.osbtk.model.TimelineTree;
import java.util.List;
import java.util.Map;

/**
 * Shift a timeline and its children by a delta in milliseconds.
 */
public final class TimelineShiftOptions {
    /**
     * The shift delta.
     */
    public final Double delta;
    /**
     * The timeline tree.
     */
    public final TimelineTree timeline;

    private TimelineShiftOptions(Builder builder) {
        this.delta = builder.delta;
        this.timeline = builder.timeline;
    }

    /**
     * Creates options for `TimelineShiftOptions` with positional values.
     */
    public TimelineShiftOptions(Double delta, TimelineTree timeline) {
        java.util.Objects.requireNonNull(delta, "delta");
        java.util.Objects.requireNonNull(timeline, "timeline");
        this.delta = delta;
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
     * Builder for {@link TimelineShiftOptions}.
     */
    public static final class Builder {
        private Double delta;
        private TimelineTree timeline;

        /**
         * The shift delta.
         */
        public Builder delta(Double value) {
            this.delta = value;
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
        public TimelineShiftOptions build() {
            java.util.Objects.requireNonNull(delta, "delta");
            java.util.Objects.requireNonNull(timeline, "timeline");
            return new TimelineShiftOptions(this);
        }
    }
}
