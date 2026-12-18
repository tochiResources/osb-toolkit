package moe.tochi.osbtk.client;

import moe.tochi.osbtk.model.CubicBezierEasing;
import moe.tochi.osbtk.model.Easing;
import moe.tochi.osbtk.model.EasingValue;
import moe.tochi.osbtk.model.OsbEasing;
import moe.tochi.osbtk.model.Vector2;
import java.util.List;
import java.util.Map;

/**
 * A request to build a vector command (move, scaleVec, anchor).
 */
public final class CommandVectorCreateOptions {
    /**
     * The easing function.
     */
    public final EasingValue easing;
    /**
     * The end field of CommandVectorCreateRequest.
     */
    public final Vector2 end;
    /**
     * The command end time in milliseconds; defaults to `startTime`.
     */
    public final Double endTime;
    /**
     * The start field of CommandVectorCreateRequest.
     */
    public final Vector2 start;
    /**
     * The command start time in milliseconds.
     */
    public final Double startTime;

    private CommandVectorCreateOptions(Builder builder) {
        this.easing = builder.easing;
        this.end = builder.end;
        this.endTime = builder.endTime;
        this.start = builder.start;
        this.startTime = builder.startTime;
    }

    /**
     * Creates options for `CommandVectorCreateOptions` with positional values.
     */
    public CommandVectorCreateOptions(Double startTime, Vector2 start) {
        java.util.Objects.requireNonNull(startTime, "startTime");
        java.util.Objects.requireNonNull(start, "start");
        this.easing = null;
        this.end = null;
        this.endTime = null;
        this.start = start;
        this.startTime = startTime;
    }

    /**
     * Creates options for `CommandVectorCreateOptions` with positional values.
     */
    public CommandVectorCreateOptions(Double startTime, Vector2 start, EasingValue easing) {
        java.util.Objects.requireNonNull(startTime, "startTime");
        java.util.Objects.requireNonNull(start, "start");
        this.easing = easing;
        this.end = null;
        this.endTime = null;
        this.start = start;
        this.startTime = startTime;
    }

    /**
     * Creates options for `CommandVectorCreateOptions` with positional values.
     */
    public CommandVectorCreateOptions(Double startTime, Vector2 start, EasingValue easing, Vector2 end) {
        java.util.Objects.requireNonNull(startTime, "startTime");
        java.util.Objects.requireNonNull(start, "start");
        this.easing = easing;
        this.end = end;
        this.endTime = null;
        this.start = start;
        this.startTime = startTime;
    }

    /**
     * Creates options for `CommandVectorCreateOptions` with positional values.
     */
    public CommandVectorCreateOptions(Double startTime, Vector2 start, EasingValue easing, Vector2 end, Double endTime) {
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
     * Builder for {@link CommandVectorCreateOptions}.
     */
    public static final class Builder {
        private EasingValue easing;
        private Vector2 end;
        private Double endTime;
        private Vector2 start;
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
         * The end field of CommandVectorCreateRequest.
         */
        public Builder end(Vector2 value) {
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
         * The start field of CommandVectorCreateRequest.
         */
        public Builder start(Vector2 value) {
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
        public CommandVectorCreateOptions build() {
            java.util.Objects.requireNonNull(start, "start");
            java.util.Objects.requireNonNull(startTime, "startTime");
            return new CommandVectorCreateOptions(this);
        }
    }
}
