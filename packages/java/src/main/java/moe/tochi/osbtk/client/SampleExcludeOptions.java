package moe.tochi.osbtk.client;

import java.util.List;
import java.util.Map;

/**
 * Set a sample's excluded flag.
 */
public final class SampleExcludeOptions {
    /**
     * Whether the sample is excluded from output.
     */
    public final Boolean exclude;

    private SampleExcludeOptions(Builder builder) {
        this.exclude = builder.exclude;
    }

    /**
     * Creates options for `SampleExcludeOptions` with positional values.
     */
    public SampleExcludeOptions(Boolean exclude) {
        java.util.Objects.requireNonNull(exclude, "exclude");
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
     * Builder for {@link SampleExcludeOptions}.
     */
    public static final class Builder {
        private Boolean exclude;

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
        public SampleExcludeOptions build() {
            java.util.Objects.requireNonNull(exclude, "exclude");
            return new SampleExcludeOptions(this);
        }
    }
}
