package moe.tochi.osbtk.client;

import moe.tochi.osbtk.model.StoryboardCommand;
import moe.tochi.osbtk.model.StoryboardCommandKind;
import java.util.List;
import java.util.Map;

/**
 * Re-ease command spans using a cubic-bezier control curve.
 */
public final class CommandApplyBezierOptions {
    /**
     * The input commands.
     */
    public final List<StoryboardCommand> commands;
    /**
     * The command kind.
     */
    public final StoryboardCommandKind kind;
    /**
     * The sample count.
     */
    public final Integer samples;
    /**
     * The cubic-bezier x1 control point.
     */
    public final Double x1;
    /**
     * The cubic-bezier x2 control point.
     */
    public final Double x2;
    /**
     * The cubic-bezier y1 control point.
     */
    public final Double y1;
    /**
     * The cubic-bezier y2 control point.
     */
    public final Double y2;

    private CommandApplyBezierOptions(Builder builder) {
        this.commands = builder.commands;
        this.kind = builder.kind;
        this.samples = builder.samples;
        this.x1 = builder.x1;
        this.x2 = builder.x2;
        this.y1 = builder.y1;
        this.y2 = builder.y2;
    }

    /**
     * Creates options for `CommandApplyBezierOptions` with positional values.
     */
    public CommandApplyBezierOptions(List<StoryboardCommand> commands, StoryboardCommandKind kind, Double x1, Double x2, Double y1, Double y2) {
        java.util.Objects.requireNonNull(commands, "commands");
        java.util.Objects.requireNonNull(kind, "kind");
        java.util.Objects.requireNonNull(x1, "x1");
        java.util.Objects.requireNonNull(x2, "x2");
        java.util.Objects.requireNonNull(y1, "y1");
        java.util.Objects.requireNonNull(y2, "y2");
        this.commands = commands;
        this.kind = kind;
        this.samples = null;
        this.x1 = x1;
        this.x2 = x2;
        this.y1 = y1;
        this.y2 = y2;
    }

    /**
     * Creates options for `CommandApplyBezierOptions` with positional values.
     */
    public CommandApplyBezierOptions(List<StoryboardCommand> commands, StoryboardCommandKind kind, Double x1, Double x2, Double y1, Double y2, Integer samples) {
        java.util.Objects.requireNonNull(commands, "commands");
        java.util.Objects.requireNonNull(kind, "kind");
        java.util.Objects.requireNonNull(x1, "x1");
        java.util.Objects.requireNonNull(x2, "x2");
        java.util.Objects.requireNonNull(y1, "y1");
        java.util.Objects.requireNonNull(y2, "y2");
        this.commands = commands;
        this.kind = kind;
        this.samples = samples;
        this.x1 = x1;
        this.x2 = x2;
        this.y1 = y1;
        this.y2 = y2;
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
     * Builder for {@link CommandApplyBezierOptions}.
     */
    public static final class Builder {
        private List<StoryboardCommand> commands;
        private StoryboardCommandKind kind;
        private Integer samples;
        private Double x1;
        private Double x2;
        private Double y1;
        private Double y2;

        /**
         * The input commands.
         */
        public Builder commands(List<StoryboardCommand> value) {
            this.commands = value;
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
         * The cubic-bezier x1 control point.
         */
        public Builder x1(Double value) {
            this.x1 = value;
            return this;
        }

        /**
         * The cubic-bezier x2 control point.
         */
        public Builder x2(Double value) {
            this.x2 = value;
            return this;
        }

        /**
         * The cubic-bezier y1 control point.
         */
        public Builder y1(Double value) {
            this.y1 = value;
            return this;
        }

        /**
         * The cubic-bezier y2 control point.
         */
        public Builder y2(Double value) {
            this.y2 = value;
            return this;
        }

        /**
         * Builds the options.
         *
         * @return the built options
         */
        public CommandApplyBezierOptions build() {
            java.util.Objects.requireNonNull(commands, "commands");
            java.util.Objects.requireNonNull(kind, "kind");
            java.util.Objects.requireNonNull(x1, "x1");
            java.util.Objects.requireNonNull(x2, "x2");
            java.util.Objects.requireNonNull(y1, "y1");
            java.util.Objects.requireNonNull(y2, "y2");
            return new CommandApplyBezierOptions(this);
        }
    }
}
