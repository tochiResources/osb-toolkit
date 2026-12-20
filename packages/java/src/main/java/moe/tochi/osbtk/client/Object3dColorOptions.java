package moe.tochi.osbtk.client;

import moe.tochi.osbtk.model.Color4;
import moe.tochi.osbtk.model.CubicBezierEasing;
import moe.tochi.osbtk.model.Easing;
import moe.tochi.osbtk.model.EasingValue;
import moe.tochi.osbtk.model.OsbEasing;
import java.util.List;
import java.util.Map;

/**
 * A 3D object color mutation request.
 */
public final class Object3dColorOptions {
    /**
     * A constant color value.
     */
    public final Color4 color;
    /**
     * The easing function.
     */
    public final EasingValue easing;
    /**
     * The color at the end.
     */
    public final Color4 end;
    /**
     * The command end time in milliseconds.
     */
    public final Double endTime;
    /**
     * The color at the start.
     */
    public final Color4 start;
    /**
     * The command start time in milliseconds.
     */
    public final Double startTime;

    private Object3dColorOptions(Builder builder) {
        this.color = builder.color;
        this.easing = builder.easing;
        this.end = builder.end;
        this.endTime = builder.endTime;
        this.start = builder.start;
        this.startTime = builder.startTime;
    }

    /**
     * Creates options for `Object3dColorOptions` with positional values.
     */
    public Object3dColorOptions(Double startTime) {
        java.util.Objects.requireNonNull(startTime, "startTime");
        this.color = null;
        this.easing = null;
        this.end = null;
        this.endTime = null;
        this.start = null;
        this.startTime = startTime;
    }

    /**
     * Creates options for `Object3dColorOptions` with positional values.
     */
    public Object3dColorOptions(Double startTime, EasingValue easing) {
        java.util.Objects.requireNonNull(startTime, "startTime");
        this.color = null;
        this.easing = easing;
        this.end = null;
        this.endTime = null;
        this.start = null;
        this.startTime = startTime;
    }

    /**
     * Creates options for `Object3dColorOptions` with positional values.
     */
    public Object3dColorOptions(Double startTime, EasingValue easing, Double endTime) {
        java.util.Objects.requireNonNull(startTime, "startTime");
        this.color = null;
        this.easing = easing;
        this.end = null;
        this.endTime = endTime;
        this.start = null;
        this.startTime = startTime;
    }

    /**
     * Creates options for `Object3dColorOptions` with positional values.
     */
    public Object3dColorOptions(Double startTime, EasingValue easing, Double endTime, Color4 start) {
        java.util.Objects.requireNonNull(startTime, "startTime");
        this.color = null;
        this.easing = easing;
        this.end = null;
        this.endTime = endTime;
        this.start = start;
        this.startTime = startTime;
    }

    /**
     * Creates options for `Object3dColorOptions` with positional values.
     */
    public Object3dColorOptions(Double startTime, EasingValue easing, Double endTime, Color4 start, Color4 end) {
        java.util.Objects.requireNonNull(startTime, "startTime");
        this.color = null;
        this.easing = easing;
        this.end = end;
        this.endTime = endTime;
        this.start = start;
        this.startTime = startTime;
    }

    /**
     * Creates options for `Object3dColorOptions` with positional values.
     */
    public Object3dColorOptions(Double startTime, EasingValue easing, Double endTime, Color4 start, Color4 end, Color4 color) {
        java.util.Objects.requireNonNull(startTime, "startTime");
        this.color = color;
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
     * Builder for {@link Object3dColorOptions}.
     */
    public static final class Builder {
        private Color4 color;
        private EasingValue easing;
        private Color4 end;
        private Double endTime;
        private Color4 start;
        private Double startTime;

        /**
         * A constant color value.
         */
        public Builder color(Color4 value) {
            this.color = value;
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
         * The color at the end.
         */
        public Builder end(Color4 value) {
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
         * The color at the start.
         */
        public Builder start(Color4 value) {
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
        public Object3dColorOptions build() {
            java.util.Objects.requireNonNull(startTime, "startTime");
            return new Object3dColorOptions(this);
        }
    }
}
