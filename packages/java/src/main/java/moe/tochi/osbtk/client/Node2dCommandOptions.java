package moe.tochi.osbtk.client;

import moe.tochi.osbtk.model.CommandValue;
import moe.tochi.osbtk.model.CubicBezierEasing;
import moe.tochi.osbtk.model.Easing;
import moe.tochi.osbtk.model.ParameterType;
import moe.tochi.osbtk.model.StoryboardCommandKind;
import java.util.List;
import java.util.Map;

/**
 * A 2D node command request (also used by scene-embedded nodes).
 */
public final class Node2dCommandOptions {
    /**
     * An optional cubic-bezier easing.
     */
    public final CubicBezierEasing cubicBezier;
    /**
     * The easing function.
     */
    public final Easing easing;
    /**
     * The command's end value payload.
     */
    public final CommandValue end;
    /**
     * The command end time in milliseconds.
     */
    public final Double endTime;
    /**
     * The command kind.
     */
    public final StoryboardCommandKind kind;
    /**
     * The parameter kind for a parameter command.
     */
    public final ParameterType parameter;
    /**
     * The command's start value payload.
     */
    public final CommandValue start;
    /**
     * The command start time in milliseconds.
     */
    public final Double startTime;

    private Node2dCommandOptions(Builder builder) {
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
     * Creates options for `Node2dCommandOptions` with positional values.
     */
    public Node2dCommandOptions() {
        this.cubicBezier = null;
        this.easing = null;
        this.end = null;
        this.endTime = null;
        this.kind = null;
        this.parameter = null;
        this.start = null;
        this.startTime = null;
    }

    /**
     * Creates options for `Node2dCommandOptions` with positional values.
     */
    public Node2dCommandOptions(CubicBezierEasing cubicBezier) {
        this.cubicBezier = cubicBezier;
        this.easing = null;
        this.end = null;
        this.endTime = null;
        this.kind = null;
        this.parameter = null;
        this.start = null;
        this.startTime = null;
    }

    /**
     * Creates options for `Node2dCommandOptions` with positional values.
     */
    public Node2dCommandOptions(CubicBezierEasing cubicBezier, Easing easing) {
        this.cubicBezier = cubicBezier;
        this.easing = easing;
        this.end = null;
        this.endTime = null;
        this.kind = null;
        this.parameter = null;
        this.start = null;
        this.startTime = null;
    }

    /**
     * Creates options for `Node2dCommandOptions` with positional values.
     */
    public Node2dCommandOptions(CubicBezierEasing cubicBezier, Easing easing, CommandValue end) {
        this.cubicBezier = cubicBezier;
        this.easing = easing;
        this.end = end;
        this.endTime = null;
        this.kind = null;
        this.parameter = null;
        this.start = null;
        this.startTime = null;
    }

    /**
     * Creates options for `Node2dCommandOptions` with positional values.
     */
    public Node2dCommandOptions(CubicBezierEasing cubicBezier, Easing easing, CommandValue end, Double endTime) {
        this.cubicBezier = cubicBezier;
        this.easing = easing;
        this.end = end;
        this.endTime = endTime;
        this.kind = null;
        this.parameter = null;
        this.start = null;
        this.startTime = null;
    }

    /**
     * Creates options for `Node2dCommandOptions` with positional values.
     */
    public Node2dCommandOptions(CubicBezierEasing cubicBezier, Easing easing, CommandValue end, Double endTime, StoryboardCommandKind kind) {
        this.cubicBezier = cubicBezier;
        this.easing = easing;
        this.end = end;
        this.endTime = endTime;
        this.kind = kind;
        this.parameter = null;
        this.start = null;
        this.startTime = null;
    }

    /**
     * Creates options for `Node2dCommandOptions` with positional values.
     */
    public Node2dCommandOptions(CubicBezierEasing cubicBezier, Easing easing, CommandValue end, Double endTime, StoryboardCommandKind kind, ParameterType parameter) {
        this.cubicBezier = cubicBezier;
        this.easing = easing;
        this.end = end;
        this.endTime = endTime;
        this.kind = kind;
        this.parameter = parameter;
        this.start = null;
        this.startTime = null;
    }

    /**
     * Creates options for `Node2dCommandOptions` with positional values.
     */
    public Node2dCommandOptions(CubicBezierEasing cubicBezier, Easing easing, CommandValue end, Double endTime, StoryboardCommandKind kind, ParameterType parameter, CommandValue start) {
        this.cubicBezier = cubicBezier;
        this.easing = easing;
        this.end = end;
        this.endTime = endTime;
        this.kind = kind;
        this.parameter = parameter;
        this.start = start;
        this.startTime = null;
    }

    /**
     * Creates options for `Node2dCommandOptions` with positional values.
     */
    public Node2dCommandOptions(CubicBezierEasing cubicBezier, Easing easing, CommandValue end, Double endTime, StoryboardCommandKind kind, ParameterType parameter, CommandValue start, Double startTime) {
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
     * Builder for {@link Node2dCommandOptions}.
     */
    public static final class Builder {
        private CubicBezierEasing cubicBezier;
        private Easing easing;
        private CommandValue end;
        private Double endTime;
        private StoryboardCommandKind kind;
        private ParameterType parameter;
        private CommandValue start;
        private Double startTime;

        /**
         * An optional cubic-bezier easing.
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
         * The command's end value payload.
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
        public Builder kind(StoryboardCommandKind value) {
            this.kind = value;
            return this;
        }

        /**
         * The parameter kind for a parameter command.
         */
        public Builder parameter(ParameterType value) {
            this.parameter = value;
            return this;
        }

        /**
         * The command's start value payload.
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
        public Node2dCommandOptions build() {
            return new Node2dCommandOptions(this);
        }
    }
}
