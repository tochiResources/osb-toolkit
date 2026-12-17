package moe.tochi.osbtk.client;

import moe.tochi.osbtk.model.StoryboardCommand;
import java.util.List;
import java.util.Map;

/**
 * Split commands spanning a time into two linear pieces.
 */
public final class CommandSplitCommandsOptions {
    /**
     * The split time.
     */
    public final Double at;
    /**
     * The input commands.
     */
    public final List<StoryboardCommand> commands;

    private CommandSplitCommandsOptions(Builder builder) {
        this.at = builder.at;
        this.commands = builder.commands;
    }

    /**
     * Creates options for `CommandSplitCommandsOptions` with positional values.
     */
    public CommandSplitCommandsOptions(Double at, List<StoryboardCommand> commands) {
        java.util.Objects.requireNonNull(at, "at");
        java.util.Objects.requireNonNull(commands, "commands");
        this.at = at;
        this.commands = commands;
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
     * Builder for {@link CommandSplitCommandsOptions}.
     */
    public static final class Builder {
        private Double at;
        private List<StoryboardCommand> commands;

        /**
         * The split time.
         */
        public Builder at(Double value) {
            this.at = value;
            return this;
        }

        /**
         * The input commands.
         */
        public Builder commands(List<StoryboardCommand> value) {
            this.commands = value;
            return this;
        }

        /**
         * Builds the options.
         *
         * @return the built options
         */
        public CommandSplitCommandsOptions build() {
            java.util.Objects.requireNonNull(at, "at");
            java.util.Objects.requireNonNull(commands, "commands");
            return new CommandSplitCommandsOptions(this);
        }
    }
}
