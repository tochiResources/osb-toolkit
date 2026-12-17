package moe.tochi.osbtk.client;

import moe.tochi.osbtk.model.CubicBezierEasing;
import moe.tochi.osbtk.model.Easing;
import java.util.List;
import java.util.Map;

/**
 * A named-or-custom easing evaluation request.
 */
public final class EasingValueOptions {
    /**
     * A CSS-style cubic-bezier easing.
     */
    public final CubicBezierEasing cubicBezier;
    /**
     * A named easing (used when `cubicBezier` is absent).
     */
    public final Easing easing;
    /**
     * The normalized time in `0.0..=1.0`.
     */
    public final Double t;

    private EasingValueOptions(Builder builder) {
        this.cubicBezier = builder.cubicBezier;
        this.easing = builder.easing;
        this.t = builder.t;
    }

    /**
     * Creates options for `EasingValueOptions` with positional values.
     */
    public EasingValueOptions(Double t) {
        java.util.Objects.requireNonNull(t, "t");
        this.cubicBezier = null;
        this.easing = null;
        this.t = t;
    }

    /**
     * Creates options for `EasingValueOptions` with positional values.
     */
    public EasingValueOptions(Double t, Easing easing) {
        java.util.Objects.requireNonNull(t, "t");
        this.cubicBezier = null;
        this.easing = easing;
        this.t = t;
    }

    /**
     * Creates options for `EasingValueOptions` with positional values.
     */
    public EasingValueOptions(Double t, Easing easing, CubicBezierEasing cubicBezier) {
        java.util.Objects.requireNonNull(t, "t");
        this.cubicBezier = cubicBezier;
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
        private CubicBezierEasing cubicBezier;
        private Easing easing;
        private Double t;

        /**
         * A CSS-style cubic-bezier easing.
         */
        public Builder cubicBezier(CubicBezierEasing value) {
            this.cubicBezier = value;
            return this;
        }

        /**
         * A named easing (used when `cubicBezier` is absent).
         */
        public Builder easing(Easing value) {
            this.easing = value;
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
