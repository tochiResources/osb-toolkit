package moe.tochi.osbtk.client;

import moe.tochi.osbtk.model.OsbEasing;
import java.util.List;
import java.util.Map;

/**
 * Tile an easing function a number of times across normalized time.
 */
public final class EasingRepeatEasingOptions {
    /**
     * The repeat count (default `2`).
     */
    public final Integer count;
    /**
     * The easing function.
     */
    public final OsbEasing easing;
    /**
     * The normalized time.
     */
    public final Double t;

    private EasingRepeatEasingOptions(Builder builder) {
        this.count = builder.count;
        this.easing = builder.easing;
        this.t = builder.t;
    }

    /**
     * Creates options for `EasingRepeatEasingOptions` with positional values.
     */
    public EasingRepeatEasingOptions(OsbEasing easing, Double t) {
        java.util.Objects.requireNonNull(easing, "easing");
        java.util.Objects.requireNonNull(t, "t");
        this.count = null;
        this.easing = easing;
        this.t = t;
    }

    /**
     * Creates options for `EasingRepeatEasingOptions` with positional values.
     */
    public EasingRepeatEasingOptions(OsbEasing easing, Double t, Integer count) {
        java.util.Objects.requireNonNull(easing, "easing");
        java.util.Objects.requireNonNull(t, "t");
        this.count = count;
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
     * Builder for {@link EasingRepeatEasingOptions}.
     */
    public static final class Builder {
        private Integer count;
        private OsbEasing easing;
        private Double t;

        /**
         * The repeat count (default `2`).
         */
        public Builder count(Integer value) {
            this.count = value;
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
        public EasingRepeatEasingOptions build() {
            java.util.Objects.requireNonNull(easing, "easing");
            java.util.Objects.requireNonNull(t, "t");
            return new EasingRepeatEasingOptions(this);
        }
    }
}
