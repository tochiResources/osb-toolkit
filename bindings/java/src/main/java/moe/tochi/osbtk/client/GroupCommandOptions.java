package moe.tochi.osbtk.client;

import moe.tochi.osbtk.model.CommandValue;
import moe.tochi.osbtk.model.CubicBezierEasing;
import moe.tochi.osbtk.model.Easing;
import moe.tochi.osbtk.model.ParameterType;
import java.util.List;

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
     * The end value (scalar, point or color).
     */
    public final Object end;
    /**
     * The command end time in milliseconds.
     */
    public final Double endTime;
    /**
     * A typed end value (preferred over the legacy raw `end` field).
     */
    public final CommandValue endValue;
    /**
     * The command kind (`move`, `moveX`, `moveY`, `scale`, `scaleVec`,
     * `rotate`, `fade`, `color`, `colorHsb`, `anchor`, `parameter`, `flipH`,
     * `flipV`, `additive`).
     */
    public final String kind;
    /**
     * The parameter kind for a `parameter` command.
     */
    public final ParameterType parameter;
    /**
     * The start value (scalar, point or color).
     */
    public final Object start;
    /**
     * The command start time in milliseconds.
     */
    public final Double startTime;
    /**
     * A typed start value (preferred over the legacy raw `start` field).
     */
    public final CommandValue startValue;

    private GroupCommandOptions(Builder builder) {
        this.cubicBezier = builder.cubicBezier;
        this.easing = builder.easing;
        this.end = builder.end;
        this.endTime = builder.endTime;
        this.endValue = builder.endValue;
        this.kind = builder.kind;
        this.parameter = builder.parameter;
        this.start = builder.start;
        this.startTime = builder.startTime;
        this.startValue = builder.startValue;
    }

    /**
     * Creates options for `GroupCommandOptions` with positional values.
     */
    public GroupCommandOptions(String kind, Double startTime, Double endTime, Easing easing) {
        java.util.Objects.requireNonNull(kind, "kind");
        java.util.Objects.requireNonNull(startTime, "startTime");
        java.util.Objects.requireNonNull(endTime, "endTime");
        java.util.Objects.requireNonNull(easing, "easing");
        this.cubicBezier = null;
        this.easing = easing;
        this.end = null;
        this.endTime = endTime;
        this.endValue = null;
        this.kind = kind;
        this.parameter = null;
        this.start = null;
        this.startTime = startTime;
        this.startValue = null;
    }

    /**
     * Creates options for `GroupCommandOptions` with positional values.
     */
    public GroupCommandOptions(String kind, Double startTime, Double endTime, Easing easing, Object start) {
        java.util.Objects.requireNonNull(kind, "kind");
        java.util.Objects.requireNonNull(startTime, "startTime");
        java.util.Objects.requireNonNull(endTime, "endTime");
        java.util.Objects.requireNonNull(easing, "easing");
        this.cubicBezier = null;
        this.easing = easing;
        this.end = null;
        this.endTime = endTime;
        this.endValue = null;
        this.kind = kind;
        this.parameter = null;
        this.start = start;
        this.startTime = startTime;
        this.startValue = null;
    }

    /**
     * Creates options for `GroupCommandOptions` with positional values.
     */
    public GroupCommandOptions(String kind, Double startTime, Double endTime, Easing easing, Object start, Object end) {
        java.util.Objects.requireNonNull(kind, "kind");
        java.util.Objects.requireNonNull(startTime, "startTime");
        java.util.Objects.requireNonNull(endTime, "endTime");
        java.util.Objects.requireNonNull(easing, "easing");
        this.cubicBezier = null;
        this.easing = easing;
        this.end = end;
        this.endTime = endTime;
        this.endValue = null;
        this.kind = kind;
        this.parameter = null;
        this.start = start;
        this.startTime = startTime;
        this.startValue = null;
    }

    /**
     * Creates options for `GroupCommandOptions` with positional values.
     */
    public GroupCommandOptions(String kind, Double startTime, Double endTime, Easing easing, Object start, Object end, ParameterType parameter) {
        java.util.Objects.requireNonNull(kind, "kind");
        java.util.Objects.requireNonNull(startTime, "startTime");
        java.util.Objects.requireNonNull(endTime, "endTime");
        java.util.Objects.requireNonNull(easing, "easing");
        this.cubicBezier = null;
        this.easing = easing;
        this.end = end;
        this.endTime = endTime;
        this.endValue = null;
        this.kind = kind;
        this.parameter = parameter;
        this.start = start;
        this.startTime = startTime;
        this.startValue = null;
    }

    /**
     * Creates options for `GroupCommandOptions` with positional values.
     */
    public GroupCommandOptions(String kind, Double startTime, Double endTime, Easing easing, Object start, Object end, ParameterType parameter, CubicBezierEasing cubicBezier) {
        java.util.Objects.requireNonNull(kind, "kind");
        java.util.Objects.requireNonNull(startTime, "startTime");
        java.util.Objects.requireNonNull(endTime, "endTime");
        java.util.Objects.requireNonNull(easing, "easing");
        this.cubicBezier = cubicBezier;
        this.easing = easing;
        this.end = end;
        this.endTime = endTime;
        this.endValue = null;
        this.kind = kind;
        this.parameter = parameter;
        this.start = start;
        this.startTime = startTime;
        this.startValue = null;
    }

    /**
     * Creates options for `GroupCommandOptions` with positional values.
     */
    public GroupCommandOptions(String kind, Double startTime, Double endTime, Easing easing, Object start, Object end, ParameterType parameter, CubicBezierEasing cubicBezier, CommandValue endValue) {
        java.util.Objects.requireNonNull(kind, "kind");
        java.util.Objects.requireNonNull(startTime, "startTime");
        java.util.Objects.requireNonNull(endTime, "endTime");
        java.util.Objects.requireNonNull(easing, "easing");
        this.cubicBezier = cubicBezier;
        this.easing = easing;
        this.end = end;
        this.endTime = endTime;
        this.endValue = endValue;
        this.kind = kind;
        this.parameter = parameter;
        this.start = start;
        this.startTime = startTime;
        this.startValue = null;
    }

    /**
     * Creates options for `GroupCommandOptions` with positional values.
     */
    public GroupCommandOptions(String kind, Double startTime, Double endTime, Easing easing, Object start, Object end, ParameterType parameter, CubicBezierEasing cubicBezier, CommandValue endValue, CommandValue startValue) {
        java.util.Objects.requireNonNull(kind, "kind");
        java.util.Objects.requireNonNull(startTime, "startTime");
        java.util.Objects.requireNonNull(endTime, "endTime");
        java.util.Objects.requireNonNull(easing, "easing");
        this.cubicBezier = cubicBezier;
        this.easing = easing;
        this.end = end;
        this.endTime = endTime;
        this.endValue = endValue;
        this.kind = kind;
        this.parameter = parameter;
        this.start = start;
        this.startTime = startTime;
        this.startValue = startValue;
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
        private Object end;
        private Double endTime;
        private CommandValue endValue;
        private String kind;
        private ParameterType parameter;
        private Object start;
        private Double startTime;
        private CommandValue startValue;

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
         * The end value (scalar, point or color).
         */
        public Builder end(Object value) {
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
         * A typed end value (preferred over the legacy raw `end` field).
         */
        public Builder endValue(CommandValue value) {
            this.endValue = value;
            return this;
        }

        /**
         * The command kind (`move`, `moveX`, `moveY`, `scale`, `scaleVec`,
         * `rotate`, `fade`, `color`, `colorHsb`, `anchor`, `parameter`, `flipH`,
         * `flipV`, `additive`).
         */
        public Builder kind(String value) {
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
         * The start value (scalar, point or color).
         */
        public Builder start(Object value) {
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
         * A typed start value (preferred over the legacy raw `start` field).
         */
        public Builder startValue(CommandValue value) {
            this.startValue = value;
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
