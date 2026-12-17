package moe.tochi.osbtk.client;

import moe.tochi.osbtk.model.OsbEasing;
import java.util.List;
import java.util.Map;

/**
 * Compose two easing functions as outer(inner(t)).
 */
public final class EasingComposeEasingOptions {
    /**
     * The inner easing.
     */
    public final OsbEasing inner;
    /**
     * The outer easing.
     */
    public final OsbEasing outer;
    /**
     * The normalized time.
     */
    public final Double t;

    private EasingComposeEasingOptions(Builder builder) {
        this.inner = builder.inner;
        this.outer = builder.outer;
        this.t = builder.t;
    }

    /**
     * Creates options for `EasingComposeEasingOptions` with positional values.
     */
    public EasingComposeEasingOptions(OsbEasing inner, OsbEasing outer, Double t) {
        java.util.Objects.requireNonNull(inner, "inner");
        java.util.Objects.requireNonNull(outer, "outer");
        java.util.Objects.requireNonNull(t, "t");
        this.inner = inner;
        this.outer = outer;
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
     * Builder for {@link EasingComposeEasingOptions}.
     */
    public static final class Builder {
        private OsbEasing inner;
        private OsbEasing outer;
        private Double t;

        /**
         * The inner easing.
         */
        public Builder inner(OsbEasing value) {
            this.inner = value;
            return this;
        }

        /**
         * The outer easing.
         */
        public Builder outer(OsbEasing value) {
            this.outer = value;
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
         * Builds the options.
         *
         * @return the built options
         */
        public EasingComposeEasingOptions build() {
            java.util.Objects.requireNonNull(inner, "inner");
            java.util.Objects.requireNonNull(outer, "outer");
            java.util.Objects.requireNonNull(t, "t");
            return new EasingComposeEasingOptions(this);
        }
    }
}
