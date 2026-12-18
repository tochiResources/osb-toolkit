package moe.tochi.osbtk.client;

import java.util.List;
import java.util.Map;

/**
 * An `.osz` export request.
 */
public final class OszExportOptions {
    /**
     * The files to pack (they are stored under their base names).
     */
    public final List<String> files;
    /**
     * The output `.osz` path.
     */
    public final String output;

    private OszExportOptions(Builder builder) {
        this.files = builder.files;
        this.output = builder.output;
    }

    /**
     * Creates options for `OszExportOptions` with positional values.
     */
    public OszExportOptions(String output, List<String> files) {
        java.util.Objects.requireNonNull(output, "output");
        java.util.Objects.requireNonNull(files, "files");
        this.files = files;
        this.output = output;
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
     * Builder for {@link OszExportOptions}.
     */
    public static final class Builder {
        private List<String> files;
        private String output;

        /**
         * The files to pack (they are stored under their base names).
         */
        public Builder files(List<String> value) {
            this.files = value;
            return this;
        }

        /**
         * The output `.osz` path.
         */
        public Builder output(String value) {
            this.output = value;
            return this;
        }

        /**
         * Builds the options.
         *
         * @return the built options
         */
        public OszExportOptions build() {
            java.util.Objects.requireNonNull(files, "files");
            java.util.Objects.requireNonNull(output, "output");
            return new OszExportOptions(this);
        }
    }
}
