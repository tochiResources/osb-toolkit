package moe.tochi.osbtk.client;

import moe.tochi.osbtk.model.StoryboardCommand;
import java.util.List;
import java.util.Map;

/**
 * Add seeded jitter to command endpoint values within a range.
 */
public final class CommandRandomizeCommandsOptions {
    /**
     * The input commands.
     */
    public final List<StoryboardCommand> commands;
    /**
     * The randomization maximum.
     */
    public final Double max;
    /**
     * The randomization minimum.
     */
    public final Double min;
    /**
     * The deterministic randomization seed.
     */
    public final Long seed;

    private CommandRandomizeCommandsOptions(Builder builder) {
        this.commands = builder.commands;
        this.max = builder.max;
        this.min = builder.min;
        this.seed = builder.seed;
    }

    /**
     * Creates options for `CommandRandomizeCommandsOptions` with positional values.
     */
    public CommandRandomizeCommandsOptions(List<StoryboardCommand> commands) {
        java.util.Objects.requireNonNull(commands, "commands");
        this.commands = commands;
        this.max = null;
        this.min = null;
        this.seed = null;
    }

    /**
     * Creates options for `CommandRandomizeCommandsOptions` with positional values.
     */
    public CommandRandomizeCommandsOptions(List<StoryboardCommand> commands, Double max) {
        java.util.Objects.requireNonNull(commands, "commands");
        this.commands = commands;
        this.max = max;
        this.min = null;
        this.seed = null;
    }

    /**
     * Creates options for `CommandRandomizeCommandsOptions` with positional values.
     */
    public CommandRandomizeCommandsOptions(List<StoryboardCommand> commands, Double max, Double min) {
        java.util.Objects.requireNonNull(commands, "commands");
        this.commands = commands;
        this.max = max;
        this.min = min;
        this.seed = null;
    }

    /**
     * Creates options for `CommandRandomizeCommandsOptions` with positional values.
     */
    public CommandRandomizeCommandsOptions(List<StoryboardCommand> commands, Double max, Double min, Long seed) {
        java.util.Objects.requireNonNull(commands, "commands");
        this.commands = commands;
        this.max = max;
        this.min = min;
        this.seed = seed;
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
     * Builder for {@link CommandRandomizeCommandsOptions}.
     */
    public static final class Builder {
        private List<StoryboardCommand> commands;
        private Double max;
        private Double min;
        private Long seed;

        /**
         * The input commands.
         */
        public Builder commands(List<StoryboardCommand> value) {
            this.commands = value;
            return this;
        }

        /**
         * The randomization maximum.
         */
        public Builder max(Double value) {
            this.max = value;
            return this;
        }

        /**
         * The randomization minimum.
         */
        public Builder min(Double value) {
            this.min = value;
            return this;
        }

        /**
         * The deterministic randomization seed.
         */
        public Builder seed(Long value) {
            this.seed = value;
            return this;
        }

        /**
         * Builds the options.
         *
         * @return the built options
         */
        public CommandRandomizeCommandsOptions build() {
            java.util.Objects.requireNonNull(commands, "commands");
            return new CommandRandomizeCommandsOptions(this);
        }
    }
}
