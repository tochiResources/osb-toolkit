package moe.tochi.osbtk.client;

import moe.tochi.osbtk.model.TimelineTree;
import java.util.List;
import java.util.Map;

/**
 * Scale a timeline in time about an anchor by a factor.
 */
public final class TimelineScaleOptions {
    /**
     * The scaling anchor time.
     */
    public final Double anchor;
    /**
     * The scaling factor.
     */
    public final Double factor;
    /**
     * The timeline tree.
     */
    public final TimelineTree timeline;

    private TimelineScaleOptions(Builder builder) {
        this.anchor = builder.anchor;
        this.factor = builder.factor;
        this.timeline = builder.timeline;
    }

    /**
     * Creates options for `TimelineScaleOptions` with positional values.
     */
    public TimelineScaleOptions(TimelineTree timeline, Double factor) {
        java.util.Objects.requireNonNull(timeline, "timeline");
        java.util.Objects.requireNonNull(factor, "factor");
        this.anchor = null;
        this.factor = factor;
        this.timeline = timeline;
    }

    /**
     * Creates options for `TimelineScaleOptions` with positional values.
     */
    public TimelineScaleOptions(TimelineTree timeline, Double factor, Double anchor) {
        java.util.Objects.requireNonNull(timeline, "timeline");
        java.util.Objects.requireNonNull(factor, "factor");
        this.anchor = anchor;
        this.factor = factor;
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
     * Builder for {@link TimelineScaleOptions}.
     */
    public static final class Builder {
        private Double anchor;
        private Double factor;
        private TimelineTree timeline;

        /**
         * The scaling anchor time.
         */
        public Builder anchor(Double value) {
            this.anchor = value;
            return this;
        }

        /**
         * The scaling factor.
         */
        public Builder factor(Double value) {
            this.factor = value;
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
        public TimelineScaleOptions build() {
            java.util.Objects.requireNonNull(factor, "factor");
            java.util.Objects.requireNonNull(timeline, "timeline");
            return new TimelineScaleOptions(this);
        }
    }
}
