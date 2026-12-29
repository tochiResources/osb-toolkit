package moe.tochi.osbtk.client;

import moe.tochi.osbtk.model.StoryboardCommandKind;
import java.util.List;
import java.util.Map;

/**
 * `Generator.createCommandOffset`: build a command time offset.
 */
public final class CommandOffsetCreateOptions {
    /**
     * The command kinds to shift (default: every command).
     */
    public final List<StoryboardCommandKind> kinds;
    /**
     * The offset in milliseconds.
     */
    public final Double offset;

    private CommandOffsetCreateOptions(Builder builder) {
        this.kinds = builder.kinds;
        this.offset = builder.offset;
    }

    /**
     * Creates options for `CommandOffsetCreateOptions` with positional values.
     */
    public CommandOffsetCreateOptions(Double offset) {
        java.util.Objects.requireNonNull(offset, "offset");
        this.kinds = null;
        this.offset = offset;
    }

    /**
     * Creates options for `CommandOffsetCreateOptions` with positional values.
     */
    public CommandOffsetCreateOptions(Double offset, List<StoryboardCommandKind> kinds) {
        java.util.Objects.requireNonNull(offset, "offset");
        this.kinds = kinds;
        this.offset = offset;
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
     * Builder for {@link CommandOffsetCreateOptions}.
     */
    public static final class Builder {
        private List<StoryboardCommandKind> kinds;
        private Double offset;

        /**
         * The command kinds to shift (default: every command).
         */
        public Builder kinds(List<StoryboardCommandKind> value) {
            this.kinds = value;
            return this;
        }

        /**
         * The offset in milliseconds.
         */
        public Builder offset(Double value) {
            this.offset = value;
            return this;
        }

        /**
         * Builds the options.
         *
         * @return the built options
         */
        public CommandOffsetCreateOptions build() {
            java.util.Objects.requireNonNull(offset, "offset");
            return new CommandOffsetCreateOptions(this);
        }
    }
}
