package moe.tochi.osbtk.client;

import moe.tochi.osbtk.model.CubicBezierEasing;
import moe.tochi.osbtk.model.Easing;
import moe.tochi.osbtk.model.EasingValue;
import moe.tochi.osbtk.model.OsbEasing;
import moe.tochi.osbtk.model.StoryboardCommand;
import java.util.List;
import java.util.Map;

/**
 * Set the easing function on every command in the set.
 */
public final class CommandSetEasingOptions {
    /**
     * The input commands.
     */
    public final List<StoryboardCommand> commands;
    /**
     * The easing function.
     */
    public final EasingValue easing;

    private CommandSetEasingOptions(Builder builder) {
        this.commands = builder.commands;
        this.easing = builder.easing;
    }

    /**
     * Creates options for `CommandSetEasingOptions` with positional values.
     */
    public CommandSetEasingOptions(List<StoryboardCommand> commands, EasingValue easing) {
        java.util.Objects.requireNonNull(commands, "commands");
        java.util.Objects.requireNonNull(easing, "easing");
        this.commands = commands;
        this.easing = easing;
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
     * Builder for {@link CommandSetEasingOptions}.
     */
    public static final class Builder {
        private List<StoryboardCommand> commands;
        private EasingValue easing;

        /**
         * The input commands.
         */
        public Builder commands(List<StoryboardCommand> value) {
            this.commands = value;
            return this;
        }

        /**
         * The easing function.
         */
        public Builder easing(EasingValue value) {
            this.easing = value;
            return this;
        }

        /**
         * The easing function.
         */
        public Builder easing(OsbEasing value) {
            this.easing = new EasingValue(value);
            return this;
        }

        /**
         * The easing function.
         */
        public Builder easing(CubicBezierEasing value) {
            this.easing = new EasingValue(value);
            return this;
        }

        /**
         * The easing function.
         */
        public Builder easing(Easing value) {
            this.easing = new EasingValue(value);
            return this;
        }

        /**
         * Builds the options.
         *
         * @return the built options
         */
        public CommandSetEasingOptions build() {
            java.util.Objects.requireNonNull(commands, "commands");
            java.util.Objects.requireNonNull(easing, "easing");
            return new CommandSetEasingOptions(this);
        }
    }
}
