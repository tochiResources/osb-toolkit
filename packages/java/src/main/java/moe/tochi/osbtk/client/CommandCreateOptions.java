package moe.tochi.osbtk.client;

import moe.tochi.osbtk.model.CommandValue;
import moe.tochi.osbtk.model.CubicBezierEasing;
import moe.tochi.osbtk.model.Easing;
import moe.tochi.osbtk.model.EasingValue;
import moe.tochi.osbtk.model.OsbEasing;
import moe.tochi.osbtk.model.StoryboardCommandKind;
import java.util.List;
import java.util.Map;

/**
 * A request to build a command of any kind from typed endpoint values.
 */
public final class CommandCreateOptions {
    /**
     * The easing function.
     */
    public final EasingValue easing;
    /**
     * The value at the end time; defaults to `start`.
     */
    public final CommandValue end;
    /**
     * The command end time in milliseconds; defaults to `startTime`.
     */
    public final Double endTime;
    /**
     * The command kind.
     */
    public final StoryboardCommandKind kind;
    /**
     * The value at the start time.
     */
    public final CommandValue start;
    /**
     * The command start time in milliseconds.
     */
    public final Double startTime;

    private CommandCreateOptions(Builder builder) {
        this.easing = builder.easing;
        this.end = builder.end;
        this.endTime = builder.endTime;
        this.kind = builder.kind;
        this.start = builder.start;
        this.startTime = builder.startTime;
    }

    /**
     * Creates options for `CommandCreateOptions` with positional values.
     */
    public CommandCreateOptions(StoryboardCommandKind kind, Double startTime, CommandValue start) {
        java.util.Objects.requireNonNull(kind, "kind");
        java.util.Objects.requireNonNull(startTime, "startTime");
        java.util.Objects.requireNonNull(start, "start");
        this.easing = null;
        this.end = null;
        this.endTime = null;
        this.kind = kind;
        this.start = start;
        this.startTime = startTime;
    }

    /**
     * Creates options for `CommandCreateOptions` with positional values.
     */
    public CommandCreateOptions(StoryboardCommandKind kind, Double startTime, CommandValue start, EasingValue easing) {
        java.util.Objects.requireNonNull(kind, "kind");
        java.util.Objects.requireNonNull(startTime, "startTime");
        java.util.Objects.requireNonNull(start, "start");
        this.easing = easing;
        this.end = null;
        this.endTime = null;
        this.kind = kind;
        this.start = start;
        this.startTime = startTime;
    }

    /**
     * Creates options for `CommandCreateOptions` with positional values.
     */
    public CommandCreateOptions(StoryboardCommandKind kind, Double startTime, CommandValue start, EasingValue easing, CommandValue end) {
        java.util.Objects.requireNonNull(kind, "kind");
        java.util.Objects.requireNonNull(startTime, "startTime");
        java.util.Objects.requireNonNull(start, "start");
        this.easing = easing;
        this.end = end;
        this.endTime = null;
        this.kind = kind;
        this.start = start;
        this.startTime = startTime;
    }

    /**
     * Creates options for `CommandCreateOptions` with positional values.
     */
    public CommandCreateOptions(StoryboardCommandKind kind, Double startTime, CommandValue start, EasingValue easing, CommandValue end, Double endTime) {
        java.util.Objects.requireNonNull(kind, "kind");
        java.util.Objects.requireNonNull(startTime, "startTime");
        java.util.Objects.requireNonNull(start, "start");
        this.easing = easing;
        this.end = end;
        this.endTime = endTime;
        this.kind = kind;
        this.start = start;
        this.startTime = startTime;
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
     * Builder for {@link CommandCreateOptions}.
     */
    public static final class Builder {
        private EasingValue easing;
        private CommandValue end;
        private Double endTime;
        private StoryboardCommandKind kind;
        private CommandValue start;
        private Double startTime;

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
         * The value at the end time; defaults to `start`.
         */
        public Builder end(CommandValue value) {
            this.end = value;
            return this;
        }

        /**
         * The command end time in milliseconds; defaults to `startTime`.
         */
        public Builder endTime(Double value) {
            this.endTime = value;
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
         * The value at the start time.
         */
        public Builder start(CommandValue value) {
            this.start = value;
            return this;
        }

        /**
         * The command start time in milliseconds.
         */
        public Builder startTime(Double value) {
            this.startTime = value;
            return this;
        }

        /**
         * Builds the options.
         *
         * @return the built options
         */
        public CommandCreateOptions build() {
            java.util.Objects.requireNonNull(kind, "kind");
            java.util.Objects.requireNonNull(start, "start");
            java.util.Objects.requireNonNull(startTime, "startTime");
            return new CommandCreateOptions(this);
        }
    }
}
