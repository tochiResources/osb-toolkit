package moe.tochi.osbtk.client;

import moe.tochi.osbtk.model.StoryboardCommand;
import java.util.List;
import java.util.Map;

/**
 * Reverse command order and values in time about a span.
 */
public final class CommandReverseCommandsOptions {
    /**
     * The input commands.
     */
    public final List<StoryboardCommand> commands;
    /**
     * The range end.
     */
    public final Double end;
    /**
     * The range start.
     */
    public final Double start;

    private CommandReverseCommandsOptions(Builder builder) {
        this.commands = builder.commands;
        this.end = builder.end;
        this.start = builder.start;
    }

    /**
     * Creates options for `CommandReverseCommandsOptions` with positional values.
     */
    public CommandReverseCommandsOptions(List<StoryboardCommand> commands, Double start, Double end) {
        java.util.Objects.requireNonNull(commands, "commands");
        java.util.Objects.requireNonNull(start, "start");
        java.util.Objects.requireNonNull(end, "end");
        this.commands = commands;
        this.end = end;
        this.start = start;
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
     * Builder for {@link CommandReverseCommandsOptions}.
     */
    public static final class Builder {
        private List<StoryboardCommand> commands;
        private Double end;
        private Double start;

        /**
         * The input commands.
         */
        public Builder commands(List<StoryboardCommand> value) {
            this.commands = value;
            return this;
        }

        /**
         * The range end.
         */
        public Builder end(Double value) {
            this.end = value;
            return this;
        }

        /**
         * The range start.
         */
        public Builder start(Double value) {
            this.start = value;
            return this;
        }

        /**
         * Builds the options.
         *
         * @return the built options
         */
        public CommandReverseCommandsOptions build() {
            java.util.Objects.requireNonNull(commands, "commands");
            java.util.Objects.requireNonNull(end, "end");
            java.util.Objects.requireNonNull(start, "start");
            return new CommandReverseCommandsOptions(this);
        }
    }
}
