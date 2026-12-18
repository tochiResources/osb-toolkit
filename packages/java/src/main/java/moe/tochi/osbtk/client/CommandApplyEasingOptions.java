package moe.tochi.osbtk.client;

import moe.tochi.osbtk.model.CubicBezierEasing;
import moe.tochi.osbtk.model.Easing;
import moe.tochi.osbtk.model.EasingValue;
import moe.tochi.osbtk.model.OsbEasing;
import moe.tochi.osbtk.model.StoryboardCommand;
import moe.tochi.osbtk.model.StoryboardCommandKind;
import java.util.List;
import java.util.Map;

/**
 * Re-ease command spans using the requested easing function.
 */
public final class CommandApplyEasingOptions {
    /**
     * The input commands.
     */
    public final List<StoryboardCommand> commands;
    /**
     * The easing function.
     */
    public final EasingValue easing;
    /**
     * The command kind.
     */
    public final StoryboardCommandKind kind;
    /**
     * The sample count.
     */
    public final Integer samples;

    private CommandApplyEasingOptions(Builder builder) {
        this.commands = builder.commands;
        this.easing = builder.easing;
        this.kind = builder.kind;
        this.samples = builder.samples;
    }

    /**
     * Creates options for `CommandApplyEasingOptions` with positional values.
     */
    public CommandApplyEasingOptions(List<StoryboardCommand> commands, StoryboardCommandKind kind, EasingValue easing) {
        java.util.Objects.requireNonNull(commands, "commands");
        java.util.Objects.requireNonNull(kind, "kind");
        java.util.Objects.requireNonNull(easing, "easing");
        this.commands = commands;
        this.easing = easing;
        this.kind = kind;
        this.samples = null;
    }

    /**
     * Creates options for `CommandApplyEasingOptions` with positional values.
     */
    public CommandApplyEasingOptions(List<StoryboardCommand> commands, StoryboardCommandKind kind, EasingValue easing, Integer samples) {
        java.util.Objects.requireNonNull(commands, "commands");
        java.util.Objects.requireNonNull(kind, "kind");
        java.util.Objects.requireNonNull(easing, "easing");
        this.commands = commands;
        this.easing = easing;
        this.kind = kind;
        this.samples = samples;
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
     * Builder for {@link CommandApplyEasingOptions}.
     */
    public static final class Builder {
        private List<StoryboardCommand> commands;
        private EasingValue easing;
        private StoryboardCommandKind kind;
        private Integer samples;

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
         * The command kind.
         */
        public Builder kind(StoryboardCommandKind value) {
            this.kind = value;
            return this;
        }

        /**
         * The sample count.
         */
        public Builder samples(Integer value) {
            this.samples = value;
            return this;
        }

        /**
         * Builds the options.
         *
         * @return the built options
         */
        public CommandApplyEasingOptions build() {
            java.util.Objects.requireNonNull(commands, "commands");
            java.util.Objects.requireNonNull(easing, "easing");
            java.util.Objects.requireNonNull(kind, "kind");
            return new CommandApplyEasingOptions(this);
        }
    }
}
