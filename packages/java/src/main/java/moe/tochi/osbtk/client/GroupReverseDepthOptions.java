package moe.tochi.osbtk.client;

import java.util.List;
import java.util.Map;

/**
 * Set a group's reverse-depth flag.
 */
public final class GroupReverseDepthOptions {
    /**
     * Whether children are emitted in reverse order.
     */
    public final Boolean value;

    private GroupReverseDepthOptions(Builder builder) {
        this.value = builder.value;
    }

    /**
     * Creates options for `GroupReverseDepthOptions` with positional values.
     */
    public GroupReverseDepthOptions(Boolean value) {
        java.util.Objects.requireNonNull(value, "value");
        this.value = value;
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
     * Builder for {@link GroupReverseDepthOptions}.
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
        public GroupReverseDepthOptions build() {
            java.util.Objects.requireNonNull(value, "value");
            return new GroupReverseDepthOptions(this);
        }
    }
}
