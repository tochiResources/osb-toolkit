package moe.tochi.osbtk.client;

import moe.tochi.osbtk.model.OsbEasing;
import java.util.List;
import java.util.Map;

/**
 * An easing evaluation request.
 */
public final class ApplyEasingOptions {
    /**
     * The easing function.
     */
    public final OsbEasing easing;
    /**
     * The normalized time in `0.0..=1.0`.
     */
    public final Double t;

    private ApplyEasingOptions(Builder builder) {
        this.easing = builder.easing;
        this.t = builder.t;
    }

    /**
     * Creates options for `ApplyEasingOptions` with positional values.
     */
    public ApplyEasingOptions(OsbEasing easing, Double t) {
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
     * Builder for {@link ApplyEasingOptions}.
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
        public ApplyEasingOptions build() {
            java.util.Objects.requireNonNull(easing, "easing");
            java.util.Objects.requireNonNull(t, "t");
            return new ApplyEasingOptions(this);
        }
    }
}
