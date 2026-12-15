package moe.tochi.osbtk.client;

import java.util.List;

/**
 * A timeline helper's typed input.
 */
public final class TimelineOptions {
    /**
     * The scaling anchor time.
     */
    public final Double anchor;
    /**
     * A channel to add as a clip.
     */
    public final Object channel;
    /**
     * A child timeline to group.
     */
    public final Object child;
    /**
     * The repeat count.
     */
    public final Integer count;
    /**
     * The shift delta.
     */
    public final Double delta;
    /**
     * The range end time.
     */
    public final Double end;
    /**
     * The scaling factor.
     */
    public final Double factor;
    /**
     * Another timeline for merge.
     */
    public final Object other;
    /**
     * Whether repeats ping-pong.
     */
    public final Boolean pingPong;
    /**
     * The range start time.
     */
    public final Double start;
    /**
     * The stagger step.
     */
    public final Double step;
    /**
     * The timeline model (`{ clips, children }`).
     */
    public final Object timeline;

    private TimelineOptions(Builder builder) {
        this.anchor = builder.anchor;
        this.channel = builder.channel;
        this.child = builder.child;
        this.count = builder.count;
        this.delta = builder.delta;
        this.end = builder.end;
        this.factor = builder.factor;
        this.other = builder.other;
        this.pingPong = builder.pingPong;
        this.start = builder.start;
        this.step = builder.step;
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
     * Builder for {@link TimelineOptions}.
     */
    public static final class Builder {
        private Double anchor;
        private Object channel;
        private Object child;
        private Integer count;
        private Double delta;
        private Double end;
        private Double factor;
        private Object other;
        private Boolean pingPong;
        private Double start;
        private Double step;
        private Object timeline;

        /**
         * The scaling anchor time.
         */
        public Builder anchor(Double value) {
            this.anchor = value;
            return this;
        }

        /**
         * A channel to add as a clip.
         */
        public Builder channel(Object value) {
            this.channel = value;
            return this;
        }

        /**
         * A child timeline to group.
         */
        public Builder child(Object value) {
            this.child = value;
            return this;
        }

        /**
         * The repeat count.
         */
        public Builder count(Integer value) {
            this.count = value;
            return this;
        }

        /**
         * The shift delta.
         */
        public Builder delta(Double value) {
            this.delta = value;
            return this;
        }

        /**
         * The range end time.
         */
        public Builder end(Double value) {
            this.end = value;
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
         * Another timeline for merge.
         */
        public Builder other(Object value) {
            this.other = value;
            return this;
        }

        /**
         * Whether repeats ping-pong.
         */
        public Builder pingPong(Boolean value) {
            this.pingPong = value;
            return this;
        }

        /**
         * The range start time.
         */
        public Builder start(Double value) {
            this.start = value;
            return this;
        }

        /**
         * The stagger step.
         */
        public Builder step(Double value) {
            this.step = value;
            return this;
        }

        /**
         * The timeline model (`{ clips, children }`).
         */
        public Builder timeline(Object value) {
            this.timeline = value;
            return this;
        }

        /**
         * Builds the options.
         *
         * @return the built options
         */
        public TimelineOptions build() {
            return new TimelineOptions(this);
        }
    }
}
