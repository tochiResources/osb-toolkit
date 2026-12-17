package moe.tochi.osbtk.client;

import java.util.List;
import java.util.Map;

/**
 * An `.osz` import request.
 */
public final class OszImportOptions {
    /**
     * The directory to extract into.
     */
    public final String outputDir;
    /**
     * The `.osz` path.
     */
    public final String path;

    private OszImportOptions(Builder builder) {
        this.outputDir = builder.outputDir;
        this.path = builder.path;
    }

    /**
     * Creates options for `OszImportOptions` with positional values.
     */
    public OszImportOptions(String outputDir, String path) {
        java.util.Objects.requireNonNull(outputDir, "outputDir");
        java.util.Objects.requireNonNull(path, "path");
        this.outputDir = outputDir;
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
     * Builder for {@link OszImportOptions}.
     */
    public static final class Builder {
        private String outputDir;
        private String path;

        /**
         * The directory to extract into.
         */
        public Builder outputDir(String value) {
            this.outputDir = value;
            return this;
        }

        /**
         * The `.osz` path.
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
        public OszImportOptions build() {
            java.util.Objects.requireNonNull(outputDir, "outputDir");
            java.util.Objects.requireNonNull(path, "path");
            return new OszImportOptions(this);
        }
    }
}
