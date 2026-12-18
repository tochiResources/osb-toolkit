package moe.tochi.osbtk.client;

import moe.tochi.osbtk.model.StoryboardCommand;
import java.util.List;
import java.util.Map;

/**
 * Map scalar command values through a scale and offset transform.
 */
public final class CommandMapCommandsOptions {
    /**
     * The input commands.
     */
    public final List<StoryboardCommand> commands;
    /**
     * The value offset.
     */
    public final Double valueOffset;
    /**
     * The value scale.
     */
    public final Double valueScale;

    private CommandMapCommandsOptions(Builder builder) {
        this.commands = builder.commands;
        this.valueOffset = builder.valueOffset;
        this.valueScale = builder.valueScale;
    }

    /**
     * Creates options for `CommandMapCommandsOptions` with positional values.
     */
    public CommandMapCommandsOptions(List<StoryboardCommand> commands) {
        java.util.Objects.requireNonNull(commands, "commands");
        this.commands = commands;
        this.valueOffset = null;
        this.valueScale = null;
    }

    /**
     * Creates options for `CommandMapCommandsOptions` with positional values.
     */
    public CommandMapCommandsOptions(List<StoryboardCommand> commands, Double valueOffset) {
        java.util.Objects.requireNonNull(commands, "commands");
        this.commands = commands;
        this.valueOffset = valueOffset;
        this.valueScale = null;
    }

    /**
     * Creates options for `CommandMapCommandsOptions` with positional values.
     */
    public CommandMapCommandsOptions(List<StoryboardCommand> commands, Double valueOffset, Double valueScale) {
        java.util.Objects.requireNonNull(commands, "commands");
        this.commands = commands;
        this.valueOffset = valueOffset;
        this.valueScale = valueScale;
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
     * Builder for {@link CommandMapCommandsOptions}.
     */
    public static final class Builder {
        private List<StoryboardCommand> commands;
        private Double valueOffset;
        private Double valueScale;

        /**
         * The input commands.
         */
        public Builder commands(List<StoryboardCommand> value) {
            this.commands = value;
            return this;
        }

        /**
         * The value offset.
         */
        public Builder valueOffset(Double value) {
            this.valueOffset = value;
            return this;
        }

        /**
         * The value scale.
         */
        public Builder valueScale(Double value) {
            this.valueScale = value;
            return this;
        }

        /**
         * Builds the options.
         *
         * @return the built options
         */
        public CommandMapCommandsOptions build() {
            java.util.Objects.requireNonNull(commands, "commands");
            return new CommandMapCommandsOptions(this);
        }
    }
}
