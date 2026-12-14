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

    public static Builder builder() {
        return new Builder();
    }

    public static final class Builder {
        private Boolean exclude;

        public Builder exclude(Boolean value) {
            this.exclude = value;
            return this;
        }

        public SampleExcludeOptions build() {
            java.util.Objects.requireNonNull(exclude, "exclude");
            return new SampleExcludeOptions(this);
        }
    }
}
