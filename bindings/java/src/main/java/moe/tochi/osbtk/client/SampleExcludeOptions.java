package moe.tochi.osbtk.client;

import java.util.List;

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
