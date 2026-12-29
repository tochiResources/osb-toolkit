package moe.tochi.osbtk.client;

import java.util.List;
import java.util.Map;

/**
 * A request importing an `.osb` file from disk.
 */
public final class ImportOsbOptions {
    /**
     * Detect consistently repeating commands and turn them into loop groups
     * (default `true`; `false` keeps the authored command layout).
     */
    public final Boolean detectLoops;
    /**
     * The `.osb` file path.
     */
    public final String path;

    private ImportOsbOptions(Builder builder) {
        this.detectLoops = builder.detectLoops;
        this.path = builder.path;
    }

    /**
     * Creates options for `ImportOsbOptions` with positional values.
     */
    public ImportOsbOptions(String path) {
        java.util.Objects.requireNonNull(path, "path");
        this.detectLoops = null;
        this.path = path;
    }

    /**
     * Creates options for `ImportOsbOptions` with positional values.
     */
    public ImportOsbOptions(String path, Boolean detectLoops) {
        java.util.Objects.requireNonNull(path, "path");
        this.detectLoops = detectLoops;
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
     * Builder for {@link ImportOsbOptions}.
     */
    public static final class Builder {
        private Boolean detectLoops;
        private String path;

        /**
         * Detect consistently repeating commands and turn them into loop groups
         * (default `true`; `false` keeps the authored command layout).
         */
        public Builder detectLoops(Boolean value) {
            this.detectLoops = value;
            return this;
        }

        /**
         * The `.osb` file path.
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
        public ImportOsbOptions build() {
            java.util.Objects.requireNonNull(path, "path");
            return new ImportOsbOptions(this);
        }
    }
}
