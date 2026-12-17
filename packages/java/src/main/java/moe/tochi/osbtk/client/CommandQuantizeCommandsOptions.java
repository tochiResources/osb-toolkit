package moe.tochi.osbtk.client;

import moe.tochi.osbtk.model.StoryboardCommand;
import java.util.List;
import java.util.Map;

/**
 * Round command times and scalar values to the requested steps.
 */
public final class CommandQuantizeCommandsOptions {
    /**
     * The input commands.
     */
    public final List<StoryboardCommand> commands;
    /**
     * The time quantization step.
     */
    public final Double timeStep;
    /**
     * The value quantization step.
     */
    public final Double valueStep;

    private CommandQuantizeCommandsOptions(Builder builder) {
        this.commands = builder.commands;
        this.timeStep = builder.timeStep;
        this.valueStep = builder.valueStep;
    }

    /**
     * Creates options for `CommandQuantizeCommandsOptions` with positional values.
     */
    public CommandQuantizeCommandsOptions(List<StoryboardCommand> commands) {
        java.util.Objects.requireNonNull(commands, "commands");
        this.commands = commands;
        this.timeStep = null;
        this.valueStep = null;
    }

    /**
     * Creates options for `CommandQuantizeCommandsOptions` with positional values.
     */
    public CommandQuantizeCommandsOptions(List<StoryboardCommand> commands, Double timeStep) {
        java.util.Objects.requireNonNull(commands, "commands");
        this.commands = commands;
        this.timeStep = timeStep;
        this.valueStep = null;
    }

    /**
     * Creates options for `CommandQuantizeCommandsOptions` with positional values.
     */
    public CommandQuantizeCommandsOptions(List<StoryboardCommand> commands, Double timeStep, Double valueStep) {
        java.util.Objects.requireNonNull(commands, "commands");
        this.commands = commands;
        this.timeStep = timeStep;
        this.valueStep = valueStep;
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
     * Builder for {@link CommandQuantizeCommandsOptions}.
     */
    public static final class Builder {
        private List<StoryboardCommand> commands;
        private Double timeStep;
        private Double valueStep;

        /**
         * The input commands.
         */
        public Builder commands(List<StoryboardCommand> value) {
            this.commands = value;
            return this;
        }

        /**
         * The time quantization step.
         */
        public Builder timeStep(Double value) {
            this.timeStep = value;
            return this;
        }

        /**
         * The value quantization step.
         */
        public Builder valueStep(Double value) {
            this.valueStep = value;
            return this;
        }

        /**
         * Builds the options.
         *
         * @return the built options
         */
        public CommandQuantizeCommandsOptions build() {
            java.util.Objects.requireNonNull(commands, "commands");
            return new CommandQuantizeCommandsOptions(this);
        }
    }
}
