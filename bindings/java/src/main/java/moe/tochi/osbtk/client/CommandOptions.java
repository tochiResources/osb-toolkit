package moe.tochi.osbtk.client;

import moe.tochi.osbtk.model.CommandValue;
import moe.tochi.osbtk.model.Easing;
import moe.tochi.osbtk.model.ParameterType;
import java.util.List;

/**
 * A sprite command. `start`/`end` are a scalar, a `Vector2`, or a `Color4`
 * depending on `kind`.
 */
public final class CommandOptions {
    /**
     * An optional CSS-style cubic-bezier custom easing `[x1, y1, x2, y2]`.
     */
    public final List<Double> cubicBezier;
    /**
     * The easing function.
     */
    public final Easing easing;
    /**
     * The end value (scalar, point or color).
     */
    public final Object end;
    /**
     * The command end time in milliseconds.
     */
    public final Double endTime;
    /**
     * The `endValue` value.
     */
    public final CommandValue endValue;
    /**
     * The command kind (`move`, `moveX`, `moveY`, `scale`, `scaleVec`,
     * `rotate`, `fade`, `color`, `colorHsb`, `anchor`, `parameter`, `flipH`,
     * `flipV`, `additive`).
     */
    public final String kind;
    /**
     * The `parameter` value.
     */
    public final ParameterType parameter;
    /**
     * The start value (scalar, point or color).
     */
    public final Object start;
    /**
     * The command start time in milliseconds.
     */
    public final Double startTime;
    /**
     * The `startValue` value.
     */
    public final CommandValue startValue;

    private CommandOptions(Builder builder) {
        this.cubicBezier = builder.cubicBezier;
        this.easing = builder.easing;
        this.end = builder.end;
        this.endTime = builder.endTime;
        this.endValue = builder.endValue;
        this.kind = builder.kind;
        this.parameter = builder.parameter;
        this.start = builder.start;
        this.startTime = builder.startTime;
        this.startValue = builder.startValue;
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
     * Builder for {@link CommandOptions}.
     */
    public static final class Builder {
        private List<Double> cubicBezier;
        private Easing easing;
        private Object end;
        private Double endTime;
        private CommandValue endValue;
        private String kind;
        private ParameterType parameter;
        private Object start;
        private Double startTime;
        private CommandValue startValue;

        /**
         * An optional CSS-style cubic-bezier custom easing `[x1, y1, x2, y2]`.
         */
        public Builder cubicBezier(List<Double> value) {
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
         * The end value (scalar, point or color).
         */
        public Builder end(Object value) {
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
         * The `endValue` value.
         */
        public Builder endValue(CommandValue value) {
            this.endValue = value;
            return this;
        }

        /**
         * The command kind (`move`, `moveX`, `moveY`, `scale`, `scaleVec`,
         * `rotate`, `fade`, `color`, `colorHsb`, `anchor`, `parameter`, `flipH`,
         * `flipV`, `additive`).
         */
        public Builder kind(String value) {
            this.kind = value;
            return this;
        }

        /**
         * The `parameter` value.
         */
        public Builder parameter(ParameterType value) {
            this.parameter = value;
            return this;
        }

        /**
         * The start value (scalar, point or color).
         */
        public Builder start(Object value) {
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
         * The `startValue` value.
         */
        public Builder startValue(CommandValue value) {
            this.startValue = value;
            return this;
        }

        /**
         * Builds the options.
         *
         * @return the built options
         */
        public CommandOptions build() {
            java.util.Objects.requireNonNull(easing, "easing");
            java.util.Objects.requireNonNull(endTime, "endTime");
            java.util.Objects.requireNonNull(kind, "kind");
            java.util.Objects.requireNonNull(startTime, "startTime");
            return new CommandOptions(this);
        }
    }
}
