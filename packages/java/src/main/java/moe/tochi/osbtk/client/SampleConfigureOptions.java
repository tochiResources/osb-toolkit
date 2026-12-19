package moe.tochi.osbtk.client;

import moe.tochi.osbtk.model.ActiveSpan;
import java.util.List;
import java.util.Map;

/**
 * Set a sample's static configuration: export flag and in/out points (a
 * sample playing outside them is dropped from output).
 */
public final class SampleConfigureOptions {
    /**
     * The in/out point pairs the object is active in, replacing the current
     * ones (an empty list clears them). Either point of a pair may be left
     * open: it then runs to the first or last command. Pairs are resolved into
     * ordered, merged timespans.
     */
    public final List<ActiveSpan> activeSpans;
    /**
     * Whether the sample is excluded from output.
     */
    public final Boolean exclude;

    private SampleConfigureOptions(Builder builder) {
        this.activeSpans = builder.activeSpans;
        this.exclude = builder.exclude;
    }

    /**
     * Creates options for `SampleConfigureOptions` with positional values.
     */
    public SampleConfigureOptions() {
        this.activeSpans = null;
        this.exclude = null;
    }

    /**
     * Creates options for `SampleConfigureOptions` with positional values.
     */
    public SampleConfigureOptions(List<ActiveSpan> activeSpans) {
        this.activeSpans = activeSpans;
        this.exclude = null;
    }

    /**
     * Creates options for `SampleConfigureOptions` with positional values.
     */
    public SampleConfigureOptions(List<ActiveSpan> activeSpans, Boolean exclude) {
        this.activeSpans = activeSpans;
        this.exclude = exclude;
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
     * Builder for {@link SampleConfigureOptions}.
     */
    public static final class Builder {
        private List<ActiveSpan> activeSpans;
        private Boolean exclude;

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
         * Whether the sample is excluded from output.
         */
        public Builder exclude(Boolean value) {
            this.exclude = value;
            return this;
        }

        /**
         * Builds the options.
         *
         * @return the built options
         */
        public SampleConfigureOptions build() {
            return new SampleConfigureOptions(this);
        }
    }
}
