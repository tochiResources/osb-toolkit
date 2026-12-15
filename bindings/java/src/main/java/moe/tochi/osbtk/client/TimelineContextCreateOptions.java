package moe.tochi.osbtk.client;

import java.util.List;

/**
 * Wire request for `TimelineContext.create` with its payload fields.
 */
public final class TimelineContextCreateOptions {
    /**
     * The timeline's end time in milliseconds.
     */
    public final Double endTime;
    /**
     * The timeline's selection index.
     */
    public final Long index;
    /**
     * An optional label for the timeline.
     */
    public final String name;
    /**
     * The timeline's start time in milliseconds.
     */
    public final Double startTime;

    private TimelineContextCreateOptions(Builder builder) {
        this.endTime = builder.endTime;
        this.index = builder.index;
        this.name = builder.name;
        this.startTime = builder.startTime;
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
     * Builder for {@link TimelineContextCreateOptions}.
     */
    public static final class Builder {
        private Double endTime;
        private Long index;
        private String name;
        private Double startTime;

        /**
         * The timeline's end time in milliseconds.
         */
        public Builder endTime(Double value) {
            this.endTime = value;
            return this;
        }

        /**
         * The timeline's selection index.
         */
        public Builder index(Long value) {
            this.index = value;
            return this;
        }

        /**
         * An optional label for the timeline.
         */
        public Builder name(String value) {
            this.name = value;
            return this;
        }

        /**
         * The timeline's start time in milliseconds.
         */
        public Builder startTime(Double value) {
            this.startTime = value;
            return this;
        }

        /**
         * Builds the options.
         *
         * @return the built options
         */
        public TimelineContextCreateOptions build() {
            return new TimelineContextCreateOptions(this);
        }
    }
}
