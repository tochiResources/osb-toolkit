package moe.tochi.osbtk.client;

import moe.tochi.osbtk.model.StoryboardCommand;
import moe.tochi.osbtk.model.StoryboardCommandKind;
import java.util.List;

/**
 * A `Command.flattenCommands` request.
 */
public final class CommandFlattenCommandsOptions {
    /**
     * The input commands.
     */
    public final List<StoryboardCommand> commands;
    /**
     * The `kind` value.
     */
    public final StoryboardCommandKind kind;
    /**
     * The flatten mode.
     */
    public final String mode;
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
        private String mode;
        private Double value;

        /**
         * The input commands.
         */
        public Builder commands(List<StoryboardCommand> value) {
            this.commands = value;
            return this;
        }

        /**
         * The `kind` value.
         */
        public Builder kind(StoryboardCommandKind value) {
            this.kind = value;
            return this;
        }

        /**
         * The flatten mode.
         */
        public Builder mode(String value) {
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
