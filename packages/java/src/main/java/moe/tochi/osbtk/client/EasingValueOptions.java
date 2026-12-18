package moe.tochi.osbtk.client;

import moe.tochi.osbtk.model.CubicBezierEasing;
import moe.tochi.osbtk.model.Easing;
import moe.tochi.osbtk.model.EasingValue;
import moe.tochi.osbtk.model.OsbEasing;
import java.util.List;
import java.util.Map;

/**
 * A named-or-custom easing evaluation request.
 */
public final class EasingValueOptions {
    /**
     * The easing function or custom cubic-bezier curve.
     */
    public final EasingValue easing;
    /**
     * The normalized time in `0.0..=1.0`.
     */
    public final Double t;

    private EasingValueOptions(Builder builder) {
        this.easing = builder.easing;
        this.t = builder.t;
    }

    /**
     * Creates options for `EasingValueOptions` with positional values.
     */
    public EasingValueOptions(Double t) {
        java.util.Objects.requireNonNull(t, "t");
        this.easing = null;
        this.t = t;
    }

    /**
     * Creates options for `EasingValueOptions` with positional values.
     */
    public EasingValueOptions(Double t, EasingValue easing) {
        java.util.Objects.requireNonNull(t, "t");
        this.easing = easing;
        this.t = t;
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
     * Builder for {@link EasingValueOptions}.
     */
    public static final class Builder {
        private EasingValue easing;
        private Double t;

        /**
         * The easing function or custom cubic-bezier curve.
         */
        public Builder easing(EasingValue value) {
            this.easing = value;
            return this;
        }

        /**
         * The easing function or custom cubic-bezier curve.
         */
        public Builder easing(OsbEasing value) {
            this.easing = new EasingValue(value);
            return this;
        }

        /**
         * The easing function or custom cubic-bezier curve.
         */
        public Builder easing(CubicBezierEasing value) {
            this.easing = new EasingValue(value);
            return this;
        }

        /**
         * The easing function or custom cubic-bezier curve.
         */
        public Builder easing(Easing value) {
            this.easing = new EasingValue(value);
            return this;
        }

        /**
         * The normalized time in `0.0..=1.0`.
         */
        public Builder t(Double value) {
            this.t = value;
            return this;
        }

        /**
         * Builds the options.
         *
         * @return the built options
         */
        public EasingValueOptions build() {
            java.util.Objects.requireNonNull(t, "t");
            return new EasingValueOptions(this);
        }
    }
}
