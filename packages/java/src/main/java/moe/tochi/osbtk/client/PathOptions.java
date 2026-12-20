package moe.tochi.osbtk.client;

import java.util.List;
import java.util.Map;

/**
 * A request carrying a single file path.
 */
public final class PathOptions {
    /**
     * The input file path.
     */
    public final String path;

    private PathOptions(Builder builder) {
        this.path = builder.path;
    }

    /**
     * Creates options for `PathOptions` with positional values.
     */
    public PathOptions(String path) {
        java.util.Objects.requireNonNull(path, "path");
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
     * Builder for {@link PathOptions}.
     */
    public static final class Builder {
        private String path;

        /**
         * The input file path.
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
        public PathOptions build() {
            java.util.Objects.requireNonNull(path, "path");
            return new PathOptions(this);
        }
    }
}
