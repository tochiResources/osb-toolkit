package moe.tochi.osbtk.client;

import moe.tochi.osbtk.model.CubicBezierEasing;
import moe.tochi.osbtk.model.Easing;
import moe.tochi.osbtk.model.ParameterType;
import java.util.List;
import java.util.Map;

/**
 * A parameter command request for a 3D node.
 */
public final class Node3dParameterCommandOptions {
    /**
     * An optional cubic-bezier easing.
     */
    public final CubicBezierEasing cubicBezier;
    /**
     * The easing function.
     */
    public final Easing easing;
    /**
     * The ending scalar amount.
     */
    public final Double end;
    /**
     * The command end time in milliseconds.
     */
    public final Double endTime;
    /**
     * The parameter kind.
     */
    public final ParameterType parameter;
    /**
     * The starting scalar amount.
     */
    public final Double start;
    /**
     * The command start time in milliseconds.
     */
    public final Double startTime;

    private Node3dParameterCommandOptions(Builder builder) {
        this.cubicBezier = builder.cubicBezier;
        this.easing = builder.easing;
        this.end = builder.end;
        this.endTime = builder.endTime;
        this.parameter = builder.parameter;
        this.start = builder.start;
        this.startTime = builder.startTime;
    }

    /**
     * Creates options for `Node3dParameterCommandOptions` with positional values.
     */
    public Node3dParameterCommandOptions() {
        this.cubicBezier = null;
        this.easing = null;
        this.end = null;
        this.endTime = null;
        this.parameter = null;
        this.start = null;
        this.startTime = null;
    }

    /**
     * Creates options for `Node3dParameterCommandOptions` with positional values.
     */
    public Node3dParameterCommandOptions(CubicBezierEasing cubicBezier) {
        this.cubicBezier = cubicBezier;
        this.easing = null;
        this.end = null;
        this.endTime = null;
        this.parameter = null;
        this.start = null;
        this.startTime = null;
    }

    /**
     * Creates options for `Node3dParameterCommandOptions` with positional values.
     */
    public Node3dParameterCommandOptions(CubicBezierEasing cubicBezier, Easing easing) {
        this.cubicBezier = cubicBezier;
        this.easing = easing;
        this.end = null;
        this.endTime = null;
        this.parameter = null;
        this.start = null;
        this.startTime = null;
    }

    /**
     * Creates options for `Node3dParameterCommandOptions` with positional values.
     */
    public Node3dParameterCommandOptions(CubicBezierEasing cubicBezier, Easing easing, Double end) {
        this.cubicBezier = cubicBezier;
        this.easing = easing;
        this.end = end;
        this.endTime = null;
        this.parameter = null;
        this.start = null;
        this.startTime = null;
    }

    /**
     * Creates options for `Node3dParameterCommandOptions` with positional values.
     */
    public Node3dParameterCommandOptions(CubicBezierEasing cubicBezier, Easing easing, Double end, Double endTime) {
        this.cubicBezier = cubicBezier;
        this.easing = easing;
        this.end = end;
        this.endTime = endTime;
        this.parameter = null;
        this.start = null;
        this.startTime = null;
    }

    /**
     * Creates options for `Node3dParameterCommandOptions` with positional values.
     */
    public Node3dParameterCommandOptions(CubicBezierEasing cubicBezier, Easing easing, Double end, Double endTime, ParameterType parameter) {
        this.cubicBezier = cubicBezier;
        this.easing = easing;
        this.end = end;
        this.endTime = endTime;
        this.parameter = parameter;
        this.start = null;
        this.startTime = null;
    }

    /**
     * Creates options for `Node3dParameterCommandOptions` with positional values.
     */
    public Node3dParameterCommandOptions(CubicBezierEasing cubicBezier, Easing easing, Double end, Double endTime, ParameterType parameter, Double start) {
        this.cubicBezier = cubicBezier;
        this.easing = easing;
        this.end = end;
        this.endTime = endTime;
        this.parameter = parameter;
        this.start = start;
        this.startTime = null;
    }

    /**
     * Creates options for `Node3dParameterCommandOptions` with positional values.
     */
    public Node3dParameterCommandOptions(CubicBezierEasing cubicBezier, Easing easing, Double end, Double endTime, ParameterType parameter, Double start, Double startTime) {
        this.cubicBezier = cubicBezier;
        this.easing = easing;
        this.end = end;
        this.endTime = endTime;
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
     * Builder for {@link Node3dParameterCommandOptions}.
     */
    public static final class Builder {
        private CubicBezierEasing cubicBezier;
        private Easing easing;
        private Double end;
        private Double endTime;
        private ParameterType parameter;
        private Double start;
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
         * The ending scalar amount.
         */
        public Builder end(Double value) {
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
         * The parameter kind.
         */
        public Builder parameter(ParameterType value) {
            this.parameter = value;
            return this;
        }

        /**
         * The starting scalar amount.
         */
        public Builder start(Double value) {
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
        public Node3dParameterCommandOptions build() {
            return new Node3dParameterCommandOptions(this);
        }
    }
}
