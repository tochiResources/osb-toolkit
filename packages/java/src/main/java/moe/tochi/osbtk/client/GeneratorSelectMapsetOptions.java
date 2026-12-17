package moe.tochi.osbtk.client;

import java.util.List;
import java.util.Map;

/**
 * A generator runtime mapset selection request.
 */
public final class GeneratorSelectMapsetOptions {
    /**
     * The mapset name to activate.
     */
    public final String name;
    /**
     * The target timeline index (defaults to the active timeline).
     */
    public final Integer timeline;

    private GeneratorSelectMapsetOptions(Builder builder) {
        this.name = builder.name;
        this.timeline = builder.timeline;
    }

    /**
     * Creates options for `GeneratorSelectMapsetOptions` with positional values.
     */
    public GeneratorSelectMapsetOptions(String name) {
        java.util.Objects.requireNonNull(name, "name");
        this.name = name;
        this.timeline = null;
    }

    /**
     * Creates options for `GeneratorSelectMapsetOptions` with positional values.
     */
    public GeneratorSelectMapsetOptions(String name, Integer timeline) {
        java.util.Objects.requireNonNull(name, "name");
        this.name = name;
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
     * Builder for {@link GeneratorSelectMapsetOptions}.
     */
    public static final class Builder {
        private String name;
        private Integer timeline;

        /**
         * The mapset name to activate.
         */
        public Builder name(String value) {
            this.name = value;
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
        public GeneratorSelectMapsetOptions build() {
            java.util.Objects.requireNonNull(name, "name");
            return new GeneratorSelectMapsetOptions(this);
        }
    }
}
