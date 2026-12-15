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

    public static Builder builder() {
        return new Builder();
    }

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

        public Builder anchor(Double value) {
            this.anchor = value;
            return this;
        }

        public Builder channel(Object value) {
            this.channel = value;
            return this;
        }

        public Builder child(Object value) {
            this.child = value;
            return this;
        }

        public Builder count(Integer value) {
            this.count = value;
            return this;
        }

        public Builder delta(Double value) {
            this.delta = value;
            return this;
        }

        public Builder end(Double value) {
            this.end = value;
            return this;
        }

        public Builder factor(Double value) {
            this.factor = value;
            return this;
        }

        public Builder other(Object value) {
            this.other = value;
            return this;
        }

        public Builder pingPong(Boolean value) {
            this.pingPong = value;
            return this;
        }

        public Builder start(Double value) {
            this.start = value;
            return this;
        }

        public Builder step(Double value) {
            this.step = value;
            return this;
        }

        public Builder timeline(Object value) {
            this.timeline = value;
            return this;
        }

        public TimelineOptions build() {
            return new TimelineOptions(this);
        }
    }
}
