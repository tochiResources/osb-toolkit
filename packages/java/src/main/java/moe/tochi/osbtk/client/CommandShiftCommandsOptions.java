package moe.tochi.osbtk.client;

import moe.tochi.osbtk.model.StoryboardCommand;
import java.util.List;
import java.util.Map;

/**
 * Shift every command's start and end time by a delta in milliseconds.
 */
public final class CommandShiftCommandsOptions {
    /**
     * The input commands.
     */
    public final List<StoryboardCommand> commands;
    /**
     * The shift delta.
     */
    public final Double delta;

    private CommandShiftCommandsOptions(Builder builder) {
        this.commands = builder.commands;
        this.delta = builder.delta;
    }

    /**
     * Creates options for `CommandShiftCommandsOptions` with positional values.
     */
    public CommandShiftCommandsOptions(List<StoryboardCommand> commands, Double delta) {
        java.util.Objects.requireNonNull(commands, "commands");
        java.util.Objects.requireNonNull(delta, "delta");
        this.commands = commands;
        this.delta = delta;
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
     * Builder for {@link CommandShiftCommandsOptions}.
     */
    public static final class Builder {
        private List<StoryboardCommand> commands;
        private Double delta;

        /**
         * The input commands.
         */
        public Builder commands(List<StoryboardCommand> value) {
            this.commands = value;
            return this;
        }

        /**
         * The shift delta.
         */
        public Builder delta(Double value) {
            this.delta = value;
            return this;
        }

        /**
         * Builds the options.
         *
         * @return the built options
         */
        public CommandShiftCommandsOptions build() {
            java.util.Objects.requireNonNull(commands, "commands");
            java.util.Objects.requireNonNull(delta, "delta");
            return new CommandShiftCommandsOptions(this);
        }
    }
}
