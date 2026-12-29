package moe.tochi.osbtk.client;

import java.util.List;
import java.util.Map;

/**
 * `Project.clearData`: a project folder and the tables whose rows stay.
 */
public final class ProjectClearDataOptions {
    /**
     * Tables to leave untouched (ignoring ASCII case), such as a settings table.
     */
    public final List<String> keep;
    /**
     * The manifest file name (`osbp.yaml` by default).
     */
    public final String manifestFile;
    /**
     * The project root.
     */
    public final String root;

    private ProjectClearDataOptions(Builder builder) {
        this.keep = builder.keep;
        this.manifestFile = builder.manifestFile;
        this.root = builder.root;
    }

    /**
     * Creates options for `ProjectClearDataOptions` with positional values.
     */
    public ProjectClearDataOptions(String root) {
        java.util.Objects.requireNonNull(root, "root");
        this.keep = null;
        this.manifestFile = null;
        this.root = root;
    }

    /**
     * Creates options for `ProjectClearDataOptions` with positional values.
     */
    public ProjectClearDataOptions(String root, List<String> keep) {
        java.util.Objects.requireNonNull(root, "root");
        this.keep = keep;
        this.manifestFile = null;
        this.root = root;
    }

    /**
     * Creates options for `ProjectClearDataOptions` with positional values.
     */
    public ProjectClearDataOptions(String root, List<String> keep, String manifestFile) {
        java.util.Objects.requireNonNull(root, "root");
        this.keep = keep;
        this.manifestFile = manifestFile;
        this.root = root;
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
     * Builder for {@link ProjectClearDataOptions}.
     */
    public static final class Builder {
        private List<String> keep;
        private String manifestFile;
        private String root;

        /**
         * Tables to leave untouched (ignoring ASCII case), such as a settings table.
         */
        public Builder keep(List<String> value) {
            this.keep = value;
            return this;
        }

        /**
         * The manifest file name (`osbp.yaml` by default).
         */
        public Builder manifestFile(String value) {
            this.manifestFile = value;
            return this;
        }

        /**
         * The project root.
         */
        public Builder root(String value) {
            this.root = value;
            return this;
        }

        /**
         * Builds the options.
         *
         * @return the built options
         */
        public ProjectClearDataOptions build() {
            java.util.Objects.requireNonNull(root, "root");
            return new ProjectClearDataOptions(this);
        }
    }
}
