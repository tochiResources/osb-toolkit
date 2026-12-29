package moe.tochi.osbtk.client;

import moe.tochi.osbtk.model.CubicBezierEasing;
import moe.tochi.osbtk.model.Easing;
import moe.tochi.osbtk.model.EasingValue;
import moe.tochi.osbtk.model.OsbEasing;
import moe.tochi.osbtk.model.Vector3;
import java.util.List;
import java.util.Map;

/**
 * A vector command request for a 3D node.
 */
public final class Node3dVectorCommandOptions {
    /**
     * The easing function.
     */
    public final EasingValue easing;
    /**
     * The ending vector value.
     */
    public final Vector3 end;
    /**
     * The command end time in milliseconds.
     */
    public final Double endTime;
    /**
     * The starting vector value.
     */
    public final Vector3 start;
    /**
     * The command start time in milliseconds.
     */
    public final Double startTime;

    private Node3dVectorCommandOptions(Builder builder) {
        this.easing = builder.easing;
        this.end = builder.end;
        this.endTime = builder.endTime;
        this.start = builder.start;
        this.startTime = builder.startTime;
    }

    /**
     * Creates options for `Node3dVectorCommandOptions` with positional values.
     */
    public Node3dVectorCommandOptions(Double startTime, Vector3 start) {
        java.util.Objects.requireNonNull(startTime, "startTime");
        java.util.Objects.requireNonNull(start, "start");
        this.easing = null;
        this.end = null;
        this.endTime = null;
        this.start = start;
        this.startTime = startTime;
    }

    /**
     * Creates options for `Node3dVectorCommandOptions` with positional values.
     */
    public Node3dVectorCommandOptions(Double startTime, Vector3 start, EasingValue easing) {
        java.util.Objects.requireNonNull(startTime, "startTime");
        java.util.Objects.requireNonNull(start, "start");
        this.easing = easing;
        this.end = null;
        this.endTime = null;
        this.start = start;
        this.startTime = startTime;
    }

    /**
     * Creates options for `Node3dVectorCommandOptions` with positional values.
     */
    public Node3dVectorCommandOptions(Double startTime, Vector3 start, EasingValue easing, Double endTime) {
        java.util.Objects.requireNonNull(startTime, "startTime");
        java.util.Objects.requireNonNull(start, "start");
        this.easing = easing;
        this.end = null;
        this.endTime = endTime;
        this.start = start;
        this.startTime = startTime;
    }

    /**
     * Creates options for `Node3dVectorCommandOptions` with positional values.
     */
    public Node3dVectorCommandOptions(Double startTime, Vector3 start, EasingValue easing, Double endTime, Vector3 end) {
        java.util.Objects.requireNonNull(startTime, "startTime");
        java.util.Objects.requireNonNull(start, "start");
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
     * Builder for {@link Node3dVectorCommandOptions}.
     */
    public static final class Builder {
        private EasingValue easing;
        private Vector3 end;
        private Double endTime;
        private Vector3 start;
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
         * The ending vector value.
         */
        public Builder end(Vector3 value) {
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
         * The starting vector value.
         */
        public Builder start(Vector3 value) {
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
        public Node3dVectorCommandOptions build() {
            java.util.Objects.requireNonNull(start, "start");
            java.util.Objects.requireNonNull(startTime, "startTime");
            return new Node3dVectorCommandOptions(this);
        }
    }
}
