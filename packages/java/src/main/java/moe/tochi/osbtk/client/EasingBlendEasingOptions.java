package moe.tochi.osbtk.client;

import moe.tochi.osbtk.model.OsbEasing;
import java.util.List;
import java.util.Map;

/**
 * Blend the outputs of two easing functions by an amount in 0..1.
 */
public final class EasingBlendEasingOptions {
    /**
     * The first easing.
     */
    public final OsbEasing a;
    /**
     * The blend amount (default `0.5`).
     */
    public final Double amount;
    /**
     * The second easing.
     */
    public final OsbEasing b;
    /**
     * The normalized time.
     */
    public final Double t;

    private EasingBlendEasingOptions(Builder builder) {
        this.a = builder.a;
        this.amount = builder.amount;
        this.b = builder.b;
        this.t = builder.t;
    }

    /**
     * Creates options for `EasingBlendEasingOptions` with positional values.
     */
    public EasingBlendEasingOptions(OsbEasing a, OsbEasing b, Double t) {
        java.util.Objects.requireNonNull(a, "a");
        java.util.Objects.requireNonNull(b, "b");
        java.util.Objects.requireNonNull(t, "t");
        this.a = a;
        this.amount = null;
        this.b = b;
        this.t = t;
    }

    /**
     * Creates options for `EasingBlendEasingOptions` with positional values.
     */
    public EasingBlendEasingOptions(OsbEasing a, OsbEasing b, Double t, Double amount) {
        java.util.Objects.requireNonNull(a, "a");
        java.util.Objects.requireNonNull(b, "b");
        java.util.Objects.requireNonNull(t, "t");
        this.a = a;
        this.amount = amount;
        this.b = b;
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
     * Builder for {@link EasingBlendEasingOptions}.
     */
    public static final class Builder {
        private OsbEasing a;
        private Double amount;
        private OsbEasing b;
        private Double t;

        /**
         * The first easing.
         */
        public Builder a(OsbEasing value) {
            this.a = value;
            return this;
        }

        /**
         * The blend amount (default `0.5`).
         */
        public Builder amount(Double value) {
            this.amount = value;
            return this;
        }

        /**
         * The second easing.
         */
        public Builder b(OsbEasing value) {
            this.b = value;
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
        public EasingBlendEasingOptions build() {
            java.util.Objects.requireNonNull(a, "a");
            java.util.Objects.requireNonNull(b, "b");
            java.util.Objects.requireNonNull(t, "t");
            return new EasingBlendEasingOptions(this);
        }
    }
}
