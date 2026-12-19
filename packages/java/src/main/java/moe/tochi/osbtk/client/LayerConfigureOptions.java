package moe.tochi.osbtk.client;

import moe.tochi.osbtk.model.ActiveSpan;
import java.util.List;
import java.util.Map;

/**
 * Set a layer's or group's static configuration: reverse depth and in/out
 * points applied to every sprite and sample in it (intersected with their own).
 */
public final class LayerConfigureOptions {
    /**
     * The in/out point pairs the object is active in, replacing the current
     * ones (an empty list clears them). Either point of a pair may be left
     * open: it then runs to the first or last command. Pairs are resolved into
     * ordered, merged timespans.
     */
    public final List<ActiveSpan> activeSpans;
    /**
     * Whether children are emitted in reverse order.
     */
    public final Boolean reverseDepth;

    private LayerConfigureOptions(Builder builder) {
        this.activeSpans = builder.activeSpans;
        this.reverseDepth = builder.reverseDepth;
    }

    /**
     * Creates options for `LayerConfigureOptions` with positional values.
     */
    public LayerConfigureOptions() {
        this.activeSpans = null;
        this.reverseDepth = null;
    }

    /**
     * Creates options for `LayerConfigureOptions` with positional values.
     */
    public LayerConfigureOptions(List<ActiveSpan> activeSpans) {
        this.activeSpans = activeSpans;
        this.reverseDepth = null;
    }

    /**
     * Creates options for `LayerConfigureOptions` with positional values.
     */
    public LayerConfigureOptions(List<ActiveSpan> activeSpans, Boolean reverseDepth) {
        this.activeSpans = activeSpans;
        this.reverseDepth = reverseDepth;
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
     * Builder for {@link LayerConfigureOptions}.
     */
    public static final class Builder {
        private List<ActiveSpan> activeSpans;
        private Boolean reverseDepth;

        /**
         * The in/out point pairs the object is active in, replacing the current
         * ones (an empty list clears them). Either point of a pair may be left
         * open: it then runs to the first or last command. Pairs are resolved into
         * ordered, merged timespans.
         */
        public Builder activeSpans(List<ActiveSpan> value) {
            this.activeSpans = value;
            return this;
        }

        /**
         * Whether children are emitted in reverse order.
         */
        public Builder reverseDepth(Boolean value) {
            this.reverseDepth = value;
            return this;
        }

        /**
         * Builds the options.
         *
         * @return the built options
         */
        public LayerConfigureOptions build() {
            return new LayerConfigureOptions(this);
        }
    }
}
