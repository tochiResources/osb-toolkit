package moe.tochi.osbtk.client;

import java.util.List;
import java.util.Map;

/**
 * A generator runtime timeline context info query.
 */
public final class GeneratorTimelineInfoOptions {
    /**
     * The time in milliseconds used for the BPM sample (default `0`).
     */
    public final Double time;
    /**
     * The target timeline index (defaults to the active timeline).
     */
    public final Integer timeline;

    private GeneratorTimelineInfoOptions(Builder builder) {
        this.time = builder.time;
        this.timeline = builder.timeline;
    }

    /**
     * Creates options for `GeneratorTimelineInfoOptions` with positional values.
     */
    public GeneratorTimelineInfoOptions() {
        this.time = null;
        this.timeline = null;
    }

    /**
     * Creates options for `GeneratorTimelineInfoOptions` with positional values.
     */
    public GeneratorTimelineInfoOptions(Double time) {
        this.time = time;
        this.timeline = null;
    }

    /**
     * Creates options for `GeneratorTimelineInfoOptions` with positional values.
     */
    public GeneratorTimelineInfoOptions(Double time, Integer timeline) {
        this.time = time;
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
     * Builder for {@link GeneratorTimelineInfoOptions}.
     */
    public static final class Builder {
        private Double time;
        private Integer timeline;

        /**
         * The time in milliseconds used for the BPM sample (default `0`).
         */
        public Builder time(Double value) {
            this.time = value;
            return this;
        }

        /**
         * The target timeline index (defaults to the active timeline).
         */
        public Builder timeline(Integer value) {
            this.timeline = value;
            return this;
        }

        /**
         * Builds the options.
         *
         * @return the built options
         */
        public GeneratorTimelineInfoOptions build() {
            return new GeneratorTimelineInfoOptions(this);
        }
    }
}
