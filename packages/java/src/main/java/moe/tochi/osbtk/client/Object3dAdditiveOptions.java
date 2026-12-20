package moe.tochi.osbtk.client;

import moe.tochi.osbtk.model.CubicBezierEasing;
import moe.tochi.osbtk.model.Easing;
import moe.tochi.osbtk.model.EasingValue;
import moe.tochi.osbtk.model.OsbEasing;
import java.util.List;
import java.util.Map;

/**
 * An additive-blend mutation request for a 3D sprite.
 */
public final class Object3dAdditiveOptions {
    /**
     * Whether additive blending is enabled.
     */
    public final Boolean additive;
    /**
     * The easing function.
     */
    public final EasingValue easing;
    /**
     * The command end time in milliseconds.
     */
    public final Double endTime;
    /**
     * The command start time in milliseconds.
     */
    public final Double startTime;

    private Object3dAdditiveOptions(Builder builder) {
        this.additive = builder.additive;
        this.easing = builder.easing;
        this.endTime = builder.endTime;
        this.startTime = builder.startTime;
    }

    /**
     * Creates options for `Object3dAdditiveOptions` with positional values.
     */
    public Object3dAdditiveOptions() {
        this.additive = null;
        this.easing = null;
        this.endTime = null;
        this.startTime = null;
    }

    /**
     * Creates options for `Object3dAdditiveOptions` with positional values.
     */
    public Object3dAdditiveOptions(EasingValue easing) {
        this.additive = null;
        this.easing = easing;
        this.endTime = null;
        this.startTime = null;
    }

    /**
     * Creates options for `Object3dAdditiveOptions` with positional values.
     */
    public Object3dAdditiveOptions(EasingValue easing, Double startTime) {
        this.additive = null;
        this.easing = easing;
        this.endTime = null;
        this.startTime = startTime;
    }

    /**
     * Creates options for `Object3dAdditiveOptions` with positional values.
     */
    public Object3dAdditiveOptions(EasingValue easing, Double startTime, Double endTime) {
        this.additive = null;
        this.easing = easing;
        this.endTime = endTime;
        this.startTime = startTime;
    }

    /**
     * Creates options for `Object3dAdditiveOptions` with positional values.
     */
    public Object3dAdditiveOptions(EasingValue easing, Double startTime, Double endTime, Boolean additive) {
        this.additive = additive;
        this.easing = easing;
        this.endTime = endTime;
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
     * Builder for {@link Object3dAdditiveOptions}.
     */
    public static final class Builder {
        private Boolean additive;
        private EasingValue easing;
        private Double endTime;
        private Double startTime;

        /**
         * Whether additive blending is enabled.
         */
        public Builder additive(Boolean value) {
            this.additive = value;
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
         * The command end time in milliseconds.
         */
        public Builder endTime(Double value) {
            this.endTime = value;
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
        public Object3dAdditiveOptions build() {
            return new Object3dAdditiveOptions(this);
        }
    }
}
