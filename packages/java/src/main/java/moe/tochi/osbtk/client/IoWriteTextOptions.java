package moe.tochi.osbtk.client;

import java.util.List;
import java.util.Map;

/**
 * A request to write UTF-8 text to a file.
 */
public final class IoWriteTextOptions {
    /**
     * The UTF-8 text to write.
     */
    public final String content;
    /**
     * The destination file path.
     */
    public final String path;

    private IoWriteTextOptions(Builder builder) {
        this.content = builder.content;
        this.path = builder.path;
    }

    /**
     * Creates options for `IoWriteTextOptions` with positional values.
     */
    public IoWriteTextOptions(String content, String path) {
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
     * Builder for {@link IoWriteTextOptions}.
     */
    public static final class Builder {
        private String content;
        private String path;

        /**
         * The UTF-8 text to write.
         */
        public Builder content(String value) {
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
        public IoWriteTextOptions build() {
            java.util.Objects.requireNonNull(content, "content");
            java.util.Objects.requireNonNull(path, "path");
            return new IoWriteTextOptions(this);
        }
    }
}
