package moe.tochi.osbtk.client;

import moe.tochi.osbtk.model.Color4;
import moe.tochi.osbtk.model.CubicBezierEasing;
import moe.tochi.osbtk.model.Easing;
import moe.tochi.osbtk.model.EasingValue;
import moe.tochi.osbtk.model.OsbEasing;
import java.util.List;
import java.util.Map;

/**
 * A request to build a color command (color, colorHsb).
 */
public final class CommandColorCreateOptions {
    /**
     * The easing function.
     */
    public final EasingValue easing;
    /**
     * The end field of CommandColorCreateRequest.
     */
    public final Color4 end;
    /**
     * The command end time in milliseconds; defaults to `startTime`.
     */
    public final Double endTime;
    /**
     * The start field of CommandColorCreateRequest.
     */
    public final Color4 start;
    /**
     * The command start time in milliseconds.
     */
    public final Double startTime;

    private CommandColorCreateOptions(Builder builder) {
        this.easing = builder.easing;
        this.end = builder.end;
        this.endTime = builder.endTime;
        this.start = builder.start;
        this.startTime = builder.startTime;
    }

    /**
     * Creates options for `CommandColorCreateOptions` with positional values.
     */
    public CommandColorCreateOptions(Double startTime, Color4 start) {
        java.util.Objects.requireNonNull(startTime, "startTime");
        java.util.Objects.requireNonNull(start, "start");
        this.easing = null;
        this.end = null;
        this.endTime = null;
        this.start = start;
        this.startTime = startTime;
    }

    /**
     * Creates options for `CommandColorCreateOptions` with positional values.
     */
    public CommandColorCreateOptions(Double startTime, Color4 start, EasingValue easing) {
        java.util.Objects.requireNonNull(startTime, "startTime");
        java.util.Objects.requireNonNull(start, "start");
        this.easing = easing;
        this.end = null;
        this.endTime = null;
        this.start = start;
        this.startTime = startTime;
    }

    /**
     * Creates options for `CommandColorCreateOptions` with positional values.
     */
    public CommandColorCreateOptions(Double startTime, Color4 start, EasingValue easing, Color4 end) {
        java.util.Objects.requireNonNull(startTime, "startTime");
        java.util.Objects.requireNonNull(start, "start");
        this.easing = easing;
        this.end = end;
        this.endTime = null;
        this.start = start;
        this.startTime = startTime;
    }

    /**
     * Creates options for `CommandColorCreateOptions` with positional values.
     */
    public CommandColorCreateOptions(Double startTime, Color4 start, EasingValue easing, Color4 end, Double endTime) {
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
     * Builder for {@link CommandColorCreateOptions}.
     */
    public static final class Builder {
        private EasingValue easing;
        private Color4 end;
        private Double endTime;
        private Color4 start;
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
         * The end field of CommandColorCreateRequest.
         */
        public Builder end(Color4 value) {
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
         * The start field of CommandColorCreateRequest.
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
        public CommandColorCreateOptions build() {
            java.util.Objects.requireNonNull(start, "start");
            java.util.Objects.requireNonNull(startTime, "startTime");
            return new CommandColorCreateOptions(this);
        }
    }
}
