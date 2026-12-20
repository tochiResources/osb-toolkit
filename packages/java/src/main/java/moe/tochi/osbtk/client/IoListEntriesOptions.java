package moe.tochi.osbtk.client;

import java.util.List;
import java.util.Map;

/**
 * A request to list a directory's entries with their stats.
 */
public final class IoListEntriesOptions {
    /**
     * The directory path.
     */
    public final String path;
    /**
     * Whether to include everything below the directory (default `false`).
     */
    public final Boolean recursive;

    private IoListEntriesOptions(Builder builder) {
        this.path = builder.path;
        this.recursive = builder.recursive;
    }

    /**
     * Creates options for `IoListEntriesOptions` with positional values.
     */
    public IoListEntriesOptions(String path) {
        java.util.Objects.requireNonNull(path, "path");
        this.path = path;
        this.recursive = null;
    }

    /**
     * Creates options for `IoListEntriesOptions` with positional values.
     */
    public IoListEntriesOptions(String path, Boolean recursive) {
        java.util.Objects.requireNonNull(path, "path");
        this.path = path;
        this.recursive = recursive;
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
     * Builder for {@link IoListEntriesOptions}.
     */
    public static final class Builder {
        private String path;
        private Boolean recursive;

        /**
         * The directory path.
         */
        public Builder path(String value) {
            this.path = value;
            return this;
        }

        /**
         * Whether to include everything below the directory (default `false`).
         */
        public Builder recursive(Boolean value) {
            this.recursive = value;
            return this;
        }

        /**
         * Builds the options.
         *
         * @return the built options
         */
        public IoListEntriesOptions build() {
            java.util.Objects.requireNonNull(path, "path");
            return new IoListEntriesOptions(this);
        }
    }
}
