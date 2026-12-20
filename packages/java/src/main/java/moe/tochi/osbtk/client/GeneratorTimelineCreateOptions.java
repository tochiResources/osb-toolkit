package moe.tochi.osbtk.client;

import java.util.List;
import java.util.Map;

/**
 * Wire request for `Generator.createTimeline` with its payload fields.
 */
public final class GeneratorTimelineCreateOptions {
    /**
     * The timeline's selection index.
     */
    public final Long index;
    /**
     * An optional label for the timeline.
     */
    public final String name;

    private GeneratorTimelineCreateOptions(Builder builder) {
        this.index = builder.index;
        this.name = builder.name;
    }

    /**
     * Creates options for `GeneratorTimelineCreateOptions` with positional values.
     */
    public GeneratorTimelineCreateOptions() {
        this.index = null;
        this.name = null;
    }

    /**
     * Creates options for `GeneratorTimelineCreateOptions` with positional values.
     */
    public GeneratorTimelineCreateOptions(Long index) {
        this.index = index;
        this.name = null;
    }

    /**
     * Creates options for `GeneratorTimelineCreateOptions` with positional values.
     */
    public GeneratorTimelineCreateOptions(Long index, String name) {
        this.index = index;
        this.name = name;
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
     * Builder for {@link GeneratorTimelineCreateOptions}.
     */
    public static final class Builder {
        private Long index;
        private String name;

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
         * Builds the options.
         *
         * @return the built options
         */
        public GeneratorTimelineCreateOptions build() {
            return new GeneratorTimelineCreateOptions(this);
        }
    }
}
