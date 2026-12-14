package moe.tochi.osbtk.client;

import java.util.List;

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

    public static Builder builder() {
        return new Builder();
    }

    public static final class Builder {
        private List<String> files;
        private String output;

        public Builder files(List<String> value) {
            this.files = value;
            return this;
        }

        public Builder output(String value) {
            this.output = value;
            return this;
        }

        public OszExportOptions build() {
            java.util.Objects.requireNonNull(files, "files");
            java.util.Objects.requireNonNull(output, "output");
            return new OszExportOptions(this);
        }
    }
}
