package moe.tochi.osbtk.client;

import moe.tochi.osbtk.model.OsbEasing;
import java.util.List;
import java.util.Map;

/**
 * Run an easing forward over the first half and backward over the second.
 */
public final class EasingPingPongEasingOptions {
    /**
     * The easing function.
     */
    public final OsbEasing easing;
    /**
     * The normalized time.
     */
    public final Double t;

    private EasingPingPongEasingOptions(Builder builder) {
        this.easing = builder.easing;
        this.t = builder.t;
    }

    /**
     * Creates options for `EasingPingPongEasingOptions` with positional values.
     */
    public EasingPingPongEasingOptions(OsbEasing easing, Double t) {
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
     * Builder for {@link EasingPingPongEasingOptions}.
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
        public EasingPingPongEasingOptions build() {
            java.util.Objects.requireNonNull(easing, "easing");
            java.util.Objects.requireNonNull(t, "t");
            return new EasingPingPongEasingOptions(this);
        }
    }
}
