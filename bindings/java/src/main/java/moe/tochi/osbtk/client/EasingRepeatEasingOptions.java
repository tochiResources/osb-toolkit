package moe.tochi.osbtk.client;

import moe.tochi.osbtk.model.Easing;
import java.util.List;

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
    public final Easing easing;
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
        private Easing easing;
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
        public Builder easing(Easing value) {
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
