package moe.tochi.osbtk.client;

import moe.tochi.osbtk.model.CubicBezierEasing;
import moe.tochi.osbtk.model.Easing;
import moe.tochi.osbtk.model.EasingValue;
import moe.tochi.osbtk.model.OsbEasing;
import java.util.List;
import java.util.Map;

/**
 * A request to build a scalar command (moveX, moveY, scale, rotate, fade).
 */
public final class CommandScalarCreateOptions {
    /**
     * The easing function.
     */
    public final EasingValue easing;
    /**
     * The end field of CommandScalarCreateRequest.
     */
    public final Double end;
    /**
     * The command end time in milliseconds; defaults to `startTime`.
     */
    public final Double endTime;
    /**
     * The start field of CommandScalarCreateRequest.
     */
    public final Double start;
    /**
     * The command start time in milliseconds.
     */
    public final Double startTime;

    private CommandScalarCreateOptions(Builder builder) {
        this.easing = builder.easing;
        this.end = builder.end;
        this.endTime = builder.endTime;
        this.start = builder.start;
        this.startTime = builder.startTime;
    }

    /**
     * Creates options for `CommandScalarCreateOptions` with positional values.
     */
    public CommandScalarCreateOptions(Double startTime, Double start) {
        java.util.Objects.requireNonNull(startTime, "startTime");
        java.util.Objects.requireNonNull(start, "start");
        this.easing = null;
        this.end = null;
        this.endTime = null;
        this.start = start;
        this.startTime = startTime;
    }

    /**
     * Creates options for `CommandScalarCreateOptions` with positional values.
     */
    public CommandScalarCreateOptions(Double startTime, Double start, EasingValue easing) {
        java.util.Objects.requireNonNull(startTime, "startTime");
        java.util.Objects.requireNonNull(start, "start");
        this.easing = easing;
        this.end = null;
        this.endTime = null;
        this.start = start;
        this.startTime = startTime;
    }

    /**
     * Creates options for `CommandScalarCreateOptions` with positional values.
     */
    public CommandScalarCreateOptions(Double startTime, Double start, EasingValue easing, Double end) {
        java.util.Objects.requireNonNull(startTime, "startTime");
        java.util.Objects.requireNonNull(start, "start");
        this.easing = easing;
        this.end = end;
        this.endTime = null;
        this.start = start;
        this.startTime = startTime;
    }

    /**
     * Creates options for `CommandScalarCreateOptions` with positional values.
     */
    public CommandScalarCreateOptions(Double startTime, Double start, EasingValue easing, Double end, Double endTime) {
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
     * Builder for {@link CommandScalarCreateOptions}.
     */
    public static final class Builder {
        private EasingValue easing;
        private Double end;
        private Double endTime;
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
         * The end field of CommandScalarCreateRequest.
         */
        public Builder end(Double value) {
            this.end = value;
            return this;
        }

        /**
         * The command end time in milliseconds; defaults to `startTime`.
         */
        public Builder endTime(Double value) {
            this.endTime = value;
            return this;
        }

        /**
         * The start field of CommandScalarCreateRequest.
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
        public CommandScalarCreateOptions build() {
            java.util.Objects.requireNonNull(start, "start");
            java.util.Objects.requireNonNull(startTime, "startTime");
            return new CommandScalarCreateOptions(this);
        }
    }
}
