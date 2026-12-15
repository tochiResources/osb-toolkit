package moe.tochi.osbtk.client;

import java.util.List;

/**
 * Set a segment's reverse-depth flag.
 */
public final class SegmentReverseDepthOptions {
    /**
     * Whether children are emitted in reverse order.
     */
    public final Boolean value;

    private SegmentReverseDepthOptions(Builder builder) {
        this.value = builder.value;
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
     * Builder for {@link SegmentReverseDepthOptions}.
     */
    public static final class Builder {
        private Boolean value;

        /**
         * Whether children are emitted in reverse order.
         */
        public Builder value(Boolean value) {
            this.value = value;
            return this;
        }

        /**
         * Builds the options.
         *
         * @return the built options
         */
        public SegmentReverseDepthOptions build() {
            java.util.Objects.requireNonNull(value, "value");
            return new SegmentReverseDepthOptions(this);
        }
    }
}
