package moe.tochi.osbtk.client;

import moe.tochi.osbtk.model.OsbEasing;
import java.util.List;
import java.util.Map;

/**
 * Evaluate an easing over a subrange by remapping normalized time before applying it.
 */
public final class EasingStretchEasingOptions {
    /**
     * The easing function.
     */
    public final OsbEasing easing;
    /**
     * The remap range start.
     */
    public final Double from;
    /**
     * The normalized time.
     */
    public final Double t;
    /**
     * The remap range end.
     */
    public final Double to;

    private EasingStretchEasingOptions(Builder builder) {
        this.easing = builder.easing;
        this.from = builder.from;
        this.t = builder.t;
        this.to = builder.to;
    }

    /**
     * Creates options for `EasingStretchEasingOptions` with positional values.
     */
    public EasingStretchEasingOptions(OsbEasing easing, Double t, Double from, Double to) {
        java.util.Objects.requireNonNull(easing, "easing");
        java.util.Objects.requireNonNull(t, "t");
        java.util.Objects.requireNonNull(from, "from");
        java.util.Objects.requireNonNull(to, "to");
        this.easing = easing;
        this.from = from;
        this.t = t;
        this.to = to;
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
     * Builder for {@link EasingStretchEasingOptions}.
     */
    public static final class Builder {
        private OsbEasing easing;
        private Double from;
        private Double t;
        private Double to;

        /**
         * The easing function.
         */
        public Builder easing(OsbEasing value) {
            this.easing = value;
            return this;
        }

        /**
         * The remap range start.
         */
        public Builder from(Double value) {
            this.from = value;
            return this;
        }

        /**
         * The normalized time.
         */
        public Builder t(Double value) {
            this.t = value;
            return this;
        }

        /**
         * The remap range end.
         */
        public Builder to(Double value) {
            this.to = value;
            return this;
        }

        /**
         * Builds the options.
         *
         * @return the built options
         */
        public EasingStretchEasingOptions build() {
            java.util.Objects.requireNonNull(easing, "easing");
            java.util.Objects.requireNonNull(from, "from");
            java.util.Objects.requireNonNull(t, "t");
            java.util.Objects.requireNonNull(to, "to");
            return new EasingStretchEasingOptions(this);
        }
    }
}
