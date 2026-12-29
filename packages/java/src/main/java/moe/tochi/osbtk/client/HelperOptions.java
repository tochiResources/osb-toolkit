package moe.tochi.osbtk.client;

import java.util.List;
import java.util.Map;

/**
 * A motion-graphics helper call: a helper `name` plus its input.
 */
public final class HelperOptions {
    /**
     * The helper's input (a keyframe channel, a command list, or its parameters).
     */
    public final Object input;
    /**
     * The helper name, e.g. `flatten`, `orbit`, `selectCommands`.
     */
    public final String name;

    private HelperOptions(Builder builder) {
        this.input = builder.input;
        this.name = builder.name;
    }

    /**
     * Creates options for `HelperOptions` with positional values.
     */
    public HelperOptions(String name) {
        java.util.Objects.requireNonNull(name, "name");
        this.input = null;
        this.name = name;
    }

    /**
     * Creates options for `HelperOptions` with positional values.
     */
    public HelperOptions(String name, Object input) {
        java.util.Objects.requireNonNull(name, "name");
        this.input = input;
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
     * Builder for {@link HelperOptions}.
     */
    public static final class Builder {
        private Object input;
        private String name;

        /**
         * The helper's input (a keyframe channel, a command list, or its parameters).
         */
        public Builder input(Object value) {
            this.input = value;
            return this;
        }

        /**
         * The helper name, e.g. `flatten`, `orbit`, `selectCommands`.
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
        public HelperOptions build() {
            java.util.Objects.requireNonNull(name, "name");
            return new HelperOptions(this);
        }
    }
}
