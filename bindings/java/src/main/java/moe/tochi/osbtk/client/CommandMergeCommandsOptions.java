package moe.tochi.osbtk.client;

import moe.tochi.osbtk.model.StoryboardCommand;
import java.util.List;

/**
 * Merge adjacent continuous commands of the same kind within a tolerance.
 */
public final class CommandMergeCommandsOptions {
    /**
     * The input commands.
     */
    public final List<StoryboardCommand> commands;
    /**
     * The merge tolerance.
     */
    public final Double tolerance;

    private CommandMergeCommandsOptions(Builder builder) {
        this.commands = builder.commands;
        this.tolerance = builder.tolerance;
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
     * Builder for {@link CommandMergeCommandsOptions}.
     */
    public static final class Builder {
        private List<StoryboardCommand> commands;
        private Double tolerance;

        /**
         * The input commands.
         */
        public Builder commands(List<StoryboardCommand> value) {
            this.commands = value;
            return this;
        }

        /**
         * The merge tolerance.
         */
        public Builder tolerance(Double value) {
            this.tolerance = value;
            return this;
        }

        /**
         * Builds the options.
         *
         * @return the built options
         */
        public CommandMergeCommandsOptions build() {
            java.util.Objects.requireNonNull(commands, "commands");
            return new CommandMergeCommandsOptions(this);
        }
    }
}
