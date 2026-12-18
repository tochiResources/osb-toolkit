package moe.tochi.osbtk.client;

import java.util.List;
import java.util.Map;

/**
 * A generator runtime timeline reference/selection request.
 */
public final class GeneratorTimelineSelectOptions {
    /**
     * The timeline index to select (by list position when `name` is absent).
     */
    public final Integer index;
    /**
     * The timeline name to select.
     */
    public final String name;

    private GeneratorTimelineSelectOptions(Builder builder) {
        this.index = builder.index;
        this.name = builder.name;
    }

    /**
     * Creates options for `GeneratorTimelineSelectOptions` with positional values.
     */
    public GeneratorTimelineSelectOptions() {
        this.index = null;
        this.name = null;
    }

    /**
     * Creates options for `GeneratorTimelineSelectOptions` with positional values.
     */
    public GeneratorTimelineSelectOptions(Integer index) {
        this.index = index;
        this.name = null;
    }

    /**
     * Creates options for `GeneratorTimelineSelectOptions` with positional values.
     */
    public GeneratorTimelineSelectOptions(Integer index, String name) {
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
     * Builder for {@link GeneratorTimelineSelectOptions}.
     */
    public static final class Builder {
        private Integer index;
        private String name;

        /**
         * The timeline index to select (by list position when `name` is absent).
         */
        public Builder index(Integer value) {
            this.index = value;
            return this;
        }

        /**
         * The timeline name to select.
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
        public GeneratorTimelineSelectOptions build() {
            return new GeneratorTimelineSelectOptions(this);
        }
    }
}
