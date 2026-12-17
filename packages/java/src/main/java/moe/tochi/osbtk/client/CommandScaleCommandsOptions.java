package moe.tochi.osbtk.client;

import moe.tochi.osbtk.model.StoryboardCommand;
import java.util.List;
import java.util.Map;

/**
 * Scale command times about an anchor by a factor.
 */
public final class CommandScaleCommandsOptions {
    /**
     * The scaling anchor time.
     */
    public final Double anchor;
    /**
     * The input commands.
     */
    public final List<StoryboardCommand> commands;
    /**
     * The scaling factor.
     */
    public final Double factor;

    private CommandScaleCommandsOptions(Builder builder) {
        this.anchor = builder.anchor;
        this.commands = builder.commands;
        this.factor = builder.factor;
    }

    /**
     * Creates options for `CommandScaleCommandsOptions` with positional values.
     */
    public CommandScaleCommandsOptions(List<StoryboardCommand> commands, Double factor) {
        java.util.Objects.requireNonNull(commands, "commands");
        java.util.Objects.requireNonNull(factor, "factor");
        this.anchor = null;
        this.commands = commands;
        this.factor = factor;
    }

    /**
     * Creates options for `CommandScaleCommandsOptions` with positional values.
     */
    public CommandScaleCommandsOptions(List<StoryboardCommand> commands, Double factor, Double anchor) {
        java.util.Objects.requireNonNull(commands, "commands");
        java.util.Objects.requireNonNull(factor, "factor");
        this.anchor = anchor;
        this.commands = commands;
        this.factor = factor;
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
     * Builder for {@link CommandScaleCommandsOptions}.
     */
    public static final class Builder {
        private Double anchor;
        private List<StoryboardCommand> commands;
        private Double factor;

        /**
         * The scaling anchor time.
         */
        public Builder anchor(Double value) {
            this.anchor = value;
            return this;
        }

        /**
         * The input commands.
         */
        public Builder commands(List<StoryboardCommand> value) {
            this.commands = value;
            return this;
        }

        /**
         * The scaling factor.
         */
        public Builder factor(Double value) {
            this.factor = value;
            return this;
        }

        /**
         * Builds the options.
         *
         * @return the built options
         */
        public CommandScaleCommandsOptions build() {
            java.util.Objects.requireNonNull(commands, "commands");
            java.util.Objects.requireNonNull(factor, "factor");
            return new CommandScaleCommandsOptions(this);
        }
    }
}
