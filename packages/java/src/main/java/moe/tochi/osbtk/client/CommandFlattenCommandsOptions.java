package moe.tochi.osbtk.client;

import moe.tochi.osbtk.model.FlattenMode;
import moe.tochi.osbtk.model.StoryboardCommand;
import moe.tochi.osbtk.model.StoryboardCommandKind;
import java.util.List;
import java.util.Map;

/**
 * Collapse commands to a single constant span using the chosen flatten mode.
 */
public final class CommandFlattenCommandsOptions {
    /**
     * The input commands.
     */
    public final List<StoryboardCommand> commands;
    /**
     * A command kind filter.
     */
    public final StoryboardCommandKind kind;
    /**
     * The flatten mode.
     */
    public final FlattenMode mode;
    /**
     * The constant value when `mode` is `value`.
     */
    public final Double value;

    private CommandFlattenCommandsOptions(Builder builder) {
        this.commands = builder.commands;
        this.kind = builder.kind;
        this.mode = builder.mode;
        this.value = builder.value;
    }

    /**
     * Creates options for `CommandFlattenCommandsOptions` with positional values.
     */
    public CommandFlattenCommandsOptions(List<StoryboardCommand> commands) {
        java.util.Objects.requireNonNull(commands, "commands");
        this.commands = commands;
        this.kind = null;
        this.mode = null;
        this.value = null;
    }

    /**
     * Creates options for `CommandFlattenCommandsOptions` with positional values.
     */
    public CommandFlattenCommandsOptions(List<StoryboardCommand> commands, StoryboardCommandKind kind) {
        java.util.Objects.requireNonNull(commands, "commands");
        this.commands = commands;
        this.kind = kind;
        this.mode = null;
        this.value = null;
    }

    /**
     * Creates options for `CommandFlattenCommandsOptions` with positional values.
     */
    public CommandFlattenCommandsOptions(List<StoryboardCommand> commands, StoryboardCommandKind kind, FlattenMode mode) {
        java.util.Objects.requireNonNull(commands, "commands");
        this.commands = commands;
        this.kind = kind;
        this.mode = mode;
        this.value = null;
    }

    /**
     * Creates options for `CommandFlattenCommandsOptions` with positional values.
     */
    public CommandFlattenCommandsOptions(List<StoryboardCommand> commands, StoryboardCommandKind kind, FlattenMode mode, Double value) {
        java.util.Objects.requireNonNull(commands, "commands");
        this.commands = commands;
        this.kind = kind;
        this.mode = mode;
        this.value = value;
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
     * Builder for {@link CommandFlattenCommandsOptions}.
     */
    public static final class Builder {
        private List<StoryboardCommand> commands;
        private StoryboardCommandKind kind;
        private FlattenMode mode;
        private Double value;

        /**
         * The input commands.
         */
        public Builder commands(List<StoryboardCommand> value) {
            this.commands = value;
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
         * The flatten mode.
         */
        public Builder mode(FlattenMode value) {
            this.mode = value;
            return this;
        }

        /**
         * The constant value when `mode` is `value`.
         */
        public Builder value(Double value) {
            this.value = value;
            return this;
        }

        /**
         * Builds the options.
         *
         * @return the built options
         */
        public CommandFlattenCommandsOptions build() {
            java.util.Objects.requireNonNull(commands, "commands");
            return new CommandFlattenCommandsOptions(this);
        }
    }
}
