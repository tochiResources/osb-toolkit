package moe.tochi.osbtk.client;

import moe.tochi.osbtk.model.OsbEasing;
import java.util.List;
import java.util.Map;

/**
 * Time-reverse an easing function while keeping the endpoints fixed.
 */
public final class EasingReverseEasingOptions {
    /**
     * The easing function.
     */
    public final OsbEasing easing;
    /**
     * The normalized time.
     */
    public final Double t;

    private EasingReverseEasingOptions(Builder builder) {
        this.easing = builder.easing;
        this.t = builder.t;
    }

    /**
     * Creates options for `EasingReverseEasingOptions` with positional values.
     */
    public EasingReverseEasingOptions(OsbEasing easing, Double t) {
        java.util.Objects.requireNonNull(easing, "easing");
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
     * Builder for {@link EasingReverseEasingOptions}.
     */
    public static final class Builder {
        private OsbEasing easing;
        private Double t;

        /**
         * The easing function.
         */
        public Builder easing(OsbEasing value) {
            this.easing = value;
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
        public EasingReverseEasingOptions build() {
            java.util.Objects.requireNonNull(easing, "easing");
            java.util.Objects.requireNonNull(t, "t");
            return new EasingReverseEasingOptions(this);
        }
    }
}
