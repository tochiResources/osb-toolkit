package moe.tochi.osbtk.client;

import moe.tochi.osbtk.model.CubicBezierEasing;
import moe.tochi.osbtk.model.Easing;
import moe.tochi.osbtk.model.EasingValue;
import moe.tochi.osbtk.model.OsbEasing;
import java.util.List;
import java.util.Map;

/**
 * A 3D object fade-opacity mutation request.
 */
public final class Object3dFadeOptions {
    /**
     * The easing function.
     */
    public final EasingValue easing;
    /**
     * The opacity at the end.
     */
    public final Double end;
    /**
     * The command end time in milliseconds.
     */
    public final Double endTime;
    /**
     * A constant opacity value.
     */
    public final Double opacity;
    /**
     * The opacity at the start.
     */
    public final Double start;
    /**
     * The command start time in milliseconds.
     */
    public final Double startTime;

    private Object3dFadeOptions(Builder builder) {
        this.easing = builder.easing;
        this.end = builder.end;
        this.endTime = builder.endTime;
        this.opacity = builder.opacity;
        this.start = builder.start;
        this.startTime = builder.startTime;
    }

    /**
     * Creates options for `Object3dFadeOptions` with positional values.
     */
    public Object3dFadeOptions(Double startTime) {
        java.util.Objects.requireNonNull(startTime, "startTime");
        this.easing = null;
        this.end = null;
        this.endTime = null;
        this.opacity = null;
        this.start = null;
        this.startTime = startTime;
    }

    /**
     * Creates options for `Object3dFadeOptions` with positional values.
     */
    public Object3dFadeOptions(Double startTime, EasingValue easing) {
        java.util.Objects.requireNonNull(startTime, "startTime");
        this.easing = easing;
        this.end = null;
        this.endTime = null;
        this.opacity = null;
        this.start = null;
        this.startTime = startTime;
    }

    /**
     * Creates options for `Object3dFadeOptions` with positional values.
     */
    public Object3dFadeOptions(Double startTime, EasingValue easing, Double endTime) {
        java.util.Objects.requireNonNull(startTime, "startTime");
        this.easing = easing;
        this.end = null;
        this.endTime = endTime;
        this.opacity = null;
        this.start = null;
        this.startTime = startTime;
    }

    /**
     * Creates options for `Object3dFadeOptions` with positional values.
     */
    public Object3dFadeOptions(Double startTime, EasingValue easing, Double endTime, Double start) {
        java.util.Objects.requireNonNull(startTime, "startTime");
        this.easing = easing;
        this.end = null;
        this.endTime = endTime;
        this.opacity = null;
        this.start = start;
        this.startTime = startTime;
    }

    /**
     * Creates options for `Object3dFadeOptions` with positional values.
     */
    public Object3dFadeOptions(Double startTime, EasingValue easing, Double endTime, Double start, Double end) {
        java.util.Objects.requireNonNull(startTime, "startTime");
        this.easing = easing;
        this.end = end;
        this.endTime = endTime;
        this.opacity = null;
        this.start = start;
        this.startTime = startTime;
    }

    /**
     * Creates options for `Object3dFadeOptions` with positional values.
     */
    public Object3dFadeOptions(Double startTime, EasingValue easing, Double endTime, Double start, Double end, Double opacity) {
        java.util.Objects.requireNonNull(startTime, "startTime");
        this.easing = easing;
        this.end = end;
        this.endTime = endTime;
        this.opacity = opacity;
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
     * Builder for {@link Object3dFadeOptions}.
     */
    public static final class Builder {
        private EasingValue easing;
        private Double end;
        private Double endTime;
        private Double opacity;
        private Double start;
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
         * The opacity at the end.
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
         * A constant opacity value.
         */
        public Builder opacity(Double value) {
            this.opacity = value;
            return this;
        }

        /**
         * The opacity at the start.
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
        public Object3dFadeOptions build() {
            java.util.Objects.requireNonNull(startTime, "startTime");
            return new Object3dFadeOptions(this);
        }
    }
}
