package moe.tochi.osbtk.client;

import moe.tochi.osbtk.model.StoryboardCommand;
import java.util.List;
import java.util.Map;

/**
 * Clone a command set several times, shifting each copy by an offset in milliseconds.
 */
public final class CommandDuplicateCommandsOptions {
    /**
     * The input commands.
     */
    public final List<StoryboardCommand> commands;
    /**
     * The duplication count.
     */
    public final Integer count;
    /**
     * The duplication time offset.
     */
    public final Double offset;

    private CommandDuplicateCommandsOptions(Builder builder) {
        this.commands = builder.commands;
        this.count = builder.count;
        this.offset = builder.offset;
    }

    /**
     * Creates options for `CommandDuplicateCommandsOptions` with positional values.
     */
    public CommandDuplicateCommandsOptions(List<StoryboardCommand> commands) {
        java.util.Objects.requireNonNull(commands, "commands");
        this.commands = commands;
        this.count = null;
        this.offset = null;
    }

    /**
     * Creates options for `CommandDuplicateCommandsOptions` with positional values.
     */
    public CommandDuplicateCommandsOptions(List<StoryboardCommand> commands, Integer count) {
        java.util.Objects.requireNonNull(commands, "commands");
        this.commands = commands;
        this.count = count;
        this.offset = null;
    }

    /**
     * Creates options for `CommandDuplicateCommandsOptions` with positional values.
     */
    public CommandDuplicateCommandsOptions(List<StoryboardCommand> commands, Integer count, Double offset) {
        java.util.Objects.requireNonNull(commands, "commands");
        this.commands = commands;
        this.count = count;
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
     * Builder for {@link CommandDuplicateCommandsOptions}.
     */
    public static final class Builder {
        private List<StoryboardCommand> commands;
        private Integer count;
        private Double offset;

        /**
         * The input commands.
         */
        public Builder commands(List<StoryboardCommand> value) {
            this.commands = value;
            return this;
        }

        /**
         * The duplication count.
         */
        public Builder count(Integer value) {
            this.count = value;
            return this;
        }

        /**
         * The duplication time offset.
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
        public CommandDuplicateCommandsOptions build() {
            java.util.Objects.requireNonNull(commands, "commands");
            return new CommandDuplicateCommandsOptions(this);
        }
    }
}
