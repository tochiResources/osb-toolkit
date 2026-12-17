package moe.tochi.osbtk.client;

import java.util.List;
import java.util.Map;

/**
 * A request to write raw bytes to a file.
 */
public final class IoWriteOptions {
    /**
     * The bytes to write.
     */
    public final List<Integer> content;
    /**
     * The destination file path.
     */
    public final String path;

    private IoWriteOptions(Builder builder) {
        this.content = builder.content;
        this.path = builder.path;
    }

    /**
     * Creates options for `IoWriteOptions` with positional values.
     */
    public IoWriteOptions(List<Integer> content, String path) {
        java.util.Objects.requireNonNull(content, "content");
        java.util.Objects.requireNonNull(path, "path");
        this.content = content;
        this.path = path;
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
     * Builder for {@link IoWriteOptions}.
     */
    public static final class Builder {
        private List<Integer> content;
        private String path;

        /**
         * The bytes to write.
         */
        public Builder content(List<Integer> value) {
            this.content = value;
            return this;
        }

        /**
         * The destination file path.
         */
        public Builder path(String value) {
            this.path = value;
            return this;
        }

        /**
         * Builds the options.
         *
         * @return the built options
         */
        public IoWriteOptions build() {
            java.util.Objects.requireNonNull(content, "content");
            java.util.Objects.requireNonNull(path, "path");
            return new IoWriteOptions(this);
        }
    }
}
