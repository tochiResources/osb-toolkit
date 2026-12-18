package moe.tochi.osbtk.client;

import moe.tochi.osbtk.model.OsbEasing;
import java.util.List;
import java.util.Map;

/**
 * Strengthen or relax an easing curve toward linear while keeping its endpoints fixed.
 */
public final class EasingAmplifyEasingOptions {
    /**
     * The amplification amount.
     */
    public final Double amount;
    /**
     * The easing function.
     */
    public final OsbEasing easing;
    /**
     * The normalized time.
     */
    public final Double t;

    private EasingAmplifyEasingOptions(Builder builder) {
        this.amount = builder.amount;
        this.easing = builder.easing;
        this.t = builder.t;
    }

    /**
     * Creates options for `EasingAmplifyEasingOptions` with positional values.
     */
    public EasingAmplifyEasingOptions(OsbEasing easing, Double t, Double amount) {
        java.util.Objects.requireNonNull(easing, "easing");
        java.util.Objects.requireNonNull(t, "t");
        java.util.Objects.requireNonNull(amount, "amount");
        this.amount = amount;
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
     * Builder for {@link EasingAmplifyEasingOptions}.
     */
    public static final class Builder {
        private Double amount;
        private OsbEasing easing;
        private Double t;

        /**
         * The amplification amount.
         */
        public Builder amount(Double value) {
            this.amount = value;
            return this;
        }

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
        public EasingAmplifyEasingOptions build() {
            java.util.Objects.requireNonNull(amount, "amount");
            java.util.Objects.requireNonNull(easing, "easing");
            java.util.Objects.requireNonNull(t, "t");
            return new EasingAmplifyEasingOptions(this);
        }
    }
}
