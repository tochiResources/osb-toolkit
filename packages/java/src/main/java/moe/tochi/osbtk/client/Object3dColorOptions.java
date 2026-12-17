package moe.tochi.osbtk.client;

import moe.tochi.osbtk.model.Color4;
import moe.tochi.osbtk.model.CubicBezierEasing;
import moe.tochi.osbtk.model.Easing;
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
     * An optional cubic-bezier easing.
     */
    public final CubicBezierEasing cubicBezier;
    /**
     * The easing function.
     */
    public final Easing easing;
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
        this.cubicBezier = builder.cubicBezier;
        this.easing = builder.easing;
        this.end = builder.end;
        this.endTime = builder.endTime;
        this.start = builder.start;
        this.startTime = builder.startTime;
    }

    /**
     * Creates options for `Object3dColorOptions` with positional values.
     */
    public Object3dColorOptions() {
        this.color = null;
        this.cubicBezier = null;
        this.easing = null;
        this.end = null;
        this.endTime = null;
        this.start = null;
        this.startTime = null;
    }

    /**
     * Creates options for `Object3dColorOptions` with positional values.
     */
    public Object3dColorOptions(Color4 color) {
        this.color = color;
        this.cubicBezier = null;
        this.easing = null;
        this.end = null;
        this.endTime = null;
        this.start = null;
        this.startTime = null;
    }

    /**
     * Creates options for `Object3dColorOptions` with positional values.
     */
    public Object3dColorOptions(Color4 color, CubicBezierEasing cubicBezier) {
        this.color = color;
        this.cubicBezier = cubicBezier;
        this.easing = null;
        this.end = null;
        this.endTime = null;
        this.start = null;
        this.startTime = null;
    }

    /**
     * Creates options for `Object3dColorOptions` with positional values.
     */
    public Object3dColorOptions(Color4 color, CubicBezierEasing cubicBezier, Easing easing) {
        this.color = color;
        this.cubicBezier = cubicBezier;
        this.easing = easing;
        this.end = null;
        this.endTime = null;
        this.start = null;
        this.startTime = null;
    }

    /**
     * Creates options for `Object3dColorOptions` with positional values.
     */
    public Object3dColorOptions(Color4 color, CubicBezierEasing cubicBezier, Easing easing, Color4 end) {
        this.color = color;
        this.cubicBezier = cubicBezier;
        this.easing = easing;
        this.end = end;
        this.endTime = null;
        this.start = null;
        this.startTime = null;
    }

    /**
     * Creates options for `Object3dColorOptions` with positional values.
     */
    public Object3dColorOptions(Color4 color, CubicBezierEasing cubicBezier, Easing easing, Color4 end, Double endTime) {
        this.color = color;
        this.cubicBezier = cubicBezier;
        this.easing = easing;
        this.end = end;
        this.endTime = endTime;
        this.start = null;
        this.startTime = null;
    }

    /**
     * Creates options for `Object3dColorOptions` with positional values.
     */
    public Object3dColorOptions(Color4 color, CubicBezierEasing cubicBezier, Easing easing, Color4 end, Double endTime, Color4 start) {
        this.color = color;
        this.cubicBezier = cubicBezier;
        this.easing = easing;
        this.end = end;
        this.endTime = endTime;
        this.start = start;
        this.startTime = null;
    }

    /**
     * Creates options for `Object3dColorOptions` with positional values.
     */
    public Object3dColorOptions(Color4 color, CubicBezierEasing cubicBezier, Easing easing, Color4 end, Double endTime, Color4 start, Double startTime) {
        this.color = color;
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
     * Builder for {@link Object3dColorOptions}.
     */
    public static final class Builder {
        private Color4 color;
        private CubicBezierEasing cubicBezier;
        private Easing easing;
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
            return new Object3dColorOptions(this);
        }
    }
}
