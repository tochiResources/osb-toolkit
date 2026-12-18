package moe.tochi.osbtk.client;

import moe.tochi.osbtk.model.StoryboardCommand;
import moe.tochi.osbtk.model.StoryboardCommandKind;
import java.util.List;
import java.util.Map;

/**
 * Select commands matching a kind and/or time range without mutating the input.
 */
public final class CommandSelectCommandsOptions {
    /**
     * The input commands.
     */
    public final List<StoryboardCommand> commands;
    /**
     * The range end.
     */
    public final Double end;
    /**
     * A command kind filter.
     */
    public final StoryboardCommandKind kind;
    /**
     * The range start.
     */
    public final Double start;

    private CommandSelectCommandsOptions(Builder builder) {
        this.commands = builder.commands;
        this.end = builder.end;
        this.kind = builder.kind;
        this.start = builder.start;
    }

    /**
     * Creates options for `CommandSelectCommandsOptions` with positional values.
     */
    public CommandSelectCommandsOptions(List<StoryboardCommand> commands) {
        java.util.Objects.requireNonNull(commands, "commands");
        this.commands = commands;
        this.end = null;
        this.kind = null;
        this.start = null;
    }

    /**
     * Creates options for `CommandSelectCommandsOptions` with positional values.
     */
    public CommandSelectCommandsOptions(List<StoryboardCommand> commands, Double end) {
        java.util.Objects.requireNonNull(commands, "commands");
        this.commands = commands;
        this.end = end;
        this.kind = null;
        this.start = null;
    }

    /**
     * Creates options for `CommandSelectCommandsOptions` with positional values.
     */
    public CommandSelectCommandsOptions(List<StoryboardCommand> commands, Double end, StoryboardCommandKind kind) {
        java.util.Objects.requireNonNull(commands, "commands");
        this.commands = commands;
        this.end = end;
        this.kind = kind;
        this.start = null;
    }

    /**
     * Creates options for `CommandSelectCommandsOptions` with positional values.
     */
    public CommandSelectCommandsOptions(List<StoryboardCommand> commands, Double end, StoryboardCommandKind kind, Double start) {
        java.util.Objects.requireNonNull(commands, "commands");
        this.commands = commands;
        this.end = end;
        this.kind = kind;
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
     * Builder for {@link CommandSelectCommandsOptions}.
     */
    public static final class Builder {
        private List<StoryboardCommand> commands;
        private Double end;
        private StoryboardCommandKind kind;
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
         * A command kind filter.
         */
        public Builder kind(StoryboardCommandKind value) {
            this.kind = value;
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
        public CommandSelectCommandsOptions build() {
            java.util.Objects.requireNonNull(commands, "commands");
            return new CommandSelectCommandsOptions(this);
        }
    }
}
