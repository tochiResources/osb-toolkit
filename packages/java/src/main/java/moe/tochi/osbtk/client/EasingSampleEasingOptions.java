package moe.tochi.osbtk.client;

import moe.tochi.osbtk.model.OsbEasing;
import java.util.List;
import java.util.Map;

/**
 * Sample a named easing function into a list of evenly spaced values.
 */
public final class EasingSampleEasingOptions {
    /**
     * The sample count (default `8`).
     */
    public final Integer count;
    /**
     * The easing function.
     */
    public final OsbEasing easing;

    private EasingSampleEasingOptions(Builder builder) {
        this.count = builder.count;
        this.easing = builder.easing;
    }

    /**
     * Creates options for `EasingSampleEasingOptions` with positional values.
     */
    public EasingSampleEasingOptions(OsbEasing easing) {
        java.util.Objects.requireNonNull(easing, "easing");
        this.count = null;
        this.easing = easing;
    }

    /**
     * Creates options for `EasingSampleEasingOptions` with positional values.
     */
    public EasingSampleEasingOptions(OsbEasing easing, Integer count) {
        java.util.Objects.requireNonNull(easing, "easing");
        this.count = count;
        this.easing = easing;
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
     * Builder for {@link EasingSampleEasingOptions}.
     */
    public static final class Builder {
        private Integer count;
        private OsbEasing easing;

        /**
         * The sample count (default `8`).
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
         * Builds the options.
         *
         * @return the built options
         */
        public EasingSampleEasingOptions build() {
            java.util.Objects.requireNonNull(easing, "easing");
            return new EasingSampleEasingOptions(this);
        }
    }
}
