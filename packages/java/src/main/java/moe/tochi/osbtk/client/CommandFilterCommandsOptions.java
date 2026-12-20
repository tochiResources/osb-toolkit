package moe.tochi.osbtk.client;

import moe.tochi.osbtk.model.StoryboardCommand;
import moe.tochi.osbtk.model.StoryboardCommandKind;
import java.util.List;
import java.util.Map;

/**
 * Keep only commands matching the kind or time range.
 */
public final class CommandFilterCommandsOptions {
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

    private CommandFilterCommandsOptions(Builder builder) {
        this.commands = builder.commands;
        this.end = builder.end;
        this.kind = builder.kind;
        this.start = builder.start;
    }

    /**
     * Creates options for `CommandFilterCommandsOptions` with positional values.
     */
    public CommandFilterCommandsOptions(List<StoryboardCommand> commands) {
        java.util.Objects.requireNonNull(commands, "commands");
        this.commands = commands;
        this.end = null;
        this.kind = null;
        this.start = null;
    }

    /**
     * Creates options for `CommandFilterCommandsOptions` with positional values.
     */
    public CommandFilterCommandsOptions(List<StoryboardCommand> commands, Double end) {
        java.util.Objects.requireNonNull(commands, "commands");
        this.commands = commands;
        this.end = end;
        this.kind = null;
        this.start = null;
    }

    /**
     * Creates options for `CommandFilterCommandsOptions` with positional values.
     */
    public CommandFilterCommandsOptions(List<StoryboardCommand> commands, Double end, StoryboardCommandKind kind) {
        java.util.Objects.requireNonNull(commands, "commands");
        this.commands = commands;
        this.end = end;
        this.kind = kind;
        this.start = null;
    }

    /**
     * Creates options for `CommandFilterCommandsOptions` with positional values.
     */
    public CommandFilterCommandsOptions(List<StoryboardCommand> commands, Double end, StoryboardCommandKind kind, Double start) {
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
     * Builder for {@link CommandFilterCommandsOptions}.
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
        public CommandFilterCommandsOptions build() {
            java.util.Objects.requireNonNull(commands, "commands");
            return new CommandFilterCommandsOptions(this);
        }
    }
}
