package moe.tochi.osbtk.client;

import java.util.List;
import java.util.Map;

/**
 * A request to set when a file was last modified.
 */
public final class IoSetModifiedOptions {
    /**
     * The modification time in milliseconds since the Unix epoch (default: now).
     */
    public final Double modifiedMs;
    /**
     * The file path.
     */
    public final String path;

    private IoSetModifiedOptions(Builder builder) {
        this.modifiedMs = builder.modifiedMs;
        this.path = builder.path;
    }

    /**
     * Creates options for `IoSetModifiedOptions` with positional values.
     */
    public IoSetModifiedOptions(String path) {
        java.util.Objects.requireNonNull(path, "path");
        this.modifiedMs = null;
        this.path = path;
    }

    /**
     * Creates options for `IoSetModifiedOptions` with positional values.
     */
    public IoSetModifiedOptions(String path, Double modifiedMs) {
        java.util.Objects.requireNonNull(path, "path");
        this.modifiedMs = modifiedMs;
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
     * Builder for {@link IoSetModifiedOptions}.
     */
    public static final class Builder {
        private Double modifiedMs;
        private String path;

        /**
         * The modification time in milliseconds since the Unix epoch (default: now).
         */
        public Builder modifiedMs(Double value) {
            this.modifiedMs = value;
            return this;
        }

        /**
         * The file path.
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
        public IoSetModifiedOptions build() {
            java.util.Objects.requireNonNull(path, "path");
            return new IoSetModifiedOptions(this);
        }
    }
}
