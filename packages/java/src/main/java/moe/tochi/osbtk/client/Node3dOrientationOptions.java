package moe.tochi.osbtk.client;

import moe.tochi.osbtk.model.ChannelAxis;
import moe.tochi.osbtk.model.CubicBezierEasing;
import moe.tochi.osbtk.model.Easing;
import moe.tochi.osbtk.model.EasingValue;
import moe.tochi.osbtk.model.OsbEasing;
import moe.tochi.osbtk.model.Vector4;
import java.util.List;
import java.util.Map;

/**
 * An orientation command request for a 3D node using quaternion interpolation.
 */
public final class Node3dOrientationOptions {
    /**
     * The easing function.
     */
    public final EasingValue easing;
    /**
     * The ending orientation quaternion.
     */
    public final Vector4 end;
    /**
     * The command end time in milliseconds.
     */
    public final Double endTime;
    /**
     * The axes locked during quaternion interpolation.
     */
    public final List<ChannelAxis> lockedAxes;
    /**
     * The starting orientation quaternion.
     */
    public final Vector4 start;
    /**
     * The command start time in milliseconds.
     */
    public final Double startTime;

    private Node3dOrientationOptions(Builder builder) {
        this.easing = builder.easing;
        this.end = builder.end;
        this.endTime = builder.endTime;
        this.lockedAxes = builder.lockedAxes;
        this.start = builder.start;
        this.startTime = builder.startTime;
    }

    /**
     * Creates options for `Node3dOrientationOptions` with positional values.
     */
    public Node3dOrientationOptions() {
        this.easing = null;
        this.end = null;
        this.endTime = null;
        this.lockedAxes = null;
        this.start = null;
        this.startTime = null;
    }

    /**
     * Creates options for `Node3dOrientationOptions` with positional values.
     */
    public Node3dOrientationOptions(EasingValue easing) {
        this.easing = easing;
        this.end = null;
        this.endTime = null;
        this.lockedAxes = null;
        this.start = null;
        this.startTime = null;
    }

    /**
     * Creates options for `Node3dOrientationOptions` with positional values.
     */
    public Node3dOrientationOptions(EasingValue easing, Double startTime) {
        this.easing = easing;
        this.end = null;
        this.endTime = null;
        this.lockedAxes = null;
        this.start = null;
        this.startTime = startTime;
    }

    /**
     * Creates options for `Node3dOrientationOptions` with positional values.
     */
    public Node3dOrientationOptions(EasingValue easing, Double startTime, Double endTime) {
        this.easing = easing;
        this.end = null;
        this.endTime = endTime;
        this.lockedAxes = null;
        this.start = null;
        this.startTime = startTime;
    }

    /**
     * Creates options for `Node3dOrientationOptions` with positional values.
     */
    public Node3dOrientationOptions(EasingValue easing, Double startTime, Double endTime, Vector4 start) {
        this.easing = easing;
        this.end = null;
        this.endTime = endTime;
        this.lockedAxes = null;
        this.start = start;
        this.startTime = startTime;
    }

    /**
     * Creates options for `Node3dOrientationOptions` with positional values.
     */
    public Node3dOrientationOptions(EasingValue easing, Double startTime, Double endTime, Vector4 start, Vector4 end) {
        this.easing = easing;
        this.end = end;
        this.endTime = endTime;
        this.lockedAxes = null;
        this.start = start;
        this.startTime = startTime;
    }

    /**
     * Creates options for `Node3dOrientationOptions` with positional values.
     */
    public Node3dOrientationOptions(EasingValue easing, Double startTime, Double endTime, Vector4 start, Vector4 end, List<ChannelAxis> lockedAxes) {
        this.easing = easing;
        this.end = end;
        this.endTime = endTime;
        this.lockedAxes = lockedAxes;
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
     * Builder for {@link Node3dOrientationOptions}.
     */
    public static final class Builder {
        private EasingValue easing;
        private Vector4 end;
        private Double endTime;
        private List<ChannelAxis> lockedAxes;
        private Vector4 start;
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
         * The ending orientation quaternion.
         */
        public Builder end(Vector4 value) {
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
         * The axes locked during quaternion interpolation.
         */
        public Builder lockedAxes(List<ChannelAxis> value) {
            this.lockedAxes = value;
            return this;
        }

        /**
         * The starting orientation quaternion.
         */
        public Builder start(Vector4 value) {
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
        public Node3dOrientationOptions build() {
            return new Node3dOrientationOptions(this);
        }
    }
}
