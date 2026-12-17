package moe.tochi.osbtk.client;

import moe.tochi.osbtk.model.CommandRequestKind;
import moe.tochi.osbtk.model.CommandValue;
import moe.tochi.osbtk.model.CubicBezierEasing;
import moe.tochi.osbtk.model.Easing;
import moe.tochi.osbtk.model.ParameterType;
import java.util.List;
import java.util.Map;

/**
 * Append a transform command to a group.
 */
public final class GroupCommandOptions {
    /**
     * An optional CSS-style cubic-bezier custom easing.
     */
    public final CubicBezierEasing cubicBezier;
    /**
     * The easing function.
     */
    public final Easing easing;
    /**
     * The typed end value (scalar, point, color or parameter).
     */
    public final CommandValue end;
    /**
     * The command end time in milliseconds.
     */
    public final Double endTime;
    /**
     * The command kind.
     */
    public final CommandRequestKind kind;
    /**
     * The parameter kind for a `parameter` command.
     */
    public final ParameterType parameter;
    /**
     * The typed start value (scalar, point, color or parameter).
     */
    public final CommandValue start;
    /**
     * The command start time in milliseconds.
     */
    public final Double startTime;

    private GroupCommandOptions(Builder builder) {
        this.cubicBezier = builder.cubicBezier;
        this.easing = builder.easing;
        this.end = builder.end;
        this.endTime = builder.endTime;
        this.kind = builder.kind;
        this.parameter = builder.parameter;
        this.start = builder.start;
        this.startTime = builder.startTime;
    }

    /**
     * Creates options for `GroupCommandOptions` with positional values.
     */
    public GroupCommandOptions(CommandRequestKind kind, Double startTime, Double endTime, Easing easing) {
        java.util.Objects.requireNonNull(kind, "kind");
        java.util.Objects.requireNonNull(startTime, "startTime");
        java.util.Objects.requireNonNull(endTime, "endTime");
        java.util.Objects.requireNonNull(easing, "easing");
        this.cubicBezier = null;
        this.easing = easing;
        this.end = null;
        this.endTime = endTime;
        this.kind = kind;
        this.parameter = null;
        this.start = null;
        this.startTime = startTime;
    }

    /**
     * Creates options for `GroupCommandOptions` with positional values.
     */
    public GroupCommandOptions(CommandRequestKind kind, Double startTime, Double endTime, Easing easing, CommandValue start) {
        java.util.Objects.requireNonNull(kind, "kind");
        java.util.Objects.requireNonNull(startTime, "startTime");
        java.util.Objects.requireNonNull(endTime, "endTime");
        java.util.Objects.requireNonNull(easing, "easing");
        this.cubicBezier = null;
        this.easing = easing;
        this.end = null;
        this.endTime = endTime;
        this.kind = kind;
        this.parameter = null;
        this.start = start;
        this.startTime = startTime;
    }

    /**
     * Creates options for `GroupCommandOptions` with positional values.
     */
    public GroupCommandOptions(CommandRequestKind kind, Double startTime, Double endTime, Easing easing, CommandValue start, CommandValue end) {
        java.util.Objects.requireNonNull(kind, "kind");
        java.util.Objects.requireNonNull(startTime, "startTime");
        java.util.Objects.requireNonNull(endTime, "endTime");
        java.util.Objects.requireNonNull(easing, "easing");
        this.cubicBezier = null;
        this.easing = easing;
        this.end = end;
        this.endTime = endTime;
        this.kind = kind;
        this.parameter = null;
        this.start = start;
        this.startTime = startTime;
    }

    /**
     * Creates options for `GroupCommandOptions` with positional values.
     */
    public GroupCommandOptions(CommandRequestKind kind, Double startTime, Double endTime, Easing easing, CommandValue start, CommandValue end, ParameterType parameter) {
        java.util.Objects.requireNonNull(kind, "kind");
        java.util.Objects.requireNonNull(startTime, "startTime");
        java.util.Objects.requireNonNull(endTime, "endTime");
        java.util.Objects.requireNonNull(easing, "easing");
        this.cubicBezier = null;
        this.easing = easing;
        this.end = end;
        this.endTime = endTime;
        this.kind = kind;
        this.parameter = parameter;
        this.start = start;
        this.startTime = startTime;
    }

    /**
     * Creates options for `GroupCommandOptions` with positional values.
     */
    public GroupCommandOptions(CommandRequestKind kind, Double startTime, Double endTime, Easing easing, CommandValue start, CommandValue end, ParameterType parameter, CubicBezierEasing cubicBezier) {
        java.util.Objects.requireNonNull(kind, "kind");
        java.util.Objects.requireNonNull(startTime, "startTime");
        java.util.Objects.requireNonNull(endTime, "endTime");
        java.util.Objects.requireNonNull(easing, "easing");
        this.cubicBezier = cubicBezier;
        this.easing = easing;
        this.end = end;
        this.endTime = endTime;
        this.kind = kind;
        this.parameter = parameter;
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
     * Builder for {@link GroupCommandOptions}.
     */
    public static final class Builder {
        private CubicBezierEasing cubicBezier;
        private Easing easing;
        private CommandValue end;
        private Double endTime;
        private CommandRequestKind kind;
        private ParameterType parameter;
        private CommandValue start;
        private Double startTime;

        /**
         * An optional CSS-style cubic-bezier custom easing.
         */
        public Builder cubicBezier(CubicBezierEasing value) {
            this.cubicBezier = value;
            return this;
        }

        /**
         * The easing function.
         */
        public Builder easing(Easing value) {
            this.easing = value;
            return this;
        }

        /**
         * The typed end value (scalar, point, color or parameter).
         */
        public Builder end(CommandValue value) {
            this.end = value;
            return this;
        }

        /**
         * The command end time in milliseconds.
         */
        public Builder endTime(Double value) {
            this.endTime = value;
            return this;
        }

        /**
         * The command kind.
         */
        public Builder kind(CommandRequestKind value) {
            this.kind = value;
            return this;
        }

        /**
         * The parameter kind for a `parameter` command.
         */
        public Builder parameter(ParameterType value) {
            this.parameter = value;
            return this;
        }

        /**
         * The typed start value (scalar, point, color or parameter).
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
        public GroupCommandOptions build() {
            java.util.Objects.requireNonNull(easing, "easing");
            java.util.Objects.requireNonNull(endTime, "endTime");
            java.util.Objects.requireNonNull(kind, "kind");
            java.util.Objects.requireNonNull(startTime, "startTime");
            return new GroupCommandOptions(this);
        }
    }
}
