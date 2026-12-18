package moe.tochi.osbtk.client;

import java.util.List;
import java.util.Map;

/**
 * An archive's bytes.
 */
public final class ProjectBytesOptions {
    /**
     * The archive bytes.
     */
    public final List<Integer> bytes;

    private ProjectBytesOptions(Builder builder) {
        this.bytes = builder.bytes;
    }

    /**
     * Creates options for `ProjectBytesOptions` with positional values.
     */
    public ProjectBytesOptions(List<Integer> bytes) {
        java.util.Objects.requireNonNull(bytes, "bytes");
        this.bytes = bytes;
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
     * Builder for {@link ProjectBytesOptions}.
     */
    public static final class Builder {
        private List<Integer> bytes;

        /**
         * The archive bytes.
         */
        public Builder bytes(List<Integer> value) {
            this.bytes = value;
            return this;
        }

        /**
         * Builds the options.
         *
         * @return the built options
         */
        public ProjectBytesOptions build() {
            java.util.Objects.requireNonNull(bytes, "bytes");
            return new ProjectBytesOptions(this);
        }
    }
}
