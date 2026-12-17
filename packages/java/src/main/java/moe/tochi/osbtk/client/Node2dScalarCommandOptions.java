package moe.tochi.osbtk.client;

import moe.tochi.osbtk.model.CubicBezierEasing;
import moe.tochi.osbtk.model.Easing;
import java.util.List;
import java.util.Map;

/**
 * A scalar command request for a 2D node.
 */
public final class Node2dScalarCommandOptions {
    /**
     * An optional cubic-bezier easing.
     */
    public final CubicBezierEasing cubicBezier;
    /**
     * The easing function.
     */
    public final Easing easing;
    /**
     * The ending scalar value.
     */
    public final Double end;
    /**
     * The command end time in milliseconds.
     */
    public final Double endTime;
    /**
     * The starting scalar value.
     */
    public final Double start;
    /**
     * The command start time in milliseconds.
     */
    public final Double startTime;

    private Node2dScalarCommandOptions(Builder builder) {
        this.cubicBezier = builder.cubicBezier;
        this.easing = builder.easing;
        this.end = builder.end;
        this.endTime = builder.endTime;
        this.start = builder.start;
        this.startTime = builder.startTime;
    }

    /**
     * Creates options for `Node2dScalarCommandOptions` with positional values.
     */
    public Node2dScalarCommandOptions() {
        this.cubicBezier = null;
        this.easing = null;
        this.end = null;
        this.endTime = null;
        this.start = null;
        this.startTime = null;
    }

    /**
     * Creates options for `Node2dScalarCommandOptions` with positional values.
     */
    public Node2dScalarCommandOptions(CubicBezierEasing cubicBezier) {
        this.cubicBezier = cubicBezier;
        this.easing = null;
        this.end = null;
        this.endTime = null;
        this.start = null;
        this.startTime = null;
    }

    /**
     * Creates options for `Node2dScalarCommandOptions` with positional values.
     */
    public Node2dScalarCommandOptions(CubicBezierEasing cubicBezier, Easing easing) {
        this.cubicBezier = cubicBezier;
        this.easing = easing;
        this.end = null;
        this.endTime = null;
        this.start = null;
        this.startTime = null;
    }

    /**
     * Creates options for `Node2dScalarCommandOptions` with positional values.
     */
    public Node2dScalarCommandOptions(CubicBezierEasing cubicBezier, Easing easing, Double end) {
        this.cubicBezier = cubicBezier;
        this.easing = easing;
        this.end = end;
        this.endTime = null;
        this.start = null;
        this.startTime = null;
    }

    /**
     * Creates options for `Node2dScalarCommandOptions` with positional values.
     */
    public Node2dScalarCommandOptions(CubicBezierEasing cubicBezier, Easing easing, Double end, Double endTime) {
        this.cubicBezier = cubicBezier;
        this.easing = easing;
        this.end = end;
        this.endTime = endTime;
        this.start = null;
        this.startTime = null;
    }

    /**
     * Creates options for `Node2dScalarCommandOptions` with positional values.
     */
    public Node2dScalarCommandOptions(CubicBezierEasing cubicBezier, Easing easing, Double end, Double endTime, Double start) {
        this.cubicBezier = cubicBezier;
        this.easing = easing;
        this.end = end;
        this.endTime = endTime;
        this.start = start;
        this.startTime = null;
    }

    /**
     * Creates options for `Node2dScalarCommandOptions` with positional values.
     */
    public Node2dScalarCommandOptions(CubicBezierEasing cubicBezier, Easing easing, Double end, Double endTime, Double start, Double startTime) {
        this.cubicBezier = cubicBezier;
        this.easing = easing;
        this.end = end;
        this.endTime = endTime;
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
     * Builder for {@link Node2dScalarCommandOptions}.
     */
    public static final class Builder {
        private CubicBezierEasing cubicBezier;
        private Easing easing;
        private Double end;
        private Double endTime;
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
         * The ending scalar value.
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
         * The starting scalar value.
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
        public Node2dScalarCommandOptions build() {
            return new Node2dScalarCommandOptions(this);
        }
    }
}
