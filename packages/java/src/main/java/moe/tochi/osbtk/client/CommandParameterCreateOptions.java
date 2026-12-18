package moe.tochi.osbtk.client;

import moe.tochi.osbtk.model.CubicBezierEasing;
import moe.tochi.osbtk.model.Easing;
import moe.tochi.osbtk.model.EasingValue;
import moe.tochi.osbtk.model.OsbEasing;
import moe.tochi.osbtk.model.ParameterType;
import java.util.List;
import java.util.Map;

/**
 * A request to build a parameter command (additive, flipH, flipV).
 */
public final class CommandParameterCreateOptions {
    /**
     * The easing function.
     */
    public final EasingValue easing;
    /**
     * The command end time in milliseconds; defaults to `startTime`.
     */
    public final Double endTime;
    /**
     * The parameter to apply.
     */
    public final ParameterType parameter;
    /**
     * The command start time in milliseconds.
     */
    public final Double startTime;

    private CommandParameterCreateOptions(Builder builder) {
        this.easing = builder.easing;
        this.endTime = builder.endTime;
        this.parameter = builder.parameter;
        this.startTime = builder.startTime;
    }

    /**
     * Creates options for `CommandParameterCreateOptions` with positional values.
     */
    public CommandParameterCreateOptions(Double startTime, ParameterType parameter) {
        java.util.Objects.requireNonNull(startTime, "startTime");
        java.util.Objects.requireNonNull(parameter, "parameter");
        this.easing = null;
        this.endTime = null;
        this.parameter = parameter;
        this.startTime = startTime;
    }

    /**
     * Creates options for `CommandParameterCreateOptions` with positional values.
     */
    public CommandParameterCreateOptions(Double startTime, ParameterType parameter, EasingValue easing) {
        java.util.Objects.requireNonNull(startTime, "startTime");
        java.util.Objects.requireNonNull(parameter, "parameter");
        this.easing = easing;
        this.endTime = null;
        this.parameter = parameter;
        this.startTime = startTime;
    }

    /**
     * Creates options for `CommandParameterCreateOptions` with positional values.
     */
    public CommandParameterCreateOptions(Double startTime, ParameterType parameter, EasingValue easing, Double endTime) {
        java.util.Objects.requireNonNull(startTime, "startTime");
        java.util.Objects.requireNonNull(parameter, "parameter");
        this.easing = easing;
        this.endTime = endTime;
        this.parameter = parameter;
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
     * Builder for {@link CommandParameterCreateOptions}.
     */
    public static final class Builder {
        private EasingValue easing;
        private Double endTime;
        private ParameterType parameter;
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
         * The command end time in milliseconds; defaults to `startTime`.
         */
        public Builder endTime(Double value) {
            this.endTime = value;
            return this;
        }

        /**
         * The parameter to apply.
         */
        public Builder parameter(ParameterType value) {
            this.parameter = value;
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
        public CommandParameterCreateOptions build() {
            java.util.Objects.requireNonNull(parameter, "parameter");
            java.util.Objects.requireNonNull(startTime, "startTime");
            return new CommandParameterCreateOptions(this);
        }
    }
}
